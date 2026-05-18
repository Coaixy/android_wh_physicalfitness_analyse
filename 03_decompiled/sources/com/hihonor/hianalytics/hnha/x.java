package com.hihonor.hianalytics.hnha;

import android.util.Pair;
import androidx.annotation.NonNull;
import java.util.List;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public abstract class x {
    public static x b() {
        return new c0();
    }

    public abstract int a(long j);

    @NonNull
    public abstract Pair<Boolean, Map<String, String>> a(@NonNull String str, List<String> list);

    @NonNull
    public abstract Pair<Boolean, Map<String, String>> a(@NonNull String str, Map<String, String> map);

    public abstract String a(@NonNull String str, String str2, boolean z, String str3);

    @NonNull
    public abstract List<String> a(@NonNull String str);

    public abstract boolean a(@NonNull String str, String str2);

    public abstract boolean a(boolean z);

    @NonNull
    public abstract Map<String, String> b(@NonNull String str);

    public abstract String c(@NonNull String str);

    public abstract boolean c();
}
