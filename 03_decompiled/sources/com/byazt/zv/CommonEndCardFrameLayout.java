package com.byazt.zv;

import android.annotation.SuppressLint;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.byazt.hv.jf;
import com.byazt.ipt.TTBaseVideoActivity;
import com.byazt.iv.j;
import com.byazt.iv.x;
import com.byazt.jm.eb;
import com.byazt.od.st;
import com.byazt.qc.SSWebView;
import com.byazt.rj.RewardLpBottomView;
import com.byazt.rv.ix;
import com.byazt.tmb.ez;
import com.byazt.tmb.zw;
import com.byazt.yt.PlayableEndcardFrameLayout;

@st(st = {0, 1, 1261, 1633})
@SuppressLint({"ViewConstructor"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class CommonEndCardFrameLayout extends AbstractEndCardFrameLayout {
    public FrameLayout eb;
    public SSWebView k;
    public SSWebView l;
    public PlayableEndcardFrameLayout mi;
    public RewardLpBottomView re;

    public CommonEndCardFrameLayout(TTBaseVideoActivity tTBaseVideoActivity, zw zwVar) {
        super(tTBaseVideoActivity, zwVar);
    }

    private void k() {
        SSWebView sSWebView = new SSWebView(this.st);
        sSWebView.setMaterialMeta(j.st(this.ix));
        sSWebView.setId(2114387859);
        sSWebView.setLayerType(2, null);
        sSWebView.setVisibility(4);
        this.k = sSWebView;
        this.mi.addView(sSWebView, 0, new FrameLayout.LayoutParams(-1, -1));
    }

    private void l() {
        SSWebView sSWebView = new SSWebView(this.st);
        sSWebView.setMaterialMeta(j.st(this.ix));
        sSWebView.setId(2114387697);
        sSWebView.setLayerType(2, null);
        sSWebView.setVisibility(4);
        this.l = sSWebView;
        addView(sSWebView, 0, new FrameLayout.LayoutParams(-1, -1));
    }

    @Override // com.byazt.zv.AbstractEndCardFrameLayout
    public SSWebView getEndCardWebView() {
        if (this.l == null) {
            l();
        }
        return this.l;
    }

    @Override // com.byazt.zv.AbstractEndCardFrameLayout
    public SSWebView getPlayableWebView() {
        if (this.k == null) {
            k();
        }
        return this.k;
    }

    @Override // com.byazt.zv.AbstractEndCardFrameLayout
    public FrameLayout getVideoArea() {
        return this.eb;
    }

    @Override // com.byazt.zv.AbstractEndCardFrameLayout
    public void ix() {
        super.ix();
        RewardLpBottomView rewardLpBottomView = this.re;
        if (rewardLpBottomView != null) {
            rewardLpBottomView.ix();
        }
    }

    @Override // com.byazt.zv.AbstractEndCardFrameLayout
    public void setClickListener(ix ixVar) {
    }

    @Override // com.byazt.zv.AbstractEndCardFrameLayout
    public void st() {
        setId(2114387542);
        if (!TextUtils.isEmpty(ez.lg(this.ix)) || !jf.ix().qh()) {
            l();
        }
        LinearLayout linearLayout = new LinearLayout(this.st);
        linearLayout.setId(2114387541);
        linearLayout.setOrientation(1);
        PlayableEndcardFrameLayout playableEndcardFrameLayout = new PlayableEndcardFrameLayout(this.st);
        this.mi = playableEndcardFrameLayout;
        playableEndcardFrameLayout.setId(2114387675);
        if (x.ix(this.ix)) {
            k();
        }
        FrameLayout frameLayout = new FrameLayout(this.st);
        frameLayout.setId(2114387919);
        frameLayout.setVisibility(8);
        this.mi.addView(frameLayout, new FrameLayout.LayoutParams(-1, -1));
        View ix = eb.ix(this.st);
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{-2236963, -1});
        gradientDrawable.setShape(0);
        ix.setBackground(gradientDrawable);
        this.mi.addView(ix, new FrameLayout.LayoutParams(-1, -1));
        RewardLpBottomView rewardLpBottomView = new RewardLpBottomView(this.st);
        rewardLpBottomView.setId(2114387824);
        rewardLpBottomView.setVisibility(8);
        this.re = rewardLpBottomView;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        layoutParams.gravity = 80;
        this.mi.addView(rewardLpBottomView, layoutParams);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, 0);
        layoutParams2.weight = 1.0f;
        linearLayout.addView(this.mi, layoutParams2);
        addView(linearLayout, new FrameLayout.LayoutParams(-1, -1));
        FrameLayout frameLayout2 = new FrameLayout(this.st);
        frameLayout2.setId(2114387798);
        frameLayout2.setBackgroundColor(0);
        frameLayout2.setVisibility(8);
        addView(frameLayout2, new FrameLayout.LayoutParams(-1, -1));
        this.eb = frameLayout2;
    }
}
