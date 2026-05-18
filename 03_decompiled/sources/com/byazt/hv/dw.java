package com.byazt.hv;

import android.util.SparseArray;
import java.io.Serializable;
import java.util.Map;
import java.util.function.Function;

@com.byazt.od.st(st = {0, 1, 26, 25})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class dw extends com.byazt.cy.k implements Serializable, Function<SparseArray<Object>, Object> {
    public com.byazt.cy.k st;

    public dw(com.byazt.cy.k kVar) {
        super(null);
        this.st = kVar;
    }

    @Override // com.byazt.cy.k
    public String ax() {
        com.byazt.cy.k kVar = this.st;
        return kVar == null ? super.ax() : kVar.ax();
    }

    @Override // com.byazt.cy.k
    public boolean dm() {
        if (z.k < 7000) {
            return true;
        }
        com.byazt.cy.k kVar = this.st;
        return kVar == null ? super.dm() : kVar.dm();
    }

    @Override // com.byazt.cy.k
    public boolean eb() {
        com.byazt.cy.k kVar = this.st;
        return kVar == null ? super.eb() : kVar.eb() && com.byazt.ixa.eb.st().st(jf.getContext(), "android.permission.WRITE_EXTERNAL_STORAGE");
    }

    @Override // com.byazt.cy.k
    public Map<String, Object> ek() {
        if (z.k < 6408) {
            return null;
        }
        com.byazt.cy.k kVar = this.st;
        return kVar == null ? super.ek() : kVar.ek();
    }

    @Override // com.byazt.cy.k
    public boolean ix() {
        com.byazt.cy.k kVar = this.st;
        return kVar == null ? super.ix() : kVar.ix();
    }

    @Override // com.byazt.cy.k
    public boolean k() {
        com.byazt.cy.k kVar = this.st;
        return kVar == null ? super.k() : kVar.k() && com.byazt.ixa.eb.st().st(jf.getContext(), com.kuaishou.weapon.p0.g.d);
    }

    @Override // com.byazt.cy.k
    public boolean l() {
        com.byazt.cy.k kVar = this.st;
        return kVar == null ? super.l() : kVar.l() && com.byazt.ixa.eb.st().st(jf.getContext(), "android.permission.READ_PHONE_STATE");
    }

    @Override // com.byazt.cy.k
    public com.byazt.cy.l lg() {
        com.byazt.cy.k kVar = this.st;
        return kVar == null ? super.lg() : kVar.lg();
    }

    @Override // com.byazt.cy.k
    public String m() {
        com.byazt.cy.k kVar = this.st;
        return kVar == null ? super.m() : kVar.m();
    }

    @Override // com.byazt.cy.k
    public boolean mi() {
        return false;
    }

    @Override // com.byazt.cy.k
    public boolean re() {
        com.byazt.cy.k kVar = this.st;
        return kVar == null ? super.re() : kVar.re();
    }

    @Override // com.byazt.cy.k
    public String sl() {
        com.byazt.cy.k kVar = this.st;
        return kVar == null ? super.sl() : kVar.sl();
    }

    @Override // com.byazt.cy.k
    public boolean st() {
        com.byazt.cy.k kVar = this.st;
        if (kVar == null) {
            if (!super.st() || !com.byazt.ixa.eb.st().st(jf.getContext(), "android.permission.ACCESS_COARSE_LOCATION") || !com.byazt.ixa.eb.st().st(jf.getContext(), "android.permission.ACCESS_FINE_LOCATION")) {
                return false;
            }
        } else if (!kVar.st() || !com.byazt.ixa.eb.st().st(jf.getContext(), "android.permission.ACCESS_COARSE_LOCATION") || !com.byazt.ixa.eb.st().st(jf.getContext(), "android.permission.ACCESS_FINE_LOCATION")) {
            return false;
        }
        return true;
    }

    @Override // com.byazt.cy.k
    public String v() {
        com.byazt.cy.k kVar = this.st;
        return kVar == null ? super.v() : kVar.v();
    }

    @Override // java.util.function.Function
    /* renamed from: st, reason: merged with bridge method [inline-methods] */
    public Object apply(SparseArray<Object> sparseArray) {
        if (sparseArray == null) {
            return null;
        }
        int intValue = ((Integer) sparseArray.get(-99999987)).intValue();
        switch (intValue) {
            case 262101:
                break;
            case 262102:
                com.byazt.cy.l lg = lg();
                if (lg != null) {
                    double st = lg.st();
                    break;
                }
                break;
            case 262103:
                break;
            case 262104:
                break;
            case 262105:
                break;
            case 262106:
                break;
            case 262107:
                break;
            case 262108:
                break;
            case 262109:
                break;
            case 262110:
                break;
            case 262111:
                break;
            case 262112:
                break;
            default:
                switch (intValue) {
                }
        }
        return null;
    }
}
