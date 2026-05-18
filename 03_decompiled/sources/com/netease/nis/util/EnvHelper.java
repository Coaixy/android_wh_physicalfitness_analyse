package com.netease.nis.util;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class EnvHelper {
    private static String mAccount = null;
    private static IEnvCallback mEventCallback = null;
    private static String mReserved = null;
    private static String mUserid = null;
    private static final String mVersion = "1.2";

    public static void notify(int i, String str) {
        IEnvCallback iEnvCallback = mEventCallback;
        if (iEnvCallback != null) {
            iEnvCallback.handleEvent(i, str);
        }
    }

    public static void setNotifyCallback(IEnvCallback iEnvCallback) {
        mEventCallback = iEnvCallback;
    }

    public static void setUserInfo(String str, String str2, String str3) {
        mUserid = str;
        mAccount = str2;
        mReserved = str3;
    }
}
