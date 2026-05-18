package com.byazt.qw;

import android.content.Context;
import android.view.View;
import com.byazt.hd.ax;
import com.byazt.pvb.jf;
import com.byazt.ty.dm;
import com.byazt.ty.ek;
import com.byazt.ty.m;
import com.byazt.ty.t;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

@com.byazt.od.st(st = {0, 1, 650, 14})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class re implements m {
    public AtomicBoolean eb = new AtomicBoolean(false);
    public eb ix;
    public ScheduledFuture<?> k;
    public t l;
    public Context st;

    @com.byazt.od.st(st = {0, 1, 650, MediaPlayer.MEDIA_PLAYER_OPTION_RTC_STATS_REPORT_INTERVAL})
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
                re.this.ix.st(true);
                re.this.st(this.st, MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_START_TIME);
            }
        }
    }

    public re(Context context, eb ebVar, dm dmVar, t tVar) {
        this.st = context;
        this.ix = ebVar;
        this.l = tVar;
        this.ix.st(dmVar);
    }

    private void ix() {
        try {
            ScheduledFuture<?> scheduledFuture = this.k;
            if (scheduledFuture == null || scheduledFuture.isCancelled()) {
                return;
            }
            this.k.cancel(false);
            this.k = null;
        } catch (Throwable th) {
            ax.st(th);
        }
    }

    @Override // com.byazt.ty.m
    public boolean st(final m.st stVar) {
        int dm = this.l.dm();
        if (dm < 0) {
            st(stVar, MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_START_TIME);
        } else {
            this.k = com.byazt.id.mi.k().schedule(new st(1, stVar), dm, TimeUnit.MILLISECONDS);
            this.ix.st(new com.byazt.ty.mi() { // from class: com.byazt.qw.re.1
                @Override // com.byazt.ty.mi
                public void st(View view, com.byazt.ty.ax axVar) {
                    if (stVar.l()) {
                        return;
                    }
                    jf jfVar = new jf();
                    jfVar.st(0);
                    ((ix) re.this.l).vr().st(jfVar);
                    re.this.l.mi().t();
                    ek ix = stVar.ix();
                    if (ix == null) {
                        return;
                    }
                    ix.st(re.this.ix, axVar);
                    stVar.st(true);
                }

                @Override // com.byazt.ty.mi
                public void st(int i, String str) {
                    ek ix;
                    jf jfVar = new jf();
                    jfVar.st(i);
                    jfVar.st(str);
                    ((ix) re.this.l).vr().st(jfVar);
                    if (stVar.ix(re.this)) {
                        stVar.st(re.this);
                    } else {
                        if (stVar.l() || (ix = stVar.ix()) == null) {
                            return;
                        }
                        ix.a_(i);
                    }
                }
            });
        }
        return true;
    }

    @Override // com.byazt.ty.m
    public void st() {
        eb ebVar = this.ix;
        if (ebVar != null) {
            ebVar.v();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void st(m.st stVar, int i) {
        ek ix;
        if (stVar.l() || this.eb.get()) {
            return;
        }
        ix();
        jf jfVar = new jf();
        jfVar.st(i);
        ((ix) this.l).vr().st(jfVar);
        if (stVar.ix(this)) {
            stVar.st(this);
        } else {
            if (stVar.l() || (ix = stVar.ix()) == null) {
                return;
            }
            stVar.st(true);
            ix.a_(i);
        }
        this.eb.getAndSet(true);
    }
}
