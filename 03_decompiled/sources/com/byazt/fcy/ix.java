package com.byazt.fcy;

import android.content.Context;

@com.byazt.od.st(st = {0, 1, 211, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class ix {
    public static void ix(Context context, com.byazt.nk.st stVar, com.byazt.ym.k kVar) {
        new com.byazt.xm.mi(context, stVar, kVar).st();
    }

    public static void st(Context context, com.byazt.nk.st stVar, com.byazt.ym.re reVar, boolean z) {
        com.byazt.nk.ix qj;
        if (stVar != null && (qj = stVar.qj()) != null && qj.m() == null) {
            com.byazt.orw.ix.k("TMe", "使用聚合信息流广告自渲染模版混用场景时，需设置MediationNativeToBannerListener监听回调否则会影响相关功能使用，具体可以参考接入文档，若不能及时设置，建议修改瀑布流配置为模版信息流广告暂不进行混用。");
        }
        new com.byazt.hk.eb(context, stVar, reVar, z).st();
    }

    public static void st(Context context, com.byazt.nk.st stVar, com.byazt.ym.l lVar, boolean z) {
        new com.byazt.hk.re(context, stVar, lVar, z).st();
    }

    public static void st(Context context, com.byazt.nk.st stVar, com.byazt.ym.ix ixVar) {
        new com.byazt.cs.l(context, stVar, ixVar).st();
    }

    public static void st(Context context, com.byazt.nk.st stVar, com.byazt.ym.mi miVar) {
        new com.byazt.lb.l(context, stVar, miVar).st();
    }

    public static void st(Context context, com.byazt.nk.st stVar, com.byazt.ykm.st stVar2, boolean z) {
        new com.byazt.hj.l(context, stVar, stVar2, z).st();
    }

    public static void st(Context context, com.byazt.nk.st stVar, com.byazt.di.st stVar2, com.byazt.ym.st stVar3, boolean z) {
        com.byazt.mt.l lVar = new com.byazt.mt.l(context, stVar, stVar3, z);
        if (stVar2 != null && stVar2.lg() != 0) {
            lVar.st(stVar2.lg());
        } else {
            lVar.st();
        }
    }

    public static void st(Context context, com.byazt.nk.st stVar, com.byazt.ym.k kVar) {
        new com.byazt.xm.l(context, stVar, kVar).st();
    }
}
