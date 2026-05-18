package com.byazt.ty;

import android.content.Context;
import android.view.View;
import com.byazt.ty.m;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_FIX_STREAM_FIN_AND_RST, 106})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class e implements m {
    public ScheduledFuture<?> eb;
    public com.byazt.qz.st ix;
    public t k;
    public dm l;
    public AtomicBoolean re = new AtomicBoolean(false);
    public Context st;

    @com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_FIX_STREAM_FIN_AND_RST, 1828})
    public class st implements Runnable {
        public int l;
        public m.st st;

        public st(int i, m.st stVar) {
            this.l = i;
            this.st = stVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.l == 1) {
                e.this.ix.st(true);
                e.this.st(this.st, 107, null);
            }
        }
    }

    public e(Context context, t tVar, com.byazt.qz.st stVar, dm dmVar) {
        this.st = context;
        this.k = tVar;
        this.l = dmVar;
        this.ix = stVar;
        stVar.st(this.l);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l() {
        try {
            ScheduledFuture<?> scheduledFuture = this.eb;
            if (scheduledFuture == null || scheduledFuture.isCancelled()) {
                return;
            }
            this.eb.cancel(false);
            this.eb = null;
        } catch (Throwable th) {
            com.byazt.hd.ax.st(th);
        }
    }

    public com.byazt.qz.st ix() {
        return this.ix;
    }

    @Override // com.byazt.ty.m
    public boolean st(final m.st stVar) {
        int dm = this.k.dm();
        if (dm < 0) {
            st(stVar, 107, "time is ".concat(String.valueOf(dm)));
        } else {
            this.eb = com.byazt.qh.eb.st(new st(1, stVar), dm, TimeUnit.MILLISECONDS);
            this.ix.st(new mi() { // from class: com.byazt.ty.e.1
                @Override // com.byazt.ty.mi
                public void st(View view, ax axVar) {
                    ek ix;
                    e.this.l();
                    if (stVar.l() || (ix = stVar.ix()) == null) {
                        return;
                    }
                    ix.st(e.this.ix, axVar);
                    stVar.st(true);
                }

                @Override // com.byazt.ty.mi
                public void st(int i, String str) {
                    e.this.st(stVar, i, str);
                }
            });
        }
        return true;
    }

    @Override // com.byazt.ty.m
    public void st() {
        this.ix.k();
        l();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void st(m.st stVar, int i, String str) {
        ek ix;
        if (stVar.l() || this.re.get()) {
            return;
        }
        l();
        this.k.mi().st(i, str);
        if (stVar.ix(this)) {
            stVar.st(this);
        } else {
            if (stVar.l() || (ix = stVar.ix()) == null) {
                return;
            }
            stVar.st(true);
            ix.a_(i);
        }
        this.re.getAndSet(true);
    }
}
