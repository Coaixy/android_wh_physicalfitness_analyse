package com.byazt.ngh;

import com.byazt.nk.l;

@com.byazt.od.st(st = {0, 1, 746, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ix extends l {
    public com.byazt.pz.st st;

    public ix(com.byazt.pz.st stVar) {
        this.st = stVar;
    }

    @Override // com.byazt.nk.l
    public void ix() {
        com.byazt.pz.st stVar = this.st;
        if (stVar != null) {
            stVar.st();
        }
    }

    @Override // com.byazt.nk.l
    public void st(int i, String str) {
        com.byazt.pz.st stVar = this.st;
        if (stVar != null) {
            stVar.st(i, str, false);
        }
    }

    @Override // com.byazt.nk.l
    public void st() {
        com.byazt.pz.st stVar = this.st;
        if (stVar != null) {
            stVar.ix();
        }
    }
}
