package com.byazt.yo;

import com.byazt.id.v;
import com.byazt.pm.mi;
import java.util.concurrent.TimeUnit;

@com.byazt.od.st(st = {0, 1, 440, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class l extends Thread {
    public mi proxy;

    public l() {
    }

    @Override // java.lang.Thread
    public void interrupt() {
        mi miVar = this.proxy;
        if (miVar != null) {
            miVar.interrupt();
        } else {
            super.interrupt();
        }
    }

    @Override // java.lang.Thread
    public boolean isInterrupted() {
        mi miVar = this.proxy;
        return miVar != null ? miVar.isInterrupted() : super.isInterrupted();
    }

    public boolean isProxyEnable() {
        return v.ix.ix(1);
    }

    @Override // java.lang.Thread
    public synchronized void start() {
        try {
            try {
                if (!isProxyEnable()) {
                    super.start();
                    return;
                }
                if (this.proxy == null) {
                    this.proxy = new mi(this);
                }
                this.proxy.start();
            } catch (InternalError unused) {
            } catch (OutOfMemoryError unused2) {
                com.byazt.id.k.st.st("PThread");
                v vVar = v.ix;
                vVar.sl().schedule(new Runnable() { // from class: com.byazt.yo.l.1
                    @Override // java.lang.Runnable
                    public void run() {
                        l.super.start();
                    }
                }, vVar.k(), TimeUnit.MILLISECONDS);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public l(Runnable runnable) {
        super(runnable);
    }

    public l(String str) {
        super(str);
    }

    public l(ThreadGroup threadGroup, Runnable runnable) {
        super(threadGroup, runnable);
    }

    public l(ThreadGroup threadGroup, String str) {
        super(threadGroup, str);
    }

    public l(Runnable runnable, String str) {
        super(runnable, str);
    }

    public l(ThreadGroup threadGroup, Runnable runnable, String str) {
        super(threadGroup, runnable, str);
    }

    public l(ThreadGroup threadGroup, Runnable runnable, String str, long j) {
        super(threadGroup, runnable, str, j);
    }
}
