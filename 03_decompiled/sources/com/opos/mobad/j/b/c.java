package com.opos.mobad.j.b;

import android.content.Context;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class c {

    /* renamed from: a, reason: collision with root package name */
    static AtomicBoolean f8379a = new AtomicBoolean(false);

    public static final com.opos.mobad.d.d.a a(Context context, int i, com.opos.mobad.d.d.b bVar) {
        return 1 == i ? new com.opos.mobad.j.c.b(context, bVar) : new com.opos.mobad.j.c.a(context, bVar);
    }

    public static int b() {
        return 2;
    }

    public static final com.opos.mobad.d.d.a a(Context context, com.opos.mobad.d.d.b bVar) {
        return a(context, b(), bVar);
    }

    public static com.opos.mobad.template.l.a a(int i) {
        return 1 == i ? new b() : new a();
    }

    public static void a(boolean z) {
        f8379a.set(z);
    }

    public static boolean a() {
        return f8379a.get();
    }
}
