package org.vekendian.nexus.ui.view;

import java.io.File;

/** One entry of a path listing: the file, its lower-case name and whether it is a folder. */
public class PathSelectorHelper {

    public final File file3;

    public final String text;

    final boolean flag;

    PathSelectorHelper(File file, String lowerName, boolean isDirectory) {
        this.file3 = file;
        this.text = lowerName;
        this.flag = isDirectory;
    }
}
