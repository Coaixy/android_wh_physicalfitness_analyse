package com.opos.mobad.video.player.g.b;

import android.app.Activity;
import com.opos.mobad.d.a;
import com.opos.mobad.f.e;
import com.opos.mobad.j.b.c;
import com.opos.mobad.model.data.MaterialData;
import com.opos.mobad.template.a;
import com.opos.mobad.template.f.m;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class b {
    private static volatile b b;

    /* renamed from: a, reason: collision with root package name */
    private final com.opos.mobad.d.a f9743a = new com.opos.mobad.d.a() { // from class: com.opos.mobad.video.player.g.b.b.1
        @Override // com.opos.mobad.d.a
        public void a(String str, String str2, int i, int i2, a.InterfaceC0929a interfaceC0929a) {
            e.a().a(str, str2, i, i2, interfaceC0929a);
        }

        @Override // com.opos.mobad.d.a
        public void a(String str, String str2, a.InterfaceC0929a interfaceC0929a) {
            e.a().a(str, str2, interfaceC0929a);
        }
    };

    private b() {
    }

    public com.opos.mobad.template.a a(Activity activity, MaterialData materialData, a.InterfaceC0977a interfaceC0977a) {
        com.opos.mobad.d.d.a a2 = c.a(activity, null);
        m b2 = a(activity, materialData) ? m.b(activity, a2, b.f9743a, -10007) : m.a(activity, a2, b.f9743a, -10008);
        b2.a(interfaceC0977a);
        return b2;
    }

    public static b a() {
        b bVar = b;
        if (bVar == null) {
            synchronized (a.class) {
                try {
                    bVar = b;
                    if (bVar == null) {
                        bVar = new b();
                        b = bVar;
                    }
                } finally {
                }
            }
        }
        return bVar;
    }

    private boolean a(Activity activity, MaterialData materialData) {
        if (materialData == null) {
            return false;
        }
        int b2 = materialData.b();
        return b2 == 7 || b2 == 12 || b2 == 14 || b2 == 2007;
    }
}
