package com.kwad.sdk.core.videocache;

import android.content.Context;
import android.net.Uri;
import com.kwad.sdk.core.network.a.a;
import com.kwad.sdk.core.threads.GlobalThreadPools;
import com.kwad.sdk.export.proxy.AdHttpResponseListener;
import com.kwad.sdk.utils.az;
import java.io.File;
import java.io.IOException;
import java.net.InetAddress;
import java.net.ServerSocket;
import java.net.Socket;
import java.net.SocketException;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class f {
    private final Object aZa;
    private final ExecutorService aZb;
    private final Map<String, g> aZc;
    private final ServerSocket aZd;
    private final Thread aZe;
    private final com.kwad.sdk.core.videocache.c aZf;
    private final int port;

    public static final class a {
        private File aYM;
        private com.kwad.sdk.core.videocache.d.c aYP;
        private int aYR;
        private Context context;
        private int aYS = 0;
        private com.kwad.sdk.core.videocache.a.a aYO = new com.kwad.sdk.core.videocache.a.g(536870912);
        private com.kwad.sdk.core.videocache.a.c aYN = new com.kwad.sdk.core.videocache.a.f();
        private com.kwad.sdk.core.videocache.b.b aYQ = new com.kwad.sdk.core.videocache.b.a();

        public a(Context context) {
            this.context = context;
            this.aYM = o.ck(context);
        }

        private com.kwad.sdk.core.videocache.c OP() {
            return new com.kwad.sdk.core.videocache.c(this.aYM, this.aYN, this.aYO, this.aYP, this.aYQ, this.aYR, this.aYS);
        }

        public final f OO() {
            this.aYP = com.kwad.sdk.core.videocache.d.d.k(this.context, this.aYS);
            return new f(OP(), (byte) 0);
        }

        public final a aL(long j) {
            this.aYO = new com.kwad.sdk.core.videocache.a.g(536870912L);
            return this;
        }

        public final a eD(int i) {
            this.aYR = i;
            return this;
        }

        public final a eE(int i) {
            this.aYS = i;
            return this;
        }
    }

    public final class b implements Runnable {
        private final Socket aZg;

        public b(Socket socket) {
            this.aZg = socket;
        }

        @Override // java.lang.Runnable
        public final void run() {
            com.kwad.sdk.core.d.c.d("HttpProxyCacheServer", "schedule SocketProcessorRunnable run");
            f.this.a(this.aZg);
        }
    }

    public final class c implements Runnable {
        private final CountDownLatch aZi;

        public c(CountDownLatch countDownLatch) {
            this.aZi = countDownLatch;
        }

        @Override // java.lang.Runnable
        public final void run() {
            try {
                this.aZi.countDown();
                f.this.OM();
            } catch (Throwable th) {
                com.kwad.sdk.core.d.c.printStackTrace(th);
            }
        }
    }

    public /* synthetic */ f(com.kwad.sdk.core.videocache.c cVar, byte b2) {
        this(cVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void OM() {
        while (!Thread.currentThread().isInterrupted()) {
            try {
                Socket accept = this.aZd.accept();
                com.kwad.sdk.core.d.c.d("HttpProxyCacheServer", "Accept new socket " + accept);
                this.aZb.submit(new b(accept));
            } catch (IOException e) {
                onError(new ProxyCacheException("Error during waiting connection", e));
                return;
            }
        }
    }

    private int ON() {
        int i;
        synchronized (this.aZa) {
            try {
                Iterator<g> it = this.aZc.values().iterator();
                i = 0;
                while (it.hasNext()) {
                    i += it.next().ON();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return i;
    }

    private File ac(String str) {
        com.kwad.sdk.core.videocache.c cVar = this.aZf;
        return new File(cVar.aYM, cVar.aYN.generate(str));
    }

    private void b(Socket socket) {
        c(socket);
        d(socket);
        e(socket);
    }

    private void c(Socket socket) {
        try {
            if (socket.isInputShutdown()) {
                return;
            }
            socket.shutdownInput();
        } catch (SocketException unused) {
            com.kwad.sdk.core.d.c.d("HttpProxyCacheServer", "Releasing input stream… Socket is closed by client.");
        } catch (IOException e) {
            onError(new ProxyCacheException("Error closing socket input stream", e));
        }
    }

    private static void d(Socket socket) {
        try {
            if (socket.isOutputShutdown()) {
                return;
            }
            socket.shutdownOutput();
        } catch (IOException unused) {
            com.kwad.sdk.core.d.c.w("HttpProxyCacheServer", "Failed to close socket on proxy side: {}. It seems client have already closed connection.");
        }
    }

    private void e(Socket socket) {
        try {
            if (socket.isClosed()) {
                return;
            }
            socket.close();
        } catch (IOException e) {
            onError(new ProxyCacheException("Error closing socket", e));
        }
    }

    private File fA(String str) {
        return new File(this.aZf.aYM, this.aZf.aYN.generate(str) + ".download");
    }

    private g fB(String str) {
        g gVar;
        synchronized (this.aZa) {
            try {
                gVar = this.aZc.get(str);
                if (gVar == null) {
                    gVar = new g(str, this.aZf);
                    this.aZc.put(str, gVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return gVar;
    }

    private String fz(String str) {
        return String.format(Locale.US, "http://%s:%d/%s", "127.0.0.1", Integer.valueOf(this.port), l.encode(str));
    }

    private String g(String str, boolean z) {
        if (!ac(str).exists()) {
            return fz(str);
        }
        File ac = ac(str);
        r(ac);
        return Uri.fromFile(ac).toString();
    }

    private static void onError(Throwable th) {
        com.kwad.sdk.core.d.c.printStackTraceOnly(th);
    }

    private void r(File file) {
        try {
            this.aZf.aYO.s(file);
        } catch (IOException unused) {
            com.kwad.sdk.core.d.c.e("HttpProxyCacheServer", "Error touching file " + file);
        }
    }

    public final String fv(String str) {
        return str == null ? "" : g(str, true);
    }

    public final boolean fw(String str) {
        az.aB(str, "Url can't be null!");
        return ac(str).exists();
    }

    public final boolean fx(String str) {
        az.aB(str, "Url can't be null!");
        return fA(str).exists() || ac(str).exists();
    }

    public final boolean fy(String str) {
        g gVar = this.aZc.get(str);
        if (gVar == null) {
            return false;
        }
        gVar.shutdown();
        this.aZc.remove(str);
        return true;
    }

    private f(com.kwad.sdk.core.videocache.c cVar) {
        this.aZa = new Object();
        this.aZb = GlobalThreadPools.NW();
        this.aZc = new ConcurrentHashMap();
        this.aZf = (com.kwad.sdk.core.videocache.c) az.checkNotNull(cVar);
        try {
            ServerSocket serverSocket = new ServerSocket(0, 8, InetAddress.getByName("127.0.0.1"));
            this.aZd = serverSocket;
            int localPort = serverSocket.getLocalPort();
            this.port = localPort;
            i.install("127.0.0.1", localPort);
            CountDownLatch countDownLatch = new CountDownLatch(1);
            Thread thread = new Thread(new c(countDownLatch));
            this.aZe = thread;
            thread.start();
            countDownLatch.await();
        } catch (IOException | InterruptedException e) {
            this.aZb.shutdown();
            throw new IllegalStateException("Error starting local proxy server", e);
        }
    }

    public final boolean a(String str, long j, a.C0792a c0792a, AdHttpResponseListener adHttpResponseListener) {
        com.kwad.sdk.core.d.c.d("HttpProxyCacheServer", "preloadSync preloadUrl " + str);
        if (fw(str)) {
            return true;
        }
        return com.kwad.sdk.core.network.a.a.a(fz(str), null, c0792a, j, false, adHttpResponseListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v3, types: [int] */
    /* JADX WARN: Type inference failed for: r5v0, types: [com.kwad.sdk.core.videocache.f] */
    /* JADX WARN: Type inference failed for: r6v0, types: [java.net.Socket] */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v3, types: [java.net.Socket] */
    /* JADX WARN: Type inference failed for: r6v6, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r6v7, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v9 */
    public void a(Socket socket) {
        ?? r6;
        ?? r0 = "Opened connections: ";
        try {
            try {
                d b2 = d.b(socket.getInputStream());
                com.kwad.sdk.core.d.c.d("HttpProxyCacheServer", "Request to cache proxy:" + b2);
                fB(l.decode(b2.uri)).a(b2, socket);
                b(socket);
                r6 = new StringBuilder("Opened connections: ");
            } catch (ProxyCacheException e) {
                e = e;
                onError(new ProxyCacheException("Error processing request", e));
                b(socket);
                r6 = new StringBuilder("Opened connections: ");
            } catch (SocketException e2) {
                com.kwad.sdk.core.d.c.d("HttpProxyCacheServer", "Closing socket… Socket is closed by client.");
                e2.printStackTrace();
                b(socket);
                r6 = new StringBuilder("Opened connections: ");
            } catch (IOException e3) {
                e = e3;
                onError(new ProxyCacheException("Error processing request", e));
                b(socket);
                r6 = new StringBuilder("Opened connections: ");
            }
            r0 = ON();
            r6.append(r0);
            socket = r6.toString();
            com.kwad.sdk.core.d.c.d("HttpProxyCacheServer", (String) socket);
        } catch (Throwable th) {
            b(socket);
            com.kwad.sdk.core.d.c.d("HttpProxyCacheServer", ((String) r0) + ON());
            throw th;
        }
    }
}
