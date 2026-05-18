package com.vivo.push.h;

import android.content.Context;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
final class aj extends com.vivo.push.s {
    public aj(com.vivo.push.v vVar) {
        super(vVar);
    }

    @Override // com.vivo.push.s
    public final void a(com.vivo.push.v vVar) {
        Context context = this.f11701a;
        if (context == null) {
            com.vivo.push.util.t.d("SendCommandTask", "SendCommandTask " + vVar + " ; mContext is Null");
            return;
        }
        if (vVar == null) {
            com.vivo.push.util.t.d("SendCommandTask", "SendCommandTask pushCommand is Null");
            return;
        }
        com.vivo.push.model.a a2 = com.vivo.push.util.aa.a(context, com.vivo.push.restructure.a.a().f());
        int b = vVar.b();
        if (b != 2009) {
            if (b != 2011) {
                switch (b) {
                    case 2002:
                    case 2003:
                    case 2004:
                    case 2005:
                        if (a2 == null || a2.c()) {
                            com.vivo.push.m.a().a(((com.vivo.push.b.c) vVar).g(), 1005);
                            break;
                        } else {
                            com.vivo.push.b.c cVar = (com.vivo.push.b.c) vVar;
                            int a3 = com.vivo.push.util.y.a(cVar);
                            if (a3 != 0) {
                                com.vivo.push.m.a().a(cVar.g(), a3);
                                return;
                            }
                        }
                        break;
                }
            } else {
                com.vivo.push.util.t.d("SendCommandTask", "SendCommandTask pushCommand is " + ((com.vivo.push.b.x) vVar).e());
            }
        } else if (com.vivo.push.util.t.b()) {
            com.vivo.push.m.a();
            com.vivo.push.restructure.a.a().e().e();
            com.vivo.push.util.c cVar2 = new com.vivo.push.util.c();
            cVar2.a(this.f11701a, "com.vivo.push_preferences.hybridapptoken_v1");
            cVar2.b();
            new com.vivo.push.util.z(this.f11701a).b();
        }
        if (a2 == null) {
            com.vivo.push.util.t.d("SendCommandTask", "SendCommandTask " + vVar + " ; pushPkgInfo is Null");
            return;
        }
        String a4 = a2.a();
        if (a2.c()) {
            try {
                com.vivo.push.m.a().a(((com.vivo.push.b.c) vVar).g(), 1004);
            } catch (Exception e) {
                e.printStackTrace();
            }
            vVar = new com.vivo.push.b.e();
            com.vivo.push.util.t.d("SendCommandTask", "SendCommandTask " + vVar + " ; pkgName is InBlackList ");
        }
        com.vivo.push.a.a.a(this.f11701a, a4, vVar);
    }
}
