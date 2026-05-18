package com.xiaomi.push.service;

import com.xiaomi.push.es;
import com.xiaomi.push.fj;
import com.xiaomi.push.service.XMPushService;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
class c extends XMPushService.j {

    /* renamed from: a, reason: collision with root package name */
    private XMPushService f12385a;

    /* renamed from: a, reason: collision with other field name */
    private es[] f1010a;

    public c(XMPushService xMPushService, es[] esVarArr) {
        super(4);
        this.f12385a = xMPushService;
        this.f1010a = esVarArr;
    }

    @Override // com.xiaomi.push.service.XMPushService.j
    public String a() {
        return "batch send message.";
    }

    @Override // com.xiaomi.push.service.XMPushService.j
    /* renamed from: a */
    public void mo462a() {
        try {
            es[] esVarArr = this.f1010a;
            if (esVarArr != null) {
                this.f12385a.a(esVarArr);
            }
        } catch (fj e) {
            com.xiaomi.channel.commonutils.logger.b.a(e);
            this.f12385a.a(10, e);
        }
    }
}
