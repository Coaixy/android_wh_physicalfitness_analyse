package com.xiaomi.push.service;

import com.xiaomi.push.es;
import com.xiaomi.push.fj;
import com.xiaomi.push.service.XMPushService;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class aw extends XMPushService.j {

    /* renamed from: a, reason: collision with root package name */
    private es f12371a;

    /* renamed from: a, reason: collision with other field name */
    private XMPushService f986a;

    public aw(XMPushService xMPushService, es esVar) {
        super(4);
        this.f986a = xMPushService;
        this.f12371a = esVar;
    }

    @Override // com.xiaomi.push.service.XMPushService.j
    public String a() {
        return "send a message.";
    }

    @Override // com.xiaomi.push.service.XMPushService.j
    /* renamed from: a */
    public void mo462a() {
        try {
            es esVar = this.f12371a;
            if (esVar != null) {
                if (e.a(esVar)) {
                    this.f12371a.c(System.currentTimeMillis() - this.f12371a.m472a());
                }
                this.f986a.a(this.f12371a);
            }
        } catch (fj e) {
            com.xiaomi.channel.commonutils.logger.b.a(e);
            this.f986a.a(10, e);
        }
    }
}
