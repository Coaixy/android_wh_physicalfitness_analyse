package com.miui.zeus.mimo.sdk;

import com.google.common.base.Ascii;
import com.miui.zeus.mimo.sdk.p4;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class a5 implements y4 {
    public static final String c = ijiami_1011.s.s.s.d(new byte[]{85, 81}, "4d3de3");

    /* renamed from: a, reason: collision with root package name */
    public ConcurrentHashMap<String, p4.b> f6546a = new ConcurrentHashMap<>();
    public p4 b;

    public String a(String str) {
        p4.b a2;
        String absolutePath;
        try {
            p4 p4Var = this.b;
            if (p4Var != null && (a2 = p4Var.a(q8.a(str))) != null && this.f6546a.putIfAbsent(str, a2) == null) {
                synchronized (p4.this) {
                    try {
                        p4.c cVar = a2.f6834a;
                        if (cVar.d != a2) {
                            throw new IllegalStateException();
                        }
                        absolutePath = cVar.b(0).getAbsolutePath();
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return absolutePath;
            }
        } catch (Exception e) {
            m.b(c, ijiami_1011.s.s.s.d(new byte[]{117, 86, 92, 14, 1, 81, 65, 17, 93, 16, 80, 3, 71, Ascii.ETB, 80, 6, 13, 65, 65, 3, 91, 92, 82, 8, 82, 90, 80}, "375bd5"), e);
        }
        return null;
    }

    public String b(String str) {
        p4 p4Var;
        String str2 = null;
        try {
            p4Var = this.b;
        } catch (Exception e) {
            m.b(c, ijiami_1011.s.s.s.d(new byte[]{80, 93, 71, 99, 7, 7, 5, 35, 91, 92, 82, 40, 86, 85, 86, 17, 43, 41, 36, Ascii.GS, 81, 85, 71, Ascii.DC2, 94, 87, 93, 11}, "7831bf"), e);
        }
        if (p4Var == null) {
            return null;
        }
        p4.d b = p4Var.b(q8.a(str));
        if (b != null) {
            str2 = b.b[0];
            b.close();
            p4 p4Var2 = this.b;
            synchronized (p4Var2) {
                p4Var2.a();
                p4Var2.f();
                p4Var2.l.flush();
            }
        }
        return str2;
    }
}
