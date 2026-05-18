package com.miui.zeus.mimo.sdk;

import android.text.TextUtils;
import com.google.common.base.Ascii;
import com.miui.zeus.mimo.sdk.server.http.Error;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class g5<T> {

    /* renamed from: a, reason: collision with root package name */
    public final T f6722a;
    public final v6 b;
    public final d5 c;

    public g5(v6 v6Var, d5 d5Var) {
        this.f6722a = null;
        this.b = v6Var;
        this.c = d5Var;
    }

    public static <T> g5<T> a(Error error, d5 d5Var) {
        return new g5<>(new v6(error), d5Var);
    }

    public boolean b() {
        return this.f6722a != null && this.b == null && this.c == null;
    }

    public g5(T t) {
        this.f6722a = t;
        this.b = null;
        this.c = null;
    }

    public static String a(d5 d5Var) {
        if (d5Var != null && d5Var.e == 2) {
            return String.valueOf(d5Var.a());
        }
        return null;
    }

    public static String b(d5 d5Var) {
        if (d5Var == null) {
            return null;
        }
        return d5Var.e == 2 ? d5Var.b() : d5Var.d();
    }

    public g5(T t, v6 v6Var, d5 d5Var) {
        this.f6722a = t;
        this.b = v6Var;
        this.c = d5Var;
    }

    public String a() {
        StringBuilder sb = new StringBuilder();
        if (this.b != null) {
            sb.append(ijiami_1011.s.s.s.d(new byte[]{3, 16, 69, 10, 74, 38, 14, 1, 87, 16, 10}, "fb7e8e"));
            sb.append(this.b.f6908a);
        }
        d5 d5Var = this.c;
        if (d5Var == null) {
            return sb.toString();
        }
        String d = d5Var.d();
        if (!TextUtils.isEmpty(d)) {
            sb.append(ijiami_1011.s.s.s.d(new byte[]{Ascii.CAN, Ascii.DC2}, "4229ff"));
        }
        sb.append(d);
        return sb.toString();
    }
}
