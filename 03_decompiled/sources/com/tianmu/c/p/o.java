package com.tianmu.c.p;

import android.os.SystemClock;
import com.tianmu.biz.utils.s0;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class o {

    /* renamed from: a, reason: collision with root package name */
    private long f10764a;
    private long b;
    private boolean c;
    private int d;
    private int e;

    public static class b {

        /* renamed from: a, reason: collision with root package name */
        private static o f10765a = new o();
    }

    private o() {
        this.f10764a = 0L;
        this.b = 0L;
        this.c = false;
        this.d = 1;
        this.e = 1;
    }

    public static o h() {
        return b.f10765a;
    }

    public int a() {
        return this.e;
    }

    public int b() {
        return this.d;
    }

    public long c() {
        return this.c ? this.f10764a + (SystemClock.elapsedRealtime() - this.b) : com.tianmu.biz.utils.t.a();
    }

    public boolean d() {
        return this.c;
    }

    public void e() {
        long c = c();
        if (s0.a().b("SP_VL_TI_F_TAG") == 0) {
            s0.a().a("SP_VL_TI_F_TAG", c / 1000);
        }
        s0.a().a("SP_VL_TI_L_TAG", c / 1000);
    }

    public void f() {
        int i = this.e - 1;
        this.e = i;
        if (i < 0) {
            this.e = 0;
        }
    }

    public void g() {
        int i = this.d - 1;
        this.d = i;
        if (i < 0) {
            this.d = 0;
        }
    }

    public void a(long j) {
        long a2 = com.tianmu.biz.utils.t.a();
        if (j - a2 <= 60000 && a2 - j <= 10000) {
            this.c = false;
            return;
        }
        this.c = true;
        this.f10764a = j;
        this.b = SystemClock.elapsedRealtime();
    }
}
