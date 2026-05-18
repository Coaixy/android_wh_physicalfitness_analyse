package com.byazt.vg;

import com.byazt.vg.st;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Iterator;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_RTC_ANSWER_RECV_TIME, 44})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class k extends com.byazt.lx.k {
    public ExecutorService st;
    public final Deque<st.C0296st> ix = new ArrayDeque();
    public final Deque<st.C0296st> l = new ArrayDeque();
    public final Deque<st> k = new ArrayDeque();
    public AtomicInteger eb = new AtomicInteger(64);

    public k() {
        if (this.st == null) {
            this.st = new com.byazt.yo.k(0, Integer.MAX_VALUE, 20L, TimeUnit.SECONDS, new SynchronousQueue(), new ThreadFactory() { // from class: com.byazt.vg.k.1
                @Override // java.util.concurrent.ThreadFactory
                public Thread newThread(Runnable runnable) {
                    com.byazt.yo.l lVar = new com.byazt.yo.l(runnable, "systemHttp Dispatcher");
                    lVar.setDaemon(false);
                    lVar.setPriority(10);
                    return lVar;
                }
            });
        }
    }

    private void l() {
        if (this.l.size() < st() && !this.ix.isEmpty()) {
            Iterator<st.C0296st> it = this.ix.iterator();
            while (it.hasNext()) {
                st.C0296st next = it.next();
                it.remove();
                this.l.add(next);
                if (next != null) {
                    next.st();
                }
                ix().submit(next);
                if (this.l.size() >= st()) {
                    return;
                }
            }
        }
    }

    @Override // com.byazt.lx.k
    public void ix(int i) {
    }

    @Override // com.byazt.lx.k
    public void st(int i) {
        this.eb.set(i);
    }

    @Override // com.byazt.lx.k
    public ExecutorService ix() {
        return this.st;
    }

    @Override // com.byazt.lx.k
    public int st() {
        return this.eb.get();
    }

    public void ix(st.C0296st c0296st) {
        st(this.l, c0296st, true);
    }

    public synchronized void st(st.C0296st c0296st) {
        try {
            if (this.l.size() < st()) {
                this.l.add(c0296st);
                if (c0296st != null) {
                    c0296st.st();
                }
                ix().submit(c0296st);
                return;
            }
            this.ix.add(c0296st);
        } catch (Throwable unused) {
        }
    }

    public void ix(st stVar) {
        st(this.k, stVar, false);
    }

    public synchronized void st(st stVar) {
        this.k.add(stVar);
    }

    private <T> void st(Deque<T> deque, T t, boolean z) {
        synchronized (this) {
            try {
                deque.remove(t);
                if (z) {
                    l();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
