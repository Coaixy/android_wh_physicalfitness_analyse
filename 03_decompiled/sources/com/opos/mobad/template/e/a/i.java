package com.opos.mobad.template.e.a;

import android.content.Context;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class i {

    /* renamed from: a, reason: collision with root package name */
    private static volatile i f8875a;

    /* renamed from: com.opos.mobad.template.e.a.i$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f8876a;

        static {
            int[] iArr = new int[com.opos.mobad.template.e.a.values().length];
            f8876a = iArr;
            try {
                iArr[com.opos.mobad.template.e.a.SHAKE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f8876a[com.opos.mobad.template.e.a.FORWARD.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f8876a[com.opos.mobad.template.e.a.TILT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f8876a[com.opos.mobad.template.e.a.UP_SLIDE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f8876a[com.opos.mobad.template.e.a.FULLSCREEN_SLIDE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f8876a[com.opos.mobad.template.e.a.SHAKE_AND_UP_SLIDE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f8876a[com.opos.mobad.template.e.a.SLIDE_LAYER.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    private i() {
    }

    private a a(com.opos.mobad.template.e.a aVar) {
        switch (AnonymousClass1.f8876a[aVar.ordinal()]) {
            case 1:
                return e.a();
            case 2:
                return b.a();
            case 3:
                return g.a();
            case 4:
                return h.a();
            case 5:
                return c.a();
            case 6:
                return d.a();
            case 7:
                return f.a();
            default:
                return null;
        }
    }

    public static i a() {
        if (f8875a == null) {
            synchronized (i.class) {
                try {
                    if (f8875a == null) {
                        f8875a = new i();
                    }
                } finally {
                }
            }
        }
        return f8875a;
    }

    public com.opos.mobad.template.e.c.a a(Context context, int i, com.opos.mobad.template.e.a aVar) {
        a a2 = a(aVar);
        if (a2 != null) {
            return a2.a(context, i);
        }
        return null;
    }
}
