package com.hihonor.adsdk.common.b;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public final class d {
    public static final int hnadsa = 2;
    public static final int hnadsb = 3;
    public static final int hnadsc = 4;
    public static final int hnadsd = 5;
    public static final int hnadse = 6;
    public static final int hnadsf = 7;

    @NonNull
    private static final e hnadsg = new c();

    private d() {
    }

    public static void hnadsa(@NonNull f fVar) {
        hnadsg.hnadsa(fVar);
    }

    public static void hnadsb(@NonNull String str, @NonNull String str2, @Nullable Object... objArr) {
        hnadsg.hnadsa(str, (Throwable) null, str2, objArr);
    }

    public static void hnadsc(@NonNull String str, @NonNull String str2, @Nullable Object... objArr) {
        hnadsg.hnadsf(str, str2, objArr);
    }

    public static void hnadsd(@NonNull String str, @NonNull String str2, @Nullable Object... objArr) {
        hnadsg.hnadse(str, str2, objArr);
    }

    public static void hnadse(@NonNull String str, @NonNull String str2, @Nullable Object... objArr) {
        hnadsg.hnadsb(str, str2, objArr);
    }

    public static void hnadsf(@NonNull String str, @NonNull String str2, @Nullable Object... objArr) {
        hnadsg.hnadsc(str, str2, objArr);
    }

    public static void hnadsa(boolean z) {
        hnadsg.hnadsa(z);
    }

    public static void hnadsa(int i, @Nullable String str, @Nullable String str2, @Nullable Throwable th) {
        hnadsg.hnadsa(i, str, str2, th);
    }

    public static void hnadsa(@NonNull String str, @NonNull String str2, @Nullable Object... objArr) {
        hnadsg.hnadsa(str, str2, objArr);
    }

    public static void hnadsa(@NonNull String str, @Nullable Object obj) {
        hnadsg.hnadsa(str, obj);
    }

    public static void hnadsa(@NonNull String str, @Nullable Throwable th, @NonNull String str2, @Nullable Object... objArr) {
        hnadsg.hnadsa(str, th, str2, objArr);
    }
}
