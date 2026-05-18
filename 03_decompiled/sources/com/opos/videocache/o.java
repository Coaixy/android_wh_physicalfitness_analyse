package com.opos.videocache;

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
final class o {

    /* renamed from: a, reason: collision with root package name */
    private final AtomicInteger f9771a = new AtomicInteger(0);
    private final String b;
    private volatile n c;
    private final List<b> d;
    private final b e;
    private final l f;

    public static final class a extends Handler implements b {

        /* renamed from: a, reason: collision with root package name */
        private final String f9772a;
        private final List<b> b;

        public a(String str, List<b> list) {
            super(Looper.getMainLooper());
            this.f9772a = str;
            this.b = list;
        }

        @Override // com.opos.videocache.b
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
                it.next().a((File) message.obj, this.f9772a, message.arg1);
            }
        }
    }

    public o(String str, l lVar) {
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        this.d = copyOnWriteArrayList;
        this.b = (String) f.a(str);
        this.f = (l) f.a(lVar);
        this.e = new a(str, copyOnWriteArrayList);
    }

    private synchronized void b() {
        try {
            this.c = this.c == null ? d() : this.c;
        } catch (Throwable th) {
            throw th;
        }
    }

    private synchronized void c() {
        if (this.f9771a.decrementAndGet() <= 0) {
            this.c.a();
            this.c = null;
        }
    }

    private n d() {
        String str = this.b;
        l lVar = this.f;
        n nVar = new n(new d(str, lVar.d, lVar.e), new com.opos.videocache.a.b(this.f.a(this.b), this.f.c));
        nVar.a(this.e);
        return nVar;
    }

    public int a() {
        return this.f9771a.get();
    }

    public void a(m mVar, Socket socket) {
        b();
        try {
            this.f9771a.incrementAndGet();
            this.c.a(mVar, socket);
        } finally {
            c();
        }
    }
}
