package com.byazt.xo;

import android.text.TextUtils;
import com.byazt.iv.uh;
import com.byazt.tmb.a;
import com.byazt.tmb.ez;
import com.byazt.tmb.mp;
import com.byazt.tmb.qm;
import com.byazt.tmb.vz;
import com.byazt.tmb.zw;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_VIDEOCODEC_PIXEL_ALIGN, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ix extends st {
    public com.byazt.o.k dm;
    public com.byazt.yi.ix eb;
    public int k;
    public int lg;
    public boolean m;
    public int mi;
    public int re;
    public boolean sl;
    public boolean t;
    public com.byazt.tmb.st v;

    public ix(zw zwVar, boolean z) {
        if (zwVar == null) {
            return;
        }
        this.ix = zwVar;
        this.t = z;
        this.sl = a.st(zwVar) == 2;
        ix(zwVar);
    }

    private void eb(zw zwVar) {
        mp mpVar;
        if (zwVar.r() == null || (mpVar = zwVar.r().get(0)) == null) {
            return;
        }
        String st = mpVar.st();
        if (TextUtils.isEmpty(st)) {
            return;
        }
        this.re = mpVar.ix();
        this.mi = mpVar.l();
        this.eb = new com.byazt.yi.ix(st, mpVar.mi());
    }

    private void ix(zw zwVar) {
        int wg = zwVar.wg();
        qm re = a.re(zwVar);
        vz mi = a.mi(zwVar);
        if (TextUtils.isEmpty(ez.st(zwVar))) {
            this.k = 1;
        } else if (l(zwVar)) {
            if (st(re) || st(mi)) {
                this.k = 2;
            } else {
                if (ix(re) || ix(mi)) {
                    a.st(zwVar, 1);
                }
                this.k = 1;
            }
        } else if (wg == 1) {
            this.k = 1;
        } else {
            this.k = 2;
        }
        k(zwVar);
    }

    private void k(zw zwVar) {
        eb(zwVar);
        re(zwVar);
    }

    private boolean l(zw zwVar) {
        return a.st(zwVar) == 2;
    }

    private void re(zw zwVar) {
        this.dm = ez.ek(zwVar);
        this.lg = uh.sl(zwVar);
        this.m = zwVar.zg();
    }

    private boolean st(qm qmVar) {
        return qmVar != null && st(qmVar.dm()) == 2;
    }

    public int dm() {
        return this.lg;
    }

    public boolean lg() {
        return this.m;
    }

    public int m() {
        return this.k;
    }

    public com.byazt.o.k mi() {
        return this.dm;
    }

    public boolean sl() {
        return this.sl;
    }

    public boolean t() {
        return this.t;
    }

    public com.byazt.tmb.st v() {
        return this.v;
    }

    private boolean st(vz vzVar) {
        return vzVar != null && vzVar.mi() == 2;
    }

    private int st(String str) {
        if (TextUtils.isEmpty(str)) {
            return 0;
        }
        try {
            return Integer.parseInt(str);
        } catch (Throwable unused) {
            return 0;
        }
    }

    public com.byazt.yi.ix k() {
        return this.eb;
    }

    public int re() {
        return this.mi;
    }

    public void st(com.byazt.tmb.st stVar) {
        this.v = stVar;
    }

    public void st(boolean z) {
        this.t = z;
    }

    public int eb() {
        return this.re;
    }

    private boolean ix(qm qmVar) {
        return qmVar != null && st(qmVar.dm()) == 0;
    }

    private boolean ix(vz vzVar) {
        return vzVar != null && vzVar.mi() == 0;
    }
}
