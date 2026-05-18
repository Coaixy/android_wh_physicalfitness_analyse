package com.byazt.wew;

import com.byazt.mn.dm;
import com.byazt.zqe.eb;
import com.byazt.zqe.m;
import com.byazt.zqe.mi;
import com.byazt.zqe.re;
import com.byazt.zqe.sl;
import com.byazt.zqe.v;

@com.byazt.od.st(st = {0, 1, 1922, 44})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class k {
    public static com.byazt.ag.st st(com.byazt.rq.ix ixVar, com.byazt.ag.ix ixVar2) {
        if (ixVar == null) {
            return null;
        }
        int ek = ixVar.ek();
        switch (ixVar.dw()) {
            case 1:
                return new com.byazt.zqe.st(ixVar2);
            case 2:
                return new mi(ixVar2);
            case 3:
                return new sl(ixVar2);
            case 4:
            case 6:
            default:
                return null;
            case 5:
                return ek == 4 ? new m(ixVar2) : ek == 5 ? new eb(ixVar2) : ek == 3 ? new com.byazt.zqe.st(ixVar2) : new m(ixVar2);
            case 7:
                return ek == 6 ? new v(ixVar2) : ek == 7 ? new re(ixVar2) : ek == 8 ? new mi(ixVar2) : new v(ixVar2);
            case 8:
                return new re(ixVar2);
            case 9:
                return new eb(ixVar2);
            case 10:
                if (ek == 1) {
                    return new mi(ixVar2);
                }
                if (ek == 2) {
                    return new re(ixVar2);
                }
                return null;
        }
    }

    public static com.byazt.ag.st st(String str, com.byazt.rq.ix ixVar, com.byazt.ag.ix ixVar2) {
        if (ixVar == null) {
            return null;
        }
        int ek = ixVar.ek();
        switch (ixVar.dw()) {
            case 1:
                return new com.byazt.mn.st(str, ixVar2);
            case 2:
                return new com.byazt.mn.re(str, ixVar2);
            case 3:
                return new dm(str, ixVar2);
            case 4:
            case 6:
            default:
                return null;
            case 5:
                if (ek == 4) {
                    return new com.byazt.mn.k(str, ixVar2);
                }
                if (ek == 5) {
                    return new com.byazt.mn.l(str, ixVar2);
                }
                if (ek == 3) {
                    return new com.byazt.mn.st(str, ixVar2);
                }
                return new com.byazt.mn.k(str, ixVar2);
            case 7:
                if (ek == 6) {
                    return new com.byazt.mn.mi(str, ixVar2);
                }
                if (ek == 7) {
                    return new com.byazt.mn.eb(str, ixVar2);
                }
                if (ek == 8) {
                    return new com.byazt.mn.re(str, ixVar2);
                }
                return new com.byazt.mn.mi(str, ixVar2);
            case 8:
                return new com.byazt.mn.eb(str, ixVar2);
            case 9:
                return new com.byazt.mn.l(str, ixVar2);
            case 10:
                if (ek == 1) {
                    return new com.byazt.mn.re(str, ixVar2);
                }
                if (ek == 2) {
                    return new com.byazt.mn.eb(str, ixVar2);
                }
                return null;
        }
    }
}
