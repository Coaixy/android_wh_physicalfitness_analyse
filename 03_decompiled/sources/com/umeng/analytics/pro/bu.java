package com.umeng.analytics.pro;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class bu extends cb {

    /* renamed from: a, reason: collision with root package name */
    public static final int f11236a = 0;
    public static final int b = 1;
    public static final int c = 2;
    public static final int d = 3;
    public static final int e = 4;
    public static final int f = 5;
    public static final int g = 6;
    public static final int h = 7;
    private static final cz j = new cz("TApplicationException");
    private static final cp k = new cp("message", (byte) 11, 1);
    private static final cp l = new cp("type", (byte) 8, 2);
    private static final long m = 1;
    protected int i;

    public bu() {
        this.i = 0;
    }

    public int a() {
        return this.i;
    }

    public void b(cu cuVar) throws cb {
        cuVar.a(j);
        if (getMessage() != null) {
            cuVar.a(k);
            cuVar.a(getMessage());
            cuVar.c();
        }
        cuVar.a(l);
        cuVar.a(this.i);
        cuVar.c();
        cuVar.d();
        cuVar.b();
    }

    public static bu a(cu cuVar) throws cb {
        cuVar.j();
        String str = null;
        int i = 0;
        while (true) {
            cp l2 = cuVar.l();
            byte b2 = l2.b;
            if (b2 == 0) {
                cuVar.k();
                return new bu(i, str);
            }
            short s = l2.c;
            if (s != 1) {
                if (s != 2) {
                    cx.a(cuVar, b2);
                } else if (b2 == 8) {
                    i = cuVar.w();
                } else {
                    cx.a(cuVar, b2);
                }
            } else if (b2 == 11) {
                str = cuVar.z();
            } else {
                cx.a(cuVar, b2);
            }
            cuVar.m();
        }
    }

    public bu(int i) {
        this.i = i;
    }

    public bu(int i, String str) {
        super(str);
        this.i = i;
    }

    public bu(String str) {
        super(str);
        this.i = 0;
    }
}
