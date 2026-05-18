package com.zjwh.sw.sport;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class SportJniUtils {
    public static final int KEY_AES = 2;
    public static final int KEY_AES_IV = 3;
    public static final int KEY_AI_JIA_MI = 4;
    public static final int KEY_ALI = 0;
    public static final int KEY_DB = 1;
    public static final int KEY_LOCATION_SALT = 6;
    public static final int KEY_SIGN_SALT = 5;

    static {
        System.loadLibrary("swsport");
    }

    public static native byte[] decodeByAES(byte[] bArr, byte[] bArr2);

    public static native byte[] encodeByAES(byte[] bArr, byte[] bArr2);

    public static native String getBluetoothInfo(String str, String str2, String str3, String str4, String str5, String str6);

    public static native String getSecretKey(int i);

    public static native boolean isValidPoint(int i, float f, int i2, float f2, boolean z, boolean z2);

    public static native String md5(String str);
}
