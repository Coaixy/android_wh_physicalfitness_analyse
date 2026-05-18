package com.byazt.uc;

import android.text.TextUtils;

@com.byazt.od.st(st = {0, 1, 1298, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st implements com.byazt.bg.k {
    public com.byazt.rc.ix st;

    public st(com.byazt.rc.ix ixVar) {
        this.st = ixVar;
    }

    @Override // com.byazt.bg.k
    public String eb() {
        com.byazt.rc.ix ixVar = this.st;
        if (ixVar != null) {
            return ixVar.re();
        }
        return null;
    }

    @Override // com.byazt.bg.k
    public String ix() {
        com.byazt.rc.ix ixVar = this.st;
        if (ixVar != null) {
            return TextUtils.isEmpty(ixVar.l()) ? this.st.k() : this.st.l();
        }
        return null;
    }

    @Override // com.byazt.bg.k
    public int k() {
        com.byazt.rc.ix ixVar = this.st;
        if (ixVar != null) {
            return ixVar.eb();
        }
        return 0;
    }

    @Override // com.byazt.bg.k
    public String l() {
        com.byazt.rc.ix ixVar = this.st;
        if (ixVar != null) {
            return ixVar.st();
        }
        return null;
    }

    @Override // com.byazt.bg.k
    public String st() {
        com.byazt.rc.ix ixVar = this.st;
        if (ixVar != null) {
            return ixVar.ix();
        }
        return null;
    }
}
