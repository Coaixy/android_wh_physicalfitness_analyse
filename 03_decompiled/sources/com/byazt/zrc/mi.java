package com.byazt.zrc;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;

@com.byazt.od.st(st = {0, 1, 52, 75})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class mi {
    public Handler k;
    public st l;
    public Object st = new Object();
    public Queue<ix> ix = new ConcurrentLinkedQueue();

    @com.byazt.od.st(st = {0, 1, 52, 875})
    public class ix {
        public long ix;
        public Runnable st;

        public ix(Runnable runnable, long j) {
            this.st = runnable;
            this.ix = j;
        }
    }

    @com.byazt.od.st(st = {0, 1, 52, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_ENABLE_UNRELIABLE})
    public class st extends HandlerThread {
        public st(String str) {
            super(str);
        }

        @Override // android.os.HandlerThread
        public void onLooperPrepared() {
            super.onLooperPrepared();
            Looper looper = getLooper();
            synchronized (mi.this.st) {
                mi.this.k = new Handler(looper);
            }
            while (!mi.this.ix.isEmpty()) {
                ix ixVar = (ix) mi.this.ix.poll();
                if (ixVar != null) {
                    mi.this.k.postDelayed(ixVar.st, ixVar.ix);
                }
            }
        }
    }

    public mi(String str) {
        this.l = new st(str);
    }

    public void ix() {
        this.l.quit();
    }

    public void st() {
        this.l.start();
    }

    public void st(Runnable runnable) {
        st(runnable, 0L);
    }

    public void st(Runnable runnable, long j) {
        if (this.k == null) {
            synchronized (this.st) {
                try {
                    if (this.k == null) {
                        this.ix.add(new ix(runnable, j));
                        return;
                    }
                } finally {
                }
            }
        }
        this.k.postDelayed(runnable, j);
    }
}
