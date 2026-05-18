package com.kwad.framework.filedownloader.b;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import com.kwad.framework.filedownloader.b.a;
import com.kwad.framework.filedownloader.f.f;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.LockSupport;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class c implements a {
    private volatile Thread azY;
    private Handler handler;
    private volatile List<Integer> azW = new CopyOnWriteArrayList();
    private AtomicInteger azX = new AtomicInteger();
    private final b azT = new b();
    private final d azU = new d();
    private final long azV = com.kwad.framework.filedownloader.f.e.Dy().aCO;

    public c() {
        HandlerThread handlerThread = new HandlerThread(f.cn("RemitHandoverToDB"), 10);
        handlerThread.start();
        this.handler = new Handler(handlerThread.getLooper(), new Handler.Callback() { // from class: com.kwad.framework.filedownloader.b.c.1
            @Override // android.os.Handler.Callback
            public final boolean handleMessage(Message message) {
                int i = message.what;
                if (i == 0) {
                    if (c.this.azY != null) {
                        LockSupport.unpark(c.this.azY);
                        c.a(c.this, (Thread) null);
                    }
                    return false;
                }
                try {
                    c.this.azX.set(i);
                    c.this.cx(i);
                    c.this.azW.add(Integer.valueOf(i));
                    return false;
                } finally {
                    c.this.azX.set(0);
                    if (c.this.azY != null) {
                        LockSupport.unpark(c.this.azY);
                        c.a(c.this, (Thread) null);
                    }
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void cx(int i) {
        this.azU.b(this.azT.cs(i));
        List<com.kwad.framework.filedownloader.d.a> ct = this.azT.ct(i);
        this.azU.cu(i);
        Iterator<com.kwad.framework.filedownloader.d.a> it = ct.iterator();
        while (it.hasNext()) {
            this.azU.a(it.next());
        }
    }

    private boolean cy(int i) {
        return !this.azW.contains(Integer.valueOf(i));
    }

    private void cz(int i) {
        this.handler.removeMessages(i);
        if (this.azX.get() != i) {
            cx(i);
            return;
        }
        this.azY = Thread.currentThread();
        this.handler.sendEmptyMessage(0);
        LockSupport.park();
    }

    @Override // com.kwad.framework.filedownloader.b.a
    public final a.InterfaceC0759a BQ() {
        d dVar = this.azU;
        b bVar = this.azT;
        return dVar.a(bVar.azQ, bVar.azR);
    }

    @Override // com.kwad.framework.filedownloader.b.a
    public final void clear() {
        this.azT.clear();
        this.azU.clear();
    }

    @Override // com.kwad.framework.filedownloader.b.a
    public final void cr(int i) {
        this.handler.sendEmptyMessageDelayed(i, this.azV);
    }

    @Override // com.kwad.framework.filedownloader.b.a
    public final com.kwad.framework.filedownloader.d.c cs(int i) {
        return this.azT.cs(i);
    }

    @Override // com.kwad.framework.filedownloader.b.a
    public final List<com.kwad.framework.filedownloader.d.a> ct(int i) {
        return this.azT.ct(i);
    }

    @Override // com.kwad.framework.filedownloader.b.a
    public final void cu(int i) {
        this.azT.cu(i);
        if (cy(i)) {
            return;
        }
        this.azU.cu(i);
    }

    @Override // com.kwad.framework.filedownloader.b.a
    public final boolean cv(int i) {
        this.azU.cv(i);
        return this.azT.cv(i);
    }

    @Override // com.kwad.framework.filedownloader.b.a
    public final void cw(int i) {
        this.azT.cw(i);
        if (cy(i)) {
            return;
        }
        this.azU.cw(i);
    }

    @Override // com.kwad.framework.filedownloader.b.a
    public final void d(int i, long j) {
        this.azT.d(i, j);
        if (cy(i)) {
            cz(i);
        }
        this.azU.d(i, j);
        this.azW.remove(Integer.valueOf(i));
    }

    @Override // com.kwad.framework.filedownloader.b.a
    public final void w(int i, int i2) {
        this.azT.w(i, i2);
        if (cy(i)) {
            return;
        }
        this.azU.w(i, i2);
    }

    public static /* synthetic */ Thread a(c cVar, Thread thread) {
        cVar.azY = null;
        return null;
    }

    @Override // com.kwad.framework.filedownloader.b.a
    public final void b(int i, long j) {
        this.azT.b(i, j);
        if (cy(i)) {
            return;
        }
        this.azU.b(i, j);
    }

    @Override // com.kwad.framework.filedownloader.b.a
    public final void c(int i, long j) {
        this.azT.c(i, j);
        if (cy(i)) {
            this.handler.removeMessages(i);
            if (this.azX.get() == i) {
                this.azY = Thread.currentThread();
                this.handler.sendEmptyMessage(0);
                LockSupport.park();
            }
            this.azW.remove(Integer.valueOf(i));
        }
        this.azU.c(i, j);
        this.azW.remove(Integer.valueOf(i));
    }

    @Override // com.kwad.framework.filedownloader.b.a
    public final void a(com.kwad.framework.filedownloader.d.a aVar) {
        this.azT.a(aVar);
        if (cy(aVar.getId())) {
            return;
        }
        this.azU.a(aVar);
    }

    @Override // com.kwad.framework.filedownloader.b.a
    public final void b(com.kwad.framework.filedownloader.d.c cVar) {
        this.azT.b(cVar);
        if (cy(cVar.getId())) {
            return;
        }
        this.azU.b(cVar);
    }

    @Override // com.kwad.framework.filedownloader.b.a
    public final void a(int i, int i2, long j) {
        this.azT.a(i, i2, j);
        if (cy(i)) {
            return;
        }
        this.azU.a(i, i2, j);
    }

    @Override // com.kwad.framework.filedownloader.b.a
    public final void a(int i, String str, long j, long j2, int i2) {
        this.azT.a(i, str, j, j2, i2);
        if (cy(i)) {
            return;
        }
        this.azU.a(i, str, j, j2, i2);
    }

    @Override // com.kwad.framework.filedownloader.b.a
    public final void a(int i, long j, String str, String str2) {
        this.azT.a(i, j, str, str2);
        if (cy(i)) {
            return;
        }
        this.azU.a(i, j, str, str2);
    }

    @Override // com.kwad.framework.filedownloader.b.a
    public final void a(int i, Throwable th) {
        this.azT.a(i, th);
        if (cy(i)) {
            return;
        }
        this.azU.a(i, th);
    }

    @Override // com.kwad.framework.filedownloader.b.a
    public final void a(int i, Throwable th, long j) {
        this.azT.a(i, th, j);
        if (cy(i)) {
            cz(i);
        }
        this.azU.a(i, th, j);
        this.azW.remove(Integer.valueOf(i));
    }
}
