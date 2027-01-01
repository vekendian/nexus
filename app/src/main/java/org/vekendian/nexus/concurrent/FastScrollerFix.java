package org.vekendian.nexus.concurrent;

import android.os.Handler;
import android.view.View;
import android.widget.AbsListView;
import android.widget.ListView;

import org.vekendian.nexus.core.LooperHelper;
import org.vekendian.nexus.core.WriteHelper;



/** Shows a ListView fast-scroll thumb only while the list is scrolling and hides it one second after it stops. */
public class FastScrollerFix implements AbsListView.OnScrollListener, Runnable {

    private static final long HIDE_DELAY_MS = 1000L;

    private ListView listView;

    private int scrollState = AbsListView.OnScrollListener.SCROLL_STATE_IDLE;

    public FastScrollerFix(ListView listView) {
        this.listView = listView;
        setFastScrollShown(listView, false);
        try {
            listView.setOnScrollListener(this);
        } catch (Throwable e) {
            WriteHelper.getThrowable(e);
        }
    }

    public static void applyInsetFastScroll(ListView listView, boolean fastScrollEnabled) {
        if (listView == null) {
            return;
        }
        listView.setScrollBarStyle(View.SCROLLBARS_INSIDE_INSET);
        setFastScrollShown(listView, fastScrollEnabled);
    }

    private static void setFastScrollShown(ListView listView, boolean shown) {
        if (listView == null) {
            return;
        }
        try {
            listView.setFastScrollEnabled(shown);
        } catch (Throwable e) {
            WriteHelper.getThrowable(e);
        }
        try {
            listView.setFastScrollAlwaysVisible(shown);
        } catch (Throwable e) {
            WriteHelper.getThrowable(e);
        }
    }

    @Override
    public void onScroll(AbsListView view, int firstVisibleItem, int visibleItemCount, int totalItemCount) {
        if (scrollState != SCROLL_STATE_IDLE) {
            return;
        }
        Handler handler = LooperHelper.getHandler4();
        handler.removeCallbacks(this);
        handler.postDelayed(this, HIDE_DELAY_MS);
    }

    @Override
    public void onScrollStateChanged(AbsListView view, int scrollState) {
        this.scrollState = scrollState;
        Handler handler = LooperHelper.getHandler4();
        handler.removeCallbacks(this);
        if (scrollState != SCROLL_STATE_IDLE) {
            setFastScrollShown(listView, true);
        } else {
            handler.postDelayed(this, HIDE_DELAY_MS);
        }
    }

    @Override
    public void run() {
        setFastScrollShown(listView, false);
    }
}
