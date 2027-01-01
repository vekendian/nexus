package org.vekendian.nexus.config;

import android.view.View;

import org.vekendian.nexus.R;

import org.vekendian.nexus.core.DHelper;
import org.vekendian.nexus.core.TextHelperLocaleDescException;
import org.vekendian.nexus.io.ScriptRecorder;
import org.vekendian.nexus.script.Script$Consts;
import org.vekendian.nexus.service.MainService;
import org.vekendian.nexus.ui.view.TimeJumpPanel;
import org.vekendian.nexus.util.Tools;
import org.vekendian.nexus.util.ToolsClickListener;


public class ConfigTimeJumpClickListener extends ToolsClickListener {

    static volatile String text4 = "0";

    public static volatile ConfigTimeJumpClickListener configTimeJumpClickListener;

    public ConfigTimeJumpClickListener() {
        super(R.string.time_jump, R.drawable.ic_fast_forward_white_24dp);
        configTimeJumpClickListener = this;
    }

    public static void handleWrite(long nanos) {
        if (MainService.instance.helpGameNotHelper.isA(false, new ConfigTimeMainServiceTask(nanos))) {
            MainService.instance.exitHelper.handleE2(nanos);
        }
        handleConfigTimeJump(nanos);
        ScriptRecorder recorder = MainService.instance.c2Var3;
        if (recorder != null) {
            String seconds = Tools.getInsert(nanos / 1.0E9d);
            recorder.write("gg.timeJump(");
            Script$Consts.isWriter(recorder, seconds);
            recorder.write(")\n");
        }
    }

    public static long getNumberGreater(String input) {
        String trimmed = input.trim();
        double seconds = Tools.getLongBitsTo(trimmed);
        if (seconds < -92233720) {
            TextHelperLocaleDescException error = new TextHelperLocaleDescException(Tools.getConfigNumberLocale(DHelper.getF(R.string.number_less), trimmed, -92233720L));
            error.handleC(trimmed);
            error.handleA(-92233720L);
            throw error;
        }
        if (seconds <= 92233720) {
            return (long) (seconds * 1.0E9d);
        }
        TextHelperLocaleDescException error = new TextHelperLocaleDescException(Tools.getConfigNumberLocale(DHelper.getF(R.string.number_greater), trimmed, 92233720L));
        error.handleC(trimmed);
        error.handleA(92233720L);
        throw error;
    }

    static void handleConfigTimeJump(long nanos) {
        Config.getOption(R.id.config_time_jump_last).intValue6 = (int) ((nanos / 1.0E9d) * 1000.0d);
        Config.save();
        TimeJumpPanel timeJumpPanel = MainService.instance.timeJumpPanel2;
        if (timeJumpPanel != null) {
            timeJumpPanel.runLast();
        }
    }

    @Override
    public void onClick(View v) {
        new ConfigTimeTimeJumpTextWatcher(this, null).onClick(v);
    }
}
