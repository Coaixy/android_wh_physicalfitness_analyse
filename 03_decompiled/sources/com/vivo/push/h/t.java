package com.vivo.push.h;

import com.vivo.push.model.UnvarnishedMessage;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
final class t extends ab {
    public t(com.vivo.push.v vVar) {
        super(vVar);
    }

    @Override // com.vivo.push.s
    public final void a(com.vivo.push.v vVar) {
        com.vivo.push.b.o oVar = (com.vivo.push.b.o) vVar;
        UnvarnishedMessage f = oVar.f();
        if (f != null && f.isTransMsgArrive()) {
            com.vivo.push.m.a().a(new com.vivo.push.b.h(String.valueOf(oVar.h())));
        }
        if (com.vivo.push.m.a().g() && !a(com.vivo.push.util.ah.c(this.f11701a), oVar.e(), oVar.k())) {
            super.a(1021);
            return;
        }
        if (f == null) {
            super.a(2807);
            com.vivo.push.util.t.a("OnMessageTask", " message is null");
            return;
        }
        if (f.isTransMsgExpired()) {
            com.vivo.push.util.t.d("OnMessageTask", "tragetType is Expired msg =" + f.getMsgId());
            ((ab) this).b.onTransmissionMessageExpired(f);
            super.a(0);
            return;
        }
        com.vivo.push.util.t.d("OnMessageTask", "tragetType is " + f.getTargetType() + " ; messageId is " + f.getMsgId());
        ((ab) this).b.onTransmissionMessage(this.f11701a, f);
        super.a(0);
    }
}
