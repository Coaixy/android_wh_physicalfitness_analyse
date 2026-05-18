package com.byazt.uc;

@com.byazt.od.st(st = {0, 1, 1298, 44})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class k extends com.byazt.uj.eb {
    public com.byazt.esl.l st;

    public k(com.byazt.esl.l lVar) {
        this.st = lVar;
    }

    @Override // com.byazt.uj.eb
    public void ix() {
        com.byazt.esl.l lVar = this.st;
        if (lVar != null) {
            lVar.l();
        }
    }

    @Override // com.byazt.uj.eb
    public void st() {
        com.byazt.esl.l lVar = this.st;
        if (lVar != null) {
            if (lVar.k() == 3) {
                this.st.ix();
            } else if (this.st.k() == 2) {
                this.st.st();
            }
        }
    }
}
