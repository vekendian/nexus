package org.vekendian.nexus.core;

public class EMaxHelper {

    int intValue;

    long longValue;

    long longValue2;

    long longValue3;

    int intValue2;

    long longValue4;

    int intValue3;
    int intValue4;
    int intValue5;
    double doubleValue;
    int intValue6;

    public EMaxHelper(int mask, long addressMin, long addressMax, long valueMin, int valueMinType, long valueMax, int valueMaxType, int type, int fractionalMode, double fractional, int pointer) {
        this.intValue = mask;
        this.longValue = addressMin;
        this.longValue2 = addressMax;
        this.longValue3 = valueMin;
        this.intValue2 = valueMinType;
        this.longValue4 = valueMax;
        this.intValue3 = valueMaxType;
        this.intValue4 = type;
        this.intValue5 = fractionalMode;
        this.doubleValue = fractional;
        this.intValue6 = pointer;
    }
}
