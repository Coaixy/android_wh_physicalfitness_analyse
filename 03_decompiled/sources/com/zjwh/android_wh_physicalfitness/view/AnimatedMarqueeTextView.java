package com.zjwh.android_wh_physicalfitness.view;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import com.baidu.mobads.sdk.api.IAdInterListener;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.view.AnimatedMarqueeTextView;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 <2\u00020\u0001:\u0001<B%\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\b\u0010\u001a\u001a\u00020\u001bH\u0002J\b\u0010\u001c\u001a\u00020\u001bH\u0002J\b\u0010\u001d\u001a\u00020\u001bH\u0002J\u0006\u0010\u001e\u001a\u00020\u0010J\b\u0010\u001f\u001a\u00020\u001bH\u0014J\b\u0010 \u001a\u00020\u001bH\u0014J(\u0010!\u001a\u00020\u001b2\u0006\u0010\"\u001a\u00020\u00072\u0006\u0010#\u001a\u00020\u00072\u0006\u0010$\u001a\u00020\u00072\u0006\u0010%\u001a\u00020\u0007H\u0014J\u0018\u0010&\u001a\u00020\u001b2\u0006\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020\u0007H\u0014J\u0012\u0010*\u001a\u00020\u001b2\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0002J\u0006\u0010+\u001a\u00020\u001bJ\u0006\u0010,\u001a\u00020\u001bJ\u0006\u0010-\u001a\u00020\u001bJ\u000e\u0010.\u001a\u00020\u001b2\u0006\u0010/\u001a\u00020\nJ\u000e\u00100\u001a\u00020\u001b2\u0006\u0010/\u001a\u00020\nJ\u000e\u00101\u001a\u00020\u001b2\u0006\u00102\u001a\u00020\u0010J\u001c\u00103\u001a\u00020\u001b2\b\u00104\u001a\u0004\u0018\u0001052\b\u00106\u001a\u0004\u0018\u000107H\u0016J\u0018\u00108\u001a\u00020\u001b2\u0006\u00109\u001a\u00020\u000e2\u0006\u0010:\u001a\u00020\u000eH\u0002J\b\u0010;\u001a\u00020\u001bH\u0002R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006="}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/view/AnimatedMarqueeTextView;", "Landroidx/appcompat/widget/AppCompatTextView;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "mAnimationDuration", "", "mAnimator", "Landroid/animation/ValueAnimator;", "mAvailableWidth", "", "mIsMarqueeActive", "", "mLastAvailableWidth", "mLastText", "", "mLastTextWidth", "mMaxScrollX", "mPauseDuration", "mScrollX", "mSmartMarqueeEnabled", "mTextWidth", "checkAndUpdateMarquee", "", "createAnimator", "initBasicSettings", "isSmartMarqueeEnabled", "onAttachedToWindow", "onDetachedFromWindow", "onSizeChanged", IAdInterListener.AdReqParam.WIDTH, "h", "oldw", "oldh", "onVisibilityChanged", "changedView", "Landroid/view/View;", RemoteMessageConst.Notification.VISIBILITY, "parseAttributes", "pauseMarquee", "refreshMarquee", "resumeMarquee", "setAnimationDuration", "duration", "setPauseDuration", "setSmartMarqueeEnabled", "enabled", "setText", "text", "", "type", "Landroid/widget/TextView$BufferType;", "startMarquee", "textWidth", "availableWidth", "stopMarquee", "Companion", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class AnimatedMarqueeTextView extends AppCompatTextView {
    private static final long DEFAULT_ANIMATION_DURATION = 8000;
    private static final long DEFAULT_PAUSE_DURATION = 2000;

    @NotNull
    private static final String TAG = "AnimatedMarqueeTextView";
    private long mAnimationDuration;

    @Nullable
    private ValueAnimator mAnimator;
    private float mAvailableWidth;
    private boolean mIsMarqueeActive;
    private int mLastAvailableWidth;

    @Nullable
    private String mLastText;
    private float mLastTextWidth;
    private float mMaxScrollX;
    private long mPauseDuration;
    private float mScrollX;
    private boolean mSmartMarqueeEnabled;
    private float mTextWidth;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public AnimatedMarqueeTextView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final void checkAndUpdateMarquee() {
        CharSequence text;
        if (!this.mSmartMarqueeEnabled) {
            stopMarquee();
            return;
        }
        if (getWidth() == 0 || (text = getText()) == null || text.length() == 0) {
            return;
        }
        String obj = getText().toString();
        int width = (getWidth() - getCompoundPaddingLeft()) - getCompoundPaddingRight();
        float f = this.mLastTextWidth;
        if (!Intrinsics.areEqual(obj, this.mLastText) || width != this.mLastAvailableWidth) {
            f = getPaint().measureText(obj);
            this.mLastText = obj;
            this.mLastTextWidth = f;
            this.mLastAvailableWidth = width;
        }
        float f2 = width;
        if (f > f2) {
            startMarquee(f, f2);
        } else {
            stopMarquee();
        }
    }

    private final void createAnimator() {
        ValueAnimator valueAnimator = this.mAnimator;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, this.mMaxScrollX);
        ofFloat.setDuration(this.mAnimationDuration);
        ofFloat.setRepeatCount(-1);
        ofFloat.setRepeatMode(1);
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: oO00OOo0
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                AnimatedMarqueeTextView.createAnimator$lambda$1$lambda$0(AnimatedMarqueeTextView.this, valueAnimator2);
            }
        });
        ofFloat.addListener(new AnimatedMarqueeTextView$createAnimator$1$2(this));
        this.mAnimator = ofFloat;
        ofFloat.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void createAnimator$lambda$1$lambda$0(AnimatedMarqueeTextView this$0, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float floatValue = ((Float) animatedValue).floatValue();
        this$0.mScrollX = floatValue;
        this$0.scrollTo((int) floatValue, 0);
        this$0.invalidate();
    }

    private final void initBasicSettings() {
        setSingleLine();
        setHorizontallyScrolling(true);
        setFocusable(false);
        setFocusableInTouchMode(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onAttachedToWindow$lambda$4(AnimatedMarqueeTextView this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.checkAndUpdateMarquee();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onSizeChanged$lambda$3(AnimatedMarqueeTextView this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.checkAndUpdateMarquee();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onVisibilityChanged$lambda$5(AnimatedMarqueeTextView this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.checkAndUpdateMarquee();
    }

    private final void parseAttributes(AttributeSet attrs) {
        if (attrs == null) {
            return;
        }
        TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attrs, R.styleable.SmartMarqueeTextView);
        Intrinsics.checkNotNullExpressionValue(obtainStyledAttributes, "obtainStyledAttributes(...)");
        try {
            this.mSmartMarqueeEnabled = obtainStyledAttributes.getBoolean(R.styleable.SmartMarqueeTextView_smartMarqueeEnabled, true);
        } finally {
            obtainStyledAttributes.recycle();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void refreshMarquee$lambda$7(AnimatedMarqueeTextView this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.checkAndUpdateMarquee();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setSmartMarqueeEnabled$lambda$6(AnimatedMarqueeTextView this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.checkAndUpdateMarquee();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setText$lambda$2(AnimatedMarqueeTextView this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.checkAndUpdateMarquee();
    }

    private final void startMarquee(float textWidth, float availableWidth) {
        if (this.mIsMarqueeActive) {
            return;
        }
        this.mIsMarqueeActive = true;
        this.mTextWidth = textWidth;
        this.mAvailableWidth = availableWidth;
        this.mMaxScrollX = textWidth - availableWidth;
        this.mScrollX = 0.0f;
        createAnimator();
    }

    private final void stopMarquee() {
        if (this.mIsMarqueeActive) {
            this.mIsMarqueeActive = false;
            ValueAnimator valueAnimator = this.mAnimator;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            this.mAnimator = null;
            this.mScrollX = 0.0f;
            scrollTo(0, 0);
            invalidate();
        }
    }

    /* renamed from: isSmartMarqueeEnabled, reason: from getter */
    public final boolean getMSmartMarqueeEnabled() {
        return this.mSmartMarqueeEnabled;
    }

    @Override // android.widget.TextView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        post(new Runnable() { // from class: oO00O0oO
            @Override // java.lang.Runnable
            public final void run() {
                AnimatedMarqueeTextView.onAttachedToWindow$lambda$4(AnimatedMarqueeTextView.this);
            }
        });
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        stopMarquee();
    }

    @Override // android.view.View
    public void onSizeChanged(int w, int h, int oldw, int oldh) {
        super.onSizeChanged(w, h, oldw, oldh);
        post(new Runnable() { // from class: oO00OOO
            @Override // java.lang.Runnable
            public final void run() {
                AnimatedMarqueeTextView.onSizeChanged$lambda$3(AnimatedMarqueeTextView.this);
            }
        });
    }

    @Override // android.widget.TextView, android.view.View
    public void onVisibilityChanged(@NotNull View changedView, int visibility) {
        Intrinsics.checkNotNullParameter(changedView, "changedView");
        super.onVisibilityChanged(changedView, visibility);
        if (visibility == 0) {
            post(new Runnable() { // from class: oO00Oo00
                @Override // java.lang.Runnable
                public final void run() {
                    AnimatedMarqueeTextView.onVisibilityChanged$lambda$5(AnimatedMarqueeTextView.this);
                }
            });
        } else {
            stopMarquee();
        }
    }

    public final void pauseMarquee() {
        ValueAnimator valueAnimator = this.mAnimator;
        if (valueAnimator != null) {
            valueAnimator.pause();
        }
    }

    public final void refreshMarquee() {
        post(new Runnable() { // from class: oO00Oo0
            @Override // java.lang.Runnable
            public final void run() {
                AnimatedMarqueeTextView.refreshMarquee$lambda$7(AnimatedMarqueeTextView.this);
            }
        });
    }

    public final void resumeMarquee() {
        ValueAnimator valueAnimator = this.mAnimator;
        if (valueAnimator != null) {
            valueAnimator.resume();
        }
    }

    public final void setAnimationDuration(long duration) {
        this.mAnimationDuration = duration;
        if (this.mIsMarqueeActive) {
            createAnimator();
        }
    }

    public final void setPauseDuration(long duration) {
        this.mPauseDuration = duration;
    }

    public final void setSmartMarqueeEnabled(boolean enabled) {
        this.mSmartMarqueeEnabled = enabled;
        if (enabled) {
            post(new Runnable() { // from class: oO00OOOo
                @Override // java.lang.Runnable
                public final void run() {
                    AnimatedMarqueeTextView.setSmartMarqueeEnabled$lambda$6(AnimatedMarqueeTextView.this);
                }
            });
        } else {
            stopMarquee();
        }
    }

    @Override // android.widget.TextView
    public void setText(@Nullable CharSequence text, @Nullable TextView.BufferType type) {
        super.setText(text, type);
        post(new Runnable() { // from class: oO00OO0O
            @Override // java.lang.Runnable
            public final void run() {
                AnimatedMarqueeTextView.setText$lambda$2(AnimatedMarqueeTextView.this);
            }
        });
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public AnimatedMarqueeTextView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ AnimatedMarqueeTextView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? android.R.attr.textViewStyle : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public AnimatedMarqueeTextView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.mSmartMarqueeEnabled = true;
        this.mAnimationDuration = 8000L;
        this.mPauseDuration = 2000L;
        parseAttributes(attributeSet);
        initBasicSettings();
    }
}
