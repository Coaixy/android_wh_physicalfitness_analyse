package com.hihonor.hianalytics.hnha;

import android.util.Pair;
import androidx.annotation.NonNull;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public final class l0 {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f5097a;

    @NonNull
    public final List<n0> b;
    public final List<Pair<String, Long>> c;

    public l0(boolean z, @NonNull List<n0> list) {
        this(z, list, null);
    }

    public boolean a() {
        List<Pair<String, Long>> list = this.c;
        return (list == null || list.isEmpty()) ? false : true;
    }

    public l0(boolean z, @NonNull List<n0> list, List<Pair<String, Long>> list2) {
        this.f5097a = z;
        this.b = list;
        this.c = list2;
    }
}
