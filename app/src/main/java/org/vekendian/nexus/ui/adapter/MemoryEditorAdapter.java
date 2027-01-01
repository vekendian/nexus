package org.vekendian.nexus.ui.adapter;

import android.content.DialogInterface;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.Filter;
import android.widget.Filterable;
import android.widget.SectionIndexer;
import android.widget.TextView;

import org.vekendian.nexus.R;

import java.io.UncheckedIOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;
import java.util.Locale;
import java.util.regex.Pattern;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.CheckBox;
import java.lang.ref.WeakReference;

import org.vekendian.nexus.config.Config;
import org.vekendian.nexus.config.SettingsListAdapter;
import org.vekendian.nexus.core.AddrItemCheckedChangeListener;
import org.vekendian.nexus.core.AddrItemRegionHelper;
import org.vekendian.nexus.core.AsmFailedHelper;
import org.vekendian.nexus.core.AsmFailedHelper3;
import org.vekendian.nexus.core.ClickEditHelper;
import org.vekendian.nexus.core.DHelper;
import org.vekendian.nexus.core.GgNoopHelper6;
import org.vekendian.nexus.core.HelperV0;
import org.vekendian.nexus.core.KeyboardHelper;
import org.vekendian.nexus.core.LastRunFailedHelper;
import org.vekendian.nexus.core.NumberNameHelper;
import org.vekendian.nexus.core.TextHelper;
import org.vekendian.nexus.core.WriteHelper;
import org.vekendian.nexus.service.MainService;
import org.vekendian.nexus.service.MainServiceHelper;
import org.vekendian.nexus.service.MainServiceHelper2;
import org.vekendian.nexus.ui.base.TabIndicatorHoloInflater;
import org.vekendian.nexus.ui.edit.EditText;
import org.vekendian.nexus.ui.view.HexConverter;
import org.vekendian.nexus.ui.view.InternalKeyboard;
import org.vekendian.nexus.ui.view.InternalKeyboardFocusChangeListener2;
import org.vekendian.nexus.ui.view.InternalKeyboardHelper;
import org.vekendian.nexus.ui.view.RegionList;
import org.vekendian.nexus.ui.view.RegionListPointerUnknown;
import org.vekendian.nexus.util.Tools;
import org.vekendian.nexus.util.ToolsClickListener;
import org.vekendian.nexus.util.ToolsHelper;
import org.vekendian.nexus.util.ToolsHelper11;
import org.vekendian.nexus.util.ToolsHelper7;
import org.vekendian.nexus.util.ToolsHelperProcessName;


/**
 * Memory editor list adapter: shows one 8 KiB page of target memory as rows (first and last rows are
 * "go to previous/next page" items), each row rendered in the formats selected by the format bit mask
 * (hex, reversed hex, string, UTF-16, ARM/Thumb/ARM64 disassembly and numeric types).
 */
public class MemoryEditorAdapter extends LongClickForwardingAdapter implements AddrItemCheckedChangeListener, SectionIndexer, Filterable {
    private static final int PAGE_SIZE = 8192;

    private static AsmFailedHelper3 armDisassembler;
    private static int[] arm64OpcodeTable;
    private static volatile CharSequence[] formatShortNames;
    private static volatile int[] formatColors;

    private final byte[] pageBytes;

    /** Start address of the page whose bytes are currently in {@link #pageBytes}. */
    private volatile long loadedPageStart;

    private ByteBuffer pageBuffer;

    /** Start address of the page being shown. */
    private long pageStart;
    public volatile int valueFormat;

    String text = "";

    private Filter filter = null;

    short[] filteredRows = null;
    private int highlightedPosition = -1;
    private boolean[] checkedPositions = null;
    private MemoryRowLayout checkedLayout = null;
    private int cachedRowShift = 2;
    private long rowShiftCacheKey = 0;
    private final MainServiceHelper2 offsetInfo = new MainServiceHelper2();
    private final CharSequence[] pageRegionNames = new CharSequence[2];
    private long regionNamesPageStart = 1;
    private int cachedFormatTypes = 0;
    private int cachedTypesFormat = 0;
    private MemoryFilterAction filterAction = null;

    public MemoryEditorAdapter() {
        this.valueFormat = Tools.getSharedPreferences2().getInt("memory-editor-format", -32383);
        syncCheckedPositions();
        byte[] bytes = new byte[8200];
        this.pageBytes = bytes;
        ByteBuffer buffer = ByteBuffer.wrap(bytes);
        this.pageBuffer = buffer;
        buffer.order(ByteOrder.LITTLE_ENDIAN);
        MainService.instance.textView9.setText(getFormatSummary());
    }

    private CharSequence getFormatSummary() {
        return formatSummary(this.valueFormat);
    }

    /** Builds a colored, comma separated list of the short names of the formats set in {@code formatMask}. */
    public static CharSequence formatSummary(int formatMask) {
        CharSequence[] names = getFormatShortNames();
        CharSequence[] parts = new CharSequence[names.length * 2];
        int length = 0;
        for (int bit = 0; bit < names.length; bit++) {
            if (((1 << bit) & formatMask) == 0) {
                continue;
            }
            if (length > 0) {
                parts[length++] = ",";
            }
            parts[length++] = names[bit];
        }
        return Tools.getConcat(Arrays.copyOf(parts, length));
    }

    private int findFilteredRowIndex(int row) {
        return findRowIndex(row, this.filteredRows);
    }

    /** Index of {@code row} in the sorted filtered rows, or of the closest preceding row (identity when unfiltered). */
    private static int findRowIndex(int row, short[] rows) {
        if (rows == null) {
            return row;
        }
        int found = Arrays.binarySearch(rows, (short) row);
        if (found >= 0) {
            return found;
        }
        int previousIndex = (-found) - 2;
        return previousIndex < 0 ? 0 : previousIndex;
    }

    /** Decodes up to {@code length} bytes of {@code value} as UTF-16LE text. */
    public static String decodeUtf16(long value, int length) {
        byte[] array = TextHelper.getArray(value);
        byte maxLength = array[8];
        if (maxLength <= length) {
            length = maxLength;
        }
        if ((length & 1) == 0) {
            length++;
        }
        return new String(array, 0, length + 1, TextHelper.getCharset(true));
    }

    /** Renders the first {@code endIndex} little-endian bytes of {@code value} as text, control chars as '.'. */
    public static String toAsciiText(long value, int endIndex) {
        byte[] bytes = new byte[8];
        bytes[0] = (byte) (255 & value);
        bytes[1] = (byte) ((65280 & value) >> 8);
        bytes[2] = (byte) ((16711680 & value) >> 16);
        bytes[3] = (byte) ((4278190080L & value) >> 24);
        bytes[4] = (byte) ((1095216660480L & value) >> 32);
        bytes[5] = (byte) ((280375465082880L & value) >> 40);
        bytes[6] = (byte) ((71776119061217280L & value) >> 48);
        bytes[7] = (byte) ((value & (-72057594037927936L)) >> 56);
        for (int i = 0; i < 8; i++) {
            if (bytes[i] < 32) {
                bytes[i] = 46;
            }
        }
        return new String(bytes).substring(0, endIndex);
    }

    private int getRowAt(int index) {
        return rowAt(index, this.filteredRows, getRowShift());
    }

    /** Row number at {@code index} of the filtered rows; indexes past the end continue after the page. */
    private static int rowAt(int index, short[] rows, int shift) {
        if (rows == null || index < 0) {
            return index;
        }
        return index >= rows.length ? (index - rows.length) + (PAGE_SIZE >> shift) : rows[index];
    }

    /** Shows {@code text} (or hides the view) and returns the widest value size seen so far. */
    private static int showWithSize(TextView textView, CharSequence text, int currentSize, int size) {
        setTextOrHide(textView, text);
        return (text == null || currentSize >= size) ? currentSize : size;
    }

    private static void setTextOrHide(TextView textView, CharSequence text) {
        if (text == null) {
            textView.setVisibility(View.GONE);
            return;
        }
        textView.setVisibility(View.VISIBLE);
        textView.setText(text);
    }

    private void bindRow(HelperC3_2 holder, int position) {
        holder.checkBox2.getLayoutParams().height = (Config.smallListItems & (1 << (Tools.getD1() + 4))) != 0 ? -2 : Tools.getH();
        if (position == 0 || position == getCount() - 1) {
            bindGotoRow(holder, position);
            return;
        }
        holder.checkBox2.setVisibility(View.VISIBLE);
        holder.textView6.setVisibility(View.VISIBLE);
        holder.textView14.setVisibility(View.VISIBLE);
        holder.intValue2 = position;
        long address = getAddressAt(position);
        holder.textView14.setText(getRegionName(address));
        holder.textView6.setText(NumberNameHelper.getG(address, 32));
        boolean checked = false;
        try {
            checked = this.checkedPositions[position];
        } catch (IndexOutOfBoundsException e) {
            WriteHelper.getL("ArrayAdapter getView failed", e);
        }
        holder.checkBox2.setChecked(checked);
        holder.handleBackgroundColor(checked, this.highlightedPosition);
        long value = this.pageBuffer.getLong(pageOffset(address));
        boolean loaded = isPageLoaded();
        MainServiceHelper regionHelper = MainService.instance.mainServiceHelper;
        int size = showTypedValue(loaded, regionHelper, address, value, 0, holder.textView17, 9, 64, 8, 4);
        size = showTypedValue(loaded, regionHelper, address, value, size, holder.textView20, 12, 32, 8, 4);
        size = showTypedValue(loaded, regionHelper, address, value, size, holder.textView16, 8, 16, 4, 4);
        size = showTypedValue(loaded, regionHelper, address, value, size, holder.textView15, 7, 4, 4, 4);
        size = showTypedValue(loaded, regionHelper, address, value, size, holder.textView21, 13, 8, 4, 4);
        size = showTypedValue(loaded, regionHelper, address, value, size, holder.textView18, 10, 2, 2, 2);
        size = showTypedValue(loaded, regionHelper, address, value, size, holder.textView19, 11, 1, 1, 1);
        if (size == 0) {
            size = 1 << getRowShift();
        }
        bindValueFormats(holder, address, value, this.valueFormat, loaded, size);
    }

    private void bindGotoRow(HelperC3_2 holder, int position) {
        holder.checkBox2.setVisibility(View.INVISIBLE);
        holder.textView6.setVisibility(View.GONE);
        holder.textView7.setVisibility(View.GONE);
        holder.textView8.setVisibility(View.GONE);
        holder.textView9.setVisibility(View.VISIBLE);
        holder.textView10.setVisibility(View.GONE);
        holder.textView11.setVisibility(View.GONE);
        holder.textView12.setVisibility(View.GONE);
        holder.textView13.setVisibility(View.GONE);
        holder.textView15.setVisibility(View.GONE);
        holder.textView16.setVisibility(View.GONE);
        holder.textView17.setVisibility(View.GONE);
        holder.textView18.setVisibility(View.GONE);
        holder.textView19.setVisibility(View.GONE);
        holder.textView20.setVisibility(View.GONE);
        holder.textView21.setVisibility(View.GONE);
        holder.textView14.setVisibility(View.GONE);
        holder.handleBackgroundColor(false, -2);
        long[] range = getGotoRange(position != 0);
        holder.textView9.setText(DHelper.getF(R.string.goto_address) + ' ' + NumberNameHelper.getG(range[0], 32));
    }

    /**
     * Reallocates the checked-state array when the row count or row layout changed, carrying over the
     * checks of rows whose address still starts a row in the new layout.
     */
    private void syncCheckedPositions() {
        int count = getCount();
        boolean[] oldChecked = this.checkedPositions;
        MemoryRowLayout oldLayout = this.checkedLayout;
        int shift = getRowShift();
        short[] rows = this.filteredRows;
        if (oldChecked != null && count == oldChecked.length && oldLayout != null && shift == oldLayout.rowShift) {
            return;
        }
        boolean[] newChecked = new boolean[count];
        this.checkedPositions = newChecked;
        if (oldLayout != null) {
            int oldShift = oldLayout.rowShift;
            short[] oldRows = oldLayout.sArr3;
            int oldMask = (1 << oldShift) - 1;
            int last = count - 1;
            for (int position = 1; position < last; position++) {
                int offset = rowAt(position - 1, rows, shift) << shift;
                if ((offset & oldMask) != 0) {
                    continue;
                }
                int oldRow = offset >> oldShift;
                int oldRowIndex = findRowIndex(oldRow, oldRows);
                if (oldRow != rowAt(oldRowIndex, oldRows, oldShift)) {
                    continue;
                }
                int oldPosition = oldRowIndex + 1;
                if (oldPosition >= 0 && oldPosition < oldChecked.length && oldChecked[oldPosition]) {
                    newChecked[position] = true;
                }
            }
        }
        this.checkedLayout = new MemoryRowLayout(shift, rows, null);
    }

    /** Fills the hex / reversed hex / string / UTF-16 / disassembly views of a row for the given format mask. */
    static void bindValueFormats(AddrItemRegionHelper holder, long address, long value, int format, boolean hasValue, int valueSize) {
        String thumbText = null;
        if ((address & 1) == 0 && (format & 32) != 0) {
            thumbText = AsmFailedHelper3.getReplace2(getArmDisassembler(), address, value) + ';';
        }
        int thumbSize = showWithSize(holder.textView12, thumbText, valueSize, 2);
        long misalignment = 3 & address;
        String armText = null;
        if (misalignment == 0 && (format & 16) != 0) {
            armText = AsmFailedHelper3.getReplace(getArmDisassembler(), address, value) + ';';
        }
        int armSize = showWithSize(holder.textView11, armText, thumbSize, 4);
        String arm64Text = null;
        if (misalignment == 0 && (format & 64) != 0) {
            int[] opcodeTable = arm64OpcodeTable;
            if (opcodeTable == null) {
                opcodeTable = AsmFailedHelper.getArray();
                arm64OpcodeTable = opcodeTable;
            }
            StringBuilder arm64Builder = AsmFailedHelper.getGgPart1(opcodeTable, address, (int) value, new StringBuilder());
            arm64Builder.append(';');
            arm64Text = arm64Builder.toString();
        }
        if ((format & 0x4000) != 0 && hasValue) {
            String x64 = org.vekendian.nexus.disasm.X86Disasm.disasmLong(address, value);
            if (x64 != null && x64.length() > 0) {
                arm64Text = arm64Text == null ? x64 : arm64Text + "\n" + x64;
            }
        }
        int size = showWithSize(holder.textView13, arm64Text, armSize, 4);
        boolean isByteSize = false;
        long maskedValue = value;
        if ((format & 1) != 0) {
            RegionListPointerUnknown pointerRegion = null;
            String hexText;
            if (hasValue) {
                /* the original dex masks with a 64 bit shift (shl-long):
                   (1 << 32) is 1 in java, the dword mask has to be built
                   with 1L << 32. */
                maskedValue = size != 8 ? value & ((1L << (size * 8)) - 1) : value;
                hexText = ToolsHelper11.getToHexString3(size * 2, maskedValue) + "h;";
                ToolsHelperProcessName process = MainService.instance.z1_d3;
                if (size == 4 || (process != null && process.flag4 && size == 8)) {
                    pointerRegion = RegionList.getRegionListPointer(maskedValue);
                }
            } else {
                hexText = "?";
            }
            setTextOrHide(holder.textView7, hexText);
            holder.textView7.setTextColor(RegionListPointerUnknown.getPointerUnknown(pointerRegion));
            isByteSize = size == 1;
        } else {
            setTextOrHide(holder.textView7, null);
        }
        if (isByteSize || (format & 2) == 0) {
            setTextOrHide(holder.textView8, null);
        } else if (hasValue) {
            int bits = size * 8;
            long reversed = Long.reverseBytes(maskedValue) >> (64 - bits);
            if (size != 8) {
                /* the original dex builds the mask with a 64 bit shift
                   (shl-long): for a dword the distance is 32 and only
                   the long form yields 0xffffffff.  With the int shift
                   the distance is cut to five bits (1 << 32 == 1) and
                   the mask becomes 0 - the reversed hex of every dword
                   was shown as 0. */
                reversed &= (1L << bits) - 1;
            }
            setTextOrHide(holder.textView8, ToolsHelper11.getToHexString3(size * 2, reversed) + "r;");
        } else {
            setTextOrHide(holder.textView8, "?");
        }
        String stringText = null;
        if ((format & 4) != 0) {
            stringText = hasValue ? '\'' + toAsciiText(maskedValue, size) + "';" : "?";
        }
        setTextOrHide(holder.textView9, stringText);
        String utf16Text = null;
        if ((format & 8) != 0) {
            utf16Text = hasValue ? '\"' + decodeUtf16(maskedValue, size) + "\";" : "?";
        }
        setTextOrHide(holder.textView10, utf16Text);
    }

    private static AsmFailedHelper3 getArmDisassembler() {
        AsmFailedHelper3 disassembler = armDisassembler;
        if (disassembler == null) {
            disassembler = new AsmFailedHelper3();
            armDisassembler = disassembler;
        }
        return disassembler;
    }

    /** Text color for each format bit (code region colors for disassembly, type colors for numbers). */
    public static int[] getFormatColors() {
        if (formatColors != null) {
            return formatColors;
        }
        int codeColor = Tools.getD0(R.color.region_code);
        int[] colors = {-1, -1, -1, -1, codeColor, Tools.getD0(R.color.region_system_code), codeColor, NumberNameHelper.getTypeByte(4), NumberNameHelper.getTypeByte(16), NumberNameHelper.getTypeByte(64), NumberNameHelper.getTypeByte(2), NumberNameHelper.getTypeByte(1), NumberNameHelper.getTypeByte(32), NumberNameHelper.getTypeByte(8), org.vekendian.nexus.modules.NexusHost.x64Color()};
        formatColors = colors;
        return colors;
    }

    private int getRowCount() {
        short[] rows = this.filteredRows;
        return rows == null ? getRowsPerPage() : rows.length;
    }

    /** Value-type mask corresponding to the numeric formats enabled in the current format mask (cached). */
    private int getFormatTypes() {
        int format = this.valueFormat;
        if (format != this.cachedTypesFormat) {
            int[] typeByFormatBit = {0, 0, 0, 0, 4, 2, 4, 4, 16, 64, 2, 1, 32, 8, 0};
            int types = 0;
            for (int bit = 0; bit < 15; bit++) {
                if (((1 << bit) & format) != 0) {
                    types |= typeByFormatBit[bit];
                }
            }
            this.cachedTypesFormat = format;
            this.cachedFormatTypes = types;
        }
        return this.cachedFormatTypes;
    }

    private int highlightAddress(long address) {
        int position = getPositionOf(address);
        this.highlightedPosition = position;
        return position;
    }

    public static CharSequence[] getFormatNames() {
        return new CharSequence[]{DHelper.getF(R.string.format_hex), DHelper.getF(R.string.format_rhex), DHelper.getF(R.string.format_string), "UTF-16LE", Tools.getConfigNumberLocale(DHelper.getF(R.string.format_asm_opcodes), "ARM (x32)"), Tools.getConfigNumberLocale(DHelper.getF(R.string.format_asm_opcodes), "Thumb"), Tools.getConfigNumberLocale(DHelper.getF(R.string.format_asm_opcodes), "ARM (x64)"), DHelper.getF(R.string.type_dword), DHelper.getF(R.string.type_float), DHelper.getF(R.string.type_double), DHelper.getF(R.string.type_word), DHelper.getF(R.string.type_byte), DHelper.getF(R.string.type_qword), DHelper.getF(R.string.type_xor), Tools.getConfigNumberLocale(DHelper.getF(R.string.format_asm_opcodes), "X86_64")};
    }

    private View inflateServiceMemoryItem(ViewGroup parent) {
        View itemView = TabIndicatorHoloInflater.getInflate2(R.layout.service_memory_item, parent, false);
        HelperC3_2 holder = new HelperC3_2(itemView, this);
        holder.textView15 = (TextView) itemView.findViewById(R.id.value_dword);
        holder.textView16 = (TextView) itemView.findViewById(R.id.value_float);
        holder.textView17 = (TextView) itemView.findViewById(R.id.value_double);
        holder.textView18 = (TextView) itemView.findViewById(R.id.value_word);
        holder.textView19 = (TextView) itemView.findViewById(R.id.value_byte);
        holder.textView20 = (TextView) itemView.findViewById(R.id.value_qword);
        holder.textView21 = (TextView) itemView.findViewById(R.id.value_xor);
        return itemView;
    }

    private int pageOffset(long address) {
        return (int) (address & 8191);
    }

    private long getPageStart() {
        return this.pageStart;
    }

    /** Name of the memory region containing {@code address}; region names are cached per 4 KiB half-page. */
    private CharSequence getRegionName(long address) {
        CharSequence[] regionNames = this.pageRegionNames;
        long start = getPageStart();
        if (this.regionNamesPageStart != start) {
            this.regionNamesPageStart = start;
            for (int half = 0; half < regionNames.length; half++) {
                regionNames[half] = RegionList.getCharSequence((((long) half) * 4096) + start);
            }
        }
        for (int half = 0; half < regionNames.length; half++) {
            if (Tools.isT1(address, ((((long) (half + 1)) * 4096) + start) - 1)) {
                return regionNames[half];
            }
        }
        return "??";
    }

    /** log2 of the row width in bytes: 1 for byte format, 2 for word/Thumb, 4 otherwise (cached per format). */
    private int getRowShift() {
        int shift = this.cachedRowShift;
        int format = this.valueFormat;
        long cacheKey = 17179869184L | ((long) format);
        if (cacheKey != this.rowShiftCacheKey) {
            if ((format & 2048) != 0) {
                shift = 0;
            } else {
                shift = (format & 1056) != 0 ? 1 : 2;
            }
            this.cachedRowShift = shift;
            this.rowShiftCacheKey = cacheKey;
        }
        return shift;
    }

    private static CharSequence[] getFormatShortNames() {
        if (formatShortNames != null) {
            return formatShortNames;
        }
        CharSequence[] names = new CharSequence[15];
        names[0] = DHelper.getF(R.string.hex);
        names[1] = DHelper.getF(R.string.rhex);
        names[2] = "S";
        names[3] = "J";
        names[4] = "A";
        names[5] = "T";
        names[6] = "A8";
        names[7] = DHelper.getF(R.string.type_dword_short);
        names[8] = DHelper.getF(R.string.type_float_short);
        names[9] = DHelper.getF(R.string.type_double_short);
        names[10] = DHelper.getF(R.string.type_word_short);
        names[11] = DHelper.getF(R.string.type_byte_short);
        names[12] = DHelper.getF(R.string.type_qword_short);
        names[13] = DHelper.getF(R.string.type_xor_short);
        names[14] = "X64";
        int[] colors = getFormatColors();
        for (int i = 0; i < 15; i++) {
            names[i] = Tools.applySpan(names[i], colors[i]);
        }
        formatShortNames = names;
        return names;
    }

    /** Appends the value as {@code type} when aligned and enabled; returns the first matching size. */
    private int appendTypedValue(long address, long value, int currentSize, StringBuilder sb, int formatBit, int type, int size, int alignment) {
        if ((((long) (alignment - 1)) & address) != 0) {
            return currentSize;
        }
        if (((1 << formatBit) & this.valueFormat) == 0) {
            return currentSize;
        }
        sb.append(NumberNameHelper.getTrim(address, value, type));
        sb.append("\n");
        return currentSize == 0 ? size : currentSize;
    }

    /** Shows the value as {@code type} in {@code textView} when aligned and enabled; returns the first matching size. */
    private int showTypedValue(boolean hasValue, MainServiceHelper regionHelper, long address, long value, int currentSize, TextView textView, int formatBit, int type, int size, int alignment) {
        if ((((long) (alignment - 1)) & address) != 0 || ((1 << formatBit) & this.valueFormat) == 0) {
            setTextOrHide(textView, null);
            return currentSize;
        }
        String text;
        if (hasValue) {
            String valueText = NumberNameHelper.getTrim(address, value, type);
            MainServiceHelper2 offset = this.offsetInfo;
            regionHelper.handleNumberOfTrailing(address, type, offset);
            if (offset.flag2) {
                valueText = valueText + " (" + NumberNameHelper.getI(address, offset.longValue, type) + ')';
            }
            text = valueText + NumberNameHelper.getIntern(type) + ';';
        } else {
            text = "?";
        }
        setTextOrHide(textView, text);
        return currentSize == 0 ? size : currentSize;
    }

    /** Returns {gotoAddress, pageStart} for the previous ({@code next == false}) or next page. */
    private long[] getGotoRange(boolean next) {
        long gotoAddress;
        long start = getPageStart();
        if (next) {
            long nextPageStart = 8192 + start;
            gotoAddress = nextPageStart == 0 ? start + 8191 : nextPageStart;
            start = nextPageStart;
        } else {
            gotoAddress = start == 0 ? start : start - 1;
        }
        return new long[]{gotoAddress, start};
    }

    boolean isPageLoaded() {
        return this.loadedPageStart == getPageStart();
    }

    public void requestPage() {
        MainService.instance.runQ();
        MainService.instance.exitHelper.handleO(getPageStart(), 8196);
    }

    /** Receives the page bytes from the daemon; on any mismatch the page is cleared. */
    public void onPageData(GgNoopHelper6 reader) {
        long start = getPageStart();
        try {
            reader.runPosition();
            long offset = reader.getLong();
            int size = reader.getInt();
            if (offset != start) {
                throw new RuntimeException("Offset mismatch: " + offset + " (" + Long.toHexString(offset).toUpperCase(Locale.US) + ") != " + start + " (" + Long.toHexString(start).toUpperCase(Locale.US) + ")");
            }
            if (size < 8192) {
                throw new RuntimeException("Size mismatch: " + size + " (" + Integer.toHexString(size).toUpperCase(Locale.US) + ") != " + 8192 + " (" + Integer.toHexString(8192).toUpperCase(Locale.US) + ")");
            }
            reader.handleArray2(this.pageBytes, 0, size);
            this.loadedPageStart = start;
            MainService.instance.listView4.post(new MemoryEditorRefreshTask(this));
        } catch (RuntimeException e) {
            // Also covers UncheckedIOException from the reader.
            WriteHelper.getS("Failed load data to memory editor", e);
            Arrays.fill(this.pageBytes, (byte) 0);
        }
    }

    public void reload() {
        requestPage();
    }

    public void goToAddress(long address, int scrollOffset) {
        long addressPage = (-8192) & address;
        if (addressPage != this.pageStart) {
            this.pageStart = addressPage;
            Arrays.fill(this.checkedPositions, false);
            notifyDataSetChanged();
        }
        Tools.handlePost(MainService.instance.listView4, highlightAddress(address), scrollOffset);
    }

    void refreshRows() {
        syncCheckedPositions();
        super.notifyDataSetChanged();
    }

    void setValueFormat(int format) {
        if (format == this.valueFormat) {
            return;
        }
        int oldShift = getRowShift();
        ToolsHelper scrollState = Tools.getChildAt2(MainService.instance.listView4);
        long firstAddress = getAddressAt(scrollState.intValue);
        int highlighted = this.highlightedPosition;
        long highlightedAddress = highlighted < 0 ? -1L : getAddressAt(highlighted);
        this.valueFormat = format;
        new ToolsHelper7().getPutInt("memory-editor-format", this.valueFormat, -32383).commit();
        notifyDataSetChanged();
        if (oldShift != getRowShift()) {
            scrollState.intValue = getPositionOf(firstAddress);
            Tools.handleListView(MainService.instance.listView4, scrollState);
            if (this.highlightedPosition >= 0) {
                this.highlightedPosition = getPositionOf(highlightedAddress);
            }
        }
        MainService.instance.textView9.setText(getFormatSummary());
    }

    /** Shows the value-format multi-choice dialog for the memory editor or (on the saved tab) the saved list. */
    public void showFormatDialog() {
        boolean forSavedList = MainService.instance.getCurrentTab2() == 3;
        CharSequence[] allNames = getFormatNames();
        CharSequence[] shortNames = getFormatShortNames();
        int[] colors = getFormatColors();
        int[] order = forSavedList
                ? new int[]{0, 1, 2, 3, 4, 5, 6, 14}
                : new int[]{0, 1, 2, 3, 4, 5, 6, 14, 7, 8, 9, 10, 11, 12, 13};
        int format = forSavedList ? SavedListAdapter.savedListFormat : this.valueFormat;
        CharSequence[] formatNames = new CharSequence[order.length];
        boolean[] checkedItems = new boolean[order.length];
        for (int pos = 0; pos < order.length; pos++) {
            int bit = order[pos];
            formatNames[pos] = Tools.applySpan(shortNames[bit] + ": " + allNames[bit], colors[bit]);
            checkedItems[pos] = ((1 << bit) & format) != 0;
        }
        FormatDialogApplyListener listener = new FormatDialogApplyListener(this, forSavedList, checkedItems, order);
        KeyboardHelper.handleBuilder(KeyboardHelper.getBuilder2(Tools.getContext3()).setCustomTitle(Tools.getView2(R.string.value_format)).setMultiChoiceItems(formatNames, checkedItems, new FormatChoiceToggleListener(this, checkedItems)).setPositiveButton(DHelper.getF(R.string.yes), listener).setNeutralButton(DHelper.getF(R.string.reset_button), listener).setNegativeButton(DHelper.getF(R.string.no), (DialogInterface.OnClickListener) null));
    }

    public void refreshRegionNames() {
        long start = getPageStart();
        this.regionNamesPageStart = start;
        boolean changed = false;
        for (int half = 0; half < this.pageRegionNames.length; half++) {
            CharSequence regionName = RegionList.getCharSequence((((long) half) * 4096) + start);
            if (!regionName.equals(this.pageRegionNames[half])) {
                this.pageRegionNames[half] = regionName;
                changed = true;
            }
        }
        if (changed) {
            notifyDataSetChanged();
        }
    }

    public long getAddressAt(int position) {
        return rowToAddress(getRowAt(position - 1));
    }

    public boolean[] getCheckedPositions() {
        return this.checkedPositions;
    }

    @Override
    public int getCount() {
        return getRowCount() + 2;
    }

    @Override
    public Filter getFilter() {
        if (this.filter == null) {
            this.filter = new MemoryEditorFilter(this, null);
        }
        return this.filter;
    }

    @Override
    public Object getItem(int position) {
        if (position == 0 || position == getCount() - 1) {
            long[] range = getGotoRange(position != 0);
            return new HelperV0(range[0], range[1]);
        }
        long address = getAddressAt(position);
        int type = NumberNameHelper.getS(address, false) & getFormatTypes();
        if (type == 0) {
            type = NumberNameHelper.getS(address, true);
        }
        return new NumberNameHelper(address, this.pageBuffer.getLong(pageOffset(address)), type);
    }

    @Override
    public long getItemId(int position) {
        return getAddressAt(position);
    }

    @Override
    public int getPositionForSection(int sectionIndex) {
        return getPositionOf(this.pageStart + (((long) sectionIndex) * 256));
    }

    @Override
    public int getSectionForPosition(int position) {
        int section = (int) ((getAddressAt(position) - getPageStart()) / 256);
        if (section < 0) {
            section = 0;
        }
        return section >= 32 ? 31 : section;
    }

    @Override
    public Object[] getSections() {
        Object[] sections = new Object[32];
        for (int section = 0; section < 32; section++) {
            sections[section] = NumberNameHelper.getG(this.pageStart + (((long) section) * 256), 4);
        }
        return sections;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        if (convertView == null || !(convertView.getTag() instanceof HelperC3_2)) {
            convertView = inflateServiceMemoryItem(parent);
        }
        HelperC3_2 holder = (HelperC3_2) convertView.getTag();
        if (holder.isConfiguration()) {
            convertView = inflateServiceMemoryItem(parent);
            holder = (HelperC3_2) convertView.getTag();
        }
        bindRow(holder, position);
        return convertView;
    }

    @Override
    public boolean hasStableIds() {
        return false;
    }

    public ToolsClickListener getFilterAction() {
        if (this.filterAction == null) {
            this.filterAction = new MemoryFilterAction(this);
        }
        return this.filterAction;
    }

    @Override
    public void notifyDataSetChanged() {
        getFilter().filter(this.text);
        refreshRows();
    }

    @Override
    public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
        AddrItemRegionHelper holder = (AddrItemRegionHelper) buttonView.getTag();
        if (holder == null) {
            return;
        }
        try {
            this.checkedPositions[holder.intValue2] = isChecked;
            MainService.instance.runP1();
        } catch (IndexOutOfBoundsException e) {
            WriteHelper.getL("ArrayAdapter onCheckedChanged failed", e);
        }
        holder.handleBackgroundColor(isChecked, this.highlightedPosition);
    }

    public int getPositionOf(long address) {
        return findFilteredRowIndex((int) ((address - getPageStart()) >> getRowShift())) + 1;
    }

    /** Value types of the selected rows; narrowed to the single shown numeric format when that option is on. */
    public int getSelectedTypes(boolean[] selected, SparseIntArray typeCounts) {
        int length = selected.length - 1;
        int types = 0;
        for (int position = 1; position < length; position++) {
            if (selected[position]) {
                types |= NumberNameHelper.getT(getAddressAt(position), false, typeCounts);
            }
        }
        if ((Config.intValue2 & 1024) == 0) {
            return types;
        }
        int formatTypes = getFormatTypes();
        if (Integer.bitCount(formatTypes) != 1) {
            return types;
        }
        int shownTypes = formatTypes & types;
        return shownTypes == 0 ? types : shownTypes;
    }

    public long rowToAddress(long row) {
        return (row << getRowShift()) + getPageStart();
    }

    int getRowsPerPage() {
        return PAGE_SIZE >> getRowShift();
    }

    /** Plain-text rendering of a row in all enabled formats, used for filtering. */
    String getRowText(AsmFailedHelper3 disassembler, int[] opcodeTable, int row) {
        if (!isPageLoaded()) {
            return "";
        }
        long address = rowToAddress(row);
        long value = this.pageBuffer.getLong(pageOffset(address));
        StringBuilder sb = new StringBuilder();
        int size = appendTypedValue(address, value, 0, sb, 9, 64, 8, 4);
        size = appendTypedValue(address, value, size, sb, 12, 32, 8, 4);
        size = appendTypedValue(address, value, size, sb, 8, 16, 4, 4);
        size = appendTypedValue(address, value, size, sb, 7, 4, 4, 4);
        size = appendTypedValue(address, value, size, sb, 13, 8, 4, 4);
        size = appendTypedValue(address, value, size, sb, 10, 2, 2, 2);
        size = appendTypedValue(address, value, size, sb, 11, 1, 1, 1);
        if (size == 0) {
            size = 1 << getRowShift();
        }
        boolean isByteSize = false;
        if ((this.valueFormat & 1) != 0) {
            if (size != 8) {
                value &= (1L << (size * 8)) - 1;
            }
            sb.append(ToolsHelper11.getToHexString3(size * 2, value));
            sb.append("\n");
            isByteSize = size == 1;
        }
        long maskedValue = value;
        if (!isByteSize && (this.valueFormat & 2) != 0) {
            int bits = size * 8;
            long reversed = Long.reverseBytes(maskedValue) >> (64 - bits);
            if (size != 8) {
                reversed &= (1L << bits) - 1;
            }
            sb.append(ToolsHelper11.getToHexString3(size * 2, reversed));
            sb.append("\n");
        }
        if ((this.valueFormat & 4) != 0) {
            sb.append(toAsciiText(maskedValue, size));
            sb.append("\n");
        }
        if ((this.valueFormat & 8) != 0) {
            sb.append(decodeUtf16(maskedValue, size));
            sb.append("\n");
        }
        if ((this.valueFormat & 16) != 0) {
            sb.append(AsmFailedHelper3.getReplace(disassembler, address, maskedValue));
            sb.append("\n");
        }
        if ((this.valueFormat & 32) != 0) {
            sb.append(AsmFailedHelper3.getReplace2(disassembler, address, maskedValue));
            sb.append("\n");
        }
        if ((this.valueFormat & 64) != 0) {
            AsmFailedHelper.getGgPart1(opcodeTable, address, (int) maskedValue, sb);
            sb.append("\n");
        }
        return sb.toString();
    }

    public static class HelperC3_2 extends AddrItemRegionHelper {
        public TextView textView15;
        public TextView textView16;
        public TextView textView17;
        public TextView textView18;
        public TextView textView19;
        public TextView textView20;
        public TextView textView21;

        public HelperC3_2(View view, AddrItemCheckedChangeListener listener) {
            super(view, listener);
        }
    }

    static class MemoryRowLayout {

        int rowShift;

        short[] sArr3;

        private MemoryRowLayout(int shift, short[] rows) {
            this.rowShift = shift;
            this.sArr3 = rows;
        }

        MemoryRowLayout(int shift, short[] rows, MemoryEditorRefreshTask unused) {
            this(shift, rows);
        }
    }

    /** Records checkbox toggles of the value-format dialog into the shared checked-items array. */
    static class FormatChoiceToggleListener implements DialogInterface.OnMultiChoiceClickListener {

        final boolean[] zArr2;

        final MemoryEditorAdapter n1Var2;

        FormatChoiceToggleListener(MemoryEditorAdapter adapter, boolean[] checkedItems) {
            this.n1Var2 = adapter;
            this.zArr2 = checkedItems;
        }

        @Override
        public void onClick(DialogInterface dialog, int which, boolean isChecked) {
            this.zArr2[which] = isChecked;
        }
    }

    /**
     * Applies the value-format dialog: "yes" builds the format mask from the checked items, "reset" restores
     * the default; the result goes to the saved list or the memory editor.
     */
    static class FormatDialogApplyListener implements DialogInterface.OnClickListener {

        final boolean flag;

        final boolean[] zArr2;

        final int[] bits;

        final MemoryEditorAdapter n1Var2;

        FormatDialogApplyListener(MemoryEditorAdapter adapter, boolean forSavedList, boolean[] checkedItems, int[] bits) {
            this.n1Var2 = adapter;
            this.flag = forSavedList;
            this.zArr2 = checkedItems;
            this.bits = bits;
        }

        @Override
        public void onClick(DialogInterface dialog, int which) {
            boolean forSavedList = this.flag;
            int mask = forSavedList ? 0 : -32383;
            if (which == DialogInterface.BUTTON_POSITIVE) {
                boolean[] checkedItems = this.zArr2;
                for (int pos = 0; pos < checkedItems.length; pos++) {
                    int bit = this.bits[pos];
                    mask = checkedItems[pos] ? mask | (1 << bit) : mask & (~(1 << bit));
                }
            }
            if (forSavedList) {
                SavedListAdapter.setSavedListFormat(mask);
                return;
            }
            // The memory editor needs at least one visible format; fall back to UTF-16.
            int visible = 0;
            for (int bit : this.bits) {
                visible |= 1 << bit;
            }
            if ((visible & mask) == 0) {
                mask |= 8;
            }
            this.n1Var2.setValueFormat(mask);
        }
    }

    static class MemoryEditorFilter extends Filter {

        AsmFailedHelper3 asmFailedHelper3;

        int[] arm64OpcodeTable;

        final MemoryEditorAdapter n1Var2;

        private MemoryEditorFilter(MemoryEditorAdapter adapter) {
            this.n1Var2 = adapter;
            this.asmFailedHelper3 = null;
            this.arm64OpcodeTable = null;
        }

        MemoryEditorFilter(MemoryEditorAdapter adapter, MemoryEditorRefreshTask unused) {
            this(adapter);
        }

        private String getReplace(String text) {
            return text.toLowerCase(Locale.US).replace(TextHelper.text, "");
        }

        @Override
        protected Filter.FilterResults performFiltering(CharSequence constraint) {
            AsmFailedHelper3 asmHelper;
            Filter.FilterResults filterResults = new Filter.FilterResults();
            int[] intArray = null;
            filterResults.values = null;
            try {
                boolean caseInsensitive = (this.n1Var2.valueFormat & 12) == 0;
                if (constraint != null && constraint.length() > 0 && this.n1Var2.isPageLoaded()) {
                    String query = constraint.toString();
                    if (caseInsensitive) {
                        query = getReplace(query);
                    }
                    String regex = Tools.getReplace2(query);
                    WriteHelper.getD("Filter: '" + regex + '\'');
                    Pattern pattern = Pattern.compile(regex, 8);
                    if ((this.n1Var2.valueFormat & 48) == 0) {
                        asmHelper = null;
                    } else {
                        asmHelper = this.asmFailedHelper3;
                        if (asmHelper == null) {
                            asmHelper = new AsmFailedHelper3();
                            this.asmFailedHelper3 = asmHelper;
                        }
                    }
                    if ((this.n1Var2.valueFormat & 64) != 0 && (intArray = this.arm64OpcodeTable) == null) {
                        intArray = AsmFailedHelper.getArray();
                        this.arm64OpcodeTable = intArray;
                    }
                    int rowCount = (short) this.n1Var2.getRowsPerPage();
                    short[] matchingRows = new short[rowCount];
                    int newLength = 0;
                    for (short row = 0; row < rowCount; row = (short) (row + 1)) {
                        String rowText = this.n1Var2.getRowText(asmHelper, intArray, row);
                        if (caseInsensitive) {
                            rowText = getReplace(rowText);
                        }
                        if (pattern.matcher(rowText).find()) {
                            matchingRows[newLength] = row;
                            newLength++;
                        }
                    }
                    filterResults.values = Arrays.copyOf(matchingRows, newLength);
                }
            } catch (Throwable e) {
                WriteHelper.getG("Failed filter", e);
                LastRunFailedHelper.getConfigAcceleration(Thread.currentThread(), e, false);
            }
            return filterResults;
        }

        @Override
        protected void publishResults(CharSequence constraint, Filter.FilterResults results) {
            MemoryEditorAdapter adapter = this.n1Var2;
            adapter.filteredRows = (short[]) results.values;
            adapter.refreshRows();
        }
    }

    /**
     * "Filter" toolbar action of the memory editor: shows the regex filter dialog (with "^"/"$" anchor
     * checkboxes and an external-keyboard toggle) and applies the entered filter to the adapter.
     */
    static class MemoryFilterAction extends ToolsClickListener implements DialogInterface.OnClickListener, CompoundButton.OnCheckedChangeListener, TextWatcher {

        private WeakReference filterEditRef;

        private WeakReference startsCheckBoxRef;
        private WeakReference endsCheckBoxRef;
        boolean useExternalKeyboard;
        final MemoryEditorAdapter n1Var2;

        public MemoryFilterAction(MemoryEditorAdapter adapter) {
            super(R.string.filter, R.drawable.ic_filter_white_24dp);
            this.n1Var2 = adapter;
            this.filterEditRef = new WeakReference(null);
            this.startsCheckBoxRef = new WeakReference(null);
            this.endsCheckBoxRef = new WeakReference(null);
            this.useExternalKeyboard = false;
        }

        @Override
        public void afterTextChanged(Editable s) {
            String filterText = s.toString();
            CheckBox startsCheckBox = (CheckBox) this.startsCheckBoxRef.get();
            if (startsCheckBox == null) {
                return;
            }
            startsCheckBox.setChecked(filterText.indexOf('^') != -1);
            CheckBox endsCheckBox = (CheckBox) this.endsCheckBoxRef.get();
            if (endsCheckBox == null) {
                return;
            }
            endsCheckBox.setChecked(filterText.indexOf('$') != -1);
        }

        @Override
        public void beforeTextChanged(CharSequence s, int start, int count, int after) {
        }

        @Override
        public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
            if (buttonView == null) {
                return;
            }
            EditText editText = (EditText) this.filterEditRef.get();
            if (editText == null) {
                return;
            }
            int id = buttonView.getId();
            if (id == R.id.ends) {
                toggleAnchor(editText, "$", false, isChecked);
                return;
            }
            if (id == R.id.external) {
                this.useExternalKeyboard = isChecked;
                View.OnFocusChangeListener onFocusChangeListener = editText.getOnFocusChangeListener();
                if (onFocusChangeListener != null) {
                    onFocusChangeListener.onFocusChange(editText, true);
                }
                return;
            }
            if (id == R.id.starts) {
                toggleAnchor(editText, "^", true, isChecked);
            }
        }

        /** Adds the regex anchor at the start or end of the filter text, or removes its first occurrence. */
        private static void toggleAnchor(EditText editText, String anchor, boolean atStart, boolean add) {
            String filterText = editText.getText().toString();
            if (filterText.contains(anchor) == add) {
                return;
            }
            if (add) {
                int insertAt = atStart ? 0 : filterText.length();
                editText.getText().replace(insertAt, insertAt, anchor);
                return;
            }
            int anchorIndex = filterText.indexOf(anchor);
            editText.getText().replace(anchorIndex, anchorIndex + 1, "");
        }

        @Override
        public void onClick(DialogInterface dialog, int which) {
            String filterText = "";
            if (which == DialogInterface.BUTTON_POSITIVE) {
                EditText editText = (EditText) this.filterEditRef.get();
                if (editText == null) {
                    return;
                }
                filterText = editText.getText().toString();
                if (filterText.length() > 0) {
                    ClickEditHelper.handleB(filterText, this.useExternalKeyboard ? 2 : 1);
                }
            }
            this.n1Var2.text = filterText;
            TextView filterLabel = MainService.instance.textView8;
            String label = filterText.length() > 0 ? Tools.getN1(R.string.filter) + ": " + filterText : DHelper.getF(R.string.no_filter);
            filterLabel.setText(label);
            this.n1Var2.notifyDataSetChanged();
        }

        @Override
        public void onClick(View v) {
            if (v != null && v.getId() == R.id.message) {
                KeyboardHelper.handleBuilder(KeyboardHelper.getBuilder().setMessage(DHelper.getF(R.string.examples) + ":\n" + DHelper.getF(R.string.memory_filter_examples)).setPositiveButton(DHelper.getF(R.string.help), new MemoryFilterHelpClickListener(this)).setNegativeButton(DHelper.getF(R.string.cancel), (DialogInterface.OnClickListener) null));
                return;
            }
            View filterView = TabIndicatorHoloInflater.getInflate(R.layout.memory_filter, null);
            TextView messageView = (TextView) filterView.findViewById(R.id.message);
            Tools.handleIcInformationWhite(messageView);
            messageView.setOnClickListener(this);
            CheckBox externalKeyboardCheckBox = (CheckBox) filterView.findViewById(R.id.external);
            externalKeyboardCheckBox.setChecked(this.useExternalKeyboard);
            externalKeyboardCheckBox.setText(DHelper.getF(R.string.keyboard_external));
            externalKeyboardCheckBox.setOnCheckedChangeListener(this);
            CheckBox startsCheckBox = (CheckBox) filterView.findViewById(R.id.starts);
            startsCheckBox.setOnCheckedChangeListener(this);
            this.startsCheckBoxRef = new WeakReference(startsCheckBox);
            CheckBox endsCheckBox = (CheckBox) filterView.findViewById(R.id.ends);
            endsCheckBox.setOnCheckedChangeListener(this);
            this.endsCheckBoxRef = new WeakReference(endsCheckBox);
            String currentFilter = this.n1Var2.text;
            if (currentFilter == null) {
                currentFilter = "";
            }
            MemoryFilterFocusListener focusListener = new MemoryFilterFocusListener(this);
            EditText editText = (EditText) filterView.findViewById(R.id.filter);
            editText.setText(currentFilter);
            editText.setDataType(3);
            Tools.showMemoryRange(editText, focusListener);
            editText.addTextChangedListener(this);
            this.filterEditRef = new WeakReference(editText);
            afterTextChanged(editText.getText());
            ((HexConverter) filterView.findViewById(R.id.number_converter)).setTag(editText);
            filterView.setTag(new InternalKeyboardHelper(15));
            KeyboardHelper.applyOnEditorAction(KeyboardHelper.getBuilder().setView(InternalKeyboard.getView2(filterView)).setPositiveButton(R.string.ok, this).setNegativeButton(R.string.cancel, (DialogInterface.OnClickListener) null).setNeutralButton(R.string.clear, this).create(), editText);
        }

        @Override
        public void onTextChanged(CharSequence s, int start, int before, int count) {
        }

        /** Focus listener of the memory filter field: uses the system keyboard when "external keyboard" is checked. */
        static class MemoryFilterFocusListener extends InternalKeyboardFocusChangeListener2 {

            final MemoryFilterAction filterAction;

            MemoryFilterFocusListener(MemoryFilterAction filterWatcher) {
                this.filterAction = filterWatcher;
            }

            @Override
            protected boolean isView(View view, boolean hasFocus) {
                return this.filterAction.useExternalKeyboard;
            }
        }

        /** Opens the help page about memory editor filters. */
        static class MemoryFilterHelpClickListener implements DialogInterface.OnClickListener {

            final MemoryFilterAction n1_d2;

            MemoryFilterHelpClickListener(MemoryFilterAction filterWatcher) {
                this.n1_d2 = filterWatcher;
            }

            @Override
            public void onClick(DialogInterface dialog, int which) {
                SettingsListAdapter.showHelpTopic(R.string.help_memory_filter);
            }
        }

    }

    /** Posts {@code notifyDataSetChanged()} of the memory editor adapter to the UI thread after a page load. */
    static class MemoryEditorRefreshTask implements Runnable {

        final MemoryEditorAdapter n1Var2;

        MemoryEditorRefreshTask(MemoryEditorAdapter adapter) {
            this.n1Var2 = adapter;
        }

        @Override
        public void run() {
            this.n1Var2.notifyDataSetChanged();
        }
    }

}
