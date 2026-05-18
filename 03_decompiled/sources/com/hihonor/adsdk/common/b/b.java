package com.hihonor.adsdk.common.b;

import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.hihonor.adsdk.base.BuildConfig;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public final class b {
    static {
        try {
            String str = (String) BuildConfig.class.getField("SDK_VERSION").get(null);
            String str2 = (String) BuildConfig.class.getField("FLAVOR").get(null);
            com.hihonor.adsdk.common.b.i.e.hnadse = str;
            com.hihonor.adsdk.common.b.i.e.hnadsf = str2;
        } catch (Exception unused) {
            Log.e("HiAdsLog", "reflect buildconfig error");
        }
        d.hnadsa(new com.hihonor.adsdk.common.b.h.b());
    }

    private b() {
    }

    public static void hnadsa(String str, String str2) {
        com.hihonor.adsdk.common.b.i.e.hnadse = str;
        com.hihonor.adsdk.common.b.i.e.hnadsf = str2;
    }

    public static void hnadsb(@NonNull String str, @NonNull String str2, @Nullable Object... objArr) {
        d.hnadsa(str, (Throwable) null, str2, objArr);
    }

    public static void hnadsc(@NonNull String str, @NonNull String str2, @Nullable Object... objArr) {
        d.hnadsc(str, str2, objArr);
    }

    public static void hnadsd(@NonNull String str, @NonNull String str2, @Nullable Object... objArr) {
        d.hnadsd(str, str2, objArr);
    }

    public static void hnadse(@NonNull String str, @NonNull String str2, @Nullable Object... objArr) {
        d.hnadse(str, str2, objArr);
    }

    public static void hnadsf(@NonNull String str, @NonNull String str2, @Nullable Object... objArr) {
        d.hnadsf(str, str2, objArr);
    }

    public static void hnadsa(int i, @Nullable String str, @Nullable String str2, @Nullable Throwable th) {
        d.hnadsa(i, str, str2, th);
    }

    public static void hnadsa(@NonNull String str, @NonNull String str2, @Nullable Object... objArr) {
        d.hnadsa(str, str2, objArr);
    }

    public static void hnadsa(@NonNull String str, @Nullable Object obj) {
        d.hnadsa(str, obj);
    }

    public static void hnadsa(@NonNull String str, @Nullable Throwable th, @NonNull String str2, @Nullable Object... objArr) {
        d.hnadsa(str, th, str2, objArr);
    }

    public static void hnadsa(boolean z) {
        d.hnadsa(z);
    }
}
