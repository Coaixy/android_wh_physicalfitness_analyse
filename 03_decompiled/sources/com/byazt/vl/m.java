package com.byazt.vl;

@com.byazt.od.st(st = {0, 1, 445, 104})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class m implements com.byazt.pc.ix {
    public com.byazt.rf.l st;

    public m(com.byazt.rf.l lVar) {
        this.st = lVar;
    }

    @Override // com.byazt.pc.ix
    public void st(String str) {
        com.byazt.rf.l lVar = this.st;
        if (lVar != null) {
            lVar.st(str);
        }
    }

    @Override // com.byazt.pc.ix
    public void st(String str, String str2) {
        com.byazt.rf.l lVar = this.st;
        if (lVar != null) {
            lVar.ix(str, str2);
        }
    }

    @Override // com.byazt.pc.ix
    public com.byazt.pc.eb st() {
        com.byazt.rf.l lVar = this.st;
        if (lVar == null) {
            return null;
        }
        return new v(lVar.st());
    }
}
