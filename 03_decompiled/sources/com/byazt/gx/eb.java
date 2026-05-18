package com.byazt.gx;

import android.content.Context;
import com.byazt.dn.re;
import com.byazt.hv.jf;
import com.byazt.lib.k;
import com.byazt.pvb.f;
import com.byazt.qe.ax;
import com.byazt.qe.t;
import com.huawei.openalliance.ad.constant.br;
import com.huawei.openalliance.ad.constant.x;
import com.tencent.smtt.sdk.TbsListener;
import java.util.ArrayList;
import java.util.List;

@com.byazt.od.st(st = {0, 1, 685, TbsListener.ErrorCode.DOWNLOAD_REDIRECT_EMPTY})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class eb {
    public static void st() {
        com.byazt.gnl.eb.st().st(jf.getContext(), new com.byazt.pvb.l() { // from class: com.byazt.gx.eb.1
            @Override // com.byazt.pvb.l
            public List<com.byazt.pvb.ix> st() {
                ArrayList arrayList = new ArrayList();
                arrayList.add(new com.byazt.pvb.ix("View") { // from class: com.byazt.gx.eb.1.1
                    @Override // com.byazt.pvb.ix
                    public com.byazt.lr.l st(Context context) {
                        return new com.byazt.pxn.st(context);
                    }
                });
                arrayList.add(new com.byazt.pvb.ix("CustomComponent") { // from class: com.byazt.gx.eb.1.12
                    @Override // com.byazt.pvb.ix
                    public com.byazt.lr.l st(Context context) {
                        return new com.byazt.pxn.st(context);
                    }
                });
                arrayList.add(new com.byazt.pvb.ix("Text") { // from class: com.byazt.gx.eb.1.23
                    @Override // com.byazt.pvb.ix
                    public com.byazt.lr.l st(Context context) {
                        return new com.byazt.nlq.ix(context);
                    }
                });
                arrayList.add(new com.byazt.pvb.ix("Image") { // from class: com.byazt.gx.eb.1.34
                    @Override // com.byazt.pvb.ix
                    public com.byazt.lr.l st(Context context) {
                        return new com.byazt.me.ix(context);
                    }
                });
                arrayList.add(new com.byazt.pvb.ix("UpieImage") { // from class: com.byazt.gx.eb.1.36
                    @Override // com.byazt.pvb.ix
                    public com.byazt.lr.l st(Context context) {
                        return new com.byazt.mf.st(context);
                    }
                });
                arrayList.add(new com.byazt.pvb.ix("FlexLayout") { // from class: com.byazt.gx.eb.1.37
                    @Override // com.byazt.pvb.ix
                    public com.byazt.lr.l st(Context context) {
                        return new com.byazt.rl.eb(context);
                    }
                });
                arrayList.add(new com.byazt.pvb.ix("FrameLayout") { // from class: com.byazt.gx.eb.1.38
                    @Override // com.byazt.pvb.ix
                    public com.byazt.lr.l st(Context context) {
                        return new com.byazt.svo.st(context);
                    }
                });
                arrayList.add(new com.byazt.pvb.ix("InteractContainerView") { // from class: com.byazt.gx.eb.1.39
                    @Override // com.byazt.pvb.ix
                    public com.byazt.lr.l st(Context context) {
                        return new t(context);
                    }
                });
                arrayList.add(new com.byazt.pvb.ix("ScrollLayout") { // from class: com.byazt.gx.eb.1.40
                    @Override // com.byazt.pvb.ix
                    public com.byazt.lr.l st(Context context) {
                        return new com.byazt.pg.st(context);
                    }
                });
                arrayList.add(new com.byazt.pvb.ix("RichText") { // from class: com.byazt.gx.eb.1.2
                    @Override // com.byazt.pvb.ix
                    public com.byazt.lr.l st(Context context) {
                        return new com.byazt.nlq.st(context);
                    }
                });
                arrayList.add(new com.byazt.pvb.ix("Input") { // from class: com.byazt.gx.eb.1.3
                    @Override // com.byazt.pvb.ix
                    public com.byazt.lr.l st(Context context) {
                        return new com.byazt.so.st(context);
                    }
                });
                arrayList.add(new com.byazt.pvb.ix("Dislike") { // from class: com.byazt.gx.eb.1.4
                    @Override // com.byazt.pvb.ix
                    public com.byazt.lr.l st(Context context) {
                        return new com.byazt.ck.st(context);
                    }
                });
                arrayList.add(new com.byazt.pvb.ix("RatingBar") { // from class: com.byazt.gx.eb.1.5
                    @Override // com.byazt.pvb.ix
                    public com.byazt.lr.l st(Context context) {
                        return new com.byazt.yu.st(context);
                    }
                });
                arrayList.add(new com.byazt.pvb.ix("RatingStar") { // from class: com.byazt.gx.eb.1.6
                    @Override // com.byazt.pvb.ix
                    public com.byazt.lr.l st(Context context) {
                        return new com.byazt.yu.st(context);
                    }
                });
                arrayList.add(new com.byazt.pvb.ix("UgenProgressView") { // from class: com.byazt.gx.eb.1.7
                    @Override // com.byazt.pvb.ix
                    public com.byazt.lr.l st(Context context) {
                        return new com.byazt.gr.st(context);
                    }
                });
                arrayList.add(new com.byazt.pvb.ix("ProgressButton") { // from class: com.byazt.gx.eb.1.8
                    @Override // com.byazt.pvb.ix
                    public com.byazt.lr.l st(Context context) {
                        return new com.byazt.gr.st(context);
                    }
                });
                arrayList.add(new com.byazt.pvb.ix("Button") { // from class: com.byazt.gx.eb.1.9
                    @Override // com.byazt.pvb.ix
                    public com.byazt.lr.l st(Context context) {
                        return new com.byazt.yy.st(context);
                    }
                });
                arrayList.add(new com.byazt.pvb.ix("RecyclerLayout") { // from class: com.byazt.gx.eb.1.10
                    @Override // com.byazt.pvb.ix
                    public com.byazt.lr.l st(Context context) {
                        return new com.byazt.mb.re(context);
                    }
                });
                arrayList.add(new com.byazt.pvb.ix("Video") { // from class: com.byazt.gx.eb.1.11
                    @Override // com.byazt.pvb.ix
                    public com.byazt.lr.l st(Context context) {
                        return new com.byazt.ac.ix(context);
                    }
                });
                arrayList.add(new com.byazt.pvb.ix("Gif") { // from class: com.byazt.gx.eb.1.13
                    @Override // com.byazt.pvb.ix
                    public com.byazt.lr.l st(Context context) {
                        return new com.byazt.ug.st(context);
                    }
                });
                arrayList.add(new com.byazt.pvb.ix("VideoPlaceholder") { // from class: com.byazt.gx.eb.1.14
                    @Override // com.byazt.pvb.ix
                    public com.byazt.lr.l st(Context context) {
                        return new com.byazt.dv.st(context);
                    }
                });
                arrayList.add(new com.byazt.pvb.ix("Lottie") { // from class: com.byazt.gx.eb.1.15
                    @Override // com.byazt.pvb.ix
                    public com.byazt.lr.l st(Context context) {
                        return new com.byazt.oi.ix(context);
                    }
                });
                arrayList.add(new com.byazt.pvb.ix("InterLottie") { // from class: com.byazt.gx.eb.1.16
                    @Override // com.byazt.pvb.ix
                    public com.byazt.lr.l st(Context context) {
                        return new com.byazt.oi.st(context);
                    }
                });
                arrayList.add(new com.byazt.pvb.ix("InteractionWebView") { // from class: com.byazt.gx.eb.1.17
                    @Override // com.byazt.pvb.ix
                    public com.byazt.lr.l st(Context context) {
                        return new ax(context);
                    }
                });
                arrayList.add(new com.byazt.pvb.ix("WebView") { // from class: com.byazt.gx.eb.1.18
                    @Override // com.byazt.pvb.ix
                    public com.byazt.lr.l st(Context context) {
                        return new com.byazt.ss.st(context);
                    }
                });
                arrayList.add(new com.byazt.pvb.ix("Blur") { // from class: com.byazt.gx.eb.1.19
                    @Override // com.byazt.pvb.ix
                    public com.byazt.lr.l st(Context context) {
                        return new com.byazt.nh.st(context);
                    }
                });
                arrayList.add(new com.byazt.pvb.ix("Swiper") { // from class: com.byazt.gx.eb.1.20
                    @Override // com.byazt.pvb.ix
                    public com.byazt.lr.l st(Context context) {
                        return new com.byazt.gnl.l(context);
                    }
                });
                arrayList.add(new com.byazt.pvb.ix("SwiperView") { // from class: com.byazt.gx.eb.1.21
                    @Override // com.byazt.pvb.ix
                    public com.byazt.lr.l st(Context context) {
                        return new com.byazt.gnl.ix(context);
                    }
                });
                arrayList.add(new com.byazt.pvb.ix("FVCountdown") { // from class: com.byazt.gx.eb.1.22
                    @Override // com.byazt.pvb.ix
                    public com.byazt.lr.l st(Context context) {
                        return new com.byazt.mp.st(context);
                    }
                });
                arrayList.add(new com.byazt.pvb.ix("RVCountdown") { // from class: com.byazt.gx.eb.1.24
                    @Override // com.byazt.pvb.ix
                    public com.byazt.lr.l st(Context context) {
                        return new com.byazt.mp.st(context);
                    }
                });
                arrayList.add(new com.byazt.pvb.ix("CycleCountDownView") { // from class: com.byazt.gx.eb.1.25
                    @Override // com.byazt.pvb.ix
                    public com.byazt.lr.l st(Context context) {
                        return new com.byazt.mp.ix(context);
                    }
                });
                arrayList.add(new com.byazt.pvb.ix("CycleSkip") { // from class: com.byazt.gx.eb.1.26
                    @Override // com.byazt.pvb.ix
                    public com.byazt.lr.l st(Context context) {
                        return new com.byazt.rsb.st(context);
                    }
                });
                arrayList.add(new com.byazt.pvb.ix("RewardClickCountdown") { // from class: com.byazt.gx.eb.1.27
                    @Override // com.byazt.pvb.ix
                    public com.byazt.lr.l st(Context context) {
                        return new com.byazt.mp.k(context);
                    }
                });
                arrayList.add(new com.byazt.pvb.ix("Icon") { // from class: com.byazt.gx.eb.1.28
                    @Override // com.byazt.pvb.ix
                    public com.byazt.lr.l st(Context context) {
                        return new com.byazt.sri.st(context);
                    }
                });
                arrayList.add(new com.byazt.pvb.ix("FVSkip") { // from class: com.byazt.gx.eb.1.29
                    @Override // com.byazt.pvb.ix
                    public com.byazt.lr.l st(Context context) {
                        return new com.byazt.rsb.ix(context);
                    }
                });
                arrayList.add(new com.byazt.pvb.ix("RVSkip") { // from class: com.byazt.gx.eb.1.30
                    @Override // com.byazt.pvb.ix
                    public com.byazt.lr.l st(Context context) {
                        return new com.byazt.rsb.ix(context);
                    }
                });
                arrayList.add(new com.byazt.pvb.ix("VideoV3") { // from class: com.byazt.gx.eb.1.31
                    @Override // com.byazt.pvb.ix
                    public com.byazt.lr.l st(Context context) {
                        return new com.byazt.dv.st(context);
                    }
                });
                arrayList.add(new com.byazt.pvb.ix("PlayableComponent") { // from class: com.byazt.gx.eb.1.32
                    @Override // com.byazt.pvb.ix
                    public com.byazt.lr.l st(Context context) {
                        return new com.byazt.svo.st(context);
                    }
                });
                arrayList.add(new com.byazt.pvb.ix("CsjRefreshTip") { // from class: com.byazt.gx.eb.1.33
                    @Override // com.byazt.pvb.ix
                    public com.byazt.lr.l st(Context context) {
                        return new com.byazt.mp.l(context);
                    }
                });
                arrayList.add(new com.byazt.pvb.ix("BrokenImage") { // from class: com.byazt.gx.eb.1.35
                    @Override // com.byazt.pvb.ix
                    public com.byazt.lr.l st(Context context) {
                        return new com.byazt.td.st(context);
                    }
                });
                return arrayList;
            }
        }, new k());
        com.byazt.gnl.eb.st().st(new com.byazt.dn.dm() { // from class: com.byazt.gx.eb.2
            @Override // com.byazt.dn.dm
            public List<com.byazt.dn.mi> st() {
                ArrayList arrayList = new ArrayList();
                arrayList.add(new com.byazt.dn.mi("shake") { // from class: com.byazt.gx.eb.2.1
                    @Override // com.byazt.dn.mi
                    public com.byazt.mjh.ix st(Context context) {
                        return new com.byazt.cd.ix(context);
                    }
                });
                arrayList.add(new com.byazt.dn.mi(x.cB) { // from class: com.byazt.gx.eb.2.2
                    @Override // com.byazt.dn.mi
                    public com.byazt.mjh.ix st(Context context) {
                        return new com.byazt.cd.l(context);
                    }
                });
                arrayList.add(new com.byazt.dn.mi("videoProgress") { // from class: com.byazt.gx.eb.2.3
                    @Override // com.byazt.dn.mi
                    public com.byazt.mjh.ix st(Context context) {
                        return new com.byazt.cd.k(context);
                    }
                });
                arrayList.add(new com.byazt.dn.mi("eraseState") { // from class: com.byazt.gx.eb.2.4
                    @Override // com.byazt.dn.mi
                    public com.byazt.mjh.ix st(Context context) {
                        return new com.byazt.cd.st(context);
                    }
                });
                return arrayList;
            }
        });
        com.byazt.gnl.eb.st().st(new com.byazt.dq.l());
        com.byazt.gnl.eb.st().st(new com.byazt.lib.k() { // from class: com.byazt.gx.eb.3
            @Override // com.byazt.lib.k
            public k.st st(Context context, com.byazt.lr.l lVar) {
                return new re(context, lVar);
            }
        });
        com.byazt.gnl.eb.st().st(new com.byazt.xsv.st() { // from class: com.byazt.gx.eb.4
            @Override // com.byazt.xsv.st
            public com.byazt.xsv.ix st(f fVar) {
                return new lg(fVar);
            }
        });
        com.byazt.gnl.eb.st().st(new com.byazt.dn.l() { // from class: com.byazt.gx.eb.5
            @Override // com.byazt.dn.l
            public List<com.byazt.dn.ix> st() {
                ArrayList arrayList = new ArrayList();
                arrayList.add(new com.byazt.dn.ix("interactiveFinish") { // from class: com.byazt.gx.eb.5.1
                    @Override // com.byazt.dn.ix
                    public com.byazt.dm.st st(com.byazt.lr.l lVar, String str, re.st stVar) {
                        return new com.byazt.dm.l(lVar, str, stVar);
                    }
                });
                arrayList.add(new com.byazt.dn.ix("nextVideoCancel") { // from class: com.byazt.gx.eb.5.2
                    @Override // com.byazt.dn.ix
                    public com.byazt.dm.st st(com.byazt.lr.l lVar, String str, re.st stVar) {
                        return new com.byazt.dm.l(lVar, str, stVar);
                    }
                });
                arrayList.add(new com.byazt.dn.ix("haptic") { // from class: com.byazt.gx.eb.5.3
                    @Override // com.byazt.dn.ix
                    public com.byazt.dm.st st(com.byazt.lr.l lVar, String str, re.st stVar) {
                        return new com.byazt.dm.l(lVar, str, stVar);
                    }
                });
                arrayList.add(new com.byazt.dn.ix("closeWidget") { // from class: com.byazt.gx.eb.5.4
                    @Override // com.byazt.dn.ix
                    public com.byazt.dm.st st(com.byazt.lr.l lVar, String str, re.st stVar) {
                        return new com.byazt.dm.l(lVar, str, stVar);
                    }
                });
                arrayList.add(new com.byazt.dn.ix(br.b.C) { // from class: com.byazt.gx.eb.5.5
                    @Override // com.byazt.dn.ix
                    public com.byazt.dm.st st(com.byazt.lr.l lVar, String str, re.st stVar) {
                        return new com.byazt.dm.l(lVar, str, stVar);
                    }
                });
                arrayList.add(new com.byazt.dn.ix("execEffect") { // from class: com.byazt.gx.eb.5.6
                    @Override // com.byazt.dn.ix
                    public com.byazt.dm.st st(com.byazt.lr.l lVar, String str, re.st stVar) {
                        return new com.byazt.ba.st(lVar, str, stVar);
                    }
                });
                arrayList.add(new com.byazt.dn.ix("openNewAdPage") { // from class: com.byazt.gx.eb.5.7
                    @Override // com.byazt.dn.ix
                    public com.byazt.dm.st st(com.byazt.lr.l lVar, String str, re.st stVar) {
                        return new com.byazt.dm.l(lVar, str, stVar);
                    }
                });
                return arrayList;
            }
        });
    }
}
