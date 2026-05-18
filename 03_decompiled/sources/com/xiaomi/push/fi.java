package com.xiaomi.push;

import android.content.Context;
import android.os.SystemClock;
import com.xiaomi.push.service.XMPushService;
import java.io.IOException;
import java.net.Socket;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public abstract class fi extends fb {

    /* renamed from: a, reason: collision with root package name */
    protected Exception f12203a;

    /* renamed from: a, reason: collision with other field name */
    protected Socket f486a;
    protected XMPushService b;
    private int c;

    /* renamed from: c, reason: collision with other field name */
    String f487c;
    private String d;
    protected volatile long e;
    protected volatile long f;
    protected volatile long g;
    private long h;

    public fi(XMPushService xMPushService, fc fcVar) {
        super(xMPushService, fcVar);
        this.f12203a = null;
        this.f487c = null;
        this.e = 0L;
        this.f = 0L;
        this.g = 0L;
        this.h = 0L;
        this.b = xMPushService;
    }

    public Context a() {
        return this.b;
    }

    /* renamed from: a */
    public abstract void mo489a(boolean z);

    @Override // com.xiaomi.push.fb
    public void b(int i, Exception exc) {
        a(i, exc);
        if ((exc != null || i == 18) && this.g != 0) {
            a(exc);
        }
    }

    public String c() {
        return ((fb) this).f472a;
    }

    public synchronized void e() {
        try {
            if (!m502c() && !m501b()) {
                a(0, 0, (Exception) null);
                a(((fb) this).f469a);
                return;
            }
            com.xiaomi.channel.commonutils.logger.b.m131a("WARNING: current xmpp has connected");
        } catch (IOException e) {
            throw new fj(e);
        }
    }

    public void f() {
        this.e = SystemClock.elapsedRealtime();
    }

    public void g() {
        this.f = SystemClock.elapsedRealtime();
    }

    public cd a(final String str) {
        cd a2 = ch.a().a(str, false);
        if (!a2.b()) {
            fz.a(new Runnable() { // from class: com.xiaomi.push.fi.3
                @Override // java.lang.Runnable
                public void run() {
                    ch.a().a(str, true);
                }
            });
        }
        return a2;
    }

    @Override // com.xiaomi.push.fb
    public void b(boolean z) {
        final long elapsedRealtime = SystemClock.elapsedRealtime();
        final long currentTimeMillis = System.currentTimeMillis();
        mo489a(z);
        com.xiaomi.push.service.m.a(this.b).m812c();
        if (z) {
            return;
        }
        this.b.a(new XMPushService.j(13) { // from class: com.xiaomi.push.fi.1
            @Override // com.xiaomi.push.service.XMPushService.j
            public String a() {
                return "check the ping-pong." + currentTimeMillis;
            }

            @Override // com.xiaomi.push.service.XMPushService.j
            /* renamed from: a */
            public void mo462a() {
                Thread.yield();
                if (!fi.this.m502c() || fi.this.a(elapsedRealtime)) {
                    return;
                }
                com.xiaomi.push.service.m.a(fi.this.b).m811b();
                fi.this.b.a(22, (Exception) null);
            }
        }, 10000L);
    }

    public void c(final int i, final Exception exc) {
        av.b();
        this.b.a(new XMPushService.j(2) { // from class: com.xiaomi.push.fi.2
            @Override // com.xiaomi.push.service.XMPushService.j
            public String a() {
                return "shutdown the connection. " + i + ", " + exc;
            }

            @Override // com.xiaomi.push.service.XMPushService.j
            /* renamed from: a */
            public void mo462a() {
                fi.this.b.a(i, exc);
            }
        });
    }

    @Override // com.xiaomi.push.fb
    /* renamed from: a */
    public String mo497a() {
        return this.d;
    }

    /* renamed from: a, reason: collision with other method in class */
    public Socket m508a() {
        return new Socket();
    }

    /* renamed from: a, reason: collision with other method in class */
    public synchronized void mo509a() {
    }

    public synchronized void a(int i, Exception exc) {
        if (b() == 2) {
            return;
        }
        a(2, i, exc);
        ((fb) this).f472a = "";
        try {
            this.f486a.close();
        } catch (Throwable unused) {
        }
        this.e = 0L;
        this.f = 0L;
    }

    private void a(fc fcVar) {
        a(fcVar.c(), fcVar.m503a());
    }

    public void a(Exception exc) {
        if (SystemClock.elapsedRealtime() - this.g < 300000) {
            if (!av.m234a((Context) this.b)) {
                return;
            }
            int i = this.c + 1;
            this.c = i;
            if (i < 2) {
                return;
            }
            String mo497a = mo497a();
            com.xiaomi.channel.commonutils.logger.b.m131a("max short conn time reached, sink down current host:".concat(String.valueOf(mo497a)));
            a(mo497a, 0L, exc);
        }
        this.c = 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0301  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0339  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0226  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0241  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x01d8 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0268 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0259  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0228  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x02a7  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x02c2  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x02e4  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x02e7  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x02d7  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x02a9  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x019b  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x01dd  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01d8 A[SYNTHETIC] */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 8 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void a(java.lang.String r32, int r33) {
        /*
            Method dump skipped, instructions count: 836
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xiaomi.push.fi.a(java.lang.String, int):void");
    }

    public void a(String str, long j, Exception exc) {
        cd a2 = ch.a().a(fc.a(), false);
        if (a2 != null) {
            a2.b(str, j, 0L, exc);
            ch.a().m319c();
        }
    }

    @Override // com.xiaomi.push.fb
    public void a(es[] esVarArr) {
        throw new fj("Don't support send Blob");
    }
}
