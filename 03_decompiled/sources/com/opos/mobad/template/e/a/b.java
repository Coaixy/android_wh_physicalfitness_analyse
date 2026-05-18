package com.opos.mobad.template.e.a;

import android.content.Context;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
class b implements a {

    /* renamed from: a, reason: collision with root package name */
    private static volatile b f8868a;

    public static b a() {
        if (f8868a == null) {
            synchronized (b.class) {
                try {
                    if (f8868a == null) {
                        f8868a = new b();
                    }
                } finally {
                }
            }
        }
        return f8868a;
    }

    public com.opos.mobad.template.e.a b() {
        return com.opos.mobad.template.e.a.FORWARD;
    }

    @Override // com.opos.mobad.template.e.a.a
    public com.opos.mobad.template.e.c.a a(Context context, int i) {
        if (i == 2122) {
            return new com.opos.mobad.template.e.c.c.b(context, b());
        }
        if (i == 2130 || i == 2131) {
            return new com.opos.mobad.template.e.c.b.a(context, b());
        }
        return null;
    }
}
