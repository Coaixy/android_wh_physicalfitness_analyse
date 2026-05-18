package com.xiaomi.push;

import android.content.Context;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.xiaomi.push.ay;
import com.xiaomi.push.dq;
import com.xiaomi.push.ih;
import com.xiaomi.push.service.XMPushService;
import com.xiaomi.push.service.ax;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.NoSuchElementException;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class ep {

    /* renamed from: a, reason: collision with root package name */
    private int f12181a;

    /* renamed from: a, reason: collision with other field name */
    private long f427a;

    /* renamed from: a, reason: collision with other field name */
    private eo f429a;

    /* renamed from: a, reason: collision with other field name */
    private String f430a;

    /* renamed from: a, reason: collision with other field name */
    private boolean f431a = false;

    /* renamed from: a, reason: collision with other field name */
    private ay f428a = ay.a();

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        static final ep f12183a = new ep();
    }

    /* renamed from: a, reason: collision with other method in class */
    public synchronized ek m467a() {
        ek ekVar;
        ekVar = new ek();
        ekVar.a(av.m230a((Context) this.f429a.f424a));
        ekVar.f401a = (byte) 0;
        ekVar.f405b = 1;
        ekVar.d((int) (System.currentTimeMillis() / 1000));
        return ekVar;
    }

    public boolean b() {
        m466a();
        return this.f431a && this.f428a.m242a() > 0;
    }

    private ek a(ay.a aVar) {
        if (aVar.f173a == 0) {
            Object obj = aVar.f174a;
            if (obj instanceof ek) {
                return (ek) obj;
            }
            return null;
        }
        ek m467a = m467a();
        m467a.a(ej.CHANNEL_STATS_COUNTER.a());
        m467a.c(aVar.f173a);
        m467a.c(aVar.f175a);
        return m467a;
    }

    /* renamed from: a, reason: collision with other method in class */
    public synchronized el m468a() {
        el elVar;
        if (b()) {
            elVar = a(!av.d(this.f429a.f424a) ? MediaPlayer.MEDIA_PLAYER_OPTION_SET_FORCE_RENDER_MS_GAPS : 750);
        } else {
            elVar = null;
        }
        return elVar;
    }

    private el a(int i) {
        ArrayList arrayList = new ArrayList();
        el elVar = new el(this.f430a, arrayList);
        if (!av.d(this.f429a.f424a)) {
            elVar.a(i.f(this.f429a.f424a));
        }
        ij ijVar = new ij(i);
        ib a2 = new ih.a().a(ijVar);
        try {
            elVar.b(a2);
        } catch (hv unused) {
        }
        LinkedList<ay.a> m243a = this.f428a.m243a();
        while (m243a.size() > 0) {
            try {
                ek a3 = a(m243a.getLast());
                if (a3 != null) {
                    a3.b(a2);
                }
                if (ijVar.a() > i) {
                    break;
                }
                if (a3 != null) {
                    arrayList.add(a3);
                }
                m243a.removeLast();
            } catch (hv | NoSuchElementException unused2) {
            }
        }
        return elVar;
    }

    public static eo a() {
        eo eoVar;
        ep epVar = a.f12183a;
        synchronized (epVar) {
            eoVar = epVar.f429a;
        }
        return eoVar;
    }

    /* renamed from: a, reason: collision with other method in class */
    public static ep m465a() {
        return a.f12183a;
    }

    /* renamed from: a, reason: collision with other method in class */
    private void m466a() {
        if (!this.f431a || System.currentTimeMillis() - this.f427a <= this.f12181a) {
            return;
        }
        this.f431a = false;
        this.f427a = 0L;
    }

    /* renamed from: a, reason: collision with other method in class */
    public void m469a(int i) {
        if (i > 0) {
            int i2 = i * 1000;
            if (i2 > 604800000) {
                i2 = 604800000;
            }
            if (this.f12181a == i2 && this.f431a) {
                return;
            }
            this.f431a = true;
            this.f427a = System.currentTimeMillis();
            this.f12181a = i2;
            com.xiaomi.channel.commonutils.logger.b.c("enable dot duration = " + i2 + " start = " + this.f427a);
        }
    }

    public synchronized void a(ek ekVar) {
        this.f428a.a(ekVar);
    }

    public synchronized void a(XMPushService xMPushService) {
        this.f429a = new eo(xMPushService);
        this.f430a = "";
        com.xiaomi.push.service.ax.a().a(new ax.a() { // from class: com.xiaomi.push.ep.1
            @Override // com.xiaomi.push.service.ax.a
            public void a(dq.b bVar) {
                if (bVar.m384e()) {
                    ep.m465a().m469a(bVar.e());
                }
            }
        });
    }

    /* renamed from: a, reason: collision with other method in class */
    public boolean m470a() {
        return this.f431a;
    }
}
