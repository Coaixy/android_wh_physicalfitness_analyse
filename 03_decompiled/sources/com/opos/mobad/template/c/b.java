package com.opos.mobad.template.c;

import android.content.Context;
import com.opos.mobad.template.a;
import com.opos.mobad.template.g.am;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class b implements d {
    @Override // com.opos.mobad.template.c.d
    public com.opos.mobad.template.a a(Context context, int i, com.opos.mobad.template.l.a aVar, a.InterfaceC0977a interfaceC0977a, com.opos.mobad.d.a aVar2) {
        com.opos.mobad.template.a a2;
        if (i == 2) {
            a2 = com.opos.mobad.template.b.c.a(context, a(context), i, aVar2);
        } else if (i == 3) {
            a2 = com.opos.mobad.template.b.b.a(context, a(context), i, aVar2);
        } else if (i == 4) {
            a2 = com.opos.mobad.template.b.b.b(context, a(context), i, aVar2);
        } else if (i == 53) {
            a2 = com.opos.mobad.template.b.b.c(context, a(context), i, aVar2);
        } else if (i == 2027) {
            a2 = com.opos.mobad.template.b.b.d(context, a(context), i, aVar2);
        } else if (i == 2032) {
            a2 = com.opos.mobad.template.b.d.d(context, a(context), i, aVar2);
        } else if (i == 2047) {
            a2 = com.opos.mobad.template.b.d.c(context, a(context), i, aVar2);
        } else if (i == 2044) {
            a2 = com.opos.mobad.template.b.d.a(context, a(context), i, aVar2);
        } else {
            if (i != 2045) {
                return null;
            }
            a2 = com.opos.mobad.template.b.d.b(context, a(context), i, aVar2);
        }
        a2.a(interfaceC0977a);
        return a2;
    }

    private static am a(Context context) {
        int b = com.opos.cmn.an.h.f.a.b(context);
        return new am(b, (int) (b * 0.6d));
    }
}
