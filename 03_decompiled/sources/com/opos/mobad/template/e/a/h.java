package com.opos.mobad.template.e.a;

import android.content.Context;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
class h implements a {

    /* renamed from: a, reason: collision with root package name */
    private static volatile h f8874a;

    public static h a() {
        if (f8874a == null) {
            synchronized (h.class) {
                try {
                    if (f8874a == null) {
                        f8874a = new h();
                    }
                } finally {
                }
            }
        }
        return f8874a;
    }

    public com.opos.mobad.template.e.a b() {
        return com.opos.mobad.template.e.a.UP_SLIDE;
    }

    @Override // com.opos.mobad.template.e.a.a
    public com.opos.mobad.template.e.c.a a(Context context, int i) {
        if (i != 59 && i != 68 && i != 71 && i != 2024 && i != 2041 && i != 2053 && i != 2061) {
            if (i == 2071) {
                return new com.opos.mobad.template.e.c.a.a(context, b());
            }
            if (i != 2073) {
                return null;
            }
        }
        return new com.opos.mobad.template.e.c.c.g(context, b());
    }
}
