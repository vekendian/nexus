package org.vekendian.nexus.ui.listener;

import android.content.DialogInterface;
import android.view.View;
import android.widget.AdapterView;

import org.vekendian.nexus.R;

import java.util.ArrayList;
import java.util.List;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.ViewGroup;
import android.widget.TextView;

import org.vekendian.nexus.config.Config;
import org.vekendian.nexus.core.AsmFailedHelper;
import org.vekendian.nexus.core.AsmFailedHelper3;
import org.vekendian.nexus.core.DHelper;
import org.vekendian.nexus.core.KeyboardHelper;
import org.vekendian.nexus.core.NumberNameHelper;
import org.vekendian.nexus.core.NumberNameHelper4;
import org.vekendian.nexus.core.WriteHelper;
import org.vekendian.nexus.service.MainService;
import org.vekendian.nexus.ui.adapter.IconArrayAdapter;
import org.vekendian.nexus.ui.adapter.SavedListAdapter;
import org.vekendian.nexus.ui.adapter.SearchResultsAdapter;
import org.vekendian.nexus.ui.view.RegionList;
import org.vekendian.nexus.util.Tools;
import org.vekendian.nexus.util.ToolsHelperProcessName;


/**
 * Long-press context menu of result/saved/memory list items: offset calculator, pointer search, go to
 * address/pointer/branch target, allocate page, copy address/value/hex/opcode and change address.
 */
public class ItemContextMenu implements AdapterView.OnItemLongClickListener {

    /** Branch target reported by the disassembler while an opcode is being decoded (0 when there is none). */
    private static final ThreadLocal<Long> BRANCH_TARGET = new ThreadLocal<>();

    private static final String ARM32 = "ARM (x32)";
    private static final String THUMB = "Thumb";
    private static final String ARM64 = "ARM (x64)";

    final int intValue;

    /** Types offered for "copy value"; 0 stands for the item's own type. */
    private final int[] copyValueTypes;

    private final String[] valueTexts;

    private final String[] hexTexts;

    private final String[] reversedHexTexts;

    public ItemContextMenu(int listType) {
        this.intValue = listType;
        int[] types = {0, 4, 16, 64, 2, 1, 32, 8};
        this.copyValueTypes = types;
        this.valueTexts = new String[types.length];
        this.hexTexts = new String[types.length];
        this.reversedHexTexts = new String[types.length];
    }

    public static long getB(long target) {
        BRANCH_TARGET.set(target);
        return target;
    }

    private static void addAction(List<String> actionArgs, List<String> labels, List<Integer> icons, String actionArg, String label, int icon) {
        actionArgs.add(actionArg);
        labels.add(label);
        icons.add(icon);
    }

    private static boolean isUnmappedPage(long page) {
        return page != 0 && RegionList.getRegionListPointer(page) == null;
    }

    @Override
    public boolean onItemLongClick(AdapterView parent, View view, int position, long id) {
        Object itemAtPosition = parent.getItemAtPosition(position);
        if (!(itemAtPosition instanceof NumberNameHelper)) {
            return false;
        }
        NumberNameHelper clickedItem = (NumberNameHelper) itemAtPosition;
        NumberNameHelper4 item = new NumberNameHelper4(clickedItem);
        String addressText = item.getF();
        long address = item.longValue;
        int flags = item.intValue;
        int type = flags & 127;
        long value = item.longValue2;
        ToolsHelperProcessName processInfo = MainService.instance.z1_d3;
        int size = intValue == 3 ? 8 : NumberNameHelper.getE(type);
        long misalignment = 3 & address;
        int pointerCount;
        if (misalignment != 0 || size < 4) {
            pointerCount = 0;
        } else if (processInfo == null || !processInfo.flag4 || size != 8 || (0xFFFFFFFF00000000L & value) == 0) {
            pointerCount = 1;
        } else {
            pointerCount = 2;
        }
        // Hex variants are offered for integer types only (byte, word, dword, xor, qword).
        boolean offerHex = (flags & 47) != 0;
        ArrayList<String> actionArgs = new ArrayList<>();
        ArrayList<String> labels = new ArrayList<>();
        ArrayList<Integer> icons = new ArrayList<>();
        addAction(actionArgs, labels, icons, addressText, DHelper.getF(R.string.offset_calculator), R.drawable.ic_calculator_white_24dp);
        addAction(actionArgs, labels, icons, addressText, DHelper.getF(R.string.help_pointer_search_title), R.drawable.ic_pointer_white_24dp);
        addAction(actionArgs, labels, icons, addressText, DHelper.getF(R.string.search_nearby), R.drawable.ic_search_nearby_white_24dp);
        if (parent != MainService.instance.listView4) {
            addAction(actionArgs, labels, icons, addressText, DHelper.getF(R.string.goto_address) + ' ' + addressText, R.drawable.ic_forward_white_24dp);
        }
        // The value read as a 32-bit and, on 64-bit processes, a 64-bit pointer.
        for (int pointerIndex = 0; pointerIndex < pointerCount; pointerIndex++) {
            int pointerType = pointerIndex == 0 ? 4 : 32;
            String targetText = NumberNameHelper.getM(address, value, pointerType);
            addAction(actionArgs, labels, icons, targetText, DHelper.getF(R.string.goto_pointer) + ' ' + targetText, R.drawable.ic_forward_white_24dp);
            long pointerPage = value & -4096;
            if (isUnmappedPage(pointerPage)) {
                String pageText = NumberNameHelper.getM(address, pointerPage, pointerType);
                addAction(actionArgs, labels, icons, pageText, Tools.getN1(R.string.allocate_page) + ": " + pageText, R.drawable.ic_code_braces_white_24dp);
            }
        }
        long page = address & -4096;
        if (isUnmappedPage(page)) {
            String pageText = NumberNameHelper.getG(page, 4);
            addAction(actionArgs, labels, icons, pageText, Tools.getN1(R.string.allocate_page) + ": " + pageText, R.drawable.ic_code_braces_white_24dp);
        }
        addAction(actionArgs, labels, icons, addressText, DHelper.getF(R.string.copy_address) + ' ' + addressText, R.drawable.ic_content_copy_white_24dp);
        int currentTab = MainService.instance.getCurrentTab2();
        int disasmFlags;
        if (currentTab == 2) {
            disasmFlags = SearchResultsAdapter.resultsFormat;
        } else if (currentTab == 4) {
            disasmFlags = MainService.instance.serviceMemoryItemAdapter.valueFormat;
        } else {
            disasmFlags = currentTab == 3 ? SavedListAdapter.savedListFormat : 0;
        }
        String arm32Opcode = null;
        String thumbOpcode = null;
        String arm64Opcode = null;
        if (disasmFlags != 0) {
            // NOTE: kept as decompiled: the index advances by two after a decoded architecture, so after
            // ARM (x32) the Thumb decoding is skipped, and after Thumb the ARM (x64) decoding is skipped.
            int arch = 0;
            while (arch < 3) {
                boolean enabled = (arch != 0 || (misalignment == 0 && (disasmFlags & 16) != 0))
                        && (arch != 1 || ((address & 1) == 0 && (disasmFlags & 32) != 0))
                        && (arch != 2 || (misalignment == 0 && (disasmFlags & 64) != 0));
                if (enabled) {
                    BRANCH_TARGET.set(0L);
                    if (arch == 0) {
                        arm32Opcode = AsmFailedHelper3.getReplace(null, address, value);
                    }
                    if (arch == 1) {
                        thumbOpcode = AsmFailedHelper3.getReplace2(null, address, value);
                    }
                    if (arch == 2) {
                        arm64Opcode = AsmFailedHelper.getGgPart1(AsmFailedHelper.getArray(), address, (int) value, new StringBuilder()).toString();
                    }
                    long branchTarget = BRANCH_TARGET.get();
                    if (branchTarget != 0) {
                        String archPrefix = archName(arch) + ": ";
                        String targetText = NumberNameHelper.getG(branchTarget, 4);
                        addAction(actionArgs, labels, icons, targetText, archPrefix + DHelper.getF(R.string.goto_address) + ' ' + targetText, R.drawable.ic_forward_white_24dp);
                        addAction(actionArgs, labels, icons, targetText, archPrefix + DHelper.getF(R.string.copy_address) + ' ' + targetText, R.drawable.ic_content_copy_white_24dp);
                        long targetPage = branchTarget & -4096;
                        if (isUnmappedPage(targetPage)) {
                            String targetPageText = NumberNameHelper.getG(targetPage, 4);
                            addAction(actionArgs, labels, icons, targetPageText, archPrefix + Tools.getN1(R.string.allocate_page) + ": " + targetPageText, R.drawable.ic_code_braces_white_24dp);
                        }
                    }
                    arch++;
                }
                arch++;
            }
        }
        String x86Opcode = null;
        if ((disasmFlags & 0x4000) != 0) {
            x86Opcode = org.vekendian.nexus.disasm.X86Disasm.disasmLong(address, value);
        }
        int valueCount = collectValueTexts(address, value, type, offerHex);
        for (int i = 0; i < valueCount; i++) {
            addAction(actionArgs, labels, icons, valueTexts[i], DHelper.getF(R.string.copy_value) + ' ' + valueTexts[i], R.drawable.ic_content_copy_white_24dp);
            String hexText = hexTexts[i];
            if (offerHex && hexText != null) {
                addAction(actionArgs, labels, icons, hexText, DHelper.getF(R.string.copy_hex_value) + ' ' + hexTexts[i], R.drawable.ic_content_copy_white_24dp);
                addAction(actionArgs, labels, icons, reversedHexTexts[i], DHelper.getF(R.string.copy_rhex_value) + ' ' + reversedHexTexts[i], R.drawable.ic_content_copy_white_24dp);
            }
        }
        String[] opcodes = {arm32Opcode, thumbOpcode, arm64Opcode, x86Opcode};
        for (int arch = 0; arch < 4; arch++) {
            String disassembly = opcodes[arch];
            if (disassembly == null) {
                continue;
            }
            // Drop the trailing ";" comment of the disassembly.
            String opcode = disassembly.trim();
            int commentStart = opcode.indexOf(';');
            if (commentStart != -1) {
                opcode = opcode.substring(0, commentStart).trim();
            }
            if (opcode.length() > 0) {
                addAction(actionArgs, labels, icons, opcode, Tools.getConfigNumberLocale(DHelper.getF(R.string.copy_opcode), archName(arch)) + ' ' + opcode, R.drawable.ic_content_copy_white_24dp);
            }
        }
        if (parent == MainService.instance.listView3) {
            addAction(actionArgs, labels, icons, addressText, DHelper.getF(R.string.change_address_type), R.drawable.ic_cursor_mover_white_24dp);
        }
        KeyboardHelper.handleBuilder(KeyboardHelper.getBuilder2(Tools.getContext3())
                .setAdapter(new ItemContextListItemAdapter_2(this, MainService.context, labels, icons), new ItemContextFromContextClickListener_2(this, icons, actionArgs, clickedItem))
                .setNegativeButton(DHelper.getF(R.string.cancel), null));
        return true;
    }

    private static String archName(int arch) {
        if (arch == 0) {
            return ARM32;
        }
        if (arch == 1) {
            return THUMB;
        }
        if (arch == 2) {
            return ARM64;
        }
        return arch == 3 ? "X86_64" : null;
    }

    /**
     * Fills {@link #valueTexts} (and, when {@code offerHex}, the hex arrays) with the distinct renderings of the
     * value in the item's type and in every type it is flagged with; returns how many were collected.
     */
    private int collectValueTexts(long address, long value, int type, boolean offerHex) {
        int count = 0;
        for (int copyType : copyValueTypes) {
            if (copyType != 0 && (type & copyType) == 0) {
                continue;
            }
            int displayType = copyType == 0 ? type : copyType;
            String text = NumberNameHelper.getTrim(address, value, displayType);
            boolean duplicate = false;
            for (int i = 0; i < count; i++) {
                if (valueTexts[i].equals(text)) {
                    duplicate = true;
                    break;
                }
            }
            if (duplicate) {
                continue;
            }
            valueTexts[count] = text;
            if (offerHex) {
                // No hex variants for float and double.
                boolean integerType = (displayType & -81) != 0;
                hexTexts[count] = integerType ? NumberNameHelper.getM(address, value, displayType) : null;
                reversedHexTexts[count] = integerType ? NumberNameHelper.getP(address, value, displayType) : null;
            }
            count++;
        }
        return count;
    }

    /** Runs the item context menu entry picked by the user; the entry's icon identifies the action. */
    static class ItemContextFromContextClickListener_2 implements DialogInterface.OnClickListener {

        final List list2;

        final ArrayList arrayList2;

        final NumberNameHelper cVar2;

        final ItemContextMenu itemContextMenu2;

        ItemContextFromContextClickListener_2(ItemContextMenu menu, List icons, ArrayList actionArgs, NumberNameHelper item) {
            this.itemContextMenu2 = menu;
            this.list2 = icons;
            this.arrayList2 = actionArgs;
            this.cVar2 = item;
        }

        /** Address of the clicked item when the menu belongs to the memory editor (list type 3), otherwise null. */
        private Long getContextAddress() {
            NumberNameHelper item = this.cVar2;
            if (this.itemContextMenu2.intValue != 3 || item == null) {
                return null;
            }
            return item.longValue;
        }

        @Override
        public void onClick(DialogInterface dialog, int which) {
            if (which < 0 || which >= this.list2.size()) {
                WriteHelper.getI("Unknown index in menu: " + which + " for " + this.list2.size());
                return;
            }
            int icon = (Integer) this.list2.get(which);
            switch (icon) {
                case R.drawable.ic_calculator_white_24dp:
                    new OffsetCalculator(getContextAddress()).showServiceOffset((String) this.arrayList2.get(which));
                    break;
                case R.drawable.ic_code_braces_white_24dp:
                    AllocatePageClickListener.handleH((String) this.arrayList2.get(which));
                    break;
                case R.drawable.ic_content_copy_white_24dp:
                    Tools.handleZ((String) this.arrayList2.get(which));
                    break;
                case R.drawable.ic_cursor_mover_white_24dp:
                    ChangeAddressTypeClickListener.handleOnClick((String) this.arrayList2.get(which));
                    break;
                case R.drawable.ic_forward_white_24dp:
                    MainService.instance.handleEndsWith(getContextAddress(), (String) this.arrayList2.get(which), Tools.getN1(R.string.from_context) + ": (" + this.cVar2 + ')');
                    break;
                case R.drawable.ic_pointer_white_24dp:
                    new NewSearchClickListener().handleNewSearch((String) this.arrayList2.get(which));
                    break;
                case R.drawable.ic_search_nearby_white_24dp:
                    MainService.instance.busyDialogFailClickListener.handlePerformClick2((String) this.arrayList2.get(which));
                    break;
                default:
                    WriteHelper.getI("Unknown icon in menu: " + Integer.toHexString(icon));
                    break;
            }
            if (dialog != null) {
                Tools.handleClass(dialog);
            }
        }
    }

    /** List adapter of the item context menu: each label is drawn with its action icon. */
    static class ItemContextListItemAdapter_2 extends IconArrayAdapter {

        final List list3;

        final ItemContextMenu itemContextMenu2;

        ItemContextListItemAdapter_2(ItemContextMenu menu, Context context, List labels, List icons) {
            super(context, labels);
            this.itemContextMenu2 = menu;
            this.list3 = icons;
        }

        @Override
        public View getView(int position, View convertView, ViewGroup parent) {
            View view = super.getView(position, convertView, parent);
            Drawable icon = Tools.getDrawable2((Integer) this.list3.get(position));
            TextView textView = (TextView) view.findViewById(android.R.id.text1);
            if (textView != null) {
                Tools.handleTextAppearance(textView, R.style.ListItemText);
                Tools.handleTextView(textView, icon, Config.getIconSizeDp());
            }
            return view;
        }
    }

}
