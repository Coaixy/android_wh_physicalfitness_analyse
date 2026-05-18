package com.tianmu.d.a;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.io.File;
import java.net.Socket;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
final class g {

    /* renamed from: a, reason: collision with root package name */
    private final AtomicInteger f10829a = new AtomicInteger(0);
    private final String b;
    private volatile e c;
    private final List<b> d;
    private final b e;
    private final c f;

    public static final class a extends Handler implements b {

        /* renamed from: a, reason: collision with root package name */
        private final String f10830a;
        private final List<b> b;

        public a(String str, List<b> list) {
            super(Looper.getMainLooper());
            this.f10830a = str;
            this.b = list;
        }

        @Override // com.tianmu.d.a.b
        public void a(File file, String str, int i) {
            Message obtainMessage = obtainMessage();
            obtainMessage.arg1 = i;
            obtainMessage.obj = file;
            sendMessage(obtainMessage);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            Iterator<b> it = this.b.iterator();
            while (it.hasNext()) {
                it.next().a((File) message.obj, this.f10830a, message.arg1);
            }
        }
    }

    public g(String str, c cVar) {
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        this.d = copyOnWriteArrayList;
        this.b = (String) l.a(str);
        this.f = (c) l.a(cVar);
        this.e = new a(str, copyOnWriteArrayList);
    }

    private void b() {
        synchronized (this) {
            if (this.f10829a.decrementAndGet() <= 0) {
                this.c.a();
                this.c = null;
            }
        }
    }

    private e c() {
        String str = this.b;
        c cVar = this.f;
        e eVar = new e(new h(str, cVar.d, cVar.e), new com.tianmu.d.a.s.b(this.f.a(this.b), this.f.c));
        eVar.a(this.e);
        return eVar;
    }

    private void d() {
        synchronized (this) {
            try {
                this.c = this.c == null ? c() : this.c;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public int a() {
        return this.f10829a.get();
    }

    public void a(b bVar) {
        this.d.add(bVar);
    }

    public void b(b bVar) {
        this.d.remove(bVar);
    }

    public void a(d dVar, Socket socket) {
        d();
        try {
            this.f10829a.incrementAndGet();
            this.c.a(dVar, socket);
        } finally {
            b();
        }
    }
}
