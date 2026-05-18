package com.vivo.push.h;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
final class af extends ab {
    public af(com.vivo.push.v vVar) {
        super(vVar);
    }

    @Override // com.vivo.push.s
    public final void a(com.vivo.push.v vVar) {
        com.vivo.push.b.i iVar = (com.vivo.push.b.i) vVar;
        com.vivo.push.util.t.c("OnUnBindTask", "doTask,解订阅APP结果 = " + iVar.j() + " clientToken= " + iVar.f());
        com.vivo.push.m.a().a(iVar.i(), iVar.j(), new Object[0]);
        com.vivo.push.t.a(new ag(this, iVar));
    }
}
