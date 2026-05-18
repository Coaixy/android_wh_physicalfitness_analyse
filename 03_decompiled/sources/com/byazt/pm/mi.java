package com.byazt.pm;

import com.byazt.id.lg;
import com.byazt.id.v;

@com.byazt.od.st(st = {0, 1, 688, 75})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public final class mi extends Thread {
    public volatile boolean ix;
    public final Thread l;
    public volatile Thread st;

    public mi(Thread thread) {
        this.l = thread;
    }

    @Override // java.lang.Thread
    public void interrupt() {
        if (this.st != null) {
            this.st.interrupt();
        }
    }

    @Override // java.lang.Thread
    public boolean isInterrupted() {
        if (this.st != null) {
            return this.st.isInterrupted();
        }
        return true;
    }

    @Override // java.lang.Thread
    public synchronized void start() {
        if (this.ix) {
            return;
        }
        this.ix = true;
        v.ix.m().execute(new com.byazt.mq.l(new lg(this.l.getName()) { // from class: com.byazt.pm.mi.1
            @Override // java.lang.Runnable
            public void run() {
                if (v.ix.ek()) {
                    mi.this.st();
                } else {
                    mi.this.ix();
                }
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ix() {
        Thread currentThread = Thread.currentThread();
        this.st = currentThread;
        currentThread.setPriority(this.l.getPriority());
        this.l.run();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void st() {
        Thread currentThread = Thread.currentThread();
        String name = currentThread.getName();
        try {
            ix l = v.ix.l();
            String name2 = this.l.getName();
            if (l != null) {
                name2 = l.st(name2);
            }
            currentThread.setName(name2);
            this.st = currentThread;
            currentThread.setPriority(this.l.getPriority());
            this.l.run();
            currentThread.setName(name);
        } catch (Throwable th) {
            currentThread.setName(name);
            throw th;
        }
    }
}
