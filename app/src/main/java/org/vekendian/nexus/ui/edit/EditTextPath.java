package org.vekendian.nexus.ui.edit;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.DragEvent;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.AutoCompleteTextView;
import android.widget.TextView;


import java.lang.reflect.Field;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Filter;
import android.widget.Filterable;
import org.vekendian.nexus.R;
import java.io.File;
import java.util.ArrayList;
import java.util.Locale;

import org.vekendian.nexus.config.Config;
import org.vekendian.nexus.core.CallbackK0;
import org.vekendian.nexus.core.LastRunFailedHelper;
import org.vekendian.nexus.core.WriteHelper;
import org.vekendian.nexus.ui.base.TabIndicatorHoloInflater;
import org.vekendian.nexus.ui.view.PathSelector;
import org.vekendian.nexus.ui.view.PathSelectorHelper;


/** Multi-line path input with file-system autocompletion; the path type selects which files are suggested. */
public class EditTextPath extends AutoCompleteTextView implements CallbackK0 {

    /** IME_FLAG_NO_ENTER_ACTION | NO_ACCESSORY_ACTION | NO_EXTRACT_UI | NO_FULLSCREEN. */
    private static final int REQUIRED_IME_FLAGS = 1912602624;

    int intValue2;

    private int dataType;

    public EditTextPath(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        intValue2 = 0;
        dataType = -1;
        setAdapter(new SuggestionAdapter(this));
        if (!isInEditMode()) {
            setInputType((Config.intValue2 & 8) != 0 ? 1 : 524289);
        }
        setSingleLine(true);
        setSelectAllOnFocus(true);
        setMinEms(10);
        setCursorVisible(true);
        setFocusableInTouchMode(true);
        try {
            Field cursorDrawableField = TextView.class.getDeclaredField("mCursorDrawableRes");
            cursorDrawableField.setAccessible(true);
            cursorDrawableField.set(this, 0);
        } catch (Exception ignored) {
        }
        if (!isInEditMode()) {
            EditText.handleAbcTextfieldDefault(this);
        }
        setInputType(getInputType() | 262144);
        setHorizontallyScrolling(false);
        setMaxLines(Integer.MAX_VALUE);
    }

    @Override
    public void dispatchWindowFocusChanged(boolean hasFocus) {
        try {
            super.dispatchWindowFocusChanged(hasFocus);
        } catch (Throwable e) {
            WriteHelper.getThrowable(e);
        }
    }

    @Override
    protected void drawableStateChanged() {
        try {
            super.drawableStateChanged();
        } catch (ArrayIndexOutOfBoundsException e) {
            WriteHelper.getThrowable(e);
        }
    }

    @Override
    public int getDataType() {
        return dataType;
    }

    public int getPathType() {
        return intValue2;
    }

    public boolean getSecClipboardEnabled() {
        return false;
    }

    @Override
    public void invalidateDrawable(Drawable drawable) {
        try {
            super.invalidateDrawable(drawable);
        } catch (NoSuchFieldError e) {
            WriteHelper.getThrowable(e);
        }
    }

    @Override
    public boolean onDragEvent(DragEvent event) {
        try {
            return super.onDragEvent(event);
        } catch (Throwable e) {
            WriteHelper.getThrowable(e);
            return false;
        }
    }

    @Override
    protected void onDraw(Canvas canvas) {
        try {
            super.onDraw(canvas);
        } catch (ArrayIndexOutOfBoundsException | NullPointerException e) {
            WriteHelper.getThrowable(e);
        }
    }

    @Override
    protected void onFocusChanged(boolean focused, int direction, Rect previouslyFocusedRect) {
        try {
            int imeOptions = super.getImeOptions();
            if ((imeOptions & REQUIRED_IME_FLAGS) != REQUIRED_IME_FLAGS) {
                super.setImeOptions(imeOptions | REQUIRED_IME_FLAGS);
            }
        } catch (Throwable e) {
            WriteHelper.getThrowable(e);
        }
        try {
            super.onFocusChanged(focused, direction, previouslyFocusedRect);
        } catch (Throwable e) {
            WriteHelper.getThrowable(e);
        }
    }

    @Override
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo info) {
        try {
            super.onInitializeAccessibilityNodeInfo(info);
        } catch (NullPointerException e) {
            WriteHelper.getThrowable(e);
        }
    }

    @Override
    public boolean onKeyPreIme(int keyCode, KeyEvent event) {
        // Enter picks the suggestion instead of reaching the dialog while the popup is open.
        boolean popupShowing = isPopupShowing();
        if (keyCode == KeyEvent.KEYCODE_ENTER && popupShowing)
            return true;
        return super.onKeyPreIme(keyCode, event);
    }

    @Override
    public boolean onKeyShortcut(int keyCode, KeyEvent event) {
        try {
            return super.onKeyShortcut(keyCode, event);
        } catch (NullPointerException e) {
            WriteHelper.getThrowable(e);
            return false;
        }
    }

    @Override
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        try {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } catch (Throwable e) {
            WriteHelper.getThrowable(e);
            LastRunFailedHelper.getConfigAcceleration(Thread.currentThread(), e, false);
        }
    }

    @Override
    public boolean onTextContextMenuItem(int id) {
        try {
            return super.onTextContextMenuItem(id);
        } catch (Throwable e) {
            WriteHelper.getThrowable(e);
            return false;
        }
    }

    @Override
    public boolean onTouchEvent(MotionEvent event) {
        try {
            return super.onTouchEvent(event);
        } catch (Throwable e) {
            WriteHelper.getThrowable(e);
            return false;
        }
    }

    @Override
    public void onWindowFocusChanged(boolean hasWindowFocus) {
        try {
            super.onWindowFocusChanged(hasWindowFocus);
        } catch (Throwable e) {
            WriteHelper.getThrowable(e);
        }
    }

    @Override
    public boolean performLongClick() {
        try {
            return super.performLongClick();
        } catch (Throwable e) {
            WriteHelper.getThrowable(e);
            return false;
        }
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
    public void refreshDrawableState() {
        try {
            super.refreshDrawableState();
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

    @Override
    public void setCompoundDrawables(Drawable left, Drawable top, Drawable right, Drawable bottom) {
        try {
            super.setCompoundDrawables(left, top, right, bottom);
        } catch (StringIndexOutOfBoundsException e) {
            WriteHelper.getThrowable(e);
        }
    }

    @Override
    public void setDataType(int dataType) {
        this.dataType = dataType;
    }

    @Override
    public void setHorizontallyScrolling(boolean whether) {
        super.setHorizontallyScrolling(false);
    }

    @Override
    public void setImeOptions(int imeOptions) {
        try {
            super.setImeOptions(imeOptions | REQUIRED_IME_FLAGS);
        } catch (Throwable e) {
            WriteHelper.getThrowable(e);
        }
    }

    @Override
    public void setMaxLines(int maxLines) {
        super.setMaxLines(Integer.MAX_VALUE);
    }

    public void setPathType(int pathType) {
        intValue2 = pathType;
    }

    @Override
    public void setText(CharSequence text, TextView.BufferType type) {
        try {
            super.setText(text, type);
        } catch (NullPointerException | SecurityException e) {
            WriteHelper.getThrowable(e);
        }
    }

    /** Autocomplete adapter of EditTextPath: shows the suggested files as ".../name". */
    static class SuggestionAdapter extends BaseAdapter implements Filterable {

        final EditTextPath editTextPath2;

        File[] fileArray = null;

        final Filter filter = new EditTextPathSelectorFilter_2(this);

        public SuggestionAdapter(EditTextPath editTextPath) {
            editTextPath2 = editTextPath;
        }

        @Override
        public int getCount() {
            File[] suggestions = fileArray;
            if (suggestions == null)
                return 0;
            return suggestions.length;
        }

        @Override
        public Filter getFilter() {
            return filter;
        }

        @Override
        public Object getItem(int position) {
            File[] suggestions = fileArray;
            if (suggestions == null || position < 0 || position >= suggestions.length)
                return null;
            return suggestions[position];
        }

        @Override
        public long getItemId(int position) {
            return position;
        }

        @Override
        public View getView(int position, View convertView, ViewGroup parent) {
            if (convertView == null)
                convertView = TabIndicatorHoloInflater.getInflate2(R.layout.path_suggestion, parent, false);
            Object item = getItem(position);
            if (item instanceof File)
                ((TextView) convertView.findViewById(R.id.text1)).setText(".../" + ((File) item).getName());
            return convertView;
        }

        /** Computes path suggestions: entries of the typed directory whose names start with the typed file-name prefix. */
        static class EditTextPathSelectorFilter_2 extends Filter {

            final SuggestionAdapter editTextPath$a2;

            EditTextPathSelectorFilter_2(SuggestionAdapter adapter) {
                editTextPath$a2 = adapter;
            }

            private String toPath(CharSequence path) {
                return (path == null || path.length() == 0) ? "/" : path.toString();
            }

            @Override
            protected Filter.FilterResults performFiltering(CharSequence constraint) {
                Filter.FilterResults filterResults = new Filter.FilterResults();
                if (constraint == null)
                    return filterResults;
                String pathname = toPath(constraint);
                File file = new File(pathname);
                boolean isDirectoryPath = pathname.endsWith("/");
                File parentFile = isDirectoryPath ? file : file.getParentFile();
                String namePrefix = (isDirectoryPath ? "" : file.getName()).toLowerCase(Locale.US);
                if (!parentFile.exists())
                    return filterResults;
                String[] entryNames = PathSelector.getAbsolutePath(parentFile);
                if (entryNames == null || entryNames.length <= 0)
                    return filterResults;
                ArrayList matches = PathSelector.getCurrentTimeMillis(editTextPath$a2.editTextPath2.intValue2, parentFile, entryNames, namePrefix, true);
                int count = matches.size();
                // A single exact match needs no suggestion.
                if (count == 1 && ((PathSelectorHelper) matches.get(0)).text.equals(namePrefix))
                    count = 0;
                if (count > 0) {
                    File[] suggestions = new File[count];
                    for (int i = 0; i < count; i++)
                        suggestions[i] = ((PathSelectorHelper) matches.get(i)).file3;
                    filterResults.values = suggestions;
                    filterResults.count = count;
                }
                return filterResults;
            }

            @Override
            protected void publishResults(CharSequence constraint, Filter.FilterResults results) {
                File[] suggestions = null;
                if (results != null && results.values instanceof File[])
                    suggestions = (File[]) results.values;
                editTextPath$a2.fileArray = suggestions;
                editTextPath$a2.notifyDataSetChanged();
            }
        }

    }

}
