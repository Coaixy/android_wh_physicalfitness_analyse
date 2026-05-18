package com.xiaomi.push;

import android.os.SystemClock;
import android.text.TextUtils;
import com.xiaomi.push.dq;
import com.xiaomi.push.fb;
import com.xiaomi.push.service.XMPushService;
import com.xiaomi.push.service.am;
import java.util.Iterator;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class ez extends fi {

    /* renamed from: a, reason: collision with root package name */
    private eu f12193a;

    /* renamed from: a, reason: collision with other field name */
    private ev f456a;

    /* renamed from: a, reason: collision with other field name */
    private Thread f457a;

    /* renamed from: a, reason: collision with other field name */
    private byte[] f458a;

    public ez(XMPushService xMPushService, fc fcVar) {
        super(xMPushService, fcVar);
    }

    private es a(boolean z) {
        ey eyVar = new ey();
        if (z) {
            eyVar.a("1");
        }
        byte[] m471a = eq.m471a();
        if (m471a != null) {
            dq.j jVar = new dq.j();
            jVar.a(a.a(m471a));
            eyVar.a(jVar.m455a(), (String) null);
        }
        return eyVar;
    }

    private void h() {
        try {
            this.f12193a = new eu(((fi) this).f486a.getInputStream(), this);
            this.f456a = new ev(((fi) this).f486a.getOutputStream(), this);
            Thread thread = new Thread("Blob Reader (" + ((fb) this).b + ")") { // from class: com.xiaomi.push.ez.1
                @Override // java.lang.Thread, java.lang.Runnable
                public void run() {
                    try {
                        ez.this.f12193a.m485a();
                    } catch (Exception e) {
                        ez.this.c(9, e);
                    }
                }
            };
            this.f457a = thread;
            thread.start();
        } catch (Exception e) {
            throw new fj("Error to init reader and writer", e);
        }
    }

    @Override // com.xiaomi.push.fb
    public void b(es esVar) {
        ev evVar = this.f456a;
        if (evVar == null) {
            throw new fj("the writer is null.");
        }
        try {
            int a2 = evVar.a(esVar);
            ((fb) this).d = SystemClock.elapsedRealtime();
            String f = esVar.f();
            if (!TextUtils.isEmpty(f)) {
                ga.a(((fb) this).f471a, f, a2, false, true, System.currentTimeMillis());
            }
            Iterator<fb.a> it = ((fb) this).f478b.values().iterator();
            while (it.hasNext()) {
                it.next().a(esVar);
            }
        } catch (Exception e) {
            throw new fj(e);
        }
    }

    public void b(fp fpVar) {
        if (fpVar == null) {
            return;
        }
        Iterator<fb.a> it = ((fb) this).f475a.values().iterator();
        while (it.hasNext()) {
            it.next().a(fpVar);
        }
    }

    @Override // com.xiaomi.push.fi
    /* renamed from: a */
    public synchronized void mo509a() {
        h();
        this.f456a.a();
    }

    @Override // com.xiaomi.push.fi
    public synchronized void a(int i, Exception exc) {
        try {
            eu euVar = this.f12193a;
            if (euVar != null) {
                euVar.b();
                this.f12193a = null;
            }
            ev evVar = this.f456a;
            if (evVar != null) {
                try {
                    evVar.b();
                } catch (Exception e) {
                    com.xiaomi.channel.commonutils.logger.b.d("SlimConnection shutdown cause exception: ".concat(String.valueOf(e)));
                }
                this.f456a = null;
            }
            this.f458a = null;
            super.a(i, exc);
        } catch (Throwable th) {
            throw th;
        }
    }

    public void a(es esVar) {
        if (esVar == null) {
            return;
        }
        if (com.xiaomi.push.service.e.a(esVar)) {
            es esVar2 = new es();
            esVar2.a(esVar.a());
            esVar2.a("SYNC", "ACK_RTT");
            esVar2.a(esVar.e());
            esVar2.b(esVar.m479b());
            esVar2.a(esVar.m482c());
            XMPushService xMPushService = ((fb) this).f471a;
            xMPushService.a(new com.xiaomi.push.service.aw(xMPushService, esVar2));
        }
        if (esVar.m476a()) {
            com.xiaomi.channel.commonutils.logger.b.m131a("[Slim] RCV blob chid=" + esVar.a() + "; id=" + esVar.e() + "; errCode=" + esVar.b() + "; err=" + esVar.m483c());
        }
        if (esVar.a() == 0) {
            if ("PING".equals(esVar.m473a())) {
                com.xiaomi.channel.commonutils.logger.b.m131a("[Slim] RCV ping id=" + esVar.e());
                g();
            } else if ("CLOSE".equals(esVar.m473a())) {
                c(13, null);
            }
        }
        Iterator<fb.a> it = ((fb) this).f475a.values().iterator();
        while (it.hasNext()) {
            it.next().a(esVar);
        }
    }

    @Override // com.xiaomi.push.fb
    @Deprecated
    public void a(fp fpVar) {
        b(es.a(fpVar, (String) null));
    }

    @Override // com.xiaomi.push.fb
    public synchronized void a(am.b bVar) {
        er.a(bVar, c(), this);
    }

    @Override // com.xiaomi.push.fb
    public synchronized void a(String str, String str2) {
        er.a(str, str2, this);
    }

    @Override // com.xiaomi.push.fi
    /* renamed from: a, reason: collision with other method in class */
    public void mo489a(boolean z) {
        if (this.f456a == null) {
            throw new fj("The BlobWriter is null.");
        }
        es a2 = a(z);
        com.xiaomi.channel.commonutils.logger.b.m131a("[Slim] SND ping id=" + a2.e());
        b(a2);
        f();
    }

    @Override // com.xiaomi.push.fi, com.xiaomi.push.fb
    public void a(es[] esVarArr) {
        for (es esVar : esVarArr) {
            b(esVar);
        }
    }

    @Override // com.xiaomi.push.fb
    /* renamed from: a, reason: collision with other method in class */
    public boolean mo490a() {
        return true;
    }

    /* renamed from: a, reason: collision with other method in class */
    public synchronized byte[] m491a() {
        try {
            if (this.f458a == null && !TextUtils.isEmpty(((fb) this).f472a)) {
                String m789a = com.xiaomi.push.service.ax.m789a();
                StringBuilder sb = new StringBuilder();
                String str = ((fb) this).f472a;
                sb.append(str.substring(str.length() / 2));
                sb.append(m789a.substring(m789a.length() / 2));
                this.f458a = com.xiaomi.push.service.ar.a(((fb) this).f472a.getBytes(), sb.toString().getBytes());
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f458a;
    }
}
