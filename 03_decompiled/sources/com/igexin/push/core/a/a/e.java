package com.igexin.push.core.a.a;

import com.igexin.push.core.d;
import com.igexin.push.d.c.q;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public final class e extends com.igexin.push.core.a.a {
    private static final String b = com.igexin.push.config.c.f6050a + "_RegisterFailResultAction";

    @Override // com.igexin.push.core.a.a
    public final void a() {
    }

    @Override // com.igexin.push.core.a.a
    public final void b() {
    }

    @Override // com.igexin.push.core.a.a
    public final boolean c() {
        return false;
    }

    @Override // com.igexin.push.core.a.a
    public final boolean a(Object obj) {
        if ((obj instanceof q) && ((q) obj).b == 1) {
            String str = b;
            com.igexin.c.a.c.a.a(str, "Register failed because of the wrong appid");
            com.igexin.c.a.c.a.a(str + "|Register failed because of the wrong appid", new Object[0]);
            com.igexin.c.a.c.a.d.a().a("Register failed because of the wrong appid = " + com.igexin.push.core.e.f6143a);
            com.igexin.push.core.e.q = true;
            d.a.f6125a.h.b();
        }
        return true;
    }
}
