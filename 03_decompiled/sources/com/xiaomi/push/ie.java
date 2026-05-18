package com.xiaomi.push;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class ie {

    /* renamed from: a, reason: collision with root package name */
    private static int f12281a = Integer.MAX_VALUE;

    public static void a(ib ibVar, byte b) {
        a(ibVar, b, f12281a);
    }

    public static void a(ib ibVar, byte b, int i) {
        if (i <= 0) {
            throw new hv("Maximum skip depth exceeded");
        }
        int i2 = 0;
        switch (b) {
            case 2:
                ibVar.mo695a();
                return;
            case 3:
                ibVar.a();
                return;
            case 4:
                ibVar.mo682a();
                return;
            case 5:
            case 7:
            case 9:
            default:
                return;
            case 6:
                ibVar.mo692a();
                return;
            case 8:
                ibVar.mo683a();
                return;
            case 10:
                ibVar.mo684a();
                return;
            case 11:
                ibVar.mo691a();
                return;
            case 12:
                ibVar.mo689a();
                while (true) {
                    byte b2 = ibVar.mo685a().f12275a;
                    if (b2 == 0) {
                        ibVar.f();
                        return;
                    } else {
                        a(ibVar, b2, i - 1);
                        ibVar.g();
                    }
                }
            case 13:
                ia mo687a = ibVar.mo687a();
                while (i2 < mo687a.f874a) {
                    int i3 = i - 1;
                    a(ibVar, mo687a.f12278a, i3);
                    a(ibVar, mo687a.b, i3);
                    i2++;
                }
                ibVar.h();
                return;
            case 14:
                Cif mo688a = ibVar.mo688a();
                while (i2 < mo688a.f875a) {
                    a(ibVar, mo688a.f12282a, i - 1);
                    i2++;
                }
                ibVar.j();
                return;
            case 15:
                hz mo686a = ibVar.mo686a();
                while (i2 < mo686a.f871a) {
                    a(ibVar, mo686a.f12276a, i - 1);
                    i2++;
                }
                ibVar.i();
                return;
        }
    }
}
