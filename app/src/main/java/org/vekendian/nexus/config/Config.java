package org.vekendian.nexus.config;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;

import org.vekendian.nexus.R;

import java.util.Arrays;
import android.content.ContextWrapper;
import android.content.DialogInterface;
import android.view.ViewParent;
import android.widget.SeekBar;
import java.lang.ref.WeakReference;
import java.util.Locale;
import android.app.AlertDialog;
import android.widget.TextView;

import org.vekendian.nexus.core.ClickEditHelper;
import org.vekendian.nexus.core.DHelper;
import org.vekendian.nexus.core.KeyboardHelper;
import org.vekendian.nexus.core.ServiceDialogHelper;
import org.vekendian.nexus.core.TextHelper;
import org.vekendian.nexus.core.TextHelperToHex;
import org.vekendian.nexus.core.WriteHelper;
import org.vekendian.nexus.service.MainService;
import org.vekendian.nexus.ui.base.DeclaredFieldHelper;
import org.vekendian.nexus.ui.base.TabIndicatorHoloInflater;
import org.vekendian.nexus.ui.edit.EditText;
import org.vekendian.nexus.ui.listener.ErrorClickListener;
import org.vekendian.nexus.ui.view.HexConverter;
import org.vekendian.nexus.ui.view.InternalKeyboard;
import org.vekendian.nexus.util.Tools;
import org.vekendian.nexus.util.ToolsHelper7;
import org.vekendian.nexus.util.ToolsHelper9;
import org.vekendian.nexus.util.ToolsHelperProcessName;


/**
 * Global settings registry: declares every configurable option, loads/saves them through SharedPreferences
 * and derives the packed daemon/UI flag words and cached values the rest of the app reads.
 */
public abstract class Config {
    public static volatile int intValue;
    public static volatile int intValue2;
    public static volatile boolean inVirtualSpace;
    public static volatile boolean isVmosHost;
    public static volatile String vSpaceHostPackage;
    public static volatile String vSpaceHostLabel;
    public static volatile byte byteValue;

    public static volatile long ignoredPromptsMask;

    public static volatile long memoryFrom;

    public static volatile long memoryTo;

    public static volatile long nearbyDistance;

    public static volatile int fillToolbar;
    public static volatile int dataInRam;
    public static volatile int searchRanges;
    public static volatile long interceptMask;
    public static volatile int searchHelper;
    public static volatile int speedsParams;
    public static volatile int freezeInterval;
    public static volatile int savedListUpdateInterval;
    public static volatile int iconsSize;
    public static volatile int toolbars;
    public static volatile int smallListItems;
    public static volatile int backgrounds;
    public static volatile long xorKey;
    public static volatile int floatWindowType;
    public static volatile int floatWindowFlags;
    public static volatile int timeJumpLast;
    public static volatile boolean vSpaceReal;
    public static volatile int hotKey;
    public static volatile int historyLimit;
    public static volatile int copyParams;
    public static volatile int contextSource;

    public static final long[] TOOLBAR_BUTTONS = new long[MainService.NESTED_ARRAY.length * 2];

    static volatile int[] hotKeyCodes = {114, 115, 116};
    static DeclaredFieldHelper declaredFieldHelper = new DeclaredFieldHelper();

    static {
        new ConfigHiddenOption(R.id.config_float_type, R.string.empty, -1, "float-type", false);
        new ConfigHiddenOption(R.id.config_float_flags, R.string.empty, -1, "float-flags", false);
        new ConfigHiddenOption(R.id.config_kbd_small, R.string.empty, 0, "kbd-small", false);
        new ConfigHiddenOption(R.id.config_time_jump_last, R.string.empty, 0, "time-jump-last", true);
        new ConfigHiddenOption(R.id.config_copy_params, R.string.empty, 0, "copy-params", false);
        new ConfigHiddenOption(R.id.record_logcat, R.string.empty, 0, "record-logcat", false);
        new OptionEditShowListener(R.id.config_freeze_interval, R.string.freeze_interval, R.string.microseconds_short, 0, 600000000L, 33000, "freeze-interval", true, R.string.freeze_interval_help_);
        new OptionEditShowListener(R.id.config_saved_list_updates_interval, R.string.saved_list_update_interval, R.string.milliseconds_short, 100, 600000L, 1000, "saved-list-updates-interval", false, R.string.saved_list_update_interval_help_);
        new ShowListener(R.id.config_xor_key, R.string.xor_key, R.string.empty, Integer.MIN_VALUE, 4294967295L, 0, "xor-key", true, true, false, 1);
        new OptionEditShowListener(R.id.config_history_limit, R.string.history_limit, R.string.empty, 0, 100000L, 500, "history-limit", false);
        new ConfigIconsSizeOption(R.id.config_icons_size, R.string.icons_size, 12, 0, "icons-size", false, R.string.icons_size_help);
        new ConfigSingleChoiceOption(R.id.config_ignore_unknown_chars, R.string.ignore_unknown_chars, new int[]{R.string.no, R.string.yes}, 1, "ignore-unknown-chars", false, R.string.ignore_unknown_chars_help);
        new ConfigSingleChoiceOption(R.id.config_use_notification, R.string.use_notification, new int[]{R.string.no, R.string.yes}, 0, "use-notification", false, R.string.use_notification_help);
        new ConfigSingleChoiceOption(R.id.config_context_source, R.string.context, new int[]{R.string.instrumentation, R.string.service, R.string.create, R.string.application, R.string.activity}, Build.VERSION.SDK_INT >= 29 ? 1 : 0, "context-source", false);
        new ConfigSingleChoiceOption(R.id.config_use_sound_effects, R.string.use_sound_effects, new int[]{R.string.no, R.string.yes}, 1, "use-sound-effects", false, R.string.use_sound_effects_help);
        new ConfigSingleChoiceOption(R.id.selinux, R.string.empty, new int[]{R.string.work_without_selinux, R.string.work_with_selinux}, 0, "selinux", false);
        new ConfigSingleChoiceOption(R.id.config_keyboard, R.string.keyboard, new int[]{R.string.external, R.string.internal}, InternalKeyboard.inflateKeyboard() ? 1 : 0, "use-internal-keyboard", false, R.string.keyboard_help);
        new ConfigSingleChoiceOption(R.id.config_suggestions, R.string.allow_suggestions, new int[]{R.string.no, R.string.yes}, 0, "allow-suggestions", false, R.string.allow_suggestions_help);
        new ConfigSingleChoiceOption(R.id.config_indent, R.string.indent_for_the_status_bar, new int[]{R.string.no, R.string.yes}, 0, "use-indent", false);
        new ConfigSingleChoiceOption(R.id.config_autopause, R.string.autopause, new int[]{R.string.no, R.string.yes}, 0, "use-autopause", false, R.string.autopause_help);
        new ConfigSingleChoiceOption(R.id.config_acceleration, R.string.acceleration, new int[]{R.string.software, R.string.hardware_}, 0, "use-hardware-acceleration", false, R.string.acceleration_help_);
        new ConfigSingleChoiceOption(R.id.config_skip_memory, R.string.skip_memory, new int[]{R.string.no_slow, R.string.empty_memory, R.string.empty_zygote_memory}, 2, "skip-memory", true);
        new ConfigMemoryAccessOption(R.id.config_memory_access, R.string.memory_access, new int[]{R.string.normal, R.string.extended, R.string.experimental}, 0, "memory-access", false);
        new ConfigSingleChoiceOption(R.id.config_deep_read, R.string.deep_read, new int[]{R.string.no, R.string.yes_slow}, 0, "method", false, R.string.help_deep_read);
        new ConfigSingleChoiceOption(R.id.config_calls, R.string.calls, new int[]{R.string.normal, R.string.alternative}, 0, "calls", false, R.string.help_calls);
        new ConfigSingleChoiceOption(R.id.config_waitpid, R.string.waitpid_mode, new int[]{R.string.normal, R.string.alternative}, 0, "waitpid", false, R.string.help_waitpid);
        new ConfigSingleChoiceOption(R.id.config_fast_freeze, R.string.fast_freeze, new int[]{R.string.no, R.string.yes}, 0, "fast-freeze", true, R.string.help_fast_freeze);
        new ConfigSingleChoiceOption(R.id.config_fill_toolbar, R.string.fill_toolbar, new int[]{R.string.from_left, R.string.from_center, R.string.from_right}, 2, "fill-toolbar", false);
        new ConfigSingleChoiceOption(R.id.config_search_helper, R.string.search_helper, new int[]{R.string.off, R.string.go_to_game, R.string.go_to_game_and_restore}, 2, "search-helper", false);
        new ConfigSingleChoiceOption(R.id.config_speeds_params, R.string.speedhack_speeds_, new int[]{R.string.nothing, R.string.sort, R.string.sort_and_remove_duplicates}, 2, "speeds-params", false);
        new ConfigSingleChoiceOption(R.id.config_reset_on_exit, R.string.reset_on_exit_, new int[]{R.string.no, R.string.yes}, 1, "reset-on-exit", false);
        new ConfigSingleChoiceOption(R.id.config_check_libs, R.string.check_libs, new int[]{R.string.no, R.string.yes}, 1, "check-libs", false);
        new ConfigSingleChoiceOption(R.id.config_visible_type, R.string.use_visible_type, new int[]{R.string.no, R.string.yes}, 1, "visible-type", false, R.string.use_visible_type_help);
        new ConfigPreventUnloadOption(R.id.config_prevent_unload, R.string.prevent_unload, new int[]{R.string.no, R.string.level_1, R.string.level_2, R.string.level_3}, 0, "prevent-unload", false, R.string.prevent_unload_help);
        new ConfigSingleChoiceOption(R.id.config_ptrace_bypass_mode, R.string.ptrace_bypass_mode, new int[]{R.string.mode_restore, R.string.mode_nothing, R.string.mode_freeze, R.string.off}, 3, "ptrace-bypass", true, R.string.ptrace_bypass_mode_help);
        new MainServiceClickListener(R.id.config_time_jump_panel, R.string.show_time_jump_panel, new int[]{R.string.no, R.string.yes}, 0, "time-jump-panel", true);
        new ConfigNumberLocaleOption(R.id.config_number_locale, R.string.number_locale, null, 0, "number-locale", false);
        new ConfigVSpaceRootOption(R.id.config_vspace_root, R.string.vspace_root, new int[]{R.string.no, R.string.yes_dangerous}, 0, "vspace-root", false, R.string.help_vspace_root_);
        new ConfigDataInRamOption(R.id.config_ram, R.string.data_in_ram, null, Integer.MAX_VALUE, "data-in-ram", false);
        new NoClickListener(R.id.config_hot_key, R.string.hot_key, null, 0, "hot-key", false);
        new ConfigRegionGoodMultiChoiceClickListener(R.id.config_ranges, R.string.set_range, null, 0, "ranges", true);
        new ConfigOptionInterceptBits(R.id.config_speedhack_intercept, R.string.speedhack_intercept, null, -1, "intercept", true, 21);
        new ConfigOptionInterceptBits(R.id.config_unrandomizer_intercept, R.string.unrandomizer_intercept, null, -520193, "unrand-intercept", true, 19);
        new MultiChoiceClickListener(R.id.config_toolbars, R.string.toolbars, null, -1, "toolbars", false);
        new ConfigMultiChoiceClickListener2(R.id.config_use_small_list_items, R.string.small_list_items, null, 0, "small-items", false, R.string.small_list_items_help);
        new MultiChoiceClickListener3(R.id.config_backgrounds, R.string.backgrounds, null, 0, "backgrounds", false);
        new SlowMultiChoiceClickListener(R.id.config_hide_from_game, R.string.hide_from_game, null, 0, "hide", true);
        load();
        inVirtualSpace = false;
        vSpaceReal = false;
        isVmosHost = false;
        vSpaceHostPackage = "unknown";
        vSpaceHostLabel = "unknown";
        byteValue = (byte) 0;
    }

    public static Context wrapForHostPackage(Context context) {
        return context instanceof HostPackageContextWrapper ? context : new HostPackageContextWrapper(context);
    }

    public static ConfigOption getOption(int key) {
        return (ConfigOption) declaredFieldHelper.get(key);
    }

    static View inflateOptionTitle(int titleRes, int helpRes, boolean isPerProcess) {
        String subtitle = null;
        if (isPerProcess) {
            ToolsHelperProcessName processInfo = MainService.instance.z1_d3;
            String processName = processInfo != null ? processInfo.text2 : null;
            if (processName != null) {
                subtitle = '\"' + processName + '\"';
            }
        }
        return Tools.inflateDialogTitle(DHelper.getF(titleRes), subtitle, helpRes);
    }

    public static int getIconSizeDp() {
        return iconSizeDpForLevel(iconsSize);
    }

    public static int iconSizeDpForLevel(int iconsSizeLevel) {
        return (iconsSizeLevel * 2) + 24;
    }

    /** Linux input-event key name for a key code (0 means "no hot key"). */
    /** Linux input-event key name for a key code (0 means "no hot key"). */
    static String getKeyName(int keyCode) {
        switch (keyCode) {
            case 0:
                return DHelper.getF(R.string.no);
            case 1:
                return "KEY_ESC";
            case 2:
                return "KEY_1";
            case 3:
                return "KEY_2";
            case 4:
                return "KEY_3";
            case 5:
                return "KEY_4";
            case 6:
                return "KEY_5";
            case 7:
                return "KEY_6";
            case 8:
                return "KEY_7";
            case 9:
                return "KEY_8";
            case 10:
                return "KEY_9";
            case 11:
                return "KEY_0";
            case 12:
                return "KEY_MINUS";
            case 13:
                return "KEY_EQUAL";
            case 14:
                return "KEY_BACKSPACE";
            case 15:
                return "KEY_TAB";
            case 16:
                return "KEY_Q";
            case 17:
                return "KEY_W";
            case 18:
                return "KEY_E";
            case 19:
                return "KEY_R";
            case 20:
                return "KEY_T";
            case 21:
                return "KEY_Y";
            case 22:
                return "KEY_U";
            case 23:
                return "KEY_I";
            case 24:
                return "KEY_O";
            case 25:
                return "KEY_P";
            case 26:
                return "KEY_LEFTBRACE";
            case 27:
                return "KEY_RIGHTBRACE";
            case 28:
                return "KEY_ENTER";
            case 29:
                return "KEY_LEFTCTRL";
            case 30:
                return "KEY_A";
            case 31:
                return "KEY_S";
            case 32:
                return "KEY_D";
            case 33:
                return "KEY_F";
            case 34:
                return "KEY_G";
            case 35:
                return "KEY_H";
            case 36:
                return "KEY_J";
            case 37:
                return "KEY_K";
            case 38:
                return "KEY_L";
            case 39:
                return "KEY_SEMICOLON";
            case 40:
                return "KEY_APOSTROPHE";
            case 41:
                return "KEY_GRAVE";
            case 42:
                return "KEY_LEFTSHIFT";
            case 43:
                return "KEY_BACKSLASH";
            case 44:
                return "KEY_Z";
            case 45:
                return "KEY_X";
            case 46:
                return "KEY_C";
            case 47:
                return "KEY_V";
            case 48:
                return "KEY_B";
            case 49:
                return "KEY_N";
            case 50:
                return "KEY_M";
            case 51:
                return "KEY_COMMA";
            case 52:
                return "KEY_DOT";
            case 53:
                return "KEY_SLASH";
            case 54:
                return "KEY_RIGHTSHIFT";
            case 55:
                return "KEY_KPASTERISK";
            case 56:
                return "KEY_LEFTALT";
            case 57:
                return "KEY_SPACE";
            case 58:
                return "KEY_CAPSLOCK";
            case 59:
                return "KEY_F1";
            case 60:
                return "KEY_F2";
            case 61:
                return "KEY_F3";
            case 62:
                return "KEY_F4";
            case 63:
                return "KEY_F5";
            case 64:
                return "KEY_F6";
            case 65:
                return "KEY_F7";
            case 66:
                return "KEY_F8";
            case 67:
                return "KEY_F9";
            case 68:
                return "KEY_F10";
            case 69:
                return "KEY_NUMLOCK";
            case 70:
                return "KEY_SCROLLLOCK";
            case 71:
                return "KEY_KP7";
            case 72:
                return "KEY_KP8";
            case 73:
                return "KEY_KP9";
            case 74:
                return "KEY_KPMINUS";
            case 75:
                return "KEY_KP4";
            case 76:
                return "KEY_KP5";
            case 77:
                return "KEY_KP6";
            case 78:
                return "KEY_KPPLUS";
            case 79:
                return "KEY_KP1";
            case 80:
                return "KEY_KP2";
            case 81:
                return "KEY_KP3";
            case 82:
                return "KEY_KP0";
            case 83:
                return "KEY_KPDOT";
            case 84:
            case 195:
            case 196:
            case 197:
            case 198:
            case 199:
            case 249:
            case 250:
            case 251:
            case 252:
            case 253:
            case 254:
            case 255:
            case 266:
            case 267:
            case 268:
            case 269:
            case 270:
            case 271:
            case 280:
            case 281:
            case 282:
            case 283:
            case 284:
            case 285:
            case 286:
            case 287:
            case 300:
            case 301:
            case 302:
            case 319:
            case 329:
            case 338:
            case 339:
            case 340:
            case 341:
            case 342:
            case 343:
            case 344:
            case 345:
            case 346:
            case 347:
            case 348:
            case 349:
            case 350:
            case 351:
            case 443:
            case 444:
            case 445:
            case 446:
            case 447:
            case 452:
            case 453:
            case 454:
            case 455:
            case 456:
            case 457:
            case 458:
            case 459:
            case 460:
            case 461:
            case 462:
            case 463:
            case 485:
            case 486:
            case 487:
            case 488:
            case 489:
            case 490:
            case 491:
            case 492:
            case 493:
            case 494:
            case 495:
            case 496:
            case 507:
            case 508:
            case 509:
            case 510:
            case 511:
            case 524:
            case 525:
            case 526:
            case 527:
            case 543:
            case 548:
            case 549:
            case 550:
            case 551:
            case 552:
            case 553:
            case 554:
            case 555:
            case 556:
            case 557:
            case 558:
            case 559:
            case 561:
            case 562:
            case 563:
            case 564:
            case 565:
            case 566:
            case 567:
            case 568:
            case 569:
            case 570:
            case 571:
            case 572:
            case 573:
            case 574:
            case 575:
            case 583:
            case 584:
            case 585:
            case 586:
            case 587:
            case 588:
            case 589:
            case 590:
            case 591:
            case 594:
            case 595:
            case 596:
            case 597:
            case 598:
            case 599:
            case 600:
            case 601:
            case 602:
            case 603:
            case 604:
            case 605:
            case 606:
            case 607:
            case 608:
            case 609:
            case 610:
            case 611:
            case 612:
            case 613:
            case 614:
            case 615:
            case 616:
            case 617:
            case 618:
            case 619:
            case 620:
            case 621:
            case 622:
            case 623:
            case 624:
            case 625:
            case 626:
            case 627:
            case 628:
            case 629:
            case 630:
            case 631:
            case 632:
            case 633:
            case 634:
            case 635:
            case 636:
            case 637:
            case 638:
            case 639:
            case 640:
            case 641:
            case 642:
            case 643:
            case 644:
            case 645:
            case 646:
            case 647:
            case 648:
            case 649:
            case 650:
            case 651:
            case 652:
            case 653:
            case 654:
            case 655:
            case 656:
            case 657:
            case 658:
            case 659:
            case 660:
            case 661:
            case 662:
            case 663:
            case 664:
            case 665:
            case 666:
            case 667:
            case 668:
            case 669:
            case 670:
            case 671:
            case 672:
            case 673:
            case 674:
            case 675:
            case 676:
            case 677:
            case 678:
            case 679:
            case 680:
            case 681:
            case 682:
            case 683:
            case 684:
            case 685:
            case 686:
            case 687:
            case 688:
            case 689:
            case 690:
            case 691:
            case 692:
            case 693:
            case 694:
            case 695:
            case 696:
            case 697:
            case 698:
            case 699:
            case 700:
            case 701:
            case 702:
            case 703:
            default:
                return "UNKNOWN_" + keyCode;
            case 85:
                return "KEY_ZENKAKUHANKAKU";
            case 86:
                return "KEY_102ND";
            case 87:
                return "KEY_F11";
            case 88:
                return "KEY_F12";
            case 89:
                return "KEY_RO";
            case 90:
                return "KEY_KATAKANA";
            case 91:
                return "KEY_HIRAGANA";
            case 92:
                return "KEY_HENKAN";
            case 93:
                return "KEY_KATAKANAHIRAGANA";
            case 94:
                return "KEY_MUHENKAN";
            case 95:
                return "KEY_KPJPCOMMA";
            case 96:
                return "KEY_KPENTER";
            case 97:
                return "KEY_RIGHTCTRL";
            case 98:
                return "KEY_KPSLASH";
            case 99:
                return "KEY_SYSRQ";
            case 100:
                return "KEY_RIGHTALT";
            case 101:
                return "KEY_LINEFEED";
            case 102:
                return "KEY_HOME";
            case 103:
                return "KEY_UP";
            case 104:
                return "KEY_PAGEUP";
            case 105:
                return "KEY_LEFT";
            case 106:
                return "KEY_RIGHT";
            case 107:
                return "KEY_END";
            case 108:
                return "KEY_DOWN";
            case 109:
                return "KEY_PAGEDOWN";
            case 110:
                return "KEY_INSERT";
            case 111:
                return "KEY_DELETE";
            case 112:
                return "KEY_MACRO";
            case 113:
                return "KEY_MUTE";
            case 114:
                return "KEY_VOLUMEDOWN";
            case 115:
                return "KEY_VOLUMEUP";
            case 116:
                return "KEY_POWER";
            case 117:
                return "KEY_KPEQUAL";
            case 118:
                return "KEY_KPPLUSMINUS";
            case 119:
                return "KEY_PAUSE";
            case 120:
                return "KEY_SCALE";
            case 121:
                return "KEY_KPCOMMA";
            case 122:
                return "KEY_HANGEUL";
            case 123:
                return "KEY_HANJA";
            case 124:
                return "KEY_YEN";
            case 125:
                return "KEY_LEFTMETA";
            case 126:
                return "KEY_RIGHTMETA";
            case 127:
                return "KEY_COMPOSE";
            case 128:
                return "KEY_STOP";
            case 129:
                return "KEY_AGAIN";
            case 130:
                return "KEY_PROPS";
            case 131:
                return "KEY_UNDO";
            case 132:
                return "KEY_FRONT";
            case 133:
                return "KEY_COPY";
            case 134:
                return "KEY_OPEN";
            case 135:
                return "KEY_PASTE";
            case 136:
                return "KEY_FIND";
            case 137:
                return "KEY_CUT";
            case 138:
                return "KEY_HELP";
            case 139:
                return "KEY_MENU";
            case 140:
                return "KEY_CALC";
            case 141:
                return "KEY_SETUP";
            case 142:
                return "KEY_SLEEP";
            case 143:
                return "KEY_WAKEUP";
            case 144:
                return "KEY_FILE";
            case 145:
                return "KEY_SENDFILE";
            case 146:
                return "KEY_DELETEFILE";
            case 147:
                return "KEY_XFER";
            case 148:
                return "KEY_PROG1";
            case 149:
                return "KEY_PROG2";
            case 150:
                return "KEY_WWW";
            case 151:
                return "KEY_MSDOS";
            case 152:
                return "KEY_SCREENLOCK";
            case 153:
                return "KEY_DIRECTION";
            case 154:
                return "KEY_CYCLEWINDOWS";
            case 155:
                return "KEY_MAIL";
            case 156:
                return "KEY_BOOKMARKS";
            case 157:
                return "KEY_COMPUTER";
            case 158:
                return "KEY_BACK";
            case 159:
                return "KEY_FORWARD";
            case 160:
                return "KEY_CLOSECD";
            case 161:
                return "KEY_EJECTCD";
            case 162:
                return "KEY_EJECTCLOSECD";
            case 163:
                return "KEY_NEXTSONG";
            case 164:
                return "KEY_PLAYPAUSE";
            case 165:
                return "KEY_PREVIOUSSONG";
            case 166:
                return "KEY_STOPCD";
            case 167:
                return "KEY_RECORD";
            case 168:
                return "KEY_REWIND";
            case 169:
                return "KEY_PHONE";
            case 170:
                return "KEY_ISO";
            case 171:
                return "KEY_CONFIG";
            case 172:
                return "KEY_HOMEPAGE";
            case 173:
                return "KEY_REFRESH";
            case 174:
                return "KEY_EXIT";
            case 175:
                return "KEY_MOVE";
            case 176:
                return "KEY_EDIT";
            case 177:
                return "KEY_SCROLLUP";
            case 178:
                return "KEY_SCROLLDOWN";
            case 179:
                return "KEY_KPLEFTPAREN";
            case 180:
                return "KEY_KPRIGHTPAREN";
            case 181:
                return "KEY_NEW";
            case 182:
                return "KEY_REDO";
            case 183:
                return "KEY_F13";
            case 184:
                return "KEY_F14";
            case 185:
                return "KEY_F15";
            case 186:
                return "KEY_F16";
            case 187:
                return "KEY_F17";
            case 188:
                return "KEY_F18";
            case 189:
                return "KEY_F19";
            case 190:
                return "KEY_F20";
            case 191:
                return "KEY_F21";
            case 192:
                return "KEY_F22";
            case 193:
                return "KEY_F23";
            case 194:
                return "KEY_F24";
            case 200:
                return "KEY_PLAYCD";
            case 201:
                return "KEY_PAUSECD";
            case 202:
                return "KEY_PROG3";
            case 203:
                return "KEY_PROG4";
            case 204:
                return "KEY_DASHBOARD";
            case 205:
                return "KEY_SUSPEND";
            case 206:
                return "KEY_CLOSE";
            case 207:
                return "KEY_PLAY";
            case 208:
                return "KEY_FASTFORWARD";
            case 209:
                return "KEY_BASSBOOST";
            case 210:
                return "KEY_PRINT";
            case 211:
                return "KEY_HP";
            case 212:
                return "KEY_CAMERA";
            case 213:
                return "KEY_SOUND";
            case 214:
                return "KEY_QUESTION";
            case 215:
                return "KEY_EMAIL";
            case 216:
                return "KEY_CHAT";
            case 217:
                return "KEY_SEARCH";
            case 218:
                return "KEY_CONNECT";
            case 219:
                return "KEY_FINANCE";
            case 220:
                return "KEY_SPORT";
            case 221:
                return "KEY_SHOP";
            case 222:
                return "KEY_ALTERASE";
            case 223:
                return "KEY_CANCEL";
            case 224:
                return "KEY_BRIGHTNESSDOWN";
            case 225:
                return "KEY_BRIGHTNESSUP";
            case 226:
                return "KEY_MEDIA";
            case 227:
                return "KEY_SWITCHVIDEOMODE";
            case 228:
                return "KEY_KBDILLUMTOGGLE";
            case 229:
                return "KEY_KBDILLUMDOWN";
            case 230:
                return "KEY_KBDILLUMUP";
            case 231:
                return "KEY_SEND";
            case 232:
                return "KEY_REPLY";
            case 233:
                return "KEY_FORWARDMAIL";
            case 234:
                return "KEY_SAVE";
            case 235:
                return "KEY_DOCUMENTS";
            case 236:
                return "KEY_BATTERY";
            case 237:
                return "KEY_BLUETOOTH";
            case 238:
                return "KEY_WLAN";
            case 239:
                return "KEY_UWB";
            case 240:
                return "KEY_UNKNOWN";
            case 241:
                return "KEY_VIDEO_NEXT";
            case 242:
                return "KEY_VIDEO_PREV";
            case 243:
                return "KEY_BRIGHTNESS_CYCLE";
            case 244:
                return "KEY_BRIGHTNESS_AUTO";
            case 245:
                return "KEY_DISPLAY_OFF";
            case 246:
                return "KEY_WWAN";
            case 247:
                return "KEY_RFKILL";
            case 248:
                return "KEY_MICMUTE";
            case 256:
                return "BTN_0";
            case 257:
                return "BTN_1";
            case 258:
                return "BTN_2";
            case 259:
                return "BTN_3";
            case 260:
                return "BTN_4";
            case 261:
                return "BTN_5";
            case 262:
                return "BTN_6";
            case 263:
                return "BTN_7";
            case 264:
                return "BTN_8";
            case 265:
                return "BTN_9";
            case 272:
                return "BTN_LEFT";
            case 273:
                return "BTN_RIGHT";
            case 274:
                return "BTN_MIDDLE";
            case 275:
                return "BTN_SIDE";
            case 276:
                return "BTN_EXTRA";
            case 277:
                return "BTN_FORWARD";
            case 278:
                return "BTN_BACK";
            case 279:
                return "BTN_TASK";
            case 288:
                return "BTN_TRIGGER";
            case 289:
                return "BTN_THUMB";
            case 290:
                return "BTN_THUMB2";
            case 291:
                return "BTN_TOP";
            case 292:
                return "BTN_TOP2";
            case 293:
                return "BTN_PINKIE";
            case 294:
                return "BTN_BASE";
            case 295:
                return "BTN_BASE2";
            case 296:
                return "BTN_BASE3";
            case 297:
                return "BTN_BASE4";
            case 298:
                return "BTN_BASE5";
            case 299:
                return "BTN_BASE6";
            case 303:
                return "BTN_DEAD";
            case 304:
                return "BTN_A";
            case 305:
                return "BTN_B";
            case 306:
                return "BTN_C";
            case 307:
                return "BTN_X";
            case 308:
                return "BTN_Y";
            case 309:
                return "BTN_Z";
            case 310:
                return "BTN_TL";
            case 311:
                return "BTN_TR";
            case 312:
                return "BTN_TL2";
            case 313:
                return "BTN_TR2";
            case 314:
                return "BTN_SELECT";
            case 315:
                return "BTN_START";
            case 316:
                return "BTN_MODE";
            case 317:
                return "BTN_THUMBL";
            case 318:
                return "BTN_THUMBR";
            case 320:
                return "BTN_TOOL_PEN";
            case 321:
                return "BTN_TOOL_RUBBER";
            case 322:
                return "BTN_TOOL_BRUSH";
            case 323:
                return "BTN_TOOL_PENCIL";
            case 324:
                return "BTN_TOOL_AIRBRUSH";
            case 325:
                return "BTN_TOOL_FINGER";
            case 326:
                return "BTN_TOOL_MOUSE";
            case 327:
                return "BTN_TOOL_LENS";
            case 328:
                return "BTN_TOOL_QUINTTAP";
            case 330:
                return "BTN_TOUCH";
            case 331:
                return "BTN_STYLUS";
            case 332:
                return "BTN_STYLUS2";
            case 333:
                return "BTN_TOOL_DOUBLETAP";
            case 334:
                return "BTN_TOOL_TRIPLETAP";
            case 335:
                return "BTN_TOOL_QUADTAP";
            case 336:
                return "BTN_WHEEL";
            case 337:
                return "BTN_GEAR_UP";
            case 352:
                return "KEY_OK";
            case 353:
                return "KEY_SELECT";
            case 354:
                return "KEY_GOTO";
            case 355:
                return "KEY_CLEAR";
            case 356:
                return "KEY_POWER2";
            case 357:
                return "KEY_OPTION";
            case 358:
                return "KEY_INFO";
            case 359:
                return "KEY_TIME";
            case 360:
                return "KEY_VENDOR";
            case 361:
                return "KEY_ARCHIVE";
            case 362:
                return "KEY_PROGRAM";
            case 363:
                return "KEY_CHANNEL";
            case 364:
                return "KEY_FAVORITES";
            case 365:
                return "KEY_EPG";
            case 366:
                return "KEY_PVR";
            case 367:
                return "KEY_MHP";
            case 368:
                return "KEY_LANGUAGE";
            case 369:
                return "KEY_TITLE";
            case 370:
                return "KEY_SUBTITLE";
            case 371:
                return "KEY_ANGLE";
            case 372:
                return "KEY_ZOOM";
            case 373:
                return "KEY_MODE";
            case 374:
                return "KEY_KEYBOARD";
            case 375:
                return "KEY_SCREEN";
            case 376:
                return "KEY_PC";
            case 377:
                return "KEY_TV";
            case 378:
                return "KEY_TV2";
            case 379:
                return "KEY_VCR";
            case 380:
                return "KEY_VCR2";
            case 381:
                return "KEY_SAT";
            case 382:
                return "KEY_SAT2";
            case 383:
                return "KEY_CD";
            case 384:
                return "KEY_TAPE";
            case 385:
                return "KEY_RADIO";
            case 386:
                return "KEY_TUNER";
            case 387:
                return "KEY_PLAYER";
            case 388:
                return "KEY_TEXT";
            case 389:
                return "KEY_DVD";
            case 390:
                return "KEY_AUX";
            case 391:
                return "KEY_MP3";
            case 392:
                return "KEY_AUDIO";
            case 393:
                return "KEY_VIDEO";
            case 394:
                return "KEY_DIRECTORY";
            case 395:
                return "KEY_LIST";
            case 396:
                return "KEY_MEMO";
            case 397:
                return "KEY_CALENDAR";
            case 398:
                return "KEY_RED";
            case 399:
                return "KEY_GREEN";
            case 400:
                return "KEY_YELLOW";
            case 401:
                return "KEY_BLUE";
            case 402:
                return "KEY_CHANNELUP";
            case 403:
                return "KEY_CHANNELDOWN";
            case 404:
                return "KEY_FIRST";
            case 405:
                return "KEY_LAST";
            case 406:
                return "KEY_AB";
            case 407:
                return "KEY_NEXT";
            case 408:
                return "KEY_RESTART";
            case 409:
                return "KEY_SLOW";
            case 410:
                return "KEY_SHUFFLE";
            case 411:
                return "KEY_BREAK";
            case 412:
                return "KEY_PREVIOUS";
            case 413:
                return "KEY_DIGITS";
            case 414:
                return "KEY_TEEN";
            case 415:
                return "KEY_TWEN";
            case 416:
                return "KEY_VIDEOPHONE";
            case 417:
                return "KEY_GAMES";
            case 418:
                return "KEY_ZOOMIN";
            case 419:
                return "KEY_ZOOMOUT";
            case 420:
                return "KEY_ZOOMRESET";
            case 421:
                return "KEY_WORDPROCESSOR";
            case 422:
                return "KEY_EDITOR";
            case 423:
                return "KEY_SPREADSHEET";
            case 424:
                return "KEY_GRAPHICSEDITOR";
            case 425:
                return "KEY_PRESENTATION";
            case 426:
                return "KEY_DATABASE";
            case 427:
                return "KEY_NEWS";
            case 428:
                return "KEY_VOICEMAIL";
            case 429:
                return "KEY_ADDRESSBOOK";
            case 430:
                return "KEY_MESSENGER";
            case 431:
                return "KEY_DISPLAYTOGGLE";
            case 432:
                return "KEY_SPELLCHECK";
            case 433:
                return "KEY_LOGOFF";
            case 434:
                return "KEY_DOLLAR";
            case 435:
                return "KEY_EURO";
            case 436:
                return "KEY_FRAMEBACK";
            case 437:
                return "KEY_FRAMEFORWARD";
            case 438:
                return "KEY_CONTEXT_MENU";
            case 439:
                return "KEY_MEDIA_REPEAT";
            case 440:
                return "KEY_10CHANNELSUP";
            case 441:
                return "KEY_10CHANNELSDOWN";
            case 442:
                return "KEY_IMAGES";
            case 448:
                return "KEY_DEL_EOL";
            case 449:
                return "KEY_DEL_EOS";
            case 450:
                return "KEY_INS_LINE";
            case 451:
                return "KEY_DEL_LINE";
            case 464:
                return "KEY_FN";
            case 465:
                return "KEY_FN_ESC";
            case 466:
                return "KEY_FN_F1";
            case 467:
                return "KEY_FN_F2";
            case 468:
                return "KEY_FN_F3";
            case 469:
                return "KEY_FN_F4";
            case 470:
                return "KEY_FN_F5";
            case 471:
                return "KEY_FN_F6";
            case 472:
                return "KEY_FN_F7";
            case 473:
                return "KEY_FN_F8";
            case 474:
                return "KEY_FN_F9";
            case 475:
                return "KEY_FN_F10";
            case 476:
                return "KEY_FN_F11";
            case 477:
                return "KEY_FN_F12";
            case 478:
                return "KEY_FN_1";
            case 479:
                return "KEY_FN_2";
            case 480:
                return "KEY_FN_D";
            case 481:
                return "KEY_FN_E";
            case 482:
                return "KEY_FN_F";
            case 483:
                return "KEY_FN_S";
            case 484:
                return "KEY_FN_B";
            case 497:
                return "KEY_BRL_DOT1";
            case 498:
                return "KEY_BRL_DOT2";
            case 499:
                return "KEY_BRL_DOT3";
            case 500:
                return "KEY_BRL_DOT4";
            case 501:
                return "KEY_BRL_DOT5";
            case 502:
                return "KEY_BRL_DOT6";
            case 503:
                return "KEY_BRL_DOT7";
            case 504:
                return "KEY_BRL_DOT8";
            case 505:
                return "KEY_BRL_DOT9";
            case 506:
                return "KEY_BRL_DOT10";
            case 512:
                return "KEY_NUMERIC_0";
            case 513:
                return "KEY_NUMERIC_1";
            case 514:
                return "KEY_NUMERIC_2";
            case 515:
                return "KEY_NUMERIC_3";
            case 516:
                return "KEY_NUMERIC_4";
            case 517:
                return "KEY_NUMERIC_5";
            case 518:
                return "KEY_NUMERIC_6";
            case 519:
                return "KEY_NUMERIC_7";
            case 520:
                return "KEY_NUMERIC_8";
            case 521:
                return "KEY_NUMERIC_9";
            case 522:
                return "KEY_NUMERIC_STAR";
            case 523:
                return "KEY_NUMERIC_POUND";
            case 528:
                return "KEY_CAMERA_FOCUS";
            case 529:
                return "KEY_WPS_BUTTON";
            case 530:
                return "KEY_TOUCHPAD_TOGGLE";
            case 531:
                return "KEY_TOUCHPAD_ON";
            case 532:
                return "KEY_TOUCHPAD_OFF";
            case 533:
                return "KEY_CAMERA_ZOOMIN";
            case 534:
                return "KEY_CAMERA_ZOOMOUT";
            case 535:
                return "KEY_CAMERA_UP";
            case 536:
                return "KEY_CAMERA_DOWN";
            case 537:
                return "KEY_CAMERA_LEFT";
            case 538:
                return "KEY_CAMERA_RIGHT";
            case 539:
                return "KEY_ATTENDANT_ON";
            case 540:
                return "KEY_ATTENDANT_OFF";
            case 541:
                return "KEY_ATTENDANT_TOGGLE";
            case 542:
                return "KEY_LIGHTS_TOGGLE";
            case 544:
                return "BTN_DPAD_UP";
            case 545:
                return "BTN_DPAD_DOWN";
            case 546:
                return "BTN_DPAD_LEFT";
            case 547:
                return "BTN_DPAD_RIGHT";
            case 560:
                return "KEY_ALS_TOGGLE";
            case 576:
                return "KEY_BUTTONCONFIG";
            case 577:
                return "KEY_TASKMANAGER";
            case 578:
                return "KEY_JOURNAL";
            case 579:
                return "KEY_CONTROLPANEL";
            case 580:
                return "KEY_APPSELECT";
            case 581:
                return "KEY_SCREENSAVER";
            case 582:
                return "KEY_VOICECOMMAND";
            case 592:
                return "KEY_BRIGHTNESS_MIN";
            case 593:
                return "KEY_BRIGHTNESS_MAX";
            case 704:
                return "BTN_TRIGGER_HAPPY1";
            case 705:
                return "BTN_TRIGGER_HAPPY2";
            case 706:
                return "BTN_TRIGGER_HAPPY3";
            case 707:
                return "BTN_TRIGGER_HAPPY4";
            case 708:
                return "BTN_TRIGGER_HAPPY5";
            case 709:
                return "BTN_TRIGGER_HAPPY6";
            case 710:
                return "BTN_TRIGGER_HAPPY7";
            case 711:
                return "BTN_TRIGGER_HAPPY8";
            case 712:
                return "BTN_TRIGGER_HAPPY9";
            case 713:
                return "BTN_TRIGGER_HAPPY10";
            case 714:
                return "BTN_TRIGGER_HAPPY11";
            case 715:
                return "BTN_TRIGGER_HAPPY12";
            case 716:
                return "BTN_TRIGGER_HAPPY13";
            case 717:
                return "BTN_TRIGGER_HAPPY14";
            case 718:
                return "BTN_TRIGGER_HAPPY15";
            case 719:
                return "BTN_TRIGGER_HAPPY16";
            case 720:
                return "BTN_TRIGGER_HAPPY17";
            case 721:
                return "BTN_TRIGGER_HAPPY18";
            case 722:
                return "BTN_TRIGGER_HAPPY19";
            case 723:
                return "BTN_TRIGGER_HAPPY20";
            case 724:
                return "BTN_TRIGGER_HAPPY21";
            case 725:
                return "BTN_TRIGGER_HAPPY22";
            case 726:
                return "BTN_TRIGGER_HAPPY23";
            case 727:
                return "BTN_TRIGGER_HAPPY24";
            case 728:
                return "BTN_TRIGGER_HAPPY25";
            case 729:
                return "BTN_TRIGGER_HAPPY26";
            case 730:
                return "BTN_TRIGGER_HAPPY27";
            case 731:
                return "BTN_TRIGGER_HAPPY28";
            case 732:
                return "BTN_TRIGGER_HAPPY29";
            case 733:
                return "BTN_TRIGGER_HAPPY30";
            case 734:
                return "BTN_TRIGGER_HAPPY31";
            case 735:
                return "BTN_TRIGGER_HAPPY32";
            case 736:
                return "BTN_TRIGGER_HAPPY33";
            case 737:
                return "BTN_TRIGGER_HAPPY34";
            case 738:
                return "BTN_TRIGGER_HAPPY35";
            case 739:
                return "BTN_TRIGGER_HAPPY36";
            case 740:
                return "BTN_TRIGGER_HAPPY37";
            case 741:
                return "BTN_TRIGGER_HAPPY38";
            case 742:
                return "BTN_TRIGGER_HAPPY39";
            case 743:
                return "BTN_TRIGGER_HAPPY40";
        }
    }

    /** Package name of the currently selected target process, or null when none is selected. */
    private static String getTargetPackageName() {
        try {
            ToolsHelperProcessName processInfo = MainService.instance.z1_d3;
            if (processInfo == null) {
                return null;
            }
            return processInfo.text3;
        } catch (NullPointerException unused) {
            return null;
        }
    }

    /** Loads every option (and the global long values) from SharedPreferences, then applies them. */
    public static void load() {
        SharedPreferences prefs = Tools.getSharedPreferences2();
        loadGlobalValues(prefs);
        String packageName = getTargetPackageName();
        boolean convertedBoolean = false;
        for (int i = 0; i < declaredFieldHelper.size(); i++) {
            ConfigOption option = (ConfigOption) declaredFieldHelper.valueAt(i);
            String key = option.text;
            if (!option.flag2) {
                try {
                    try {
                        option.intValue6 = prefs.getInt(key, option.intValue5);
                    } catch (ClassCastException unused) {
                        // Older versions stored some options as booleans; convert and re-save below.
                        option.intValue6 = prefs.getBoolean(option.text, option.intValue5 == 1) ? 1 : 0;
                        convertedBoolean = true;
                    }
                } catch (ClassCastException e) {
                    WriteHelper.getL("Failed load data for " + option.text, e);
                }
                if (option.isLong) {
                    try {
                        option.valueHigh = prefs.getInt(key + "-2", 0);
                    } catch (ClassCastException e) {
                        WriteHelper.getL("Failed load data2 for " + option.text, e);
                    }
                }
            } else if (packageName != null) {
                key = packageName + '-' + key;
                option.intValue6 = prefs.getInt(key, option.intValue5);
                if (option.isLong) {
                    option.valueHigh = prefs.getInt(key + "-2", 0);
                }
            }
        }
        if (convertedBoolean) {
            save();
        } else {
            applyConfig();
        }
    }

    private static void loadGlobalValues(SharedPreferences prefs) {
        ignoredPromptsMask = prefs.getLong("ignore", 0L);
        memoryFrom = prefs.getLong("memory-from", 0L);
        memoryTo = prefs.getLong("memory-to", -1L);
        nearbyDistance = prefs.getLong("nearby-distance", 512L);
        long[] toolbarButtons = TOOLBAR_BUTTONS;
        for (int index = 0; index < toolbarButtons.length; index++) {
            toolbarButtons[index] = prefs.getLong("toolbar-buttons-" + index, -1L);
        }
        if (MainService.flag17) {
            MainService.instance.runVisibility();
        }
    }

    /** Recomputes the derived flags and pushes the new configuration to the service and its UI. */
    private static void applyConfig() {
        applyOptions();
        if (MainService.instance == null) {
            return;
        }
        if (MainService.instance.listView5 != null) {
            MainService.instance.handleListAdapter(MainService.instance.listView5.getAdapter());
            MainService.instance.runPost();
        }
        MainService.instance.exitHelper.runW0();
        MainService.instance.runP1();
    }

    /** Saves every option (and the global long values) to SharedPreferences, then applies them. */
    public static void save() {
        ToolsHelper7 editor = new ToolsHelper7();
        saveGlobalValues(editor);
        String packageName = getTargetPackageName();
        for (int i = 0; i < declaredFieldHelper.size(); i++) {
            ConfigOption option = (ConfigOption) declaredFieldHelper.valueAt(i);
            String key = option.text;
            if (option.flag2) {
                if (packageName == null) {
                    continue;
                }
                key = packageName + '-' + key;
            }
            editor.getPutInt(key, option.intValue6, option.intValue5);
            if (option.isLong) {
                editor.getPutInt(key + "-2", option.valueHigh, 0);
            }
        }
        editor.commit();
        applyConfig();
    }

    private static void saveGlobalValues(ToolsHelper7 editor) {
        editor.getPutLong("ignore", ignoredPromptsMask, 0L);
        editor.getPutLong("memory-from", memoryFrom, 0L);
        editor.getPutLong("memory-to", memoryTo, -1L);
        editor.getPutLong("nearby-distance", nearbyDistance, 512L);
        long[] toolbarButtons = TOOLBAR_BUTTONS;
        for (int index = 0; index < toolbarButtons.length; index++) {
            editor.getPutLong("toolbar-buttons-" + index, toolbarButtons[index], -1L);
        }
    }

    public static ImageView fitIcon(ImageView imageView) {
        int size = Tools.getH();
        return fitIconInBox(imageView, size, size);
    }

    public static ImageView fitIconWithSize(ImageView imageView, int iconSizeDp) {
        int size = Tools.getH();
        return fitIconInBoxWithSize(imageView, size, size, iconSizeDp);
    }

    public static ImageView fitIconInBox(ImageView imageView, int minWidth, int minHeight) {
        return fitIconInBoxWithSize(imageView, minWidth, minHeight, getIconSizeDp());
    }

    public static ImageView fitIconInBoxWithSize(ImageView imageView, int minWidth, int minHeight, int iconSizeDp) {
        imageView.setAdjustViewBounds(false);
        imageView.setMinimumWidth(minWidth);
        imageView.setMinimumHeight(minHeight);
        int iconSizePx = (int) Tools.getDisplayMetrics(iconSizeDp);
        int left = minWidth > iconSizePx ? (minWidth - iconSizePx) / 2 : 0;
        int top = minHeight > iconSizePx ? (minHeight - iconSizePx) / 2 : 0;
        imageView.setPadding(left, top, left, top);
        try {
            imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        } catch (Throwable e) {
            WriteHelper.getThrowable(e);
        }
        imageView.invalidate();
        return imageView;
    }

    public static ImageView setSquareSize(ImageView imageView, int minWidth) {
        imageView.setAdjustViewBounds(false);
        imageView.setMinimumWidth(minWidth);
        imageView.setMinimumHeight(minWidth);
        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.width = minWidth;
            layoutParams.height = minWidth;
            imageView.setLayoutParams(layoutParams);
        }
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        imageView.invalidate();
        return imageView;
    }

    /** Packs option values into the daemon/UI flag words and caches the remaining values in static fields. */
    /** Packs option values into the daemon/UI flag words and caches the remaining values in static fields. */
    public static void applyOptions() {
        DeclaredFieldHelper options = declaredFieldHelper;
        int daemonFlags = ((ConfigOption) options.get(R.id.config_reset_on_exit)).intValue6 == 1 ? 2 : 0;
        if (((ConfigOption) options.get(R.id.selinux)).intValue6 == 1) {
            daemonFlags |= 4;
        }
        if (((ConfigOption) options.get(R.id.config_deep_read)).intValue6 == 0) {
            daemonFlags |= 65536;
        }
        if (((ConfigOption) options.get(R.id.config_calls)).intValue6 == 1) {
            daemonFlags |= 2048;
        }
        if (((ConfigOption) options.get(R.id.config_waitpid)).intValue6 == 1) {
            daemonFlags |= 4096;
        }
        if (((ConfigOption) options.get(R.id.config_fast_freeze)).intValue6 == 1) {
            daemonFlags |= 262144;
        }
        int skipMemory = ((ConfigOption) options.get(R.id.config_skip_memory)).intValue6;
        if (skipMemory == 1) {
            daemonFlags |= 1;
        }
        if (skipMemory == 2) {
            daemonFlags |= 1025;
        }
        int memoryAccess = ((ConfigOption) options.get(R.id.config_memory_access)).intValue6;
        if (memoryAccess == 1) {
            daemonFlags |= 8;
        }
        if (memoryAccess == 2) {
            daemonFlags |= 16;
        }
        int preventUnload = ((ConfigOption) options.get(R.id.config_prevent_unload)).intValue6;
        if (preventUnload == 1) {
            daemonFlags |= 32;
        }
        if (preventUnload == 2 || preventUnload == 3) {
            daemonFlags |= 64;
        }
        int hideFromGame = ((ConfigOption) options.get(R.id.config_hide_from_game)).intValue6;
        if ((hideFromGame & 1) != 0) {
            daemonFlags |= 128;
        }
        if ((hideFromGame & 2) != 0) {
            daemonFlags |= 256;
        }
        if ((hideFromGame & 4) != 0) {
            daemonFlags |= 512;
        }
        if ((hideFromGame & 8) != 0) {
            daemonFlags |= 32768;
        }
        int ptraceBypass = ((ConfigOption) options.get(R.id.config_ptrace_bypass_mode)).intValue6;
        if (ptraceBypass == 1) {
            daemonFlags |= 8192;
        }
        if (ptraceBypass == 2) {
            daemonFlags |= 16384;
        }
        if (ptraceBypass == 3) {
            daemonFlags |= 131072;
        }
        intValue = daemonFlags;
        int uiFlags = ((ConfigOption) options.get(R.id.config_keyboard)).intValue6 == 1 ? 1 : 0;
        if (((ConfigOption) options.get(R.id.config_acceleration)).intValue6 == 1) {
            uiFlags |= 2;
        }
        if (((ConfigOption) options.get(R.id.config_autopause)).intValue6 == 1) {
            uiFlags |= 4;
        }
        if (((ConfigOption) options.get(R.id.config_suggestions)).intValue6 == 1) {
            uiFlags |= 8;
        }
        if (((ConfigOption) options.get(R.id.config_indent)).intValue6 == 1) {
            uiFlags |= 16;
        }
        if (((ConfigOption) options.get(R.id.config_use_sound_effects)).intValue6 == 1) {
            uiFlags |= 32;
        }
        if (((ConfigOption) options.get(R.id.config_kbd_small)).intValue6 == 1) {
            uiFlags |= 64;
        }
        if (((ConfigOption) options.get(R.id.config_time_jump_panel)).intValue6 == 1) {
            uiFlags |= 128;
        }
        if (((ConfigOption) options.get(R.id.config_use_notification)).intValue6 == 1) {
            uiFlags |= 256;
        }
        if (((ConfigOption) options.get(R.id.config_check_libs)).intValue6 == 1) {
            uiFlags |= 2048;
        }
        if (((ConfigOption) options.get(R.id.config_ignore_unknown_chars)).intValue6 == 1) {
            uiFlags |= 4096;
        }
        if (((ConfigOption) options.get(R.id.config_prevent_unload)).intValue6 == 3) {
            uiFlags |= 8192;
        }
        if (((ConfigOption) options.get(R.id.config_vspace_root)).intValue6 == 1) {
            uiFlags |= 512;
        }
        if (((ConfigOption) options.get(R.id.config_visible_type)).intValue6 == 1) {
            uiFlags |= 1024;
        }
        intValue2 = uiFlags;
        ((ConfigOption) options.get(R.id.config_number_locale)).applyValue();
        fillToolbar = ((ConfigOption) options.get(R.id.config_fill_toolbar)).intValue6;
        dataInRam = ((ConfigOption) options.get(R.id.config_ram)).intValue6;
        searchRanges = ((ConfigOption) options.get(R.id.config_ranges)).intValue6;
        searchHelper = ((ConfigOption) options.get(R.id.config_search_helper)).intValue6;
        speedsParams = ((ConfigOption) options.get(R.id.config_speeds_params)).intValue6;
        freezeInterval = ((ConfigOption) options.get(R.id.config_freeze_interval)).intValue6;
        savedListUpdateInterval = ((ConfigOption) options.get(R.id.config_saved_list_updates_interval)).intValue6;
        iconsSize = ((ConfigOption) options.get(R.id.config_icons_size)).intValue6;
        toolbars = ((ConfigOption) options.get(R.id.config_toolbars)).intValue6;
        smallListItems = ((ConfigOption) options.get(R.id.config_use_small_list_items)).intValue6;
        backgrounds = ((ConfigOption) options.get(R.id.config_backgrounds)).intValue6;
        xorKey = ((ConfigOption) options.get(R.id.config_xor_key)).getLongValue();
        floatWindowType = ((ConfigOption) options.get(R.id.config_float_type)).intValue6;
        floatWindowFlags = ((ConfigOption) options.get(R.id.config_float_flags)).intValue6;
        timeJumpLast = ((ConfigOption) options.get(R.id.config_time_jump_last)).intValue6;
        hotKey = ((ConfigOption) options.get(R.id.config_hot_key)).intValue6;
        historyLimit = ((ConfigOption) options.get(R.id.config_history_limit)).intValue6;
        copyParams = ((ConfigOption) options.get(R.id.config_copy_params)).intValue6;
        contextSource = ((ConfigOption) options.get(R.id.config_context_source)).intValue6;
        interceptMask = (((long) ((ConfigOption) options.get(R.id.config_speedhack_intercept)).intValue6) & 2097151) | (((long) ((ConfigOption) options.get(R.id.config_unrandomizer_intercept)).intValue6) << 21);
    }

    /** Merges newly discovered hot-key codes into the sorted, de-duplicated list offered by the hot-key option. */
    /** Merges newly discovered hot-key codes into the sorted, de-duplicated list offered by the hot-key option. */
    public static void addHotKeyCodes(int[] newKeyCodes) {
        if (newKeyCodes == null || newKeyCodes.length == 0) {
            return;
        }
        int[] knownKeyCodes = hotKeyCodes;
        int knownCount = knownKeyCodes.length;
        int newCount = newKeyCodes.length;
        int total = knownCount + newCount;
        int[] merged = new int[total];
        System.arraycopy(knownKeyCodes, 0, merged, 0, knownCount);
        System.arraycopy(newKeyCodes, 0, merged, knownCount, newCount);
        Arrays.sort(merged);
        int uniqueCount = 1;
        for (int i = 1; i < total; i++) {
            int keyCode = merged[i];
            if (keyCode != merged[i - 1]) {
                merged[uniqueCount] = keyCode;
                uniqueCount++;
            }
        }
        hotKeyCodes = Arrays.copyOf(merged, uniqueCount);
    }

    /** Multi-choice bit-mask option with N numbered bits (speedhack/unrandomizer intercept); changes require a restart. */
    public static class ConfigOptionInterceptBits extends ConfigOptionMultiChoice {
        private final int bitCount;

        public ConfigOptionInterceptBits(int id, int titleRes, int[] itemNameRes, int defaultValue, String key, boolean perProcess, int bitCount) {
            super(id, titleRes, itemNameRes, defaultValue, key, perProcess);
            this.bitCount = bitCount;
        }

        @Override
        public boolean saveFromDialog(DialogInterface dialogInterface, int which) {
            boolean saved = super.saveFromDialog(dialogInterface, which);
            if (saved) {
                Tools.handleH1(R.string.need_restart);
            }
            return saved;
        }

        @Override
        protected void buildItems() {
            super.buildItems();
            if (this.itemValues == null) {
                int count = this.bitCount;
                int[] values = new int[count];
                CharSequence[] names = new CharSequence[count];
                for (int bit = 0; bit < count; bit++) {
                    values[bit] = 1 << bit;
                    names[bit] = Integer.toString(bit + 1);
                }
                this.itemValues = values;
                this.charSequenceArray3 = names;
                this.intArray2 = null;
            }
        }
    }

    /** Single-choice option available only when the daemon is running (memory access mode). */
    static class ConfigMemoryAccessOption extends ConfigSingleChoiceOption {
        ConfigMemoryAccessOption(int id, int titleRes, int[] itemNameRes, int defaultValue, String key, boolean perProcess) {
            super(id, titleRes, itemNameRes, defaultValue, key, perProcess);
        }

        @Override
        public void showDialog() {
            if (ServiceDialogHelper.isY()) {
                super.showDialog();
            }
        }
    }

    /** Hidden option with no dialog: a persisted value set programmatically (float type, kbd size, etc.). */
    public static class ConfigHiddenOption extends ConfigOption {
        public ConfigHiddenOption(int id, int titleRes, int defaultValue, String key, boolean perProcess) {
            super(id, titleRes, defaultValue, key, perProcess);
        }

        @Override
        public void showDialog() {
        }

        @Override
        public boolean saveFromDialog(DialogInterface dialogInterface, int which) {
            return false;
        }
    }

    /** Context that reports the virtual-space host package as its own package name. */
    public static class HostPackageContextWrapper extends ContextWrapper {
        public HostPackageContextWrapper(Context context) {
            super(context);
        }

        @Override
        public String getOpPackageName() {
            WriteHelper.getD("Use 2 " + Config.vSpaceHostPackage + " instead of " + getBaseContext().getPackageName());
            return Config.vSpaceHostPackage;
        }

        @Override
        public String getPackageName() {
            WriteHelper.getD("Use 1 " + Config.vSpaceHostPackage + " instead of " + getBaseContext().getPackageName());
            return Config.vSpaceHostPackage;
        }
    }

    /** Number-locale option: lists the supported number formatting locales and applies the chosen one. */
    static class ConfigNumberLocaleOption extends ConfigSingleChoiceOption {
        ConfigNumberLocaleOption(int id, int titleRes, int[] itemNameRes, int defaultValue, String key, boolean perProcess) {
            super(id, titleRes, itemNameRes, defaultValue, key, perProcess);
        }

        private String formatLocaleLabel(String localeName) {
            Locale locale;
            try {
                if (localeName.length() == 0) {
                    locale = ToolsHelper9.getLocale();
                    localeName = Tools.getN1(R.string.default_);
                } else {
                    locale = ToolsHelper9.getSplit(localeName);
                }
                String sample = "";
                try {
                    sample = String.format(locale, "\n[%,.1f | %.2e]", Double.valueOf(-1234.0d), Double.valueOf(-4.56E-78d));
                } catch (Throwable e) {
                    WriteHelper.getThrowable(e);
                }
                return localeName + sample;
            } catch (Throwable e) {
                WriteHelper.getThrowable(e);
                return localeName;
            }
        }

        private String[] getLocaleNames() {
            return new String[]{"", "en_US", "in_ID", "ru_RU"};
        }

        @Override
        protected void applyValue() {
            if (this.intValue6 <= 0) {
                return;
            }
            String[] localeNames = getLocaleNames();
            int index = this.intValue6;
            if (index >= localeNames.length) {
                return;
            }
            ToolsHelper9.setLocale2(ToolsHelper9.getSplit(localeNames[index]));
        }

        @Override
        public boolean saveFromDialog(DialogInterface dialogInterface, int which) {
            boolean saved = super.saveFromDialog(dialogInterface, which);
            if (saved) {
                SettingsListAdapter.showRestartPrompt();
            }
            return saved;
        }

        @Override
        protected void buildItems() {
            super.buildItems();
            if (this.charSequenceArray3 == null) {
                String[] localeNames = getLocaleNames();
                CharSequence[] names = new CharSequence[localeNames.length];
                for (int i = 0; i < localeNames.length; i++) {
                    names[i] = formatLocaleLabel(localeNames[i]);
                }
                this.charSequenceArray3 = names;
            }
        }
    }

    /** Option "data in RAM": how much of the found data (in MB steps up to device RAM) is kept in memory. */
    static class ConfigDataInRamOption extends ConfigSingleChoiceOption {
        ConfigDataInRamOption(int id, int titleRes, int[] itemNameRes, int defaultValue, String key, boolean perProcess) {
            super(id, titleRes, itemNameRes, defaultValue, key, perProcess);
        }

        private String formatRamLimit(int value) {
            if (value == Integer.MAX_VALUE) {
                return DHelper.getF(R.string.yes);
            }
            if (value == 0) {
                return DHelper.getF(R.string.no);
            }
            return Tools.getConfigNumberLocale(DHelper.getF(R.string.first_mb), Integer.valueOf(Math.round((value * 5.0f) / 1024.0f)));
        }

        @Override
        protected void buildItems() {
            super.buildItems();
            if (this.itemValues == null) {
                int totalMemKb = Tools.getFind();
                int stepCount = totalMemKb > 0 ? ((int) Math.floor(Math.log(totalMemKb / 5.0f) / Math.log(2.0d))) - 8 : 0;
                if (stepCount <= 0) {
                    stepCount = 7;
                }
                if (stepCount >= 20) {
                    stepCount = 20;
                }
                int itemCount = stepCount + 2;
                int[] values = new int[itemCount];
                CharSequence[] names = new CharSequence[itemCount];
                values[0] = 0;
                names[0] = DHelper.getF(R.string.no);
                int yesIndex = stepCount + 1;
                values[yesIndex] = Integer.MAX_VALUE;
                names[yesIndex] = DHelper.getF(R.string.yes);
                String firstMbFormat = DHelper.getF(R.string.first_mb);
                for (int step = 1; step <= stepCount; step++) {
                    int value = 1 << (step + 8);
                    values[step] = value;
                    names[step] = Tools.getConfigNumberLocale(firstMbFormat, Integer.valueOf(Math.round((value * 5.0f) / 1024.0f)));
                }
                this.itemValues = values;
                this.charSequenceArray3 = names;
                this.intArray2 = null;
            }
        }

        @Override
        public String toString() {
            return Tools.getN1(this.intValue4) + ": " + formatRamLimit(this.intValue6);
        }
    }

    /** Option "prevent unload" that shows a FAQ hint when the highest level is chosen. */
    static class ConfigPreventUnloadOption extends ConfigSingleChoiceOption {
        ConfigPreventUnloadOption(int id, int titleRes, int[] itemNameRes, int defaultValue, String key, boolean perProcess, int helpRes) {
            super(id, titleRes, itemNameRes, defaultValue, key, perProcess, helpRes);
        }

        @Override
        public boolean saveFromDialog(DialogInterface dialogInterface, int which) {
            boolean saved = super.saveFromDialog(dialogInterface, which);
            if (saved && this.intValue6 == 3) {
                KeyboardHelper.handleBuilder(KeyboardHelper.getBuilder2(Tools.getContext2()).setMessage(DHelper.getF(R.string.help_faq_33_a)).setNegativeButton(R.string.ok, (DialogInterface.OnClickListener) null));
            }
            return saved;
        }
    }

    /** Icons size option: seek bar dialog with a live preview icon. */
    static class ConfigIconsSizeOption extends ConfigOptionSeek {
        private WeakReference previewIconRef;

        ConfigIconsSizeOption(int id, int titleRes, int max, int defaultValue, String key, boolean perProcess, int helpRes) {
            super(id, titleRes, max, defaultValue, key, perProcess, helpRes);
            this.previewIconRef = new WeakReference(null);
        }

        @Override
        protected void showOptionSeek() {
            super.showOptionSeek();
            SeekBar seekBar = (SeekBar) this.seekBarRef.get();
            if (seekBar == null) {
                return;
            }
            ImageView imageView = new ImageView(seekBar.getContext());
            imageView.setImageResource(R.drawable.ic_tooltip_edit_white_24dp);
            this.previewIconRef = new WeakReference(imageView);
            Config.fitIconWithSize(imageView, Config.iconSizeDpForLevel(seekBar.getProgress()));
            ViewParent parent = seekBar.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).addView(imageView);
            }
        }

        @Override
        public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
            ImageView imageView = (ImageView) this.previewIconRef.get();
            if (imageView == null) {
                return;
            }
            Config.fitIconWithSize(imageView, Config.iconSizeDpForLevel(progress));
        }
    }

    static class MainServiceClickListener extends ConfigSingleChoiceOption {
        MainServiceClickListener(int id, int titleRes, int[] itemNameRes, int defaultValue, String key, boolean perProcess) {
            super(id, titleRes, itemNameRes, defaultValue, key, perProcess);
        }

        @Override
        public boolean saveFromDialog(DialogInterface dialogInterface, int which) {
            boolean saved = super.saveFromDialog(dialogInterface, which);
            if (saved) {
                MainService.instance.hotPoint2.runZ();
            }
            return saved;
        }
    }

    static class MultiChoiceClickListener extends ConfigOptionMultiChoice {
        MultiChoiceClickListener(int id, int titleRes, int[] itemNameRes, int defaultValue, String key, boolean perProcess) {
            super(id, titleRes, itemNameRes, defaultValue, key, perProcess);
        }

        @Override
        protected void buildItems() {
            super.buildItems();
            buildScreenItems(true);
        }
    }

    static class MultiChoiceClickListener3 extends ConfigOptionMultiChoice {
        MultiChoiceClickListener3(int id, int titleRes, int[] itemNameRes, int defaultValue, String key, boolean perProcess) {
            super(id, titleRes, itemNameRes, defaultValue, key, perProcess);
        }

        @Override
        protected void buildItems() {
            super.buildItems();
            buildScreenItems(false);
        }
    }

    static class NoClickListener extends ConfigSingleChoiceOption {
        NoClickListener(int id, int titleRes, int[] itemNameRes, int defaultValue, String key, boolean perProcess) {
            super(id, titleRes, itemNameRes, defaultValue, key, perProcess);
        }

        @Override
        public void showDialog() {
            if (ServiceDialogHelper.isY()) {
                super.showDialog();
            }
        }

        @Override
        protected void buildItems() {
            super.buildItems();
            int keyCount = Config.hotKeyCodes.length;
            int[] values = this.itemValues;
            if (values == null || values.length != keyCount + 1) {
                int itemCount = keyCount + 1;
                int[] newValues = new int[itemCount];
                CharSequence[] names = new CharSequence[itemCount];
                int index = 0;
                newValues[0] = 0;
                names[0] = DHelper.getF(R.string.no);
                while (index < keyCount) {
                    int keyCode = Config.hotKeyCodes[index];
                    index++;
                    newValues[index] = keyCode;
                    names[index] = Config.getKeyName(keyCode);
                }
                this.itemValues = newValues;
                this.charSequenceArray3 = names;
                this.intArray2 = null;
            }
        }

        @Override
        public String toString() {
            return Tools.getN1(this.intValue4) + ": " + Config.getKeyName(this.intValue6);
        }
    }

    static class ShowListener extends OptionEditShowListener {
        ShowListener(int id, int titleRes, int unitRes, int min, long max, int defaultValue, String key, boolean perProcess, boolean showConverter, boolean useXor, int dataType) {
            super(id, titleRes, unitRes, min, max, defaultValue, key, perProcess, showConverter, useXor, dataType);
            this.isLong = true;
        }
    }

    /** Integer option edited with a seek bar dialog. */
    public static class ConfigOptionSeek extends ConfigOption implements SeekBar.OnSeekBarChangeListener {
        int intValue3;
        protected WeakReference seekBarRef;

        public ConfigOptionSeek(int id, int titleRes, int max, int defaultValue, String key, boolean perProcess) {
            super(id, titleRes, defaultValue, key, perProcess);
            this.seekBarRef = new WeakReference(null);
            this.intValue3 = max;
        }

        public ConfigOptionSeek(int id, int titleRes, int max, int defaultValue, String key, boolean perProcess, int helpRes) {
            this(id, titleRes, max, defaultValue, key, perProcess);
            this.intValue8 = helpRes;
        }

        @Override
        public void showDialog() {
            showOptionSeek();
        }

        @Override
        public boolean saveFromDialog(DialogInterface dialogInterface, int which) {
            SeekBar seekBar = (SeekBar) this.seekBarRef.get();
            if (seekBar == null) {
                return false;
            }
            this.intValue6 = seekBar.getProgress();
            Config.save();
            return true;
        }

        protected void showOptionSeek() {
            View view = TabIndicatorHoloInflater.getInflate(R.layout.option_seek, null);
            SeekBar seekBar = (SeekBar) view.findViewById(R.id.seek);
            seekBar.setMax(this.intValue3);
            seekBar.setProgress(this.intValue6);
            seekBar.setOnSeekBarChangeListener(this);
            this.seekBarRef = new WeakReference(seekBar);
            KeyboardHelper.getAlertDialog(KeyboardHelper.getBuilder().setCustomTitle(Config.inflateOptionTitle(this.intValue4, this.intValue8, this.flag2)).setView(view).setPositiveButton(R.string.ok, this).setNegativeButton(R.string.cancel, (DialogInterface.OnClickListener) null).create());
        }

        @Override
        public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
        }

        @Override
        public void onStartTrackingTouch(SeekBar seekBar) {
        }

        @Override
        public void onStopTrackingTouch(SeekBar seekBar) {
        }

        @Override
        public String toString() {
            return Tools.getN1(this.intValue4);
        }
    }

    /** Single-choice option for "vspace-root" that asks for confirmation before enabling and offers a restart when changed. */
    static class ConfigVSpaceRootOption extends ConfigSingleChoiceOption {
        private int valueBeforeChange;

        ConfigVSpaceRootOption(int id, int titleRes, int[] itemNameRes, int defaultValue, String key, boolean perProcess, int helpRes) {
            super(id, titleRes, itemNameRes, defaultValue, key, perProcess, helpRes);
        }

        @Override
        public boolean saveFromDialog(DialogInterface dialogInterface, int which) {
            if (which < 0) {
                if (which == -2) {
                    this.intValue6 = 0;
                    Config.save();
                }
                if (Config.vSpaceReal && this.valueBeforeChange != this.intValue6) {
                    SettingsListAdapter.showRestartPrompt();
                }
                return false;
            }
            this.valueBeforeChange = this.intValue6;
            boolean saved = super.saveFromDialog(dialogInterface, which);
            if (saved) {
                if (which == 1) {
                    AlertDialog confirmDialog = KeyboardHelper.getBuilder2(Tools.getContext2()).setCustomTitle(Tools.getView2(this.intValue4)).setMessage(DHelper.getF(this.intValue8)).setPositiveButton(R.string.save, this).setNegativeButton(R.string.cancel, this).create();
                    KeyboardHelper.getAlertDialog(confirmDialog);
                    KeyboardHelper.handleOnShowListener(confirmDialog, new VSpaceRootConfirmShowListener(this, confirmDialog));
                } else if (Config.vSpaceReal && this.valueBeforeChange != this.intValue6) {
                    SettingsListAdapter.showRestartPrompt();
                }
            }
            return saved;
        }

        /** Makes links in the vspace-root confirmation dialog clickable once it is shown. */
        static class VSpaceRootConfirmShowListener implements DialogInterface.OnShowListener {

            final AlertDialog alertDialog2;

            final ConfigVSpaceRootOption config$l2;

            VSpaceRootConfirmShowListener(ConfigVSpaceRootOption option, AlertDialog alertDialog) {
                this.config$l2 = option;
                this.alertDialog2 = alertDialog;
            }

            @Override
            public void onShow(DialogInterface dialog) {
                Tools.getFindViewBy(this.alertDialog2);
            }
        }

    }

    /**
     * Numeric config option edited in a dialog with range check, default button, optional hex converter and help;
     * when {@code flag} is set the value is a full 64-bit number stored in two ints.
     */
    /**
     * Numeric config option edited in a dialog with range check, default button, optional hex converter and help;
     * when {@code flag} is set the value is a full 64-bit number stored in two ints.
     */
    public static class OptionEditShowListener extends ConfigOption implements DialogInterface.OnShowListener, View.OnClickListener {
        int intValue9;
        int intValue10;
        long longValue;
        private WeakReference weakReference3;
        private WeakReference weakReference4;
        private boolean flag3;
        private boolean flag4;
        private int intValue11;

        public OptionEditShowListener(int id, int titleRes, int unitRes, int min, long max, int defaultValue, String key, boolean perProcess) {
            super(id, titleRes, defaultValue, key, perProcess);
            this.weakReference3 = new WeakReference(null);
            this.weakReference4 = new WeakReference(null);
            this.flag3 = false;
            this.flag4 = true;
            this.intValue11 = 8;
            this.intValue9 = unitRes;
            this.intValue10 = min;
            this.longValue = max;
        }

        public OptionEditShowListener(int id, int titleRes, int unitRes, int min, long max, int defaultValue, String key, boolean perProcess, int helpRes) {
            this(id, titleRes, unitRes, min, max, defaultValue, key, perProcess);
            this.intValue8 = helpRes;
        }

        public OptionEditShowListener(int id, int titleRes, int unitRes, int min, long max, int defaultValue, String key, boolean perProcess, boolean showConverter, boolean useXor) {
            this(id, titleRes, unitRes, min, max, defaultValue, key, perProcess);
            this.flag3 = showConverter;
            this.flag4 = useXor;
        }

        public OptionEditShowListener(int id, int titleRes, int unitRes, int min, long max, int defaultValue, String key, boolean perProcess, boolean showConverter, boolean useXor, int dataType) {
            this(id, titleRes, unitRes, min, max, defaultValue, key, perProcess, showConverter, useXor);
            this.intValue11 = dataType;
        }

        private String getH() {
            int unitRes = this.intValue9;
            return unitRes == 0 ? "" : DHelper.getF(unitRes);
        }

        @Override
        public void showDialog() {
            showOptionEdit();
        }

        @Override
        public boolean saveFromDialog(DialogInterface dialogInterface, int which) {
            EditText editText = (EditText) this.weakReference4.get();
            if (editText == null) {
                return false;
            }
            try {
                String input = ErrorClickListener.getCharAt(editText.getText().toString().trim());
                TextHelperToHex number = TextHelper.getTextHelperTo4(input);
                long min = this.intValue10;
                long max = this.longValue;
                if (!this.isLong) {
                    long value = number.longValue;
                    if (value < min || value > max) {
                        throw new NumberFormatException(Tools.getConfigNumberLocale(DHelper.getF(R.string.number_out_of_range), input) + Tools.getConfigNumberLocale(" [%,d, %,d]", Long.valueOf(min), Long.valueOf(max)));
                    }
                }
                ClickEditHelper.handleB(input, this.intValue11);
                if (this.isLong) {
                    long value = number.longValue;
                    this.intValue6 = (int) value;
                    this.valueHigh = (int) (value >> 32);
                } else {
                    this.intValue6 = Math.max((int) Math.min(number.longValue, this.longValue), this.intValue10);
                }
                Config.save();
                Tools.handleWeakReference(this.weakReference3);
                return true;
            } catch (NumberFormatException e) {
                ErrorClickListener.handleError(e, editText);
                return false;
            }
        }

        protected void showOptionEdit() {
            View view = TabIndicatorHoloInflater.getInflate(R.layout.option_edit, null);
            TextView message = (TextView) view.findViewById(R.id.message);
            message.setText(DHelper.getF(this.intValue4));
            int helpRes = this.intValue8;
            if (helpRes != -1 && helpRes != 0) {
                Tools.handleIcInformationWhite(message);
                message.setOnClickListener(new ConfigOptionOkClickListener_2(this));
            }
            TextView hint = (TextView) view.findViewById(R.id.hint);
            String limitFormat = DHelper.getF(R.string.type_edit_limit);
            String minText = Tools.getConfigNumberLocale("%,d", Long.valueOf(this.isLong ? Long.MIN_VALUE : this.intValue10));
            String maxText = Tools.getConfigNumberLocale("%,d", Long.valueOf(this.isLong ? Long.MAX_VALUE : this.longValue));
            hint.setText(Tools.getConfigNumberLocale(limitFormat, minText, maxText));
            ((TextView) view.findViewById(R.id.unit)).setText(getH());
            TextView defaultView = (TextView) view.findViewById(R.id.default_);
            defaultView.setText(Tools.getN1(R.string.default_) + ": " + Tools.getConfigNumberLocale("%,d", Integer.valueOf(this.intValue5)));
            defaultView.setOnClickListener(this);
            EditText editText = (EditText) view.findViewById(R.id.number);
            editText.setText(Tools.getConfigNumberLocale("%,d", Long.valueOf(this.isLong ? getLongValue() : this.intValue6)));
            editText.setDataType(this.intValue11);
            this.weakReference4 = new WeakReference(editText);
            HexConverter hexConverter = (HexConverter) view.findViewById(R.id.number_converter);
            hexConverter.setTag(new Object[]{editText, 4});
            hexConverter.setVisibility(this.flag3 ? 0 : 8);
            hexConverter.setUseXor(this.flag4);
            AlertDialog dialog = KeyboardHelper.getBuilder().setView(InternalKeyboard.getView2(view)).setPositiveButton(R.string.ok, this).setNegativeButton(R.string.cancel, (DialogInterface.OnClickListener) null).create();
            KeyboardHelper.handleOnShowListener(dialog, this);
            this.weakReference3 = new WeakReference(dialog);
            KeyboardHelper.applyOnEditorAction(dialog, editText);
        }

        @Override
        public void onClick(View v) {
            if (v == null || v.getId() != 2131034224) {
                onClick((DialogInterface) this.weakReference3.get(), -1);
                return;
            }
            EditText editText = (EditText) this.weakReference4.get();
            if (editText != null) {
                editText.setText(Tools.getConfigNumberLocale("%,d", Integer.valueOf(this.intValue5)));
            }
        }

        @Override
        public void onShow(DialogInterface dialog) {
            Tools.isRequestFocus(dialog, -1, null, this, (EditText) this.weakReference4.get());
        }

        @Override
        public String toString() {
            return DHelper.getF(this.intValue4) + ' ' + Tools.getConfigNumberLocale("%,d", Integer.valueOf(this.intValue6)) + ' ' + getH();
        }

        static class ConfigOptionOkClickListener_2 implements View.OnClickListener {

            final OptionEditShowListener config$q2;

            ConfigOptionOkClickListener_2(OptionEditShowListener option) {
                this.config$q2 = option;
            }

            @Override
            public void onClick(View v) {
                KeyboardHelper.handleBuilder(KeyboardHelper.getBuilder().setMessage(DHelper.getF(this.config$q2.intValue4) + '\n' + DHelper.getF(this.config$q2.intValue8)).setNegativeButton(DHelper.getF(R.string.ok), (DialogInterface.OnClickListener) null));
            }
        }

    }

    static class SlowMultiChoiceClickListener extends ConfigOptionMultiChoice {
        SlowMultiChoiceClickListener(int id, int titleRes, int[] itemNameRes, int defaultValue, String key, boolean perProcess) {
            super(id, titleRes, itemNameRes, defaultValue, key, perProcess);
        }

        @Override
        protected void buildItems() {
            super.buildItems();
            if (this.itemValues == null) {
                String slowSuffix = " (" + DHelper.getF(R.string.slow) + ')';
                this.itemValues = new int[]{1, 2, 4, 8};
                this.charSequenceArray3 = new CharSequence[]{1 + slowSuffix, 2 + slowSuffix, 3 + slowSuffix, 4 + slowSuffix};
                this.intArray2 = null;
                if (this.config$p$b2 == null) {
                    this.config$p$b2 = new ConfigSlowHide1_2(this);
                }
            }
        }

        static class ConfigSlowHide1_2 implements ConfigOptionChangeListener {

            final SlowMultiChoiceClickListener config$e2;

            ConfigSlowHide1_2(SlowMultiChoiceClickListener option) {
                this.config$e2 = option;
            }

            @Override
            public void onOptionChanged(int hideFlags) {
                StringBuilder warning;
                if ((hideFlags & 1) != 0) {
                    warning = new StringBuilder();
                    warning.append(DHelper.getF(R.string.hide_1_warn));
                } else {
                    warning = null;
                }
                if ((hideFlags & 8) != 0) {
                    if (warning == null) {
                        warning = new StringBuilder();
                    } else {
                        warning.append("\n\n");
                    }
                    warning.append(DHelper.getF(R.string.hide_4_warn));
                }
                if (warning != null) {
                    KeyboardHelper.handleBuilder(KeyboardHelper.getBuilder().setMessage(warning.toString()).setPositiveButton(R.string.ok, (DialogInterface.OnClickListener) null));
                }
            }
        }

    }

}
