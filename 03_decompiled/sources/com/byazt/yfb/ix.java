package com.byazt.yfb;

import java.util.Map;

@com.byazt.od.st(st = {0, 1, 2289, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ix implements com.byazt.vma.st {
    public com.byazt.vma.st ix;
    public com.byazt.jx.ix st;

    public ix(com.byazt.vma.st stVar, com.byazt.jx.ix ixVar) {
        this.ix = stVar;
        this.st = ixVar;
    }

    @Override // com.byazt.vma.st
    public boolean st(Map<String, Object> map) {
        com.byazt.jx.ix ixVar = this.st;
        if (ixVar == null) {
            return this.ix.st(map);
        }
        if (ixVar.st()) {
            return true;
        }
        com.byazt.vma.st stVar = this.ix;
        if (stVar == null) {
            return false;
        }
        return stVar.st(map);
    }

    public ix(com.byazt.jx.ix ixVar) {
        this.st = ixVar;
    }
}
