package com.tianmu.c.p.y;

import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class b implements g {

    /* renamed from: a, reason: collision with root package name */
    private final String f10783a;
    private final BlockingQueue<c> b = new LinkedBlockingQueue();
    private final AtomicBoolean c = new AtomicBoolean(false);
    private final AtomicBoolean d = new AtomicBoolean(false);
    private Thread e;
    private h f;

    /* renamed from: com.tianmu.c.p.y.b$b, reason: collision with other inner class name */
    public class RunnableC1100b implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final b f10784a;

        private RunnableC1100b(b bVar) {
            this.f10784a = bVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            while (this.f10784a.c.get()) {
                try {
                } catch (Exception e) {
                    System.err.println("Error in async task processor for key " + this.f10784a.f10783a + ": " + e.getMessage());
                    this.f10784a.d.set(false);
                }
                if (this.f10784a.d.get()) {
                    synchronized (this.f10784a.b) {
                        try {
                            this.f10784a.b.wait(100L);
                        } catch (InterruptedException unused) {
                            Thread.currentThread().interrupt();
                        } finally {
                        }
                    }
                } else {
                    c cVar = (c) this.f10784a.b.poll();
                    if (cVar == null) {
                        synchronized (this.f10784a.b) {
                            try {
                                this.f10784a.b.wait(1000L);
                            } catch (InterruptedException unused2) {
                                Thread.currentThread().interrupt();
                            } finally {
                            }
                        }
                    } else {
                        this.f10784a.d.set(true);
                        cVar.a(this.f10784a);
                    }
                }
            }
            this.f10784a.c.set(false);
        }
    }

    public b(String str, h hVar) {
        this.f10783a = str;
        this.f = hVar;
    }

    public int a() {
        return this.b.size();
    }

    private void d() {
        if (this.c.compareAndSet(false, true)) {
            Thread thread = new Thread(new RunnableC1100b(), "AsyncTaskQueue-" + this.f10783a);
            this.e = thread;
            thread.setDaemon(true);
            this.e.start();
        }
    }

    public boolean b() {
        return this.d.get();
    }

    public void c() {
        this.c.set(false);
        Thread thread = this.e;
        if (thread != null) {
            thread.interrupt();
            this.e = null;
        }
        this.b.clear();
    }

    public void a(c cVar) {
        if (cVar == null) {
            throw new IllegalArgumentException("Task cannot be null");
        }
        try {
            this.b.put(cVar);
            d();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new RuntimeException("Interrupted while adding task", e);
        }
    }

    @Override // com.tianmu.c.p.y.g
    public void a(String str, String str2, boolean z, Object obj, Throwable th) {
        this.d.set(false);
        h hVar = this.f;
        if (hVar != null) {
            hVar.a(str, str2, z, obj, th);
        }
        synchronized (this.b) {
            this.b.notifyAll();
        }
    }
}
