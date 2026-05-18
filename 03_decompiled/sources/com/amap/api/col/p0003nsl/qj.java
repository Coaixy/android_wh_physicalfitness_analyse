package com.amap.api.col.p0003nsl;

import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class qj extends qg {
    private static qj b = new qj();

    private qj() {
        super(5120);
    }

    public static qj b() {
        return b;
    }

    public final byte[] a(byte[] bArr, byte[] bArr2, List<? extends qn> list) {
        if (list == null) {
            return null;
        }
        try {
            int size = list.size();
            if (size <= 0 || bArr == null) {
                return null;
            }
            a();
            int a2 = qq.a((sb) this.f3112a, bArr);
            int[] iArr = new int[size];
            for (int i = 0; i < size; i++) {
                qn qnVar = list.get(i);
                iArr[i] = qv.a(this.f3112a, (byte) qnVar.a(), qv.a(this.f3112a, qnVar.b()));
            }
            this.f3112a.c(qq.a(this.f3112a, a2, bArr2 != null ? qq.b(this.f3112a, bArr2) : 0, qq.a(this.f3112a, iArr)));
            return this.f3112a.c();
        } catch (Throwable th) {
            ru.a(th);
            return null;
        }
    }

    public final byte[] c() {
        super.a();
        try {
            this.f3112a.c(rt.a(this.f3112a, rs.a(), this.f3112a.a(rs.f()), this.f3112a.a(rs.c()), (byte) rs.m(), this.f3112a.a(rs.i()), this.f3112a.a(rs.h()), this.f3112a.a(a(rs.g())), this.f3112a.a(a(rs.j())), rr.a(rs.n()), this.f3112a.a(rs.l()), this.f3112a.a(rs.k()), this.f3112a.a(rs.d()), this.f3112a.a(rs.e())));
            return this.f3112a.c();
        } catch (Exception e) {
            ru.a(e);
            return null;
        }
    }

    private static String a(String str) {
        return str == null ? "" : str;
    }
}
