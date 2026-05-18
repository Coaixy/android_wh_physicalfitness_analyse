package com.jd.ad.sdk.fdt.utils;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class ConversionUtils {
    public static double floatToDouble(float f) {
        try {
            return Double.valueOf(String.valueOf(f)).doubleValue();
        } catch (Exception unused) {
            return 0.0d;
        }
    }
}
