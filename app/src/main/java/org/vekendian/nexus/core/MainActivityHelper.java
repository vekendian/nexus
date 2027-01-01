package org.vekendian.nexus.core;

import org.vekendian.nexus.entry.MainActivity;



public abstract class MainActivityHelper {

    static float floatValue = (1 * 113.5f) - 12.1f;

    static final String TEXT = "catch_#me_#if_#you_#can_".replace('#', '.').intern();

    /**
     * Java package of the manifest components (Application, activities, ...). The random-name reinstall
     * rewrites this prefix in the dex string pool and in the binary manifest, so after a reinstall the
     * runtime package of these classes equals the generated application id.
     * It must NOT live under org.vekendian.nexus: the rewrite keeps the dex string pool sorted only if no
     * other "com.*" string sorts between the old and the generated prefix (it sorts before "org.vekendian.nexus").
     */
    public static final String APP_CLASS_PACKAGE = "org.vekendian.nexus.entry";

    /** applicationId of this build (app/build.gradle); differs from the installer id {@link #TEXT}. */
    public static final String APPLICATION_ID = "org.vekendian.nexus.remap";

    static final String TEXT2 ="@ame@uardian".replace('@', 'G').intern();

    public static final String TEXT3;

    static final String TEXT4;

    static {
        String packageName;
        try {
            packageName = MainActivity.class.getPackage().getName();
        } catch (Throwable th) {
            String descriptor = "Lcatch_/me_/if_/you_/can_;".replace('/', '.');
            packageName = descriptor.substring(1, descriptor.length() - 1);
            WriteHelper.getThrowable(th);
        }
        // Originally the class package *was* the application id. The classes now live in
        // APP_CLASS_PACKAGE, so map it back to the application id until the reinstall rewrites it.
        // The build installs under APPLICATION_ID (not the installer id TEXT), like the original after
        // its random-name reinstall: scripts check that the data paths contain "com".
        if (packageName.equals(APP_CLASS_PACKAGE)) {
            packageName = APPLICATION_ID;
        }
        TEXT3 = packageName.intern();
        TEXT4 = "Lcar$GameGuardian~Lcar$".replace("Lcar$", "").split("~", 2)[0].intern();
    }

    public static final void runA() {
    }
}
