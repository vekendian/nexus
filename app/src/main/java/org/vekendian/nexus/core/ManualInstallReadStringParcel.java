package org.vekendian.nexus.core;

import android.os.Parcel;
import android.os.Parcelable;

public class ManualInstallReadStringParcel implements Parcelable {
    public static final Parcelable.Creator<ManualInstallReadStringParcel> CREATOR = new ManualInstallHelper2_2();
    static volatile boolean flag = false;
    static volatile boolean flag2 = false;

    boolean flag3;

    int intValue;

    String text;

    String text2;

    String text3;

    String text4;

    int intValue2;
    boolean flag4;
    volatile boolean flag5;
    volatile int intValue3;
    String text5;
    volatile int intValue4;
    volatile boolean flag6;
    String text6;
    String text7;

    ManualInstallReadStringParcel() {
        this.flag3 = false;
        this.intValue = 0;
        this.text = null;
        this.text2 = null;
        this.text3 = null;
        this.text4 = null;
        this.intValue2 = 0;
        this.flag4 = false;
        this.flag5 = false;
        this.intValue3 = 0;
        this.text5 = "";
        this.intValue4 = 0;
        this.flag6 = false;
        this.text6 = null;
        this.text7 = null;
    }

    protected ManualInstallReadStringParcel(Parcel parcel) {
        this.flag3 = false;
        this.intValue = 0;
        this.text = null;
        this.text2 = null;
        this.text3 = null;
        this.text4 = null;
        this.intValue2 = 0;
        this.flag4 = false;
        this.flag5 = false;
        this.intValue3 = 0;
        this.text5 = "";
        this.intValue4 = 0;
        this.flag6 = false;
        this.text6 = null;
        this.text7 = null;
        this.flag3 = parcel.readByte() != 0;
        this.intValue = parcel.readInt();
        this.text = parcel.readString();
        this.text2 = parcel.readString();
        this.text3 = parcel.readString();
        this.text4 = parcel.readString();
        this.intValue2 = parcel.readInt();
        this.flag4 = parcel.readByte() != 0;
        this.flag5 = parcel.readByte() != 0;
        this.intValue3 = parcel.readInt();
        this.text5 = parcel.readString();
        this.intValue4 = parcel.readInt();
        this.flag6 = parcel.readByte() != 0;
        this.text6 = parcel.readString();
        this.text7 = parcel.readString();
    }

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeByte(this.flag3 ? (byte) 1 : (byte) 0);
        dest.writeInt(this.intValue);
        dest.writeString(this.text);
        dest.writeString(this.text2);
        dest.writeString(this.text3);
        dest.writeString(this.text4);
        dest.writeInt(this.intValue2);
        dest.writeByte(this.flag4 ? (byte) 1 : (byte) 0);
        dest.writeByte(this.flag5 ? (byte) 1 : (byte) 0);
        dest.writeInt(this.intValue3);
        dest.writeString(this.text5);
        dest.writeInt(this.intValue4);
        dest.writeByte(this.flag6 ? (byte) 1 : (byte) 0);
        dest.writeString(this.text6);
        dest.writeString(this.text7);
    }

    static class ManualInstallHelper2_2 implements Parcelable.Creator {
        ManualInstallHelper2_2() {
        }

        @Override
        public ManualInstallReadStringParcel createFromParcel(Parcel source) {
            return new ManualInstallReadStringParcel(source);
        }

        @Override
        public ManualInstallReadStringParcel[] newArray(int size) {
            return new ManualInstallReadStringParcel[size];
        }
    }

}
