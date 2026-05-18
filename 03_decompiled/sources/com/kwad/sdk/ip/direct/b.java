package com.kwad.sdk.ip.direct;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import com.kwad.sdk.utils.by;
import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.nio.channels.SelectionKey;
import java.nio.channels.Selector;
import java.nio.channels.SocketChannel;
import java.util.Iterator;
import java.util.LinkedList;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class b {
    private static Handler bfY = new Handler(Looper.getMainLooper());
    static int bgi = 80;
    static int port = 80;

    public static class a extends Thread {
        LinkedList bgk = new LinkedList();
        volatile boolean bgl = false;
        Selector bgj = Selector.open();

        public a() {
            setName("Connector");
        }

        private void Rm() {
            synchronized (this.bgk) {
                while (this.bgk.size() > 0) {
                    try {
                        C0804b c0804b = (C0804b) this.bgk.removeFirst();
                        try {
                            c0804b.bgp.register(this.bgj, 8, c0804b);
                        } catch (Throwable th) {
                            c0804b.bgp.close();
                            c0804b.bgq = th;
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
        }

        private void Rn() {
            Iterator<SelectionKey> it = this.bgj.selectedKeys().iterator();
            while (it.hasNext()) {
                SelectionKey next = it.next();
                it.remove();
                C0804b c0804b = (C0804b) next.attachment();
                SocketChannel socketChannel = (SocketChannel) next.channel();
                try {
                    if (socketChannel.finishConnect()) {
                        next.cancel();
                        c0804b.bgu = SystemClock.elapsedRealtime();
                        socketChannel.close();
                    }
                } catch (Throwable th) {
                    by.c(socketChannel);
                    c0804b.bgq = th;
                }
            }
        }

        public final void a(C0804b c0804b) {
            final SocketChannel socketChannel;
            try {
                socketChannel = SocketChannel.open();
            } catch (Throwable th) {
                th = th;
                socketChannel = null;
            }
            try {
                socketChannel.configureBlocking(false);
                boolean connect = socketChannel.connect(c0804b.bgo);
                c0804b.bgp = socketChannel;
                long elapsedRealtime = SystemClock.elapsedRealtime();
                c0804b.bgt = elapsedRealtime;
                if (connect) {
                    c0804b.bgu = elapsedRealtime;
                    by.c(socketChannel);
                } else {
                    synchronized (this.bgk) {
                        this.bgk.add(c0804b);
                    }
                    Selector selector = this.bgj;
                    if (selector != null) {
                        try {
                            selector.wakeup();
                        } catch (Throwable unused) {
                        }
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                try {
                    by.c(socketChannel);
                    c0804b.bgq = th;
                    try {
                        b.bfY.postDelayed(new Runnable() { // from class: com.kwad.sdk.ip.direct.b.a.1
                            @Override // java.lang.Runnable
                            public final void run() {
                                by.c(socketChannel);
                            }
                        }, c0804b.bgs);
                    } catch (Throwable unused2) {
                    }
                } finally {
                    try {
                        b.bfY.postDelayed(new Runnable() { // from class: com.kwad.sdk.ip.direct.b.a.1
                            @Override // java.lang.Runnable
                            public final void run() {
                                by.c(socketChannel);
                            }
                        }, c0804b.bgs);
                    } catch (Throwable unused3) {
                    }
                }
            }
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public final void run() {
            while (true) {
                try {
                    if (this.bgj.select() > 0) {
                        Rn();
                    }
                    Rm();
                } catch (Throwable th) {
                    th.printStackTrace();
                }
                if (this.bgl) {
                    Selector selector = this.bgj;
                    if (selector != null) {
                        try {
                            selector.close();
                            return;
                        } catch (IOException unused) {
                            return;
                        }
                    }
                    return;
                }
                continue;
            }
        }

        public final void shutdown() {
            this.bgl = true;
            Selector selector = this.bgj;
            if (selector != null) {
                try {
                    selector.wakeup();
                } catch (Throwable unused) {
                }
            }
        }
    }

    /* renamed from: com.kwad.sdk.ip.direct.b$b, reason: collision with other inner class name */
    public static class C0804b {
        InetSocketAddress bgo;
        SocketChannel bgp;
        Throwable bgq;
        private float bgr;
        long bgs;
        long bgt;
        long bgu = 0;
        boolean bgv = false;
        private boolean success;

        public C0804b(String str) {
            try {
                this.bgo = new InetSocketAddress(InetAddress.getByName(str), b.port);
            } catch (Throwable th) {
                this.bgq = th;
            }
        }

        public final void Ro() {
            String str;
            if (this.bgu != 0) {
                str = Long.toString(this.bgu - this.bgt) + "ms";
                this.bgr = this.bgu - this.bgt;
                this.success = true;
            } else {
                Throwable th = this.bgq;
                if (th != null) {
                    str = th.toString();
                    this.success = false;
                } else {
                    this.success = false;
                    str = "Timed out";
                }
            }
            com.kwad.sdk.core.d.c.d("IpDirect_Ping", this.bgo + " : " + str);
            this.bgv = true;
        }
    }

    public static c f(String str, long j) {
        a aVar;
        long j2 = j / 5;
        com.kwad.sdk.core.d.c.d("IpDirect_Ping", "ping:" + str);
        c cVar = new c(str);
        try {
            aVar = new a();
        } catch (Throwable th) {
            th.printStackTrace();
            aVar = null;
        }
        if (aVar == null) {
            return cVar;
        }
        try {
            aVar.start();
            LinkedList linkedList = new LinkedList();
            for (int i = 0; i < cVar.Rp(); i++) {
                C0804b c0804b = new C0804b(str);
                c0804b.bgs = j + j2;
                linkedList.add(c0804b);
                try {
                    aVar.a(c0804b);
                } catch (Throwable th2) {
                    th2.printStackTrace();
                }
            }
            try {
                Thread.sleep(j + j2);
                try {
                    aVar.shutdown();
                    aVar.join();
                    Iterator it = linkedList.iterator();
                    boolean z = true;
                    float f = 0.0f;
                    while (it.hasNext()) {
                        C0804b c0804b2 = (C0804b) it.next();
                        c0804b2.Ro();
                        z &= c0804b2.success;
                        cVar.ca(z);
                        f += c0804b2.bgr;
                    }
                    com.kwad.sdk.core.d.c.d("IpDirect_Ping", "sum:" + f + "*size:" + linkedList.size());
                    cVar.q(f / ((float) linkedList.size()));
                    return cVar;
                } catch (Throwable th3) {
                    th3.printStackTrace();
                    return cVar;
                }
            } catch (Throwable th4) {
                th4.printStackTrace();
                return cVar;
            }
        } catch (Throwable th5) {
            th5.printStackTrace();
            return cVar;
        }
    }
}
