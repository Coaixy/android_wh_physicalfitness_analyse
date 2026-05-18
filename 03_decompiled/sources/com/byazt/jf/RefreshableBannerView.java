package com.byazt.jf;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import androidx.annotation.UiThread;
import com.byazt.orw.ix;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;

@com.byazt.od.st(st = {0, 1, 145, MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_PARAM_SEND_OUTLET_TIME})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class RefreshableBannerView extends FrameLayout {
    public final ViewTreeObserver.OnScrollChangedListener eb;
    public boolean ix;
    public final Rect k;
    public boolean l;
    public st re;
    public boolean st;

    public interface st {
        void st(boolean z);
    }

    public RefreshableBannerView(Context context) {
        super(context);
        this.st = true;
        this.ix = true;
        this.l = true;
        this.k = new Rect();
        this.eb = new ViewTreeObserver.OnScrollChangedListener() { // from class: com.byazt.jf.RefreshableBannerView.1
            @Override // android.view.ViewTreeObserver.OnScrollChangedListener
            public void onScrollChanged() {
                RefreshableBannerView refreshableBannerView = RefreshableBannerView.this;
                refreshableBannerView.ix = refreshableBannerView.getGlobalVisibleRect(refreshableBannerView.k);
                RefreshableBannerView refreshableBannerView2 = RefreshableBannerView.this;
                refreshableBannerView2.st(refreshableBannerView2.ix);
            }
        };
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        getViewTreeObserver().addOnScrollChangedListener(this.eb);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getViewTreeObserver().removeOnScrollChangedListener(this.eb);
    }

    @Override // android.view.View
    public void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
        boolean z = i == 0;
        this.st = z;
        st(z);
    }

    public void setVisibilityChangeListener(st stVar) {
        this.re = stVar;
    }

    @UiThread
    public void st(View view) {
        view.setTranslationX(getWidth());
        addView(view);
        ObjectAnimator.ofFloat(view, "translationX", 0.0f).setDuration(250L).start();
        if (getChildCount() > 1) {
            ObjectAnimator duration = ObjectAnimator.ofFloat(getChildAt(0), "translationX", -getWidth()).setDuration(250L);
            duration.addListener(new AnimatorListenerAdapter() { // from class: com.byazt.jf.RefreshableBannerView.2
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    if (RefreshableBannerView.this.getChildCount() > 1) {
                        RefreshableBannerView.this.removeViewAt(0);
                        ix.st("TMe", "--==-- after remove, view count: " + RefreshableBannerView.this.getChildCount());
                    }
                }
            });
            duration.start();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void st(boolean z) {
        boolean z2 = this.st && this.ix;
        if (z) {
            if (!z2 || this.l) {
                return;
            }
            this.l = true;
            st stVar = this.re;
            if (stVar != null) {
                stVar.st(true);
                return;
            }
            return;
        }
        if (z2 || !this.l) {
            return;
        }
        this.l = false;
        st stVar2 = this.re;
        if (stVar2 != null) {
            stVar2.st(false);
        }
    }
}
