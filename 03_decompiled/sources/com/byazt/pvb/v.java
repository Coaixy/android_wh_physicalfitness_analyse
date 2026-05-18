package com.byazt.pvb;

import android.text.TextUtils;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.cdo.oaps.ad.OapsKey;
import java.util.concurrent.atomic.AtomicInteger;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_DEMUXER_BEGIN_TIME, 98})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class v implements mi {
    public i dm;
    public AtomicInteger eb;
    public AtomicInteger ix;
    public AtomicInteger k;
    public AtomicInteger l;
    public q lg;
    public sl mi;
    public float re;
    public AtomicInteger st;

    public int ix() {
        int i = (int) (this.re * this.ix.get());
        this.st.set(i);
        return i;
    }

    public boolean l() {
        return this.st.get() > 0;
    }

    public void st(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        if ((TextUtils.equals(str, OapsKey.KEY_SRC) || TextUtils.equals(str, "backgroundImage")) && str2.startsWith("http")) {
            this.ix.incrementAndGet();
        }
    }

    @Override // com.byazt.pvb.mi
    public void ix(com.byazt.lr.l lVar, String str) {
        int incrementAndGet = this.eb.incrementAndGet();
        if (incrementAndGet > this.ix.get() - this.st.get()) {
            synchronized (this) {
                try {
                    if (incrementAndGet > this.ix.get() - this.st.get() && this.lg != null) {
                        jf jfVar = new jf();
                        jfVar.st(-3);
                        jfVar.st("image download fail");
                        jfVar.st(lVar.ix(lVar));
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public void st(q qVar) {
        this.lg = qVar;
    }

    public void st(i iVar) {
        this.dm = iVar;
    }

    @Override // com.byazt.pvb.mi
    public void st() {
        this.k.incrementAndGet();
        if (this.k.get() == 1) {
            synchronized (this) {
                this.k.get();
            }
        }
    }

    @Override // com.byazt.pvb.mi
    public void st(com.byazt.lr.l lVar, String str) {
        if (this.l.incrementAndGet() == this.st.get()) {
            synchronized (this) {
                try {
                    if (this.l.get() == this.st.get()) {
                        if (this.mi != null) {
                            this.ix.get();
                        }
                        if (this.lg != null) {
                            jf jfVar = new jf();
                            jfVar.st(0);
                            jfVar.st(lVar.ix(lVar));
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }
}
