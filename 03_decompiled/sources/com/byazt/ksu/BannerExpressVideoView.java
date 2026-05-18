package com.byazt.ksu;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.byazt.aji.NativeExpressVideoView;
import com.byazt.aji.NativeExpressView;
import com.byazt.iv.tp;
import com.byazt.tmb.zw;

@com.byazt.od.st(st = {0, 1, 24, 1848})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class BannerExpressVideoView extends st {
    public BannerExpressVideoView(Context context, zw zwVar, com.byazt.cy.ix ixVar) {
        super(context, zwVar, ixVar);
    }

    @Override // com.byazt.ksu.st
    public /* bridge */ /* synthetic */ void eb() {
        super.eb();
    }

    @Override // com.byazt.ksu.st
    public /* bridge */ /* synthetic */ NativeExpressView getCurView() {
        return super.getCurView();
    }

    @Override // com.byazt.ksu.st
    public /* bridge */ /* synthetic */ NativeExpressView getNextView() {
        return super.getNextView();
    }

    public com.byazt.wy.st getVideoModel() {
        NativeExpressView nativeExpressView = this.ix;
        if (nativeExpressView != null) {
            return ((NativeExpressVideoView) nativeExpressView).getVideoModel();
        }
        return null;
    }

    @Override // com.byazt.ksu.st
    public /* bridge */ /* synthetic */ boolean ix() {
        return super.ix();
    }

    @Override // com.byazt.ksu.st
    public /* bridge */ /* synthetic */ void k() {
        super.k();
    }

    @Override // com.byazt.ksu.st
    public /* bridge */ /* synthetic */ void l() {
        super.l();
    }

    @Override // com.byazt.ksu.st
    public /* bridge */ /* synthetic */ void setDuration(int i) {
        super.setDuration(i);
    }

    @Override // com.byazt.ksu.st
    public /* bridge */ /* synthetic */ void setExpressInteractionListener(com.byazt.aji.st stVar) {
        super.setExpressInteractionListener(stVar);
    }

    @Override // com.byazt.ksu.st
    public /* bridge */ /* synthetic */ void setVideoAdListener(com.byazt.ob.l lVar) {
        super.setVideoAdListener(lVar);
    }

    @Override // com.byazt.ksu.st
    public void st() {
        NativeExpressVideoView nativeExpressVideoView = new NativeExpressVideoView(this.st, this.k, this.eb, this.m);
        this.ix = nativeExpressVideoView;
        addView(nativeExpressVideoView, new ViewGroup.LayoutParams(-1, -1));
    }

    @Override // com.byazt.ksu.st
    public void st(zw zwVar, com.byazt.cy.ix ixVar) {
        NativeExpressVideoView nativeExpressVideoView = new NativeExpressVideoView(this.st, zwVar, ixVar, this.m);
        this.l = nativeExpressVideoView;
        nativeExpressVideoView.setExpressInteractionListener(new com.byazt.aji.st() { // from class: com.byazt.ksu.BannerExpressVideoView.1
            @Override // com.byazt.aji.st
            public void st(View view, int i) {
                BannerExpressVideoView bannerExpressVideoView = BannerExpressVideoView.this;
                com.byazt.aji.st stVar = bannerExpressVideoView.re;
                if (stVar != null) {
                    stVar.st(bannerExpressVideoView, i);
                }
            }

            @Override // com.byazt.aji.st
            public void st(View view, float f, float f2) {
                BannerExpressVideoView.this.st(f, f2);
                BannerExpressVideoView.this.re();
            }
        });
        tp.st((View) this.l, 8);
        addView(this.l, new ViewGroup.LayoutParams(-1, -1));
    }
}
