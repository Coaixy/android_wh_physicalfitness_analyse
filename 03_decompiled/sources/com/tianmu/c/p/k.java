package com.tianmu.c.p;

import android.os.Handler;
import android.os.Looper;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class k {

    /* renamed from: a, reason: collision with root package name */
    private int f10756a;
    private final Handler b;

    public class a implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final b f10757a;

        public a(k kVar, b bVar) {
            this.f10757a = bVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            b bVar = this.f10757a;
            if (bVar != null) {
                bVar.a();
            }
        }
    }

    public interface b {
        void a();
    }

    public static class c {

        /* renamed from: a, reason: collision with root package name */
        private static k f10758a = new k(null);
    }

    private k() {
        this.f10756a = 1;
        this.b = new Handler(Looper.getMainLooper());
    }

    public static k b() {
        return c.f10758a;
    }

    private boolean c() {
        return this.f10756a > 0;
    }

    private void d() {
        int i = this.f10756a - 1;
        this.f10756a = i;
        if (i < 0) {
            this.f10756a = 0;
        }
    }

    public void a() {
        d();
        this.b.removeCallbacksAndMessages(null);
    }

    public /* synthetic */ k(a aVar) {
        this();
    }

    public void a(b bVar) {
        if (c()) {
            d();
            this.b.postDelayed(new a(this, bVar), 30000L);
        }
    }
}
