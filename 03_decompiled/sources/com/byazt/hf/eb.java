package com.byazt.hf;

import android.os.Looper;
import com.tencent.smtt.sdk.TbsListener;

@com.byazt.od.st(st = {0, 1, 794, TbsListener.ErrorCode.DOWNLOAD_REDIRECT_EMPTY})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public class eb {
    public final com.byazt.ul.eb ix;
    public final com.byazt.qp.ix l;
    public volatile k st;

    public eb(com.byazt.ul.eb ebVar, com.byazt.qp.ix ixVar) {
        this.ix = ebVar;
        this.l = ixVar;
    }

    public k eb() {
        if (this.st == null) {
            synchronized (this) {
                try {
                    if (this.st == null) {
                        this.st = new k();
                    }
                } finally {
                }
            }
        }
        return this.st;
    }

    public void l() {
    }

    public Looper mi() {
        com.byazt.ul.k k = this.ix.k();
        return (k == null || k.ek() == null) ? eb().getLooper() : k.ek();
    }

    public void re() {
        com.byazt.ul.k k = this.ix.k();
        if (k != null && k.ek() != null) {
            l();
            return;
        }
        k eb = eb();
        eb.st(this);
        eb.start();
    }
}
