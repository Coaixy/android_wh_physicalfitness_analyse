package com.opos.cmn.func.dl.base.c;

import android.content.Context;
import android.text.TextUtils;
import com.opos.cmn.func.dl.base.exception.DlException;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class f implements e {

    /* renamed from: a, reason: collision with root package name */
    private String f7450a;

    @Override // com.opos.cmn.func.dl.base.c.e
    public final String a() {
        return this.f7450a;
    }

    @Override // com.opos.cmn.func.dl.base.c.e
    public final void a(Context context, d dVar, String str, b bVar) {
        com.opos.cmn.an.f.a.a("RedirectHandler", "RedirectHandler process ,url=".concat(String.valueOf(str)));
        int d = dVar.d();
        this.f7450a = "";
        a aVar = (a) dVar;
        aVar.a((d) null);
        int i = 0;
        while (true) {
            if (d != 301 && d != 302 && d != 303 && d != 300 && d != 307 && d != 308) {
                if (TextUtils.isEmpty(this.f7450a) || !com.opos.cmn.func.dl.base.i.a.a(d)) {
                    return;
                }
                aVar.a(dVar);
                return;
            }
            dVar.c();
            i++;
            if (i > 5) {
                throw new DlException(1002);
            }
            String a2 = dVar.a("Location");
            if (a2 == null) {
                throw new DlException(1002);
            }
            this.f7450a = a2;
            dVar = new c();
            dVar.a(context, this.f7450a, bVar);
            d = dVar.d();
        }
    }
}
