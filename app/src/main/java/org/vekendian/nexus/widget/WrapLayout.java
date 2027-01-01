package org.vekendian.nexus.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;

import org.vekendian.nexus.core.WriteHelper;
import org.vekendian.nexus.data.ContainerArrays;



/** ViewGroup that lays children out in rows, wrapping to a new row when the width runs out (left, right or centered fill). */
public class WrapLayout extends ViewGroup {

    /** Child positions: lefts in [0, n), tops in [n, 2n) for n children. */
    private int[] childPositions;

    /** Negative: fill from the left, 0: center each row, positive: fill from the right. */
    private int fillMode;

    public WrapLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        childPositions = ContainerArrays.EMPTY_INTS;
        fillMode = -1;
    }

    /**
     * Measures the children and computes their positions into {@link #childPositions}.
     *
     * @param force recompute even when positions for the current child count are cached
     * @return the content height including padding, or 0 when the cached positions were kept
     */
    private int computeLayout(boolean force, int totalWidth, int availableHeight) {
        int childCount = getChildCount();
        if (!force && childPositions.length == childCount * 2)
            return 0;
        boolean centered = fillMode == 0;
        boolean rightToLeft = fillMode > 0;
        int[] positions = new int[childCount * 2];
        int[] childHeights = new int[childCount];
        int[] childWidths = rightToLeft ? new int[childCount] : null;
        int endPadding;
        int startPadding;
        if (rightToLeft) {
            endPadding = getPaddingLeft();
            startPadding = getPaddingRight();
        } else {
            endPadding = getPaddingRight();
            startPadding = getPaddingLeft();
        }
        int rowEnd = totalWidth - endPadding;
        int rowWidth = rowEnd - startPadding;
        int rowTop = getPaddingTop();
        int x = startPadding;
        int rowHeight = 0;
        int rowStart = 0;
        // In centered mode children alternate left/right of the row center; these track how far each side reaches.
        int leftExtent = 0;
        int rightExtent = 0;
        int rowIndex = 0;
        for (int index = 0; index < childCount; index++) {
            View child = childAtOrNull(index);
            if (child == null)
                continue;
            if (child.getVisibility() == View.GONE) {
                if (child instanceof ToolbarButton)
                    ((ToolbarButton) child).setIconShown(false);
                continue;
            }
            measureChildInRow(child, rowWidth, availableHeight);
            int measuredWidth = child.getMeasuredWidth();
            int measuredHeight = child.getMeasuredHeight();
            if (x > startPadding && x + measuredWidth > rowEnd) {
                alignRow(positions, childHeights, childCount, rowStart, index, rowHeight,
                        centered, (startPadding + ((rowWidth - x) / 2)) - leftExtent);
                rowIndex++;
                rowTop += rowHeight;
                x = startPadding;
                rowStart = index;
                rowHeight = measuredHeight;
                leftExtent = 0;
                rightExtent = 0;
            } else if (rowHeight < measuredHeight) {
                rowHeight = measuredHeight;
            }
            if (!centered) {
                positions[index] = x;
            } else if ((index - rowStart) % 2 != 0) {
                positions[index] = rightExtent;
                rightExtent += measuredWidth;
            } else {
                leftExtent -= measuredWidth;
                positions[index] = leftExtent;
            }
            positions[childCount + index] = rowTop;
            childHeights[index] = measuredHeight;
            if (rightToLeft)
                childWidths[index] = measuredWidth;
            x += measuredWidth;
            if (child instanceof ToolbarButton)
                ((ToolbarButton) child).setIconShown(rowIndex == 0);
        }
        alignRow(positions, childHeights, childCount, rowStart, childCount, rowHeight,
                centered, (startPadding + ((rowWidth - x) / 2)) - leftExtent);
        if (rightToLeft) {
            for (int i = 0; i < childCount; i++)
                positions[i] = (totalWidth - positions[i]) - childWidths[i];
        }
        childPositions = positions;
        return rowTop + rowHeight + getPaddingBottom();
    }

    private View childAtOrNull(int index) {
        try {
            return getChildAt(index);
        } catch (ArrayIndexOutOfBoundsException ignored) {
            return null;
        }
    }

    private static void measureChildInRow(View child, int rowWidth, int availableHeight) {
        LayoutParams params = child.getLayoutParams();
        int widthSpec;
        if (params.width == LayoutParams.MATCH_PARENT)
            widthSpec = MeasureSpec.makeMeasureSpec(rowWidth, MeasureSpec.EXACTLY);
        else if (params.width > 0)
            widthSpec = MeasureSpec.makeMeasureSpec(params.width, MeasureSpec.EXACTLY);
        else
            widthSpec = MeasureSpec.makeMeasureSpec(rowWidth, MeasureSpec.AT_MOST);
        int heightSpec = params.height > 0
                ? MeasureSpec.makeMeasureSpec(params.height, MeasureSpec.EXACTLY)
                : MeasureSpec.makeMeasureSpec(availableHeight, MeasureSpec.UNSPECIFIED);
        child.measure(widthSpec, heightSpec);
    }

    /** Centers children [from, to) vertically within the row and, in centered mode, shifts them horizontally by centerShift. */
    private static void alignRow(int[] positions, int[] childHeights, int childCount, int from, int to,
                                 int rowHeight, boolean centered, int centerShift) {
        for (int i = from; i < to; i++) {
            int topIndex = childCount + i;
            positions[topIndex] = positions[topIndex] + ((rowHeight - childHeights[i]) / 2);
            if (centered)
                positions[i] = positions[i] + centerShift;
        }
    }

    @Override
    protected boolean checkLayoutParams(ViewGroup.LayoutParams p) {
        return p instanceof ViewGroup.LayoutParams;
    }

    @Override
    protected ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new ViewGroup.LayoutParams(ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT);
    }

    @Override
    protected void onConfigurationChanged(Configuration newConfig) {
        super.onConfigurationChanged(newConfig);
        int childCount = getChildCount();
        boolean hasToolbarButtons = false;
        for (int i = 0; i < childCount; i++) {
            View child = childAtOrNull(i);
            // Rows may change with the new width, so icons are reloaded on the next layout pass.
            if (child instanceof ToolbarButton) {
                ((ToolbarButton) child).setIconShown(false);
                hasToolbarButtons = true;
            }
        }
        if (hasToolbarButtons) {
            requestLayout();
        }
    }

    @Override
    protected void onLayout(boolean changed, int left, int top, int right, int bottom) {
        int childCount = getChildCount();
        computeLayout(false, right - left, bottom - top);
        int[] positions = childPositions;
        for (int i = 0; i < childCount; i++) {
            try {
                View child = getChildAt(i);
                if (child != null && child.getVisibility() != View.GONE) {
                    int measuredWidth = child.getMeasuredWidth();
                    int measuredHeight = child.getMeasuredHeight();
                    int childLeft = positions[i];
                    int childTop = positions[childCount + i];
                    child.layout(childLeft, childTop, childLeft + measuredWidth, childTop + measuredHeight);
                }
            } catch (ArrayIndexOutOfBoundsException ignored) {
                // children and cached positions out of sync; skip this child
            }
        }
    }

    @Override
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        int width = MeasureSpec.getSize(widthMeasureSpec);
        int height = MeasureSpec.getSize(heightMeasureSpec);
        int contentHeight = computeLayout(true, width, height);
        setMeasuredDimension(width, resolveSize(contentHeight, heightMeasureSpec));
    }

    @Override
    public void playSoundEffect(int soundConstant) {
        try {
            super.playSoundEffect(soundConstant);
        } catch (Throwable e) {
            WriteHelper.getThrowable(e);
        }
    }

    @Override
    public void sendAccessibilityEvent(int eventType) {
        try {
            super.sendAccessibilityEvent(eventType);
        } catch (Throwable e) {
            WriteHelper.getThrowable(e);
        }
    }

    public void setFill(int fillMode) {
        int oldFillMode = this.fillMode;
        this.fillMode = fillMode;
        if (oldFillMode != fillMode) {
            requestLayout();
            postInvalidate();
        }
    }
}
