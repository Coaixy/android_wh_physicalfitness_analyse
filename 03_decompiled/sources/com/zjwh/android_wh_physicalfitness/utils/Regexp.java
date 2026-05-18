package com.zjwh.android_wh_physicalfitness.utils;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class Regexp {
    private static final String ChinaOrStrOrMark = "^[\\u4e00-\\u9fa5A-Za-z\\s]*$";
    private static final String ChinaOrStrOrMarkOrNum = "^[\\u4e00-\\u9fa5A-Za-z0-9\\s]*$";
    public static final String EMAIL = "^[a-zA-Z0-9][\\\\w\\\\.-]*[a-zA-Z0-9]@[a-zA-Z0-9][\\\\w\\\\.-]*[a-zA-Z0-9]\\\\.[a-zA-Z][a-zA-Z\\\\.]*[a-zA-Z]$";
    private static final String NEW_PSW = "^(?=.*[a-z])(?=.*[A-Z])(?=.*?[0-9])[\\s\\S]{8,18}$";
    private static final String NunOrStr = "^[0-9a-zA-Z]*$";
    private static final String PHONE = "[1]\\d{10}";
    private static final String PSW = "^(?=.*[a-zA-Z])(?=.*[0-9])[a-zA-Z0-9]{8,18}$";

    public static boolean isMobilePhone(String mobile) {
        return mobile.matches(PHONE);
    }

    public static boolean isOnlyChinaOrStrOrMark(String str) {
        return str.matches(ChinaOrStrOrMark);
    }

    public static boolean isOnlyChinaOrStrOrMarkOrNum(String str) {
        return str.matches(ChinaOrStrOrMarkOrNum);
    }

    public static boolean isOnlyNumOrStr(String str) {
        return str.matches(NunOrStr);
    }

    public static boolean isPswWithNoAndStr(String psw) {
        return psw.matches(NEW_PSW);
    }
}
