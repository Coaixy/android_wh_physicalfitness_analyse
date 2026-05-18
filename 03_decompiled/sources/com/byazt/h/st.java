package com.byazt.h;

import com.byazt.h.l;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_FIX_PROCESS_TIMER, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public abstract class st implements l {
    public l.k dm;
    public l.re eb;
    public l.eb ix;
    public l.st k;
    public l.ix l;
    public l.InterfaceC0169l mi;
    public l.mi re;
    public boolean st = false;

    public final void ix() {
        try {
            l.eb ebVar = this.ix;
            if (ebVar != null) {
                ebVar.ix(this);
            }
        } catch (Throwable th) {
            com.byazt.k.l.l("AbstractMediaPlayer", "AbstractMediaPlayer.notifyOnPrepared error: ", th);
        }
    }

    public final void k() {
        try {
            l.re reVar = this.eb;
            if (reVar != null) {
                reVar.l(this);
            }
        } catch (Throwable th) {
            com.byazt.k.l.l("AbstractMediaPlayer", "AbstractMediaPlayer.notifyOnSeekComplete error: ", th);
        }
    }

    public final void l() {
        try {
            l.ix ixVar = this.l;
            if (ixVar != null) {
                ixVar.st(this);
            }
        } catch (Throwable th) {
            com.byazt.k.l.l("AbstractMediaPlayer", "AbstractMediaPlayer.notifyOnCompletion error: ", th);
        }
    }

    @Override // com.byazt.h.l
    public final void st(l.eb ebVar) {
        this.ix = ebVar;
    }

    @Override // com.byazt.h.l
    public final void st(l.ix ixVar) {
        this.l = ixVar;
    }

    @Override // com.byazt.h.l
    public final void st(l.st stVar) {
        this.k = stVar;
    }

    public final boolean ix(int i, int i2) {
        try {
            l.k kVar = this.dm;
            if (kVar != null) {
                if (kVar.ix(this, i, i2)) {
                    return true;
                }
            }
            return false;
        } catch (Throwable th) {
            com.byazt.k.l.l("AbstractMediaPlayer", "AbstractMediaPlayer.notifyOnInfo error: ", th);
            return false;
        }
    }

    @Override // com.byazt.h.l
    public final void st(l.re reVar) {
        this.eb = reVar;
    }

    @Override // com.byazt.h.l
    public final void st(l.InterfaceC0169l interfaceC0169l) {
        this.mi = interfaceC0169l;
    }

    @Override // com.byazt.h.l
    public final void st(l.k kVar) {
        this.dm = kVar;
    }

    @Override // com.byazt.h.l
    public final void st(l.mi miVar) {
        this.re = miVar;
    }

    public void st() {
        this.ix = null;
        this.k = null;
        this.l = null;
        this.eb = null;
        this.re = null;
        this.mi = null;
        this.dm = null;
    }

    public final void st(int i) {
        try {
            l.st stVar = this.k;
            if (stVar != null) {
                stVar.st(this, i);
            }
        } catch (Throwable th) {
            com.byazt.k.l.l("AbstractMediaPlayer", "AbstractMediaPlayer.notifyOnBufferingUpdate error: ", th);
        }
    }

    public final void st(int i, int i2, int i3, int i4) {
        try {
            l.mi miVar = this.re;
            if (miVar != null) {
                miVar.st(this, i, i2, i3, i4);
            }
        } catch (Throwable th) {
            com.byazt.k.l.l("AbstractMediaPlayer", "AbstractMediaPlayer.notifyOnVideoSizeChanged error: ", th);
        }
    }

    public final boolean st(int i, int i2) {
        try {
            l.InterfaceC0169l interfaceC0169l = this.mi;
            if (interfaceC0169l != null) {
                if (interfaceC0169l.st(this, i, i2)) {
                    return true;
                }
            }
            return false;
        } catch (Throwable th) {
            com.byazt.k.l.l("AbstractMediaPlayer", "AbstractMediaPlayer.notifyOnError error: ", th);
            return false;
        }
    }

    @Override // com.byazt.h.l
    public void st(boolean z) {
        this.st = z;
    }
}
