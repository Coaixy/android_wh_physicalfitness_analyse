package com.scwang.smart.refresh.horizontal;

import android.animation.ValueAnimator;
import android.view.View;
import android.widget.AbsListView;
import androidx.annotation.NonNull;
import com.scwang.smart.refresh.layout.util.SmartUtil;
import com.scwang.smart.refresh.layout.wrapper.RefreshContentWrapper;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class RefreshContentHorizontal extends RefreshContentWrapper {
    public RefreshContentHorizontal(@NonNull View view) {
        super(view);
    }

    @Override // com.scwang.smart.refresh.layout.wrapper.RefreshContentWrapper, android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
        try {
            View view = this.mScrollableView;
            if (view instanceof AbsListView) {
                SmartUtil.scrollListBy((AbsListView) view, intValue - this.mLastSpinner);
            } else {
                view.scrollBy(intValue - this.mLastSpinner, 0);
            }
        } catch (Throwable unused) {
        }
        this.mLastSpinner = intValue;
    }

    @Override // com.scwang.smart.refresh.layout.wrapper.RefreshContentWrapper, com.scwang.smart.refresh.layout.api.RefreshContent
    public ValueAnimator.AnimatorUpdateListener scrollContentWhenFinished(int i) {
        View view = this.mScrollableView;
        if (view == null || i == 0) {
            return null;
        }
        if ((i >= 0 || !ScrollBoundaryHorizontal.canScrollRight(view)) && (i <= 0 || !ScrollBoundaryHorizontal.canScrollLeft(this.mScrollableView))) {
            return null;
        }
        this.mLastSpinner = i;
        return this;
    }
}
