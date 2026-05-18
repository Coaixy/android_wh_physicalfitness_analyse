package com.amap.api.col.p0003nsl;

import android.content.Context;
import android.text.TextUtils;
import kotlinx.coroutines.DebugKt;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class jb {

    /* renamed from: a, reason: collision with root package name */
    private Context f2795a;

    public jb(Context context) {
        this.f2795a = context.getApplicationContext();
    }

    private static String b() {
        return DebugKt.DEBUG_PROPERTY_VALUE_OFF;
    }

    private static String c() {
        return "ANDA0605000";
    }

    private static String d() {
        return "";
    }

    private String e() {
        return mj.a(this.f2795a);
    }

    private static String f() {
        return "9.7.2";
    }

    private static String g() {
        return "";
    }

    private static String h() {
        return mj.k();
    }

    private static String i() {
        return "";
    }

    private static String j() {
        return "";
    }

    private static String k() {
        return "";
    }

    private static String l() {
        return "";
    }

    private static String m() {
        return "";
    }

    private static String n() {
        return "";
    }

    private static String o() {
        return "";
    }

    private static String p() {
        return "ANDH070308";
    }

    private static String q() {
        return "android";
    }

    private static String r() {
        return "";
    }

    private static String s() {
        return "";
    }

    public final String a() {
        StringBuilder sb = new StringBuilder("");
        sb.append("personal_switch=");
        sb.append(b());
        sb.append("&autodiv=");
        sb.append(c());
        String d = d();
        if (!TextUtils.isEmpty(d)) {
            sb.append("&tid=");
            sb.append(d);
        }
        String e = e();
        if (!TextUtils.isEmpty(e)) {
            sb.append("&adiu=");
            sb.append(e);
        }
        String f = f();
        if (!TextUtils.isEmpty(f)) {
            sb.append("&app_version=");
            sb.append(f);
        }
        String g = g();
        if (!TextUtils.isEmpty(g)) {
            sb.append("&cifa=");
            sb.append(g);
        }
        String h = h();
        if (!TextUtils.isEmpty(h)) {
            sb.append("&deviceid=");
            sb.append(h);
        }
        String i = i();
        if (!TextUtils.isEmpty(i)) {
            sb.append("&did=");
            sb.append(i);
        }
        String j = j();
        if (!TextUtils.isEmpty(j)) {
            sb.append("&didv=");
            sb.append(j);
        }
        String k = k();
        if (!TextUtils.isEmpty(k)) {
            sb.append("&dic=");
            sb.append(k);
        }
        String l = l();
        if (!TextUtils.isEmpty(l)) {
            sb.append("&dip=");
            sb.append(l);
        }
        String m = m();
        if (!TextUtils.isEmpty(m)) {
            sb.append("&diu=");
            sb.append(m);
        }
        String n = n();
        if (!TextUtils.isEmpty(n)) {
            sb.append("&diu2=");
            sb.append(n);
        }
        String o = o();
        if (!TextUtils.isEmpty(o)) {
            sb.append("&diu3=");
            sb.append(o);
        }
        String p = p();
        if (!TextUtils.isEmpty(p)) {
            sb.append("&div=");
            sb.append(p);
        }
        String q = q();
        if (!TextUtils.isEmpty(q)) {
            sb.append("&os=");
            sb.append(q);
        }
        String r = r();
        if (!TextUtils.isEmpty(r)) {
            sb.append("&stepid=");
            sb.append(r);
        }
        String s = s();
        if (!TextUtils.isEmpty(s)) {
            sb.append("&session=");
            sb.append(s);
        }
        return sb.toString();
    }
}
