package org.vekendian.nexus.util;


import java.util.Arrays;

import org.vekendian.nexus.config.Config;
import org.vekendian.nexus.core.TextHelper;
import org.vekendian.nexus.core.WriteHelper;


public class ToolsHelper4 {

    private int intValue = 0;

    private double doubleValue = 1.0d;

    double[] doubleArray = {1.0d};

    public ToolsHelper4() {
        handleDoubleValue(TextHelper.getReplace3(Tools.getSharedPreferences2().getString("list-speeds", "0.000000001;0.00000001;0.0000001;0.000001;0.00001;0.0001;0.001;0.002;0.005;0.01;0.02;0.05;0.1;0.2;0.5;0.6;0.75;0.9;1;1.2;1.3;1.5;2;3;4;5;6;9;12;15;20;30;60;120;180;300;600;1200;2400;3600")), false);
    }

    public static String getLog10(double speed) {
        int decimals = 9 - Math.min(Math.max((int) Math.log10(speed), 0), 9);
        String formatted = Tools.getConfigNumberLocale("%,." + decimals + 'f', Double.valueOf(speed));
        return decimals == 0 ? formatted : formatted.replaceAll("[" + TextHelper.charValue + "]?0*$", "");
    }

    public static String getC() {
        return TextHelper.getReplace3("0.000000001;0.00000001;0.0000001;0.000001;0.00001;0.0001;0.001;0.002;0.005;0.01;0.02;0.05;0.1;0.2;0.5;0.6;0.75;0.9;1;1.2;1.3;1.5;2;3;4;5;6;9;12;15;20;30;60;120;180;300;600;1200;2400;3600");
    }

    public static ToolsHelper5 getCeil(double speed) {
        int denominator = (int) (Math.pow(10.0d, 9 - Math.max(0, (int) Math.ceil(Math.log10(speed)))) * 2.0d);
        int numerator = (int) (speed * ((double) denominator));
        if (numerator == 0) {
            numerator = 1;
        }
        int gcd = Tools.getV(numerator, denominator);
        return new ToolsHelper5(numerator / gcd, denominator / gcd);
    }

    private void handleF(double target) {
        int index = 0;
        double bestDistance = Double.MAX_VALUE;
        int bestIndex = 0;
        while (true) {
            double[] speeds = this.doubleArray;
            if (index >= speeds.length) {
                this.intValue = bestIndex;
                this.doubleValue = speeds[bestIndex];
                return;
            } else {
                double dAbs = Math.abs(target - speeds[index]);
                if (dAbs < bestDistance) {
                    bestIndex = index;
                    bestDistance = dAbs;
                }
                index++;
            }
        }
    }

    private void handleDoubleValue(String list, boolean save) {
        int i;
        int i2;
        String[] items = (list.length() == 0 ? getC() : list).split(";");
        int length = items.length + 1;
        double[] original = new double[length];
        int itemCount = items.length;
        int itemIndex = 0;
        boolean hasNormalSpeed = false;
        int newLength = 0;
        while (itemIndex < itemCount) {
            String item = items[itemIndex];
            try {
                Double speed = Double.valueOf(Tools.getLongBitsTo(item));
                i = length;
                i2 = itemIndex;
                if (speed.doubleValue() < 1.0E-9d || speed.doubleValue() > 1.0E9d) {
                    WriteHelper.getP("Speed outside range: " + speed + " (1.0E-9; 1.0E9)");
                } else {
                    if (!hasNormalSpeed && speed.doubleValue() == 1.0d) {
                        hasNormalSpeed = true;
                    }
                    original[newLength] = speed.doubleValue();
                    newLength++;
                }
            } catch (NumberFormatException e) {
                i = length;
                i2 = itemIndex;
                WriteHelper.getS("Failed parse speed: '" + item + '\'', e);
            }
            itemIndex = i2 + 1;
            length = i;
        }
        int capacity = length;
        if (!hasNormalSpeed) {
            original[newLength] = 1.0d;
            newLength++;
        }
        if (capacity > newLength) {
            original = Arrays.copyOf(original, newLength);
        }
        if (Config.speedsParams != 0) {
            Arrays.sort(original);
            if (Config.speedsParams == 2) {
                double previous = 0.0d;
                int newLength2 = 0;
                for (int index = 0; index < original.length; index++) {
                    double current = original[index];
                    if (index <= 0 || current != previous) {
                        if (index != newLength2) {
                            original[newLength2] = current;
                        }
                        newLength2++;
                        previous = current;
                    } else {
                        WriteHelper.getP("Speed duplicate: " + current + " (" + index + ')');
                    }
                }
                if (original.length > newLength2) {
                    original = Arrays.copyOf(original, newLength2);
                }
            }
        }
        this.doubleArray = original;
        handleF(this.doubleValue);
        if (save) {
            new ToolsHelper7().getPutString("list-speeds", TextHelper.getReplace2(getB()), "0.000000001;0.00000001;0.0000001;0.000001;0.00001;0.0001;0.001;0.002;0.005;0.01;0.02;0.05;0.1;0.2;0.5;0.6;0.75;0.9;1;1.2;1.3;1.5;2;3;4;5;6;9;12;15;20;30;60;120;180;300;600;1200;2400;3600").commit();
        }
    }

    private void handleM(int delta) {
        int newIndex = this.intValue + delta;
        if (newIndex < 0) {
            newIndex = 0;
        }
        double[] speeds = this.doubleArray;
        if (newIndex >= speeds.length) {
            newIndex = speeds.length - 1;
        }
        this.intValue = newIndex;
        this.doubleValue = speeds[newIndex];
    }

    public String getB() {
        StringBuilder sb = new StringBuilder();
        boolean first = true;
        for (double speed : this.doubleArray) {
            if (first) {
                first = false;
            } else {
                sb.append(';');
            }
            sb.append(getLog10(speed));
        }
        return sb.toString();
    }

    public double getDoubleValue() {
        return this.doubleValue;
    }

    public void handleG(String list) {
        handleDoubleValue(list, true);
    }

    public void handleI(double speed) {
        handleF(speed);
    }

    public void runJ() {
        handleI(1.0d);
    }

    public void runK() {
        handleM(1);
    }

    public void runL() {
        handleM(-1);
    }
}
