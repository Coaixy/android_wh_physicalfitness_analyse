package com.vivo.push.restructure.a.a;

import android.text.TextUtils;
import com.vivo.push.sdk.PushMessageCallback;
import com.vivo.push.util.t;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
final class e extends a<com.vivo.push.restructure.a.a> {
    public e(com.vivo.push.restructure.a.a aVar, j jVar) {
        super("ClientDispatchNode", aVar, jVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.vivo.push.restructure.a.a.a
    public int a(com.vivo.push.restructure.a.a aVar) {
        PushMessageCallback b = b(aVar);
        if (b == null) {
            return 2804;
        }
        int i = 0;
        if (aVar != null && aVar.g()) {
            com.vivo.push.restructure.request.d.a().a(aVar);
            return 0;
        }
        if (aVar != null) {
            int l = aVar.l();
            String m = aVar.m();
            if (l == 3) {
                String i2 = com.vivo.push.m.a().i();
                if (TextUtils.isEmpty(i2) || !TextUtils.equals(i2, m)) {
                    i = 2810;
                }
            } else if (l == 4) {
                com.vivo.push.m.a();
                if (!com.vivo.push.m.c().contains(m)) {
                    i = 2811;
                }
            }
            if (i != 0) {
                com.vivo.push.util.g.a().execute(new f(this, l, m));
                return i;
            }
        }
        try {
            return com.vivo.push.m.a().a(aVar.b(), b);
        } catch (Exception unused) {
            return 2808;
        }
    }

    private static PushMessageCallback b(com.vivo.push.restructure.a.a aVar) {
        try {
            return (PushMessageCallback) Class.forName(com.vivo.push.restructure.a.a().e().a(com.vivo.push.restructure.a.a().b(), aVar.b().getAction())).getConstructor(null).newInstance(null);
        } catch (Exception e) {
            t.b("DispatchNode", "reflect e: ", e);
            return null;
        }
    }
}
