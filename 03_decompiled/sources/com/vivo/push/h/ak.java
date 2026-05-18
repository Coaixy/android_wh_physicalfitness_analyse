package com.vivo.push.h;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
final class ak extends com.vivo.push.s {
    public ak(com.vivo.push.v vVar) {
        super(vVar);
    }

    @Override // com.vivo.push.s
    public final void a(com.vivo.push.v vVar) {
        com.vivo.push.b.c cVar = (com.vivo.push.b.c) vVar;
        com.vivo.push.model.a a2 = com.vivo.push.util.aa.a(this.f11701a, com.vivo.push.restructure.a.a().f());
        if (a2 == null) {
            com.vivo.push.m.a().a(cVar.g(), 1005, new Object[0]);
            return;
        }
        String a3 = a2.a();
        if (a2.c()) {
            com.vivo.push.m.a().a(cVar.g(), 1004, new Object[0]);
            vVar = new com.vivo.push.b.e();
        } else {
            int a4 = com.vivo.push.util.y.a(cVar);
            if (a4 != 0) {
                com.vivo.push.m.a().a(cVar.g(), a4, new Object[0]);
                return;
            }
        }
        com.vivo.push.a.a.a(this.f11701a, a3, vVar);
    }
}
