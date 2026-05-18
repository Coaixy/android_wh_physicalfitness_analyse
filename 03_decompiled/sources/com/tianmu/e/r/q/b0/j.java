package com.tianmu.e.r.q.b0;

import androidx.annotation.NonNull;
import androidx.core.util.Pools;
import com.tianmu.e.w.k;
import com.tianmu.e.w.l;
import com.tianmu.e.w.m.a;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class j {

    /* renamed from: a, reason: collision with root package name */
    private final com.tianmu.e.w.h<com.tianmu.e.r.h, String> f10922a = new com.tianmu.e.w.h<>(1000);
    private final Pools.Pool<b> b = com.tianmu.e.w.m.a.a(10, new a(this));

    public class a implements a.d<b> {
        public a(j jVar) {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.tianmu.e.w.m.a.d
        public b a() {
            try {
                return new b(MessageDigest.getInstance("SHA-256"));
            } catch (NoSuchAlgorithmException e) {
                throw new RuntimeException(e);
            }
        }
    }

    public static final class b implements a.f {

        /* renamed from: a, reason: collision with root package name */
        final MessageDigest f10923a;
        private final com.tianmu.e.w.m.c b = com.tianmu.e.w.m.c.b();

        public b(MessageDigest messageDigest) {
            this.f10923a = messageDigest;
        }

        @Override // com.tianmu.e.w.m.a.f
        @NonNull
        public com.tianmu.e.w.m.c e() {
            return this.b;
        }
    }

    private String b(com.tianmu.e.r.h hVar) {
        b bVar = (b) k.a(this.b.acquire());
        try {
            hVar.a(bVar.f10923a);
            return l.a(bVar.f10923a.digest());
        } finally {
            this.b.release(bVar);
        }
    }

    public String a(com.tianmu.e.r.h hVar) {
        String a2;
        synchronized (this.f10922a) {
            a2 = this.f10922a.a((com.tianmu.e.w.h<com.tianmu.e.r.h, String>) hVar);
        }
        if (a2 == null) {
            a2 = b(hVar);
        }
        synchronized (this.f10922a) {
            this.f10922a.b(hVar, a2);
        }
        return a2;
    }
}
