package com.xiaomi.push;

import android.content.Context;
import android.net.TrafficStats;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import com.xiaomi.push.service.XMPushService;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class eo implements fe {

    /* renamed from: a, reason: collision with root package name */
    private int f12180a;

    /* renamed from: a, reason: collision with other field name */
    fb f423a;

    /* renamed from: a, reason: collision with other field name */
    XMPushService f424a;

    /* renamed from: a, reason: collision with other field name */
    private Exception f425a;
    private long e;
    private long f;

    /* renamed from: a, reason: collision with other field name */
    private long f422a = 0;
    private long b = 0;
    private long c = 0;
    private long d = 0;

    /* renamed from: a, reason: collision with other field name */
    private String f426a = "";

    public eo(XMPushService xMPushService) {
        this.e = 0L;
        this.f = 0L;
        this.f424a = xMPushService;
        b();
        int myUid = Process.myUid();
        try {
            this.f = TrafficStats.getUidRxBytes(myUid);
            this.e = TrafficStats.getUidTxBytes(myUid);
        } catch (Exception e) {
            com.xiaomi.channel.commonutils.logger.b.m131a("Failed to obtain traffic data during initialization: ".concat(String.valueOf(e)));
            this.f = -1L;
            this.e = -1L;
        }
    }

    private void b() {
        this.b = 0L;
        this.d = 0L;
        this.f422a = 0L;
        this.c = 0L;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (av.m234a((Context) this.f424a)) {
            this.f422a = elapsedRealtime;
        }
        if (this.f424a.m752c()) {
            this.c = elapsedRealtime;
        }
    }

    private synchronized void c() {
        com.xiaomi.channel.commonutils.logger.b.c("stat connpt = " + this.f426a + " netDuration = " + this.b + " ChannelDuration = " + this.d + " channelConnectedTime = " + this.c);
        ek ekVar = new ek();
        ekVar.f401a = (byte) 0;
        ekVar.a(ej.CHANNEL_ONLINE_RATE.a());
        ekVar.a(this.f426a);
        ekVar.d((int) (System.currentTimeMillis() / 1000));
        ekVar.b((int) (this.b / 1000));
        ekVar.c((int) (this.d / 1000));
        ep.m465a().a(ekVar);
        b();
    }

    public Exception a() {
        return this.f425a;
    }

    /* renamed from: a, reason: collision with other method in class */
    public synchronized void m464a() {
        try {
            XMPushService xMPushService = this.f424a;
            if (xMPushService == null) {
                return;
            }
            String m230a = av.m230a((Context) xMPushService);
            boolean b = av.b(this.f424a);
            long elapsedRealtime = SystemClock.elapsedRealtime();
            long j = this.f422a;
            if (j > 0) {
                this.b += elapsedRealtime - j;
                this.f422a = 0L;
            }
            long j2 = this.c;
            if (j2 != 0) {
                this.d += elapsedRealtime - j2;
                this.c = 0L;
            }
            if (b) {
                if ((!TextUtils.equals(this.f426a, m230a) && this.b > 30000) || this.b > 5400000) {
                    c();
                }
                this.f426a = m230a;
                if (this.f422a == 0) {
                    this.f422a = elapsedRealtime;
                }
                if (this.f424a.m752c()) {
                    this.c = elapsedRealtime;
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.xiaomi.push.fe
    public void b(fb fbVar) {
        m464a();
        this.c = SystemClock.elapsedRealtime();
        eq.a(0, ej.CONN_SUCCESS.a(), fbVar.mo497a(), fbVar.a());
    }

    @Override // com.xiaomi.push.fe
    public void a(fb fbVar) {
        this.f12180a = 0;
        this.f425a = null;
        this.f423a = fbVar;
        this.f426a = av.m230a((Context) this.f424a);
        eq.a(0, ej.CONN_SUCCESS.a());
    }

    @Override // com.xiaomi.push.fe
    public void a(fb fbVar, int i, Exception exc) {
        long j;
        long j2;
        if (this.f12180a == 0 && this.f425a == null) {
            this.f12180a = i;
            this.f425a = exc;
            eq.b(fbVar.mo497a(), exc);
        }
        if (i == 22 && this.c != 0) {
            long m495a = fbVar.m495a() - this.c;
            if (m495a < 0) {
                m495a = 0;
            }
            this.d += m495a + (fh.b() / 2);
            this.c = 0L;
        }
        m464a();
        int myUid = Process.myUid();
        try {
            j = TrafficStats.getUidRxBytes(myUid);
            j2 = TrafficStats.getUidTxBytes(myUid);
        } catch (Exception e) {
            com.xiaomi.channel.commonutils.logger.b.m131a("Failed to obtain traffic data: ".concat(String.valueOf(e)));
            j = -1;
            j2 = -1;
        }
        com.xiaomi.channel.commonutils.logger.b.c("Stats rx=" + (j - this.f) + ", tx=" + (j2 - this.e));
        this.f = j;
        this.e = j2;
    }

    @Override // com.xiaomi.push.fe
    public void a(fb fbVar, Exception exc) {
        eq.a(0, ej.CHANNEL_CON_FAIL.a(), 1, fbVar.mo497a(), av.b(this.f424a) ? 1 : 0);
        m464a();
    }
}
