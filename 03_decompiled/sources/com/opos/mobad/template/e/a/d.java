package com.opos.mobad.template.e.a;

import android.content.Context;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
class d implements a {

    /* renamed from: a, reason: collision with root package name */
    private static volatile d f8870a;

    public static d a() {
        if (f8870a == null) {
            synchronized (d.class) {
                try {
                    if (f8870a == null) {
                        f8870a = new d();
                    }
                } finally {
                }
            }
        }
        return f8870a;
    }

    public com.opos.mobad.template.e.a b() {
        return com.opos.mobad.template.e.a.SHAKE_AND_UP_SLIDE;
    }

    @Override // com.opos.mobad.template.e.a.a
    public com.opos.mobad.template.e.c.a a(Context context, int i) {
        if (i == 2120) {
            return new com.opos.mobad.template.e.c.c.c(context, true, b());
        }
        if (i != 2121) {
            return null;
        }
        return new com.opos.mobad.template.e.c.c.c(context, false, b());
    }
}
