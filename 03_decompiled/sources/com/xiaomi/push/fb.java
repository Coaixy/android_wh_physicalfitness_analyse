package com.xiaomi.push;

import android.content.Context;
import android.os.SystemClock;
import android.util.Pair;
import com.efs.sdk.base.core.util.NetworkUtil;
import com.xiaomi.push.service.XMPushService;
import com.xiaomi.push.service.am;
import java.io.Reader;
import java.io.Writer;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public abstract class fb {

    /* renamed from: a, reason: collision with root package name */
    private static final AtomicInteger f12199a = new AtomicInteger(0);

    /* renamed from: a, reason: collision with other field name */
    public static boolean f466a;

    /* renamed from: a, reason: collision with other field name */
    protected fc f469a;

    /* renamed from: a, reason: collision with other field name */
    protected XMPushService f471a;

    /* renamed from: a, reason: collision with other field name */
    protected int f467a = 0;

    /* renamed from: a, reason: collision with other field name */
    protected long f468a = -1;

    /* renamed from: b, reason: collision with other field name */
    protected volatile long f476b = 0;

    /* renamed from: c, reason: collision with other field name */
    protected volatile long f479c = 0;

    /* renamed from: a, reason: collision with other field name */
    private LinkedList<Pair<Integer, Long>> f474a = new LinkedList<>();

    /* renamed from: a, reason: collision with other field name */
    private final Collection<fe> f473a = new CopyOnWriteArrayList();

    /* renamed from: a, reason: collision with other field name */
    protected final Map<fg, a> f475a = new ConcurrentHashMap();

    /* renamed from: b, reason: collision with other field name */
    protected final Map<fg, a> f478b = new ConcurrentHashMap();

    /* renamed from: a, reason: collision with other field name */
    protected fk f470a = null;

    /* renamed from: a, reason: collision with other field name */
    protected String f472a = "";

    /* renamed from: b, reason: collision with other field name */
    protected String f477b = "";
    private int c = 2;
    protected final int b = f12199a.getAndIncrement();
    private long e = 0;
    protected long d = 0;

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        private fg f12200a;

        /* renamed from: a, reason: collision with other field name */
        private fl f480a;

        public a(fg fgVar, fl flVar) {
            this.f12200a = fgVar;
            this.f480a = flVar;
        }

        public void a(es esVar) {
            this.f12200a.a(esVar);
        }

        public void a(fp fpVar) {
            fl flVar = this.f480a;
            if (flVar == null || flVar.mo323a(fpVar)) {
                this.f12200a.a(fpVar);
            }
        }
    }

    static {
        f466a = false;
        try {
            f466a = Boolean.getBoolean("smack.debugEnabled");
        } catch (Exception unused) {
        }
        fh.m506a();
    }

    public fb(XMPushService xMPushService, fc fcVar) {
        this.f469a = fcVar;
        this.f471a = xMPushService;
        m500b();
    }

    public int a() {
        return this.f467a;
    }

    public abstract void a(fp fpVar);

    public abstract void a(am.b bVar);

    public abstract void a(String str, String str2);

    public abstract void a(es[] esVarArr);

    public int b() {
        return this.c;
    }

    public abstract void b(int i, Exception exc);

    public abstract void b(es esVar);

    public abstract void b(boolean z);

    public synchronized void c() {
        this.e = SystemClock.elapsedRealtime();
    }

    public void d() {
        synchronized (this.f474a) {
            this.f474a.clear();
        }
    }

    /* renamed from: a, reason: collision with other method in class */
    public long m495a() {
        return this.f479c;
    }

    /* renamed from: b, reason: collision with other method in class */
    public String m499b() {
        return this.f469a.b();
    }

    /* renamed from: c, reason: collision with other method in class */
    public boolean m502c() {
        return this.c == 1;
    }

    /* renamed from: a, reason: collision with other method in class */
    public fc m496a() {
        return this.f469a;
    }

    /* renamed from: b, reason: collision with other method in class */
    public void m500b() {
        String str;
        if (this.f469a.m504a() && this.f470a == null) {
            Class<?> cls = null;
            try {
                str = System.getProperty("smack.debuggerClass");
            } catch (Throwable unused) {
                str = null;
            }
            if (str != null) {
                try {
                    cls = Class.forName(str);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
            if (cls == null) {
                this.f470a = new fa(this);
                return;
            }
            try {
                this.f470a = (fk) cls.getConstructor(fb.class, Writer.class, Reader.class).newInstance(this);
            } catch (Exception e2) {
                throw new IllegalArgumentException("Can't initialize the configured debugger!", e2);
            }
        }
    }

    /* renamed from: a, reason: collision with other method in class */
    public String mo497a() {
        return this.f469a.c();
    }

    public void b(fe feVar) {
        this.f473a.remove(feVar);
    }

    private String a(int i) {
        return i == 1 ? com.huawei.openalliance.ad.constant.x.bs : i == 0 ? "connecting" : i == 2 ? NetworkUtil.NETWORK_CLASS_DISCONNECTED : "unknown";
    }

    public void b(fg fgVar) {
        this.f478b.remove(fgVar);
    }

    /* renamed from: a, reason: collision with other method in class */
    public Map<fg, a> m498a() {
        return this.f475a;
    }

    public void b(fg fgVar, fl flVar) {
        if (fgVar == null) {
            throw new NullPointerException("Packet listener is null.");
        }
        this.f478b.put(fgVar, new a(fgVar, flVar));
    }

    /* renamed from: a, reason: collision with other method in class */
    private void m494a(int i) {
        synchronized (this.f474a) {
            try {
                if (i == 1) {
                    this.f474a.clear();
                } else {
                    this.f474a.add(new Pair<>(Integer.valueOf(i), Long.valueOf(System.currentTimeMillis())));
                    if (this.f474a.size() > 6) {
                        this.f474a.remove(0);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: b, reason: collision with other method in class */
    public boolean m501b() {
        return this.c == 0;
    }

    public void a(int i, int i2, Exception exc) {
        int i3 = this.c;
        if (i != i3) {
            com.xiaomi.channel.commonutils.logger.b.m131a(String.format("update the connection status. %1$s -> %2$s : %3$s ", a(i3), a(i), com.xiaomi.push.service.an.a(i2)));
        }
        if (av.m234a((Context) this.f471a)) {
            m494a(i);
        }
        if (i == 1) {
            this.f471a.a(10);
            if (this.c != 0) {
                com.xiaomi.channel.commonutils.logger.b.m131a("try set connected while not connecting.");
            }
            this.c = i;
            Iterator<fe> it = this.f473a.iterator();
            while (it.hasNext()) {
                it.next().b(this);
            }
            return;
        }
        if (i == 0) {
            if (this.c != 2) {
                com.xiaomi.channel.commonutils.logger.b.m131a("try set connecting while not disconnected.");
            }
            this.c = i;
            Iterator<fe> it2 = this.f473a.iterator();
            while (it2.hasNext()) {
                it2.next().a(this);
            }
            return;
        }
        if (i == 2) {
            this.f471a.a(10);
            int i4 = this.c;
            if (i4 == 0) {
                Iterator<fe> it3 = this.f473a.iterator();
                while (it3.hasNext()) {
                    it3.next().a(this, exc == null ? new CancellationException("disconnect while connecting") : exc);
                }
            } else if (i4 == 1) {
                Iterator<fe> it4 = this.f473a.iterator();
                while (it4.hasNext()) {
                    it4.next().a(this, i2, exc);
                }
            }
            this.c = i;
        }
    }

    public void a(fe feVar) {
        if (feVar == null || this.f473a.contains(feVar)) {
            return;
        }
        this.f473a.add(feVar);
    }

    public void a(fg fgVar) {
        this.f475a.remove(fgVar);
    }

    public void a(fg fgVar, fl flVar) {
        if (fgVar == null) {
            throw new NullPointerException("Packet listener is null.");
        }
        this.f475a.put(fgVar, new a(fgVar, flVar));
    }

    public synchronized void a(String str) {
        if (this.c != 0) {
            com.xiaomi.channel.commonutils.logger.b.m131a("ignore setChallenge because connection was disconnected");
            return;
        }
        com.xiaomi.channel.commonutils.logger.b.m131a("setChallenge hash = " + bb.a(str).substring(0, 8));
        this.f472a = str;
        a(1, 0, null);
    }

    /* renamed from: a */
    public boolean mo490a() {
        return false;
    }

    public synchronized boolean a(long j) {
        return this.e >= j;
    }
}
