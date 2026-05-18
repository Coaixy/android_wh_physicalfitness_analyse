package com.byazt.vl;

import java.util.HashMap;
import java.util.Map;

@com.byazt.od.st(st = {0, 1, 445, 75})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class mi implements com.byazt.pc.eb {
    public com.byazt.kf.ix st;

    public mi(com.byazt.kf.ix ixVar) {
        this.st = ixVar;
    }

    @Override // com.byazt.pc.eb
    public Map<String, String> eb() {
        com.byazt.kf.ix ixVar = this.st;
        return ixVar != null ? ixVar.k() : new HashMap();
    }

    @Override // com.byazt.pc.eb
    public String ix() {
        com.byazt.kf.ix ixVar = this.st;
        return ixVar != null ? ixVar.eb() : "";
    }

    @Override // com.byazt.pc.eb
    public String k() {
        com.byazt.kf.ix ixVar = this.st;
        return ixVar != null ? ixVar.l() : "";
    }

    @Override // com.byazt.pc.eb
    public int l() {
        com.byazt.kf.ix ixVar = this.st;
        if (ixVar != null) {
            return ixVar.ix();
        }
        return -1;
    }

    @Override // com.byazt.pc.eb
    public boolean st() {
        com.byazt.kf.ix ixVar = this.st;
        if (ixVar != null) {
            return ixVar.lg();
        }
        return false;
    }
}
