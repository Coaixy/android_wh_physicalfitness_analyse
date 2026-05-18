package com.xiaomi.push.service;

import android.content.Context;
import com.xiaomi.mipush.sdk.ErrorCode;
import com.xiaomi.push.fj;
import com.xiaomi.push.service.XMPushService;
import com.xiaomi.push.service.XMPushService.b;
import com.xiaomi.push.service.am;
import java.util.Collection;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class s extends XMPushService.j {

    /* renamed from: a, reason: collision with root package name */
    private XMPushService f12407a;

    /* renamed from: a, reason: collision with other field name */
    private String f1044a;

    /* renamed from: a, reason: collision with other field name */
    private byte[] f1045a;
    private String b;
    private String c;

    public s(XMPushService xMPushService, String str, String str2, String str3, byte[] bArr) {
        super(9);
        this.f12407a = xMPushService;
        this.f1044a = str;
        this.f1045a = bArr;
        this.b = str2;
        this.c = str3;
    }

    @Override // com.xiaomi.push.service.XMPushService.j
    public String a() {
        return "register app";
    }

    @Override // com.xiaomi.push.service.XMPushService.j
    /* renamed from: a */
    public void mo462a() {
        am.b next;
        p m825a = q.m825a((Context) this.f12407a);
        if (m825a == null) {
            try {
                m825a = q.a(this.f12407a, this.f1044a, this.b, this.c);
            } catch (Exception e) {
                com.xiaomi.channel.commonutils.logger.b.d("fail to register push account. ".concat(String.valueOf(e)));
            }
        }
        if (m825a == null) {
            com.xiaomi.channel.commonutils.logger.b.d("no account for registration.");
            t.a(this.f12407a, ErrorCode.ERROR_AUTHERICATION_ERROR, "no account.");
            return;
        }
        com.xiaomi.channel.commonutils.logger.b.m131a("do registration now.");
        Collection<am.b> m777a = am.a().m777a("5");
        if (m777a.isEmpty()) {
            next = m825a.a(this.f12407a);
            w.a(this.f12407a, next);
            am.a().a(next);
        } else {
            next = m777a.iterator().next();
        }
        if (!this.f12407a.m752c()) {
            t.a(this.f1044a, this.f1045a);
            this.f12407a.a(true);
            return;
        }
        try {
            am.c cVar = next.f968a;
            if (cVar == am.c.binded) {
                w.a(this.f12407a, this.f1044a, this.f1045a);
            } else if (cVar == am.c.unbind) {
                t.a(this.f1044a, this.f1045a);
                XMPushService xMPushService = this.f12407a;
                xMPushService.getClass();
                xMPushService.a(xMPushService.new b(next));
            }
        } catch (fj e2) {
            com.xiaomi.channel.commonutils.logger.b.d("meet error, disconnect connection. ".concat(String.valueOf(e2)));
            this.f12407a.a(10, e2);
        }
    }
}
