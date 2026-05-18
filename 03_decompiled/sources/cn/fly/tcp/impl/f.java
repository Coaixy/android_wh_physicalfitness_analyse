package cn.fly.tcp.impl;

import java.net.Socket;
import java.net.SocketAddress;
import java.util.concurrent.atomic.AtomicLong;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public class f {

    /* renamed from: a, reason: collision with root package name */
    a f1332a;
    final d b;
    final AtomicLong c = new AtomicLong();

    public f(d dVar) {
        this.b = dVar;
    }

    public void a() {
        a aVar = this.f1332a;
        if (aVar != null) {
            aVar.a(false);
        }
    }

    public boolean b() {
        a aVar = this.f1332a;
        return aVar != null && aVar.d.get();
    }

    public void a(SocketAddress socketAddress, boolean z, boolean z2, int i) throws Throwable {
        a aVar = this.f1332a;
        if (aVar != null) {
            if (!socketAddress.equals(aVar.c)) {
                this.f1332a.a(false);
            } else if (b()) {
                return;
            }
        }
        Socket socket = new Socket();
        socket.setKeepAlive(z);
        socket.setTcpNoDelay(z2);
        socket.connect(socketAddress, i);
        a aVar2 = new a(socket, this.b);
        this.f1332a = aVar2;
        aVar2.c = socketAddress;
    }

    public c a(e eVar) {
        if (eVar.c == 0) {
            eVar.c = this.c.incrementAndGet();
        }
        return this.f1332a.a(eVar);
    }
}
