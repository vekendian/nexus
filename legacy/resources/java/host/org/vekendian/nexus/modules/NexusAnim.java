package org.vekendian.nexus.modules;

import android.content.Context;
import android.provider.Settings;
import android.view.View;
import android.view.animation.PathInterpolator;

/**
 * The one motion scale: durations, easing, and respect for the system
 * animator-duration setting.
 *
 * <p>Every Nexus animation goes through here so a user who turned
 * animations off (scale 0 — the platform's reduced-motion signal) gets
 * instant state changes everywhere, and a 0.5x/1.5x developer setting is
 * honoured by tabs, toasts, dialogs and feedback alike. Smali callers
 * (navbar label fade, panel fade-in) call {@link #durationMs(Context, int)}
 * and keep their own interpolators; Java callers use the helpers.
 */
public final class NexusAnim {

    /** Press-adjacent micro feedback. */
    public static final int MICRO_MS = 80;
    /** Tab/panel transitions (the historical 150ms). */
    public static final int SHORT_MS = 150;
    /** Dialog entry, power-card crossfade. */
    public static final int MEDIUM_MS = 220;

    private NexusAnim() {
    }

    /** The M3 emphasized enter curve. */
    public static PathInterpolator emphasized() {
        return new PathInterpolator(0.2f, 0f, 0f, 1f);
    }

    /**
     * Pure scale math (unit-testable without Android): 0 scale or a
     * non-positive base means instant; anything else scales and caps at
     * 600ms so a 10x developer setting can't make a dialog unusable.
     */
    public static long scaledDuration(long baseMs, float scale) {
        if (baseMs <= 0 || scale <= 0f) {
            return 0L;
        }
        long scaled = Math.round(baseMs * scale);
        return Math.min(scaled, 600L);
    }

    /** The system animator duration scale, 1.0 when unreadable. */
    public static float scaleOf(Context context) {
        try {
            return Settings.Global.getFloat(context.getContentResolver(),
                    Settings.Global.ANIMATOR_DURATION_SCALE, 1f);
        } catch (Throwable t) {
            return 1f;
        }
    }

    /** A base duration scaled for this device right now. */
    public static long durationMs(Context context, int baseMs) {
        return scaledDuration(baseMs, scaleOf(context));
    }

    /** Fade a view in, optionally rising {@code riseDp}. Instant at scale 0. */
    public static void fadeIn(final View view, Context context, int baseMs, int riseDp) {
        if (view == null) {
            return;
        }
        view.animate().cancel();
        long duration = durationMs(context, baseMs);
        if (duration <= 0L) {
            view.setAlpha(1f);
            view.setTranslationY(0f);
            return;
        }
        float rise = riseDp * context.getResources().getDisplayMetrics().density;
        view.setAlpha(0f);
        view.setTranslationY(rise);
        view.animate()
                .alpha(1f)
                .translationY(0f)
                .setDuration(duration)
                .setInterpolator(emphasized())
                .start();
    }

    /** Fade a view out, then hide it. Instant at scale 0. */
    public static void fadeOutHide(final View view, Context context, int baseMs) {
        if (view == null) {
            return;
        }
        view.animate().cancel();
        long duration = durationMs(context, baseMs);
        if (duration <= 0L) {
            view.setAlpha(1f);
            view.setVisibility(View.GONE);
            return;
        }
        view.animate()
                .alpha(0f)
                .setDuration(duration)
                .setInterpolator(emphasized())
                .withEndAction(new Runnable() {
                    public void run() {
                        view.setAlpha(1f);
                        view.setVisibility(View.GONE);
                    }
                })
                .start();
    }

}
