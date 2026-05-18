package com.kwad.sdk.core.videocache;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.kwad.sdk.utils.az;
import java.io.File;
import java.net.Socket;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
final class g {
    private final c aZf;
    private final AtomicInteger aZj = new AtomicInteger(0);
    private volatile e aZk;
    private final List<b> aZl;
    private final b aZm;
    private final String url;

    public static final class a extends Handler implements b {
        private final List<b> aZl;
        private final String url;

        public a(String str, List<b> list) {
            super(Looper.getMainLooper());
            this.url = str;
            this.aZl = list;
        }

        @Override // com.kwad.sdk.core.videocache.b
        public final void a(File file, int i) {
            Message obtainMessage = obtainMessage();
            obtainMessage.arg1 = i;
            obtainMessage.obj = file;
            sendMessage(obtainMessage);
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            Iterator<b> it = this.aZl.iterator();
            while (it.hasNext()) {
                it.next().a((File) message.obj, message.arg1);
            }
        }
    }

    public g(String str, c cVar) {
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        this.aZl = copyOnWriteArrayList;
        this.url = az.hX(str);
        this.aZf = (c) az.checkNotNull(cVar);
        this.aZm = new a(str, copyOnWriteArrayList);
    }

    private synchronized void OQ() {
        try {
            if (this.aZf.aYR == 1 && isOkHttpSupported()) {
                this.aZk = this.aZk == null ? OT() : this.aZk;
            } else {
                this.aZk = this.aZk == null ? OS() : this.aZk;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    private synchronized void OR() {
        if (this.aZj.decrementAndGet() <= 0) {
            this.aZk.shutdown();
            this.aZk = null;
        }
    }

    private e OS() {
        String str = this.url;
        c cVar = this.aZf;
        e eVar = new e(new h(str, cVar.aYP, cVar.aYQ), new com.kwad.sdk.core.videocache.a.b(this.aZf.fs(this.url), this.aZf.aYO));
        eVar.a(this.aZm);
        return eVar;
    }

    private e OT() {
        String str = this.url;
        c cVar = this.aZf;
        e eVar = new e(new j(str, cVar.aYP, cVar.aYQ), new com.kwad.sdk.core.videocache.a.b(this.aZf.fs(this.url), this.aZf.aYO));
        eVar.a(this.aZm);
        return eVar;
    }

    private static boolean isOkHttpSupported() {
        try {
            Class.forName("okhttp3.OkHttpClient");
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    public final int ON() {
        return this.aZj.get();
    }

    public final void a(d dVar, Socket socket) {
        OQ();
        try {
            this.aZj.incrementAndGet();
            this.aZk.a(dVar, socket);
        } finally {
            OR();
        }
    }

    public final void shutdown() {
        this.aZl.clear();
        e eVar = this.aZk;
        if (eVar != null) {
            eVar.a((b) null);
            eVar.shutdown();
        }
        this.aZk = null;
        this.aZj.set(0);
    }
}
