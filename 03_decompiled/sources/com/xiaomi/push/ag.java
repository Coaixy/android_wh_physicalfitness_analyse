package com.xiaomi.push;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class ag {

    /* renamed from: a, reason: collision with root package name */
    private int f12038a;

    /* renamed from: a, reason: collision with other field name */
    private Handler f130a;

    /* renamed from: a, reason: collision with other field name */
    private a f131a;

    /* renamed from: a, reason: collision with other field name */
    private volatile b f132a;

    /* renamed from: a, reason: collision with other field name */
    private volatile boolean f133a;
    private final boolean b;

    public class a extends Thread {

        /* renamed from: a, reason: collision with other field name */
        private final LinkedBlockingQueue<b> f135a;

        public a() {
            super("PackageProcessor");
            this.f135a = new LinkedBlockingQueue<>();
        }

        private void a(int i, b bVar) {
            try {
                ag.this.f130a.sendMessage(ag.this.f130a.obtainMessage(i, bVar));
            } catch (Exception e) {
                com.xiaomi.channel.commonutils.logger.b.a(e);
            }
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            long j = ag.this.f12038a > 0 ? ag.this.f12038a : Long.MAX_VALUE;
            while (!ag.this.f133a) {
                try {
                    b poll = this.f135a.poll(j, TimeUnit.SECONDS);
                    ag.this.f132a = poll;
                    if (poll != null) {
                        a(0, poll);
                        poll.b();
                        a(1, poll);
                    } else if (ag.this.f12038a > 0) {
                        ag.this.a();
                    }
                } catch (InterruptedException e) {
                    com.xiaomi.channel.commonutils.logger.b.a(e);
                }
            }
        }

        public void a(b bVar) {
            try {
                this.f135a.add(bVar);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public static abstract class b {
        public void a() {
        }

        public abstract void b();

        /* renamed from: c */
        public void mo348c() {
        }
    }

    public ag() {
        this(false);
    }

    public ag(boolean z) {
        this(z, 0);
    }

    public ag(boolean z, int i) {
        this.f130a = null;
        this.f133a = false;
        this.f12038a = 0;
        this.f130a = new Handler(Looper.getMainLooper()) { // from class: com.xiaomi.push.ag.1
            @Override // android.os.Handler
            public void handleMessage(Message message) {
                b bVar = (b) message.obj;
                int i2 = message.what;
                if (i2 == 0) {
                    bVar.a();
                } else if (i2 == 1) {
                    bVar.mo348c();
                }
                super.handleMessage(message);
            }
        };
        this.b = z;
        this.f12038a = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void a() {
        this.f131a = null;
        this.f133a = true;
    }

    public synchronized void a(b bVar) {
        try {
            if (this.f131a == null) {
                a aVar = new a();
                this.f131a = aVar;
                aVar.setDaemon(this.b);
                this.f133a = false;
                this.f131a.start();
            }
            this.f131a.a(bVar);
        } catch (Throwable th) {
            throw th;
        }
    }

    public void a(final b bVar, long j) {
        this.f130a.postDelayed(new Runnable() { // from class: com.xiaomi.push.ag.2
            @Override // java.lang.Runnable
            public void run() {
                ag.this.a(bVar);
            }
        }, j);
    }
}
