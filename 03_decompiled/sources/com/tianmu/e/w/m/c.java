package com.tianmu.e.w.m;

import androidx.annotation.NonNull;
import com.tianmu.biz.utils.f0;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public abstract class c {

    public static class b extends c {

        /* renamed from: a, reason: collision with root package name */
        private volatile boolean f11123a;

        public b() {
            super();
        }

        @Override // com.tianmu.e.w.m.c
        public void a() {
            if (this.f11123a) {
                f0.a("Glide: Already released");
                throw new IllegalStateException("Already released");
            }
        }

        @Override // com.tianmu.e.w.m.c
        public void a(boolean z) {
            this.f11123a = z;
        }
    }

    private c() {
    }

    @NonNull
    public static c b() {
        return new b();
    }

    public abstract void a();

    public abstract void a(boolean z);
}
