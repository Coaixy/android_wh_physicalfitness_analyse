package com.byazt.uk;

import com.byazt.tmb.zw;
import com.tencent.smtt.sdk.TbsListener;

@com.byazt.od.st(st = {0, 1, TbsListener.ErrorCode.DECOUPLE_TPATCH_INSTALL_SUCCESS, 44})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class k {
    public static k eb = new k();
    public int ix;
    public volatile com.byazt.rh.st k;
    public int l;
    public zw st;

    private boolean ix() {
        this.k = com.byazt.br.ix.st;
        return this.k != null;
    }

    private String l() {
        zw zwVar = this.st;
        return zwVar != null ? com.byazt.hd.st.st(zwVar.cb()).toString() : "";
    }

    public static k st() {
        return eb;
    }

    public k st(zw zwVar) {
        if (ix()) {
            this.st = zwVar;
        }
        return this;
    }

    public k ix(int i) {
        if (ix()) {
            this.l = i;
        }
        return this;
    }

    public k st(int i) {
        if (ix()) {
            this.ix = i;
        }
        return this;
    }

    public void st(Thread thread, Throwable th) {
        String str;
        if (ix()) {
            if (thread != null) {
                str = thread.getName() + "-" + thread.getId();
            } else {
                str = "";
            }
            this.k.st(str, "-------fatal----------");
            this.k.st(str, "last show rit:" + this.l);
            this.k.st(str, "last show adtype:" + this.ix);
            this.k.st(str, l());
            this.k.st(str, th);
            this.k.st(str, "-------finish----------");
            com.byazt.br.ix.st.st().st();
        }
    }
}
