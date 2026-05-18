package com.tianmu.e.r.p;

import androidx.annotation.NonNull;
import com.tianmu.e.r.p.e;
import com.tianmu.e.r.s.d.w;
import java.io.InputStream;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class k implements e<InputStream> {

    /* renamed from: a, reason: collision with root package name */
    private final w f10889a;

    public k(InputStream inputStream, com.tianmu.e.r.q.a0.b bVar) {
        w wVar = new w(inputStream, bVar);
        this.f10889a = wVar;
        wVar.mark(5242880);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.tianmu.e.r.p.e
    @NonNull
    public InputStream a() {
        this.f10889a.reset();
        return this.f10889a;
    }

    @Override // com.tianmu.e.r.p.e
    public void b() {
        this.f10889a.b();
    }

    public void c() {
        this.f10889a.a();
    }

    public static final class a implements e.a<InputStream> {

        /* renamed from: a, reason: collision with root package name */
        private final com.tianmu.e.r.q.a0.b f10890a;

        public a(com.tianmu.e.r.q.a0.b bVar) {
            this.f10890a = bVar;
        }

        @Override // com.tianmu.e.r.p.e.a
        @NonNull
        public e<InputStream> a(InputStream inputStream) {
            return new k(inputStream, this.f10890a);
        }

        @Override // com.tianmu.e.r.p.e.a
        @NonNull
        public Class<InputStream> a() {
            return InputStream.class;
        }
    }
}
