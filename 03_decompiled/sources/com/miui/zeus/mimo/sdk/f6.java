package com.miui.zeus.mimo.sdk;

import com.miui.zeus.mimo.sdk.click.ClickAreaType;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class f6 {

    /* renamed from: a, reason: collision with root package name */
    public d6 f6712a;
    public j6 b;
    public String c;
    public Map<String, Long> d;
    public Map<String, Object> e;
    public String f;
    public String g;
    public String h;
    public String i;
    public String j;
    public g6 k;

    public static f6 a(int i, String str) {
        f6 f6Var = new f6();
        f6Var.j = String.valueOf(i);
        f6Var.i = str;
        return f6Var;
    }

    public static f6 a(String str, ClickAreaType clickAreaType, e6 e6Var, g6 g6Var) {
        f6 f6Var = new f6();
        f6Var.f6712a = new d6(str, ijiami_1011.s.s.s.d(new byte[]{82, 89, 93, 87, 8}, "1544cb"), clickAreaType, e6Var);
        f6Var.k = g6Var;
        return f6Var;
    }

    public static f6 a(String str, e6 e6Var, ClickAreaType clickAreaType) {
        f6 f6Var = new f6();
        f6Var.f6712a = new d6(str, null, clickAreaType, e6Var);
        return f6Var;
    }

    public static f6 a(String str, j6 j6Var) {
        f6 f6Var = new f6();
        f6Var.f = str;
        f6Var.b = j6Var;
        return f6Var;
    }

    public static f6 a(ClickAreaType clickAreaType, e6 e6Var) {
        return a(null, clickAreaType, e6Var, null);
    }
}
