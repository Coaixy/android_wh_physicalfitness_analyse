package com.opos.mobad.template.e.a;

import android.content.Context;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
class c implements a {

    /* renamed from: a, reason: collision with root package name */
    private static volatile c f8869a;

    public static c a() {
        if (f8869a == null) {
            synchronized (c.class) {
                try {
                    if (f8869a == null) {
                        f8869a = new c();
                    }
                } finally {
                }
            }
        }
        return f8869a;
    }

    public com.opos.mobad.template.e.a b() {
        return com.opos.mobad.template.e.a.FULLSCREEN_SLIDE;
    }

    @Override // com.opos.mobad.template.e.a.a
    public com.opos.mobad.template.e.c.a a(Context context, int i) {
        if (i == 21 || i == 60 || i == 62 || i == 2058) {
            return new com.opos.mobad.template.e.c.c.a(context, b());
        }
        return null;
    }
}
