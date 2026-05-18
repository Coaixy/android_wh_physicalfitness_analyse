package com.tianmu.biz.utils;

import android.text.TextUtils;
import com.tianmu.TianmuSDK;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class TianmuNativeDetiveUtil {
    private static boolean isLoad = true;
    private String mBoot;
    private String mUpdate;

    public static class b {

        /* renamed from: a, reason: collision with root package name */
        private static TianmuNativeDetiveUtil f10377a = new TianmuNativeDetiveUtil();
    }

    static {
        try {
            System.loadLibrary("native-tianmu-lib");
        } catch (Throwable unused) {
            isLoad = false;
        }
    }

    private TianmuNativeDetiveUtil() {
    }

    public static TianmuNativeDetiveUtil b() {
        return b.f10377a;
    }

    private boolean isCanGetPhoneStateInfo() {
        return TianmuSDK.getInstance().getConfig().isCanUsePhoneState();
    }

    private native String stringFromJNI1();

    private native String stringFromJNI2();

    public String a() {
        if (!isLoad) {
            return "";
        }
        try {
            if (!isCanGetPhoneStateInfo()) {
                return "";
            }
            if (TextUtils.isEmpty(this.mUpdate)) {
                this.mUpdate = stringFromJNI1();
            }
            return this.mUpdate;
        } catch (Throwable unused) {
            return "";
        }
    }
}
