package com.byazt.ksu;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.byazt.aji.NativeExpressView;
import com.byazt.iv.tp;
import com.byazt.tmb.zw;

@com.byazt.od.st(st = {0, 1, 24, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st extends FrameLayout {
    public int dm;
    public com.byazt.cy.ix eb;
    public NativeExpressView ix;
    public zw k;
    public NativeExpressView l;
    public boolean lg;
    public String m;
    public com.byazt.ob.l mi;
    public com.byazt.aji.st re;
    public final Context st;

    public st(Context context, zw zwVar, com.byazt.cy.ix ixVar) {
        super(context);
        this.m = "banner_ad";
        this.st = context;
        this.k = zwVar;
        this.eb = ixVar;
        st();
    }

    private ObjectAnimator ix(NativeExpressView nativeExpressView) {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(nativeExpressView, "translationX", getWidth(), 0.0f);
        ofFloat.addListener(new Animator.AnimatorListener() { // from class: com.byazt.ksu.st.3
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                st.this.lg = false;
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
            }
        });
        return ofFloat;
    }

    public void eb() {
        NativeExpressView nativeExpressView = this.ix;
        if (nativeExpressView != null) {
            nativeExpressView.e();
        }
    }

    public NativeExpressView getCurView() {
        return this.ix;
    }

    public NativeExpressView getNextView() {
        return this.l;
    }

    public void k() {
        NativeExpressView nativeExpressView = this.ix;
        if (nativeExpressView != null) {
            removeView(nativeExpressView);
            this.ix.sl();
            this.ix = null;
        }
        NativeExpressView nativeExpressView2 = this.l;
        if (nativeExpressView2 != null) {
            removeView(nativeExpressView2);
            this.l.sl();
            this.l = null;
        }
    }

    public void l() {
        NativeExpressView nativeExpressView = this.l;
        if (nativeExpressView != null) {
            nativeExpressView.e();
        }
    }

    public void re() {
        if (this.lg || this.l == null || this.ix == null) {
            return;
        }
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.play(st(this.ix)).with(ix(this.l));
        animatorSet.setDuration(this.dm).start();
        tp.st((View) this.l, 0);
        this.lg = true;
        NativeExpressView nativeExpressView = this.ix;
        this.ix = this.l;
        this.l = nativeExpressView;
        if (nativeExpressView != null) {
            removeView(nativeExpressView);
            this.l.sl();
            this.l = null;
        }
    }

    public void setDuration(int i) {
        this.dm = i;
    }

    public void setExpressInteractionListener(com.byazt.aji.st stVar) {
        this.re = stVar;
        NativeExpressView nativeExpressView = this.ix;
        if (nativeExpressView != null) {
            nativeExpressView.setExpressInteractionListener(new com.byazt.aji.st() { // from class: com.byazt.ksu.st.2
                @Override // com.byazt.aji.st
                public void st(View view, int i) {
                    st stVar2 = st.this;
                    com.byazt.aji.st stVar3 = stVar2.re;
                    if (stVar3 != null) {
                        stVar3.st(stVar2, i);
                    }
                }

                @Override // com.byazt.aji.st
                public void st(View view, String str, int i) {
                    st stVar2 = st.this;
                    com.byazt.aji.st stVar3 = stVar2.re;
                    if (stVar3 != null) {
                        stVar3.st(stVar2, str, i);
                    }
                }

                @Override // com.byazt.aji.st
                public void st(View view, float f, float f2) {
                    if (!(view instanceof NativeExpressView) || !((NativeExpressView) view).g()) {
                        st.this.st(f, f2);
                    }
                    st stVar2 = st.this;
                    com.byazt.aji.st stVar3 = stVar2.re;
                    if (stVar3 != null) {
                        stVar3.st(stVar2, f, f2);
                    }
                }
            });
        }
    }

    public void setVideoAdListener(com.byazt.ob.l lVar) {
        this.mi = lVar;
    }

    public void st() {
        NativeExpressView nativeExpressView = new NativeExpressView(this.st, this.k, this.eb, this.m);
        this.ix = nativeExpressView;
        addView(nativeExpressView, new ViewGroup.LayoutParams(-1, -1));
    }

    public void st(zw zwVar, com.byazt.cy.ix ixVar) {
        NativeExpressView nativeExpressView = new NativeExpressView(this.st, zwVar, ixVar, this.m);
        this.l = nativeExpressView;
        nativeExpressView.setExpressInteractionListener(new com.byazt.aji.st() { // from class: com.byazt.ksu.st.1
            @Override // com.byazt.aji.st
            public void st(View view, int i) {
                st stVar = st.this;
                com.byazt.aji.st stVar2 = stVar.re;
                if (stVar2 != null) {
                    stVar2.st(stVar, i);
                }
            }

            @Override // com.byazt.aji.st
            public void st(View view, float f, float f2) {
                st.this.st(f, f2);
                st.this.re();
            }
        });
        tp.st((View) this.l, 8);
        addView(this.l, new ViewGroup.LayoutParams(-1, -1));
    }

    public boolean ix() {
        return this.l != null;
    }

    public void st(float f, float f2) {
        int l = tp.l(this.st, f);
        int l2 = tp.l(this.st, f2);
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new ViewGroup.LayoutParams(l, l2);
        }
        layoutParams.width = l;
        layoutParams.height = l2;
        setLayoutParams(layoutParams);
    }

    private ObjectAnimator st(NativeExpressView nativeExpressView) {
        return ObjectAnimator.ofFloat(nativeExpressView, "translationX", 0.0f, -getWidth());
    }
}
