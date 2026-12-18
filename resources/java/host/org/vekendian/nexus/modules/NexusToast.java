package org.vekendian.nexus.modules;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;

/**
 * Nexus's own toast.
 *
 * <p>A stock Android toast is a white rounded rectangle with the platform's
 * typography: the one surface in the app that still belongs to another app.
 * This is the reference app's toast -- a dark pill with a status dot -- built
 * as a window instead of a view, because Nexus has to be able to say things
 * from places an activity cannot reach.
 *
 * <p>That is the real reason this is not a Toast: GameGuardian's settings
 * list and its permission prompt are separate overlay windows, and a normal
 * toast is drawn *behind* an overlay. The feedback after a module is
 * installed would have been invisible exactly when the user needed it. The
 * window here is the same kind of overlay the dialogs use, so it lands on top.
 */
public final class NexusToast {

    /** Neutral feedback. */
    public static final int NEUTRAL = 0;
    /** Something worked. */
    public static final int OK = 1;
    /** Something failed. */
    public static final int ERROR = 2;

    // One toast at a time: a second show() replaces the first instead of
    // stacking identical pills at the same gravity. Main-thread confined
    // (present/dismiss only run through the main handler), so no locking.
    private static View current;
    private static Handler currentHandler;
    private static Runnable currentDismiss;

    private static final long SHORT_MS = 1600L;
    private static final long LONG_MS = 2600L;

    private NexusToast() {
    }

    public static void show(Context context, String message, int kind) {
        if (context == null || message == null || message.length() == 0) {
            return;
        }
        showTimed(context, message, kind,
                kind == NEUTRAL ? SHORT_MS : LONG_MS);
    }

    /**
     * Show a neutral toast with an Android Toast duration constant
     * (0 = short, nonzero = long). Used by the patched stock GG toast sites so
     * they keep their duration while wearing Nexus's themed pill.
     */
    public static void showText(Context context, String message, int duration) {
        if (context == null || message == null || message.length() == 0) {
            return;
        }
        showTimed(context, message, NEUTRAL,
                duration != 0 ? LONG_MS : SHORT_MS);
    }

    private static void showTimed(Context context, String message, int kind,
                                  long durationMs) {
        if (context == null || message == null || message.length() == 0) {
            return;
        }
        final Context base = NexusHost.app() != null ? NexusHost.app() : context;
        final int showKind = kind;
        final long showMs = durationMs;
        new Handler(Looper.getMainLooper()).post(new Runnable() {
            public void run() {
                present(base, message, showKind, showMs);
            }
        });
    }

    private static void present(Context base, String message, int kind,
                                long durationMs) {
        try {
            // Resolve the palette at present time through the persisted
            // ui-mode: a raw application context would keep the system night
            // bits and paint dark-theme ink on a light toast (or vice versa).
            final Context context = NexusHost.wrapUiMode(base);
            if (context == null) {
                return;
            }
            WindowManager wm = (WindowManager) context.getSystemService(
                    Context.WINDOW_SERVICE);
            if (wm == null) {
                return;
            }
            dismissCurrent(wm);
            final View pill = build(context, message, kind);
            WindowManager.LayoutParams lp = new WindowManager.LayoutParams(
                    ViewGroup.LayoutParams.WRAP_CONTENT,
                    ViewGroup.LayoutParams.WRAP_CONTENT,
                    overlayType(),
                    WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE
                            | WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE,
                    android.graphics.PixelFormat.TRANSLUCENT);
            lp.gravity = Gravity.BOTTOM | Gravity.CENTER_HORIZONTAL;
            lp.y = -dp(context, 104);
            wm.addView(pill, lp);

            // Slide-in animation
            pill.setTranslationY(dp(context, 100));
            pill.setAlpha(0f);
            pill.animate()
                    .translationY(0)
                    .alpha(1f)
                    .setDuration(NexusAnim.durationMs(context, NexusAnim.MEDIUM_MS))
                    .setInterpolator(NexusAnim.emphasized())
                    .start();

            // No swipe-to-dismiss: the window is FLAG_NOT_TOUCHABLE (a toast
            // must never steal touches from the game under it), so a touch
            // listener here could never fire. Auto-dismiss only.

            final Handler handler = new Handler(Looper.getMainLooper());
            Runnable dismiss = new Runnable() {
                public void run() {
                    dismissWithAnimation(pill, wm);
                }
            };
            current = pill;
            currentHandler = handler;
            currentDismiss = dismiss;
            handler.postDelayed(dismiss, durationMs);
        } catch (Throwable t) {
            NexusHost.log("toast failed: " + ModuleLoader.describe(t));
        }
    }

    /** Remove the showing toast instantly (replacement path). */
    private static void dismissCurrent(WindowManager wm) {
        if (currentHandler != null && currentDismiss != null) {
            currentHandler.removeCallbacks(currentDismiss);
        }
        if (current != null) {
            try {
                wm.removeView(current);
            } catch (Throwable ignored) {}
        }
        current = null;
        currentHandler = null;
        currentDismiss = null;
    }

    private static void dismissWithAnimation(final View pill, final WindowManager wm) {
        if (pill == null || wm == null) return;
        pill.animate()
                .translationY(dp(pill.getContext(), 100))
                .alpha(0f)
                .setDuration(NexusAnim.durationMs(pill.getContext(), NexusAnim.SHORT_MS))
                .setInterpolator(new android.view.animation.AccelerateInterpolator())
                .withEndAction(new Runnable() {
                    public void run() {
                        try {
                            wm.removeView(pill);
                        } catch (Throwable ignored) {}
                        if (current == pill) {
                            current = null;
                            currentHandler = null;
                            currentDismiss = null;
                        }
                    }
                })
                .start();
    }

    private static View build(Context context, String message, int kind) {
        LinearLayout pill = new LinearLayout(context);
        pill.setOrientation(LinearLayout.HORIZONTAL);
        pill.setGravity(Gravity.CENTER_VERTICAL);
        int bg = NexusHost.resourceId(context, "nexus_bg_toast", "drawable");
        if (bg != 0) {
            pill.setBackgroundResource(bg);
        }
        pill.setPadding(dp(context, 16), dp(context, 12), dp(context, 20),
                dp(context, 12));

        View dot = new View(context);
        GradientDrawable shape = new GradientDrawable();
        shape.setShape(GradientDrawable.OVAL);
        shape.setColor(dotColor(context, kind));
        dot.setBackground(shape);
        LinearLayout.LayoutParams dotParams = new LinearLayout.LayoutParams(
                dp(context, 8), dp(context, 8));
        dotParams.rightMargin = dp(context, 12);
        pill.addView(dot, dotParams);

        TextView text = new TextView(context);
        text.setText(message);
        // Resolve the colour ID to ARGB: passing the ID itself to
        // setTextColor reads 0x7f06xxxx as a half-transparent navy.
        int colourId = NexusHost.resourceId(context, "nexus_text", "color");
        int colour = 0xffffffff;
        if (colourId != 0) {
            try {
                colour = context.getResources().getColor(colourId);
            } catch (Throwable ignored) {
                // keep the white fallback
            }
        }
        text.setTextColor(colour);
        text.setTextSize(14f);
        text.setMaxWidth(dp(context, 280));
        pill.addView(text);

        FrameLayout frame = new FrameLayout(context);
        frame.addView(pill);
        return frame;
    }

    /**
     * The dot's colour: green for ok, red for a failure, orange otherwise.
     *
     * <p>Orange is the accent, so a neutral message wears it and nothing else
     * in the toast does.
     */
    private static int dotColor(Context context, int kind) {
        if (kind != OK && kind != ERROR) {
            return NexusHost.accentColor(context);
        }
        String name = kind == OK ? "nexus_ok" : "nexus_bad";
        int id = NexusHost.resourceId(context, name, "color");
        if (id != 0) {
            try {
                return context.getResources().getColor(id);
            } catch (Throwable t) {
                // Fall through to the literal below.
            }
        }
        return kind == OK ? 0xff4ade80 : kind == ERROR ? 0xffff5c5c : 0xffff7a00;
    }

    private static int overlayType() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            return WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY;
        }
        return WindowManager.LayoutParams.TYPE_PHONE;
    }

    private static int dp(Context context, int value) {
        return (int) (value * context.getResources().getDisplayMetrics().density
                + 0.5f);
    }
}