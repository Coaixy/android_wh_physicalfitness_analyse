package cn.fly.tcp.impl;

import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.net.SocketAddress;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    final Socket f1318a;
    public final d b;
    public SocketAddress c;
    public final AtomicBoolean d;
    final Map<c, Long> e;

    /* renamed from: cn.fly.tcp.impl.a$a, reason: collision with other inner class name */
    public class C0024a extends Thread {
        public C0024a(String str) {
            super(str);
            setDaemon(true);
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            a.this.a();
        }
    }

    public a(Socket socket, d dVar) {
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        this.d = atomicBoolean;
        this.e = new WeakHashMap();
        this.f1318a = socket;
        this.b = dVar;
        atomicBoolean.getAndSet(true);
        dVar.a(this);
        new C0024a("mlp-worker").start();
    }

    public c a(e eVar) {
        c cVar = new c();
        synchronized (this.e) {
            this.e.put(cVar, Long.valueOf(eVar.c));
        }
        try {
            OutputStream outputStream = this.f1318a.getOutputStream();
            outputStream.write(eVar.a());
            outputStream.flush();
            return cVar;
        } catch (Throwable th) {
            this.b.a(this, th);
            return null;
        }
    }

    public void a() {
        try {
            InputStream inputStream = this.f1318a.getInputStream();
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byte[] bArr = new byte[8096];
            while (true) {
                int read = inputStream.read(bArr);
                if (-1 == read) {
                    return;
                }
                byteArrayOutputStream.write(bArr, 0, read);
                if (read < 8096) {
                    byteArrayOutputStream.flush();
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    ByteBuffer wrap = ByteBuffer.wrap(byteArray);
                    int i = 0;
                    while (wrap.hasRemaining() && wrap.get() != 1) {
                        i++;
                    }
                    List<e> a2 = e.a((ByteBuffer) ((Buffer) new Object[]{wrap}[0]).position(i));
                    Iterator<e> it = a2.iterator();
                    while (it.hasNext()) {
                        i += it.next().b();
                    }
                    a(a2);
                    byteArrayOutputStream.reset();
                    if (byteArray.length - i > 0) {
                        byteArrayOutputStream.write(byteArray, i, byteArray.length - i);
                    }
                }
            }
        } catch (Throwable th) {
            this.b.a(this, th);
            a(true);
        }
    }

    public void a(List<e> list) {
        for (e eVar : list) {
            if (this.b != null && eVar.b >= 9001) {
                cn.fly.tcp.a.c.a().b("rcv type: pu5h");
                this.b.a(this, eVar);
            }
            if (eVar.b < 9001) {
                cn.fly.tcp.a.c.a().b("rcv type: non-pu5h");
                Iterator<Map.Entry<c, Long>> it = this.e.entrySet().iterator();
                while (true) {
                    if (it.hasNext()) {
                        Map.Entry<c, Long> next = it.next();
                        if (next.getValue().equals(Long.valueOf(eVar.c))) {
                            next.getKey().a(eVar);
                            break;
                        }
                    }
                }
            }
        }
    }

    public void a(boolean z) {
        if (this.d.getAndSet(false)) {
            try {
                this.f1318a.close();
                this.b.a(this, z);
            } catch (Throwable unused) {
            }
            this.d.getAndSet(false);
            this.e.clear();
        }
    }
}
