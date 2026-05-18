package com.kwad.components.core.innerEc.live.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.NestedScrollingParent2;
import androidx.core.view.NestedScrollingParentHelper;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class OverScrollLayout extends FrameLayout implements NestedScrollingParent2 {
    private boolean ZP;
    private boolean ZQ;
    private boolean ZR;
    private a ZS;
    private b ZU;
    public com.kwad.components.core.innerEc.live.widget.a<ScrollState> ZV;
    private OverScrollType ZW;
    private ValueAnimator lP;
    private final NestedScrollingParentHelper mNestedScrollingParentHelper;

    public enum OverScrollType {
        ONLY_UP_DRAG,
        ONLY_DOWN_DRAG,
        BOTH_UP_AND_DOWN_DRAG,
        NONE;

        public final boolean isDownDragEnable() {
            return this == ONLY_DOWN_DRAG || this == BOTH_UP_AND_DOWN_DRAG;
        }

        public final boolean isUpDragEnable() {
            return this == ONLY_UP_DRAG || this == BOTH_UP_AND_DOWN_DRAG;
        }
    }

    public enum ScrollState {
        START_REFRESHING,
        REFRESHING,
        SCROLL_UP,
        SCROLL_DOWN,
        START_LOAD_MORE,
        LOADING_MORE
    }

    public interface a {
    }

    public interface b {
        boolean tj();
    }

    public OverScrollLayout(@NonNull Context context) {
        super(context);
        this.ZP = false;
        this.ZQ = false;
        this.ZV = com.kwad.components.core.innerEc.live.widget.a.h(null);
        this.ZW = OverScrollType.BOTH_UP_AND_DOWN_DRAG;
        this.mNestedScrollingParentHelper = new NestedScrollingParentHelper(this);
    }

    private void A(@NonNull final View view) {
        float translationY = view.getTranslationY();
        ti();
        final boolean z = translationY < 0.0f;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(c(view, translationY), 0.0f);
        this.lP = ofFloat;
        ofFloat.setDuration(300L);
        this.lP.setInterpolator(new DecelerateInterpolator());
        this.lP.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.kwad.components.core.innerEc.live.widget.OverScrollLayout.1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                Float f = (Float) valueAnimator.getAnimatedValue();
                OverScrollLayout overScrollLayout = OverScrollLayout.this;
                View view2 = view;
                overScrollLayout.k(view2, OverScrollLayout.a(overScrollLayout, view2, f.floatValue()) * (z ? -1 : 1));
            }
        });
        this.lP.addListener(new AnimatorListenerAdapter() { // from class: com.kwad.components.core.innerEc.live.widget.OverScrollLayout.2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                OverScrollLayout.this.k(view, 0);
            }
        });
        this.lP.start();
    }

    public static /* synthetic */ int a(OverScrollLayout overScrollLayout, View view, float f) {
        return b(view, f);
    }

    private static int b(@NonNull View view, float f) {
        float height = view.getHeight();
        float f2 = 1.8f * height;
        return (int) (height - ((f2 * height) / (Math.abs(f) + f2)));
    }

    private static int c(@NonNull View view, float f) {
        float height = view.getHeight();
        float f2 = 1.8f * height;
        return (int) (((f2 * height) / (height - Math.abs(f))) - f2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k(@NonNull View view, int i) {
        view.setTranslationY(i);
    }

    private void ti() {
        ValueAnimator valueAnimator = this.lP;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.lP.removeAllListeners();
        }
    }

    @Override // android.view.View
    public boolean canScrollVertically(int i) {
        return this.ZW.isDownDragEnable() ? i < 0 : this.ZW.isUpDragEnable() && i > 0;
    }

    public boolean getIsNeedControlBounceBack() {
        return this.ZR;
    }

    @Override // android.view.ViewGroup, androidx.core.view.NestedScrollingParent
    public int getNestedScrollAxes() {
        return 0;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ti();
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public boolean onNestedFling(@NonNull View view, float f, float f2, boolean z) {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public boolean onNestedPreFling(@NonNull View view, float f, float f2) {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public void onNestedPreScroll(@NonNull View view, int i, int i2, @NonNull int[] iArr) {
        onNestedPreScroll(view, i, i2, iArr, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public void onNestedScroll(@NonNull View view, int i, int i2, int i3, int i4) {
        onNestedScroll(view, i, i2, i3, i4, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public void onNestedScrollAccepted(@NonNull View view, @NonNull View view2, int i) {
        onNestedScrollAccepted(view, view2, i, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public boolean onStartNestedScroll(@NonNull View view, @NonNull View view2, int i) {
        return onStartNestedScroll(view, view2, i, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public void onStopNestedScroll(@NonNull View view) {
        onStopNestedScroll(view, 0);
    }

    public void setEnableOverScroll(boolean z) {
        setOverScrollMode(z ? 0 : 2);
    }

    public void setIsNeedControlBounceBack(boolean z) {
        this.ZR = z;
    }

    public void setOnTargetViewOffsetListener(@Nullable a aVar) {
        this.ZS = aVar;
    }

    public void setOnTargetViewStopListener(@Nullable b bVar) {
        this.ZU = bVar;
    }

    public void setOverScrollType(OverScrollType overScrollType) {
        this.ZW = overScrollType;
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public void onNestedPreScroll(@NonNull View view, int i, int i2, @NonNull int[] iArr, int i3) {
        int translationY = (int) view.getTranslationY();
        if (translationY > 0 && i2 > 0) {
            if (translationY - i2 <= 0) {
                i2 = translationY;
            }
            iArr[1] = i2;
            k(view, translationY - i2);
            return;
        }
        if (translationY >= 0 || i2 >= 0) {
            return;
        }
        if (translationY - i2 >= 0) {
            i2 = translationY;
        }
        iArr[1] = i2;
        k(view, translationY - i2);
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public void onNestedScroll(@NonNull View view, int i, int i2, int i3, int i4, int i5) {
        a(view, i2, i4, i5, new int[2]);
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public void onNestedScrollAccepted(@NonNull View view, @NonNull View view2, int i, int i2) {
        this.mNestedScrollingParentHelper.onNestedScrollAccepted(view, view2, i, i2);
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public boolean onStartNestedScroll(@NonNull View view, @NonNull View view2, int i, int i2) {
        this.ZP = this.ZP || i2 == 0;
        this.ZQ = this.ZQ || i2 == 1;
        return (i & 2) != 0;
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public void onStopNestedScroll(@NonNull View view, int i) {
        this.mNestedScrollingParentHelper.onStopNestedScroll(view, i);
        if (i == 0) {
            this.ZP = false;
        }
        if (i == 1) {
            this.ZQ = false;
        }
        if (this.ZP || this.ZQ || view.getTranslationY() == 0.0f) {
            return;
        }
        if (!this.ZR) {
            A(view);
            return;
        }
        b bVar = this.ZU;
        if (bVar != null) {
            view.getTranslationY();
            if (bVar.tj()) {
                return;
            }
        }
        A(view);
    }

    private void a(@NonNull View view, int i, int i2, int i3, @NonNull int[] iArr) {
        if (i3 != 0) {
            return;
        }
        int translationY = (int) view.getTranslationY();
        if (translationY == 0) {
            if (i2 < 0) {
                this.ZV.onNext(ScrollState.START_REFRESHING);
            } else if (i2 != 0) {
                this.ZV.onNext(ScrollState.START_LOAD_MORE);
            } else if (i >= 0) {
                this.ZV.onNext(ScrollState.SCROLL_DOWN);
            } else {
                this.ZV.onNext(ScrollState.SCROLL_UP);
            }
        } else if (translationY > 0) {
            this.ZV.onNext(ScrollState.REFRESHING);
        } else {
            this.ZV.onNext(ScrollState.LOADING_MORE);
        }
        if (translationY >= 0 && i2 < 0) {
            if (this.ZW.isDownDragEnable()) {
                iArr[1] = i2;
                k(view, b(view, (-c(view, translationY)) + i2));
                return;
            } else {
                getParent().requestDisallowInterceptTouchEvent(false);
                return;
            }
        }
        if (translationY > 0 || i2 <= 0) {
            return;
        }
        if (this.ZW.isUpDragEnable()) {
            iArr[1] = i2;
            k(view, -b(view, c(view, translationY) + i2));
        } else {
            getParent().requestDisallowInterceptTouchEvent(false);
        }
    }

    public OverScrollLayout(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.ZP = false;
        this.ZQ = false;
        this.ZV = com.kwad.components.core.innerEc.live.widget.a.h(null);
        this.ZW = OverScrollType.BOTH_UP_AND_DOWN_DRAG;
        this.mNestedScrollingParentHelper = new NestedScrollingParentHelper(this);
    }

    public OverScrollLayout(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.ZP = false;
        this.ZQ = false;
        this.ZV = com.kwad.components.core.innerEc.live.widget.a.h(null);
        this.ZW = OverScrollType.BOTH_UP_AND_DOWN_DRAG;
        this.mNestedScrollingParentHelper = new NestedScrollingParentHelper(this);
    }
}
