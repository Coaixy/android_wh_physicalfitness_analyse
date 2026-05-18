package com.hihonor.adsdk.common.f;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class z {
    public static String hnadsa(String str) {
        return str.replaceAll("\"", "\\\\\"");
    }

    public static String hnadsa(int i, String str) {
        return hnadsa(String.valueOf(i), str);
    }

    public static String hnadsa(String str, String str2) {
        return "code : " + str + ", Msg : " + str2;
    }
}
