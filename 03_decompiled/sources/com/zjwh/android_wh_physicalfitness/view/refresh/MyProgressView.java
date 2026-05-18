package com.zjwh.android_wh_physicalfitness.view.refresh;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.huawei.hms.ads.jsb.constant.Constant;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u000e\u0010\u001b\u001a\u00020'2\u0006\u0010\u001b\u001a\u00020\u001aJ\u0006\u0010(\u001a\u00020'J\u0010\u0010)\u001a\u00020'2\u0006\u0010*\u001a\u00020+H\u0014J0\u0010,\u001a\u00020'2\u0006\u0010-\u001a\u00020\u001a2\u0006\u0010.\u001a\u00020%2\u0006\u0010/\u001a\u00020%2\u0006\u00100\u001a\u00020%2\u0006\u00101\u001a\u00020%H\u0014J\u0006\u00102\u001a\u00020'J\u000e\u00103\u001a\u00020'2\u0006\u00104\u001a\u00020\bJ\u000e\u00105\u001a\u00020'2\u0006\u00104\u001a\u00020\bJ\u000e\u00106\u001a\u00020'2\u0006\u00107\u001a\u00020%J\u000e\u00108\u001a\u00020'2\u0006\u00109\u001a\u00020%R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R#\u0010\t\u001a\n \u000b*\u0004\u0018\u00010\n0\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\rR\u001b\u0010\u0010\u001a\u00020\u00118BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u000f\u001a\u0004\b\u0012\u0010\u0013R\u000e\u0010\u0015\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R#\u0010\u0016\u001a\n \u000b*\u0004\u0018\u00010\n0\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\u000f\u001a\u0004\b\u0017\u0010\rR\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u001c\u001a\u00020\u001d8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b \u0010\u000f\u001a\u0004\b\u001e\u0010\u001fR\u000e\u0010!\u001a\u00020\"X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\bX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020%X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006:"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/view/refresh/MyProgressView;", "Landroid/view/View;", "context", "Landroid/content/Context;", "attributeSet", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "angle", "", "angleAnimator", "Landroid/animation/ValueAnimator;", "kotlin.jvm.PlatformType", "getAngleAnimator", "()Landroid/animation/ValueAnimator;", "angleAnimator$delegate", "Lkotlin/Lazy;", "animatorSet", "Landroid/animation/AnimatorSet;", "getAnimatorSet", "()Landroid/animation/AnimatorSet;", "animatorSet$delegate", "degrees", "degreesAnimator", "getDegreesAnimator", "degreesAnimator$delegate", "isRepeat", "", "isShow", "mPaint", "Landroid/graphics/Paint;", "getMPaint", "()Landroid/graphics/Paint;", "mPaint$delegate", "mRect", "Landroid/graphics/RectF;", "maxAngle", "paddingSpace", "", "startAngle", "", "onCancel", "onDraw", "canvas", "Landroid/graphics/Canvas;", "onLayout", "changed", TtmlNode.LEFT, Constant.MAP_KEY_TOP, "right", "bottom", "reset", "setAnimatorAngleSpeed", "speed", "setAnimatorSpeed", "setProcessColor", "color", "setProcessStrokeWidth", "width", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class MyProgressView extends View {
    private float angle;

    /* renamed from: angleAnimator$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy angleAnimator;

    /* renamed from: animatorSet$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy animatorSet;
    private float degrees;

    /* renamed from: degreesAnimator$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy degreesAnimator;
    private boolean isRepeat;
    private boolean isShow;

    /* renamed from: mPaint$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy mPaint;

    @NotNull
    private final RectF mRect;
    private final float maxAngle;
    private final int paddingSpace;
    private float startAngle;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MyProgressView(@NotNull Context context, @NotNull AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attributeSet, "attributeSet");
        this.mPaint = LazyKt.lazy(new Function0<Paint>() { // from class: com.zjwh.android_wh_physicalfitness.view.refresh.MyProgressView$mPaint$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final Paint invoke() {
                Paint paint = new Paint(1);
                paint.setColor(Color.parseColor("#a8edea"));
                paint.setStrokeWidth(8.0f);
                paint.setStyle(Paint.Style.STROKE);
                paint.setStrokeCap(Paint.Cap.ROUND);
                return paint;
            }
        });
        this.maxAngle = 330.0f;
        this.mRect = new RectF();
        this.paddingSpace = 20;
        this.angle = 330.0f;
        this.animatorSet = LazyKt.lazy(new Function0<AnimatorSet>() { // from class: com.zjwh.android_wh_physicalfitness.view.refresh.MyProgressView$animatorSet$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final AnimatorSet invoke() {
                ValueAnimator degreesAnimator;
                ValueAnimator angleAnimator;
                AnimatorSet animatorSet = new AnimatorSet();
                MyProgressView myProgressView = MyProgressView.this;
                degreesAnimator = myProgressView.getDegreesAnimator();
                angleAnimator = myProgressView.getAngleAnimator();
                animatorSet.playTogether(degreesAnimator, angleAnimator);
                return animatorSet;
            }
        });
        this.startAngle = -90.0f;
        this.degreesAnimator = LazyKt.lazy(new MyProgressView$degreesAnimator$2(this));
        this.angleAnimator = LazyKt.lazy(new MyProgressView$angleAnimator$2(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ValueAnimator getAngleAnimator() {
        return (ValueAnimator) this.angleAnimator.getValue();
    }

    private final AnimatorSet getAnimatorSet() {
        return (AnimatorSet) this.animatorSet.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ValueAnimator getDegreesAnimator() {
        return (ValueAnimator) this.degreesAnimator.getValue();
    }

    private final Paint getMPaint() {
        return (Paint) this.mPaint.getValue();
    }

    public final void isShow(boolean isShow) {
        this.isShow = isShow;
        if (isShow) {
            if (!getAnimatorSet().isStarted()) {
                getAnimatorSet().start();
            }
            getAnimatorSet().resume();
        } else if (getAnimatorSet().isRunning()) {
            getAnimatorSet().pause();
        }
    }

    public final void onCancel() {
        getAnimatorSet().cancel();
    }

    @Override // android.view.View
    public void onDraw(@NotNull Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        canvas.rotate(this.degrees, getWidth() / 2.0f, getHeight() / 2.0f);
        canvas.drawArc(this.mRect, this.startAngle, this.angle, false, getMPaint());
    }

    @Override // android.view.View
    public void onLayout(boolean changed, int left, int top2, int right, int bottom) {
        super.onLayout(changed, left, top2, right, bottom);
        RectF rectF = this.mRect;
        int i = this.paddingSpace;
        rectF.set(i + 0.0f, i + 0.0f, getWidth() - this.paddingSpace, getHeight() - this.paddingSpace);
    }

    public final void reset() {
        this.angle = this.maxAngle;
        invalidate();
    }

    public final void setAnimatorAngleSpeed(float speed) {
        getAngleAnimator().setDuration((long) (speed * 1000));
    }

    public final void setAnimatorSpeed(float speed) {
        getDegreesAnimator().setDuration((long) (speed * 1000));
    }

    public final void setProcessColor(int color) {
        getMPaint().setColor(color);
    }

    public final void setProcessStrokeWidth(int width) {
        getMPaint().setStrokeWidth(width);
    }
}
