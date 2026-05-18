package com.opos.mobad.template.e.a;

import android.content.Context;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
class g implements a {

    /* renamed from: a, reason: collision with root package name */
    private static volatile g f8873a;

    public static g a() {
        if (f8873a == null) {
            synchronized (g.class) {
                try {
                    if (f8873a == null) {
                        f8873a = new g();
                    }
                } finally {
                }
            }
        }
        return f8873a;
    }

    public com.opos.mobad.template.e.a b() {
        return com.opos.mobad.template.e.a.TILT;
    }

    @Override // com.opos.mobad.template.e.a.a
    public com.opos.mobad.template.e.c.a a(Context context, int i) {
        if (i == 2123) {
            return new com.opos.mobad.template.e.c.c.f(context, b());
        }
        if (i == 2128 || i == 2129) {
            return new com.opos.mobad.template.e.c.b.c(context, b());
        }
        return null;
    }
}
