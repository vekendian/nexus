package org.vekendian.nexus.ui.view;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;


import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Locale;
import java.util.Comparator;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.text.format.DateFormat;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.ListAdapter;
import org.vekendian.nexus.R;
import java.util.List;

import org.vekendian.nexus.config.Config;
import org.vekendian.nexus.core.ClickEditHelper;
import org.vekendian.nexus.core.DHelper;
import org.vekendian.nexus.core.KeyboardHelper;
import org.vekendian.nexus.core.LastRunFailedHelper;
import org.vekendian.nexus.core.WriteHelper;
import org.vekendian.nexus.data.ContainerArrays;
import org.vekendian.nexus.ui.adapter.IconArrayAdapter;
import org.vekendian.nexus.ui.base.TabIndicatorHoloInflater;
import org.vekendian.nexus.ui.edit.EditTextPath;
import org.vekendian.nexus.util.Tools;
import org.vekendian.nexus.widget.Button;
import org.vekendian.nexus.widget.ListView;
import org.vekendian.nexus.widget.TextView;


/** Button that opens a file/folder browser dialog for the EditTextPath stored in its tag. */
public class PathSelector extends Button implements View.OnClickListener {

    static boolean flag = true;

    public PathSelector(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        initButton();
    }

    /**
     * Adds to names the first path component under dirPrefix of knownPath and of its parents.
     * Also tries the /data/data/ and /data/user/N/ aliases of knownPath. Used when a directory
     * itself can't be listed.
     */
    private static void collectChildNames(String dirPrefix, ArrayList names, String userDataPrefix, String knownPath) {
        if (knownPath == null)
            return;
        int attemptCount = userDataPrefix == null ? 1 : 3;
        String path = knownPath;
        try {
            for (int attempt = 0; attempt < attemptCount; attempt++) {
                if (attempt == 1) {
                    if (!knownPath.startsWith("/data/data/"))
                        continue;
                    path = userDataPrefix + knownPath.substring(11);
                }
                if (attempt == 2) {
                    if (!knownPath.startsWith(userDataPrefix))
                        continue;
                    path = "/data/data/" + knownPath.substring(userDataPrefix.length());
                }
                File file = new File(path);
                for (int depth = 0; ; depth++) {
                    String absolutePath = file.getAbsolutePath();
                    if (!absolutePath.startsWith(dirPrefix))
                        break;
                    if (file.isDirectory() || file.isFile()) {
                        String childName = absolutePath.substring(dirPrefix.length()).split("/", -1)[0];
                        if (!names.contains(childName))
                            names.add(childName);
                    }
                    file = file.getParentFile();
                    if (file == null || file.getAbsolutePath().length() <= 1)
                        break;
                    if (depth >= 20)
                        break;
                }
            }
        } catch (Throwable e) {
            WriteHelper.getThrowable(e);
        }
    }

    private void initButton() {
        setText("...");
        setOnClickListener(this);
    }

    static boolean isDirectory(File file) {
        try {
            return file.isDirectory();
        } catch (Throwable unused) {
            return false;
        }
    }

    /** Lists the directory; when listing is denied, guesses its entries from well-known paths. */
    public static String[] getAbsolutePath(File file) {
        String[] names;
        try {
            names = file.list();
        } catch (SecurityException e) {
            WriteHelper.getS("Failed list dir: " + file.getAbsolutePath(), e);
            names = null;
        }
        if (names != null) {
            return names;
        }
        try {
            String absolutePath = file.getAbsolutePath();
            String userDataPrefix = absolutePath.startsWith("/data/user/") ? "/data/user/" + absolutePath.split("/", -1)[3] + "/" : "/data/user/0/";
            String dirPrefix = absolutePath + '/';
            ArrayList guessedNames = new ArrayList();
            collectChildNames(dirPrefix, guessedNames, userDataPrefix, "/data/anr");
            collectChildNames(dirPrefix, guessedNames, userDataPrefix, "/data/app");
            collectChildNames(dirPrefix, guessedNames, userDataPrefix, "/data/app-lib");
            collectChildNames(dirPrefix, guessedNames, userDataPrefix, "/data/app-private");
            collectChildNames(dirPrefix, guessedNames, userDataPrefix, "/data/dalvik-cache/profiles");
            collectChildNames(dirPrefix, guessedNames, userDataPrefix, "/data/dalvik-cache/x86");
            collectChildNames(dirPrefix, guessedNames, userDataPrefix, "/data/dalvik-cache/armeabi");
            collectChildNames(dirPrefix, guessedNames, userDataPrefix, "/data/dalvik-cache/armeabi-v7a");
            collectChildNames(dirPrefix, guessedNames, userDataPrefix, "/data/dalvik-cache/arm");
            collectChildNames(dirPrefix, guessedNames, userDataPrefix, "/data/dalvik-cache/arm64-v8a");
            collectChildNames(dirPrefix, guessedNames, userDataPrefix, "/data/dalvik-cache/arm64");
            collectChildNames(dirPrefix, guessedNames, userDataPrefix, "/data/dalvik-cache/x86");
            collectChildNames(dirPrefix, guessedNames, userDataPrefix, "/data/dalvik-cache/x86_64");
            collectChildNames(dirPrefix, guessedNames, userDataPrefix, "/data/local/tmp");
            collectChildNames(dirPrefix, guessedNames, userDataPrefix, "/data/misc/user");
            collectChildNames(dirPrefix, guessedNames, userDataPrefix, "/data/misc/zoneinfo");
            collectChildNames(dirPrefix, guessedNames, userDataPrefix, "/data/resource-cache");
            collectChildNames(dirPrefix, guessedNames, userDataPrefix, "/data/security");
            collectChildNames(dirPrefix, guessedNames, userDataPrefix, "/data/system/cache");
            collectChildNames(dirPrefix, guessedNames, userDataPrefix, "/data/system/registered_services");
            collectChildNames(dirPrefix, guessedNames, userDataPrefix, "/data/system/shared_prefs");
            collectChildNames(dirPrefix, guessedNames, userDataPrefix, "/data/system/users");
            collectChildNames(dirPrefix, guessedNames, userDataPrefix, "/data/tmp");
            collectChildNames(dirPrefix, guessedNames, userDataPrefix, userDataPrefix);
            collectChildNames(dirPrefix, guessedNames, userDataPrefix, "/storage/emulated/legacy");
            collectChildNames(dirPrefix, guessedNames, userDataPrefix, "/storage/emulated/0");
            collectChildNames(dirPrefix, guessedNames, userDataPrefix, "/storage/emulated/sdcard0");
            collectChildNames(dirPrefix, guessedNames, userDataPrefix, "/storage/emulated/sdcard1");
            collectChildNames(dirPrefix, guessedNames, userDataPrefix, "/storage/sdcard0");
            collectChildNames(dirPrefix, guessedNames, userDataPrefix, "/storage/sdcard1");
            collectChildNames(dirPrefix, guessedNames, userDataPrefix, "/sdcard");
            collectChildNames(dirPrefix, guessedNames, userDataPrefix, Tools.getSubstring());
            for (ApplicationInfo applicationInfo : Tools.getPackageManager2().getInstalledApplications(0)) {
                collectChildNames(dirPrefix, guessedNames, userDataPrefix, applicationInfo.dataDir);
                collectChildNames(dirPrefix, guessedNames, userDataPrefix, applicationInfo.nativeLibraryDir);
                collectChildNames(dirPrefix, guessedNames, userDataPrefix, applicationInfo.publicSourceDir);
                collectChildNames(dirPrefix, guessedNames, userDataPrefix, applicationInfo.sourceDir);
                String[] splitPublicSourceDirs = applicationInfo.splitPublicSourceDirs;
                if (splitPublicSourceDirs != null) {
                    for (String splitDir : splitPublicSourceDirs) {
                        collectChildNames(dirPrefix, guessedNames, userDataPrefix, splitDir);
                    }
                }
                if (Build.VERSION.SDK_INT >= 24) {
                    collectChildNames(dirPrefix, guessedNames, userDataPrefix, applicationInfo.deviceProtectedDataDir);
                }
                collectChildNames(dirPrefix, guessedNames, userDataPrefix, "/data/data/" + applicationInfo.packageName);
                collectChildNames(dirPrefix, guessedNames, userDataPrefix, "/data/app/" + applicationInfo.packageName + "-1/base.apk");
                collectChildNames(dirPrefix, guessedNames, userDataPrefix, "/data/app/" + applicationInfo.packageName + "-2/base.apk");
            }
            if (guessedNames.size() == 0) {
                return null;
            }
            return (String[]) guessedNames.toArray(new String[guessedNames.size()]);
        } catch (Throwable e) {
            WriteHelper.getThrowable(e);
            return null;
        }
    }

    /** Builds sorted entries of dir (folders only when pathType is 0), filtered by lower-case name prefix. */
    public static ArrayList getCurrentTimeMillis(int pathType, File dir, String[] names, String prefix, boolean sortByName) {
        ArrayList entries = new ArrayList();
        for (String child : names) {
            String lowerName = child.toLowerCase(Locale.US);
            if (prefix == null || lowerName.startsWith(prefix)) {
                File childFile = new File(dir, child);
                boolean isDir = isDirectory(childFile);
                if (pathType != 0 || isDir) {
                    entries.add(new PathSelectorHelper(childFile, lowerName, isDir));
                }
            }
        }
        if (entries.size() > 1) {
            LastModifiedComparator comparator = new LastModifiedComparator(sortByName);
            try {
                long elapsedMs = -System.currentTimeMillis();
                Collections.sort(entries, comparator);
                WriteHelper.getD("Sort " + entries.size() + " in " + (elapsedMs + System.currentTimeMillis()));
            } catch (IllegalArgumentException e) {
                StringBuilder sb = new StringBuilder();
                sb.append("Failed sort:\n");
                try {
                    Collections.sort(entries, new PathSelectorComparator_2(sb));
                } catch (IllegalArgumentException unused) {
                    LastRunFailedHelper.handleI(sb.toString());
                }
                WriteHelper.getThrowable(e);
            }
        }
        return entries;
    }

    @Override
    public void onClick(View v) {
        new PathItemClickListener(this, null).onClick(v);
    }

    /** Folders-first name comparator that logs every comparison; used to diagnose a failed sort. */
    static class PathSelectorComparator_2 implements Comparator<PathSelectorHelper> {

        final StringBuilder stringBuilder;

        PathSelectorComparator_2(StringBuilder log) {
            this.stringBuilder = log;
        }

        @Override
        public int compare(PathSelectorHelper first, PathSelectorHelper second) {
            boolean firstIsDirectory = first.flag;
            boolean secondIsDirectory = second.flag;
            int result = firstIsDirectory != secondIsDirectory
                    ? (firstIsDirectory ? -1 : 1)
                    : CharAtHelper_2.getCharAt(first.text, second.text);
            StringBuilder log = this.stringBuilder;
            log.append(firstIsDirectory ? 'D' : 'F');
            log.append(':');
            log.append(first);
            log.append(':');
            log.append(first.text);
            log.append('\n');
            log.append(secondIsDirectory ? 'D' : 'F');
            log.append(':');
            log.append(second);
            log.append(':');
            log.append(second.text);
            log.append('\n');
            log.append(result);
            log.append('\n');
            return result;
        }
    }

    /** File browser dialog of a PathSelector: navigation, sorting, folder creation and picking a path. */
    static class PathItemClickListener implements View.OnClickListener, AdapterView.OnItemClickListener, DialogInterface.OnClickListener {

        private ImageView sortButton;

        private TextView pathText;

        ListView listView2;

        private TextView failedText;

        private File currentDir;

        private IconArrayAdapter fileAdapter;

        private AlertDialog selectorDialog;
        private int pathType;
        private EditText targetEdit;
        private EditText newFolderEdit;
        private final int luaColor;
        private final int txtColor;
        private final int lasmColor;
        final PathSelector pathSelector2;

        private PathItemClickListener(PathSelector pathSelector) {
            this.pathSelector2 = pathSelector;
            this.luaColor = Tools.getColor2(R.color.file_lua, -16755456);
            this.txtColor = Tools.getColor2(R.color.file_txt, -16777131);
            this.lasmColor = Tools.getColor2(R.color.file_lasm, -16755371);
        }

        PathItemClickListener(PathSelector pathSelector, LastModifiedComparator unused) {
            this(pathSelector);
        }

        private void showNewFolderDialog(String folderName) {
            org.vekendian.nexus.ui.edit.EditText folderEdit = new org.vekendian.nexus.ui.edit.EditText(Tools.getContext2());
            this.newFolderEdit = folderEdit;
            folderEdit.setText(folderName);
            KeyboardHelper.handleBuilder(KeyboardHelper.getBuilder().setCustomTitle(Tools.getView4(DHelper.getF(R.string.folder_new), this.currentDir.getAbsolutePath() + "/...")).setView(InternalKeyboard.inflateKeyboard2(folderEdit, false)).setNegativeButton(DHelper.getF(R.string.cancel), (DialogInterface.OnClickListener) null).setPositiveButton(DHelper.getF(R.string.ok), this));
        }

        private void enterChild(String child) {
            this.currentDir = new File(this.currentDir, child);
        }

        private void scrollTo(int position) {
            this.listView2.setSelection(position);
            this.listView2.post(new PathSelectorSelectionTask_2(this, position));
        }

        /** Scrolls to file if listed, otherwise to the last entry of the same kind sorting before it. */
        private void selectNearest(File file, boolean directory) {
            IconArrayAdapter adapter = this.fileAdapter;
            int count = adapter.getCount();
            String lowerPath = file.getAbsolutePath().toLowerCase(Locale.US);
            int insertPosition = 0;
            for (int position = 0; position < count; position++) {
                File item = (File) adapter.getItem(position);
                if (file.equals(item)) {
                    scrollTo(position);
                    return;
                }
                if (directory == PathSelector.isDirectory(item) && lowerPath.compareTo(item.getAbsolutePath().toLowerCase(Locale.US)) > 0)
                    insertPosition = position;
            }
            scrollTo(insertPosition);
        }

        private void showListFailed(boolean failed) {
            this.failedText.setVisibility(failed ? 0 : 8);
            this.listView2.setVisibility(failed ? 8 : 0);
        }

        /** A null tag on the sort button means "sort by name"; otherwise by date. */
        private void updateSortButton(boolean sortByName) {
            this.sortButton.setTag(sortByName ? null : this.sortButton);
            this.sortButton.setImageDrawable(Tools.getDrawable2(sortByName ? R.drawable.ic_sort_name_white_24dp : R.drawable.ic_sort_date_white_24dp));
        }

        private void goUp() {
            File parentFile = org.vekendian.nexus.saf.SafBrowse.up(this.currentDir);
            if (parentFile == null) {
                parentFile = new File("/");
            }
            this.currentDir = parentFile;
        }

        private void reloadList() {
            this.pathText.setText(this.currentDir.getAbsolutePath());
            String[] names = PathSelector.getAbsolutePath(this.currentDir);
            showListFailed(names == null);
            if (names == null)
                names = ContainerArrays.EMPTY_STRINGS;
            ArrayList entries = PathSelector.getCurrentTimeMillis(this.pathType, this.currentDir, names, null, this.sortButton.getTag() == null);
            this.fileAdapter.clear();
            this.fileAdapter.setNotifyOnChange(false);
            for (Object entry : entries)
                this.fileAdapter.add(((PathSelectorHelper) entry).file3);
            this.fileAdapter.notifyDataSetChanged();
            this.fileAdapter.setNotifyOnChange(true);
        }

        public View inflatePathItem(int position, View view, ViewGroup parent) {
            if (view == null) {
                view = LayoutInflater.from(this.pathSelector2.getContext()).inflate(R.layout.path_item, (ViewGroup) null);
                PathSelectorTextView holder = new PathSelectorTextView();
                holder.textView3 = (TextView) view.findViewById(R.id.name);
                holder.textView4 = (TextView) view.findViewById(R.id.date);
                holder.textView5 = (TextView) view.findViewById(R.id.size);
                holder.imageView3 = Config.fitIcon((ImageView) view.findViewById(R.id.icon));
                view.setTag(holder);
            }
            File file = null;
            try {
                file = (File) this.fileAdapter.getItem(position);
            } catch (IndexOutOfBoundsException e) {
                WriteHelper.getS("Failed get item: " + position, e);
            }
            if (file == null)
                file = new File(this.currentDir, "???");

            PathSelectorTextView holder = (PathSelectorTextView) view.getTag();
            String name = file.getName();
            if (name.endsWith(".lua"))
                view.setBackgroundColor(this.luaColor);
            else if (name.endsWith(".txt"))
                view.setBackgroundColor(this.txtColor);
            else if (name.endsWith(".lasm"))
                view.setBackgroundColor(this.lasmColor);
            else
                view.setBackgroundColor(0);
            holder.textView3.setText(name);

            long size = -1;
            long lastModified;
            boolean isDir;
            try {
                isDir = PathSelector.isDirectory(file);
                long fileSize = isDir ? -1 : file.length();
                lastModified = file.lastModified();
                size = fileSize;
            } catch (Throwable e) {
                WriteHelper.getS("Failed get info: " + file.getAbsolutePath(), e);
                lastModified = -1;
                isDir = false;
            }
            holder.imageView3.setImageResource(isDir ? R.drawable.ic_folder_outline_white_24dp : R.drawable.ic_file_white_24dp);
            holder.textView5.setText(size >= 0 ? Tools.getFormatFileSize(this.pathSelector2.getContext(), size) : "");
            holder.textView4.setText(lastModified > 0 ? DateFormat.format("yyyy-MM-dd kk:mm:ss", lastModified) : "");
            return view;
        }

        @Override
        public void onClick(DialogInterface dialog, int which) {
            if (dialog == this.selectorDialog) {
                String path = this.currentDir.getAbsolutePath();
                if (this.pathType == 2) {
                    String name = new File(this.targetEdit.getText().toString()).getName();
                    if (name == null || name.length() == 0)
                        name = "file.txt";
                    path = path + "/" + name;
                }
                this.targetEdit.setText(path);
                return;
            }
            EditText folderEdit = this.newFolderEdit;
            if (folderEdit == null)
                return;
            String child = folderEdit.getText().toString().trim();
            if (child.length() > 0) {
                File folder = new File(this.currentDir, child);
                if (folder.exists()) {
                    Tools.handleH1(PathSelector.isDirectory(folder) ? R.string.folder_exists : R.string.folder_file);
                } else {
                    if (folder.mkdirs()) {
                        ClickEditHelper.handleB(child, 4);
                        reloadList();
                        return;
                    }
                    Tools.handleH1(R.string.folder_failed);
                }
            } else {
                Tools.handleH1(R.string.folder_failed);
            }
            showNewFolderDialog(child);
        }

        @Override
        public void onClick(View v) {
            int id = v.getId();
            if (id == R.id.add) {
                showNewFolderDialog("");
                return;
            }
            if (id == R.id.sort) {
                boolean sortByName = this.sortButton.getTag() != null;
                PathSelector.flag = sortByName;
                updateSortButton(sortByName);
                reloadList();
                scrollTo(0);
                return;
            }
            if (id == R.id.up) {
                File previousDir = this.currentDir;
                goUp();
                reloadList();
                selectNearest(previousDir, true);
                return;
            }
            Object tag = this.pathSelector2.getTag();
            if (!(tag instanceof EditTextPath))
                return;
            EditTextPath editTextPath = (EditTextPath) tag;
            this.targetEdit = editTextPath;
            View content = TabIndicatorHoloInflater.getInflate(R.layout.path_selector, null);
            this.pathText = (TextView) content.findViewById(R.id.path);
            Config.fitIcon((ImageView) content.findViewById(R.id.add)).setOnClickListener(this);
            this.sortButton = (ImageView) content.findViewById(R.id.sort);
            Config.fitIcon(this.sortButton).setOnClickListener(this);
            updateSortButton(PathSelector.flag);
            Config.fitIcon((ImageView) content.findViewById(R.id.up)).setOnClickListener(this);
            this.failedText = (TextView) content.findViewById(R.id.failed);
            ListView listView = (ListView) content.findViewById(R.id.files);
            this.listView2 = listView;
            PathSelectorArrayAdapter_2 adapter = new PathSelectorArrayAdapter_2(this, this.pathSelector2.getContext(), new ArrayList());
            this.fileAdapter = adapter;
            listView.setAdapter((ListAdapter) adapter);
            listView.setOnItemClickListener(this);
            this.pathType = editTextPath.getPathType();
            File initialFile = new File(editTextPath.getText().toString());
            this.currentDir = initialFile;
            while (!PathSelector.isDirectory(this.currentDir))
                goUp();
            reloadList();
            selectNearest(initialFile, this.pathType == 0);
            AlertDialog.Builder builder = KeyboardHelper.getBuilder().setView(content).setNegativeButton(DHelper.getF(R.string.cancel), (DialogInterface.OnClickListener) null);
            if (this.pathType != 1)
                builder.setPositiveButton(DHelper.getF(R.string.ok), this);
            AlertDialog dialog = builder.create();
            this.selectorDialog = dialog;
            dialog.setOnDismissListener(org.vekendian.nexus.saf.SafBrowse.DISMISS);
            KeyboardHelper.getAlertDialog(dialog);
        }

        @Override
        public void onItemClick(AdapterView parent, View view, int position, long id) {
            if (position < 0 || position >= this.fileAdapter.getCount())
                return;
            try {
                File file = (File) this.fileAdapter.getItem(position);
                if (file == null)
                    return;
                if (PathSelector.isDirectory(file)) {
                    enterChild(file.getName());
                    reloadList();
                    scrollTo(0);
                } else if (this.pathType != 0) {
                    this.targetEdit.setText(file.getAbsolutePath());
                    Tools.handleClass(this.selectorDialog);
                }
            } catch (Exception e) {
                WriteHelper.getS("Failed get Item: " + position, e);
            }
        }

        /** File list adapter of the path selector dialog; rows are built by the dialog. */
        static class PathSelectorArrayAdapter_2 extends IconArrayAdapter {

            final PathItemClickListener pathSelector$c2;

            PathSelectorArrayAdapter_2(PathItemClickListener dialog, Context context, List files) {
                super(context, files);
                this.pathSelector$c2 = dialog;
            }

            @Override
            public View getView(int position, View convertView, ViewGroup parent) {
                return this.pathSelector$c2.inflatePathItem(position, convertView, parent);
            }
        }

        /** Re-applies the list selection after layout, since setSelection before layout may be ignored. */
        static class PathSelectorSelectionTask_2 implements Runnable {

            final int intValue;

            final PathItemClickListener pathSelector$c2;

            PathSelectorSelectionTask_2(PathItemClickListener dialog, int position) {
                this.pathSelector$c2 = dialog;
                this.intValue = position;
            }

            @Override
            public void run() {
                this.pathSelector$c2.listView2.setSelection(this.intValue);
            }
        }

    }

    /** Orders path entries folders first, then by name or by modification date (newest first). */
    static class LastModifiedComparator implements Comparator<PathSelectorHelper> {

        final boolean flag;

        LastModifiedComparator(boolean sortByName) {
            this.flag = sortByName;
        }

        @Override
        public int compare(PathSelectorHelper first, PathSelectorHelper second) {
            if (first.flag != second.flag)
                return first.flag ? -1 : 1;
            try {
                if (this.flag)
                    return CharAtHelper_2.getCharAt(first.text, second.text);
                // Never returns 0: an inconsistent order is caught by the caller's fallback sort.
                return first.file3.lastModified() > second.file3.lastModified() ? -1 : 1;
            } catch (Throwable e) {
                WriteHelper.getThrowable(e);
                return 0;
            }
        }
    }

    public static abstract class CharAtHelper_2 {
        public static int getCharAt(Object left, Object right) {
            int numberOrder;
            String leftText = left.toString();
            String rightText = right.toString();
            int leftLength = leftText.length();
            int rightLength = rightText.length();
            int leftIndex = 0;
            int rightIndex = 0;
            while (true) {
                char leftChar = leftIndex >= leftLength ? (char) 0 : leftText.charAt(leftIndex);
                char rightChar = rightIndex >= rightLength ? (char) 0 : rightText.charAt(rightIndex);
                int leftZeros = 0;
                while (true) {
                    if (leftChar != ' ' && leftChar != '0') {
                        break;
                    }
                    leftZeros = leftChar == '0' ? leftZeros + 1 : 0;
                    leftIndex++;
                    leftChar = leftIndex >= leftLength ? (char) 0 : leftText.charAt(leftIndex);
                }
                int rightZeros = 0;
                while (true) {
                    if (rightChar != ' ' && rightChar != '0') {
                        break;
                    }
                    rightZeros = rightChar == '0' ? rightZeros + 1 : 0;
                    rightIndex++;
                    rightChar = rightIndex >= rightLength ? (char) 0 : rightText.charAt(rightIndex);
                }
                if (leftChar <= '9' && rightChar <= '9' && '0' <= leftChar && '0' <= rightChar && (numberOrder = getCharAt2(leftText.substring(leftIndex), rightText.substring(rightIndex))) != 0) {
                    return numberOrder;
                }
                if (leftChar == 0 && rightChar == 0) {
                    return leftZeros - rightZeros;
                }
                if (leftChar < rightChar) {
                    return -1;
                }
                if (leftChar > rightChar) {
                    return 1;
                }
                leftIndex++;
                rightIndex++;
            }
        }

        private static int getCharAt2(String leftDigits, String rightDigits) {
            int leftLength = leftDigits.length();
            int rightLength = rightDigits.length();
            int leftIndex = 0;
            int rightIndex = 0;
            int order = 0;
            while (true) {
                char leftChar = leftIndex >= leftLength ? (char) 0 : leftDigits.charAt(leftIndex);
                char rightChar = rightIndex >= rightLength ? (char) 0 : rightDigits.charAt(rightIndex);
                boolean leftEnded = leftChar > '9' || '0' > leftChar;
                boolean rightEnded = rightChar > '9' || '0' > rightChar;
                if (leftEnded && rightEnded) {
                    return order;
                }
                if (leftEnded) {
                    return -1;
                }
                if (rightEnded) {
                    return 1;
                }
                if (leftChar == 0 && rightChar == 0) {
                    return order;
                }
                if (order == 0) {
                    if (leftChar < rightChar) {
                        order = -1;
                    } else if (leftChar > rightChar) {
                        order = 1;
                    }
                }
                leftIndex++;
                rightIndex++;
            }
        }
    }

}
