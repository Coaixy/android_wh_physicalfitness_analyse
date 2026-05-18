package com.opos.mobad.cmn.func.adhandler.a.a;

import android.content.Context;
import com.opos.cmn.i.f;
import com.opos.cmn.i.h;
import com.opos.mobad.cmn.func.adhandler.a.b;
import com.opos.mobad.cmn.func.adhandler.b;
import com.opos.mobad.cmn.func.adhandler.d;
import com.opos.mobad.cmn.func.b.e;
import java.util.HashMap;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class a extends b {
    private static String d = "AdHandler_InstallDeepLinkDataV2";
    public final String b;
    public final String c;

    public a(String str, String str2) {
        super(str);
        this.b = str2;
        this.c = f.a();
    }

    public void a(com.opos.mobad.b bVar, d dVar, b.InterfaceC0923b interfaceC0923b) {
        String str;
        String str2;
        com.opos.cmn.an.f.a.b(d, "handle() dpRequestId=", this.c);
        try {
            if (!a()) {
                a(interfaceC0923b, -1);
                com.opos.cmn.an.f.a.b(d, "handle() fail because data is invalid.");
                return;
            }
            if (a(bVar, dVar)) {
                a(interfaceC0923b, 1);
                str = d;
                str2 = "handle() success. DeepLinkUrl=" + this.f8096a;
            } else {
                a(interfaceC0923b, -3);
                str = d;
                str2 = "handle() fail because jump result is false.";
            }
            com.opos.cmn.an.f.a.b(str, str2);
        } catch (Exception e) {
            com.opos.cmn.an.f.a.d(d, "handle() fail", e);
            a(interfaceC0923b, -2);
        }
    }

    @Override // com.opos.mobad.cmn.func.adhandler.a.e
    public int b() {
        return 20;
    }

    private void a(b.InterfaceC0923b interfaceC0923b, int i) {
        if (interfaceC0923b != null) {
            interfaceC0923b.a(new b.c(b(), i));
        }
    }

    private boolean a(com.opos.mobad.b bVar, d dVar) {
        String str;
        boolean z;
        String str2;
        String str3 = "";
        Context b = bVar != null ? bVar.b() : null;
        HashMap hashMap = new HashMap();
        try {
            str2 = dVar.a().g();
            try {
                str3 = dVar.a().c();
                String i = dVar.b.i();
                h.a(hashMap, "dpUrl", this.f8096a);
                h.a(hashMap, "dpToken", this.b);
                h.a(hashMap, "reqId", str3);
                h.a(hashMap, "appPackageName", i);
                h.a(hashMap, "dpRequestId", this.c);
                z = com.opos.cmn.e.a.a().a(b, hashMap);
            } catch (Exception e) {
                e = e;
                str = str3;
                str3 = str2;
                com.opos.cmn.an.f.a.d(d, "executeDeeplink() fail", e);
                z = false;
                str2 = str3;
                str3 = str;
                e.a(bVar, str2, str3, hashMap);
                return z;
            }
        } catch (Exception e2) {
            e = e2;
            str = "";
        }
        e.a(bVar, str2, str3, hashMap);
        return z;
    }
}
