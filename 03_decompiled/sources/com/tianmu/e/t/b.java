package com.tianmu.e.t;

import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    private final List<com.tianmu.e.r.f> f11087a = new ArrayList();

    @NonNull
    public List<com.tianmu.e.r.f> a() {
        List<com.tianmu.e.r.f> list;
        synchronized (this) {
            list = this.f11087a;
        }
        return list;
    }

    public void a(@NonNull com.tianmu.e.r.f fVar) {
        synchronized (this) {
            this.f11087a.add(fVar);
        }
    }
}
