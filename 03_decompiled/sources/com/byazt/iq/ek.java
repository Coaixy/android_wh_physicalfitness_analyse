package com.byazt.iq;

import com.bykv.vk.component.ttvideo.player.MediaPlayer;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_BACKGROUND_STATUS, 185})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public final class ek {
    public boolean eb;
    public int ix;
    public boolean k;
    public int l;
    public ek mi;
    public ek re;
    public final byte[] st;

    public ek() {
        this.st = new byte[8192];
        this.eb = true;
        this.k = false;
    }

    public final ek ix() {
        ek ekVar = this.re;
        ek ekVar2 = ekVar != this ? ekVar : null;
        ek ekVar3 = this.mi;
        if (ekVar3 != null) {
            ekVar3.re = ekVar;
        }
        ek ekVar4 = this.re;
        if (ekVar4 != null) {
            ekVar4.mi = ekVar3;
        }
        this.re = null;
        this.mi = null;
        return ekVar2;
    }

    public final void l() {
        ek ekVar = this.mi;
        if (ekVar == this) {
            throw new IllegalStateException();
        }
        if (ekVar.eb) {
            int i = this.l - this.ix;
            if (i > (8192 - ekVar.l) + (ekVar.k ? 0 : ekVar.ix)) {
                return;
            }
            st(ekVar, i);
            ix();
            e.st(this);
        }
    }

    public final ek st() {
        this.k = true;
        return new ek(this.st, this.ix, this.l, true, false);
    }

    public final ek st(ek ekVar) {
        ekVar.mi = this;
        ekVar.re = this.re;
        this.re.mi = ekVar;
        this.re = ekVar;
        return ekVar;
    }

    public ek(byte[] bArr, int i, int i2, boolean z, boolean z2) {
        this.st = bArr;
        this.ix = i;
        this.l = i2;
        this.k = z;
        this.eb = z2;
    }

    public final ek st(int i) {
        ek st;
        if (i > 0 && i <= this.l - this.ix) {
            if (i >= 1024) {
                st = st();
            } else {
                st = e.st();
                System.arraycopy(this.st, this.ix, st.st, 0, i);
            }
            st.l = st.ix + i;
            this.ix += i;
            this.mi.st(st);
            return st;
        }
        throw new IllegalArgumentException();
    }

    public final void st(ek ekVar, int i) {
        if (ekVar.eb) {
            int i2 = ekVar.l;
            if (i2 + i > 8192) {
                if (!ekVar.k) {
                    int i3 = ekVar.ix;
                    if ((i2 + i) - i3 <= 8192) {
                        byte[] bArr = ekVar.st;
                        System.arraycopy(bArr, i3, bArr, 0, i2 - i3);
                        ekVar.l -= ekVar.ix;
                        ekVar.ix = 0;
                    } else {
                        throw new IllegalArgumentException();
                    }
                } else {
                    throw new IllegalArgumentException();
                }
            }
            System.arraycopy(this.st, this.ix, ekVar.st, ekVar.l, i);
            ekVar.l += i;
            this.ix += i;
            return;
        }
        throw new IllegalArgumentException();
    }
}
