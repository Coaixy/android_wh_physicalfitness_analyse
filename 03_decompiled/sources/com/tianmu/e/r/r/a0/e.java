package com.tianmu.e.r.r.a0;

import androidx.annotation.NonNull;
import com.tianmu.e.r.k;
import com.tianmu.e.r.r.h;
import com.tianmu.e.r.r.o;
import com.tianmu.e.r.r.p;
import com.tianmu.e.r.r.s;
import java.io.InputStream;
import java.net.URL;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class e implements o<URL, InputStream> {

    /* renamed from: a, reason: collision with root package name */
    private final o<h, InputStream> f10976a;

    public static class a implements p<URL, InputStream> {
        @Override // com.tianmu.e.r.r.p
        @NonNull
        public o<URL, InputStream> a(s sVar) {
            return new e(sVar.a(h.class, InputStream.class));
        }
    }

    public e(o<h, InputStream> oVar) {
        this.f10976a = oVar;
    }

    @Override // com.tianmu.e.r.r.o
    public o.a<InputStream> a(@NonNull URL url, int i, int i2, @NonNull k kVar) {
        return this.f10976a.a(new h(url), i, i2, kVar);
    }

    @Override // com.tianmu.e.r.r.o
    public boolean a(@NonNull URL url) {
        return true;
    }
}
