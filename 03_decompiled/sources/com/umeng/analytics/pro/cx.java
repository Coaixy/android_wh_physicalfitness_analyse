package com.umeng.analytics.pro;

import com.umeng.analytics.pro.co;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class cx {

    /* renamed from: a, reason: collision with root package name */
    private static int f11263a = Integer.MAX_VALUE;

    public static void a(int i) {
        f11263a = i;
    }

    public static void a(cu cuVar, byte b) throws cb {
        a(cuVar, b, f11263a);
    }

    public static void a(cu cuVar, byte b, int i) throws cb {
        if (i > 0) {
            int i2 = 0;
            switch (b) {
                case 2:
                    cuVar.t();
                    return;
                case 3:
                    cuVar.u();
                    return;
                case 4:
                    cuVar.y();
                    return;
                case 5:
                case 7:
                case 9:
                default:
                    return;
                case 6:
                    cuVar.v();
                    return;
                case 8:
                    cuVar.w();
                    return;
                case 10:
                    cuVar.x();
                    return;
                case 11:
                    cuVar.A();
                    return;
                case 12:
                    cuVar.j();
                    while (true) {
                        byte b2 = cuVar.l().b;
                        if (b2 == 0) {
                            cuVar.k();
                            return;
                        } else {
                            a(cuVar, b2, i - 1);
                            cuVar.m();
                        }
                    }
                case 13:
                    cr n = cuVar.n();
                    while (i2 < n.c) {
                        int i3 = i - 1;
                        a(cuVar, n.f11259a, i3);
                        a(cuVar, n.b, i3);
                        i2++;
                    }
                    cuVar.o();
                    return;
                case 14:
                    cy r = cuVar.r();
                    while (i2 < r.b) {
                        a(cuVar, r.f11264a, i - 1);
                        i2++;
                    }
                    cuVar.s();
                    return;
                case 15:
                    cq p = cuVar.p();
                    while (i2 < p.b) {
                        a(cuVar, p.f11258a, i - 1);
                        i2++;
                    }
                    cuVar.q();
                    return;
            }
        } else {
            throw new cb("Maximum skip depth exceeded");
        }
    }

    public static cw a(byte[] bArr, cw cwVar) {
        if (bArr[0] > 16) {
            return new co.a();
        }
        return (bArr.length <= 1 || (bArr[1] & 128) == 0) ? cwVar : new co.a();
    }
}
