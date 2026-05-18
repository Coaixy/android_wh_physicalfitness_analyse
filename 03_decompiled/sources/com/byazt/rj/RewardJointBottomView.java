package com.byazt.rj;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.byazt.es.k;
import com.byazt.es.l;
import com.byazt.iv.j;
import com.byazt.od.st;
import com.byazt.qc.SSWebView;
import com.byazt.tmb.zw;
import com.byazt.yt.SlideUpLoadMoreArrow;
import com.google.android.exoplayer2.trackselection.AdaptiveTrackSelection;

@st(st = {0, 1, AdaptiveTrackSelection.DEFAULT_MAX_HEIGHT_TO_DISCARD, 1030})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class RewardJointBottomView extends FrameLayout implements l {
    public boolean dm;
    public k eb;
    public int[] ix;
    public SSWebView k;
    public int[] l;
    public boolean lg;
    public final SlideUpLoadMoreArrow m;
    public View.OnClickListener mi;
    public int re;
    public float st;

    public RewardJointBottomView(Context context, zw zwVar) {
        super(context);
        this.ix = new int[2];
        this.l = new int[2];
        this.re = 0;
        this.dm = false;
        this.lg = false;
        SSWebView sSWebView = new SSWebView(context);
        this.k = sSWebView;
        sSWebView.setMaterialMeta(j.st(zwVar));
        this.k.setWebViewClient(null);
        addView(this.k, new ViewGroup.LayoutParams(-1, -1));
        this.k.setOnScrollChangeListener(new View.OnScrollChangeListener() { // from class: com.byazt.rj.RewardJointBottomView.1
            @Override // android.view.View.OnScrollChangeListener
            public void onScrollChange(View view, int i, int i2, int i3, int i4) {
                if (Math.abs((RewardJointBottomView.this.k.getWebView().getHeight() + RewardJointBottomView.this.k.getWebView().getScrollY()) - (RewardJointBottomView.this.k.getWebView().getContentHeight() * RewardJointBottomView.this.k.getWebView().getScale())) >= 10.0f) {
                    RewardJointBottomView.this.dm = false;
                } else {
                    if (RewardJointBottomView.this.dm) {
                        return;
                    }
                    RewardJointBottomView.this.dm = true;
                }
            }
        });
        getScrollingChildHelper().st(true);
        SlideUpLoadMoreArrow slideUpLoadMoreArrow = new SlideUpLoadMoreArrow(getContext(), 36, true);
        this.m = slideUpLoadMoreArrow;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        layoutParams.gravity = 81;
        addView(slideUpLoadMoreArrow, layoutParams);
        slideUpLoadMoreArrow.st();
    }

    private k getScrollingChildHelper() {
        if (this.eb == null) {
            this.eb = new k(this);
        }
        return this.eb;
    }

    @Override // android.view.View
    public boolean dispatchNestedFling(float f, float f2, boolean z) {
        return super.dispatchNestedFling(f, f2, z);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreFling(float f, float f2) {
        return super.dispatchNestedPreFling(f, f2);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        View.OnClickListener onClickListener;
        int action = motionEvent.getAction();
        if (action == 0) {
            this.re = 0;
            this.st = motionEvent.getY();
            st(2, 0);
            this.lg = this.dm;
        } else if (action != 1) {
            if (action == 2) {
                float y = motionEvent.getY() - this.st;
                if (y < 0.0f) {
                    st();
                    if (st(0, (int) y, this.ix, this.l, 0)) {
                        y -= this.ix[1];
                    }
                    this.re += st((int) ((Math.floor((double) Math.abs(y)) != 0.0d ? y : 0.0f) - this.re));
                } else {
                    int i = (int) (y - this.re);
                    int st = st(i);
                    this.re += st;
                    st(0, i - st, this.ix, this.l, 0);
                }
            }
        } else if (this.lg && this.st - motionEvent.getY() > 100.0f && (onClickListener = this.mi) != null) {
            onClickListener.onClick(this);
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public SSWebView getWebView() {
        return this.k;
    }

    public void setClickListener(View.OnClickListener onClickListener) {
        this.mi = onClickListener;
    }

    public void ix() {
        st();
    }

    public void st(String str) {
        this.k.loadUrl(str);
    }

    public boolean st(int i, int i2) {
        return getScrollingChildHelper().ix(0);
    }

    public boolean st(int i, int i2, int[] iArr, int[] iArr2, int i3) {
        return getScrollingChildHelper().st(i, i2, iArr, iArr2, i3);
    }

    public int st(int i) {
        if (i < 0) {
            return (int) (-Math.abs(Math.min(this.k.getWebView().getContentHeight() - (this.k.getWebView().getHeight() + this.k.getWebView().getScrollY()), -i)));
        }
        if (i > 0) {
            return Math.min(this.k.getWebView().getScrollY(), i);
        }
        return 0;
    }

    public void st() {
        SlideUpLoadMoreArrow slideUpLoadMoreArrow = this.m;
        if (slideUpLoadMoreArrow != null) {
            slideUpLoadMoreArrow.setVisibility(8);
            this.m.ix();
        }
    }
}
