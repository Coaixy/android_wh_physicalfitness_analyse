package com.xiaomi.push.service;

import com.xiaomi.push.ep;
import com.xiaomi.push.service.XMPushService.e;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
class as {
    private static int d = 300000;

    /* renamed from: a, reason: collision with other field name */
    private XMPushService f984a;
    private int b = 0;
    private int c = 0;

    /* renamed from: a, reason: collision with root package name */
    private int f12366a = 500;

    /* renamed from: a, reason: collision with other field name */
    private long f983a = 0;

    public as(XMPushService xMPushService) {
        this.f984a = xMPushService;
    }

    private int a() {
        double d2;
        if (this.b > 8) {
            return 300000;
        }
        double random = (Math.random() * 2.0d) + 1.0d;
        int i = this.b;
        if (i > 4) {
            d2 = 60000.0d;
        } else {
            if (i <= 1) {
                if (this.f983a == 0) {
                    return 0;
                }
                if (System.currentTimeMillis() - this.f983a >= 310000) {
                    this.f12366a = 1000;
                    this.c = 0;
                    return 0;
                }
                int i2 = this.f12366a;
                int i3 = d;
                if (i2 >= i3) {
                    return i2;
                }
                int i4 = this.c + 1;
                this.c = i4;
                if (i4 >= 4) {
                    return i3;
                }
                this.f12366a = (int) (i2 * 1.5d);
                return i2;
            }
            d2 = 10000.0d;
        }
        return (int) (random * d2);
    }

    /* renamed from: a, reason: collision with other method in class */
    public void m787a() {
        this.f983a = System.currentTimeMillis();
        this.f984a.a(1);
        this.b = 0;
    }

    public void a(boolean z) {
        if (!this.f984a.m747a()) {
            com.xiaomi.channel.commonutils.logger.b.c("should not reconnect as no client or network.");
            return;
        }
        if (z) {
            if (!this.f984a.m748a(1)) {
                this.b++;
            }
            this.f984a.a(1);
            com.xiaomi.channel.commonutils.logger.b.m132a("ReconnectionManager", "-->tryReconnect(): exec ConnectJob");
            XMPushService xMPushService = this.f984a;
            xMPushService.getClass();
            xMPushService.a(xMPushService.new e());
            return;
        }
        if (this.f984a.m748a(1)) {
            return;
        }
        int a2 = a();
        this.b++;
        com.xiaomi.channel.commonutils.logger.b.m131a("schedule reconnect in " + a2 + "ms");
        XMPushService xMPushService2 = this.f984a;
        xMPushService2.getClass();
        xMPushService2.a(xMPushService2.new e(), (long) a2);
        if (this.b == 2 && ep.m465a().m470a()) {
            z.b();
        }
        if (this.b == 3) {
            z.a();
        }
    }
}
