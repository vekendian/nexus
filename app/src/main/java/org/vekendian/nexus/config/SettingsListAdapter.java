package org.vekendian.nexus.config;

import android.app.AlertDialog;
import android.content.ComponentName;
import android.content.DialogInterface;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.content.res.AssetManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.SeekBar;
import android.widget.TextView;

import org.vekendian.nexus.R;

import java.io.FileInputStream;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Comparator;
import java.util.GregorianCalendar;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.URL;
import java.util.List;

import org.vekendian.nexus.entry.ActivityMain;
import org.vekendian.nexus.concurrent.DaemonThread;
import org.vekendian.nexus.core.ClickEditHelper;
import org.vekendian.nexus.core.CollectDataToHelper;
import org.vekendian.nexus.core.DHelper;
import org.vekendian.nexus.core.GgNoopHelper;
import org.vekendian.nexus.core.GgNoopHelper2;
import org.vekendian.nexus.core.KeyboardHelper;
import org.vekendian.nexus.core.LastRunThread;
import org.vekendian.nexus.core.LooperHelper;
import org.vekendian.nexus.core.ServiceDialogHelper;
import org.vekendian.nexus.core.WriteHelper;
import org.vekendian.nexus.data.ContainerArrays;
import org.vekendian.nexus.service.MainService;
import org.vekendian.nexus.ui.activity.OpenUrlClickListener;
import org.vekendian.nexus.ui.adapter.IconArrayAdapter;
import org.vekendian.nexus.ui.base.TabIndicatorHoloInflater;
import org.vekendian.nexus.ui.edit.EditTextPath;
import org.vekendian.nexus.ui.edit.EditTextSpeeds;
import org.vekendian.nexus.ui.listener.CancelClickListener3;
import org.vekendian.nexus.ui.listener.ClickListenerP0;
import org.vekendian.nexus.ui.listener.HookTableEditor;
import org.vekendian.nexus.ui.view.HotPoint;
import org.vekendian.nexus.ui.view.InternalKeyboard;
import org.vekendian.nexus.ui.view.TimeJumpPanel;
import org.vekendian.nexus.util.Tools;
import org.vekendian.nexus.util.ToolsClickListener;
import org.vekendian.nexus.util.ToolsHelper;
import org.vekendian.nexus.util.ToolsHelper4;
import org.vekendian.nexus.util.ToolsHelper7;
import org.vekendian.nexus.util.ToolsHelper9;
import org.vekendian.nexus.util.ToolsHelperProcessName;


public class SettingsListAdapter extends BaseAdapter implements AdapterView.OnItemClickListener {
    public static final String DEVS = "\td2dyno - __owner__, __design__, __pm__.\n\tEnyby - __code__, __pm__.\n\tTrasd - __tech__, __pm__.\n\tAqua - __creator__.\n".intern();

    public static long visitedEntriesMask = 0;
    static final int[] HELP_TOPICS = {R.string.help_faq_title, R.string.help_faq, -1, R.string.help_context_title, R.string.help_context, -1, R.string.help_basics_title, R.string.help_basics, 2, R.string.help_floating_icon_title, R.string.help_floating_icon_, -1, R.string.help_scripts_title, R.string.help_scripts, 21, R.string.help_exact_search_title, R.string.help_exact_search, -1, R.string.help_speedhack_title, R.string.help_speedhack, 1, R.string.help_group_search_title, R.string.help_group_search_, 6, R.string.help_range_search_title, R.string.help_range_search, 5, R.string.help_encrypted_search_title, R.string.help_encrypted_search, 7, R.string.search_unknown_value, R.string.help_fuzzy_search, 0, R.string.help_mask_search_title, R.string.help_mask_search, 8, R.string.help_fill_title, R.string.help_fill, 9, R.string.help_string_search_title, R.string.help_text_search, 12, R.string.help_xor_search_title, R.string.help_xor_search, 11, R.string.help_search_filter_title, R.string.help_search_filter, 20, R.string.help_memory_filter_title, R.string.help_memory_filter, 16, R.string.help_others_title, R.string.help_others, 4, R.string.help_typical_usage_title, R.string.help_typical_usage, 3, R.string.help_speed_up_title, R.string.help_speed_up, 10, R.string.help_games_protection_title, R.string.help_games_protection_, 14, R.string.help_hide_gg_title, R.string.help_games_protection_end, 24, R.string.help_hints_title, R.string.help_hints_0, -1, R.string.help_hex_colors_title, R.string.help_hex_colors, -1, R.string.help_pointer_search_title, R.string.help_pointer_search, 17, R.string.help_unaligned_title, R.string.help_unaligned, 22, R.string.help_formula_calculator_title, R.string.help_formula_calculator, 23, R.string.help_add_to_value_title, R.string.help_add_to_value, 13, R.string.unrandomizer, R.string.help_unrandomizer, 18, R.string.restart_game_without_protection, R.string.warn_restart_off_prot, 15, R.string.disable_protection, R.string.warn_patch_off_prot_, -1, R.string.work_without_root_title, R.string.work_without_root, 19, R.string.help_game_not_listed_title, R.string.help_game_not_listed_root, -1, R.string.help_force_close_title, R.string.daemon_killed, -1, R.string.help_lasm_title, R.string.help_lasm, 25};
    static final String[] HELP_VIDEO_URLS = {"kwws=22jdphjxdugldq1qhw2iruxp2jdoohu|2lpdjh24950vhdufk0xqnqrz0zlwk0nqrzq0fkdqjhv0jdphjxdugldq2", "kwws=22jdphjxdugldq1qhw2iruxp2jdoohu|2lpdjh25570vshhg0kdfn0dqg0wlph0mxps0jdphjxdugldq2", "kwws=22jdphjxdugldq1qhw2iruxp2jdoohu|2lpdjh248;0krz0xvh0h|h0lfrq0jdphjxdugldq2", "kwws=22jdphjxdugldq1qhw2iruxp2jdoohu|2lpdjh248<0krz0vhdufk0hqfu|swhg0ydoxh0jdphjxdugldq2\r\rkwws=22jdphjxdugldq1qhw2iruxp2jdoohu|2lpdjh24970frpsduh0phwkrgv0jdphjxdugldq2", "kwws=22jdphjxdugldq1qhw2iruxp2jdoohu|2lpdjh24<40klvwru|0xvdjh0jdphjxdugldq2", "kwws=22jdphjxdugldq1qhw2iruxp2jdoohu|2lpdjh25550h{dpsoh0ri0udqjh0vhdufk0jdphjxdugldq2\r\rkwws=22jdphjxdugldq1qhw2iruxp2jdoohu|2lpdjh25590krz0wr0vhdufk0urxqghg0ydoxh0jdphjxdugldq2", "kwws=22jdphjxdugldq1qhw2iruxp2jdoohu|2lpdjh255<0krz0wr0xvh0rughuhg0jurxs0vhdufk0jdphjxdugldq2", "kwws=22jdphjxdugldq1qhw2iruxp2jdoohu|2lpdjh248<0krz0vhdufk0hqfu|swhg0ydoxh0jdphjxdugldq2", "kwws=22jdphjxdugldq1qhw2iruxp2jdoohu|2lpdjh25960h{dpsoh0ri0wkh0pdvn0vhdufk0jdphjxdugldq2", "kwws=22jdphjxdugldq1qhw2iruxp2jdoohu|2lpdjh255:0krz0wr0xvh0iloo0jdphjxdugldq2", "kwws=22jdphjxdugldq1qhw2iruxp2jdoohu|2lpdjh24<50krz0wr0vshhg0xs0vhdufk0jdphjxdugldq2", "kwws=22jdphjxdugldq1qhw2iruxp2jdoohu|2lpdjh25;60{ru0vhdufk0jxlgh0jdphjxdugldq2", "kwws=22jdphjxdugldq1qhw2iruxp2jdoohu|2lpdjh28:80;330wh{w0vwulqj0kh{0dre0vhdufk0jdphjxdugldq2", "kwws=22jdphjxdugldq1qhw2iruxp2jdoohu|2lpdjh26690rswlrq0dgg0wr0ydoxh0gr0qrw0uhsodfh0jdphjxdugldq2", "kwws=22jdphjxdugldq1qhw2iruxp2jdoohu|2lpdjh26860lpsorvlrq0qhyhu0orvh0krsh0kdfn0ohyho0klgh0iurp0wkh0jdph0jdphjxdugldq2\r\rkwws=22jdphjxdugldq1qhw2iruxp2jdoohu|2lpdjh26870lpsorvlrq0qhyhu0orvh0krsh0kdfn0fuhglwv0klgh0iurp0wkh0jdph0jdphjxdugldq2\r\rkwws=22jdphjxdugldq1qhw2iruxp2jdoohu|2lpdjh26930lpsorvlrq0qhyhu0orvh0krsh0kdfn0fuhglwv0uhvwduw0zlwkrxw0surwhfwlrq0jdphjxdugldq2\r\rkwws=22jdphjxdugldq1qhw2iruxp2jdoohu|2lpdjh26950lpsorvlrq0qhyhu0orvh0krsh0kdfn0fuhglwv0glvdeoh0surwhfwlrq0jdphjxdugldq2\r\rkwws=22jdphjxdugldq1qhw2iruxp2jdoohu|2lpdjh28680:530xvh0urrw0iurp0yluwxdo0vsdfh0iru0klgh0jdphjxdugldq0yluwxdo{srvhg0jdphjxdugldq2\r\rkwws=22jdphjxdugldq1qhw2iruxp2jdoohu|2lpdjh28;30iuhh0iluh0dyrlg0ghwhfwlrq0urrw0iurp0yluwxdo0vsdfh0yluwxdo{srvhg0jdphjxdugldq2\r\rkwws=22jdphjxdugldq1qhw2iruxp2jdoohu|2lpdjh28;40dyrlg0ghwhfwlrq0urrw0iurp0yluwxdo0vsdfh0yluwxdo{srvhg0jdphjxdugldq2\r\rkwwsv=22jdphjxdugldq1qhw2iruxp2wdjv2dss0klgh2\r\rkwwsv=22jdphjxdugldq1qhw2iruxp2jdoohu|2lpdjh28;80dyrlg0ghwhfwlrq0urrw0iurp0yluwxdo0vsdfh0pxowlsoh0dffrxqwv0jdphjxdugldq2", "kwws=22jdphjxdugldq1qhw2iruxp2jdoohu|2lpdjh26;80uhvwduw0zlwkrxw0surwhfwlrq0uhsdlu0wkh0uherrw0uxq0jdphjxdugldq0jdphjxdugldq2\r\rkwws=22jdphjxdugldq1qhw2iruxp2jdoohu|2lpdjh26;70uhvwduw0zlwkrxw0surwhfwlrq0uhsdlu0wkh0uherrw0uherrw0ghylfh0jdphjxdugldq2", "kwws=22jdphjxdugldq1qhw2iruxp2jdoohu|2lpdjh267:0krz0wr0vhdufk0ilowhu0lq0wkh0phpru|0hglwru0jdphjxdugldq2", "kwws=22jdphjxdugldq1qhw2iruxp2jdoohu|2lpdjh26770krz0wr0txlfno|0vhdufk0iru0srlqwhuv0jdphjxdugldq2", "kwws=22jdphjxdugldq1qhw2iruxp2jdoohu|2lpdjh26990xqudqgrpl}hu0jdphjxdugldq2\r\rkwws=22jdphjxdugldq1qhw2iruxp2jdoohu|2lpdjh26;40uxvvldq0vorwv0kdfn0vwruh0xqudqgrpl}hu0jdphjxdugldq2", "kwws=22jdphjxdugldq1qhw2qrurrw", "kwws=22jdphjxdugldq1qhw2iruxp2jdoohu|2lpdjh27480ilowhuv0jdphjxdugldq2", "kwws=22jdphjxdugldq1qhw2iruxp2ilohv2fdwhjru|290oxd0vfulswv2\r\rkwws=22jdphjxdugldq1qhw2khos2", "kwws=22jdphjxdugldq1qhw2iruxp2ilohv2iloh2:970xqdoljqhg0vhdufk2", "kwws=22jdphjxdugldq1qhw2iruxp2jdoohu|2lpdjh286:0:630irupxod0fdofxodwru0jdphjxdugldq2\r\rkwws=22jdphjxdugldq1qhw2iruxp2jdoohu|2lpdjh286;0jxq0zdu0vkrrwlqj0jdphv0kdfn0sulfh0irupxod0fdofxodwru0jdphjxdugldq2", "kwws=22jdphjxdugldq1qhw2iruxp2jdoohu|2lpdjh28680:530xvh0urrw0iurp0yluwxdo0vsdfh0iru0klgh0jdphjxdugldq0yluwxdo{srvhg0jdphjxdugldq2\r\rkwws=22jdphjxdugldq1qhw2iruxp2jdoohu|2lpdjh28;30iuhh0iluh0dyrlg0ghwhfwlrq0urrw0iurp0yluwxdo0vsdfh0yluwxdo{srvhg0jdphjxdugldq2\r\rkwws=22jdphjxdugldq1qhw2iruxp2jdoohu|2lpdjh28;40dyrlg0ghwhfwlrq0urrw0iurp0yluwxdo0vsdfh0yluwxdo{srvhg0jdphjxdugldq2\r\rkwwsv=22jdphjxdugldq1qhw2iruxp2wdjv2dss0klgh2\r\rkwwsv=22jdphjxdugldq1qhw2iruxp2jdoohu|2lpdjh28;80dyrlg0ghwhfwlrq0urrw0iurp0yluwxdo0vsdfh0pxowlsoh0dffrxqwv0jdphjxdugldq2", "kwws=22jdphjxdugldq1qhw2iruxp2jdoohu|2lpdjh29470il{lqj0d0vfulsw0xvlqj0dvvhpeohu0jdphjxdugldq2"};
    private static boolean flag = false;

    private WeakReference weakReference = new WeakReference(null);

    private WeakReference weakReference2 = new WeakReference(null);

    private WeakReference weakReference3 = new WeakReference(null);

    private boolean flag2 = false;

    private ToolsHelper toolsHelper = null;

    private View[] viewArray = ContainerArrays.EMPTY_VIEWS;

    public SettingsListAdapter() {
        HotPoint hotPoint = MainService.instance.hotPoint2;
        applyIconSettings(hotPoint.getLayoutAlpha(), hotPoint.getVanishingTime(), null, null, hotPoint.getSize());
        refreshItemTexts();
    }

    public static void showTempPathConfig(String text) {
        WriteHelper.getD("mConfigTempPath onClick");
        View view = TabIndicatorHoloInflater.getInflate(R.layout.temp_path_config, null);
        EditTextPath editTextPath = (EditTextPath) view.findViewById(R.id.temp_file_path);
        SharedPreferences prefs = Tools.getSharedPreferences2();
        if (text == null) {
            text = prefs.getString("temp-path", "");
        }
        editTextPath.setText(text);
        editTextPath.setDataType(4);
        editTextPath.setPathType(0);
        ((TextView) view.findViewById(R.id.temp_file_desc)).setText(DHelper.getF(R.string.path_for_temp_files) + '\n' + DHelper.getF(R.string.path_must_be));
        view.findViewById(R.id.path_selector).setTag(editTextPath);
        AlertDialog dialog = KeyboardHelper.getBuilder().setView(InternalKeyboard.inflateKeyboard2(view, false)).setPositiveButton(DHelper.getF(R.string.confirm), (DialogInterface.OnClickListener) null).setNegativeButton(DHelper.getF(R.string.cancel), (DialogInterface.OnClickListener) null).create();
        ConfigListToolsClickListener_2 confirmListener = new ConfigListToolsClickListener_2(editTextPath, dialog);
        CancelClickListener3.handleExternalStorage((Button) view.findViewById(R.id.typical_values), editTextPath);
        handleConfirm(dialog, confirmListener, editTextPath);
    }

    public static void showSuConfig() {
        if (ServiceDialogHelper.isY()) {
            View view = TabIndicatorHoloInflater.getInflate(R.layout.temp_path_config, null);
            EditTextPath editTextPath = (EditTextPath) view.findViewById(R.id.temp_file_path);
            SharedPreferences prefs = Tools.getSharedPreferences2();
            editTextPath.setText(prefs.getString("su", ""));
            editTextPath.setDataType(4);
            editTextPath.setPathType(1);
            editTextPath.setHint("su");
            ((TextView) view.findViewById(R.id.temp_file_desc)).setText(DHelper.getF(R.string.su_command));
            CheckBox checkBox = (CheckBox) view.findViewById(R.id.use_sh);
            checkBox.setChecked(prefs.getBoolean("sh", false));
            checkBox.setVisibility(0);
            view.findViewById(R.id.path_selector).setTag(editTextPath);
            AlertDialog dialog = KeyboardHelper.getBuilder().setView(InternalKeyboard.inflateKeyboard2(view, false)).setPositiveButton(DHelper.getF(R.string.confirm), (DialogInterface.OnClickListener) null).setNegativeButton(DHelper.getF(R.string.cancel), (DialogInterface.OnClickListener) null).create();
            SuConfirmClickListener confirmListener = new SuConfirmClickListener(editTextPath, checkBox, dialog);
            Button button = (Button) view.findViewById(R.id.typical_values);
            String[] suPaths = {"su", "ku.sud", "/system/bin/su", "/system/xbin/su", "/su/bin/su", "/system/xbin/bstk/su", "/sbin/su", "/magisk/.core/bin/su", "/magisk/phh/bin/su"};
            button.setOnClickListener(new CancelClickListener3(suPaths, suPaths));
            button.setTag(editTextPath);
            handleConfirm(dialog, confirmListener, editTextPath);
        }
    }

    static void showToolbarPanels() {
        String[] items = new String[MainService.NESTED_ARRAY.length * 2];
        items[0] = DHelper.getF(R.string.search) + ", " + DHelper.getF(R.string.portrait);
        items[1] = DHelper.getF(R.string.search) + ", " + DHelper.getF(R.string.landscape);
        items[2] = DHelper.getF(R.string.saved_list) + ", " + DHelper.getF(R.string.portrait);
        items[3] = DHelper.getF(R.string.saved_list) + ", " + DHelper.getF(R.string.landscape);
        items[4] = DHelper.getF(R.string.memory_editor) + ", " + DHelper.getF(R.string.portrait);
        items[5] = DHelper.getF(R.string.memory_editor) + ", " + DHelper.getF(R.string.landscape);
        KeyboardHelper.handleBuilder(KeyboardHelper.getBuilder().setItems(items, new ToolbarPanelPickListener(items)).setNegativeButton(DHelper.getF(R.string.cancel), (DialogInterface.OnClickListener) null));
    }

    public static void showLanguagePicker() {
        Tools.handleI1(R.string.loading, 0);
        LooperHelper.handleRunnable2(new ConfigListTask3_2());
    }

    /* JADX WARN: Code duplicated, block: B:20:0x009b  */
    /* JADX WARN: Code duplicated, block: B:29:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:34:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:35:0x00ce A[Catch: all -> 0x01b3, TRY_LEAVE, TryCatch #4 {all -> 0x01b3, blocks: (B:32:0x00c1, B:35:0x00ce), top: B:87:0x00c1 }] */
    /* JADX WARN: Code duplicated, block: B:44:0x00eb  */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 4 */
    static void buildLanguageList() {
/* gg-shared-throwable */ Throwable th = null;
        String localeCode;
        Locale locale;
        String signature;
        boolean isCurrentLanguage;
        long savedProgressTime;
        int savedCurrentIndex;
        String numberSample;
        MainService mainService = MainService.instance;
        if (mainService == null) {
            return;
        }
        ArrayList localeCodes = new ArrayList();
        ArrayList localeLabels = new ArrayList();
        HashMap seenSignatures = new HashMap();
        DisplayMetrics displayMetrics = new DisplayMetrics();
        mainService.windowManager.getDefaultDisplay().getMetrics(displayMetrics);
        Resources resources = MainService.context.getResources();
        Configuration configuration = resources.getConfiguration();
        AssetManager assets = resources.getAssets();
        String[] locales = ToolsHelper9.getContains();
        Arrays.sort(locales, new ConfigListReplaceComparator_2());
        String prefix = DHelper.getF(R.string.lang_code);
        long lastProgressTime = System.currentTimeMillis();
        int localeCount = locales.length;
        int toastDuration = 0;
        int processed = 0;
        int index = 0;
        int currentIndex = -1;
        while (index < localeCount) {
            String entry = locales[index];
            int nextProcessed = processed + 1;
            if (entry == null) {
                locales = locales;
            } else {
                try {
                    long now = System.currentTimeMillis();
                    if (now - lastProgressTime > 2000) {
                        try {
                            Tools.handleK1(((nextProcessed * 100) / locales.length) + "%", toastDuration);
                            lastProgressTime = now;
                            try {
                                if (entry.length() == 0) {
                                    localeCode = "en_US";
                                    try {
                                        "en_US".replace('_', '-');
                                    } catch (Throwable e) {
                                        th = e;
                                        seenSignatures = seenSignatures;
                                        locales = locales;
                                        prefix = prefix;
                                        WriteHelper.getL("Failed check locale: " + localeCode, e);
                                        index++;
                                        seenSignatures = seenSignatures;
                                        processed = nextProcessed;
                                        locales = locales;
                                        prefix = prefix;
                                        toastDuration = 0;
                                    }
                                } else {
                                    localeCode = entry;
                                }
                                try {
                                    locale = ToolsHelper9.getSplit(localeCode);
                                    locales = locales;
                                    try {
                                        signature = getLangCode(configuration, locale, assets, displayMetrics);
                                        if (seenSignatures.get(signature) != null) {
                                            isCurrentLanguage = signature.startsWith(prefix);
                                            prefix = prefix;
                                            savedProgressTime = lastProgressTime;
                                            savedCurrentIndex = currentIndex;
                                            if (isCurrentLanguage || savedCurrentIndex != -1) {
                                                currentIndex = savedCurrentIndex;
                                            } else {
                                                try {
                                                    currentIndex = localeCodes.size();
                                                } catch (Throwable e) {
                                                    th = e;
                                                    seenSignatures = seenSignatures;
                                                    currentIndex = savedCurrentIndex;
                                                    lastProgressTime = savedProgressTime;
                                                    WriteHelper.getL("Failed check locale: " + localeCode, th);
                                                    index++;
                                                    seenSignatures = seenSignatures;
                                                    processed = nextProcessed;
                                                    locales = locales;
                                                    prefix = prefix;
                                                    toastDuration = 0;
                                                }
                                            }
                                            numberSample = "";
                                            try {
                                                numberSample = String.format(locale, "\n[%,.1f | %.2e]", Double.valueOf(-1234.0d), Double.valueOf(-4.56E-78d));
                                            } catch (Throwable e) {
                                                WriteHelper.getThrowable(e);
                                            }
                                            try {
                                                seenSignatures.put(signature, localeCode);
                                                localeCodes.add(localeCode);
                                                try {
                                                    SpannableStringBuilder label = new SpannableStringBuilder();
                                                    label.append((CharSequence) locale.getDisplayName(locale));
                                                    seenSignatures = seenSignatures;
                                                    try {
                                                        label.setSpan(new ForegroundColorSpan(ToolsHelperProcessName.PROCESS_NAME_COLOR), 0, label.length(), 33);
                                                        int nameEnd = label.length();
                                                        label.append((CharSequence) " (");
                                                        label.append((CharSequence) localeCode);
                                                        label.append(')');
                                                        label.setSpan(new ForegroundColorSpan(ToolsHelperProcessName.PROCESS_PID_COLOR), nameEnd, label.length(), 33);
                                                        int codeEnd = label.length();
                                                        label.append((CharSequence) numberSample);
                                                        label.setSpan(new RelativeSizeSpan(0.6f), codeEnd, label.length(), 33);
                                                        label.setSpan(new ForegroundColorSpan(ToolsHelperProcessName.PROCESS_SIZE_COLOR), codeEnd, label.length(), 33);
                                                        localeLabels.add(label);
                                                    } catch (Throwable e) {
                                                        th = e;
                                                        try {
                                                            WriteHelper.getThrowable(th);
                                                            localeLabels.add(locale.getDisplayName(locale) + " (" + localeCode + ')' + numberSample);
                                                        } catch (Throwable e2) {
                                                            th = e2;
                                                            lastProgressTime = savedProgressTime;
                                                            WriteHelper.getL("Failed check locale: " + localeCode, th);
                                                        }
                                                    }
                                                } catch (Throwable e) {
                                                    th = e;
                                                    seenSignatures = seenSignatures;
                                                }
                                                lastProgressTime = savedProgressTime;
                                            } catch (Throwable e) {
                                                th = e;
                                                seenSignatures = seenSignatures;
                                                lastProgressTime = savedProgressTime;
                                                WriteHelper.getL("Failed check locale: " + localeCode, th);
                                                index++;
                                                seenSignatures = seenSignatures;
                                                processed = nextProcessed;
                                                locales = locales;
                                                prefix = prefix;
                                                toastDuration = 0;
                                            }
                                        }
                                    } catch (Throwable e) {
                                        th = e;
                                        prefix = prefix;
                                        WriteHelper.getL("Failed check locale: " + localeCode, th);
                                        index++;
                                        seenSignatures = seenSignatures;
                                        processed = nextProcessed;
                                        locales = locales;
                                        prefix = prefix;
                                        toastDuration = 0;
                                    }
                                } catch (Throwable e) {
                                    th = e;
                                    locales = locales;
                                }
                            } catch (Throwable e) {
                                th = e;
                                localeCode = entry;
                                WriteHelper.getL("Failed check locale: " + localeCode, th);
                                index++;
                                seenSignatures = seenSignatures;
                                processed = nextProcessed;
                                locales = locales;
                                prefix = prefix;
                                toastDuration = 0;
                            }
                        } catch (Throwable e) {
                            th = e;
                            seenSignatures = seenSignatures;
                            locales = locales;
                            prefix = prefix;
                            localeCode = entry;
                            lastProgressTime = now;
                            WriteHelper.getL("Failed check locale: " + localeCode, th);
                            index++;
                            seenSignatures = seenSignatures;
                            processed = nextProcessed;
                            locales = locales;
                            prefix = prefix;
                            toastDuration = 0;
                        }
                    } else {
                        if (entry.length() == 0) {
                            localeCode = "en_US";
                            "en_US".replace('_', '-');
                        } else {
                            localeCode = entry;
                        }
                        locale = ToolsHelper9.getSplit(localeCode);
                        locales = locales;
                        signature = getLangCode(configuration, locale, assets, displayMetrics);
                        if (seenSignatures.get(signature) != null) {
                            isCurrentLanguage = signature.startsWith(prefix);
                            prefix = prefix;
                            savedProgressTime = lastProgressTime;
                            savedCurrentIndex = currentIndex;
                            if (isCurrentLanguage) {
                                currentIndex = savedCurrentIndex;
                                numberSample = "";
                                numberSample = String.format(locale, "\n[%,.1f | %.2e]", Double.valueOf(-1234.0d), Double.valueOf(-4.56E-78d));
                                seenSignatures.put(signature, localeCode);
                                localeCodes.add(localeCode);
                                SpannableStringBuilder label = new SpannableStringBuilder();
                                label.append((CharSequence) locale.getDisplayName(locale));
                                seenSignatures = seenSignatures;
                                label.setSpan(new ForegroundColorSpan(ToolsHelperProcessName.PROCESS_NAME_COLOR), 0, label.length(), 33);
                                int nameEnd = label.length();
                                label.append((CharSequence) " (");
                                label.append((CharSequence) localeCode);
                                label.append(')');
                                label.setSpan(new ForegroundColorSpan(ToolsHelperProcessName.PROCESS_PID_COLOR), nameEnd, label.length(), 33);
                                int codeEnd = label.length();
                                label.append((CharSequence) numberSample);
                                label.setSpan(new RelativeSizeSpan(0.6f), codeEnd, label.length(), 33);
                                label.setSpan(new ForegroundColorSpan(ToolsHelperProcessName.PROCESS_SIZE_COLOR), codeEnd, label.length(), 33);
                                localeLabels.add(label);
                                lastProgressTime = savedProgressTime;
                            } else {
                                currentIndex = savedCurrentIndex;
                                numberSample = "";
                                numberSample = String.format(locale, "\n[%,.1f | %.2e]", Double.valueOf(-1234.0d), Double.valueOf(-4.56E-78d));
                                seenSignatures.put(signature, localeCode);
                                localeCodes.add(localeCode);
                                SpannableStringBuilder label = new SpannableStringBuilder();
                                label.append((CharSequence) locale.getDisplayName(locale));
                                seenSignatures = seenSignatures;
                                label.setSpan(new ForegroundColorSpan(ToolsHelperProcessName.PROCESS_NAME_COLOR), 0, label.length(), 33);
                                int nameEnd = label.length();
                                label.append((CharSequence) " (");
                                label.append((CharSequence) localeCode);
                                label.append(')');
                                label.setSpan(new ForegroundColorSpan(ToolsHelperProcessName.PROCESS_PID_COLOR), nameEnd, label.length(), 33);
                                int codeEnd = label.length();
                                label.append((CharSequence) numberSample);
                                label.setSpan(new RelativeSizeSpan(0.6f), codeEnd, label.length(), 33);
                                label.setSpan(new ForegroundColorSpan(ToolsHelperProcessName.PROCESS_SIZE_COLOR), codeEnd, label.length(), 33);
                                localeLabels.add(label);
                                lastProgressTime = savedProgressTime;
                            }
                        }
                    }
                } catch (Throwable e) {
                    th = e;
                }
                index++;
                seenSignatures = seenSignatures;
                processed = nextProcessed;
                locales = locales;
                prefix = prefix;
                toastDuration = 0;
            }
            prefix = prefix;
            index++;
            seenSignatures = seenSignatures;
            processed = nextProcessed;
            locales = locales;
            prefix = prefix;
            toastDuration = 0;
        }
        getLangCode(configuration, ToolsHelper9.getSplit(ToolsHelper9.getDefault()), assets, displayMetrics);
        ToolsHelper9.runG();
        LooperHelper.handleRunnable3(new ConfigListSelectLanguageTask_2(new IconArrayAdapter(MainService.context, localeLabels), currentIndex, localeCodes));
    }

    private static void runF() {
        if (!Config.inVirtualSpace || flag) {
            return;
        }
        int index = 0;
        while (true) {
            int[] helpItems = HELP_TOPICS;
            if (index >= helpItems.length) {
                flag = true;
                return;
            } else {
                if (helpItems[index] == 2131296620) {
                    helpItems[index] = 2131296619;
                }
                index++;
            }
        }
    }

    private static String getLangCode(Configuration configuration, Locale locale, AssetManager assetManager, DisplayMetrics displayMetrics) {
        Resources resources;
        String numberSample;
        Configuration overrideConfiguration = new Configuration(configuration);
        setConfigurationLocale(overrideConfiguration, locale);
        try {
            resources = MainService.context.createConfigurationContext(overrideConfiguration).getResources();
        } catch (Throwable e) {
            WriteHelper.getThrowable(e);
            resources = null;
        }
        if (resources == null) {
            resources = new Resources(assetManager, displayMetrics, overrideConfiguration);
        }
        try {
            numberSample = String.format(locale, "%,d;%,d;%e;%e;%e;%e;", 1234567890, -1234567890, Double.valueOf(1.23456E300d), Double.valueOf(-1.23456E300d), Double.valueOf(1.23456E-300d), Double.valueOf(-1.23456E-300d));
        } catch (Exception e) {
            WriteHelper.getThrowable(e);
            numberSample = "";
        }
        return resources.getString(R.string.lang_code) + numberSample;
    }

    public static DialogInterface.OnClickListener getHelpClickListener() {
        return new OpenHelpClickListener();
    }

    public static String takeVisitedEntriesParam() {
        SharedPreferences prefs = Tools.getSharedPreferences2();
        SharedPreferences.Editor editor = prefs.edit();
        StringBuilder params = new StringBuilder();
        long storedMc = prefs.getLong("mc", 0L);
        editor.remove("mc");
        if (storedMc != 0) {
            params.append("&mc=");
            params.append('=');
            params.append(Long.toHexString(storedMc));
        }
        editor.commit();
        return params.toString();
    }

    public static void applyLauncherIconMode(int mode) {
        int hideMode;
        if (mode == 3) {
            try {
                hideMode = Tools.getSharedPreferences2().getInt("hide-icon", 0);
            } catch (Throwable e) {
                WriteHelper.getL("Failed disable icon " + mode, e);
                return;
            }
        } else {
            hideMode = mode;
        }
        if ((hideMode == 1 && (org.vekendian.nexus.ui.activity.MainActivity.instance instanceof org.vekendian.nexus.entry.MainActivity)) || (hideMode == 2 && (org.vekendian.nexus.ui.activity.MainActivity.instance instanceof ActivityMain))) {
            if (mode != 3) {
                KeyboardHelper.handleBuilder(KeyboardHelper.getBuilder().setCustomTitle(Tools.getView2(R.string.hide_icons)).setMessage(DHelper.getF(R.string.cannot_hide_launcher_icon)).setNegativeButton(DHelper.getF(R.string.ok), (DialogInterface.OnClickListener) null));
                return;
            }
            return;
        }
        String pkg = Tools.getC0();
        PackageManager packageManager = Tools.getPackageManager2();
        ComponentName activityMainComponent = new ComponentName(pkg, ActivityMain.class.getName());
        ComponentName mainActivityComponent = new ComponentName(pkg, org.vekendian.nexus.entry.MainActivity.class.getName());
        WriteHelper.getD("hide A: " + hideMode + "; " + mainActivityComponent + ": " + packageManager.getComponentEnabledSetting(mainActivityComponent) + "; " + activityMainComponent + ": " + packageManager.getComponentEnabledSetting(activityMainComponent) + ';');
        if (mode == 3) {
            int expectedState = 10;
            int currentState = (packageManager.getComponentEnabledSetting(mainActivityComponent) == 2 ? 1 : 0) + (packageManager.getComponentEnabledSetting(activityMainComponent) == 2 ? 10 : 0);
            if (hideMode == 1) {
                expectedState = 1;
            } else if (hideMode != 2) {
                expectedState = 0;
            }
            if (currentState == expectedState) {
                return;
            }
        }
        if (hideMode != 1) {
            Tools.handlePackageName(1, mainActivityComponent, 1);
        }
        if (hideMode != 2) {
            Tools.handlePackageName(3, activityMainComponent, 1);
        }
        if (hideMode == 1) {
            Tools.handlePackageName(5, mainActivityComponent, 2);
        }
        if (hideMode == 2) {
            Tools.handlePackageName(7, activityMainComponent, 2);
        }
        if (hideMode != 1) {
            Tools.handlePackageName(9, mainActivityComponent, 1);
        }
        if (hideMode != 2) {
            Tools.handlePackageName(11, activityMainComponent, 1);
        }
        WriteHelper.getD("hide Z: " + hideMode + "; " + mainActivityComponent + ": " + packageManager.getComponentEnabledSetting(mainActivityComponent) + "; " + activityMainComponent + ": " + packageManager.getComponentEnabledSetting(activityMainComponent) + ';');
        if (mode != 3) {
            new ToolsHelper7().getPutInt("hide-icon", hideMode, 0).commit();
        }
    }

    public static boolean is64BitProcess() {
/* gg-shared-throwable */ Throwable th = null;
        boolean result = false;
        try {
            String[] abis64 = Build.SUPPORTED_64_BIT_ABIS;
            boolean has64BitAbi = abis64 != null && abis64.length > 0;
            try {
                FileInputStream auxv = new FileInputStream("/proc/self/auxv");
                byte[] buffer = new byte[4096];
                int bytesRead = auxv.read(buffer);
                auxv.close();
                if (bytesRead <= 0) {
                    return has64BitAbi;
                }
                if (bytesRead % 16 == 8) {
                    return false;
                }
                for (int i = 0; i < bytesRead; i += 16) {
                    if (buffer[i + 4] != 0 || buffer[i + 5] != 0 || buffer[i + 6] != 0 || buffer[i + 7] != 0) {
                        return false;
                    }
                }
                return true;
            } catch (Throwable e) {
                boolean fallback = has64BitAbi;
                th = e;
                result = fallback;
                WriteHelper.getS("Failed check 64 client. Used: " + result, e);
                return result;
            }
        } catch (Throwable e) {
            th = e;
            return result;
        }
    }

    public static void showRestartPrompt() {
        KeyboardHelper.handleBuilder(KeyboardHelper.getBuilder().setCustomTitle(Tools.getView2(R.string.app_name)).setMessage(DHelper.getF(R.string.exit_confirm)).setPositiveButton(DHelper.getF(R.string.restart), new ClickListenerP0(200, true)).setNegativeButton(DHelper.getF(R.string.skip), (DialogInterface.OnClickListener) null));
    }

    private static void runCommit() {
        new ToolsHelper7().getPutLong("mc", visitedEntriesMask, 0L).commit();
    }

    private void handleIcCellphoneScreenshot(TextView textView) {
        // nexus_no_stock_icons: the Nexus rows carry their own icons from
        // the layout; GameGuardian's stock compound-drawable icons are off.
        if (true) {
            return;
        }
        int iconRes;
        switch (textView.getId()) {
            case R.id.config_autopause /* 2131034151 */:
                iconRes = R.drawable.ic_pause_white_18dp;
                break;
            case R.id.config_history_limit /* 2131034168 */:
                iconRes = R.drawable.ic_history_white_24dp;
                break;
            case R.id.config_icons_size /* 2131034173 */:
                iconRes = R.drawable.ic_tooltip_edit_white_24dp;
                break;
            case R.id.config_saved_list_updates_interval /* 2131034193 */:
                iconRes = R.drawable.ic_content_save_white_24dp;
                break;
            case R.id.config_speeds /* 2131034198 */:
                iconRes = R.drawable.ic_speedometer_white_24dp;
                break;
            case R.id.config_time_jump_panel /* 2131034205 */:
                iconRes = R.drawable.ic_fast_forward_white_24dp;
                break;
            case R.id.config_unrandomizer /* 2131034208 */:
                iconRes = R.drawable.ic_dice_multiple_white_24dp;
                break;
            case R.id.config_use_small_list_items /* 2131034211 */:
                iconRes = R.drawable.ic_format_list_bulleted_white_24dp;
                break;
            case R.id.help /* 2131034277 */:
                iconRes = R.drawable.ic_help_circle_outline_white_24dp;
                break;
            case R.id.screenshot /* 2131034394 */:
                iconRes = R.drawable.ic_cellphone_screenshot_white_24dp;
                break;
            default:
                iconRes = 0;
                break;
        }
        if (iconRes != 0) {
            Tools.handleTextView(textView, Tools.getDrawable2(iconRes), Config.getIconSizeDp());
        }
    }

    public static void setConfigurationLocale(Configuration configuration, Locale locale) {
        try {
            configuration.setLocale(locale);
        } catch (Throwable e) {
            WriteHelper.getThrowable(e);
        }
        try {
            configuration.setLayoutDirection(locale);
        } catch (Throwable e) {
            WriteHelper.getThrowable(e);
        }
        try {
            configuration.locale = locale;
        } catch (Throwable e) {
            WriteHelper.getL("Failed set locale", e);
        }
    }

    private static void handleConfirm(AlertDialog alertDialog, View.OnClickListener confirmListener, EditText editText) {
        alertDialog.setButton(-1, DHelper.getF(R.string.confirm), new DialogConfirmButtonRelay(confirmListener, alertDialog));
        KeyboardHelper.handleOnShowListener(alertDialog, new ConfigListToolsShowListener_2(confirmListener));
        KeyboardHelper.applyOnEditorAction(alertDialog, editText);
    }

    public static void showHelp() {
        showHelpTopic(0);
    }

    public static void showHelpTopic(int topicRes) {
        runF();
        String[] items = new String[(HELP_TOPICS.length / 3) + 1];
        int index = 0;
        int selectedItem = 0;
        while (true) {
            int[] helpItems = HELP_TOPICS;
            if (index >= helpItems.length) {
                break;
            }
            if (index % 3 == 0) {
                int item = (index / 3) + 1;
                int titleRes = helpItems[index];
                if (topicRes == titleRes || topicRes == helpItems[index + 1]) {
                    selectedItem = item;
                }
                items[item] = DHelper.getF(titleRes);
            }
            index++;
        }
        items[0] = DHelper.getF(R.string.video_tutorials);
        ConfigListMainNewClickListener_2 listener = new ConfigListMainNewClickListener_2();
        if (selectedItem == 0) {
            KeyboardHelper.handleBuilder(KeyboardHelper.getBuilder().setItems(items, listener).setNegativeButton(DHelper.getF(R.string.cancel), (DialogInterface.OnClickListener) null));
        } else {
            listener.onClick(null, selectedItem);
        }
    }

    private void runStart() {
        new LogcatLoadThread(this, "loadLogcat").start();
    }

    public static void showScreenshotPrompt() {
        KeyboardHelper.handleBuilder(KeyboardHelper.getBuilder().setCustomTitle(Tools.getView2(R.string.screenshot)).setMessage(Tools.getConfigNumberLocale(DHelper.getF(R.string.screenshot_prompt), 8)).setNegativeButton(DHelper.getF(R.string.cancel), (DialogInterface.OnClickListener) null).setPositiveButton(DHelper.getF(R.string.ok), new ConfigListMainServiceClickListener_2()));
    }

    @Override
    public int getCount() {
        return this.viewArray.length;
    }

    @Override
    public Object getItem(int position) {
        return null;
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        View[] views = this.viewArray;
        return position >= views.length ? new View(Tools.getContext2()) : views[position];
    }

    public void showServiceConfig(boolean show) {
        if (!show) {
            if (this.viewArray.length == 0) {
                return;
            }
            ListView listView = MainService.instance.listView5;
            this.toolsHelper = Tools.getChildAt2(listView);
            this.viewArray = ContainerArrays.EMPTY_VIEWS;
            notifyDataSetChanged();
            listView.setAdapter((ListAdapter) null);
            return;
        }
        if (this.viewArray.length > 0) {
            return;
        }
        ViewGroup viewGroup = (ViewGroup) TabIndicatorHoloInflater.getInflate(R.layout.service_config, null);
        this.weakReference = new WeakReference((TextView) viewGroup.findViewById(R.id.game_section));
        this.weakReference2 = new WeakReference((TextView) viewGroup.findViewById(R.id.config_icon_text));
        this.weakReference3 = new WeakReference((ImageView) viewGroup.findViewById(R.id.config_icon_example));
        ArrayList items = new ArrayList();
        for (int i = 0; i < viewGroup.getChildCount(); i++) {
            try {
                View child = viewGroup.getChildAt(i);
                if (child.getVisibility() != 8) {
                    if (child instanceof TextView) {
                        ((TextView) child).setText(DHelper.getG(((TextView) child).getText().toString().trim()));
                        handleIcCellphoneScreenshot((TextView) child);
                    }
                    child.setLayoutParams(new AbsListView.LayoutParams(-1, -2, 0));
                    items.add(child);
                }
            } catch (ArrayIndexOutOfBoundsException unused) {
            }
        }
        Iterator it = items.iterator();
        while (it.hasNext()) {
            Tools.getParent3((View) it.next());
        }
        this.viewArray = (View[]) items.toArray(new View[items.size()]);
        notifyDataSetChanged();
        MainService mainService = MainService.instance;
        mainService.listView5.setAdapter((ListAdapter) this);
        try {
            org.vekendian.nexus.modules.NexusHost.populateSettingsValues(viewGroup);
        } catch (Throwable ignored) {
        }
        HotPoint hotPoint = mainService.hotPoint2;
        updateGameSectionTitle();
        applyIconSettings(hotPoint.getLayoutAlpha(), hotPoint.getVanishingTime(), null, null, hotPoint.getSize());
        ToolsHelper toolsHelper = this.toolsHelper;
        if (toolsHelper != null) {
            Tools.handleListView(MainService.instance.listView5, toolsHelper);
            MainService.instance.listView5.post(new ConfigListTask_2(this, toolsHelper));
        }
    }

    @Override
    public void notifyDataSetChanged() {
        if (!this.flag2) {
            this.flag2 = true;
            refreshItemTexts();
            this.flag2 = false;
        }
        super.notifyDataSetChanged();
    }

    public void updateGameSectionTitle() {
        TextView textView = (TextView) this.weakReference.get();
        if (textView == null) {
            return;
        }
        String text = DHelper.getF(R.string.game_settings);
        ToolsHelperProcessName processInfo = MainService.instance.z1_d3;
        String processName = processInfo != null ? processInfo.text2 : null;
        if (processName != null) {
            text = Tools.getO1(text) + " \"" + processName + "\":";
        }
        textView.setText(text);
    }

    @Override
    public void onItemClick(AdapterView parent, View view, int position, long id2) {
        int id;
        AlertDialog.Builder builder;
        AlertDialog.Builder messageBuilder;
        String positiveText;
        DialogInterface.OnClickListener listener;
        String negativeText;
        AlertDialog.Builder finalBuilder;
        HookTableEditor timersEditor;
        View speedsView;
        ConfigOptionWhichFilter whichFilter;
        if (view == null || (id = view.getId()) == -1) {
            return;
        }
        long itemBit = 1L << (position % 63);
        long visitedItems = visitedEntriesMask;
        if ((visitedItems & itemBit) == 0) {
            visitedEntriesMask = itemBit | visitedItems;
            runCommit();
        }
        MainService mainService = MainService.instance;
        ConfigOption option = Config.getOption(id);
        if (option != null) {
            if (id != 2131034177) {
                if (id == 2131034173) {
                    whichFilter = new ConfigList2_2(this);
                }
                option.showDialog();
                return;
            }
            whichFilter = new KeyboardOptionFilter(this);
            option.setWhichFilter(whichFilter);
            option.showDialog();
            return;
        }
        switch (id) {
            case R.id.nexus_row_permissions:
                org.vekendian.nexus.modules.NexusHost.permissions(view.getContext(), new int[]{
                        R.string.nexus_str_perm_title, R.string.nexus_str_perm_allow,
                        R.string.nexus_str_perm_ask, R.string.nexus_str_perm_allow_all,
                        R.string.nexus_str_perm_ask_all, R.string.nexus_str_perm_reset,
                        R.string.nexus_str_perm_reset_done, R.string.nexus_str_perm_close,
                        R.string.nexus_str_perm_install, R.string.nexus_str_perm_uninstall,
                        R.string.nexus_str_perm_list, R.string.nexus_str_perm_import,
                        R.string.nexus_str_perm_watch});
                break;
            case R.id.about /* 2131034113 */:
                StringBuilder about = new StringBuilder();
                about.append("__version__ ");
                float versionScale = 1;
                about.append((108.5f * versionScale) - 7.1f);
                about.append(" (");
                about.append((int) (((versionScale * 16586.3f) - 431.3f) + 0.5f));
                about.append(")\n\n__developers__\n");
                about.append(DEVS);
                about.append("\n__special_thanks__\n\tdanilo_scala,\n\tYoungBai,\n\tKorean L,\n\tiAndroHacker,\n\tMobile46,\n\treduxpl,\n\tjan.eike.kottlarz,\n\ttimo.szillat,\n\tSubZero5,\n\tZuiXan,\n\tAlex,\n\tGanjar Sukmara,\n\tdd09david,\n\tvenomx961,\n\tchatzopoulosapostolos,\n\tWanderMax,\n\tIvan Maldonado,\n\tvesper7dd,\n\tSelfDestruct68,\n\tmallachri,\n\tAzhar Dripana,\n\tIlya Kushnir,\n\twasao0807,\n\tAlex NG,\n\tjeroen.wilmink,\n\tpodluka,\n\tAnty0,\n\tkiilerman496,\n\tthex3only,\n\tmustafayasir6,\n\tHavergal Samosir Jr.,\n\timpykid,\n\t28ado1,\n\tElectroz,\n\tvincensius.august,\n\tRuan Carlos,\n\tNurMarvin,\n\tSkullboyq,\n\tYakiaaa,\n\tag2s20150609,\n\tanitamoellerga,\n\tcoolapk_ooops,\n\tpandecheng,\n\tpkjisoo32,\n\tLeam19999,\n\tminecraft172zzz,\n\tTodd Justin York,\n\tGedablo,\n\trootddos511,\n\t楊萬林,\n\tchetraclr,\n\tcub.madrax,\n\tntnhiu,\n\tbuivanxia10,\n\twl02082201,\n\tBacklift,\n\tvonxom,\n\tPeter Cuevas H,\n\talg1.66336611,\n\tHoangthinh99hp,\n\tJackH4L,\n\tspacemaker2906,\n\tva3kama3eredeti,\n\tAustin Andrews,\n\tsaqibpiash,\n\tsuuyout,\n\tsljivics,\n\tDartel,\n\tdoungvichetra2,\n\t0968688218channa,\n\tCaptainTF,\n\tdbinkv1,\n\tronaldmoura,\n\tlafrite.cassee,\n\tJazeks,\n\tNightMareNivek,\n\tprefix309,\n\tmilad19s,\n\tliato.games,\n\tCmP,\n\t1701silentspawn,\n\tgood7773good7773good7773,\n\tATAA SY,\n\tkhiemhocrot.98,\n\ta0193143,\n\tYaroslav,\n\tzam5355,\n\tlonglix,\n\tsssidiki4,\n\tGeorge,\n\t冰鍊,\n\tFloatKey.");
                builder = KeyboardHelper.getBuilder().setCustomTitle(Tools.getView2(R.string.about)).setMessage(DHelper.getG(about.toString())).setNeutralButton(DHelper.getF(R.string.copy), new CopyVersionInfoListener(this)).setPositiveButton(DHelper.getF(R.string.site), new OpenUrlClickListener(null));
                negativeText = DHelper.getF(R.string.ok);
                finalBuilder = builder.setNegativeButton(negativeText, (DialogInterface.OnClickListener) null);
                KeyboardHelper.handleBuilder(finalBuilder);
                break;
            case R.id.changelog /* 2131034148 */:
                new ConfigListThread_2(this, "changelog").start();
                break;
            case R.id.config_clear_defaults /* 2131034155 */:
                messageBuilder = KeyboardHelper.getBuilder().setMessage(DHelper.getF(R.string.reset_ignore));
                positiveText = DHelper.getF(R.string.confirm);
                listener = new ResetIgnoredConfirmListener(this);
                builder = messageBuilder.setPositiveButton(positiveText, listener);
                negativeText = DHelper.getF(R.string.cancel);
                finalBuilder = builder.setNegativeButton(negativeText, (DialogInterface.OnClickListener) null);
                KeyboardHelper.handleBuilder(finalBuilder);
                break;
            case R.id.config_clear_history /* 2131034156 */:
                messageBuilder = KeyboardHelper.getBuilder().setCustomTitle(Tools.getView2(R.string.clear_history)).setMessage(DHelper.getF(R.string.clear_history_warn));
                positiveText = DHelper.getF(R.string.ok);
                listener = new ClearHistoryConfirmListener(this);
                builder = messageBuilder.setPositiveButton(positiveText, listener);
                negativeText = DHelper.getF(R.string.cancel);
                finalBuilder = builder.setNegativeButton(negativeText, (DialogInterface.OnClickListener) null);
                KeyboardHelper.handleBuilder(finalBuilder);
                break;
            case R.id.config_disable_protection /* 2131034160 */:
                if (ServiceDialogHelper.isY()) {
                    builder = KeyboardHelper.getBuilder().setCustomTitle(Tools.getView2(R.string.disable_protection)).setMessage(DHelper.getF(R.string.warn_patch_off_prot_)).setPositiveButton(DHelper.getF(R.string.ok), new DisableProtectionConfirmListener(this, mainService));
                    negativeText = DHelper.getF(R.string.cancel);
                    finalBuilder = builder.setNegativeButton(negativeText, (DialogInterface.OnClickListener) null);
                    KeyboardHelper.handleBuilder(finalBuilder);
                }
                break;
            case R.id.config_exit /* 2131034161 */:
                builder = KeyboardHelper.getBuilder().setCustomTitle(Tools.getView2(R.string.exit)).setPositiveButton(DHelper.getF(R.string.yes), new ClickListenerP0(300));
                negativeText = DHelper.getF(R.string.no);
                finalBuilder = builder.setNegativeButton(negativeText, (DialogInterface.OnClickListener) null);
                KeyboardHelper.handleBuilder(finalBuilder);
                break;
            case R.id.config_icon /* 2131034170 */:
                View iconConfigView = TabIndicatorHoloInflater.getInflate(R.layout.service_config_icon, null);
                SeekBar transparencySeekBar = (SeekBar) iconConfigView.findViewById(R.id.transparency);
                SeekBar hideSeekBar = (SeekBar) iconConfigView.findViewById(R.id.hide);
                SeekBar sizeSeekBar = (SeekBar) iconConfigView.findViewById(R.id.size);
                TextView iconText = (TextView) iconConfigView.findViewById(R.id.config_icon_text);
                ImageView iconExample = (ImageView) iconConfigView.findViewById(R.id.config_icon_example);
                float layoutAlpha = mainService.hotPoint2.getLayoutAlpha();
                int vanishingTime = mainService.hotPoint2.getVanishingTime();
                int size = mainService.hotPoint2.getSize();
                transparencySeekBar.setProgress(10 - ((int) (10.0f * layoutAlpha)));
                hideSeekBar.setProgress(vanishingTime < 0 ? hideSeekBar.getMax() : vanishingTime);
                sizeSeekBar.setMax(12);
                sizeSeekBar.setProgress(size);
                applyIconSettings(layoutAlpha, vanishingTime, iconText, iconExample, size);
                ConfigListSeekBarChangeListener_2 seekListener = new ConfigListSeekBarChangeListener_2(this, transparencySeekBar, hideSeekBar, sizeSeekBar, iconText, iconExample);
                transparencySeekBar.setOnSeekBarChangeListener(seekListener);
                hideSeekBar.setOnSeekBarChangeListener(seekListener);
                sizeSeekBar.setOnSeekBarChangeListener(seekListener);
                finalBuilder = KeyboardHelper.getBuilder().setPositiveButton(DHelper.getF(R.string.ok), (DialogInterface.OnClickListener) null).setView(iconConfigView);
                KeyboardHelper.handleBuilder(finalBuilder);
                break;
            case R.id.config_kill_game /* 2131034178 */:
                builder = KeyboardHelper.getBuilder().setCustomTitle(Tools.getView2(R.string.kill_game)).setMessage(DHelper.getF(R.string.kill_game_info_)).setPositiveButton(DHelper.getF(R.string.yes), new KillGameConfirmListener(this, mainService));
                negativeText = DHelper.getF(R.string.no);
                finalBuilder = builder.setNegativeButton(negativeText, (DialogInterface.OnClickListener) null);
                KeyboardHelper.handleBuilder(finalBuilder);
                break;
            case R.id.config_language /* 2131034179 */:
                showLanguagePicker();
                break;
            case R.id.config_last_stats /* 2131034180 */:
                View statsView = TabIndicatorHoloInflater.getInflate(R.layout.main_new_version, null);
                ((TextView) statsView.findViewById(R.id.changelog)).setText(WriteHelper.text2);
                builder = KeyboardHelper.getBuilder().setCustomTitle(Tools.getView2(R.string.last_stats)).setView(statsView);
                negativeText = DHelper.getF(R.string.ok);
                finalBuilder = builder.setNegativeButton(negativeText, (DialogInterface.OnClickListener) null);
                KeyboardHelper.handleBuilder(finalBuilder);
                break;
            case R.id.config_path /* 2131034185 */:
                showTempPathConfig(null);
                break;
            case R.id.config_region_log /* 2131034190 */:
                CollectDataToHelper.runCollectDataTo();
                break;
            case R.id.config_reset /* 2131034191 */:
                mainService.handleR(true);
                break;
            case R.id.config_speedhack_functions /* 2131034196 */:
                timersEditor = MainService.instance.timersEditor2;
                timersEditor.showDialog();
                break;
            case R.id.config_speeds /* 2131034198 */:
                try {
                    speedsView = TabIndicatorHoloInflater.getInflate(R.layout.list_speeds_config, null);
                } catch (IndexOutOfBoundsException e) {
                    WriteHelper.getThrowable(e);
                    MainService.runBadFirmware();
                    speedsView = null;
                }
                if (speedsView != null) {
                    TextView hint = (TextView) speedsView.findViewById(R.id.hint);
                    TextView messageView = (TextView) speedsView.findViewById(R.id.message);
                    messageView.setText(DHelper.getG(messageView.getText().toString().trim()));
                    EditTextSpeeds editTextSpeeds = (EditTextSpeeds) speedsView.findViewById(R.id.speeds);
                    TextView defaultView = (TextView) speedsView.findViewById(R.id.default_);
                    defaultView.setText(Tools.getN1(R.string.default_) + ": " + ToolsHelper4.getC());
                    defaultView.setOnClickListener(new SpeedsDefaultClickListener(this, editTextSpeeds));
                    editTextSpeeds.setText(MainService.instance.toolsHelper4.getB());
                    editTextSpeeds.setDataType(16);
                    editTextSpeeds.setOnChangedListener(new ConfigListSpeedInfo(this, editTextSpeeds, hint));
                    KeyboardHelper.handleBuilder3(KeyboardHelper.getBuilder().setView(InternalKeyboard.getView2(speedsView)).setPositiveButton(DHelper.getF(R.string.confirm), new SpeedsSaveClickListener(this, editTextSpeeds)).setNegativeButton(DHelper.getF(R.string.cancel), (DialogInterface.OnClickListener) null), editTextSpeeds);
                }
                break;
            case R.id.config_su /* 2131034200 */:
                showSuConfig();
                break;
            case R.id.config_toolbar_buttons /* 2131034206 */:
                showToolbarPanels();
                break;
            case R.id.config_unrandomizer /* 2131034208 */:
                timersEditor = MainService.instance.timersEditor3;
                timersEditor.showDialog();
                break;
            case R.id.donate /* 2131034228 */:
                new OpenUrlClickListener("kwws=22jdphjxdugldq1qhw2iruxp2wrslf25<;940grqdwh2").onClick(null, 0);
                break;
            case R.id.help /* 2131034277 */:
                showHelp();
                break;
            case R.id.hide_icons /* 2131034284 */:
                CharSequence[] items = {DHelper.getF(R.string.nothing) + " (" + DHelper.getF(R.string.default_mark) + ')', DHelper.getF(R.string.app_short_name_sw), DHelper.getF(R.string.app_short_name_hw)};
                AlertDialog dialog = KeyboardHelper.getBuilder().setCustomTitle(Tools.getView2(R.string.hide_icons)).setItems(items, new HideIconsModeListener(this)).create();
                ListView listView = dialog.getListView();
                if (listView != null) {
                    Tools.handleOnHierarchyChange2(listView, items, new Drawable[]{null, Tools.getDrawable2(R.mipmap.ic_sw_48dp), Tools.getDrawable2(R.mipmap.ic_hw_48dp)}, 48, 0);
                }
                KeyboardHelper.getAlertDialog(dialog);
                break;
            case R.id.screenshot /* 2131034394 */:
                showScreenshotPrompt();
                break;
            case R.id.show_logcat /* 2131034403 */:
                runStart();
                break;
            default:
                WriteHelper.getP("Unknown id in config: " + id);
                break;
        }
    }

    void applyIconSettings(float alpha, int vanishingTime, TextView textView, ImageView imageView, int size) {
        String text;
        MainService mainService = MainService.instance;
        try {
            text = Tools.getConfigNumberLocale(DHelper.getF(R.string.config_icon_text), Integer.valueOf(100 - ((int) (100.0f * alpha))), vanishingTime < 0 ? DHelper.getF(R.string.icon_hide_never) : Tools.getConfigNumberLocale(DHelper.getF(R.string.icon_hide_after), Integer.valueOf(vanishingTime)));
        } catch (Throwable e) {
            WriteHelper.getL("Fail setup string for icon config", e);
            text = "fail";
        }
        TextView iconTextView = (TextView) this.weakReference2.get();
        if (iconTextView != null) {
            iconTextView.setText(text);
        }
        if (textView != null) {
            textView.setText(text);
        }
        mainService.hotPoint2.setSize(size);
        int sizePx = mainService.hotPoint2.getSizePx();
        TimeJumpPanel timeJumpPanel = mainService.timeJumpPanel2;
        if (timeJumpPanel != null) {
            timeJumpPanel.setMinSize(sizePx);
        }
        ImageView iconExampleView = (ImageView) this.weakReference3.get();
        if (iconExampleView != null) {
            Tools.handleImageView(iconExampleView, alpha * 255.0f);
            Config.setSquareSize(iconExampleView, sizePx);
        }
        if (imageView != null) {
            Tools.handleImageView(imageView, 255.0f * alpha);
            Config.setSquareSize(imageView, sizePx);
        }
        mainService.hotPoint2.setLayoutAlpha(alpha);
        mainService.hotPoint2.setVanishingTime(vanishingTime);
        mainService.handleListAdapter(mainService.listView5.getAdapter());
    }

    public void refreshItemTexts() {
        for (View view : this.viewArray) {
            if (view instanceof TextView) {
                TextView textView = (TextView) view;
                int id = view.getId();
                ConfigOption option = Config.getOption(id);
                boolean highlight = id == 2131034196 || id == 2131034208;
                if (option != null) {
                    textView.setText(option.toString());
                    highlight = option.flag2;
                }
                if (highlight) {
                    textView.setBackgroundColor(org.vekendian.nexus.modules.NexusHost.rowHighlightColor(textView.getContext()));
                }
            }
        }
    }

    /** Icons size option filter: offers a restart when the size changes. */
    static class ConfigList2_2 implements ConfigOptionWhichFilter {

        final SettingsListAdapter configListAdapter3;

        ConfigList2_2(SettingsListAdapter configListAdapter) {
            this.configListAdapter3 = configListAdapter;
        }

        @Override
        public int filterWhich(DialogInterface dialogInterface, int which) {
            if (which != Config.iconsSize) {
                SettingsListAdapter.showRestartPrompt();
            }
            return which;
        }
    }

    /** Routes the dialog positive button to a View.OnClickListener so the dialog can stay open on validation errors. */
    static class DialogConfirmButtonRelay implements DialogInterface.OnClickListener {

        final View.OnClickListener view$OnClickListener2;

        final AlertDialog alertDialog2;

        DialogConfirmButtonRelay(View.OnClickListener confirmListener, AlertDialog alertDialog) {
            this.view$OnClickListener2 = confirmListener;
            this.alertDialog2 = alertDialog;
        }

        @Override
        public void onClick(DialogInterface dialog, int which) {
            this.view$OnClickListener2.onClick(this.alertDialog2.getButton(-1));
        }
    }

    /** Confirms "reset ignored hints": clears the ignore mask. */
    static class ResetIgnoredConfirmListener implements DialogInterface.OnClickListener {

        final SettingsListAdapter configListAdapter2;

        ResetIgnoredConfirmListener(SettingsListAdapter configListAdapter) {
            this.configListAdapter2 = configListAdapter;
        }

        @Override
        public void onClick(DialogInterface dialog, int which) {
            Config.ignoredPromptsMask = 0L;
            Config.save();
        }
    }

    /** Restores the default speedhack speeds in the speeds editor. */
    static class SpeedsDefaultClickListener implements View.OnClickListener {

        final EditTextSpeeds editTextSpeeds2;

        final SettingsListAdapter configListAdapter2;

        SpeedsDefaultClickListener(SettingsListAdapter configListAdapter, EditTextSpeeds editTextSpeeds) {
            this.configListAdapter2 = configListAdapter;
            this.editTextSpeeds2 = editTextSpeeds;
        }

        @Override
        public void onClick(View v) {
            this.editTextSpeeds2.setText(ToolsHelper4.getC());
        }
    }

    /** Saves the speedhack speeds list entered in the speeds editor. */
    static class SpeedsSaveClickListener implements DialogInterface.OnClickListener {

        final EditTextSpeeds editTextSpeeds2;

        final SettingsListAdapter configListAdapter2;

        SpeedsSaveClickListener(SettingsListAdapter configListAdapter, EditTextSpeeds editTextSpeeds) {
            this.configListAdapter2 = configListAdapter;
            this.editTextSpeeds2 = editTextSpeeds;
        }

        @Override
        public void onClick(DialogInterface dialog, int which) {
            String speeds = this.editTextSpeeds2.getText().toString().trim();
            ClickEditHelper.handleB(speeds, 16);
            MainService.instance.toolsHelper4.handleG(speeds);
        }
    }

    /** Applies the selected "hide launcher icons" mode. */
    static class HideIconsModeListener implements DialogInterface.OnClickListener {

        final SettingsListAdapter configListAdapter2;

        HideIconsModeListener(SettingsListAdapter configListAdapter) {
            this.configListAdapter2 = configListAdapter;
        }

        @Override
        public void onClick(DialogInterface dialog, int which) {
            SettingsListAdapter.applyLauncherIconMode(which);
        }
    }

    /** Confirms "disable protection" and runs it in the daemon. */
    static class DisableProtectionConfirmListener implements DialogInterface.OnClickListener {

        final MainService mainService2;

        final SettingsListAdapter configListAdapter2;

        DisableProtectionConfirmListener(SettingsListAdapter configListAdapter, MainService mainService) {
            this.configListAdapter2 = configListAdapter;
            this.mainService2 = mainService;
        }

        @Override
        public void onClick(DialogInterface dialog, int which) {
            this.mainService2.exitHelper.runS();
        }
    }

    /** Confirms "clear history". */
    static class ClearHistoryConfirmListener implements DialogInterface.OnClickListener {

        final SettingsListAdapter configListAdapter2;

        ClearHistoryConfirmListener(SettingsListAdapter configListAdapter) {
            this.configListAdapter2 = configListAdapter;
        }

        @Override
        public void onClick(DialogInterface dialog, int which) {
            ClickEditHelper.runClear();
        }
    }

    /** Opens the help topics list. */
    static class OpenHelpClickListener implements DialogInterface.OnClickListener {
        OpenHelpClickListener() {
        }

        @Override
        public void onClick(DialogInterface dialog, int which) {
            SettingsListAdapter.showHelp();
        }
    }

    /** Confirms "kill game". */
    static class KillGameConfirmListener implements DialogInterface.OnClickListener {

        final MainService mainService2;

        final SettingsListAdapter configListAdapter2;

        KillGameConfirmListener(SettingsListAdapter configListAdapter, MainService mainService) {
            this.configListAdapter2 = configListAdapter;
            this.mainService2 = mainService;
        }

        @Override
        public void onClick(DialogInterface dialog, int which) {
            this.mainService2.isWrite2();
        }
    }

    /** Copies the version/device info line from the About dialog. */
    static class CopyVersionInfoListener implements DialogInterface.OnClickListener {

        final SettingsListAdapter configListAdapter2;

        CopyVersionInfoListener(SettingsListAdapter configListAdapter) {
            this.configListAdapter2 = configListAdapter;
        }

        @Override
        public void onClick(DialogInterface dialog, int which) {
            StringBuilder info = new StringBuilder();
            info.append("GG: ");
            float versionScale = 1;
            info.append((113.9f * versionScale) - 12.5f);
            info.append(" (");
            info.append((int) (((versionScale * 16694.6f) - 539.6f) + 0.5f));
            info.append("); Android: ");
            info.append(Build.VERSION.RELEASE);
            info.append(" (");
            info.append(Build.VERSION.SDK_INT);
            info.append(") [");
            info.append(ServiceDialogHelper.getX2());
            info.append(']');
            Tools.handleA(info.toString(), false);
        }
    }

    /** Thread that loads logcat and shows it to the user. */
    static class LogcatLoadThread extends DaemonThread {

        final SettingsListAdapter configListAdapter3;

        LogcatLoadThread(SettingsListAdapter configListAdapter, String threadName) {
            super(threadName);
            this.configListAdapter3 = configListAdapter;
        }

        @Override
        public void run() {
            Tools.handleK1("Logcat: " + DHelper.getF(R.string.loading), 0);
            Tools.handleH(new GregorianCalendar().getTime().toString() + '\n' + CollectDataToHelper.getF(true), 3);
        }
    }

    static class ConfigListMainNewClickListener_2 implements DialogInterface.OnClickListener {
        ConfigListMainNewClickListener_2() {
        }

        @Override
        public void onClick(DialogInterface dialog, int which) {
            if (which == 0) {
                new OpenUrlClickListener("kwws=22jdphjxdugldq1qhw2iruxp2jdoohu|2fdwhjru|250ylghr0wxwruldov2").onClick(dialog, which);
                return;
            }
            StringBuilder message = new StringBuilder();
            int[] helpItems = SettingsListAdapter.HELP_TOPICS;
            int itemOffset = (which - 1) * 3;
            message.append(DHelper.getF(helpItems[itemOffset]));
            message.append(":\n");
            message.append(DHelper.getF(helpItems[itemOffset + 1]));
            String text = message.toString();
            int videoIndex = helpItems[itemOffset + 2];
            if (videoIndex >= 0) {
                String textWithVideo = text.trim() + "\n\n";
                if (textWithVideo.charAt(textWithVideo.length() - 3) != ':') {
                    textWithVideo = textWithVideo + DHelper.getF(R.string.video) + ":\n";
                }
                text = textWithVideo + Tools.removeNewLinesChars(SettingsListAdapter.HELP_VIDEO_URLS[videoIndex]);
            }
            if (helpItems[itemOffset] == 2131296613) {
                text = text.replace(DHelper.getF(R.string.s), DHelper.getF(R.string.app_name)) + "\nhttps://productforums.google.com/forum/#!topic/translate/1Pywh5vI1kE\n\n" + Tools.getN1(R.string.without_float) + ":\n" + Tools.removeNewLinesChars("kwwsv=22jdphjxdugldq1qhw2iruxp2jdoohu|2lpdjh25730krz0wr0xvh0jdphjxdugldq0zlwkrxw0iordw0zlqgrz0jdphjxdugldq2");
            }
            View view = TabIndicatorHoloInflater.getInflate(R.layout.main_new_version, null);
            TextView textView = (TextView) view.findViewById(R.id.changelog);
            Tools.handleTextView2(textView, text);
            Tools.getPointerExecutable(textView.getText());
            AlertDialog.Builder builder = KeyboardHelper.getBuilder().setView(view).setNegativeButton(DHelper.getF(R.string.ok), SettingsListAdapter.getHelpClickListener());
            if (helpItems[itemOffset] == 2131297106) {
                builder.setPositiveButton(R.string.more, new OpenUrlClickListener("kwws=22jdphjxdugldq1qhw2iruxp2wrslf24<7540yluwxdo0vsdfhv0wr0uxq0jdphjxdugldq0zlwkrxw0urrw2"));
            }
            KeyboardHelper.handleBuilder(builder);
            if (Config.inVirtualSpace && helpItems[itemOffset] == 2131296621) {
                byte detectedArch = 2;
                try {
                    if ((Tools.getRethrow(Config.vSpaceHostPackage).flags & 2) == 0) {
                        KeyboardHelper.handleBuilder(KeyboardHelper.getBuilder().setMessage(Tools.getConfigNumberLocale(DHelper.getF(R.string.not_optimized2), Config.vSpaceHostLabel, Config.vSpaceHostLabel)).setNeutralButton(DHelper.getF(R.string.fix_it), new OpenUrlClickListener("kwws=22jdphjxdugldq1qhw2iruxp2wrslf24<7540yluwxdo0vsdfhv0wr0uxq0jdphjxdugldq0zlwkrxw0urrw2")).setNegativeButton(DHelper.getF(R.string.ok), (DialogInterface.OnClickListener) null));
                    }
                } catch (Throwable e) {
                    WriteHelper.getS("Failed check vSpace: " + Config.vSpaceHostPackage, e);
                }
                byte vSpaceArch = Config.byteValue;
                if (vSpaceArch == 0) {
                    if (SettingsListAdapter.is64BitProcess() && Config.vSpaceHostPackage.contains("64")) {
                        detectedArch = 1;
                    }
                    Config.byteValue = detectedArch;
                    vSpaceArch = detectedArch;
                }
                if (vSpaceArch == 1) {
                    try {
                        KeyboardHelper.handleBuilder(KeyboardHelper.getBuilder().setMessage(DHelper.getF(R.string.vspace64)).setNegativeButton(DHelper.getF(R.string.ok), (DialogInterface.OnClickListener) null));
                    } catch (Throwable e) {
                        WriteHelper.getS("Failed check vSpace: " + Config.vSpaceHostPackage, e);
                    }
                }
            }
        }
    }

    static class ConfigListReplaceComparator_2 implements Comparator<String> {
        ConfigListReplaceComparator_2() {
        }

        @Override
        public int compare(String o1, String o2) {
            return (o1 + "_zzz").replace('-', '_').compareTo((o2 + "_zzz").replace('-', '_'));
        }
    }

    static class ConfigListSeekBarChangeListener_2 implements SeekBar.OnSeekBarChangeListener {

        final SeekBar seekBar4;

        final SeekBar seekBar22;

        final SeekBar seekBar32;

        final TextView textView2;

        final ImageView imageView2;

        final SettingsListAdapter configListAdapter2;

        ConfigListSeekBarChangeListener_2(SettingsListAdapter configListAdapter, SeekBar seekBar, SeekBar seekBar2, SeekBar seekBar3, TextView textView, ImageView imageView) {
            this.configListAdapter2 = configListAdapter;
            this.seekBar4 = seekBar;
            this.seekBar22 = seekBar2;
            this.seekBar32 = seekBar3;
            this.textView2 = textView;
            this.imageView2 = imageView;
        }

        @Override
        public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
            this.configListAdapter2.applyIconSettings((10 - this.seekBar4.getProgress()) / 10.0f, this.seekBar22.getMax() == this.seekBar22.getProgress() ? -1 : this.seekBar22.getProgress(), this.textView2, this.imageView2, this.seekBar32.getProgress());
        }

        @Override
        public void onStartTrackingTouch(SeekBar seekBar) {
        }

        @Override
        public void onStopTrackingTouch(SeekBar seekBar) {
        }
    }

    static class ConfigListTask_2 implements Runnable {

        final ToolsHelper tools$a02;

        final SettingsListAdapter configListAdapter2;

        ConfigListTask_2(SettingsListAdapter configListAdapter, ToolsHelper scrollPosition) {
            this.configListAdapter2 = configListAdapter;
            this.tools$a02 = scrollPosition;
        }

        @Override
        public void run() {
            Tools.handleListView(MainService.instance.listView5, this.tools$a02);
        }
    }

    static class ConfigListTask3_2 implements Runnable {
        ConfigListTask3_2() {
        }

        @Override
        public void run() {
            SettingsListAdapter.buildLanguageList();
        }
    }

    static class ConfigListToolsClickListener_2 implements View.OnClickListener {

        final EditTextPath editTextPath2;

        final AlertDialog alertDialog2;

        ConfigListToolsClickListener_2(EditTextPath editTextPath, AlertDialog alertDialog) {
            this.editTextPath2 = editTextPath;
            this.alertDialog2 = alertDialog;
        }

        @Override
        public void onClick(View v) {
            String path = Tools.getCharAt2(this.editTextPath2.getText().toString().trim());
            if (path.length() > 0) {
                if (!Tools.isError2(path)) {
                    return;
                } else {
                    ClickEditHelper.handleB(path, 4);
                }
            }
            WriteHelper.getD("save path: " + path);
            new ToolsHelper7().getPutString("temp-path", path, "").commit();
            MainService mainService = MainService.instance;
            mainService.exitHelper.handleB0(mainService.getCharAt());
            mainService.handleQ(true);
            Tools.handleClass(this.alertDialog2);
        }
    }

    static class ConfigListToolsShowListener_2 implements DialogInterface.OnShowListener {

        final View.OnClickListener view$OnClickListener2;

        ConfigListToolsShowListener_2(View.OnClickListener confirmListener) {
            this.view$OnClickListener2 = confirmListener;
        }

        @Override
        public void onShow(DialogInterface dialog) {
            Tools.isButton(dialog, -1, null, this.view$OnClickListener2);
        }
    }

    /** Toolbar-buttons picker: opens the button multi-choice dialog for the chosen panel/orientation. */
    static class ToolbarPanelPickListener implements DialogInterface.OnClickListener {

        final String[] strArr2;

        ToolbarPanelPickListener(String[] panelNames) {
            this.strArr2 = panelNames;
        }

        @Override
        public void onClick(DialogInterface dialog, int which) {
            ToolsClickListener[] buttons = MainService.NESTED_ARRAY[which / 2];
            int length = buttons.length;
            CharSequence[] names = new CharSequence[length];
            Drawable[] icons = new Drawable[buttons.length];
            boolean[] checkedItems = new boolean[length];
            long buttonMask = Config.TOOLBAR_BUTTONS[which];
            for (int i = 0; i < length; i++) {
                names[i] = buttons[i].toString();
                checkedItems[i] = ((1L << i) & buttonMask) != 0;
                icons[i] = buttons[i].getDrawable2();
            }
            ToolbarButtonsDialogListener listener = new ToolbarButtonsDialogListener(this, checkedItems, which);
            AlertDialog buttonsDialog = KeyboardHelper.getBuilder2(Tools.getContext3()).setCustomTitle(Tools.getView3(this.strArr2[which])).setMultiChoiceItems(names, checkedItems, new ConfigListMultiChoiceClickListener_2(this, checkedItems)).setPositiveButton(DHelper.getF(R.string.save), listener).setNeutralButton(DHelper.getF(R.string.reset_button), listener).setNegativeButton(DHelper.getF(R.string.cancel), listener).create();
            ListView listView = buttonsDialog.getListView();
            if (listView != null) {
                Tools.handleOnHierarchyChange2(listView, names, icons, Config.getIconSizeDp(), R.style.SmallText);
            }
            KeyboardHelper.getAlertDialog(buttonsDialog);
        }

        /** Save/reset/cancel buttons of the toolbar-buttons dialog. */
        static class ToolbarButtonsDialogListener implements DialogInterface.OnClickListener {

            final boolean[] zArr2;

            final int intValue;

            final ToolbarPanelPickListener configListAdapter$g2;

            ToolbarButtonsDialogListener(ToolbarPanelPickListener panelListener, boolean[] checkedItems, int panelIndex) {
                this.configListAdapter$g2 = panelListener;
                this.zArr2 = checkedItems;
                this.intValue = panelIndex;
            }

            @Override
            public void onClick(DialogInterface dialog, int which) {
                if (which == -1 || which == -3) {
                    long buttonMask = -1;
                    if (which == -1) {
                        boolean[] checkedItems = this.zArr2;
                        for (int index = 0; index < checkedItems.length; index++) {
                            buttonMask = checkedItems[index] ? buttonMask | ((long) (1 << index)) : buttonMask & ((long) (~(1 << index)));
                        }
                    }
                    // Keep at least one button visible.
                    if ((((long) ((1 << this.zArr2.length) - 1)) & buttonMask) == 0) {
                        buttonMask |= 1;
                    }
                    Config.TOOLBAR_BUTTONS[this.intValue] = buttonMask;
                    Config.save();
                }
                SettingsListAdapter.showToolbarPanels();
            }
        }

        static class ConfigListMultiChoiceClickListener_2 implements DialogInterface.OnMultiChoiceClickListener {

            final boolean[] zArr2;

            final ToolbarPanelPickListener configListAdapter$g2;

            ConfigListMultiChoiceClickListener_2(ToolbarPanelPickListener panelListener, boolean[] checkedItems) {
                this.configListAdapter$g2 = panelListener;
                this.zArr2 = checkedItems;
            }

            @Override
            public void onClick(DialogInterface dialog, int which, boolean isChecked) {
                this.zArr2[which] = isChecked;
            }
        }

    }

    static class ConfigListMainServiceClickListener_2 implements DialogInterface.OnClickListener {
        ConfigListMainServiceClickListener_2() {
        }

        @Override
        public void onClick(DialogInterface dialog, int which) {
            MainService mainService = MainService.instance;
            try {
                mainService.runT2();
                LooperHelper.getHandler4().postDelayed(new ConfigListMainServiceTask_2(this), 8000L);
                mainService.handleAddSuppressed(true);
                mainService.hotPoint2.runE();
                LooperHelper.getHandler4().postDelayed(new ConfigListMainServiceTask2_2(this), 300L);
            } catch (Throwable e) {
                WriteHelper.getL("Failed take screenshot", e);
                try {
                    mainService.hotPoint2.runM();
                } catch (Throwable e2) {
                    WriteHelper.getL("Failed restore after take screenshot", e2);
                }
            }
        }

        static class ConfigListMainServiceTask_2 implements Runnable {

            final ConfigListMainServiceClickListener_2 configListAdapter$f2;

            ConfigListMainServiceTask_2(ConfigListMainServiceClickListener_2 screenshotListener) {
                this.configListAdapter$f2 = screenshotListener;
            }

            @Override
            public void run() {
                try {
                    MainService mainService = MainService.instance;
                    mainService.runT2();
                    mainService.hotPoint2.runM();
                    mainService.handleAddSuppressed(false);
                } catch (Throwable e) {
                    WriteHelper.getL("Failed restore after take screenshot", e);
                }
            }
        }

        static class ConfigListMainServiceTask2_2 implements Runnable {

            final ConfigListMainServiceClickListener_2 configListAdapter$f2;

            ConfigListMainServiceTask2_2(ConfigListMainServiceClickListener_2 screenshotListener) {
                this.configListAdapter$f2 = screenshotListener;
            }

            @Override
            public void run() {
                MainService.instance.exitHelper.runT0();
            }
        }

    }

    static class ConfigListSelectLanguageTask_2 implements Runnable {

        final ListAdapter listAdapter2;

        final int intValue;

        final List list2;

        ConfigListSelectLanguageTask_2(ListAdapter listAdapter, int selectedIndex, List localeNames) {
            this.listAdapter2 = listAdapter;
            this.intValue = selectedIndex;
            this.list2 = localeNames;
        }

        @Override
        public void run() {
            KeyboardHelper.handleBuilder(KeyboardHelper.getBuilder2(Tools.getContext3()).setCustomTitle(Tools.getView2(R.string.select_language)).setSingleChoiceItems(this.listAdapter2, this.intValue, new LanguagePickListener(this)));
        }

        /** Applies the language picked in the language dialog. */
        static class LanguagePickListener implements DialogInterface.OnClickListener {

            final ConfigListSelectLanguageTask_2 configListAdapter$r2;

            LanguagePickListener(ConfigListSelectLanguageTask_2 languageTask) {
                this.configListAdapter$r2 = languageTask;
            }

            @Override
            public void onClick(DialogInterface dialog, int which) {
                try {
                    ToolsHelper9.handleCommit((String) this.configListAdapter$r2.list2.get(which));
                    SettingsListAdapter.showRestartPrompt();
                } catch (IndexOutOfBoundsException e) {
                    WriteHelper.getL("Failed get locale for index: " + which, e);
                }
                Tools.handleClass(dialog);
            }
        }

    }

    static class ConfigListThread_2 extends DaemonThread {

        final SettingsListAdapter configListAdapter2;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        ConfigListThread_2(SettingsListAdapter configListAdapter, String threadName) {
            super(threadName);
            this.configListAdapter2 = configListAdapter;
        }

        @Override
        public void run() {
            StringBuilder changeLog = new StringBuilder();
            try {
                BufferedReader reader = new BufferedReader(new InputStreamReader(new URL(Tools.removeNewLinesChars("kwws=22jdphjxdugldq1qhw2yhuvlrq1w{w")).openStream()));
                while (true) {
                    String line = reader.readLine();
                    if (line == null) {
                        break;
                    }
                    changeLog.append(line);
                    changeLog.append('\n');
                }
                reader.close();
            } catch (Throwable e) {
                WriteHelper.getL("Load changelog", e);
                changeLog.append(e.toString());
            }
            LooperHelper.handleRunnable3(new ShowChangeLogTask(this, changeLog));
        }

        /** UI-thread task showing the change log dialog. */
        static class ShowChangeLogTask implements Runnable {

            final StringBuilder stringBuilder;

            final ConfigListThread_2 configListAdapter$a2;

            ShowChangeLogTask(ConfigListThread_2 changeLogThread, StringBuilder changeLog) {
                this.configListAdapter$a2 = changeLogThread;
                this.stringBuilder = changeLog;
            }

            @Override
            public void run() {
                Tools.getFindViewBy(KeyboardHelper.getAlertDialog(KeyboardHelper.getBuilder().setCustomTitle(Tools.getView2(R.string.change_log)).setMessage(this.stringBuilder.toString()).setNegativeButton(DHelper.getF(R.string.ok), (DialogInterface.OnClickListener) null).create()));
            }
        }

    }

    /** Confirm button of the su command dialog: verifies and saves the su path and "use sh" flag. */
    static class SuConfirmClickListener implements View.OnClickListener {

        final EditTextPath suPathEdit;

        final CheckBox useShCheckBox;

        final AlertDialog alertDialog2;

        SuConfirmClickListener(EditTextPath editTextPath, CheckBox checkBox, AlertDialog alertDialog) {
            this.suPathEdit = editTextPath;
            this.useShCheckBox = checkBox;
            this.alertDialog2 = alertDialog;
        }

        void showSuCheckError(String error) {
            LooperHelper.handleRunnable3(new ConfigListTask2_2(this));
            Tools.handleH(error + "\n\n" + GgNoopHelper.text, 0);
        }

        void hideDialogWhileChecking() {
            LooperHelper.handleRunnable3(new ConfigListMainServiceTask3_2(this));
        }

        void saveSuSettings(String suPath, boolean useSh) {
            WriteHelper.getD("su path: " + suPath + "; sh: " + useSh);
            new ToolsHelper7().getPutString("su", suPath, "").getPutBoolean("sh", useSh, false).commit();
            if (suPath.length() != 0) {
                ClickEditHelper.handleB(suPath, 4);
            }
            Tools.handleClass(this.alertDialog2);
            SettingsListAdapter.showRestartPrompt();
        }

        @Override
        public void onClick(View v) {
            String suPath = this.suPathEdit.getText().toString().trim();
            if (suPath.length() <= 0) {
                saveSuSettings(suPath, this.useShCheckBox.isChecked());
                return;
            }
            new LastRunThread(new SuCheckTask(this, suPath), "CheckSu: " + suPath).start();
        }

        static class ConfigListMainServiceTask3_2 implements Runnable {

            final SuConfirmClickListener configListAdapter$o2;

            ConfigListMainServiceTask3_2(SuConfirmClickListener suConfirmListener) {
                this.configListAdapter$o2 = suConfirmListener;
            }

            @Override
            public void run() {
                if (MainService.instance != null) {
                    MainService.instance.runT2();
                }
                this.configListAdapter$o2.alertDialog2.hide();
            }
        }

        static class ConfigListTask2_2 implements Runnable {

            final SuConfirmClickListener configListAdapter$o2;

            ConfigListTask2_2(SuConfirmClickListener suConfirmListener) {
                this.configListAdapter$o2 = suConfirmListener;
            }

            @Override
            public void run() {
                this.configListAdapter$o2.alertDialog2.show();
            }
        }

        /** Background check that the entered su command really yields uid=0. */
        static class SuCheckTask implements Runnable {

            final String text;

            final SuConfirmClickListener configListAdapter$o2;

            SuCheckTask(SuConfirmClickListener suConfirmListener, String command) {
                this.configListAdapter$o2 = suConfirmListener;
                this.text = command;
            }

            @Override
            public void run() {
                this.configListAdapter$o2.hideDialogWhileChecking();
                try {
                    GgNoopHelper2 result = GgNoopHelper.getRethrow(this.text);
                    if (result.text.contains("uid=0")) {
                        LooperHelper.handleRunnable3(new SaveVerifiedSuTask(this));
                    } else {
                        this.configListAdapter$o2.showSuCheckError(result.text);
                    }
                } catch (Throwable e) {
                    this.configListAdapter$o2.showSuCheckError(e.getMessage());
                }
                GgNoopHelper.text = "";
            }

            /** UI-thread task saving the su command after it was verified to give root. */
            static class SaveVerifiedSuTask implements Runnable {

                final SuCheckTask configListAdapter$o$a2;

                SaveVerifiedSuTask(SuCheckTask suCheckTask) {
                    this.configListAdapter$o$a2 = suCheckTask;
                }

                @Override
                public void run() {
                    SuCheckTask suCheckTask = this.configListAdapter$o$a2;
                    SuConfirmClickListener suConfirmListener = suCheckTask.configListAdapter$o2;
                    suConfirmListener.saveSuSettings(suCheckTask.text, suConfirmListener.useShCheckBox.isChecked());
                }
            }

        }

    }

}
