package org.vekendian.nexus.core;

class ManualInstallOrdinal {

    static final int[] INT_ARRAY;

    static final int[] INT_ARRAY2;

    static {
        int[] installMethodSwitch = new int[ManualInstallType2.values().length];
        INT_ARRAY2 = installMethodSwitch;
        try {
            installMethodSwitch[ManualInstallType2.ROOT.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            INT_ARRAY2[ManualInstallType2.MANUAL.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            INT_ARRAY2[ManualInstallType2.REFUSED.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        int[] permissionResultSwitch = new int[ManualInstallType.values().length];
        INT_ARRAY = permissionResultSwitch;
        try {
            permissionResultSwitch[ManualInstallType.PROCEED.ordinal()] = 1;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            INT_ARRAY[ManualInstallType.OPEN_SETTINGS.ordinal()] = 2;
        } catch (NoSuchFieldError unused5) {
        }
    }
}
