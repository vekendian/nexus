package org.vekendian.nexus.core;

import android.app.ActivityManager;
import android.content.pm.PackageManager;

import org.vekendian.nexus.R;

import java.util.List;
import android.content.DialogInterface;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;

import org.vekendian.nexus.config.Config;
import org.vekendian.nexus.config.SettingsListAdapter;
import org.vekendian.nexus.service.MainService;
import org.vekendian.nexus.ui.base.TabIndicatorHoloInflater;
import org.vekendian.nexus.util.Tools;
import org.vekendian.nexus.util.ToolsHelper17;
import org.vekendian.nexus.util.ToolsHelper18;
import org.vekendian.nexus.util.ToolsHelperProcessName;


/** Selects the target process: requests the process list from the daemon and picks one or shows the chooser. */
public class HelpGameNotHelper {

    private ToolsHelperProcessName selectedProcess;

    volatile boolean flag = false;

    volatile Runnable runnable2 = null;

    private volatile boolean collecting = false;

    private boolean showChooser = false;

    private String wantedPackage = null;

    public HelpGameNotHelper(ActivityManager activityManager, PackageManager packageManager) {
        new ToolsHelper17(activityManager, packageManager);
    }

    private static void requestProcessList() {
        LooperHelper.getHandler4().post(new HelpGameMainServiceTask_2());
    }

    /** Returns true when a process is already selected; otherwise starts the selection and runs {@code onSelected} once picked. */
    public boolean isA(boolean refresh, Runnable onSelected) {
        this.runnable2 = null;
        if (this.flag) {
            if (refresh) {
                handleB(false);
            }
            return true;
        }
        handleB(true);
        this.runnable2 = onSelected;
        return false;
    }

    public void handleB(boolean showChooser) {
        handleDataCollectingIn(showChooser, null);
    }

    public void handleDataCollectingIn(boolean showChooser, String packageName) {
        if (collecting) {
            if (showChooser && MainService.instance.exitHelper.isDaemonFail()) {
                Tools.handleI1(R.string.data_collecting_in_progress, 0);
            }
            return;
        }
        collecting = true;
        this.showChooser = showChooser;
        wantedPackage = packageName;
        if (showChooser) {
            Tools.handleI1(R.string.start_collecting_data, 0);
        }
        requestProcessList();
    }

    /** Handles the process list delivered by the daemon. */
    public void handleHelpGameNot(List processes) {
        if (!collecting) {
            return;
        }
        try {
            if (processes.size() == 0) {
                WriteHelper.getP("listProcesses empty");
                if (showChooser || selectedProcess == null) {
                    Tools.handleH1(R.string.failed_find_package_name);
                    if (Config.inVirtualSpace) {
                        SettingsListAdapter.showHelpTopic(R.string.help_game_not_listed_title);
                    }
                }
            } else {
                boolean found = false;
                if (selectedProcess != null) {
                    for (Object item : processes) {
                        if (((ToolsHelperProcessName) item).intValue == selectedProcess.intValue) {
                            found = true;
                            break;
                        }
                    }
                }
                if (wantedPackage != null) {
                    for (Object item : processes) {
                        ToolsHelperProcessName process = (ToolsHelperProcessName) item;
                        if (process.text3.equals(wantedPackage)) {
                            handleToolsHelperProcess(process);
                            found = true;
                            showChooser = false;
                            break;
                        }
                    }
                }
                if (!found) {
                    handleToolsHelperProcess((ToolsHelperProcessName) processes.get(0));
                }
                if (Config.inVirtualSpace && Config.byteValue == 0) {
                    Config.byteValue = (((ToolsHelperProcessName) processes.get(0)).flag4 && Config.vSpaceHostPackage.contains("64")) ? (byte) 1 : (byte) 2;
                }
                if (showChooser) {
                    showProcessChooser(processes);
                }
            }
        } finally {
            collecting = false;
        }
    }

    private void showProcessChooser(List processes) {
        int notListedIndex = processes.size();
        ToolsHelper18 stubApp = new ToolsHelper18(1, "stub");
        stubApp.text2 = DHelper.getF(R.string.help_game_not_listed_title);
        stubApp.flag3 = true;
        ToolsHelperProcessName stubProcess = new ToolsHelperProcessName(stubApp, 1, 1, "stub", 0, false, 0);
        stubProcess.drawable = Tools.getDrawable2(R.drawable.ic_help_circle_outline_white_24dp);
        processes.add(stubProcess);
        ProcessListAdapter adapter = new ProcessListAdapter(processes);
        ToolsHelper17.handleList(processes);
        KeyboardHelper.handleBuilder(KeyboardHelper.getBuilder2(Tools.getContext3()).setCustomTitle(Tools.getView2(R.string.reset)).setAdapter(adapter, new HelpGameClickListener_2(this, notListedIndex, processes)));
    }

    public boolean isFlag() {
        return this.flag;
    }

    void handleToolsHelperProcess(ToolsHelperProcessName process) {
        process.runH();
        process.runK();
        selectedProcess = process;
        WriteHelper.getD("used: " + process.getD());
        MainService.instance.handleImageDrawable(process);
    }

    public void runG() {
        this.flag = false;
    }

    static class HelpGameClickListener_2 implements DialogInterface.OnClickListener {

        final int intValue;

        final List list2;

        final HelpGameNotHelper jVar2;

        HelpGameClickListener_2(HelpGameNotHelper helper, int notListedIndex, List processes) {
            this.jVar2 = helper;
            this.intValue = notListedIndex;
            this.list2 = processes;
        }

        @Override
        public void onClick(DialogInterface dialog, int which) {
            if (which == this.intValue) {
                SettingsListAdapter.showHelpTopic(R.string.help_game_not_listed_title);
                return;
            }
            this.jVar2.handleToolsHelperProcess((ToolsHelperProcessName) this.list2.get(which));
            this.jVar2.flag = true;
            Tools.handleClass(dialog);
            Runnable runnable = this.jVar2.runnable2;
            if (runnable != null) {
                this.jVar2.runnable2 = null;
                runnable.run();
            }
        }
    }

    static class HelpGameMainServiceTask_2 implements Runnable {
        HelpGameMainServiceTask_2() {
        }

        @Override
        public void run() {
            MainService.instance.exitHelper.runU();
        }
    }

    /** List adapter for the process picker dialog: one text row (with icon) per running process. */
    public static class ProcessListAdapter extends BaseAdapter {

        private final List processes;

        public ProcessListAdapter(List processes) {
            this.processes = processes;
        }

        private static TextView findTextView(View view) {
            if (view instanceof TextView) {
                return (TextView) view;
            }
            View textView = view.findViewById(android.R.id.text1);
            return textView instanceof TextView ? (TextView) textView : null;
        }

        @Override
        public ToolsHelperProcessName getItem(int position) {
            return (ToolsHelperProcessName) this.processes.get(position);
        }

        @Override
        public int getCount() {
            return this.processes.size();
        }

        @Override
        public long getItemId(int position) {
            return position;
        }

        @Override
        public View getView(int position, View convertView, ViewGroup parent) {
            TextView textView;
            if (convertView == null) {
                try {
                    convertView = TabIndicatorHoloInflater.getFrom().inflate(android.R.layout.select_dialog_item, parent, false);
                } catch (Throwable e) {
                    WriteHelper.getL("Failed inflate process list item", e);
                    convertView = TabIndicatorHoloInflater.getFrom().inflate(org.vekendian.nexus.R.layout.select_dialog_item, parent, false);
                }
                textView = findTextView(convertView);
                if (textView != null) {
                    Tools.handleTextAppearance(textView, org.vekendian.nexus.R.style.ListItemText);
                }
            } else {
                textView = findTextView(convertView);
            }
            if (textView == null) {
                return convertView;
            }
            try {
                ToolsHelperProcessName process = (ToolsHelperProcessName) this.processes.get(position);
                if (process != null) {
                    textView.setText(process.getCharSequence());
                    textView.setTag(process);
                    process.handleEmpty(textView);
                }
            } catch (Throwable e) {
                WriteHelper.getThrowable(e);
            }
            return convertView;
        }
    }

}
