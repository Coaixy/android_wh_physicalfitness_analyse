package com.hihonor.hianalytics.hnha;

import android.text.TextUtils;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public abstract class w0 {
    private s0 a(int i) {
        String str;
        if (i != 0) {
            str = i();
            if (!TextUtils.isEmpty(str)) {
                return new s0(t0.UDID, str);
            }
        } else {
            str = "";
        }
        if ((i & 2) != 0) {
            str = g();
            if (!TextUtils.isEmpty(str)) {
                return new s0(t0.IMEI, str);
            }
        }
        if ((i & 1) == 0) {
            return new s0(t0.EMPTY, str);
        }
        return new s0(t0.SN, h());
    }

    private s0 b(int i) {
        String str;
        if ((i & 4) != 0 && (i & 1) != 0) {
            return new s0(t0.UDID, a(h()));
        }
        if ((i & 1) != 0) {
            str = h();
            if (!TextUtils.isEmpty(str)) {
                return new s0(t0.SN, str);
            }
        } else {
            str = "";
        }
        if ((i & 2) == 0) {
            return new s0(t0.EMPTY, str);
        }
        return new s0(t0.IMEI, g());
    }

    private boolean f() {
        return !TextUtils.isEmpty(g.m());
    }

    private String g() {
        b1 b = x0.c().b();
        if (TextUtils.isEmpty(b.l())) {
            b.e(com.hihonor.hianalytics.util.n.c());
        }
        return b.l();
    }

    private String h() {
        b1 b = x0.c().b();
        if (TextUtils.isEmpty(b.t())) {
            b.h(com.hihonor.hianalytics.util.n.d());
        }
        return b.t();
    }

    private String i() {
        b1 b = x0.c().b();
        if (TextUtils.isEmpty(b.u())) {
            b.i(u0.c());
        }
        return b.u();
    }

    public abstract String a();

    public abstract String a(String str);

    public abstract String b();

    public abstract String c();

    public abstract int d();

    public s0 e() {
        String c = c();
        if (!TextUtils.isEmpty(c)) {
            return new s0(t0.UDID, c);
        }
        String a2 = a();
        if (!TextUtils.isEmpty(a2)) {
            return new s0(t0.IMEI, a2);
        }
        boolean f = f();
        String b = b();
        return !TextUtils.isEmpty(b) ? f ? new s0(t0.SN, b) : new s0(t0.UDID, a(b)) : f ? a(d()) : b(d());
    }
}
