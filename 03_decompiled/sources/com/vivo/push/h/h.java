package com.vivo.push.h;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
final class h extends ab {
    public h(com.vivo.push.v vVar) {
        super(vVar);
    }

    @Override // com.vivo.push.s
    public final void a(com.vivo.push.v vVar) {
        com.vivo.push.b.i iVar = (com.vivo.push.b.i) vVar;
        String f = iVar.f();
        com.vivo.push.util.t.d("OnBindTask", "doTask,订阅APP结果 = " + iVar.j() + " clientToken= " + f);
        com.vivo.push.m.a().a(iVar.i(), iVar.j(), f);
        com.vivo.push.t.a(new i(this, f, iVar));
    }
}
