package com.opos.mobad.template.e.b;

import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class a {
    public static int c = 100;
    public static int d = 2;
    public static int e = 1000;
    public static int f = 5000;
    public static int g = 10;
    public static int h = 1000;
    public static int i = 10;
    public static int j = 500;

    /* renamed from: a, reason: collision with root package name */
    public final com.opos.mobad.template.e.a f8877a;
    public final String b;

    /* renamed from: com.opos.mobad.template.e.b.a$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f8878a;

        static {
            int[] iArr = new int[com.opos.mobad.template.e.a.values().length];
            f8878a = iArr;
            try {
                iArr[com.opos.mobad.template.e.a.SHAKE_AND_UP_SLIDE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f8878a[com.opos.mobad.template.e.a.SHAKE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f8878a[com.opos.mobad.template.e.a.TILT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f8878a[com.opos.mobad.template.e.a.FORWARD.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f8878a[com.opos.mobad.template.e.a.UP_SLIDE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f8878a[com.opos.mobad.template.e.a.FULLSCREEN_SLIDE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f8878a[com.opos.mobad.template.e.a.SLIDE_LAYER.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    public a(com.opos.mobad.template.d.b bVar) {
        String str;
        if (bVar == null) {
            this.f8877a = com.opos.mobad.template.e.a.UNKNOWN;
            str = "";
        } else {
            this.f8877a = bVar.L;
            str = bVar.j;
        }
        this.b = str;
    }

    public static a a(com.opos.mobad.template.d.b bVar) {
        if (bVar == null) {
            return new a(bVar);
        }
        switch (AnonymousClass1.f8878a[bVar.L.ordinal()]) {
        }
        return new a(bVar);
    }

    public String a(com.opos.mobad.template.d.b bVar, String str) {
        Map<String, String> map;
        if (bVar != null && (map = bVar.J) != null) {
            try {
                if (map.containsKey(str)) {
                    return map.get(str);
                }
            } catch (Exception e2) {
                com.opos.cmn.an.f.a.d("BaseInteractiveInfo", "getValueSafe", e2);
            }
        }
        return null;
    }
}
