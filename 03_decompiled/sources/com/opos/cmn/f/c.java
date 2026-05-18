package com.opos.cmn.f;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class c {

    /* renamed from: a, reason: collision with root package name */
    private static b f7389a;

    public static b a() {
        b bVar;
        b bVar2 = f7389a;
        if (bVar2 != null) {
            return bVar2;
        }
        synchronized (c.class) {
            try {
                bVar = f7389a;
                if (bVar == null) {
                    bVar = new a();
                    f7389a = bVar;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return bVar;
    }

    public static String b() {
        return "";
    }
}
