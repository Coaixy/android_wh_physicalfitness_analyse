package com.opos.mobad.g.a.c;

import android.content.Context;
import com.opos.cmn.i.g;
import com.opos.mobad.c.a.d;
import com.opos.mobad.c.b;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    private Context f8289a;

    /* renamed from: com.opos.mobad.g.a.c.a$a, reason: collision with other inner class name */
    public static final class C0940a {

        /* renamed from: a, reason: collision with root package name */
        public final boolean f8291a;
        public final int b;
        public final String c;

        public C0940a(int i, String str) {
            this.f8291a = i == 0;
            this.b = i;
            this.c = str;
        }
    }

    public a(Context context) {
        this.f8289a = context.getApplicationContext();
    }

    private boolean b(int i) {
        if (!com.opos.mobad.service.e.a.a(b.k().j()) || !c(i)) {
            return false;
        }
        com.opos.cmn.an.f.a.b("", "checkChannel is child " + i);
        return true;
    }

    private boolean c(int i) {
        return i == d.a.b || i == d.a.d || i == d.a.f || i == d.a.g || i == d.a.h || i == d.a.i || i == d.a.j || i == d.a.k || i == d.a.l;
    }

    public C0940a a(int i) {
        return !b.a().a(i) ? new C0940a(-5, "") : b(i) ? new C0940a(-8, "") : new C0940a(0, "");
    }

    public C0940a a(int i, boolean z) {
        return (z && c(i)) ? new C0940a(-10, "") : (c(i) && g.a(this.f8289a)) ? new C0940a(-11, "inter error keyguard") : a(i);
    }

    public C0940a a(String str) {
        return !b.l() ? new C0940a(-4, "SDK not initialized") : !b.b().a(str) ? new C0940a(1035, "inter error request") : new C0940a(0, "");
    }

    public C0940a a(String str, int i) {
        return !b.b().a(str) ? new C0940a(1035, "inter error request") : b(i) ? new C0940a(-8, "inter error request") : new C0940a(0, "");
    }

    public C0940a a(String str, int i, boolean z) {
        return (z && c(i)) ? new C0940a(-10, "inter error request server bidding") : (c(i) && g.a(this.f8289a)) ? new C0940a(-11, "inter error keyguard") : a(str, i);
    }
}
