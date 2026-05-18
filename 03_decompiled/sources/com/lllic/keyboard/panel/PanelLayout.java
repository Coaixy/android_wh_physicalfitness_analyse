package com.lllic.keyboard.panel;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.widget.FrameLayout;
import com.huawei.openalliance.ad.constant.br;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005B\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bB!\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0002\u0010\u000bJ \u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u001d\u001a\u00020\n2\u0006\u0010\u001c\u001a\u00020\u000f2\u0006\u0010 \u001a\u00020\u000fH\u0002J\u0018\u0010!\u001a\u00020\u001e2\u0006\u0010\u001d\u001a\u00020\n2\u0006\u0010 \u001a\u00020\u000fH\u0016J\u0018\u0010\"\u001a\u00020\u001e2\u0006\u0010\u001d\u001a\u00020\n2\u0006\u0010 \u001a\u00020\u000fH\u0016J@\u0010#\u001a\u00020\u001e26\u0010\u0018\u001a2\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(\u001c\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(\u001d\u0012\u0004\u0012\u00020\u001e0\u0019H\u0016J\u0018\u0010$\u001a\u00020\u001e2\u0006\u0010\u001d\u001a\u00020\n2\u0006\u0010 \u001a\u00020\u000fH\u0016R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u000e\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0016\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0011\"\u0004\b\u0017\u0010\u0013R@\u0010\u0018\u001a4\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(\u001c\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(\u001d\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u0019X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006%"}, d2 = {"Lcom/lllic/keyboard/panel/PanelLayout;", "Landroid/widget/FrameLayout;", "Lcom/lllic/keyboard/panel/IPanelLayout;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "duration", "", "enableChangeAnim", "", "getEnableChangeAnim", "()Z", "setEnableChangeAnim", "(Z)V", "interpolator", "Landroid/view/animation/Interpolator;", "isInvisibleChild", "setInvisibleChild", br.f.s, "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", br.b.V, "height", "", "changePanelHeight", "notifyListener", "closePanel", "placeHolderOnKeyBoardShow", "setOnKeyBoardPanelShowDelayListener", "showPanel", "keyboard_release"}, k = 1, mv = {1, 1, 15})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class PanelLayout extends FrameLayout implements IPanelLayout {
    private HashMap _$_findViewCache;
    private long duration;
    private boolean enableChangeAnim;
    private Interpolator interpolator;
    private boolean isInvisibleChild;
    private Function2<? super Boolean, ? super Integer, Unit> listener;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PanelLayout(@NotNull Context context) {
        super(context);
        Intrinsics.checkParameterIsNotNull(context, "context");
        this.enableChangeAnim = true;
        this.duration = 300L;
        this.interpolator = new AccelerateDecelerateInterpolator();
        this.isInvisibleChild = true;
    }

    private final void changePanelHeight(final int height, final boolean show, final boolean notifyListener) {
        if (!this.enableChangeAnim) {
            getLayoutParams().height = height;
            requestLayout();
            return;
        }
        ValueAnimator valueAnimator = new ValueAnimator();
        valueAnimator.setIntValues(getLayoutParams().height, height);
        valueAnimator.setDuration(this.duration);
        valueAnimator.setInterpolator(this.interpolator);
        valueAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.lllic.keyboard.panel.PanelLayout$changePanelHeight$1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator it) {
                ViewGroup.LayoutParams layoutParams = PanelLayout.this.getLayoutParams();
                Intrinsics.checkExpressionValueIsNotNull(it, "it");
                Object animatedValue = it.getAnimatedValue();
                if (animatedValue == null) {
                    throw new TypeCastException("null cannot be cast to non-null type kotlin.Int");
                }
                layoutParams.height = ((Integer) animatedValue).intValue();
                PanelLayout.this.requestLayout();
            }
        });
        valueAnimator.addListener(new Animator.AnimatorListener() { // from class: com.lllic.keyboard.panel.PanelLayout$changePanelHeight$$inlined$doOnEnd$1
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(@NotNull Animator animator) {
                Intrinsics.checkParameterIsNotNull(animator, "animator");
            }

            /* JADX WARN: Code restructure failed: missing block: B:3:0x0009, code lost:
            
                r3 = r2.this$0.listener;
             */
            @Override // android.animation.Animator.AnimatorListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public void onAnimationEnd(@org.jetbrains.annotations.NotNull android.animation.Animator r3) {
                /*
                    r2 = this;
                    java.lang.String r0 = "animator"
                    kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(r3, r0)
                    boolean r3 = r2
                    if (r3 == 0) goto L23
                    com.lllic.keyboard.panel.PanelLayout r3 = com.lllic.keyboard.panel.PanelLayout.this
                    kotlin.jvm.functions.Function2 r3 = com.lllic.keyboard.panel.PanelLayout.access$getListener$p(r3)
                    if (r3 == 0) goto L23
                    boolean r0 = r3
                    java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
                    int r1 = r4
                    java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
                    java.lang.Object r3 = r3.invoke(r0, r1)
                    kotlin.Unit r3 = (kotlin.Unit) r3
                L23:
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.lllic.keyboard.panel.PanelLayout$changePanelHeight$$inlined$doOnEnd$1.onAnimationEnd(android.animation.Animator):void");
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(@NotNull Animator animator) {
                Intrinsics.checkParameterIsNotNull(animator, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(@NotNull Animator animator) {
                Intrinsics.checkParameterIsNotNull(animator, "animator");
            }
        });
        valueAnimator.start();
    }

    public void _$_clearFindViewByIdCache() {
        HashMap hashMap = this._$_findViewCache;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    public View _$_findCachedViewById(int i) {
        if (this._$_findViewCache == null) {
            this._$_findViewCache = new HashMap();
        }
        View view = (View) this._$_findViewCache.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this._$_findViewCache.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    @Override // com.lllic.keyboard.panel.IPanelLayout
    public void closePanel(int height, boolean notifyListener) {
        changePanelHeight(0, false, notifyListener);
    }

    public final boolean getEnableChangeAnim() {
        return this.enableChangeAnim;
    }

    /* renamed from: isInvisibleChild, reason: from getter */
    public final boolean getIsInvisibleChild() {
        return this.isInvisibleChild;
    }

    @Override // com.lllic.keyboard.panel.IPanelLayout
    public void placeHolderOnKeyBoardShow(int height, boolean notifyListener) {
        if (getVisibility() == 8) {
            setVisibility(4);
        }
        if (this.isInvisibleChild) {
            int childCount = getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = getChildAt(i);
                if (childAt != null) {
                    childAt.setVisibility(4);
                }
            }
        } else {
            setVisibility(4);
        }
        this.interpolator = new DecelerateInterpolator();
        this.duration = 150L;
        changePanelHeight(height, true, notifyListener);
    }

    public final void setEnableChangeAnim(boolean z) {
        this.enableChangeAnim = z;
    }

    public final void setInvisibleChild(boolean z) {
        this.isInvisibleChild = z;
    }

    @Override // com.lllic.keyboard.panel.IPanelLayout
    public void setOnKeyBoardPanelShowDelayListener(@NotNull Function2<? super Boolean, ? super Integer, Unit> listener) {
        Intrinsics.checkParameterIsNotNull(listener, "listener");
        this.listener = listener;
    }

    @Override // com.lllic.keyboard.panel.IPanelLayout
    public void showPanel(int height, boolean notifyListener) {
        setVisibility(0);
        if (this.isInvisibleChild) {
            int childCount = getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = getChildAt(i);
                if (childAt != null) {
                    childAt.setVisibility(0);
                }
            }
        } else {
            setVisibility(0);
        }
        this.duration = 200L;
        this.interpolator = new AccelerateDecelerateInterpolator();
        changePanelHeight(height, true, notifyListener);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PanelLayout(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkParameterIsNotNull(context, "context");
        this.enableChangeAnim = true;
        this.duration = 300L;
        this.interpolator = new AccelerateDecelerateInterpolator();
        this.isInvisibleChild = true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PanelLayout(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkParameterIsNotNull(context, "context");
        this.enableChangeAnim = true;
        this.duration = 300L;
        this.interpolator = new AccelerateDecelerateInterpolator();
        this.isInvisibleChild = true;
    }
}
