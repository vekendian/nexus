package org.vekendian.nexus.service;

import android.app.ActivityManager;
import android.app.AlertDialog;
import android.app.Notification;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.ComponentCallbacks;
import android.content.ComponentName;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.res.Configuration;
import android.graphics.drawable.Icon;
import android.os.Build;
import android.os.Environment;
import android.os.Handler;
import android.util.SparseBooleanArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.RelativeLayout;
import android.widget.TabHost;
import android.widget.TabWidget;
import android.widget.TextView;

import org.vekendian.nexus.R;

import java.io.File;
import java.io.FileInputStream;
import java.io.UncheckedIOException;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import android.content.ComponentCallbacks2;
import android.database.DataSetObserver;
import android.util.Base64;
import android.widget.BaseAdapter;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;
import android.widget.ProgressBar;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.CheckBox;

import org.vekendian.nexus.concurrent.FastScrollerFix;
import org.vekendian.nexus.config.Config;
import org.vekendian.nexus.config.ConfigTimeJumpClickListener;
import org.vekendian.nexus.config.FloatWindowParams;
import org.vekendian.nexus.config.SettingsListAdapter;
import org.vekendian.nexus.core.ClickEditHelper;
import org.vekendian.nexus.core.DHelper;
import org.vekendian.nexus.core.EMaxShowHelper;
import org.vekendian.nexus.core.ExitHelper;
import org.vekendian.nexus.core.GgNoopHelper;
import org.vekendian.nexus.core.GgNoopHelper6;
import org.vekendian.nexus.core.HelpGameNotHelper;
import org.vekendian.nexus.core.HelperV0;
import org.vekendian.nexus.core.InOut;
import org.vekendian.nexus.core.KeyboardHelper;
import org.vekendian.nexus.core.LangCodeHelper;
import org.vekendian.nexus.core.LastRunFailedHelper;
import org.vekendian.nexus.core.LastRunThread;
import org.vekendian.nexus.core.LooperHelper;
import org.vekendian.nexus.core.MainActivityHelper;
import org.vekendian.nexus.core.NumberNameHelper;
import org.vekendian.nexus.core.NumberNameHelper4;
import org.vekendian.nexus.core.ServiceDialogHelper;
import org.vekendian.nexus.core.SharedPreferencesHelper;
import org.vekendian.nexus.core.TextHelper;
import org.vekendian.nexus.core.WriteHelper;
import org.vekendian.nexus.data.CheckedLongSparseArray;
import org.vekendian.nexus.data.SearchResultList;
import org.vekendian.nexus.io.ScriptRecorder;
import org.vekendian.nexus.script.Script;
import org.vekendian.nexus.ui.activity.MainActivity;
import org.vekendian.nexus.ui.activity.OpenUrlClickListener;
import org.vekendian.nexus.ui.adapter.IconArrayAdapter;
import org.vekendian.nexus.ui.adapter.MemoryEditorAdapter;
import org.vekendian.nexus.ui.adapter.SavedListAdapter;
import org.vekendian.nexus.ui.adapter.SearchResultsAdapter;
import org.vekendian.nexus.ui.base.DeclaredFieldHelper;
import org.vekendian.nexus.ui.base.FixThemeThemeContext;
import org.vekendian.nexus.ui.base.FlagsThemeContext;
import org.vekendian.nexus.ui.base.TabIndicatorHoloInflater;
import org.vekendian.nexus.ui.dialog.ExitDialog;
import org.vekendian.nexus.ui.edit.EditTextPath;
import org.vekendian.nexus.ui.edit.EditorListener;
import org.vekendian.nexus.ui.listener.AllocatePageClickListener;
import org.vekendian.nexus.ui.listener.BusyDialogFailClickListener;
import org.vekendian.nexus.ui.listener.BusyDialogFailClickListener2;
import org.vekendian.nexus.ui.listener.ChangeAddressTypeClickListener;
import org.vekendian.nexus.ui.listener.ClickListenerP0;
import org.vekendian.nexus.ui.listener.CopyMemoryClickListener;
import org.vekendian.nexus.ui.listener.DumpMemoryClickListener;
import org.vekendian.nexus.ui.listener.ExecuteScriptClickListener;
import org.vekendian.nexus.ui.listener.FuzzySearchAction;
import org.vekendian.nexus.ui.listener.Goto1ClickListener;
import org.vekendian.nexus.ui.listener.HistoryEmptyClickListener;
import org.vekendian.nexus.ui.listener.HookTableEditor;
import org.vekendian.nexus.ui.listener.ItemContextMenu;
import org.vekendian.nexus.ui.listener.NewSearchClickListener;
import org.vekendian.nexus.ui.listener.OffsetCalculator;
import org.vekendian.nexus.ui.listener.SaveClickListener;
import org.vekendian.nexus.ui.listener.UnrandomizerAction;
import org.vekendian.nexus.ui.view.FloatPanel;
import org.vekendian.nexus.ui.view.HotPoint;
import org.vekendian.nexus.ui.view.InternalKeyboard;
import org.vekendian.nexus.ui.view.RegionList;
import org.vekendian.nexus.ui.view.RegionListPointerUnknown;
import org.vekendian.nexus.ui.view.ShowApp;
import org.vekendian.nexus.ui.view.SystemSpinner;
import org.vekendian.nexus.ui.view.TimeJumpPanel;
import org.vekendian.nexus.util.Tools;
import org.vekendian.nexus.util.ToolsClickListener;
import org.vekendian.nexus.util.ToolsHelper;
import org.vekendian.nexus.util.ToolsHelper11;
import org.vekendian.nexus.util.ToolsHelper14;
import org.vekendian.nexus.util.ToolsHelper17;
import org.vekendian.nexus.util.ToolsHelper4;
import org.vekendian.nexus.util.ToolsHelper5;
import org.vekendian.nexus.util.ToolsHelper6;
import org.vekendian.nexus.util.ToolsHelper7;
import org.vekendian.nexus.util.ToolsHelper8;
import org.vekendian.nexus.util.ToolsHelper9;
import org.vekendian.nexus.util.ToolsHelperProcessName;
import org.vekendian.nexus.util.ToolsReceiver;
import org.vekendian.nexus.widget.WrapLayout;


public class MainService extends SharedPreferencesHelper implements View.OnClickListener, View.OnLongClickListener {
    private static int intValue;
    public static int intValue2;
    private static volatile boolean flag2;
    private static volatile ComponentCallbacks componentCallbacks2;
    private static volatile boolean flag3;
    private static volatile boolean flag4;
    private static long longValue;
    public static volatile Context context;
    private volatile long longValue2;
    private final Runnable runnable2;
    private volatile long longValue3;
    Runnable runnable3;
    TextView textView3;
    private boolean flag5;
    final WrapLayout[] wrapLayoutArray;
    private boolean flag6;
    View view2;
    private final AllocateHelper_2[] allocateHelperArray;
    private ImageView imageView;
    volatile boolean flag7;
    ListView listView2;
    FilterClickListener_2 filterClickListener;
    ToolsClickListener toolsClickListener;
    View view3;
    ImageView imageView2;
    public ListView listView3;
    public ListView listView4;
    public MemoryEditorAdapter serviceMemoryItemAdapter;
    public HistoryEmptyClickListener historyEmptyClickListener;
    ImageButton imageButton2;
    private ImageButton imageButton3;
    public boolean flag8;
    boolean flag9;
    private boolean flag10;
    private boolean flag11;
    FuzzySearchAction serviceFuzzyEqualClickListener;
    public BusyDialogFailClickListener busyDialogFailClickListener;
    BusyDialogFailClickListener2 busyDialogFailClickListener2;
    public ListView listView5;
    View view4;
    View view5;

    public Script script2;
    View view6;

    public View view7;
    public View view8;

    public View view9;
    private TextView textView4;

    public boolean flag12;
    private TextView textView5;

    public ScriptRecorder c2Var3;
    public View view10;

    public View view11;
    public TextView textView6;
    public HelpGameNotHelper helpGameNotHelper;
    public ShowApp showApp;
    public ExitHelper exitHelper;
    BusyDialog serviceBusyDialogShowListener;
    public HotPoint hotPoint2;
    private boolean flag13;
    public TimeJumpPanel timeJumpPanel2;
    public ToolsHelper4 toolsHelper4;
    public WindowManager windowManager;
    public volatile int intValue3;
    public TabHost tabHost2;
    public volatile int intValue4;
    public volatile ExitDialog exitDialog;
    public HookTableEditor timersEditor2;
    private ImageView imageView3;
    public HookTableEditor timersEditor3;
    private ImageView imageView4;
    public volatile long longValue4;
    private ImageView imageView5;
    public boolean flag14;
    View view12;
    public boolean flag15;
    TextView textView7;
    public final SearchResultList arraycopyHelper;
    public TextView textView8;
    public SavedListAdapter savedListAdapter5;
    public TextView textView9;
    public final MainServiceHelper mainServiceHelper;
    View view13;
    public ToolsHelperProcessName z1_d3;
    public TextView textView10;
    private SparseBooleanArray sparseBooleanArray;
    View view14;
    SettingsListAdapter configListAdapter2;
    TextView textView11;
    private volatile ArrayList arrayList3;
    View view15;
    private final int[] intArray;
    public static final String TEXT = MainActivityHelper.TEXT3 + "_preferences";
    public static volatile MainService instance = null;
    public static volatile boolean flag16 = false;
    public static volatile boolean flag17 = false;
    public static final ToolsClickListener[][] NESTED_ARRAY = new ToolsClickListener[3][];
    private static volatile boolean flag18 = false;
    public static final boolean[] BOOLEAN_ARRAY = new boolean[176];
    public static final boolean[] BOOLEAN_ARRAY2 = new boolean[76];

    static {
        // Editor defaults: four flags per entry, the first two of each entry enabled.
        for (int i = 0; i < BOOLEAN_ARRAY2.length; i++) {
            BOOLEAN_ARRAY2[i] = i % 4 < 2;
        }
        for (int i = 0; i < BOOLEAN_ARRAY.length; i++) {
            BOOLEAN_ARRAY[i] = i % 4 < 2;
        }
        // Timers 40, 43 and 44 (1-based) are fully disabled by default.
        int[] disabledTimers = {40, 43, 44};
        for (int timer : disabledTimers) {
            int base = (timer - 1) * 4;
            BOOLEAN_ARRAY[base] = false;
            BOOLEAN_ARRAY[base + 1] = false;
            BOOLEAN_ARRAY[base + 2] = false;
            BOOLEAN_ARRAY[base + 3] = false;
        }
        intValue = 127;
        intValue2 = 0;
        flag2 = true;
        componentCallbacks2 = null;
        flag3 = false;
        flag4 = true;
        longValue = 0L;
    }

    public MainService(Context baseContext) {
        super(baseContext);
        this.script2 = null;
        this.view7 = null;
        this.view9 = null;
        this.flag12 = false;
        this.c2Var3 = null;
        this.view11 = null;
        this.timeJumpPanel2 = null;
        this.exitDialog = null;
        this.flag8 = false;
        this.flag9 = false;
        this.flag10 = false;
        this.flag11 = false;
        this.flag13 = true;
        this.intValue3 = 0;
        this.intValue4 = 0;
        this.longValue4 = 0L;
        this.flag14 = false;
        this.flag15 = true;
        this.arraycopyHelper = new SearchResultList();
        this.savedListAdapter5 = new SavedListAdapter();
        this.mainServiceHelper = new MainServiceHelper();
        this.z1_d3 = null;
        this.sparseBooleanArray = new SparseBooleanArray();
        this.arrayList3 = new ArrayList();
        this.intArray = new int[5];
        this.runnable2 = new Task9(this);
        this.runnable3 = null;
        this.flag5 = true;
        this.flag6 = false;
        this.allocateHelperArray = new AllocateHelper_2[4];
        this.flag7 = false;
        if (context == null) {
            context = FlagsThemeContext.getContext2(baseContext);
        }
        instance = this;
        Tools.runStart();
        this.exitHelper = new ExitHelper();
        this.wrapLayoutArray = new WrapLayout[3];
    }

    public static ComponentCallbacks getComponentCallbacks() {
        ComponentCallbacks existing = componentCallbacks2;
        if (existing != null) {
            return existing;
        }
        Inner3 callbacks = new Inner3();
        componentCallbacks2 = callbacks;
        return callbacks;
    }

    public static int getD() {
        if (instance.longValue4 == 0) {
            return 127;
        }
        return intValue;
    }

    public static int getE() {
        if (instance.longValue4 != 0) {
            int lastTypes = intValue;
            int lastUserTypes = intValue2;
            if ((lastTypes & lastUserTypes) != lastUserTypes) {
                return lastTypes;
            }
        }
        return intValue2;
    }

    private void runRegisterComponentCallbacks() {
        context.registerComponentCallbacks(getComponentCallbacks());
    }

    public static void runBadFirmware() {
        KeyboardHelper.handleBuilder(KeyboardHelper.getBuilder().setMessage(DHelper.getF(R.string.bad_firmware)).setNegativeButton(DHelper.getF(R.string.ok), (DialogInterface.OnClickListener) null));
    }

    private void runClear() {
        isWrite4();
        handleQ(true);
        this.mainServiceHelper.runF();
        this.flag13 = true;
        this.imageView5.setVisibility(4);
        this.toolsHelper4.runJ();
        this.hotPoint2.runVisibilitySpeedhack();
        this.sparseBooleanArray.clear();
        this.savedListAdapter5.clearAll();
        this.exitHelper.runK0();
    }

    private void handlePositionInMemory(Long fromAddress, long toAddress) {
        int top = 0;
        if (fromAddress == null) {
            int firstVisiblePosition = this.listView4.getFirstVisiblePosition();
            if (this.listView4.getChildCount() > 1 && this.listView4.getChildAt(0).getTop() < 0) {
                firstVisiblePosition++;
            }
            Object firstItem = this.listView4.getItemAtPosition(firstVisiblePosition);
            if (firstItem instanceof NumberNameHelper) {
                fromAddress = ((NumberNameHelper) firstItem).longValue;
            } else if (firstItem instanceof HelperV0) {
                fromAddress = ((HelperV0) firstItem).getLongValue2();
            }
        }
        if (fromAddress == null) {
            return;
        }
        long from = fromAddress;
        if (from == toAddress || from == this.historyEmptyClickListener.getF()) {
            return;
        }
        int childIndex = this.serviceMemoryItemAdapter.getPositionOf(from) - this.listView4.getFirstVisiblePosition();
        if (childIndex >= 0 && childIndex < this.listView4.getChildCount()) {
            top = this.listView4.getChildAt(childIndex).getTop();
        }
        this.historyEmptyClickListener.isB(from, Tools.getN1(R.string.position_in_memory_editor), top);
    }

    private void showTabIndicatorHolo(String tag, int contentId, int iconId) {
        TabHost.TabSpec tabSpec = this.tabHost2.newTabSpec(tag);
        tabSpec.setContent(contentId);
        ImageView tabIcon = Config.fitIcon((ImageView) this.tabHost2.findViewById(iconId));
        tabSpec.setIndicator("", tabIcon.getDrawable());
        try {
            this.tabHost2.addTab(tabSpec);
        } catch (IllegalArgumentException e) {
            WriteHelper.getThrowable(e);
            tabSpec.setIndicator("");
            try {
                this.tabHost2.addTab(tabSpec);
            } catch (IllegalArgumentException e2) {
                WriteHelper.getThrowable(e2);
                try {
                    tabSpec.setIndicator(TabIndicatorHoloInflater.getInflate2(R.layout.tab_indicator_holo, this.tabHost2.getTabWidget(), false));
                } catch (NoSuchMethodError e3) {
                    WriteHelper.getThrowable(e3);
                    tabSpec.setIndicator("", tabIcon.getDrawable());
                }
                this.tabHost2.addTab(tabSpec);
            }
        }
    }

    public static void handleN0(int searchTypes, int requestId) {
        int types = searchTypes & 127;
        intValue = types;
        if (requestId == 0) {
            intValue2 = types;
        }
    }

    private void handleArray(int[] args) {
        if (args == null || args.length != 2) {
            return;
        }
        int slot = args[0];
        if (slot < 0 || slot >= 4) {
            return;
        }
        AllocateHelper_2[] trackers = this.allocateHelperArray;
        AllocateHelper_2 tracker = trackers[slot];
        if (tracker == null) {
            tracker = new AllocateHelper_2(slot);
            trackers[slot] = tracker;
        }
        tracker.handleCopyOf(args[1]);
    }

    private void handleT0(byte requestId, double speed) {
        ToolsHelper5 speedRatio = ToolsHelper4.getCeil(speed);
        this.exitHelper.handleF0(requestId, speedRatio.intValue, speedRatio.intValue2);
        this.hotPoint2.handleA(ToolsHelper4.getLog10(((double) speedRatio.intValue) / ((double) speedRatio.intValue2)));
    }

    private void runAdapter() {
        SettingsListAdapter configListAdapter = new SettingsListAdapter();
        this.configListAdapter2 = configListAdapter;
        this.listView5.setAdapter((ListAdapter) configListAdapter);
        this.listView5.setOnItemClickListener(configListAdapter);
    }

    private void handleAdapter(ToolsClickListener[][] toolbarButtons) {
        this.historyEmptyClickListener = new HistoryEmptyClickListener();
        MemoryEditorAdapter memoryAdapter = new MemoryEditorAdapter();
        this.serviceMemoryItemAdapter = memoryAdapter;
        ToolsClickListener filterButton = memoryAdapter.getFilterAction();
        this.textView8.setOnClickListener(filterButton);
        toolbarButtons[2] = new ToolsClickListener[]{new EditorListener(), new MainServiceExportSelectedClickListener(this), new MainServiceItemsAddedClickListener(this), new Goto1ClickListener(), new HistoryEmptyForwardLongClickListener_2(this.historyEmptyClickListener), new HistoryEmptyBackLongClickListener_2(this.historyEmptyClickListener), new CancelClickListener_2(), new BusyDialogClickListener(this), new MainServiceRevertSelectedClickListener(this), new ClearSelectionClickListener(this), new CancelClickListener2(this), new DumpMemoryClickListener(), new CopyMemoryClickListener(), new AllocatePageClickListener(), new OffsetCalculator(), new SelectAllClickListener(this), new InvertSelectionClickListener(this), this.toolsClickListener, filterButton};
        try {
            this.listView4.setAdapter((ListAdapter) memoryAdapter);
            this.listView4.setOnItemClickListener(new EditorListener(true));
            this.listView4.setOnItemLongClickListener(new ItemContextMenu(3));
        } catch (OutOfMemoryError e) {
            WriteHelper.getThrowable(e);
        }
        FastScrollerFix.applyInsetFastScroll(this.listView4, true);
    }

    public static void handleDefault(Configuration newConfig) {
        WriteHelper.getD("Main onConfigurationChanged: " + newConfig);
        if (flag3) {
            return;
        }
        flag3 = true;
        try {
            Tools.handleConfiguration(newConfig);
            if (!ToolsHelper9.getDefault().equals(Locale.getDefault().toString())) {
                ToolsHelper9.runG();
            }
            if (instance != null && instance.hotPoint2 != null) {
                instance.hotPoint2.runHeight();
            }
            if (instance != null && instance.exitDialog != null) {
                instance.exitDialog.requestDecorInsets();
            }
            if (flag17) {
                instance.runVisibility();
            }
            flag3 = false;
        } catch (Throwable e) {
            flag3 = false;
            throw e;
        }
    }

    private void handleIcDownloadWhite(ToolsClickListener[][] toolbarButtons) {
        toolbarButtons[1] = new ToolsClickListener[]{new ClickListener4(this, R.string.load_saved_list, R.drawable.ic_upload_white_24dp), new MainServiceRevertSelectedClickListener(this), new SelectAllClickListener(this), new ClickListener(this, R.string.save_saved_list, R.drawable.ic_download_white_24dp), new RemoveClickListener(this, true), new EditorListener(), new InvertSelectionClickListener(this), new MainServiceExportSelectedClickListener(this), new BusyDialogClickListener(this), new CancelClickListener_2(), new CancelClickListener2(this), new ChangeAddressTypeClickListener(), new ClearSelectionClickListener(this), new OffsetCalculator(), this.toolsClickListener};
        this.listView3.setAdapter((ListAdapter) this.savedListAdapter5);
        this.listView3.setOnItemClickListener(new EditorListener());
        this.listView3.setOnItemLongClickListener(new ItemContextMenu(2));
        new FastScrollerFix(this.listView3);
        SavedListAdapter.updateFormatLabel();
        runPost();
    }

    private void handleIcSpeedometerWhite(ToolsClickListener[][] toolbarButtons) {
        this.serviceFuzzyEqualClickListener = new FuzzySearchAction();
        this.busyDialogFailClickListener = new BusyDialogFailClickListener();
        this.busyDialogFailClickListener2 = new BusyDialogFailClickListener2();
        toolbarButtons[0] = new ToolsClickListener[]{new ExecuteScriptClickListener(), this.busyDialogFailClickListener, new EditorListener(), new RemoveClickListener(this, false), this.serviceFuzzyEqualClickListener, new MainServiceItemsAddedClickListener(this), new ConfigTimeJumpClickListener(), new MainServiceRevertSelectedClickListener(this), new SelectAllClickListener(this), new CancelClickListener_2(), this.busyDialogFailClickListener2, new InvertSelectionClickListener(this), new RecordScriptClickListener_2(), new MainServiceExportSelectedClickListener(this), new ClearSelectionClickListener(this), new BusyDialogClickListener(this), new CancelClickListener2(this), new UnrandomizerAction(), new NewSearchClickListener(), new OffsetCalculator(), this.filterClickListener, new SpeedhackOpenClickListener(this, R.string.speedhack, R.drawable.ic_speedometer_white_24dp), new ChangedAsClickListener(this)};
        this.listView2.setAdapter((ListAdapter) new SearchResultsAdapter(this.arraycopyHelper));
        this.listView2.setOnItemClickListener(new EditorListener());
        this.listView2.setOnItemLongClickListener(new ItemContextMenu(1));
        new FastScrollerFix(this.listView2);
        runNothingFound();
    }

    private static void handleList(List paths, String path) {
        if (path == null || path.length() == 0) {
            return;
        }
        Iterator it = paths.iterator();
        while (it.hasNext()) {
            if (((String) it.next()).equals(path)) {
                return;
            }
        }
        paths.add(path);
    }

    private static void handleAbsolutePath(List paths, File dir) {
        if (dir == null) {
            return;
        }
        handleContains(paths, dir.getAbsolutePath());
    }

    private static void handleContains(List paths, String path) {
        if (path == null || path.length() == 0) {
            return;
        }
        if (path.contains("/emulated/0")) {
            handleList(paths, path.replace("/emulated/0", "/emulated/legacy"));
        }
        handleList(paths, path);
    }

    private String getI(String message) {
        ToolsHelperProcessName processInfo = this.z1_d3;
        if (processInfo == null) {
            return message;
        }
        return message + "\n\n" + processInfo.text2 + "\n[" + processInfo.text3 + "]";
    }

    private void runUnregisterComponentCallbacks() {
        context.unregisterComponentCallbacks(getComponentCallbacks());
    }

    private void runK() {
        if (this.exitDialog == null) {
            return;
        }
        if (this.flag10 || ((Config.intValue2 & 4) != 0 && this.helpGameNotHelper.isFlag())) {
            isWrite3(false);
        }
        runIcPauseWhite();
    }

    public static void handleT02(int level) {
        WriteHelper.getP("onTrimMemory: " + level);
        if (instance == null) {
            return;
        }
        DHelper.runA();
        ToolsHelper17.runClear();
        instance.handleW(level);
    }

    public boolean isA0(byte requestId) {
        if (!this.flag8) {
            return false;
        }
        runQ();
        this.exitHelper.handleL0(requestId, (byte) 1);
        this.flag8 = false;
        runIcPauseWhite();
        return true;
    }

    public long getB(long j, int i) {
        runQ();
        return this.exitHelper.getQ(j, i);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public boolean isB0(byte requestId, boolean force) {
        if (!force && this.exitDialog == null) {
            return false;
        }
        runQ();
        this.exitHelper.handleL0(requestId, this.flag8 ? (byte) 1 : (byte) 0);
        this.flag8 = !this.flag8;
        runIcPauseWhite();
        return true;
    }

    FloatPanel getAddView(String prefName, int defaultX, int defaultY, int id, int resId) {
        MainServiceView panel = new MainServiceView(this, context, prefName, defaultX, defaultY);
        org.vekendian.nexus.widget.ImageButton imageButton = new org.vekendian.nexus.widget.ImageButton(context);
        imageButton.setImageResource(resId);
        imageButton.setKeepScreenOn(true);
        imageButton.setId(id);
        imageButton.setOnClickListener(instance);
        panel.addView(imageButton);
        return panel;
    }

    boolean isWrite(boolean force) {
        boolean toggled = isB0((byte) 0, force);
        ScriptRecorder recorder = instance.c2Var3;
        if (recorder != null) {
            recorder.write("gg.processToggle()\n");
        }
        return toggled;
    }

    public void handleVisibility(boolean force) {
        if (force || !this.serviceBusyDialogShowListener.isCreated()) {
            this.longValue2++;
            this.view14.setVisibility(0);
            EMaxShowHelper.runG();
        }
    }

    public void runE0() {
        View view = this.view10;
        if (view == this.view5) {
            this.savedListAdapter5.reloadValues();
        } else if (view == this.view6) {
            this.serviceMemoryItemAdapter.reload();
        } else {
            handleVisibility(false);
        }
    }

    public Notification getIcCellphoneScreenshot(boolean withScreenshotAction, boolean useVirtualContext) {
        Notification notification;
        Notification.Action.Builder screenshotAction;
        PendingIntent toggleIntent = ToolsReceiver.getBroadcast(0);
        String title = DHelper.getF((!FloatWindowParams.floatingWindowsEnabled ? !(this.exitDialog == null || MainActivity.instance == null || !MainActivity.instance.isInForeground()) : this.exitDialog != null) ? R.string.show_gg : R.string.hide_gg);
        int sdkInt = Build.VERSION.SDK_INT;
        try {
            Context applicationContext = context.getApplicationContext();
            if (useVirtualContext) {
                applicationContext = Config.wrapForHostPackage(applicationContext);
            }
            Notification.Builder builder = new Notification.Builder(applicationContext).setContentTitle(title).setContentText("").setContentIntent(toggleIntent).setAutoCancel(false).setOngoing(true);
            if (withScreenshotAction) {
                builder.setSmallIcon(R.drawable.ic_notify);
                String screenshotTitle = DHelper.getF(R.string.screenshot_action);
                PendingIntent screenshotIntent = ToolsReceiver.getBroadcast(1);
                if (sdkInt >= 23) {
                    HelperL1_2.runA();
                    screenshotAction = HelperK1_2.getBuilder(Icon.createWithResource(Tools.getC0(), R.drawable.ic_cellphone_screenshot_black_32dp), screenshotTitle, screenshotIntent);
                } else {
                    screenshotAction = new Notification.Action.Builder(R.drawable.ic_cellphone_screenshot_black_32dp, screenshotTitle, screenshotIntent);
                }
                builder.addAction(screenshotAction.build());
            }
            notification = builder.build();
        } catch (Throwable e) {
            WriteHelper.getThrowable(e);
            notification = null;
        }
        if (notification == null) {
            notification = new Notification();
            if (withScreenshotAction) {
                try {
                    notification.icon = R.drawable.ic_notify;
                } catch (Throwable e) {
                    WriteHelper.getThrowable(e);
                }
            }
            notification.tickerText = title;
            notification.contentIntent = toggleIntent;
            try {
                Notification.class.getMethod("setLatestEventInfo", Context.class, CharSequence.class, CharSequence.class, PendingIntent.class).invoke(notification, context.getApplicationContext(), title, "", toggleIntent);
            } catch (Throwable e) {
                WriteHelper.getS("Method not found", e);
            }
        }
        notification.flags = 34;
        return notification;
    }

    public void runPostDelayed() {
        Runnable refreshTask = this.runnable3;
        Handler handler = LooperHelper.getHandler4();
        if (refreshTask != null) {
            handler.removeCallbacks(refreshTask);
        } else {
            refreshTask = new Task10(this);
            this.runnable3 = refreshTask;
        }
        handler.postDelayed(refreshTask, 500L);
    }

    public double getG() {
        return this.exitHelper.getZ2();
    }

    public int getCurrentTab2() {
        return this.tabHost2.getCurrentTab();
    }

    void handleH0(Object selection) {
        if (selection instanceof CheckedLongSparseArray) {
            CheckedLongSparseArray savedSelection = (CheckedLongSparseArray) selection;
            ArrayList selectedItems = new ArrayList();
            int count = savedSelection.size();
            for (int i = 0; i < count; i++) {
                if (savedSelection.isCheckedAt(i)) {
                    NumberNameHelper4 savedItem = (NumberNameHelper4) savedSelection.valueAt(i);
                    if (savedItem instanceof NumberNameHelper4) {
                        selectedItems.add(savedItem);
                    }
                }
            }
            this.savedListAdapter5.removeItems(selectedItems);
            return;
        }
        if (selection instanceof SearchResultList) {
            SearchResultList results = (SearchResultList) selection;
            ArrayList selectedItems = new ArrayList();
            int count = results.size();
            for (int i = 0; i < count; i++) {
                if (results.isSelected(i)) {
                    selectedItems.add(results.get(i, null));
                }
            }
            this.exitHelper.handleList(selectedItems);
            handleVisibility(false);
        }
    }

    public String getCharAt() {
        ArrayList<String> paths = new ArrayList();
        SharedPreferences preferences = Tools.getSharedPreferences2();
        String tempPath = preferences.getString("temp-path", null);
        if (tempPath != null) {
            if ("/bypass".equals(tempPath)) {
                ExitHelper.flag2 = true;
            }
            if (tempPath.length() < 2 || tempPath.charAt(0) != '/') {
                preferences.edit().remove("temp-path").commit();
                WriteHelper.getI("Removed bad path: " + tempPath);
            } else {
                handleContains(paths, tempPath);
            }
        }
        try {
            handleAbsolutePath(paths, context.getExternalFilesDir(null));
        } catch (Throwable e) {
            WriteHelper.getL("Fail get path", e);
        }
        try {
            for (File dir : context.getExternalFilesDirs(null)) {
                handleAbsolutePath(paths, dir);
            }
        } catch (Throwable e) {
            WriteHelper.getL("Fail get path", e);
        }
        try {
            handleAbsolutePath(paths, context.getExternalCacheDir());
        } catch (Throwable e) {
            WriteHelper.getL("Fail get path", e);
        }
        try {
            for (File dir : context.getExternalCacheDirs()) {
                handleAbsolutePath(paths, dir);
            }
        } catch (Throwable e) {
            WriteHelper.getL("Fail get path", e);
        }
        try {
            handleAbsolutePath(paths, Environment.getExternalStorageDirectory());
        } catch (Throwable e) {
            WriteHelper.getL("Fail get path", e);
        }
        handleContains(paths, "/sdcard");
        try {
            handleAbsolutePath(paths, Tools.getFile2());
        } catch (Throwable e) {
            WriteHelper.getL("Fail get path", e);
        }
        try {
            handleAbsolutePath(paths, Tools.getFile());
        } catch (Throwable e) {
            WriteHelper.getL("Fail get path", e);
        }
        handleContains(paths, "/data");
        StringBuilder sb = new StringBuilder();
        for (String path : paths) {
            if (path != null) {
                String trimmedPath = path.trim();
                if (!"".equals(trimmedPath)) {
                    if (sb.length() > 0) {
                        sb.append('|');
                    }
                    sb.append(trimmedPath);
                }
            }
        }
        return sb.toString();
    }

    public void handleJ(long address) {
        handleCurrentTab(address, 0);
    }

    public void handleCurrentTab(long address, int fillMode) {
        this.serviceMemoryItemAdapter.goToAddress(address, fillMode);
        if (this.view10 == this.view6) {
            Tools.isCallOnClick(this.imageButton2);
        } else {
            this.tabHost2.setCurrentTab(4);
        }
    }

    public void runK0() {
        WriteHelper.getD("***");
        this.toolsHelper4.runJ();
        handleWrite(true);
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0086  */
    public void handleEndsWith(Long fromAddress, String expression, CharSequence historyLabel) {
        ClickEditHelper.handleB(expression, 1);
        int length = expression.length();
        long address = 0;
        int partStart = 0;
        while (partStart < length) {
            int searchFrom = partStart + 1;
            int partEnd = expression.indexOf(45, searchFrom);
            int plusIndex = expression.indexOf(43, searchFrom);
            if (plusIndex != -1 && (partEnd == -1 || partEnd >= plusIndex)) {
                partEnd = plusIndex;
            }
            if (partEnd == -1) {
                partEnd = length;
            }
            String part = expression.substring(partStart, partEnd).trim();
            int partLength = part.length();
            boolean matched = false;
            if (partLength > 0) {
                Iterator<RegionListPointerUnknown> it = RegionList.getList().iterator();
                while (it.hasNext()) {
                    RegionListPointerUnknown region = it.next();
                    String regionName = region.text;
                    if (regionName != null && regionName.length() >= partLength && regionName.endsWith(part) && (regionName.length() == part.length() || regionName.charAt((regionName.length() - part.length()) - 1) == '/')) {
                        address += region.longValue;
                        matched = true;
                        break;
                    }
                }
            }
            if (!matched) {
                String hexText = part;
                if (hexText.endsWith("h")) {
                    hexText = hexText.substring(0, hexText.length() - 1);
                }
                try {
                    address += TextHelper.getR(hexText, 16);
                } catch (Throwable e) {
                    WriteHelper.getG("Failed parse", e);
                }
            }
            partStart = partEnd;
        }
        handlePositionInMemory(fromAddress, address);
        this.historyEmptyClickListener.isA(address, historyLabel);
        handleJ(address);
    }

    /**
     * Collects the original values of the selected items into {@code revertValues}; when no target is
     * given the collected values are written back immediately.
     */
    void handleL0(Object selection, MainServiceHelper revertValues) {
        boolean collectOnly = revertValues != null;
        if (!collectOnly) {
            revertValues = new MainServiceHelper();
        }
        MainServiceHelper originalValues = this.mainServiceHelper;
        MainServiceHelper2 lookup = new MainServiceHelper2();
        if (selection instanceof SearchResultList) {
            SearchResultList results = (SearchResultList) selection;
            NumberNameHelper item = new NumberNameHelper();
            int count = results.size();
            for (int i = 0; i < count; i++) {
                if (results.isSelected(i)) {
                    results.get(i, item);
                    originalValues.handleNumberOfTrailing(item.longValue, item.intValue, lookup);
                    if (lookup.flag2) {
                        revertValues.isNumberOfTrailing(item.longValue, item.intValue, lookup.longValue);
                    }
                }
            }
        } else if (selection instanceof CheckedLongSparseArray) {
            CheckedLongSparseArray savedSelection = (CheckedLongSparseArray) selection;
            int count = savedSelection.size();
            for (int i = 0; i < count; i++) {
                if (savedSelection.isCheckedAt(i)) {
                    NumberNameHelper4 savedItem = (NumberNameHelper4) savedSelection.valueAt(i);
                    if (savedItem instanceof NumberNameHelper4) {
                        originalValues.handleNumberOfTrailing(savedItem.longValue, savedItem.intValue, lookup);
                        if (lookup.flag2) {
                            revertValues.isNumberOfTrailing(savedItem.longValue, savedItem.intValue, lookup.longValue);
                        }
                    }
                }
            }
        }
        if (collectOnly) {
            return;
        }
        revertValues.runD();
    }

    public void runO() {
        ScriptRecorder recorder = this.c2Var3;
        if (recorder != null) {
            recorder.stopRecording();
        }
    }

    public void handleO0(int firstDaemonMemoryStat, int secondDaemonMemoryStat) {
        this.intValue3 = firstDaemonMemoryStat;
        this.intValue4 = secondDaemonMemoryStat;
    }

    public void runP() {
        Script runningScript = this.script2;
        if (runningScript != null) {
            runningScript.getScript();
        }
    }

    public void handleGgNoopHelper(GgNoopHelper6 wVar) {
        this.serviceMemoryItemAdapter.onPageData(wVar);
    }

    public void runQ() {
        handleVersionNumber((byte) 0);
    }

    public void handleImageDrawable(ToolsHelperProcessName processInfo) {
        ToolsHelperProcessName oldProcessInfo = this.z1_d3;
        boolean processChanged = oldProcessInfo == null || processInfo == null || oldProcessInfo.intValue != processInfo.intValue;
        if (processChanged) {
            flag2 = true;
            runClear();
        }
        Config.save();
        this.z1_d3 = processInfo;
        Config.load();
        this.configListAdapter2.updateGameSectionTitle();
        if (processInfo != null) {
            this.imageView4.setImageDrawable(Tools.getConstantState(processInfo.drawable));
            if (processInfo.drawable == null) {
                WriteHelper.getI("setProcessInfo icon is null: " + processInfo);
            }
            this.textView7.setText(processInfo.toString());
            this.hotPoint2.handleDrawable(Tools.getConstantState(processInfo.drawable));
            this.exitHelper.handleD0(processInfo.intValue, processInfo.text3, processInfo.text4);
        }
        this.timersEditor2.loadFromPreferences();
        this.timersEditor3.loadFromPreferences();
        runK();
        if (processChanged) {
            runE0();
        }
    }

    public void handleVersionNumber(byte requestId) {
        if (this.flag13) {
            handleR(false);
            ToolsHelperProcessName processInfo = this.z1_d3;
            if (processInfo != null) {
                this.exitHelper.handleC0(requestId, processInfo.intValue, processInfo.text3, processInfo.text4);
                this.flag13 = false;
                this.imageView5.setVisibility(0);
                if (this.textView6.getText().toString().startsWith(DHelper.getF(R.string.version_number) + ' ' + ((Object) this.exitHelper.getDaemonBad()))) {
                    return;
                }
                LooperHelper.getHandler4().postDelayed(new Task6(this), Tools.RANDOM.nextInt(300000) + 180000);
            }
        }
    }

    public void handleR0(boolean visible) {
        if (visible == (this.view9 != null)) {
            return;
        }
        LooperHelper.handleRunnable3(new IcUiTask(this, visible));
    }

    public void handleS0(byte requestId, double speed) {
        handleT0(requestId, speed);
        this.toolsHelper4.handleI(speed);
    }

    public void runT() {
        WriteHelper.getD(">>");
        this.toolsHelper4.runK();
        handleWrite(true);
    }

    void runU() {
        ListView listView;
        View view = this.view10;
        if (view == this.view4) {
            listView = this.listView2;
        } else if (view == this.view5) {
            listView = this.listView3;
        } else if (view != this.view6) {
            return;
        } else {
            listView = this.listView4;
        }
        handleAdapter2(listView);
    }

    public void handleCurrentTab2(int index) {
        this.tabHost2.setCurrentTab(index);
    }

    public void handleListAdapter(ListAdapter listAdapter) {
        if (listAdapter == null) {
            return;
        }
        LooperHelper.handleRunnable3(new ConfigListTask(this, listAdapter));
    }

    public void handleAdapter2(ListView listView) {
        if (listView == null) {
            return;
        }
        handleListAdapter(listView.getAdapter());
    }

    public void handleX(byte requestId, String message) {
        if (requestId == 0) {
            WriteHelper.getD("notifyScript client: " + message);
            return;
        }
        Script runningScript = this.script2;
        if (runningScript == null) {
            WriteHelper.getD("notifyScript no script: " + ((int) requestId) + "; " + message);
            return;
        }
        WriteHelper.getD("notifyScript: " + ((int) requestId) + "; " + message);
        runningScript.handleNotifyAll2(requestId, message);
    }

    public void runPost() {
        try {
            LooperHelper.getHandler4().post(this.runnable2);
        } catch (Throwable e) {
            WriteHelper.getS("Failed post timer", e);
        }
    }

    /* JADX WARN: Code duplicated, block: B:107:0x02fa A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:113:0x0217 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:125:0x034f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:129:0x048d A[EDGE_INSN: B:129:0x048d->B:96:0x048d BREAK  A[LOOP:4: B:89:0x046b->B:95:0x048a], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:50:0x02cc  */
    /* JADX WARN: Code duplicated, block: B:52:0x02d3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:53:0x02d5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:54:0x02d7  */
    /* JADX WARN: Code duplicated, block: B:56:0x02da  */
    /* JADX WARN: Code duplicated, block: B:57:0x02dd  */
    /* JADX WARN: Code duplicated, block: B:58:0x02e1  */
    /* JADX WARN: Code duplicated, block: B:59:0x02e5  */
    /* JADX WARN: Code duplicated, block: B:60:0x02e9  */
    /* JADX WARN: Code duplicated, block: B:64:0x02f1  */
    /* JADX WARN: Code duplicated, block: B:69:0x0300  */
    /* JADX WARN: Code duplicated, block: B:70:0x0301 A[Catch: ArrayIndexOutOfBoundsException -> 0x0306, TRY_LEAVE, TryCatch #2 {ArrayIndexOutOfBoundsException -> 0x0306, blocks: (B:67:0x02fa, B:70:0x0301), top: B:107:0x02fa }] */
    /* JADX WARN: Code duplicated, block: B:74:0x0311  */
    /* JADX WARN: Code duplicated, block: B:77:0x0338  */
    /* JADX WARN: Code duplicated, block: B:80:0x0343  */
    /* JADX WARN: Code duplicated, block: B:91:0x0470  */
    /* JADX WARN: Code duplicated, block: B:94:0x047b A[LOOP:5: B:92:0x0476->B:94:0x047b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:98:0x04d0  */
    public void showServiceDialog() {
        WriteHelper.getD("Service onCreate");
        this.timersEditor2 = new HookTableEditor("TE", "timers", 44, BOOLEAN_ARRAY, 0);
        this.timersEditor3 = new HookTableEditor("RE", "rand", 19, BOOLEAN_ARRAY2, 1);
        TabHost tabHost = (TabHost) TabIndicatorHoloInflater.getInflate(R.layout.service_dialog, null);
        this.tabHost2 = tabHost;
        tabHost.setFocusableInTouchMode(true);
        TextView textView = (TextView) tabHost.findViewById(R.id.empty_list_text);
        textView.setText(DHelper.getG(textView.getText().toString().trim()));

        /* dex :try_start_0 - open our own apk as a zip container */
        ZipFile zipFile = null;
        try {
            zipFile = new ZipFile(context.getPackageResourcePath());
        } catch (Throwable e) {
            zipFile = null;
        }

        /* dex :try_start_1 - the obfuscated self inspection of the apk */
        if (zipFile != null) {
            try {
                String[] strArrSplit = Tools.removeNewLinesChars("zlqgrz&dvvhwv2&uhv2udz2&fodvvhv51gh{").split("#");
                int length = strArrSplit.length;
                String str = Tools.removeNewLinesChars("uhv2udz2|gz");
                Enumeration<? extends ZipEntry> enumerationEntries = zipFile.entries();
                this.view12 = tabHost.findViewById(R.id.info_row);
                int iIndexOf = R.id.about;
                try {
                    while (enumerationEntries.hasMoreElements()) {
                        ZipEntry zipEntryNextElement = enumerationEntries.nextElement();
                        int i6 = 0;
                        while (i6 < length) {
                            if (this.imageView3 == null) {
                                this.imageView3 = (ImageView) tabHost.findViewById(R.id.back_btn);
                            }
                            int size = (int) (((long) iIndexOf) ^ zipEntryNextElement.getSize());
                            if (this.imageView4 == null) {
                                this.imageView4 = (ImageView) tabHost.findViewById(R.id.app_icon);
                            }
                            int size2 = (int) (((long) size) ^ zipEntryNextElement.getSize());
                            if (this.imageView5 == null) {
                                this.imageView5 = (ImageView) tabHost.findViewById(R.id.small_icon);
                            }
                            iIndexOf = size2 * ((((-zipEntryNextElement.getName().indexOf(strArrSplit[i6])) * zipEntryNextElement.getName().indexOf(str)) - zipEntryNextElement.getName().indexOf(str)) - 1);
                            if (this.textView11 == null) {
                                this.textView11 = (TextView) tabHost.findViewById(R.id.found_count);
                            }
                            i6++;
                        }
                    }
                    /* dex :cond_5 */
                    this.windowManager = (WindowManager) getSystemService2(strArrSplit[0]);
                    this.textView7 = (TextView) tabHost.findViewById(R.id.app_name);
                    if ((R.id.app_icon / iIndexOf) == R.id.nothing_found_text) {
                        this.imageButton2 = (ImageButton) tabHost.findViewById(R.id.config_suggestions);
                        this.imageButton3 = (ImageButton) tabHost.findViewById(R.id.config_autopause);
                        this.listView5 = (ListView) tabHost.findViewById(R.id.config_exit);
                    } else {
                        this.imageButton2 = (ImageButton) tabHost.findViewById(R.id.add_not_replace);
                        this.imageButton3 = (ImageButton) tabHost.findViewById(R.id.addr_item_value);
                        this.listView5 = (ListView) tabHost.findViewById(R.id.mode_hacking);
                    }
                    this.listView2 = (ListView) tabHost.findViewById(R.id.addr_list);
                    this.listView2.setEmptyView(tabHost.findViewById(R.id.nothing_found_view));
                } catch (Throwable e) {
                    /* dex :catchall_1 -> :goto_5 */
                    this.listView2 = (ListView) tabHost.findViewById(R.id.addr_item_type);
                    this.textView11 = (TextView) tabHost.findViewById(R.id.config_acceleration);
                }
                /* dex :goto_6 - the enumeration is exhausted, so nextElement()
                   raises NoSuchElementException and ":catchall_2" performs the
                   toolbar initialisation of ":goto_7". */
                try {
                    enumerationEntries.nextElement();
                    this.imageView4 = (ImageView) tabHost.findViewById(R.id.count_fuzzy_equal_seekbar);
                    this.imageView3 = (ImageView) tabHost.findViewById(R.id.config_keyboard);
                    this.textView11 = (TextView) tabHost.findViewById(R.id.config_path);
                } catch (Throwable e) {
                    /* dex :catchall_2 -> :goto_7 */
                }
            } catch (Throwable e) {
                /* dex :catchall_3 -> :goto_7 */
            }
        }

        /* dex :goto_7 - the toolbar widgets of the overlay window */
        this.textView3 = (TextView) tabHost.findViewById(R.id.nothing_found_text);
        this.wrapLayoutArray[0] = (WrapLayout) tabHost.findViewById(R.id.search_toolbar);
        this.wrapLayoutArray[1] = (WrapLayout) tabHost.findViewById(R.id.saved_toolbar);
        this.wrapLayoutArray[2] = (WrapLayout) tabHost.findViewById(R.id.memory_toolbar);
        this.view2 = tabHost.findViewById(R.id.toolbar_row);
        this.imageView = (ImageView) tabHost.findViewById(R.id.more_btn);

        /* the apk self inspection may have been skipped - keep the widgets
           that the service body dereferences unconditionally alive */
        if (this.imageView4 == null) {
            this.imageView4 = (ImageView) tabHost.findViewById(R.id.app_icon);
        }
        if (this.imageView3 == null) {
            this.imageView3 = (ImageView) tabHost.findViewById(R.id.back_btn);
        }
        if (this.imageView5 == null) {
            this.imageView5 = (ImageView) tabHost.findViewById(R.id.small_icon);
        }
        if (this.textView11 == null) {
            this.textView11 = (TextView) tabHost.findViewById(R.id.found_count);
        }
        if (this.textView7 == null) {
            this.textView7 = (TextView) tabHost.findViewById(R.id.app_name);
        }
        if (this.listView2 == null) {
            this.listView2 = (ListView) tabHost.findViewById(R.id.addr_list);
        }

        /* dex :goto_8 - close the apk again */
        if (zipFile != null) {
            try {
                zipFile.close();
            } catch (Throwable e) {
                WriteHelper.getS("Failed close apk", e);
            }
        }

        /* dex :goto_9 - the real service setup */
        this.textView8 = (TextView) tabHost.findViewById(R.id.filter);
        this.textView9 = (TextView) tabHost.findViewById(R.id.value_format);
        this.view13 = tabHost.findViewById(R.id.info_mem);
        this.textView10 = (TextView) tabHost.findViewById(R.id.saved_format);
        /* dex: no check-cast here - the original stores the raw View */
        this.view14 = tabHost.findViewById(R.id.count_wait);
        this.view15 = tabHost.findViewById(R.id.info_cnt);
        Config.load();
        runL1();
        this.view4 = tabHost.findViewById(R.id.search_page);
        this.view5 = tabHost.findViewById(R.id.saved_page);
        this.view6 = tabHost.findViewById(R.id.memory_editor_page);
        this.view8 = tabHost.findViewById(R.id.config_page);
        this.textView4 = (TextView) tabHost.findViewById(R.id.search_tab_counter);
        this.textView5 = (TextView) tabHost.findViewById(R.id.saved_tab_counter);
        tabHost.setup();
        showTabIndicatorHolo("settings", R.id.config_page, R.id.config_tab_icon);
        showTabIndicatorHolo("agent", R.id.nexus_panel_agent, R.id.nexus_agent_tab_icon);
        showTabIndicatorHolo("search", R.id.search_page, R.id.search_tab_icon);
        showTabIndicatorHolo("saved", R.id.saved_page, R.id.saved_tab_icon);
        showTabIndicatorHolo("memory", R.id.memory_editor_page, R.id.memory_tab_icon);
        showTabIndicatorHolo("debug", R.id.nexus_panel_debug, R.id.nexus_debug_tab_icon);
        TabWidget tabWidget = tabHost.getTabWidget();
        for (int i = 0; i < tabWidget.getTabCount(); i++) {
            View tabView = tabWidget.getChildTabViewAt(i);
            int id;
            if (i == 0) {
                id = R.id.config_tab;
            } else if (i == 1) {
                id = R.id.nexus_tab_agent;
            } else if (i == 2) {
                id = R.id.search_tab;
            } else if (i == 3) {
                id = R.id.saved_tab;
            } else if (i == 4) {
                id = R.id.memory_tab;
            } else if (i == 5) {
                id = R.id.nexus_tab_debug;
            } else {
                tabView = null;
                id = 0;
            }
            if (tabView instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) tabView;
                for (int j = 0; j < viewGroup.getChildCount(); j++) {
                    try {
                        View childAt = viewGroup.getChildAt(j);
                        if (childAt != null) {
                            childAt.setVisibility(8);
                        }
                    } catch (ArrayIndexOutOfBoundsException unused) {
                    }
                }
                if (viewGroup.getLayoutParams() instanceof LinearLayout.LayoutParams) {
                    viewGroup.setLayoutParams(new LinearLayout.LayoutParams(0, -2, 1.0f));
                }
                viewGroup.setMinimumWidth(0);
                viewGroup.setMinimumHeight(0);
                viewGroup.setPadding(0, 0, 0, 0);
                View tabIcon = tabHost.findViewById(id);
                viewGroup.addView(Tools.getParent3(tabIcon));
                ViewGroup.LayoutParams layoutParams = tabIcon.getLayoutParams();
                if (layoutParams instanceof LinearLayout.LayoutParams) {
                    ((LinearLayout.LayoutParams) layoutParams).gravity = 17;
                }
                if (layoutParams instanceof RelativeLayout.LayoutParams) {
                    ((RelativeLayout.LayoutParams) layoutParams).addRule(13, -1);
                }
                tabIcon.setLayoutParams(layoutParams);
            }
        }
        tabWidget.setMinimumWidth(0);
        tabWidget.setMinimumHeight(0);
        this.view3 = tabHost.findViewById(R.id.menu_btn);
        this.imageView2 = (ImageView) tabHost.findViewById(R.id.menu_btn_land);
        ListView listView = (ListView) tabHost.findViewById(R.id.saved_list);
        this.listView3 = listView;
        listView.setEmptyView(tabHost.findViewById(R.id.empty_list_view));
        this.listView4 = (ListView) tabHost.findViewById(R.id.mem_listview);
        this.imageButton2 = (ImageButton) tabHost.findViewById(R.id.list_refresh);
        this.imageButton3 = (ImageButton) tabHost.findViewById(R.id.process_pause);
        this.listView5 = (ListView) tabHost.findViewById(R.id.config_list);
        this.textView6 = (TextView) tabHost.findViewById(R.id.status_bar);
        this.flag13 = true;
        this.imageView5.setVisibility(4);
        tabHost.setOnTabChangedListener(new TabChangeListener(this));
        FilterClickListener_2 filterListener = new FilterClickListener_2(this);
        this.filterClickListener = filterListener;
        this.view15.setOnClickListener(filterListener);
        this.view15.setTag(this.filterClickListener);
        ClickListener3 valueFormatListener = new ClickListener3(this, R.string.value_format, R.drawable.ic_playlist_check_white_24dp);
        this.toolsClickListener = valueFormatListener;
        this.textView9.setOnClickListener(valueFormatListener);
        this.textView10.setOnClickListener(this.toolsClickListener);
        this.textView6.setOnClickListener(this);
        this.showApp = (ShowApp) TabIndicatorHoloInflater.getInflate(R.layout.show_app, null);
        this.imageButton3.setOnClickListener(this);
        tabHost.setCurrentTab(2);
        this.imageView3.setOnClickListener(this);
        ActivityManager activityManager;
        try {
            activityManager = (ActivityManager) getSystemService2("activity");
        } catch (Throwable e) {
            WriteHelper.getL("Failed get service activity", e);
            activityManager = null;
        }
        this.helpGameNotHelper = new HelpGameNotHelper(activityManager, Tools.getPackageManager2());
        this.exitHelper.runStart2();
        this.exitHelper.runG();
        this.hotPoint2 = HotPoint.getInstance();
        this.toolsHelper4 = new ToolsHelper4();
        EMaxShowHelper.handleEMaxShow(this);
        Config.fitIcon(this.imageView2);
        Config.fitIcon(this.imageView3);
        Config.fitIcon(this.imageView);
        this.imageView.setOnClickListener(this);
        ToolsClickListener[][] toolbarButtons = NESTED_ARRAY;
        handleIcSpeedometerWhite(toolbarButtons);
        handleIcDownloadWhite(toolbarButtons);
        handleAdapter(toolbarButtons);
        runAdapter();
        for (int i = 0; i < this.wrapLayoutArray.length; i++) {
            WrapLayout wrapLayout = this.wrapLayoutArray[i];
            wrapLayout.removeAllViews();
            ToolsClickListener[] buttons = toolbarButtons[i];
            for (int j = 0; j < buttons.length; j++) {
                ToolsClickListener button = buttons[j];
                button.handleG(i, j);
                wrapLayout.addView(button.applyOnLongClick(true));
            }
        }
        this.imageButton2.setOnClickListener(this);
        ClickListener5 tag = new ClickListener5(this, "tmp");
        this.view3.setTag(tag);
        this.imageView2.setTag(tag);
        ClickListener8 menuListener = new ClickListener8(this, toolbarButtons);
        this.view3.setOnClickListener(menuListener);
        this.imageView2.setOnClickListener(menuListener);
        this.imageView4.setOnClickListener(this);
        this.imageView5.setOnClickListener(this);
        this.textView7.setOnClickListener(this);
        runRegisterComponentCallbacks();
        SharedPreferences preferences = Tools.getSharedPreferences2();
        if (preferences.contains("mem-fail")) {
            Config.getOption(R.id.config_memory_access).intValue6 = 0;
            Config.save();
            preferences.edit().remove("mem-fail").commit();
        }
        this.exitHelper.handleB0(getCharAt());
        Inner2 observer = new Inner2(this);
        this.listView2.getAdapter().registerDataSetObserver(observer);
        this.listView3.getAdapter().registerDataSetObserver(observer);
        this.listView4.getAdapter().registerDataSetObserver(observer);
        runAdapter2();
        runL1();
        this.serviceBusyDialogShowListener = new BusyDialog();
        flag17 = true;
        runVisibility();
    }

    public void runA0() {
        runS();
        runH1();
    }

    public boolean isA1() {
        this.hotPoint2.handleT((byte) 1, -1L, 1L, 0, 1, "");
        return this.serviceBusyDialogShowListener.show(true);
    }

    public void runB0() {
        WriteHelper.getD("Service onDestroy");
        handleAddSuppressed(true);
        runUnregisterComponentCallbacks();
        ServiceDialogHelper.runDelete();
    }

    public void runNothingFound() {
        StringBuilder hint = null;
        if (this.longValue4 == 0) {
            hint = new StringBuilder();
            if (this.flag15) {
                hint.append(DHelper.getF(R.string.search_hint));
                hint.append('\n');
                hint.append(DHelper.getF(R.string.speedhack_hint));
            } else {
                hint.append(DHelper.getF(R.string.nothing_found));
                if (Config.searchRanges != -1) {
                    hint.append('\n');
                    hint.append(DHelper.getF(R.string.try_more_ranges));
                }
                if (!this.flag14) {
                    hint.append('\n');
                    hint.append(DHelper.getF(R.string.try_fuzzy_search));
                }
            }
        }
        long shownCount = this.arraycopyHelper.size();
        boolean truncated = EMaxShowHelper.isK();
        StringBuilder countText = new StringBuilder();
        countText.append(" (");
        countText.append(ToolsHelper8.getC(shownCount, 32));
        String totalSuffix = "";
        if (truncated || this.longValue4 != shownCount) {
            totalSuffix = (truncated ? "*" : "") + "/" + ToolsHelper8.getC(this.longValue4, 32);
        }
        countText.append(totalSuffix);
        countText.append(")");
        CharSequence foundCountText = countText.toString();
        String hintText = hint != null ? hint.toString() : null;
        if (SearchResultsAdapter.resultsFormat != 0) {
            foundCountText = Tools.getConcat(foundCountText, " ", MemoryEditorAdapter.formatSummary(SearchResultsAdapter.resultsFormat));
        }
        LooperHelper.handleRunnable3(new Task14(this, hintText, foundCountText));
    }

    public void runC0() {
        if (flag17) {
            handleVisibility(false);
            runOnClick();
        }
    }

    void runOnClick() {
        WriteHelper.getD("ServiceProxy showDialog: " + this.exitDialog);
        if (this.exitDialog != null) {
            WriteHelper.getG("Something going wrong", new RuntimeException("mainDialog != null"));
            this.exitDialog.dismiss();
        }
        this.exitDialog = new ExitDialog(context, this.tabHost2);
        try {
            // Re-entering the panel keeps the previously selected tab (including
            // Agent/Debug); refresh its host since no tab-change event fires.
            nexusDebugTab(this.tabHost2.getCurrentTab());
        } catch (Throwable ignored) {
        }
        int i = 0;
        while (true) {
            WrapLayout[] wrapLayoutArr = this.wrapLayoutArray;
            if (i >= wrapLayoutArr.length) {
                break;
            }
            wrapLayoutArr[i].setFill(Config.fillToolbar - 1);
            i++;
        }
        LooperHelper.handleRunnable3(new Task(this));
        this.showApp.runK();
        this.helpGameNotHelper.isA(this.flag13, null);
        this.hotPoint2.runE();
        runK();
        this.exitHelper.runL();
        if (!this.serviceBusyDialogShowListener.isCreated()) {
            runE0();
            if (flag18) {
                flag18 = false;
                if (this.arraycopyHelper.size() == 0 && this.longValue4 != 0) {
                    handleVisibility(false);
                }
                if (ExitHelper.flag3) {
                    this.serviceFuzzyEqualClickListener.onClick(this.view3);
                } else {
                    this.busyDialogFailClickListener.onClick(this.view3);
                }
            }
        }
        runL1();
        handleRunnable(null);
    }

    /** Nexus: hide the toolbar on the Debug/Agent tabs and hand the host to them. */
    public void nexusDebugTab(int currentTab) {
        TabHost tabHost = this.tabHost2;
        try {
            org.vekendian.nexus.modules.NexusHost.tintFloatChrome(tabHost);
        } catch (Throwable ignored) {
        }
        View toolbar = tabHost == null ? null : tabHost.findViewById(R.id.toolbar_row);
        if (toolbar == null) {
            return;
        }
        if (currentTab == 5) {
            toolbar.setVisibility(8);
            try {
                org.vekendian.nexus.debug.DebugHost.onTabShown(tabHost);
            } catch (Throwable ignored) {
            }
            return;
        }
        if (currentTab == 1) {
            toolbar.setVisibility(8);
            try {
                org.vekendian.nexus.link.AgentHost.onTabShown(tabHost);
            } catch (Throwable ignored) {
            }
            try {
                org.vekendian.nexus.debug.DebugHost.onTabHidden();
            } catch (Throwable ignored) {
            }
            return;
        }
        if (currentTab == 0) {
            toolbar.setVisibility(8);
            try {
                org.vekendian.nexus.modules.NexusHost.populateSettingsValues(tabHost);
            } catch (Throwable ignored) {
            }
            try {
                org.vekendian.nexus.debug.DebugHost.onTabHidden();
            } catch (Throwable ignored) {
            }
            return;
        }
        toolbar.setVisibility(0);
        try {
            org.vekendian.nexus.debug.DebugHost.onTabHidden();
        } catch (Throwable ignored) {
        }
    }

    public void handleD0(int i) {
        if (Config.hotKey == 0 || i != Config.hotKey) {
            return;
        }
        LooperHelper.handleRunnable3(new Task15(this));
    }

    public void handleRunnable(Runnable task) {
        if (task == null) {
            ArrayList pendingTasks = this.arrayList3;
            this.arrayList3 = new ArrayList();
            Iterator it = pendingTasks.iterator();
            while (it.hasNext()) {
                try {
                    ((Runnable) it.next()).run();
                } catch (Throwable e) {
                    WriteHelper.getS("Failed showScriptEnd", e);
                }
            }
            return;
        }
        if (this.exitDialog == null) {
            this.arrayList3.add(task);
            return;
        }
        try {
            task.run();
        } catch (Throwable e) {
            WriteHelper.getS("Failed showScriptEnd", e);
        }
    }

    void runConfigSpeedhackFunctions() {
        TextView appNameView = this.textView7;
        if (appNameView != null && this.z1_d3 == null && this.exitHelper.inOut2.isFlag4()) {
            appNameView.setText(DHelper.getF(R.string.loading));
        }
        TextView statusBarView = this.textView6;
        if (statusBarView != null) {
            String strValueOf = String.valueOf(' ');
            statusBarView.setText(Tools.getConcat(DHelper.getF(R.string.wait_daemon - (strValueOf.length() * 10)), " ", this.exitHelper.getDaemonBad(), strValueOf.substring(0, 1), Config.getOption(R.id.config_speedhack_functions - (strValueOf.length() * 7)).getDisplayText(), strValueOf.substring(0, 1), Integer.toString(Tools.getL0(getZ2()) * strValueOf.length())));
        }
    }

    public void runE02() {
        handleF0((byte) 0);
    }

    public void runE1() {
        WriteHelper.getD("startHotkeyDetection: " + this.hotPoint2);
        HotPoint hotPoint = this.hotPoint2;
        if (hotPoint == null) {
            return;
        }
        hotPoint.runM();
        this.exitHelper.runL();
    }

    public void handleF0(byte requestId) {
        this.exitHelper.handleC(requestId);
        this.savedListAdapter5.reloadValues();
        handleVisibility(false);
        handleAdapter2(this.listView4);
        handleAdapter2(this.listView3);
    }

    public void handleRecordEndedWriter(ScriptRecorder recorder) {
        runO();
        this.c2Var3 = recorder;
        LooperHelper.handleRunnable3(new RecordTask(this));
    }

    public void runG0() {
        View view = this.view10;
        if (view == this.view4 || view == this.view5 || view == this.view6) {
            Tools.isCallOnClick(this.view3);
        }
    }

    public void runG1() {
        WriteHelper.getD("stopHotkeyDetection: " + this.hotPoint2);
        HotPoint hotPoint = this.hotPoint2;
        if (hotPoint == null) {
            return;
        }
        hotPoint.runE();
    }

    public void handleH(long address) {
        LooperHelper.handleRunnable3(new AllocateFailTask(this, address));
    }

    public void handleCharSequence(CharSequence charSequence) {
        handleLength(charSequence, -1L, 1L, 0, 1, 0L);
    }

    void runH1() {
        WriteHelper.getD("stopService");
        if (flag16) {
            WriteHelper.getD("Service stopService: already");
            return;
        }
        flag16 = true;
        this.exitHelper.runP0();
        this.hotPoint2.runN();
        runOnDestroy();
    }

    public void handleLength(CharSequence message, long progress, long total, int stage, int stageCount, long foundCount) {
        StringBuilder percentText = null;
        if (progress > 0 && total != 0) {
            percentText = new StringBuilder();
            percentText.append(Tools.getConfigNumberLocale("%.2f", Double.valueOf((progress * 100.0d) / total)));
            percentText.append(" %");
        }
        this.serviceBusyDialogShowListener.postProgress(message, progress, total, stage, stageCount, foundCount, percentText == null ? "" : percentText.toString());
        if (percentText != null) {
            percentText.setLength(4);
            percentText.append('%');
        }
        this.hotPoint2.handleT((byte) 0, progress, total, stage, stageCount, percentText == null ? "" : percentText.toString());
    }

    public void runLaunchIntentFor() {
        if (FloatWindowParams.floatingWindowsEnabled) {
            if (this.exitDialog == null) {
                runC0();
                return;
            } else {
                runT2();
                return;
            }
        }
        try {
            if (this.exitDialog != null && MainActivity.instance != null && MainActivity.instance.isInForeground()) {
                ToolsHelperProcessName processInfo = this.z1_d3;
                if (processInfo != null) {
                    String packageName = processInfo.text3;
                    Intent launchIntent = context.getPackageManager().getLaunchIntentForPackage(packageName);
                    if (launchIntent == null) {
                        launchIntent = new Intent("android.intent.action.MAIN");
                        launchIntent.setPackage(packageName);
                    }
                    launchIntent.setFlags(131072);
                    context.startActivity(launchIntent);
                    return;
                }
                return;
            }
            String packageName = context.getPackageName();
            Intent launchIntent = context.getPackageManager().getLaunchIntentForPackage(packageName);
            if (launchIntent == null) {
                String activityClassName = MainActivity.getLaunchActivityClassName();
                Tools.handlePackageName(300, new ComponentName(packageName, activityClassName), 1);
                launchIntent = new Intent("android.intent.action.MAIN").setClassName(packageName, activityClassName);
            }
            launchIntent.setFlags(131072);
            context.startActivity(launchIntent);
            if (this.exitDialog == null) {
                runC0();
            }
        } catch (Throwable e) {
            WriteHelper.getS("bring to front fail", e);
        }
    }

    public void handleJ2(int selectionMode) {
        Tools.handleN(getZ2(), selectionMode);
        runU();
    }

    public void handleRecordEndedWriter2(ScriptRecorder recorder) {
        LooperHelper.handleRunnable3(new Task7(this));
        if (this.c2Var3 == recorder) {
            this.c2Var3 = null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:61:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:64:0x01de  */
    /* JADX WARN: Code duplicated, block: B:66:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:68:0x0205  */
    /* JADX WARN: Code duplicated, block: B:70:0x0209  */
    /* JADX WARN: Code duplicated, block: B:72:0x0239  */
    /* JADX WARN: Code duplicated, block: B:73:0x023b  */
    /* JADX WARN: Code duplicated, block: B:76:0x024d  */
    /* JADX WARN: Code duplicated, block: B:78:0x025a  */
    /* JADX WARN: Code duplicated, block: B:80:0x025f  */
    /* JADX WARN: Code duplicated, block: B:81:0x026c  */
    /* JADX WARN: Code duplicated, block: B:83:0x0271  */
    /* JADX WARN: Code duplicated, block: B:90:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:66:0x01e8, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:70:0x0209, please report this as an issue */
    public void handleResetSearch(int errorCode) {
        runS();
        boolean resetResults = errorCode <= 100;
        /* dex: v10 is the id of the action/title line, v13 the id of the
           error description and v0 the optional extra text. */
        int titleId = R.string.reset_search;
        int bodyId = R.string.unknown_error;
        String extra = null;
        if (errorCode == 1) {
            bodyId = R.string.out_of_memory;
        } else if (errorCode == 2) {
            bodyId = R.string.bug_detected;
        } else if (errorCode == 3) {
            titleId = R.string.fix_path;
            bodyId = R.string.disk_full;
        } else if (errorCode == 4) {
            titleId = R.string.fix_path;
            bodyId = R.string.io_error;
        } else if (errorCode == 9) {
            StringBuilder sb = new StringBuilder();
            sb.append(DHelper.getF(R.string.maps_failed));
            sb.append("\n\n");
            sb.append(DHelper.getF(R.string.game_protected));
            String text = sb.toString();
            if (Config.inVirtualSpace) {
                sb = new StringBuilder();
                sb.append(text);
                sb.append("\n\n");
                sb.append(DHelper.getF(R.string.need_root));
                text = sb.toString();
            }
            extra = getI(text);
            bodyId = R.string.io_error;
        } else if (errorCode == 10) {
            StringBuilder sb = new StringBuilder();
            sb.append(DHelper.getF(R.string.maps_failed));
            sb.append("\n\n");
            sb.append(DHelper.getF(Config.inVirtualSpace ? R.string.vspace_error : R.string.root_error));
            extra = sb.toString();
            bodyId = R.string.io_error;
        } else if (errorCode == 105) {
            /* dex :pswitch_3 - check whether the target process is optimised */
            int t105 = R.string.reset_search;
            String e105 = null;
            if (Config.inVirtualSpace) {
                int flags = 0;
                boolean flagsKnown = false;
                try {
                    flags = Tools.getRethrow(Config.vSpaceHostPackage).flags;
                    flagsKnown = true;
                } catch (Throwable e) {
                    WriteHelper.getS("Failed check vSpace: " + Config.vSpaceHostPackage, e);
                    e105 = null;
                    t105 = R.string.reset_search;
                }
                if (flagsKnown) {
                    if ((flags & 2) == 0) {
                        try {
                            e105 = Tools.getConfigNumberLocale(DHelper.getF(R.string.not_optimized2), Config.vSpaceHostLabel, Config.vSpaceHostLabel);
                            t105 = R.string.not_optimized2;
                        } catch (Throwable e) {
                            WriteHelper.getS("Failed check vSpace: " + Config.vSpaceHostPackage, e);
                            e105 = null;
                            t105 = R.string.not_optimized2;
                        }
                    } else {
                        e105 = null;
                        t105 = R.string.reset_search;
                    }
                }
            } else {
                e105 = null;
                t105 = R.string.reset_search;
            }
            /* dex :goto_3 - the eperm description is only built when the
               optimised check did not produce a message */
            if (t105 == R.string.reset_search) {
                StringBuilder sb = new StringBuilder();
                sb.append(DHelper.getF(R.string.eperm_error_descr_0));
                sb.append('\n');
                sb.append(1);
                sb.append(": ");
                sb.append(DHelper.getF(R.string.eperm_error_descr_3));
                sb.append('\n');
                sb.append(2);
                sb.append(": ");
                sb.append(DHelper.getF(Config.inVirtualSpace ? R.string.eperm_error_descr_5 : R.string.eperm_error_descr_4));
                e105 = sb.toString();
            }
            titleId = t105;
            bodyId = R.string.eperm_error;
            extra = e105;
        } else if (errorCode == 106) {
            /* dex :pswitch_2 */
            StringBuilder sb = new StringBuilder();
            sb.append(DHelper.getF(R.string.eperm_error_descr_0));
            sb.append('\n');
            sb.append(1);
            sb.append(": ");
            sb.append(DHelper.getF(R.string.eperm_error_descr_1));
            sb.append('\n');
            sb.append(64);
            sb.append(": ");
            sb.append(DHelper.getF(R.string.eperm_error_descr_2));
            extra = getI(sb.toString());
            bodyId = R.string.eperm_error_defend;
        } else if (errorCode == 107) {
            /* dex :pswitch_1 */
            titleId = R.string.speedhack_fail;
            bodyId = R.string.speedhack_fail;
            extra = null;
        } else if (errorCode == 108) {
            /* dex :pswitch_0 */
            extra = Tools.getN1(R.string.too_many_union_numbers) + ": 64";
            bodyId = R.string.error;
        }
        if (extra == null) {
            extra = DHelper.getF(titleId);
        }
        String body = DHelper.getF(bodyId);
        String codeTitle = "{" + errorCode + '}';
        if (this.sparseBooleanArray.get(errorCode)) {
            long now = System.currentTimeMillis();
            if (longValue < now) {
                longValue = now + 2000;
                Tools.handleK1(codeTitle + DHelper.getF(bodyId), 0);
            }
            if (resetResults) {
                handleQ(true);
            }
            return;
        }
        this.sparseBooleanArray.put(errorCode, true);
        AlertDialog.Builder builder = KeyboardHelper.getBuilder().setCustomTitle(Tools.getView3(codeTitle)).setMessage(body + "\n\n" + extra);
        String text = DHelper.getF(R.string.ok);
        DialogInterface.OnClickListener okListener = resetResults ? new ClickListener15(this) : null;
        AlertDialog.Builder cancelable = builder.setPositiveButton(text, okListener).setCancelable(false);
        String neutralText = null;
        DialogInterface.OnClickListener neutralListener = null;
        if (titleId == R.string.fix_path) {
            neutralText = DHelper.getF(R.string.fix_it);
            neutralListener = new ClickListener16(this);
        } else if (bodyId == R.string.eperm_error_defend) {
            neutralText = DHelper.getF(R.string.help);
            neutralListener = new HelpGamesClickListener(this);
        } else if (titleId == R.string.not_optimized2) {
            neutralText = DHelper.getF(R.string.fix_it);
            neutralListener = new OpenUrlClickListener("kwws=22jdphjxdugldq1qhw2iruxp2wrslf24<7540yluwxdo0vsdfhv0wr0uxq0jdphjxdugldq0zlwkrxw0urrw2");
        }
        if (neutralListener != null) {
            cancelable.setNeutralButton(neutralText, neutralListener);
        }
        KeyboardHelper.handleBuilder(cancelable);
    }

    void runAdapter2() {
        int searchCount = this.listView2.getAdapter().getCount();
        this.textView4.setVisibility(searchCount == 0 ? 8 : 0);
        this.textView4.setText(Integer.toString(searchCount));
        int savedCount = this.listView3.getAdapter().getCount();
        this.textView5.setVisibility(savedCount == 0 ? 8 : 0);
        this.textView5.setText(Integer.toString(savedCount));
        runP1();
    }

    public void runStart() {
        if (!flag2 || (Config.intValue2 & 2048) == 0 || this.z1_d3 == null || !ToolsHelper6.isP()) {
            return;
        }
        flag2 = false;
        new LastRunThread(new Task8(this), "CheckLibs").start();
    }

    /* JADX WARN: Code duplicated, block: B:100:0x00db A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:101:0x00c2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:102:0x00c9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:103:0x00dd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:35:0x00ae A[Catch: all -> 0x005c, TRY_LEAVE, TryCatch #3 {all -> 0x005c, blocks: (B:5:0x002a, B:7:0x0032, B:9:0x0043, B:11:0x0049, B:21:0x0073, B:25:0x0081, B:26:0x0085, B:29:0x0091, B:33:0x009c, B:35:0x00ae, B:19:0x006b), top: B:84:0x002a, inners: #6 }] */
    /* JADX WARN: Code duplicated, block: B:37:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:40:0x00be A[Catch: all -> 0x00cd, TryCatch #5 {all -> 0x00cd, blocks: (B:38:0x00b8, B:40:0x00be, B:42:0x00c2, B:55:0x00e6, B:45:0x00ca, B:48:0x00cf, B:67:0x011d, B:56:0x00f5, B:58:0x00fa, B:60:0x0106, B:62:0x010d, B:63:0x0110, B:64:0x0113, B:65:0x0119), top: B:86:0x00b8 }] */
    /* JADX WARN: Code duplicated, block: B:43:0x00c7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:48:0x00cf A[Catch: all -> 0x00cd, TryCatch #5 {all -> 0x00cd, blocks: (B:38:0x00b8, B:40:0x00be, B:42:0x00c2, B:55:0x00e6, B:45:0x00ca, B:48:0x00cf, B:67:0x011d, B:56:0x00f5, B:58:0x00fa, B:60:0x0106, B:62:0x010d, B:63:0x0110, B:64:0x0113, B:65:0x0119), top: B:86:0x00b8 }] */
    /* JADX WARN: Code duplicated, block: B:50:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:54:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:58:0x00fa A[Catch: all -> 0x00cd, TryCatch #5 {all -> 0x00cd, blocks: (B:38:0x00b8, B:40:0x00be, B:42:0x00c2, B:55:0x00e6, B:45:0x00ca, B:48:0x00cf, B:67:0x011d, B:56:0x00f5, B:58:0x00fa, B:60:0x0106, B:62:0x010d, B:63:0x0110, B:64:0x0113, B:65:0x0119), top: B:86:0x00b8 }] */
    /* JADX WARN: Code duplicated, block: B:60:0x0106 A[Catch: all -> 0x00cd, TryCatch #5 {all -> 0x00cd, blocks: (B:38:0x00b8, B:40:0x00be, B:42:0x00c2, B:55:0x00e6, B:45:0x00ca, B:48:0x00cf, B:67:0x011d, B:56:0x00f5, B:58:0x00fa, B:60:0x0106, B:62:0x010d, B:63:0x0110, B:64:0x0113, B:65:0x0119), top: B:86:0x00b8 }] */
    /* JADX WARN: Code duplicated, block: B:62:0x010d A[Catch: all -> 0x00cd, TryCatch #5 {all -> 0x00cd, blocks: (B:38:0x00b8, B:40:0x00be, B:42:0x00c2, B:55:0x00e6, B:45:0x00ca, B:48:0x00cf, B:67:0x011d, B:56:0x00f5, B:58:0x00fa, B:60:0x0106, B:62:0x010d, B:63:0x0110, B:64:0x0113, B:65:0x0119), top: B:86:0x00b8 }] */
    /* JADX WARN: Code duplicated, block: B:81:0x0177  */
    /* JADX WARN: Code duplicated, block: B:99:0x0110 A[SYNTHETIC] */
    public void handleOutOfMemory(GgNoopHelper6 buffer) throws Throwable {
        ToolsHelper scrollState = Tools.getChildAt2(this.listView2);
        byte requestId = buffer.getPosition3();
        long[] checkedAddresses = null;
        int[] checkedTypes = null;
        int checkedCount = 0;
        boolean z2;
        int dataEnd;
        SearchResultList arraycopyHelper = this.arraycopyHelper;
        NumberNameHelper result = new NumberNameHelper();
        int showLimit = EMaxShowHelper.getIntValue();
        try {
            buffer.runPosition();
            dataEnd = (buffer.getCapacity() - buffer.getPosition2()) - 1;
            buffer.getInt();
            synchronized (arraycopyHelper) {
                /* dex :try_start_1 - remember whether the checked data was
                   already saved before it is invalidated */
                z2 = flag4;
                flag4 = false;
                if (!z2) {
                    /* dex :try_start_2 - collect the addresses of the ranges
                       that are currently marked */
                    try {
                        int resultCount = arraycopyHelper.size();
                        long[] addresses = new long[resultCount];
                        int[] types = new int[resultCount];
                        NumberNameHelper checkedItem = new NumberNameHelper();
                        int collected = 0;
                        for (int i6 = 0; i6 < resultCount; i6++) {
                            if (arraycopyHelper.isSelected(i6)) {
                                arraycopyHelper.get(i6, checkedItem);
                                addresses[collected] = checkedItem.longValue;
                                int i13 = collected + 1;
                                types[collected] = NumberNameHelper.getW(checkedItem.intValue);
                                collected = i13;
                            }
                        }
                        checkedAddresses = addresses;
                        checkedTypes = types;
                        checkedCount = collected;
                    } catch (OutOfMemoryError e2) {
                        /* dex :catch_0 -> :goto_2 */
                        WriteHelper.getL("Failed save checked data", e2);
                        checkedAddresses = null;
                        checkedTypes = null;
                        checkedCount = 0;
                    }
                }
                /* dex :goto_3 */
                arraycopyHelper.clear();
                int capacity = dataEnd / (InOut.intValue + 12);
                if (requestId == 0 && capacity > showLimit) {
                    capacity = showLimit;
                }
                arraycopyHelper.ensureCapacity(capacity);
                int checkedIndex = 0;
                /* dex :goto_4 */
                while (dataEnd - buffer.getPosition2() > 10 && (requestId != 0 || arraycopyHelper.size() < showLimit)) {
                    /* dex :goto_5 */
                    long address = buffer.getLong();
                    long jH = buffer.getLong2();
                    int type = buffer.getInt();
                    result.longValue = address;
                    result.intValue = type;
                    boolean checked;
                    if (checkedAddresses != null) {
                        /* dex :goto_6 - look for the address in the saved set */
                        int typeKey = NumberNameHelper.getW(type);
                        checked = z2;
                        while (checkedIndex < checkedCount) {
                            long checkedAddress = checkedAddresses[checkedIndex];
                            if (checkedAddress == address) {
                                int checkedType = checkedTypes[checkedIndex];
                                if (checkedType == typeKey) {
                                    checkedIndex = checkedIndex + 1;
                                    checked = true;
                                    break;
                                } else if (checkedType > typeKey) {
                                    break;
                                }
                            } else if (!Tools.isS1(checkedAddress, address)) {
                                break;
                            }
                            checkedIndex++;
                        }
                    } else {
                        checked = z2;
                    }
                    arraycopyHelper.add(address, jH, type, checked);
                }
                /* dex :goto_b */
                arraycopyHelper.trimToSize();
                if (requestId != 0) {
                    int count = arraycopyHelper.size();
                    ArrayList arrayList = new ArrayList(count);
                    for (int i4 = 0; i4 < count; i4++) {
                        NumberNameHelper numberNameHelper = arraycopyHelper.get(i4, null);
                        if (numberNameHelper != null) {
                            arrayList.add(numberNameHelper);
                        }
                    }
                    arrayList.trimToSize();
                    Script.handleD3(requestId, arrayList);
                }
            }
        } catch (UncheckedIOException e2) {
            /* dex :catch_1 / :catch_3 -> :goto_10 - the dex catches a plain java.io.IOException here; the buffer based reader of android.ext.w can only raise the unchecked variant, so the handler keeps the matching unchecked type. */
            WriteHelper.getL("Failed read", e2);
        } catch (OutOfMemoryError e) {
            /* dex :catch_2 / :catch_4 -> :goto_11 */
            int listSize = this.arraycopyHelper.size();
            this.arraycopyHelper.clear();
            this.arraycopyHelper.trimToSize();
            Tools.handleH1(R.string.out_of_memory_error);
            WriteHelper.getS("list.size() = " + listSize + "; show count = " + EMaxShowHelper.getIntValue(), e);
        }
        /* dex :goto_12 */
        this.handleListAdapter(this.listView2.getAdapter());
        this.runNothingFound();
        if (requestId == 0) {
            this.longValue3++;
        }
        Tools.handleListView(this.listView2, scrollState);
        instance.runP1();
        this.handleX(requestId, null);
    }

    public void runL1() {
        handleAddSuppressed(false);
    }

    public void runM2() {
        handleQ(false);
    }

    public void handleScript(Script endedScript) {
        LooperHelper.handleRunnable3(new Task5(this));
        if (this.script2 == endedScript) {
            this.script2 = null;
        }
    }

    public void handleAddSuppressed(boolean hide) {
        if (ServiceDialogHelper.flag2) {
            hide = true;
        }
        try {
            int attempts = Config.vSpaceReal ? 4 : 2;
            Throwable previousError = null;
            int attempt = 0;
            while (attempt < attempts) {
                boolean useVirtualContext = attempt >= 2;
                try {
                    Context applicationContext = context.getApplicationContext();
                    if (useVirtualContext) {
                        applicationContext = Config.wrapForHostPackage(applicationContext);
                    }
                    NotificationManager notificationManager = (NotificationManager) applicationContext.getSystemService("notification");
                    if ((hide || !MainService4.flag2) && (Config.intValue2 & 256) == 0) {
                        if (attempt == 0) {
                            WriteHelper.getD("cancel notification");
                            if (MainService4.mainService4 != null) {
                                MainService4.mainService4.stopForeground(true);
                            }
                        }
                        if (notificationManager != null) {
                            notificationManager.cancel(1);
                            notificationManager.cancelAll();
                            return;
                        }
                    } else {
                        if (attempt == 0) {
                            WriteHelper.getD("add notification");
                        }
                        if (notificationManager != null) {
                            Notification notification = getIcCellphoneScreenshot(attempt % 2 == 0, useVirtualContext);
                            notificationManager.notify(1, notification);
                            if (MainService4.mainService4 != null) {
                                MainService4.mainService4.startForeground(1, notification);
                                WriteHelper.getD("startForeground 2." + attempt);
                                return;
                            }
                            return;
                        }
                    }
                    WriteHelper.getD("Failed get NotificationManager " + attempt);
                } catch (Throwable e) {
                    if (previousError != null) {
                        e.addSuppressed(previousError);
                    }
                    if (attempt == attempts - 1) {
                        WriteHelper.getS("Failed startForeground " + attempt, e);
                        LastRunFailedHelper.getConfigAcceleration(Thread.currentThread(), e, false);
                    }
                    previousError = e;
                }
                attempt++;
            }
        } catch (Throwable e) {
            WriteHelper.getThrowable(e);
        }
    }

    public void handleN(byte requestId) {
        handleO(requestId, false);
    }

    public void handleScript2(Script startedScript) {
        LooperHelper.handleRunnable3(new InterruptTask(this));
    }

    void runIcPauseWhite() {
        this.imageButton3.setImageResource(!this.flag8 ? R.drawable.ic_pause_white_18dp : R.drawable.ic_play_arrow_white_18dp);
    }

    void handleO(byte requestId, boolean showHint) {
        handleAdapter3(requestId, showHint, true);
    }

    public void handleFoundCount(byte requestId, long foundCount, long j2, int i) {
        this.longValue4 = foundCount;
        if (i == 0) {
            runS();
            flag4 = true;
            if (requestId == 0) {
                if (EMaxShowHelper.isK() || Config.searchHelper == 0 || foundCount <= EMaxShowHelper.getIntValue()) {
                    handleVisibility(true);
                } else {
                    runT2();
                    Tools.handleJ1(DHelper.getF(R.string.search_helper) + ' ' + Tools.getConfigNumberLocale(DHelper.getF(R.string.found_count), Long.valueOf(foundCount)));
                    flag18 = Config.searchHelper == 2;
                }
            }
        }
        if (this.longValue4 == 0) {
            handleAdapter3((byte) 0, false, false);
        }
    }

    public void handleWrite(boolean attachFirst) {
        if (attachFirst) {
            runQ();
        }
        double speed = this.toolsHelper4.getDoubleValue();
        handleT0((byte) 0, speed);
        ScriptRecorder recorder = instance.c2Var3;
        if (recorder != null) {
            recorder.write("gg.setSpeed(");
            recorder.write(Double.toString(speed));
            recorder.write(")\n");
        }
    }

    @Override
    public void onClick(View v) {
        /* dex: the identity comparisons come first, the sparse switch on the
           view id is only reached for views that are not part of the
           overlay chrome. */
        if (v == this.imageView4 || v == this.imageView5 || v == this.textView7) {
            this.handleR(true);
            return;
        }
        if (v == this.imageButton2) {
            this.runE0();
            return;
        }
        if (v == this.imageView3) {
            this.runT2();
            return;
        }
        if (v == this.imageButton3) {
            this.isWrite(true);
            return;
        }
        if (v == this.textView6) {
            Config.getOption(R.id.config_ranges).showDialog();
            return;
        }
        if (v == null) {
            return;
        }
        Object tag = v.getTag();
        int id;
        if (tag instanceof Integer) {
            id = ((Integer) tag).intValue();
        } else {
            id = v.getId();
        }
        switch (id) {
            case R.drawable.ic_ui_button_24dp:
                /* dex :sswitch_6 */
                this.flag12 = true;
                return;
            case R.id.abort_button:
                /* dex :sswitch_5 */
                this.exitHelper.runH();
                this.runS();
                return;
            case R.id.hot_frame:
                /* dex :sswitch_4 */
                this.runC0();
                return;
            case R.id.more_btn:
                /* dex :sswitch_3 */
                Tools.isCallOnClick(this.view3);
                return;
            case R.string.hide:
                /* dex :sswitch_0 */
                this.runT2();
                return;
            case R.string.interrupt:
                /* dex :sswitch_2 - the running script */
                String string = "?";
                Script script = this.script2;
                if (script != null) {
                    Object obj = script.file3;
                    if (obj != null) {
                        string = obj.toString();
                        if (string.length() > 250) {
                            string = string.substring(0, 250) + "...";
                        }
                    }
                } else {
                    string = "??";
                }
                AlertDialog.Builder message = KeyboardHelper.getBuilder().setCustomTitle(Tools.getView3(Tools.getN1(R.string.script))).setMessage(string);
                KeyboardHelper.handleBuilder(message.setPositiveButton(DHelper.getF(R.string.interrupt), new ClickListener11(this)).setNegativeButton(DHelper.getF(R.string.no), null));
                return;
            case R.string.record:
                /* dex :sswitch_1 - the running recording */
                String message3 = "?";
                ScriptRecorder c2Var = this.c2Var3;
                if (c2Var != null) {
                    message3 = c2Var.getPath();
                }
                AlertDialog.Builder message2 = KeyboardHelper.getBuilder().setCustomTitle(Tools.getView3(Tools.getN1(R.string.record_script))).setMessage(message3);
                KeyboardHelper.handleBuilder(message2.setPositiveButton(DHelper.getF(R.string.stop), new ClickListener14(this)).setNegativeButton(DHelper.getF(R.string.no), null));
                return;
            default:
                return;
        }
    }

    @Override
    public boolean onLongClick(View v) {
        this.helpGameNotHelper.isA(false, new Task12(this));
        handleWrite(false);
        this.hotPoint2.runVisibilitySpeedhack2();
        return true;
    }

    void handleAdapter3(byte requestId, boolean showHint, boolean notifyDaemon) {
        if (showHint) {
            this.flag15 = true;
        }
        this.longValue4 = 0L;
        if (notifyDaemon) {
            this.exitHelper.handleL(requestId);
        }
        instance.exitHelper.inOut2.runR();
        SearchResultList arraycopyHelper = this.arraycopyHelper;
        synchronized (arraycopyHelper) {
            try {
                arraycopyHelper.clear();
                arraycopyHelper.trimToSize();
            } catch (Throwable e) {
                throw e;
            }
        }
        handleListAdapter(this.listView2.getAdapter());
        runNothingFound();
        flag18 = false;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:41:0x0113 A[PHI: r9
      0x0113: PHI (r9v16 int) = (r9v2 int), (r9v5 int), (r9v17 int) binds: [B:63:0x019c, B:57:0x0189, B:40:0x0111] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Multi-variable type inference failed */
    public void handleOk(byte requestId, int code, int[] args) {
        SharedPreferences.Editor editor;
        int endedTextId;
        int failedTextId;
        int loadingTextId;
        String loadedMessage;
        int toastDuration;
        AlertDialog.Builder dialogBuilder;
        int featureTextId;
        switch (code) {
            case 0:
                editor = Tools.getSharedPreferences2().edit().putBoolean("mem-fail", true);
                editor.commit();
                break;
            case 1:
                editor = Tools.getSharedPreferences2().edit().remove("mem-fail");
                editor.commit();
                break;
            case 3:
                runS();
                if (requestId == 0) {
                    endedTextId = R.string.dump_ended;
                    Tools.handleI1(endedTextId, 0);
                }
                handleX(requestId, null);
                break;
            case 4:
                runS();
                failedTextId = R.string.dump_failed;
                if (requestId == 0) {
                    Tools.handleH1(failedTextId);
                }
                handleX(requestId, DHelper.getF(failedTextId));
                break;
            case 5:
                if (requestId == 0) {
                    endedTextId = R.string.copy_ended;
                    Tools.handleI1(endedTextId, 0);
                }
                handleX(requestId, null);
                break;
            case 6:
                failedTextId = R.string.copy_failed;
                if (requestId == 0) {
                    Tools.handleH1(failedTextId);
                }
                handleX(requestId, DHelper.getF(failedTextId));
                break;
            case 8:
                this.flag9 = true;
                break;
            case 9:
                this.flag9 = false;
                break;
            case 10:
                if (requestId == 0) {
                    loadingTextId = R.string.speedhack_loading;
                    Tools.handleI1(loadingTextId, 0);
                }
                break;
            case 11:
                if (requestId == 0) {
                    loadedMessage = DHelper.getF(R.string.speedhack_loaded);
                    if (this.flag6) {
                        loadedMessage = loadedMessage + "\n" + DHelper.getF(R.string.speedhack_no_x86);
                    }
                    toastDuration = (this.flag6 ? 1 : 0);
                    Tools.handleK1(loadedMessage, toastDuration);
                }
                this.flag6 = false;
                break;
            case 12:
                if (requestId == 0) {
                    loadingTextId = R.string.patch_loading;
                    Tools.handleI1(loadingTextId, 0);
                }
                break;
            case 13:
                if (requestId == 0) {
                    Tools.handleH1(R.string.patch_loaded);
                    KeyboardHelper.handleBuilder(KeyboardHelper.getBuilder().setCustomTitle(Tools.getView2(R.string.disable_protection)).setMessage(DHelper.getF(R.string.must_restart_if)).setPositiveButton(DHelper.getF(R.string.ok), (DialogInterface.OnClickListener) null));
                }
                handleX(requestId, null);
                break;
            case 14:
                failedTextId = R.string.patch_failed;
                if (requestId == 0) {
                    Tools.handleH1(failedTextId);
                }
                handleX(requestId, DHelper.getF(failedTextId));
                break;
            case 15:
                if (requestId == 0) {
                    loadingTextId = R.string.unrandomizer_loading;
                    Tools.handleI1(loadingTextId, 0);
                }
                break;
            case 16:
                if (requestId == 0) {
                    loadedMessage = DHelper.getF(R.string.unrandomizer_loaded);
                    if (this.flag6) {
                        loadedMessage = loadedMessage + "\n" + DHelper.getF(R.string.speedhack_no_x86);
                    }
                    toastDuration = (this.flag6 ? 1 : 0);
                    Tools.handleK1(loadedMessage, toastDuration);
                }
                this.flag6 = false;
                break;
            case 17:
                if (requestId == 0) {
                    dialogBuilder = KeyboardHelper.getBuilder().setCustomTitle(Tools.getView2(R.string.waitpid_mode)).setMessage(DHelper.getF(R.string.help_waitpid)).setPositiveButton(DHelper.getF(R.string.alternative), new ConfigWaitpidClickListener(this)).setNegativeButton(DHelper.getF(R.string.skip), (DialogInterface.OnClickListener) null);
                    KeyboardHelper.handleBuilder(dialogBuilder);
                }
                break;
            case 18:
                handleX(requestId, null);
                break;
            case 19:
                handleArray(args);
                break;
            case 20:
                AlertDialog.Builder builder = KeyboardHelper.getBuilder();
                StringBuilder sb = new StringBuilder();
                sb.append(DHelper.getF(R.string.ptrace_fail));
                sb.append("\n\n");
                sb.append(DHelper.getF(args[0] != 0 ? R.string.ptrace_fail_partially : R.string.ptrace_fail_full));
                sb.append("\n\n");
                sb.append(DHelper.getF(R.string.ptrace_fail_solve));
                dialogBuilder = builder.setMessage(sb.toString()).setPositiveButton(DHelper.getF(R.string.ok), (DialogInterface.OnClickListener) null);
                KeyboardHelper.handleBuilder(dialogBuilder);
                break;
            case 21:
                if (args[1] != 0) {
                    featureTextId = R.string.feature_hide_4;
                } else if (args[2] != 0) {
                    featureTextId = R.string.feature_firmware;
                } else {
                    if (this.flag5 && (Config.intValue & 131072) != 0) {
                        this.flag5 = false;
                        Config.getOption(R.id.config_ptrace_bypass_mode).showDialog();
                    }
                    featureTextId = R.string.feature_protection;
                }
                Tools.handleK1(DHelper.getF(featureTextId), 1);
                break;
            case 22:
                this.flag6 = true;
                break;
        }
    }

    public void runP1() {
        if (LooperHelper.isMainLooper()) {
            runConfigSpeedhackFunctions();
        } else {
            LooperHelper.handleRunnable3(new Task13(this));
        }
    }

    public void handleQ(boolean showHint) {
        handleO((byte) 0, showHint);
    }

    public void runQ0() {
        runP1();
    }

    public void runVisibility() {
        if (!flag17) {
            return;
        }
        int toolbarIndex = getCurrentTab2() - 2;
        int orientation = Tools.getD1();
        boolean showToolbarRow = (Config.toolbars & (1 << ((toolbarIndex * 2) + orientation))) != 0;
        int backgroundMask = Config.backgrounds;
        if (toolbarIndex >= 0) {
            int[] intArray = this.intArray;
            if (intArray[toolbarIndex] != backgroundMask) {
                intArray[toolbarIndex] = backgroundMask;
                this.tabHost2.getCurrentView().setBackgroundColor((backgroundMask & (1 << toolbarIndex)) == 0 ? 0 : -16777216);
            }
        }
        this.view3.setVisibility((showToolbarRow || orientation != 0) ? 8 : 0);
        this.imageView2.setVisibility(orientation == 1 ? toolbarIndex >= 0 ? 0 : 4 : 8);
        this.imageView.setVisibility(orientation == 0 ? 0 : 8);
        this.view2.setVisibility((toolbarIndex < 0 || !showToolbarRow) ? 8 : 0);
        int index = 0;
        while (true) {
            WrapLayout[] wrapLayoutArr = this.wrapLayoutArray;
            if (index >= wrapLayoutArr.length) {
                return;
            }
            WrapLayout wrapLayout = wrapLayoutArr[index];
            wrapLayout.setFill(Config.fillToolbar - 1);
            wrapLayout.setVisibility(index == toolbarIndex ? 0 : 8);
            long visibleButtons = Config.TOOLBAR_BUTTONS[(index * 2) + orientation];
            for (int buttonIndex = 0; buttonIndex < wrapLayout.getChildCount(); buttonIndex++) {
                try {
                    View childAt = wrapLayout.getChildAt(buttonIndex);
                    if (childAt != null) {
                        childAt.setVisibility(((1L << buttonIndex) & visibleButtons) != 0 ? 0 : 8);
                    }
                } catch (ArrayIndexOutOfBoundsException unused) {
                } catch (Throwable e) {
                    WriteHelper.getThrowable(e);
                }
            }
            index++;
        }
    }

    public void handleR(boolean z) {
        this.helpGameNotHelper.handleB(z);
    }

    public void runR0() {
        runP();
        if (this.flag7) {
            return;
        }
        this.flag7 = true;
        ToolsHelperProcessName processInfo = this.z1_d3;
        String packageName = processInfo == null ? null : processInfo.text3;
        boolean z = processInfo == null ? false : processInfo.flag4;
        handleR(false);
        runClear();
        runS();
        handleExit(packageName, z);
    }

    public void runS() {
        this.hotPoint2.handleT((byte) 2, -1L, 1L, 0, 1, "");
        this.serviceBusyDialogShowListener.dismiss(true);
        this.exitHelper.runM();
        this.exitHelper.runL();
        this.flag11 = false;
    }

    void handleExit(String packageName, boolean z) {
        KeyboardHelper.handleBuilder(KeyboardHelper.getBuilder().setCustomTitle(Tools.getView2(R.string.game_dead)).setItems(new String[]{DHelper.getF(R.string.exit), DHelper.getF(R.string.restart_game), DHelper.getF(R.string.restart_game_without_protection), DHelper.getF(R.string.help_games_protection_title), DHelper.getF(R.string.ok)}, new CancelClickListener(this, packageName, z)).setCancelable(false));
    }

    public void runT2() {
        handleByOption(true);
    }

    public void handleByOption(boolean z) {
        StringBuilder sb;
        String str;
        WriteHelper.getD("ServiceProxy dismissDialog: " + this.exitDialog);
        if (this.exitDialog == null) {
            return;
        }
        this.serviceBusyDialogShowListener.dismiss(false);
        this.exitDialog.dismiss();
        this.exitDialog = null;
        this.showApp.handlePostDelayed(z);
        this.hotPoint2.runM();
        this.flag10 = this.flag8;
        boolean z2 = this.flag9;
        boolean hideFromGame = (Config.intValue & 128) != 0;
        if (this.serviceBusyDialogShowListener.isCreated() && (hideFromGame || z2)) {
            String pausedMessage = Tools.getN1(R.string.paused) + ":\n";
            if (hideFromGame) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(pausedMessage);
                sb2.append("- ");
                sb2.append(Tools.getConfigNumberLocale(DHelper.getF(R.string.by_option), Tools.getN1(R.string.hide_from_game) + ": 1"));
                sb2.append(";\n");
                pausedMessage = sb2.toString();
            }
            if (z2) {
                if ((Config.intValue2 & 4) != 0) {
                    sb = new StringBuilder();
                    sb.append(pausedMessage);
                    sb.append("- ");
                    str = Tools.getConfigNumberLocale(DHelper.getF(R.string.by_option), Tools.getN1(R.string.autopause) + ": " + DHelper.getF(R.string.yes));
                } else {
                    sb = new StringBuilder();
                    sb.append(pausedMessage);
                    sb.append("- ");
                    str = DHelper.getF(R.string.by_pause_button);
                }
                sb.append(str);
                sb.append(";\n");
                pausedMessage = sb.toString();
            }
            String message = pausedMessage.trim();
            if (this.flag11) {
                Tools.handleJ1(message);
            } else {
                this.flag11 = true;
                KeyboardHelper.getAlertDialog(KeyboardHelper.getBuilder2(MainActivity.themedContext).setMessage(message).setNegativeButton(DHelper.getF(R.string.ok), (DialogInterface.OnClickListener) null).create());
            }
        }
        isWrite4();
        this.exitHelper.runL();
        runL1();
    }

    public void runU0() {
        WriteHelper.getD("<<");
        this.toolsHelper4.runL();
        handleWrite(true);
    }

    int getArmLibs() {
/* gg-shared-throwable */ Throwable th = null;
        try {
            ApplicationInfo appInfo = Tools.getRethrow(this.z1_d3.text3);
            boolean hasX86Lib = true;
            if (appInfo == null) {
                return 1;
            }
            String nativeLibraryDir = appInfo.nativeLibraryDir;
            if (nativeLibraryDir == null) {
                return 2;
            }
            byte[] header = new byte[20];
            File[] libFiles = new File(nativeLibraryDir).listFiles();
            if (libFiles != null) {
                boolean hasArmLib = false;
                for (File file : libFiles) {
                    if (hasArmLib) {
                        break;
                    }
                    if (file != null && file.getName().startsWith("lib") && file.getName().endsWith(".so")) {
                        try {
                            FileInputStream fileInputStream = new FileInputStream(file);
                            if (fileInputStream.read(header) > 13 && header[0] == 127 && header[1] == 69 && header[2] == 76 && header[3] == 70 && header[18] == 40) {
                                try {
                                    WriteHelper.getD("doCheckLibs: " + file + " is ARM lib");
                                    hasArmLib = true;
                                } catch (Throwable e) {
                                    th = e;
                                    hasArmLib = true;
                                    WriteHelper.getL("Failed check lib " + file, e);
                                }
                            }
                            fileInputStream.close();
                        } catch (Throwable e) {
                            th = e;
                        }
                    }
                }
                if (hasArmLib) {
                    String sourceDir = appInfo.sourceDir;
                    if (sourceDir == null) {
                        return 4;
                    }
                    ZipFile zipFile = new ZipFile(sourceDir);
                    Enumeration<? extends ZipEntry> enumerationEntries = zipFile.entries();
                    while (true) {
                        if (!enumerationEntries.hasMoreElements()) {
                            hasX86Lib = false;
                            break;
                        }
                        ZipEntry zipEntryNextElement = enumerationEntries.nextElement();
                        if (zipEntryNextElement.getName().contains("lib/x86/lib")) {
                            WriteHelper.getD("doCheckLibs: " + zipEntryNextElement.getName() + " is x86 lib");
                            break;
                        }
                    }
                    zipFile.close();
                    if (!hasX86Lib) {
                        return 5;
                    }
                    KeyboardHelper.handleBuilder(KeyboardHelper.getBuilder().setCustomTitle(Tools.getView3(Tools.getN1(R.string.check_libs))).setMessage(DHelper.getF(R.string.arm_libs)).setPositiveButton(DHelper.getF(R.string.fix_it), !Config.inVirtualSpace ? new NoClickListener(this, sourceDir) : new OpenUrlClickListener("kwws=22jdphjxdugldq1qhw2iruxp2jdoohu|2lpdjh278:0krz0wr0uhsodfh0dup0oleudulhv0zlwk0{;90oleudulhv0{0soruh2")).setNeutralButton(DHelper.getF(R.string.skip), new ConfigCheckClickListener(this)).setNegativeButton(DHelper.getF(R.string.ok), (DialogInterface.OnClickListener) null));
                    return 6;
                }
            }
            return 3;
        } catch (Throwable e) {
            WriteHelper.getL("Failed check libs for " + this.z1_d3, e);
            return 0;
        }
    }

    public boolean isWrite2() {
        boolean killed = isNoApplication((byte) 0);
        ScriptRecorder recorder = instance.c2Var3;
        if (recorder != null) {
            recorder.write("gg.processKill()\n");
        }
        return killed;
    }

    public void handleW(int level) {
        ExitHelper f0Var = this.exitHelper;
        if (f0Var == null || level < 80) {
            return;
        }
        f0Var.runAllocate2();
    }

    public boolean isNoApplication(byte requestId) {
        ToolsHelperProcessName processInfo = this.z1_d3;
        if (processInfo == null) {
            Tools.handleJ1(DHelper.getF(R.string.no_application));
            return false;
        }
        WriteHelper.getD("Kill game");
        this.exitHelper.handleC0(requestId, processInfo.intValue, processInfo.text3, processInfo.text4);
        this.exitHelper.handleL0(requestId, (byte) 2);
        return true;
    }

    public void handleX2(String scriptPath, int debugFlags, String debugDir) {
        runP();
        Script newScript = new Script(new File(scriptPath), debugFlags, debugDir);
        this.script2 = newScript;
        newScript.getStart();
    }

    public boolean isX0(byte requestId, boolean force) {
        if ((!force && this.exitDialog == null) || this.flag8) {
            return false;
        }
        runQ();
        this.exitHelper.handleL0(requestId, (byte) 0);
        this.flag8 = true;
        runIcPauseWhite();
        return true;
    }

    public void handleY(boolean z) {
        if (this.exitDialog != null) {
            return;
        }
        if (z) {
            this.showApp.runK();
        } else {
            this.showApp.handlePostDelayed(true);
        }
    }

    boolean isWrite3(boolean force) {
        boolean paused = isX0((byte) 0, force);
        ScriptRecorder recorder = instance.c2Var3;
        if (recorder != null) {
            recorder.write("gg.processPause()\n");
        }
        return paused;
    }

    public Object getZ2() {
        MemoryEditorAdapter memoryAdapter;
        View view = this.view10;
        if (view == this.view4) {
            return this.arraycopyHelper;
        }
        if (view == this.view5) {
            SavedListAdapter savedListAdapter = this.savedListAdapter5;
            if (savedListAdapter != null) {
                return savedListAdapter.getSavedItems();
            }
        } else if (view == this.view6 && (memoryAdapter = this.serviceMemoryItemAdapter) != null) {
            return memoryAdapter.getCheckedPositions();
        }
        return null;
    }

    boolean isWrite4() {
        boolean resumed = isA0((byte) 0);
        ScriptRecorder recorder = instance.c2Var3;
        if (recorder != null) {
            recorder.write("gg.processResume()\n");
        }
        return resumed;
    }

    /** Persistent set of used indices for one slot, stored base64-encoded under "used-&lt;slot&gt;" in the preferences. */
    public static class AllocateHelper_2 {

        private final int slot;

        private int usedCount = 0;

        private int[] usedIndices = new int[32];

        public AllocateHelper_2(int slot) {
            this.slot = slot;
        }

        private void save() {
            int count = this.usedCount;
            int[] used = this.usedIndices;
            ByteBuffer buffer = ByteBuffer.allocate(count * 4);
            buffer.order(ByteOrder.LITTLE_ENDIAN);
            for (int index = 0; index < count; index++) {
                buffer.putInt(used[index]);
            }
            // 11 = NO_PADDING | NO_WRAP | URL_SAFE
            String encoded = Base64.encodeToString(buffer.array(), 11);
            new ToolsHelper7().putString("used-" + this.slot, encoded).commit();
        }

        /** Marks {@code index} as used and saves the set if it was not already in it. */
        public void handleCopyOf(int index) {
            int count = this.usedCount;
            int[] used = this.usedIndices;
            for (int pos = 0; pos < count; pos++) {
                if (used[pos] == index) {
                    return;
                }
            }
            if (count == used.length) {
                used = Arrays.copyOf(used, used.length + 32);
                this.usedIndices = used;
            }
            used[count] = index;
            this.usedCount = count + 1;
            save();
        }
    }

    public static abstract class HelperK1_2 {
        public static Notification.Action.Builder getBuilder(Icon icon, CharSequence title, PendingIntent intent) {
            return new Notification.Action.Builder(icon, title, intent);
        }
    }

    public static abstract class HelperL1_2 {
        public static void runA() {
        }
    }

    /** Memory editor "Back" button: goes to the previous history entry; a long press shows the whole history. */
    public static class HistoryEmptyBackLongClickListener_2 extends ToolsClickListener implements View.OnLongClickListener {

        private final HistoryEmptyClickListener history;

        public HistoryEmptyBackLongClickListener_2(HistoryEmptyClickListener history) {
            super(R.string.back, R.drawable.ic_history_back_24dp);
            this.history = history;
        }

        @Override
        public ImageView applyOnLongClick(boolean trackUsage) {
            ImageView button = super.applyOnLongClick(trackUsage);
            button.setOnLongClickListener(this);
            return button;
        }

        @Override
        public void onClick(View v) {
            history.runHistoryEmpty();
        }

        @Override
        public boolean onLongClick(View v) {
            history.runCancel();
            return true;
        }
    }

    /** Memory editor "Forward" button: goes to the next history entry; a long press shows the whole history. */
    public static class HistoryEmptyForwardLongClickListener_2 extends ToolsClickListener implements View.OnLongClickListener {

        private final HistoryEmptyClickListener history;

        public HistoryEmptyForwardLongClickListener_2(HistoryEmptyClickListener history) {
            super(R.string.forward, R.drawable.ic_history_forward_24dp);
            this.history = history;
        }

        @Override
        public ImageView applyOnLongClick(boolean trackUsage) {
            ImageView button = super.applyOnLongClick(trackUsage);
            button.setOnLongClickListener(this);
            return button;
        }

        @Override
        public void onClick(View v) {
            history.runHistoryEmpty2();
        }

        @Override
        public boolean onLongClick(View v) {
            history.runCancel();
            return true;
        }
    }

    static class Inner2 extends DataSetObserver {

        final MainService mainService2;

        Inner2(MainService mainService) {
            this.mainService2 = mainService;
        }

        @Override
        public void onChanged() {
            super.onChanged();
            this.mainService2.runAdapter2();
        }

        @Override
        public void onInvalidated() {
            super.onInvalidated();
            this.mainService2.runAdapter2();
        }
    }

    static class Inner3 implements ComponentCallbacks2 {
        Inner3() {
        }

        @Override
        public void onConfigurationChanged(Configuration newConfig) {
            WriteHelper.getD("ComponentCallbacks2 onConfigurationChanged: " + newConfig);
            MainService.handleDefault(FixThemeThemeContext.getConfiguration2(newConfig));
        }

        @Override
        public void onLowMemory() {
            WriteHelper.getD("ComponentCallbacks2 onLowMemory");
            MainService.handleT02(-1);
        }

        @Override
        public void onTrimMemory(int level) {
            WriteHelper.getD("ComponentCallbacks2 onTrimMemory: " + level);
            MainService.handleT02(level);
        }
    }

    static class ChangedAsClickListener extends BusyDialogClickListener {
        final MainService mainService11;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ChangedAsClickListener(MainService mainService) {
            super(mainService, R.string.changed_as_search_result, R.drawable.ic_search_changed_white_24dp);
            this.mainService11 = mainService;
        }

        @Override
        void runChangedNotFound() {
            MainServiceHelper originalValues = this.mainService11.mainServiceHelper;
            if (originalValues.getE() == 0) {
                Tools.handleJ1(DHelper.getF(R.string.changed_not_found));
            } else {
                handleBusyDialogFail(originalValues.getList(), null);
            }
        }
    }

    static class ClearSelectionClickListener extends ToolsClickListener {

        final MainService mainService8;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ClearSelectionClickListener(MainService mainService) {
            super(R.string.clear_selection, R.drawable.ic_select_off_white_24dp);
            this.mainService8 = mainService;
        }

        @Override
        public void onClick(View v) {
            this.mainService8.handleJ2(0);
        }
    }

    static class ClickListener extends ToolsClickListener {

        final MainService mainService2;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        ClickListener(MainService mainService, int textId, int iconId) {
            super(textId, iconId);
            this.mainService2 = mainService;
        }

        @Override
        public void onClick(View v) {
            int count = this.mainService2.savedListAdapter5.getCount();
            NumberNameHelper4[] items = new NumberNameHelper4[count];
            for (int i = 0; i < count; i++) {
                items[i] = this.mainService2.savedListAdapter5.getItem(i);
            }
            new SaveClickListener(this.mainService2.z1_d3, items);
        }
    }

    static class ClickListener11 implements DialogInterface.OnClickListener {

        final MainService mainService2;

        ClickListener11(MainService mainService) {
            this.mainService2 = mainService;
        }

        @Override
        public void onClick(DialogInterface dialog, int which) {
            this.mainService2.runP();
        }
    }

    static class ClickListener14 implements DialogInterface.OnClickListener {

        final MainService mainService2;

        ClickListener14(MainService mainService) {
            this.mainService2 = mainService;
        }

        @Override
        public void onClick(DialogInterface dialog, int which) {
            this.mainService2.runO();
        }
    }

    static class ClickListener15 implements DialogInterface.OnClickListener {

        final MainService mainService2;

        ClickListener15(MainService mainService) {
            this.mainService2 = mainService;
        }

        @Override
        public void onClick(DialogInterface dialog, int which) {
            this.mainService2.handleQ(true);
        }
    }

    static class ClickListener16 implements DialogInterface.OnClickListener {

        final MainService mainService2;

        ClickListener16(MainService mainService) {
            this.mainService2 = mainService;
        }

        @Override
        public void onClick(DialogInterface dialog, int which) {
            SettingsListAdapter.showTempPathConfig(null);
        }
    }

    static class ClickListener3 extends ToolsClickListener {

        final MainService mainService4;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        ClickListener3(MainService mainService, int textId, int iconId) {
            super(textId, iconId);
            this.mainService4 = mainService;
        }

        @Override
        public void onClick(View v) {
            this.mainService4.serviceMemoryItemAdapter.showFormatDialog();
        }
    }

    static class ClickListener4 extends ToolsClickListener {

        final MainService mainService5;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        ClickListener4(MainService mainService, int textId, int iconId) {
            super(textId, iconId);
            this.mainService5 = mainService;
        }

        @Override
        public void onClick(View v) {
            new SaveClickListener(this.mainService5.z1_d3, null);
        }
    }

    static class ClickListener5 extends ToolsClickListener {

        final MainService mainService6;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        ClickListener5(MainService mainService, String str) {
            super(str);
            this.mainService6 = mainService;
        }

        @Override
        public void onClick(View v) {
        }
    }

    static class ConfigCheckClickListener implements DialogInterface.OnClickListener {

        final MainService mainService2;

        ConfigCheckClickListener(MainService mainService) {
            this.mainService2 = mainService;
        }

        @Override
        public void onClick(DialogInterface dialog, int which) {
            Config.getOption(R.id.config_check_libs).intValue6 = 0;
            Config.save();
        }
    }

    static class ConfigListTask implements Runnable {

        final ListAdapter listAdapter3;

        final MainService mainService2;

        ConfigListTask(MainService mainService, ListAdapter listAdapter) {
            this.mainService2 = mainService;
            this.listAdapter3 = listAdapter;
        }

        @Override
        public void run() {
            ListAdapter listAdapter = this.listAdapter3;
            if (listAdapter instanceof SettingsListAdapter) {
                ((SettingsListAdapter) listAdapter).refreshItemTexts();
            }
            ListAdapter listAdapter2 = this.listAdapter3;
            if (listAdapter2 instanceof BaseAdapter) {
                try {
                    ((BaseAdapter) listAdapter2).notifyDataSetChanged();
                } catch (NoSuchMethodError e) {
                    WriteHelper.getThrowable(e);
                }
            }
        }
    }

    static class ConfigWaitpidClickListener implements DialogInterface.OnClickListener {

        final MainService mainService2;

        ConfigWaitpidClickListener(MainService mainService) {
            this.mainService2 = mainService;
        }

        @Override
        public void onClick(DialogInterface dialog, int which) {
            Config.getOption(R.id.config_waitpid).intValue6 = 1;
            Config.save();
            SettingsListAdapter.showRestartPrompt();
        }
    }

    static class HelpGamesClickListener implements DialogInterface.OnClickListener {

        final MainService mainService2;

        HelpGamesClickListener(MainService mainService) {
            this.mainService2 = mainService;
        }

        @Override
        public void onClick(DialogInterface dialog, int which) {
            this.mainService2.handleQ(true);
            SettingsListAdapter.showHelpTopic(R.string.help_games_protection_);
        }
    }

    static class IcUiTask implements Runnable {

        final boolean flag;

        final MainService mainService2;

        IcUiTask(MainService mainService, boolean visible) {
            this.mainService2 = mainService;
            this.flag = visible;
        }

        @Override
        public void run() {
            boolean visible = this.flag;
            if (visible) {
                this.mainService2.flag12 = false;
            }
            MainService mainService = this.mainService2;
            mainService.view9 = visible ? mainService.getAddView("script-ui-button", 0, 50, R.drawable.ic_ui_button_24dp, R.drawable.ic_ui_button_24dp) : null;
            this.mainService2.showApp.runO();
        }
    }

    static class InterruptTask implements Runnable {

        final MainService mainService3;

        InterruptTask(MainService mainService) {
            this.mainService3 = mainService;
        }

        @Override
        public void run() {
            MainService mainService = this.mainService3;
            mainService.view7 = mainService.getAddView("script-interrupt", 0, 0, R.string.interrupt, R.drawable.ic_stop_white_24dp);
            MainService mainService2 = this.mainService3;
            mainService2.view9 = null;
            mainService2.showApp.runO();
        }
    }

    static class InvertSelectionClickListener extends ToolsClickListener {

        final MainService mainService10;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public InvertSelectionClickListener(MainService mainService) {
            super(R.string.invert_selection, R.drawable.ic_select_inverse_white_24dp);
            this.mainService10 = mainService;
        }

        @Override
        public void onClick(View v) {
            this.mainService10.handleJ2(2);
        }
    }

    static class RecordTask implements Runnable {

        final MainService mainService2;

        RecordTask(MainService mainService) {
            this.mainService2 = mainService;
        }

        @Override
        public void run() {
            MainService mainService = this.mainService2;
            mainService.view11 = mainService.getAddView("record-interrupt", 0, 0, R.string.record, R.drawable.ic_stop_white_24dp);
            this.mainService2.showApp.runN();
        }
    }

    static class SelectAllClickListener extends ToolsClickListener {

        final MainService mainService16;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SelectAllClickListener(MainService mainService) {
            super(R.string.select_all, R.drawable.ic_select_all_white_24dp);
            this.mainService16 = mainService;
        }

        @Override
        public void onClick(View v) {
            this.mainService16.handleJ2(1);
        }
    }

    static class SpeedhackOpenClickListener extends ToolsClickListener {

        final MainService mainService3;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        SpeedhackOpenClickListener(MainService mainService, int textId, int iconId) {
            super(textId, iconId);
            this.mainService3 = mainService;
        }

        @Override
        public void onClick(View v) {
            Tools.handleH1(R.string.speedhack_open);
            this.mainService3.runT2();
            this.mainService3.onLongClick(null);
        }
    }

    static class TabChangeListener implements TabHost.OnTabChangeListener {

        final MainService mainService2;

        TabChangeListener(MainService mainService) {
            this.mainService2 = mainService;
        }

        @Override
        public void onTabChanged(String tabId) {
            MainService mainService = this.mainService2;
            if (mainService == null || mainService.tabHost2 == null) {
                return;
            }
            int currentTab = mainService.getCurrentTab2();
            mainService.view12.setVisibility(currentTab >= 2 && currentTab <= 4 ? 0 : 8);
            mainService.textView7.setVisibility(currentTab != 4 ? 0 : 8);
            mainService.view15.setVisibility(currentTab == 2 ? 0 : 8);
            mainService.view13.setVisibility(currentTab == 4 ? 0 : 8);
            mainService.textView10.setVisibility(currentTab == 3 ? 0 : 8);
            mainService.runVisibility();
            mainService.view10 = mainService.tabHost2.getCurrentView();
            Tools.isCallOnClick(mainService.imageButton2);
            mainService.runP1();
            SettingsListAdapter configListAdapter = this.mainService2.configListAdapter2;
            if (configListAdapter != null) {
                configListAdapter.showServiceConfig(currentTab == 0);
            }
            mainService.nexusDebugTab(currentTab);
        }
    }

    static class Task implements Runnable {

        final MainService mainService2;

        Task(MainService mainService) {
            this.mainService2 = mainService;
        }

        @Override
        public void run() {
            this.mainService2.exitDialog.show();
            this.mainService2.serviceBusyDialogShowListener.show(false);
        }
    }

    static class Task10 implements Runnable {

        final MainService mainService2;

        Task10(MainService mainService) {
            this.mainService2 = mainService;
        }

        @Override
        public void run() {
            this.mainService2.runE0();
        }
    }

    static class Task12 implements Runnable {

        final MainService mainService2;

        Task12(MainService mainService) {
            this.mainService2 = mainService;
        }

        @Override
        public void run() {
            this.mainService2.onLongClick(null);
        }
    }

    static class Task13 implements Runnable {

        final MainService mainService2;

        Task13(MainService mainService) {
            this.mainService2 = mainService;
        }

        @Override
        public void run() {
            this.mainService2.runConfigSpeedhackFunctions();
        }
    }

    static class Task14 implements Runnable {

        final String text;

        final CharSequence charSequence2;

        final MainService mainService2;

        Task14(MainService mainService, String hint, CharSequence foundCountText) {
            this.mainService2 = mainService;
            this.text = hint;
            this.charSequence2 = foundCountText;
        }

        @Override
        public void run() {
            String hint = this.text;
            if (hint != null) {
                this.mainService2.textView3.setText(hint);
            }
            CharSequence foundCountText = this.charSequence2;
            if (foundCountText != null) {
                this.mainService2.textView11.setText(foundCountText);
            }
            this.mainService2.view14.setVisibility(8);
        }
    }

    static class Task15 implements Runnable {

        final MainService mainService2;

        Task15(MainService mainService) {
            this.mainService2 = mainService;
        }

        @Override
        public void run() {
            if (this.mainService2.exitDialog == null) {
                this.mainService2.runC0();
            }
        }
    }

    static class Task5 implements Runnable {

        final MainService mainService2;

        Task5(MainService mainService) {
            this.mainService2 = mainService;
        }

        @Override
        public void run() {
            MainService mainService = this.mainService2;
            mainService.view7 = null;
            mainService.view9 = null;
            mainService.showApp.runE();
            this.mainService2.handleVisibility(true);
        }
    }

    static class Task6 implements Runnable {

        final MainService mainService2;

        Task6(MainService mainService) {
            this.mainService2 = mainService;
        }

        @Override
        public void run() {
            try {
                this.mainService2.exitHelper.handleK0((byte) 2);
            } catch (Throwable unused) {
            }
        }
    }

    static class Task7 implements Runnable {

        final MainService mainService2;

        Task7(MainService mainService) {
            this.mainService2 = mainService;
        }

        @Override
        public void run() {
            MainService mainService = this.mainService2;
            mainService.view11 = null;
            mainService.showApp.runD();
        }
    }

    static class Task8 implements Runnable {

        final MainService mainService2;

        Task8(MainService mainService) {
            this.mainService2 = mainService;
        }

        @Override
        public void run() {
            WriteHelper.getD("doCheckLibs: " + this.mainService2.getArmLibs());
        }
    }

    static class Task9 implements Runnable {

        final MainService mainService2;

        Task9(MainService mainService) {
            this.mainService2 = mainService;
        }

        @Override
        public void run() {
            try {
                MainService mainService = this.mainService2;
                if (mainService.view10 == mainService.view5) {
                    mainService.savedListAdapter5.reloadValues();
                }
            } catch (Throwable e) {
                WriteHelper.getL("Failed update saved list", e);
            }
            try {
                int delayMillis = Config.savedListUpdateInterval;
                if (delayMillis <= 0) {
                    delayMillis = 1000;
                }
                Handler handler = LooperHelper.getHandler4();
                handler.removeCallbacks(this);
                handler.postDelayed(this, delayMillis);
            } catch (Throwable e) {
                WriteHelper.getS("Failed post timer", e);
            }
        }
    }

    /**
     * "Copy as search" tool: turns up to 100 selected items (search results, saved list or memory editor) into a
     * search query (group search, text or hex string) that can be copied or searched right away.
     */
    public static class CancelClickListener_2 extends ToolsClickListener {

        private static final int MAX_ITEMS = 100;

        public CancelClickListener_2() {
            super(R.string.copy_as_search, R.drawable.ic_content_copy_white_24dp);
        }

        /**
         * Adds one item to the query: its bytes go into {@code buffer} for the text/hex formats, otherwise its value is
         * appended to {@code sb} as a group-search element.
         */
        private void appendItem(CancelClickHelper_2 buffer, StringBuilder sb, NumberNameHelper item, int flags) {
            if (buffer != null) {
                if (buffer.longValue == 0) {
                    buffer.longValue = item.longValue;
                }
                int size = item.getD();
                long value = item.longValue2;
                for (int offset = 0; offset < size; offset++) {
                    long address = item.longValue + offset;
                    // Overlapping bytes already taken from a previous item are skipped.
                    if (buffer.longValue <= address) {
                        buffer.byteArray[buffer.intValue++] = (byte) (255 & value);
                        buffer.longValue = address;
                    }
                    value >>= 8;
                }
                return;
            }
            if (sb.length() != 0) {
                sb.append(';');
            }
            // NOTE: kept exactly as decompiled: unless the reversed-hex option is set, the value is written twice
            // (plain or hex first, then reversed hex).
            if ((flags & 2) == 0) {
                if ((flags & 1) != 0) {
                    sb.append(item.getL2());
                } else {
                    sb.append(item.getJ2());
                }
                if ((flags & 4) != 0) {
                    sb.append(item.getCharSequence4());
                }
            }
            sb.append(item.getO());
            sb.append('r');
            if ((flags & 4) != 0) {
                sb.append(item.getCharSequence4());
            }
        }

        void handleCancel(int flags) {
            Object selection = MainService.instance.getZ2();
            StringBuilder sb = new StringBuilder();
            int textFormat = Integer.numberOfTrailingZeros(flags & 1008);
            CancelClickHelper_2 buffer = textFormat != 32 ? new CancelClickHelper_2() : null;
            long address = 0;
            long firstAddress = 0;
            int usedCount = 0;
            int selectedCount = 0;
            if (selection instanceof SearchResultList) {
                SearchResultList results = (SearchResultList) selection;
                NumberNameHelper item = new NumberNameHelper();
                int count = results.size();
                for (int index = 0; index < count; index++) {
                    if (!results.isSelected(index)) {
                        continue;
                    }
                    if (usedCount < MAX_ITEMS) {
                        results.get(index, item);
                        appendItem(buffer, sb, item, flags);
                        address = item.longValue;
                        if (usedCount == 0) {
                            firstAddress = address;
                        }
                        usedCount++;
                    }
                    selectedCount++;
                    if (selectedCount > MAX_ITEMS) {
                        break;
                    }
                }
            } else if (selection instanceof CheckedLongSparseArray) {
                CheckedLongSparseArray savedList = (CheckedLongSparseArray) selection;
                int count = savedList.size();
                for (int index = 0; index < count; index++) {
                    if (!savedList.isCheckedAt(index)) {
                        continue;
                    }
                    NumberNameHelper4 savedItem = (NumberNameHelper4) savedList.valueAt(index);
                    if (savedItem == null) {
                        continue;
                    }
                    if (usedCount < MAX_ITEMS) {
                        appendItem(buffer, sb, savedItem, flags);
                        address = savedItem.longValue;
                        if (usedCount == 0) {
                            firstAddress = address;
                        }
                        usedCount++;
                    }
                    selectedCount++;
                    if (selectedCount > MAX_ITEMS) {
                        break;
                    }
                }
            } else if (selection instanceof boolean[]) {
                MemoryEditorAdapter memoryAdapter = MainService.instance.serviceMemoryItemAdapter;
                boolean[] checked = (boolean[]) selection;
                int end = checked.length - 1;
                // The first and last rows of the memory editor are not memory items.
                for (int index = 1; index < end; index++) {
                    if (!checked[index]) {
                        continue;
                    }
                    if (usedCount < MAX_ITEMS) {
                        NumberNameHelper item = (NumberNameHelper) memoryAdapter.getItem(index);
                        appendItem(buffer, sb, item, flags);
                        address = item.longValue;
                        if (usedCount == 0) {
                            firstAddress = address;
                        }
                        usedCount++;
                    }
                    selectedCount++;
                    if (selectedCount > MAX_ITEMS) {
                        break;
                    }
                }
            }
            long lastAddress = address;
            int minCount = buffer == null ? 2 : 1;
            if (usedCount < minCount) {
                Tools.handleJ1(Tools.getConfigNumberLocale(DHelper.getF(R.string.need_select_more), minCount));
                return;
            }
            if (selectedCount > usedCount) {
                Tools.handleJ1(Tools.getConfigNumberLocale(DHelper.getF(R.string.used_only_first), usedCount));
            }
            if (buffer != null) {
                if (textFormat == 4 || textFormat == 5) {
                    boolean utf16 = textFormat == 5;
                    sb.append(utf16 ? ';' : ':');
                    sb.append(new String(buffer.byteArray, 0, buffer.intValue, TextHelper.getCharset(utf16)));
                } else if (textFormat == 6) {
                    sb.append('h');
                    char[] hexDigits = LangCodeHelper.CHAR_ARRAY;
                    byte[] bytes = buffer.byteArray;
                    int byteCount = buffer.intValue;
                    for (int index = 0; index < byteCount; index++) {
                        sb.append(' ');
                        byte byteValue = bytes[index];
                        sb.append(hexDigits[(byteValue & 240) >> 4]);
                        sb.append(hexDigits[byteValue & 15]);
                    }
                } else {
                    sb.append('Q');
                    sb.append(' ');
                    LangCodeHelper.getIndexOf(sb, 0, buffer.byteArray, buffer.intValue, textFormat == 7 || textFormat == 9, textFormat == 8 || textFormat == 9, null);
                }
            } else if ((flags & 8) != 0) {
                sb.append(':');
                sb.append((lastAddress + 1) - firstAddress);
            }
            String searchText = sb.toString();
            CancelClickMainServiceClickListener_2 actionListener = new CancelClickMainServiceClickListener_2(this, searchText);
            if (buffer != null || lastAddress - firstAddress < 65535) {
                handleCancel2(searchText, actionListener);
                return;
            }
            KeyboardHelper.handleBuilder(KeyboardHelper.getBuilder()
                    .setMessage(Tools.getConfigNumberLocale(DHelper.getF(R.string.too_far), (lastAddress + 1) - firstAddress, 65535))
                    .setPositiveButton(DHelper.getF(R.string.ok), new CancelClickClickListener_2(this, searchText, actionListener))
                    .setNegativeButton(DHelper.getF(R.string.cancel), null));
        }

        void handleCancel2(String message, DialogInterface.OnClickListener listener) {
            KeyboardHelper.handleBuilder(KeyboardHelper.getBuilder()
                    .setMessage(message)
                    .setPositiveButton(DHelper.getF(R.string.copy), listener)
                    .setNeutralButton(DHelper.getF(R.string.search), listener)
                    .setNegativeButton(DHelper.getF(R.string.cancel), null));
        }

        @Override
        public void onClick(View v) {
            CharSequence[] formatNames = {DHelper.getF(R.string.format_hex), DHelper.getF(R.string.format_rhex), DHelper.getF(R.string.add_types), DHelper.getF(R.string.add_size), "UTF-8", "UTF-16LE", "HEX", "HEX + UTF-8", "HEX + UTF-16LE", "HEX + UTF-8 + UTF-16LE"};
            int savedFlags = Config.copyParams;
            boolean[] checkedItems = new boolean[10];
            for (int bit = 0; bit < 10; bit++) {
                checkedItems[bit] = ((1 << bit) & savedFlags) != 0;
            }
            KeyboardHelper.handleBuilder(KeyboardHelper.getBuilder2(Tools.getContext3())
                    .setCustomTitle(Tools.getView2(R.string.copy_as_search))
                    .setMultiChoiceItems(formatNames, checkedItems, new CancelClickListViewMultiChoiceClickListener_2(this, checkedItems))
                    .setPositiveButton(DHelper.getF(R.string.yes), new CancelClickConfigCopyClickListener_2(this, checkedItems))
                    .setNegativeButton(DHelper.getF(R.string.no), null));
        }

        /** "Too far" warning confirmation of "Copy as search": shows the generated query anyway. */
        static class CancelClickClickListener_2 implements DialogInterface.OnClickListener {

            final String text;

            final DialogInterface.OnClickListener dialogInterface$OnClickListener2;

            final CancelClickListener_2 d0Var2;

            CancelClickClickListener_2(CancelClickListener_2 owner, String searchText, DialogInterface.OnClickListener actionListener) {
                this.d0Var2 = owner;
                this.text = searchText;
                this.dialogInterface$OnClickListener2 = actionListener;
            }

            @Override
            public void onClick(DialogInterface dialog, int which) {
                this.d0Var2.handleCancel2(this.text, this.dialogInterface$OnClickListener2);
            }
        }

        /** Confirms the "Copy as search" format choice: stores the checked options as a bit mask in the config and builds the query. */
        static class CancelClickConfigCopyClickListener_2 implements DialogInterface.OnClickListener {

            final boolean[] zArr2;

            final CancelClickListener_2 d0Var2;

            CancelClickConfigCopyClickListener_2(CancelClickListener_2 owner, boolean[] checkedItems) {
                this.d0Var2 = owner;
                this.zArr2 = checkedItems;
            }

            @Override
            public void onClick(DialogInterface dialog, int which) {
                int formatFlags = 0;
                if (which == -1) {
                    boolean[] checkedItems = this.zArr2;
                    for (int bit = 0; bit < checkedItems.length; bit++) {
                        formatFlags = checkedItems[bit] ? formatFlags | (1 << bit) : formatFlags & ~(1 << bit);
                    }
                }
                Config.getOption(R.id.config_copy_params).intValue6 = formatFlags;
                Config.save();
                this.d0Var2.handleCancel(formatFlags);
            }
        }

        /** Byte buffer used by "Copy as search" for the text/hex formats: collected bytes, their count and the last copied address. */
        static class CancelClickHelper_2 {

            byte[] byteArray = new byte[800];

            int intValue = 0;

            long longValue = 0;

            CancelClickHelper_2() {
            }
        }

        /**
         * Format list of "Copy as search": the first four options (hex, reversed hex, types, size) combine freely, every
         * other option (text/hex string formats) excludes all the rest.
         */
        static class CancelClickListViewMultiChoiceClickListener_2 implements DialogInterface.OnMultiChoiceClickListener {

            final boolean[] zArr2;

            final CancelClickListener_2 d0Var2;

            CancelClickListViewMultiChoiceClickListener_2(CancelClickListener_2 owner, boolean[] checkedItems) {
                this.d0Var2 = owner;
                this.zArr2 = checkedItems;
            }

            @Override
            public void onClick(DialogInterface dialog, int which, boolean isChecked) {
                this.zArr2[which] = isChecked;
                if (!isChecked) {
                    return;
                }
                int checkedGroup = which < 4 ? 0 : which;
                ListView listView = ((AlertDialog) dialog).getListView();
                if (listView == null) {
                    return;
                }
                boolean[] checkedItems = this.zArr2;
                for (int position = 0; position < checkedItems.length; position++) {
                    int group = position >= 4 ? position : 0;
                    if (group != checkedGroup) {
                        checkedItems[position] = false;
                        listView.setItemChecked(position, false);
                    }
                }
            }
        }

        /** Result dialog of "Copy as search": "Copy" puts the query on the clipboard, "Search" opens the search dialog with it. */
        static class CancelClickMainServiceClickListener_2 implements DialogInterface.OnClickListener {

            final String text;

            final CancelClickListener_2 d0Var2;

            CancelClickMainServiceClickListener_2(CancelClickListener_2 owner, String searchText) {
                this.d0Var2 = owner;
                this.text = searchText;
            }

            @Override
            public void onClick(DialogInterface dialog, int which) {
                if (which == -1) {
                    Tools.handleA(this.text, true);
                    return;
                }
                MainService.instance.tabHost2.setCurrentTab(2);
                MainService.instance.busyDialogFailClickListener.handlePerformClick(this.text);
            }
        }

    }

    static class AllocateFailTask implements Runnable {

        final long longValue;

        final MainService mainService2;

        AllocateFailTask(MainService mainService, long address) {
            this.mainService2 = mainService;
            this.longValue = address;
        }

        @Override
        public void run() {
            AlertDialog.Builder builder;
            long address = this.longValue;
            if (-1024 >= address || address > 0) {
                String addressText = NumberNameHelper.getG(this.longValue, 4) + 'h';
                MainServiceAllocatedClickListener_2 listener = new MainServiceAllocatedClickListener_2(this, addressText);
                ClickEditHelper.handleB(addressText, 1);
                builder = KeyboardHelper.getBuilder().setMessage(Tools.getN1(R.string.allocated) + ": " + addressText).setPositiveButton(DHelper.getF(R.string.goto1), listener).setNeutralButton(DHelper.getF(R.string.copy), listener);
            } else {
                builder = KeyboardHelper.getBuilder().setMessage(DHelper.getF(R.string.allocate_fail) + ' ' + (-this.longValue));
            }
            KeyboardHelper.getAlertDialog(builder.setNegativeButton(DHelper.getF(R.string.ok), (DialogInterface.OnClickListener) null).create());
        }

        static class MainServiceAllocatedClickListener_2 implements DialogInterface.OnClickListener {

            final String text;

            final AllocateFailTask mainService$l2;

            MainServiceAllocatedClickListener_2(AllocateFailTask allocateResultTask, String addressText) {
                this.mainService$l2 = allocateResultTask;
                this.text = addressText;
            }

            @Override
            public void onClick(DialogInterface dialog, int which) {
                if (which == -3) {
                    Tools.handleZ(this.text);
                } else {
                    if (which != -1) {
                        return;
                    }
                    MainService.instance.handleEndsWith(null, this.text, Tools.getN1(R.string.allocated));
                }
            }
        }

    }

    static class BusyDialogClickListener extends MainServiceExportSelectedClickListener {
        final MainService mainService12;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public BusyDialogClickListener(MainService mainService) {
            super(mainService, R.string.selected_as_search_result, R.drawable.ic_search_selected_white_24dp);
            this.mainService12 = mainService;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        BusyDialogClickListener(MainService mainService, int textId, int iconId) {
            super(mainService, textId, iconId);
            this.mainService12 = mainService;
        }

        @Override
        void handleBusyDialogFail(List items, Object selection) {
            ScriptRecorder recorder;
            if (items.size() == 0) {
                this.mainService12.handleN((byte) 0);
                return;
            }
            if (!this.mainService12.isA1()) {
                throw new NumberFormatException(DHelper.getF(R.string.busy_dialog_fail));
            }
            if (this.mainService12.longValue4 != 0) {
                this.mainService12.handleN((byte) 0);
            }
            MainService mainService = this.mainService12;
            mainService.flag14 = false;
            mainService.exitHelper.handleAbsolutePath((byte) 0);
            this.mainService12.handleVersionNumber((byte) 0);
            MainService mainService2 = this.mainService12;
            mainService2.flag15 = false;
            mainService2.exitHelper.handleF02((byte) 0, items);
            this.mainService12.tabHost2.setCurrentTab(2);
            boolean fromSearchResults = selection instanceof SearchResultList;
            if ((fromSearchResults || (selection instanceof CheckedLongSparseArray)) && (recorder = this.mainService12.c2Var3) != null && fromSearchResults) {
                EMaxShowHelper.handleWrite(recorder, true);
            }
        }

        @Override
        public void onClick(View v) {
            if (this.mainService12.longValue4 == 0) {
                runJ();
            } else {
                KeyboardHelper.handleBuilder(KeyboardHelper.getBuilder().setMessage(DHelper.getF(R.string.clear_results_prompt)).setPositiveButton(DHelper.getF(R.string.yes), new MainServiceClickListener9_2(this)).setNegativeButton(DHelper.getF(R.string.no), (DialogInterface.OnClickListener) null));
            }
        }

        static class MainServiceClickListener9_2 implements DialogInterface.OnClickListener {

            final BusyDialogClickListener mainService$o02;

            MainServiceClickListener9_2(BusyDialogClickListener searchSelectedButton) {
                this.mainService$o02 = searchSelectedButton;
            }

            @Override
            public void onClick(DialogInterface dialog, int which) {
                this.mainService$o02.runJ();
            }
        }

    }

    static class CancelClickListener2 extends ToolsClickListener {

        final MainService mainService7;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CancelClickListener2(MainService mainService) {
            super(R.string.calculate_offset_xor, R.drawable.ic_vector_difference_white_24dp);
            this.mainService7 = mainService;
        }

        private void runCancel() {
            int collected;
            int selectedCount;
            Object selection = this.mainService7.getZ2();
            long[] addresses = new long[10];
            long[] values = new long[10];
            if (selection instanceof SearchResultList) {
                SearchResultList results = (SearchResultList) selection;
                NumberNameHelper cVar = new NumberNameHelper();
                int i3 = results.size();
                collected = 0;
                selectedCount = 0;
                for (int i4 = 0; i4 < i3; i4++) {
                    if (results.isSelected(i4)) {
                        if (collected < 10) {
                            results.get(i4, cVar);
                            addresses[collected] = cVar.longValue;
                            values[collected] = cVar.longValue2 & NumberNameHelper.LONG_ARRAY[cVar.getD()];
                            collected++;
                        }
                        selectedCount++;
                        if (selectedCount > 10) {
                            break;
                        }
                    }
                }
            } else if (selection instanceof CheckedLongSparseArray) {
                CheckedLongSparseArray savedList = (CheckedLongSparseArray) selection;
                int iL = savedList.size();
                int i5 = 0;
                int i6 = 0;
                for (int i3 = 0; i3 < iL; i3++) {
                    if (savedList.isCheckedAt(i3)) {
                        NumberNameHelper4 savedItem = (NumberNameHelper4) savedList.valueAt(i3);
                        if (savedItem instanceof NumberNameHelper4) {
                            if (i5 < 10) {
                                addresses[i5] = savedItem.longValue;
                                values[i5] = savedItem.longValue2 & NumberNameHelper.LONG_ARRAY[savedItem.getD()];
                                i5++;
                            }
                            i6++;
                            if (i6 > 10) {
                                break;
                            }
                        } else {
                            continue;
                        }
                    }
                }
                selectedCount = i6;
                collected = i5;
            } else if (selection instanceof boolean[]) {
                MemoryEditorAdapter memoryAdapter = this.mainService7.serviceMemoryItemAdapter;
                boolean[] selected = (boolean[]) selection;
                int length = selected.length - 1;
                collected = 0;
                selectedCount = 0;
                for (int i3 = 1; i3 < length; i3++) {
                    if (selected[i3]) {
                        if (collected < 10) {
                            addresses[collected] = memoryAdapter.getAddressAt(i3);
                            NumberNameHelper cVar2 = (NumberNameHelper) memoryAdapter.getItem(i3);
                            values[collected] = cVar2.longValue2 & NumberNameHelper.LONG_ARRAY[cVar2.getD()];
                            collected++;
                        }
                        selectedCount++;
                        if (selectedCount > 10) {
                            break;
                        }
                    }
                }
            } else {
                collected = 0;
                selectedCount = 0;
            }
            if (collected < 2) {
                Tools.handleJ1(Tools.getConfigNumberLocale(DHelper.getF(R.string.need_select_more), 2));
                return;
            }
            if (selectedCount > collected) {
                Tools.handleJ1(Tools.getConfigNumberLocale(DHelper.getF(R.string.used_only_first), Integer.valueOf(collected)));
            }
            KeyboardHelper.handleBuilder(KeyboardHelper.getBuilder().setAdapter(new IconArrayAdapter(MainService.context, new String[]{Tools.getN1(R.string.offset), "XOR"}), new MainServiceClickListener6_2(this, addresses, values, collected)).setNegativeButton(DHelper.getF(R.string.cancel), (DialogInterface.OnClickListener) null));
        }

        void handleCancel(long[] addresses, long[] values, int count, int mode) {
            int lastIndex = count - 1;
            int pairCount = (count * lastIndex) / 2;
            String[] labels = new String[pairCount];
            String[] copyValues = new String[pairCount];
            int i5 = 0;
            int i6 = 0;
            while (i5 < lastIndex) {
                int i7 = i5 + 1;
                for (int i8 = i7; i8 < count; i8++) {
                    long firstAddress = addresses[i5];
                    long secondAddress = addresses[i8];
                    String result = mode == 0 ? Long.toHexString(secondAddress - firstAddress).toUpperCase(Locale.US) : Tools.getConfigNumberLocale("%,d", Long.valueOf(values[i5] ^ values[i8]));
                    copyValues[i6] = result;
                    labels[i6] = ToolsHelper11.getToHexString3(8, firstAddress) + " - " + ToolsHelper11.getToHexString3(8, secondAddress) + ": " + result;
                    i6++;
                }
                i5 = i7;
            }
            KeyboardHelper.handleBuilder(KeyboardHelper.getBuilder().setCustomTitle(Tools.getView2(R.string.select_copy_item)).setAdapter(new IconArrayAdapter(MainService.context, labels), new MainServiceToolsClickListener_2(this, copyValues)).setNegativeButton(DHelper.getF(R.string.cancel), (DialogInterface.OnClickListener) null));
        }

        @Override
        public void onClick(View v) {
            runCancel();
        }

        static class MainServiceClickListener6_2 implements DialogInterface.OnClickListener {

            final long[] jArr3;

            final long[] longArray;

            final int intValue;

            final CancelClickListener2 mainService$j02;

            MainServiceClickListener6_2(CancelClickListener2 offsetXorButton, long[] addresses, long[] values, int count) {
                this.mainService$j02 = offsetXorButton;
                this.jArr3 = addresses;
                this.longArray = values;
                this.intValue = count;
            }

            @Override
            public void onClick(DialogInterface dialog, int which) {
                this.mainService$j02.handleCancel(this.jArr3, this.longArray, this.intValue, which);
            }
        }

        static class MainServiceToolsClickListener_2 implements DialogInterface.OnClickListener {

            final String[] strArr2;

            final CancelClickListener2 mainService$j02;

            MainServiceToolsClickListener_2(CancelClickListener2 offsetXorButton, String[] copyValues) {
                this.mainService$j02 = offsetXorButton;
                this.strArr2 = copyValues;
            }

            @Override
            public void onClick(DialogInterface dialog, int which) {
                Tools.handleZ(this.strArr2[which]);
                Tools.handleClass(dialog);
            }
        }

    }

    static class ClickListener8 implements View.OnClickListener {

        private ListAdapter[] listAdapterArray;

        final ToolsClickListener[][] p1VarArr2;

        final MainService mainService2;

        ClickListener8(MainService mainService, ToolsClickListener[][] toolbarButtons) {
            this.mainService2 = mainService;
            this.p1VarArr2 = toolbarButtons;
            this.listAdapterArray = new ListAdapter[toolbarButtons.length];
        }

        @Override
        public void onClick(View v) {
            int toolbarIndex;
            int id = this.mainService2.view10.getId();
            if (id == 2131034319) {
                toolbarIndex = 's' - "kwws=22jdphjxdugldq1qhw2khos2".charAt(20);
            } else if (id == 2131034389) {
                toolbarIndex = 'e' - "kwws=22jdphjxdugldq1qhw2iruxp2wrslf25<;940grqdwh2".charAt(13);
            } else if (id != 2131034395) {
                return;
            } else {
                toolbarIndex = 'j' - "kwws=22jdphjxdugldq1qhw2grzqordg".charAt(11);
            }
            ListAdapter[] adapters = this.listAdapterArray;
            if (adapters[toolbarIndex] == null) {
                adapters[toolbarIndex] = new MainServiceSmallTextAdapter_2(this, MainService.context, this.p1VarArr2[toolbarIndex]);
            }
            KeyboardHelper.handleBuilder(KeyboardHelper.getBuilder2(Tools.getContext3()).setAdapter(this.listAdapterArray[toolbarIndex], new MainServiceToolsClickListener2_2(this, toolbarIndex)));
        }

        static class MainServiceSmallTextAdapter_2 extends IconArrayAdapter {

            final ClickListener8 mainService$m2;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            MainServiceSmallTextAdapter_2(ClickListener8 menuListener, Context context, ToolsClickListener[] buttons) {
                super(context, buttons);
                this.mainService$m2 = menuListener;
            }

            @Override
            public View getView(int position, View convertView, ViewGroup parent) {
                View view = super.getView(position, convertView, parent);
                TextView textView = (TextView) view.findViewById(android.R.id.text1);
                if (textView != null) {
                    Tools.handleTextAppearance(textView, org.vekendian.nexus.R.style.SmallText);
                }
                return view;
            }
        }

        static class MainServiceToolsClickListener2_2 implements DialogInterface.OnClickListener {

            final int intValue;

            final ClickListener8 mainService$m2;

            MainServiceToolsClickListener2_2(ClickListener8 menuListener, int toolbarIndex) {
                this.mainService$m2 = menuListener;
                this.intValue = toolbarIndex;
            }

            @Override
            public void onClick(DialogInterface dialog, int which) {
                ClickListener8 menuListener = this.mainService$m2;
                menuListener.p1VarArr2[this.intValue][which].handleOnClick2(menuListener.mainService2.view3);
                Tools.handleClass(dialog);
            }
        }

    }

    /** Busy dialog shown while the service searches memory: progress, stage, found count and time remaining. */
    public static class BusyDialog implements DialogInterface.OnShowListener, View.OnClickListener {

        volatile AlertDialog alertDialog2;
        final TextView messageView;
        final ProgressBar progressBar;
        final TextView progressTextView;
        final View stageLayout;
        final ProgressBar stageProgressBar;
        final TextView stageTextView;
        final TextView foundCountView;
        final TextView timeView;
        final View contentView;
        /** Time, progress and total at which the current estimate started; -1 when unknown. */
        long estimateStartTime = -1;
        long estimateStartProgress = -1;
        long estimateTotal = -1;
        final Runnable reshowTask = new BusyDialogReshowTask(this);

        public BusyDialog() {
            View content = TabIndicatorHoloInflater.getInflate(R.layout.service_busy_dialog, null);
            contentView = content;
            messageView = (TextView) content.findViewById(R.id.message);
            progressBar = (ProgressBar) content.findViewById(R.id.progress_bar);
            progressTextView = (TextView) content.findViewById(R.id.progress_bar_text);
            stageLayout = content.findViewById(R.id.stage_layout);
            stageProgressBar = (ProgressBar) content.findViewById(R.id.progress_bar_stage);
            stageTextView = (TextView) content.findViewById(R.id.progress_bar_stage_text);
            foundCountView = (TextView) content.findViewById(R.id.found_count);
            timeView = (TextView) content.findViewById(R.id.time);
            content.findViewById(R.id.help_speed_up).setOnClickListener(this);
        }

        /** Dismisses the dialog; with {@code discard} it is also forgotten so the next show recreates it. */
        public void dismiss(boolean discard) {
            AlertDialog dialog = alertDialog2;
            if (dialog == null) return;
            LooperHelper.getHandler4().removeCallbacks(reshowTask);
            Tools.handleClass(dialog);
            if (discard) {
                alertDialog2 = null;
            }
        }

        public boolean isCreated() {
            return alertDialog2 != null;
        }

        /** Updates the progress from any thread. */
        public void postProgress(CharSequence message, long current, long total, int stage, int stageCount, long foundCount, String progressText) {
            if (!isCreated()) return;
            if (LooperHelper.isMainLooper()) {
                updateProgress(message, current, total, stage, stageCount, foundCount, progressText);
            } else {
                LooperHelper.handleRunnable3(new BusyDialogProgressTask(this, message, current, total, stage, stageCount, foundCount, progressText));
            }
        }

        void updateProgress(CharSequence message, long current, long total, int stage, int stageCount, long foundCount, String progressText) {
            if (message != null) {
                messageView.setText(message);
            }
            if (current < 0 || total == 0) {
                progressTextView.setText(progressText);
                progressBar.setIndeterminate(true);
            } else {
                progressBar.setIndeterminate(false);
                progressBar.setMax((int) total);
                progressBar.setProgress((int) current);
                progressTextView.setText(progressText);
            }
            if (stage >= 0) {
                if (stageCount <= 1) {
                    stageLayout.setVisibility(View.GONE);
                } else {
                    stageProgressBar.setMax(stageCount);
                    stageProgressBar.setProgress(stage);
                    stageTextView.setText(Tools.getConfigNumberLocale(DHelper.getF(R.string.from), Integer.valueOf(stage), Integer.valueOf(stageCount)));
                    stageLayout.setVisibility(View.VISIBLE);
                }
            }
            foundCountView.setText(Tools.getConfigNumberLocale(DHelper.getF(R.string.found_count), Long.valueOf(foundCount)));
            long now = System.currentTimeMillis();
            long secondsLeft = -1;
            if (current < 0) {
                estimateStartTime = -1L;
                estimateStartProgress = -1L;
                estimateTotal = -1L;
            } else if (estimateTotal != total) {
                estimateStartTime = now;
                estimateStartProgress = current;
                estimateTotal = total;
            }
            long startTime = estimateStartTime;
            if (startTime >= 0 && now - startTime >= 2000) {
                long startProgress = estimateStartProgress;
                if (current - startProgress != 0) {
                    // Linear extrapolation of the speed observed since the estimate started.
                    secondsLeft = Math.round((((now - startTime) * (total - current)) / (current - startProgress)) / 1000.0d);
                }
            }
            timeView.setText(secondsLeft <= 0 ? "" : Tools.getN1(R.string.time_remaining) + ": " + Tools.getInsert2(secondsLeft));
        }

        /** Shows the dialog, creating it on the main thread on first show. Always returns true. */
        public boolean show(boolean isFirstShow) {
            AlertDialog dialog = alertDialog2;
            if (dialog == null) {
                if (isFirstShow) {
                    LooperHelper.handleRunnable3(new BusyDialogCreateTask(this));
                }
                return true;
            }
            KeyboardHelper.getAlertDialog(dialog);
            if (isFirstShow) {
                WriteHelper.getG("Show busy dialog not first time", new RuntimeException());
            }
            return true;
        }

        @Override
        public void onClick(View v) {
            SettingsListAdapter.showHelpTopic(R.string.help_speed_up);
        }

        @Override
        public void onShow(DialogInterface dialog) {
            Tools.isButton(dialog, DialogInterface.BUTTON_POSITIVE, Integer.valueOf(R.string.hide), MainService.instance);
            Tools.isButton(dialog, DialogInterface.BUTTON_NEGATIVE, Integer.valueOf(R.id.abort_button), MainService.instance);
        }

        /** Creates and shows the busy (search progress) dialog with its Hide/Cancel buttons on the main thread. */
        static class BusyDialogCreateTask implements Runnable {

            final BusyDialog xVar2;

            BusyDialogCreateTask(BusyDialog busyDialog) {
                this.xVar2 = busyDialog;
            }

            @Override
            public void run() {
                BusyDialog busyDialog = xVar2;
                busyDialog.estimateStartTime = -1L;
                busyDialog.alertDialog2 = KeyboardHelper.getBuilder().setView(Tools.getParent3(busyDialog.contentView)).setCancelable(false).setPositiveButton(R.string.hide, (DialogInterface.OnClickListener) null).setNegativeButton(R.string.cancel, (DialogInterface.OnClickListener) null).create();
                busyDialog.postProgress("", -1L, 1L, 0, 1, 0L, "");
                KeyboardHelper.handleOnShowListener(busyDialog.alertDialog2, busyDialog);
                if (MainService.instance.exitDialog != null) {
                    // The exit dialog would cover the busy dialog: show it again once that one is gone.
                    Handler handler = LooperHelper.getHandler4();
                    handler.removeCallbacks(busyDialog.reshowTask);
                    handler.postDelayed(busyDialog.reshowTask, 100L);
                }
            }
        }

        /** Re-shows the busy dialog if it is still alive (posted after the exit dialog closes). */
        static class BusyDialogReshowTask implements Runnable {

            final BusyDialog xVar2;

            BusyDialogReshowTask(BusyDialog busyDialog) {
                this.xVar2 = busyDialog;
            }

            @Override
            public void run() {
                AlertDialog dialog = xVar2.alertDialog2;
                if (dialog != null) {
                    KeyboardHelper.getAlertDialog(dialog);
                }
            }
        }

        /** Forwards a busy-dialog progress update to the main thread. */
        static class BusyDialogProgressTask implements Runnable {

            final CharSequence charSequence2;
            final long longValue;
            final long longValue2;
            final int intValue;
            final int intValue2;
            final long longValue3;
            final String text;
            final BusyDialog xVar2;

            BusyDialogProgressTask(BusyDialog busyDialog, CharSequence message, long current, long total, int stage, int stageCount, long foundCount, String progressText) {
                this.xVar2 = busyDialog;
                this.charSequence2 = message;
                this.longValue = current;
                this.longValue2 = total;
                this.intValue = stage;
                this.intValue2 = stageCount;
                this.longValue3 = foundCount;
                this.text = progressText;
            }

            @Override
            public void run() {
                xVar2.updateProgress(charSequence2, longValue, longValue2, intValue, intValue2, longValue3, text);
            }
        }

    }

    /** Search results tool "Filter": opens the result filter dialog; remembers the filter check boxes for the session. */
    public static class FilterClickListener_2 extends ToolsClickListener {

        static final SparseBooleanArray SPARSE_BOOLEAN_ARRAY = new SparseBooleanArray();

        public FilterClickListener_2(MainService mainService) {
            super(R.string.filter, R.drawable.ic_filter_white_24dp);
        }

        @Override
        public void onClick(View v) {
            new FilterClickServiceFilterClickListener_2(this, null).onClick(v);
        }

        /**
         * Search results filter dialog: maximum shown results, address/value bounds, type, fractional part and pointer
         * filters plus the value display formats. Field values persist in shared preferences keyed by view id name.
         */
        static class FilterClickServiceFilterClickListener_2 implements View.OnClickListener, DialogInterface.OnClickListener, DialogInterface.OnShowListener, View.OnLongClickListener {

            private View filterView;

            private org.vekendian.nexus.ui.edit.EditText maxShowEdit;

            private CheckBox addressMinCheckBox;

            private org.vekendian.nexus.ui.edit.EditText addressMinEdit;

            private CheckBox addressMaxCheckBox;

            private org.vekendian.nexus.ui.edit.EditText addressMaxEdit;

            private CheckBox valueMinCheckBox;
            private org.vekendian.nexus.ui.edit.EditText valueMinEdit;
            private CheckBox valueMaxCheckBox;
            private org.vekendian.nexus.ui.edit.EditText valueMaxEdit;
            private CheckBox typeCheckBox;
            private SystemSpinner typeSpinner;
            private CheckBox fractionalCheckBox;
            private SystemSpinner fractionalSpinner;
            private org.vekendian.nexus.ui.edit.EditText fractionalEdit;
            private CheckBox pointerCheckBox;
            private SystemSpinner pointerSpinner;
            /** Display format bits matching {@link #formatCheckBoxes}: hex, reversed hex, string, java, ARM, Thumb, ARM64. */
            private final int[] formatFlags;
            private final CheckBox[] formatCheckBoxes;
            private SharedPreferences prefs;
            private AlertDialog filterDialog;
            final FilterClickListener_2 q0Var2;

            private FilterClickServiceFilterClickListener_2(FilterClickListener_2 owner) {
                this.q0Var2 = owner;
                int[] flags = {1, 2, 4, 8, 16, 32, 64, 0x4000};
                this.formatFlags = flags;
                this.formatCheckBoxes = new CheckBox[flags.length];
            }

            FilterClickServiceFilterClickListener_2(FilterClickListener_2 owner, FilterClickHelper_2 unused) {
                this(owner);
            }

            /** Checks {@code enableCheckBox} as soon as the user changes {@code input}. */
            private void enableOnChange(View input, CheckBox enableCheckBox) {
                if (input instanceof org.vekendian.nexus.ui.edit.EditText) {
                    ((org.vekendian.nexus.ui.edit.EditText) input).addTextChangedListener(new FilterClickCheckedTextWatcher_2(this, enableCheckBox));
                } else if (input instanceof SystemSpinner) {
                    ((SystemSpinner) input).setOnItemSelectedListener(new FilterClickCheckedClickListener_2(this, enableCheckBox));
                }
            }

            /**
             * Walks the view tree: with a null {@code prefsEditor} restores every field from the preferences, otherwise
             * saves every field into the editor. Check box states are kept in memory only.
             */
            private void syncViewState(ToolsHelper7 prefsEditor, View view) {
                if (view == null) {
                    return;
                }
                if (view instanceof ViewGroup) {
                    ViewGroup viewGroup = (ViewGroup) view;
                    int childCount = viewGroup.getChildCount();
                    for (int i = 0; i < childCount; i++) {
                        try {
                            View child = viewGroup.getChildAt(i);
                            if (child != null) {
                                syncViewState(prefsEditor, child);
                            }
                        } catch (ArrayIndexOutOfBoundsException ignored) {
                        }
                    }
                    return;
                }
                int viewId = view.getId();
                if (viewId == View.NO_ID) {
                    return;
                }
                if (view instanceof org.vekendian.nexus.ui.edit.EditText) {
                    org.vekendian.nexus.ui.edit.EditText edit = (org.vekendian.nexus.ui.edit.EditText) view;
                    String defaultValue = viewId == R.id.eMaxShow ? "100" : "";
                    if (prefsEditor == null) {
                        edit.setText(prefs.getString(DHelper.getResourceEntryName(viewId), defaultValue));
                        edit.setDataType(1);
                        return;
                    }
                    String text = edit.getText().toString().trim();
                    ClickEditHelper.handleB(text, 1);
                    prefsEditor.getPutString(DHelper.getResourceEntryName(viewId), text, "");
                    return;
                }
                if (view instanceof SystemSpinner) {
                    SystemSpinner spinner = (SystemSpinner) view;
                    int defaultSelection = viewId == R.id.sFractional ? 536870912 : 0;
                    if (prefsEditor == null) {
                        spinner.setSelected(prefs.getInt(DHelper.getResourceEntryName(viewId), defaultSelection));
                        return;
                    }
                    prefsEditor.getPutInt(DHelper.getResourceEntryName(viewId), spinner.getSelected(), defaultSelection);
                    return;
                }
                if (view instanceof CheckBox) {
                    CheckBox checkBox = (CheckBox) view;
                    if (prefsEditor == null) {
                        checkBox.setChecked(FilterClickListener_2.SPARSE_BOOLEAN_ARRAY.get(viewId, false));
                    } else {
                        FilterClickListener_2.SPARSE_BOOLEAN_ARRAY.put(viewId, checkBox.isChecked());
                    }
                }
            }

            private void inflateFilterView() {
                if (filterView != null) {
                    return;
                }
                View layout = TabIndicatorHoloInflater.getInflate(R.layout.service_filter_search, null);
                filterView = layout;
                prefs = Tools.getSharedPreferences2();
                maxShowEdit = (org.vekendian.nexus.ui.edit.EditText) layout.findViewById(R.id.eMaxShow);
                addressMinCheckBox = (CheckBox) layout.findViewById(R.id.cAddrGreat);
                addressMinEdit = (org.vekendian.nexus.ui.edit.EditText) layout.findViewById(R.id.eAddrGreat);
                addressMaxCheckBox = (CheckBox) layout.findViewById(R.id.cAddrLess);
                addressMaxEdit = (org.vekendian.nexus.ui.edit.EditText) layout.findViewById(R.id.eAddrLess);
                valueMinCheckBox = (CheckBox) layout.findViewById(R.id.cValGreat);
                valueMinEdit = (org.vekendian.nexus.ui.edit.EditText) layout.findViewById(R.id.eValGreat);
                valueMaxCheckBox = (CheckBox) layout.findViewById(R.id.cValLess);
                valueMaxEdit = (org.vekendian.nexus.ui.edit.EditText) layout.findViewById(R.id.eValLess);
                typeCheckBox = (CheckBox) layout.findViewById(R.id.cType);
                typeSpinner = (SystemSpinner) layout.findViewById(R.id.sType);
                fractionalCheckBox = (CheckBox) layout.findViewById(R.id.cFractional);
                fractionalSpinner = (SystemSpinner) layout.findViewById(R.id.sFractional);
                fractionalEdit = (org.vekendian.nexus.ui.edit.EditText) layout.findViewById(R.id.eFractional);
                pointerCheckBox = (CheckBox) layout.findViewById(R.id.cPointer);
                pointerSpinner = (SystemSpinner) layout.findViewById(R.id.sPointer);
                int[] formatCheckBoxIds = {R.id.value_hex, R.id.value_rhex, R.id.value_string, R.id.value_java, R.id.value_arm, R.id.value_thumb, R.id.value_arm8, R.id.nexus_x86_check};
                CharSequence[] formatNames = MemoryEditorAdapter.getFormatNames();
                int[] formatColors = MemoryEditorAdapter.getFormatColors();
                for (int i = 0; i < formatFlags.length; i++) {
                    CheckBox formatCheckBox = (CheckBox) layout.findViewById(formatCheckBoxIds[i]);
                    int formatIndex = i == 7 ? 14 : i;
                    formatCheckBox.setTextColor(formatColors[formatIndex]);
                    formatCheckBox.setText(formatNames[formatIndex]);
                    formatCheckBox.setChecked((SearchResultsAdapter.resultsFormat & formatFlags[i]) != 0);
                    // Without an id the format boxes are skipped by syncViewState(); they are stored separately.
                    formatCheckBox.setId(View.NO_ID);
                    formatCheckBoxes[i] = formatCheckBox;
                }
                addressMinCheckBox.setText(Tools.getN1(R.string.address) + " ≥");
                addressMaxCheckBox.setText(Tools.getN1(R.string.address) + " ≤");
                valueMinCheckBox.setText(Tools.getN1(R.string.number) + " ≥");
                valueMaxCheckBox.setText(Tools.getN1(R.string.number) + " ≤");
                typeSpinner.setData(NumberNameHelper.getDeclaredFieldHelper(-1));
                Tools.handleIcInformationWhite(fractionalCheckBox);
                fractionalCheckBox.setOnLongClickListener(this);
                fractionalSpinner.setData(NumberNameHelper.getDeclaredFieldHelper4());
                DeclaredFieldHelper pointerChoices = new DeclaredFieldHelper();
                pointerChoices.put(4, Tools.applySpan("-: " + DHelper.getF(R.string.no), Tools.getD0(R.color.pointer_unknown)));
                pointerChoices.put(8, Tools.applySpan("R: " + DHelper.getF(R.string.read_only), Tools.getD0(R.color.pointer_readable)));
                pointerChoices.put(16, Tools.applySpan("W: " + DHelper.getF(R.string.writable), Tools.getD0(R.color.pointer_writable)));
                pointerChoices.put(2, Tools.applySpan("X: " + DHelper.getF(R.string.executable), Tools.getD0(R.color.pointer_executable)));
                pointerChoices.put(1, Tools.applySpan("WX: " + DHelper.getF(R.string.writable_and_executable), Tools.getD0(R.color.pointer_executable_writable)));
                pointerSpinner.setData(pointerChoices);
                syncViewState(null, layout);
                enableOnChange(addressMinEdit, addressMinCheckBox);
                enableOnChange(addressMaxEdit, addressMaxCheckBox);
                enableOnChange(valueMinEdit, valueMinCheckBox);
                enableOnChange(valueMaxEdit, valueMaxCheckBox);
                enableOnChange(typeSpinner, typeCheckBox);
                enableOnChange(fractionalSpinner, fractionalCheckBox);
                enableOnChange(fractionalEdit, fractionalCheckBox);
                enableOnChange(pointerSpinner, pointerCheckBox);
            }

            @Override
            public void onClick(DialogInterface dialog, int which) {
                onClick(((AlertDialog) dialog).getButton(which));
            }

            @Override
            public void onClick(View v) {
                if (v == null || v.getTag() instanceof ToolsClickListener) {
                    inflateFilterView();
                    AlertDialog dialog = KeyboardHelper.getBuilder()
                            .setView(InternalKeyboard.getView2(Tools.getParent3(filterView)))
                            .setPositiveButton(DHelper.getF(R.string.apply), this)
                            .setNeutralButton(DHelper.getF(R.string.reset_button), this)
                            .setNegativeButton(DHelper.getF(R.string.cancel), null)
                            .create();
                    filterDialog = dialog;
                    KeyboardHelper.handleOnShowListener(dialog, this);
                    KeyboardHelper.applyOnEditorAction(dialog, maxShowEdit);
                    return;
                }
                // The "Reset" button is tagged with Boolean.TRUE in onShow().
                if (v.getTag() instanceof Boolean) {
                    addressMinCheckBox.setChecked(false);
                    addressMaxCheckBox.setChecked(false);
                    valueMinCheckBox.setChecked(false);
                    valueMaxCheckBox.setChecked(false);
                    typeCheckBox.setChecked(false);
                    fractionalCheckBox.setChecked(false);
                    pointerCheckBox.setChecked(false);
                    for (int i = 0; i < formatFlags.length; i++) {
                        formatCheckBoxes[i].setChecked(false);
                    }
                }
                try {
                    int maxShow = EMaxShowHelper.getFloatToRaw(maxShowEdit.getText().toString().trim());
                    if (maxShow < 1) {
                        throw new NumberFormatException(Tools.getConfigNumberLocale(DHelper.getF(R.string.number_less), DHelper.getF(R.string.max_show_rec), 1));
                    }
                    if (maxShow > 100000) {
                        throw new NumberFormatException(Tools.getConfigNumberLocale(DHelper.getF(R.string.number_greater), DHelper.getF(R.string.max_show_rec), 100000));
                    }
                    String addressMin = addressMinCheckBox.isChecked() ? addressMinEdit.getText().toString() : null;
                    String addressMax = addressMaxCheckBox.isChecked() ? addressMaxEdit.getText().toString() : null;
                    String valueMin = valueMinCheckBox.isChecked() ? valueMinEdit.getText().toString() : null;
                    String valueMax = valueMaxCheckBox.isChecked() ? valueMaxEdit.getText().toString() : null;
                    int typeFilter = typeCheckBox.isChecked() ? typeSpinner.getSelected() : 0;
                    String fractionalFilter = null;
                    if (fractionalCheckBox.isChecked()) {
                        // "!" negates the fractional filter (spinner set to "not equal").
                        fractionalFilter = (fractionalSpinner.getSelected() == 268435456 ? "!" : "") + fractionalEdit.getText().toString();
                    }
                    EMaxShowHelper.handleTrim(addressMin, addressMax, valueMin, valueMax, typeFilter, fractionalFilter, pointerCheckBox.isChecked() ? pointerSpinner.getSelected() : 0);
                    EMaxShowHelper.handleP(maxShow);
                    int selectedFormats = 0;
                    for (int i = 0; i < formatFlags.length; i++) {
                        if (formatCheckBoxes[i].isChecked()) {
                            selectedFormats |= formatFlags[i];
                        }
                    }
                    SearchResultsAdapter.setResultsFormat(selectedFormats);
                    ToolsHelper7 prefsEditor = new ToolsHelper7(prefs.edit());
                    syncViewState(prefsEditor, filterView);
                    prefsEditor.commit();
                    Tools.handleClass(filterDialog);
                    MainService.instance.handleVisibility(false);
                } catch (NumberFormatException e) {
                    WriteHelper.getS("Error", e);
                    KeyboardHelper.handleBuilder(KeyboardHelper.getBuilder()
                            .setCustomTitle(Tools.getView2(R.string.error))
                            .setMessage(e.getMessage())
                            .setPositiveButton(DHelper.getF(R.string.ok), null));
                }
            }

            @Override
            public boolean onLongClick(View v) {
                if (v == null || v.getId() != R.id.cFractional) {
                    return false;
                }
                KeyboardHelper.handleBuilder(KeyboardHelper.getBuilder()
                        .setMessage(DHelper.getF(R.string.fractional_hint_))
                        .setNegativeButton(DHelper.getF(R.string.ok), null));
                return true;
            }

            @Override
            public void onShow(DialogInterface dialog) {
                Tools.isRequestFocus(dialog, -1, null, this, maxShowEdit);
                Tools.isButton(dialog, -3, Boolean.TRUE, this);
            }

            /** Filter dialog: choosing a value in a spinner enables the filter row it belongs to. */
            static class FilterClickCheckedClickListener_2 implements DialogInterface.OnClickListener {

                final CheckBox checkBox2;

                final FilterClickServiceFilterClickListener_2 q0_b2;

                FilterClickCheckedClickListener_2(FilterClickServiceFilterClickListener_2 filterDialog, CheckBox enableCheckBox) {
                    this.q0_b2 = filterDialog;
                    this.checkBox2 = enableCheckBox;
                }

                @Override
                public void onClick(DialogInterface dialog, int which) {
                    this.checkBox2.setChecked(true);
                }
            }

            /** Filter dialog: editing a value field enables the filter row it belongs to. */
            static class FilterClickCheckedTextWatcher_2 implements TextWatcher {

                final CheckBox checkBox2;

                final FilterClickServiceFilterClickListener_2 q0_b2;

                FilterClickCheckedTextWatcher_2(FilterClickServiceFilterClickListener_2 filterDialog, CheckBox enableCheckBox) {
                    this.q0_b2 = filterDialog;
                    this.checkBox2 = enableCheckBox;
                }

                @Override
                public void afterTextChanged(Editable s) {
                    this.checkBox2.setChecked(true);
                }

                @Override
                public void beforeTextChanged(CharSequence s, int start, int count, int after) {
                }

                @Override
                public void onTextChanged(CharSequence s, int start, int before, int count) {
                }
            }

            static abstract class FilterClickHelper_2 {
            }

        }

    }

    static class NoClickListener implements DialogInterface.OnClickListener {

        final String text;

        final MainService mainService2;

        NoClickListener(MainService mainService, String apkPath) {
            this.mainService2 = mainService;
            this.text = apkPath;
        }

        @Override
        public void onClick(DialogInterface dialog, int which) {
            KeyboardHelper.handleBuilder(KeyboardHelper.getBuilder().setMessage(DHelper.getF(R.string.try_reinstall_x86)).setPositiveButton(DHelper.getF(R.string.yes), new MainServiceReinstallStartedClickListener_2(this)).setNeutralButton(DHelper.getF(R.string.site), new OpenUrlClickListener("kwws=22jdphjxdugldq1qhw2iruxp2jdoohu|2lpdjh278:0krz0wr0uhsodfh0dup0oleudulhv0zlwk0{;90oleudulhv0{0soruh2")).setNegativeButton(DHelper.getF(R.string.no), (DialogInterface.OnClickListener) null));
        }

        static class MainServiceReinstallStartedClickListener_2 implements DialogInterface.OnClickListener {

            final NoClickListener mainService$g02;

            MainServiceReinstallStartedClickListener_2(NoClickListener fixArmLibsListener) {
                this.mainService$g02 = fixArmLibsListener;
            }

            @Override
            public void onClick(DialogInterface dialog, int which) {
                Tools.handleI1(R.string.reinstall_started, 0);
                new LastRunThread(new MainServiceReinstallFailedTask_2(this), "FixLibs").start();
            }

            static class MainServiceReinstallFailedTask_2 implements Runnable {

                final MainServiceReinstallStartedClickListener_2 mainService$g0$a2;

                MainServiceReinstallFailedTask_2(MainServiceReinstallStartedClickListener_2 reinstallListener) {
                    this.mainService$g0$a2 = reinstallListener;
                }

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r0v0 */
                /* JADX WARN: Type inference failed for: r0v1, types: [int] */
                /* JADX WARN: Type inference failed for: r0v11 */
                /* JADX WARN: Type inference failed for: r0v12 */
                /* JADX WARN: Type inference failed for: r0v13 */
                /* JADX WARN: Type inference failed for: r0v5, types: [java.lang.String] */
                /* JADX WARN: Type inference failed for: r0v6, types: [java.lang.String] */
                /* JADX WARN: Type inference failed for: r0v9 */
                @Override
                public void run() {
                    String resultMessage = "";
                    try {
                        Process process = GgNoopHelper.getProcess(Tools.removeNewLinesChars("h{hf#sp#lqvwdoo#0u#00del#{;9#") + this.mainService$g0$a2.mainService$g02.text);
                        if (process == null) {
                            resultMessage = DHelper.getF(R.string.reinstall_failed) + "\nnull";
                        } else {
                            int exitCode = process.waitFor();
                            if (exitCode == 0) {
                                resultMessage = DHelper.getF(R.string.reinstall_ended);
                            } else {
                                resultMessage = DHelper.getF(R.string.reinstall_failed) + "\ncode: " + exitCode;
                            }
                        }
                    } catch (InterruptedException e) {
                        WriteHelper.getG("Reinstall failed", e);
                        resultMessage = DHelper.getF(R.string.reinstall_failed) + "\n" + e.getMessage();
                    }
                    Tools.handleK1(resultMessage, 1);
                }
            }

        }

    }

    static class RemoveClickListener extends ToolsClickListener {

        final boolean flag2;

        final MainService mainService13;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RemoveClickListener(MainService mainService, boolean savedList) {
            super(R.string.remove, R.drawable.ic_delete_white_24dp);
            this.mainService13 = mainService;
            this.flag2 = savedList;
        }

        @Override
        public void onClick(View v) {
            Object selection = this.mainService13.getZ2();
            int selectedCount = Tools.getL0(selection);
            String countSuffix = " (" + selectedCount + ')';
            KeyboardHelper.handleBuilder(KeyboardHelper.getBuilder().setItems(new String[]{DHelper.getF(R.string.remove_all2), "---", DHelper.getF(R.string.revert_and_remove) + countSuffix, DHelper.getF(R.string.remove) + countSuffix}, new MainServiceNoClickListener2_2(this, selectedCount, selection)).setNegativeButton(DHelper.getF(R.string.cancel), (DialogInterface.OnClickListener) null));
        }

        static class MainServiceNoClickListener2_2 implements DialogInterface.OnClickListener {

            final int intValue;

            final Object object;

            final RemoveClickListener mainService$p02;

            MainServiceNoClickListener2_2(RemoveClickListener removeButton, int selectedCount, Object selection) {
                this.mainService$p02 = removeButton;
                this.intValue = selectedCount;
                this.object = selection;
            }

            @Override
            public void onClick(DialogInterface dialog, int which) {
                if (which > 2 && this.intValue == 0) {
                    Tools.handleH1(R.string.nothing_selected);
                    return;
                }
                if (which == 0) {
                    KeyboardHelper.handleBuilder(KeyboardHelper.getBuilder().setCustomTitle(Tools.getView2(R.string.remove_all2)).setPositiveButton(DHelper.getF(R.string.yes), new MainServiceClickListener10_2(this)).setNegativeButton(DHelper.getF(R.string.no), (DialogInterface.OnClickListener) null));
                    return;
                }
                if (which == 1) {
                    LooperHelper.getHandler4().postDelayed(new MainServiceTask11_2(this, dialog), 1000L);
                    return;
                }
                if (which == 2) {
                    this.mainService$p02.mainService13.handleL0(this.object, null);
                } else if (which != 3) {
                    return;
                }
                this.mainService$p02.mainService13.handleH0(this.object);
            }

            static class MainServiceClickListener10_2 implements DialogInterface.OnClickListener {

                final MainServiceNoClickListener2_2 mainService$p0$a2;

                MainServiceClickListener10_2(MainServiceNoClickListener2_2 removeChoiceListener) {
                    this.mainService$p0$a2 = removeChoiceListener;
                }

                @Override
                public void onClick(DialogInterface dialog, int which) {
                    RemoveClickListener removeButton = this.mainService$p0$a2.mainService$p02;
                    boolean fromSavedList = removeButton.flag2;
                    MainService mainService = removeButton.mainService13;
                    if (fromSavedList) {
                        mainService.savedListAdapter5.clearAll();
                    } else {
                        mainService.runM2();
                    }
                    ScriptRecorder recorder = MainService.instance.c2Var3;
                    if (recorder != null) {
                        recorder.write(this.mainService$p0$a2.mainService$p02.flag2 ? "\ngg.clearList()\n" : "\ngg.clearResults()\n");
                    }
                }
            }

            static class MainServiceTask11_2 implements Runnable {

                final DialogInterface dialogInterface2;

                final MainServiceNoClickListener2_2 mainService$p0$a2;

                MainServiceTask11_2(MainServiceNoClickListener2_2 removeChoiceListener, DialogInterface dialog) {
                    this.mainService$p0$a2 = removeChoiceListener;
                    this.dialogInterface2 = dialog;
                }

                @Override
                public void run() {
                    KeyboardHelper.getAlertDialog((AlertDialog) this.dialogInterface2);
                }
            }

        }

    }

    public static class RecordScriptClickListener_2 extends ToolsClickListener {
        public RecordScriptClickListener_2() {
            super(R.string.record_script, R.drawable.ic_record_white_24dp);
        }

        @Override
        public void onClick(View v) {
            new RecordScriptSaveClickListener_2(this, null).onClick(v);
        }

        static class RecordScriptSaveClickListener_2 implements DialogInterface.OnClickListener, DialogInterface.OnShowListener, DialogInterface.OnDismissListener, View.OnClickListener {

            private AlertDialog alertDialog;

            private android.widget.EditText editText2;

            final RecordScriptClickListener_2 d2Var2;

            private RecordScriptSaveClickListener_2(RecordScriptClickListener_2 owner) {
                this.d2Var2 = owner;
            }

            RecordScriptSaveClickListener_2(RecordScriptClickListener_2 owner, RecordScriptHelper_2 unused) {
                this(owner);
            }

            @Override
            public void onClick(DialogInterface dialog, int which) {
                android.widget.EditText pathEdit = this.editText2;
                if (pathEdit == null) {
                    return;
                }
                String path = pathEdit.getText().toString().trim();
                if (Tools.isError2(path)) {
                    if (MainService.instance.c2Var3 != null) {
                        KeyboardHelper.handleBuilder(KeyboardHelper.getBuilder().setCustomTitle(Tools.getView2(R.string.error)).setMessage(DHelper.getF(R.string.another_record)).setPositiveButton(DHelper.getF(R.string.stop), new RecordScriptMainServiceClickListener_2(this, which)).setNegativeButton(DHelper.getF(R.string.no), (DialogInterface.OnClickListener) null));
                        return;
                    }
                    try {
                        ScriptRecorder recorder = new ScriptRecorder(path);
                        ClickEditHelper.handleB(path, 4);
                        MainService.instance.handleRecordEndedWriter(recorder);
                        Tools.handleClass(this.alertDialog);
                    } catch (Throwable e) {
                        KeyboardHelper.handleBuilder(KeyboardHelper.getBuilder().setCustomTitle(Tools.getView2(R.string.error)).setMessage(path + "\n\n" + e.toString()).setPositiveButton(DHelper.getF(R.string.ok), (DialogInterface.OnClickListener) null));
                    }
                }
            }

            @Override
            public void onClick(View v) {
                if (v != null && !(v.getTag() instanceof ToolsClickListener)) {
                    onClick(null, -1);
                    return;
                }
                if (MainService.instance.exitHelper.isDaemonFail()) {
                    View inflate = TabIndicatorHoloInflater.getInflate(R.layout.save, null);
                    ((TextView) inflate.findViewById(R.id.message)).setText(DHelper.getF(R.string.record_script));
                    EditTextPath pathInput = (EditTextPath) inflate.findViewById(R.id.file);
                    this.editText2 = pathInput;
                    pathInput.setText(ToolsHelper14.getString2("record-path", "-record", ".lua"));
                    pathInput.setDataType(4);
                    pathInput.setPathType(2);
                    inflate.findViewById(R.id.path_selector).setTag(pathInput);
                    AlertDialog recordDialog = KeyboardHelper.getBuilder().setView(InternalKeyboard.inflateKeyboard2(inflate, false)).setPositiveButton(DHelper.getF(R.string.record), this).setNegativeButton(DHelper.getF(R.string.cancel), (DialogInterface.OnClickListener) null).create();
                    KeyboardHelper.handleOnShowListener(recordDialog, this);
                    KeyboardHelper.handleOnDismissListener(recordDialog, this);
                    this.alertDialog = recordDialog;
                    KeyboardHelper.applyOnEditorAction(recordDialog, pathInput);
                }
            }

            @Override
            public void onDismiss(DialogInterface dialog) {
                android.widget.EditText pathEdit = this.editText2;
                if (pathEdit != null) {
                    ToolsHelper14.handleCommit(pathEdit.getText().toString(), "record-path", "-record", ".lua");
                }
            }

            @Override
            public void onShow(DialogInterface dialog) {
                Tools.isButton(dialog, -1, null, this);
            }

            static abstract class RecordScriptHelper_2 {
            }

            static class RecordScriptMainServiceClickListener_2 implements DialogInterface.OnClickListener {

                final int intValue;

                final RecordScriptSaveClickListener_2 d2_b2;

                RecordScriptMainServiceClickListener_2(RecordScriptSaveClickListener_2 recordDialog, int which) {
                    this.d2_b2 = recordDialog;
                    this.intValue = which;
                }

                @Override
                public void onClick(DialogInterface dialog, int which) {
                    MainService.instance.runO();
                    this.d2_b2.onClick(null, this.intValue);
                }
            }

        }

    }

    static class CancelClickListener implements DialogInterface.OnClickListener {

        final String text;

        final boolean flag;

        final MainService mainService2;

        CancelClickListener(MainService mainService, String packageName, boolean is64Bit) {
            this.mainService2 = mainService;
            this.text = packageName;
            this.flag = is64Bit;
        }

        @Override
        public void onClick(DialogInterface dialog, int which) {
            boolean restarted = false;
            this.mainService2.flag7 = false;
            if (which == 0) {
                new ClickListenerP0(1100).onClick(dialog, which);
            } else if (which == 1) {
                WriteHelper.getD("Restart: " + this.text);
                try {
                    Intent launchIntent = Tools.getPackageManager2().getLaunchIntentForPackage(this.text);
                    if (launchIntent == null) {
                        launchIntent = new Intent("android.intent.action.MAIN");
                        launchIntent.setPackage(this.text);
                    }
                    launchIntent.setFlags(268435456);
                    Tools.getContext2().startActivity(launchIntent);
                    restarted = true;
                } catch (Exception e) {
                    WriteHelper.getL("Failed restart app: " + this.text, e);
                }
                LooperHelper.getHandler4().postDelayed(new MainServiceTask2_2(this), restarted ? 4000L : 0L);
            } else if (which != 2) {
                if (which == 3) {
                    SettingsListAdapter.showHelpTopic(R.string.help_games_protection_title);
                }
                this.mainService2.helpGameNotHelper.runG();
            } else if (ServiceDialogHelper.isNeedRootMode(null, new MainServiceDismissListener_2(this))) {
                KeyboardHelper.handleBuilder(KeyboardHelper.getBuilder().setCustomTitle(Tools.getView2(R.string.restart_game_without_protection)).setMessage(DHelper.getF(R.string.warn_restart_off_prot)).setNegativeButton(DHelper.getF(R.string.cancel), (DialogInterface.OnClickListener) null).setPositiveButton(DHelper.getF(R.string.ok), new MainServiceClickListener2_2(this)));
            }
            Tools.handleClass(dialog);
        }

        static class MainServiceDismissListener_2 implements DialogInterface.OnDismissListener {

            final CancelClickListener mainService$c02;

            MainServiceDismissListener_2(CancelClickListener gameDeadListener) {
                this.mainService$c02 = gameDeadListener;
            }

            @Override
            public void onDismiss(DialogInterface dialog) {
                CancelClickListener gameDeadListener = this.mainService$c02;
                gameDeadListener.mainService2.handleExit(gameDeadListener.text, gameDeadListener.flag);
            }
        }

        static class MainServiceTask2_2 implements Runnable {

            final CancelClickListener mainService$c02;

            MainServiceTask2_2(CancelClickListener gameDeadListener) {
                this.mainService$c02 = gameDeadListener;
            }

            @Override
            public void run() {
                CancelClickListener gameDeadListener = this.mainService$c02;
                gameDeadListener.mainService2.helpGameNotHelper.handleDataCollectingIn(true, gameDeadListener.text);
            }
        }

        static class MainServiceClickListener2_2 implements DialogInterface.OnClickListener {

            final CancelClickListener mainService$c02;

            MainServiceClickListener2_2(CancelClickListener gameDeadListener) {
                this.mainService$c02 = gameDeadListener;
            }

            @Override
            public void onClick(DialogInterface dialog, int which) {
                LooperHelper.handleRunnable2(new MainServiceToolsTask_2(this));
            }

            static class MainServiceToolsTask_2 implements Runnable {

                final MainServiceClickListener2_2 mainService$c0$c2;

                MainServiceToolsTask_2(MainServiceClickListener2_2 confirmListener) {
                    this.mainService$c0$c2 = confirmListener;
                }

                /* JADX WARN: Code duplicated, block: B:24:0x0112 A[Catch: all -> 0x00e9, TRY_LEAVE, TryCatch #1 {all -> 0x00e9, blocks: (B:13:0x009e, B:15:0x00c8, B:17:0x00d8, B:20:0x00eb, B:22:0x00f1, B:24:0x0112), top: B:38:0x009e }] */
                @Override
                public void run() {
                    WriteHelper.getD("Restart stub: " + this.mainService$c0$c2.mainService$c02.text);
                    StringBuilder sb = new StringBuilder();
                    sb.append("exec setprop wrap.");
                    String packageName = this.mainService$c0$c2.mainService$c02.text;
                    boolean restarted = false;
                    sb.append((packageName == null || packageName.length() <= 26) ? this.mainService$c0$c2.mainService$c02.text : this.mainService$c0$c2.mainService$c02.text.substring(0, 26));
                    String wrapPropCommand = sb.toString();
                    try {
                        GgNoopHelper.getN(wrapPropCommand + " LD_PRELOAD=" + (ToolsHelper6.getAbsolutePath() + ToolsHelper6.getK(this.mainService$c0$c2.mainService$c02.flag)), 5);
                    } catch (Throwable e) {
                        WriteHelper.getL("Failed stub app: " + this.mainService$c0$c2.mainService$c02.text, e);
                    }
                    try {
                        if (!GgNoopHelper.getN("exec monkey -p " + this.mainService$c0$c2.mainService$c02.text + " 1", 10).contains("Events injected")) {
                            Intent launchIntent = Tools.getPackageManager2().getLaunchIntentForPackage(this.mainService$c0$c2.mainService$c02.text);
                            if (launchIntent == null) {
                                launchIntent = new Intent("android.intent.action.MAIN");
                                launchIntent.setPackage(this.mainService$c0$c2.mainService$c02.text);
                            }
                            ComponentName component = launchIntent.getComponent();
                            if (component != null) {
                                if (!GgNoopHelper.getN("exec am start -n " + component.flattenToString(), 10).contains("Starting: Intent")) {
                                    launchIntent.setFlags(268435456);
                                    LooperHelper.handleRunnable3(new Inner2(this, launchIntent));
                                }
                            } else {
                                launchIntent.setFlags(268435456);
                                LooperHelper.handleRunnable3(new Inner2(this, launchIntent));
                            }
                        }
                        restarted = true;
                    } catch (Throwable e) {
                        WriteHelper.getL("Failed restart app: " + this.mainService$c0$c2.mainService$c02.text, e);
                    }
                    LooperHelper.getHandler3().postDelayed(new MainServiceTask3_2(this, wrapPropCommand), restarted ? 10000L : 0L);
                    LooperHelper.getHandler4().postDelayed(new MainServiceTask4_2(this), restarted ? 4000L : 0L);
                }

                static class MainServiceTask3_2 implements Runnable {

                    final String text;

                    final MainServiceToolsTask_2 mainService$c0$c$a2;

                    MainServiceTask3_2(MainServiceToolsTask_2 restartTask, String wrapPropCommand) {
                        this.mainService$c0$c$a2 = restartTask;
                        this.text = wrapPropCommand;
                    }

                    @Override
                    public void run() {
                        try {
                            GgNoopHelper.getN(this.text + " ''", 5);
                        } catch (Throwable e) {
                            WriteHelper.getL("Failed unstub app: " + this.mainService$c0$c$a2.mainService$c0$c2.mainService$c02.text, e);
                        }
                    }
                }

                static class MainServiceTask4_2 implements Runnable {

                    final MainServiceToolsTask_2 mainService$c0$c$a2;

                    MainServiceTask4_2(MainServiceToolsTask_2 restartTask) {
                        this.mainService$c0$c$a2 = restartTask;
                    }

                    @Override
                    public void run() {
                        CancelClickListener gameDeadListener = this.mainService$c0$c$a2.mainService$c0$c2.mainService$c02;
                        gameDeadListener.mainService2.helpGameNotHelper.handleDataCollectingIn(true, gameDeadListener.text);
                    }
                }

                static class Inner2 implements Runnable {

                    final Intent intent2;

                    final MainServiceToolsTask_2 mainService$c0$c$a2;

                    Inner2(MainServiceToolsTask_2 restartTask, Intent launchIntent) {
                        this.mainService$c0$c$a2 = restartTask;
                        this.intent2 = launchIntent;
                    }

                    @Override
                    public void run() {
                        try {
                            Tools.getContext2().startActivity(this.intent2);
                        } catch (Exception e) {
                            WriteHelper.getL("Failed restart app 2: " + this.mainService$c0$c$a2.mainService$c0$c2.mainService$c02.text, e);
                        }
                    }
                }

            }

        }

    }

}
