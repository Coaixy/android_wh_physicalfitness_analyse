package com.byazt.rj;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.byazt.od.st;
import com.byazt.tmb.q;
import com.byazt.tmb.zw;
import com.byazt.yt.SlideUpLoadMoreArrow;
import com.google.android.exoplayer2.trackselection.AdaptiveTrackSelection;

@st(st = {0, 1, AdaptiveTrackSelection.DEFAULT_MAX_HEIGHT_TO_DISCARD, 1319})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class RewardLpBottomView extends LinearLayout {
    public SlideUpLoadMoreArrow ix;
    public RewardLandingPageAppInfoView l;
    public boolean st;

    public RewardLpBottomView(Context context) {
        super(context);
        this.st = false;
    }

    private void k() {
        if (this.l == null) {
            return;
        }
        getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.byazt.rj.RewardLpBottomView.1
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                RewardLpBottomView.this.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                if (RewardLpBottomView.this.l == null) {
                    return;
                }
                int measuredHeight = RewardLpBottomView.this.l.getMeasuredHeight();
                View findViewById = RewardLpBottomView.this.getRootView().findViewById(2114387658);
                if (findViewById == null) {
                    return;
                }
                ViewGroup.LayoutParams layoutParams = findViewById.getLayoutParams();
                if (layoutParams instanceof FrameLayout.LayoutParams) {
                    FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
                    layoutParams2.leftMargin = 0;
                    layoutParams2.bottomMargin = measuredHeight;
                    findViewById.setLayoutParams(layoutParams2);
                }
            }
        });
    }

    private void l() {
        this.ix = new SlideUpLoadMoreArrow(getContext(), this.st ? 12 : 48, false);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 1;
        addView(this.ix, layoutParams);
    }

    public void ix() {
        SlideUpLoadMoreArrow slideUpLoadMoreArrow;
        if (getVisibility() == 0 && (slideUpLoadMoreArrow = this.ix) != null) {
            slideUpLoadMoreArrow.ix();
            this.ix.setVisibility(8);
        }
    }

    public void setDownLoadClickListener(View.OnClickListener onClickListener) {
        RewardLandingPageAppInfoView rewardLandingPageAppInfoView = this.l;
        if (rewardLandingPageAppInfoView == null || onClickListener == null) {
            return;
        }
        rewardLandingPageAppInfoView.setDownLoadClickListener(onClickListener);
    }

    public void st(zw zwVar, String str) {
        if (zwVar == null) {
            return;
        }
        this.st = st(zwVar);
        l();
        if (!q.l(zwVar)) {
            ix(zwVar, str);
        }
        setOrientation(1);
        setVisibility(8);
        setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{0, -2013265920}));
    }

    private void ix(zw zwVar, String str) {
        if (this.st) {
            RewardLandingPageAppInfoView rewardLandingPageAppInfoView = new RewardLandingPageAppInfoView(getContext());
            this.l = rewardLandingPageAppInfoView;
            rewardLandingPageAppInfoView.st(zwVar, str);
            addView(this.l, new LinearLayout.LayoutParams(-2, -2));
        }
    }

    private boolean st(zw zwVar) {
        return zwVar.hb() == 4;
    }

    public void st() {
        if (getVisibility() == 0) {
            return;
        }
        setVisibility(0);
        SlideUpLoadMoreArrow slideUpLoadMoreArrow = this.ix;
        if (slideUpLoadMoreArrow != null) {
            slideUpLoadMoreArrow.st();
        }
        k();
    }
}
