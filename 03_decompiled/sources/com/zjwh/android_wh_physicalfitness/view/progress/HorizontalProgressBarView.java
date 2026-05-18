package com.zjwh.android_wh_physicalfitness.view.progress;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import androidx.core.content.ContextCompat;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.huawei.openalliance.ad.constant.br;
import com.yfanads.android.adx.thirdpart.filedownload.model.FileDownloadModel;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.view.progress.HorizontalProgressBarView;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b#\u0018\u0000 I2\u00020\u0001:\u0001IB%\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0018\u0010\"\u001a\u00020\u00072\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010#\u001a\u00020\fH\u0002J \u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020\u00072\u0006\u0010)\u001a\u00020\u0007H\u0002J(\u0010*\u001a\u00020%2\u0006\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020\u00072\u0006\u0010)\u001a\u00020\u00072\u0006\u0010+\u001a\u00020\fH\u0002J0\u0010,\u001a\u00020%2\u0006\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020\u00072\u0006\u0010)\u001a\u00020\u00072\u0006\u0010-\u001a\u00020\f2\u0006\u0010.\u001a\u00020\fH\u0002J\u0006\u0010/\u001a\u00020%J\u001a\u00100\u001a\u00020%2\u0006\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0002J\b\u00101\u001a\u00020%H\u0014J\u0010\u00102\u001a\u00020%2\u0006\u0010&\u001a\u00020'H\u0014J\u0018\u00103\u001a\u00020%2\u0006\u00104\u001a\u00020\u00072\u0006\u00105\u001a\u00020\u0007H\u0014J\u0006\u00106\u001a\u00020%J\u000e\u00107\u001a\u00020%2\u0006\u00108\u001a\u00020\nJ&\u00109\u001a\u00020%2\u0006\u0010:\u001a\u00020\u00072\u0006\u0010;\u001a\u00020\u00072\u0006\u0010<\u001a\u00020\u00072\u0006\u0010=\u001a\u00020\u0007J\u000e\u0010>\u001a\u00020%2\u0006\u0010?\u001a\u00020\fJ \u0010@\u001a\u00020%2\u0006\u0010:\u001a\u00020\f2\u0006\u0010A\u001a\u00020\f2\b\b\u0002\u0010<\u001a\u00020\fJ\u000e\u0010B\u001a\u00020%2\u0006\u0010)\u001a\u00020\fJ\u000e\u0010C\u001a\u00020%2\u0006\u0010D\u001a\u00020\u001eJ\b\u0010E\u001a\u00020%H\u0002J\u0006\u0010F\u001a\u00020%J\u000e\u0010G\u001a\u00020%2\u0006\u0010:\u001a\u00020\fJ\u000e\u0010H\u001a\u00020%2\u0006\u0010<\u001a\u00020\fR\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u001eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006J"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/view/progress/HorizontalProgressBarView;", "Landroid/view/View;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "animationDuration", "", "animationProgress", "", "animator", "Landroid/animation/ValueAnimator;", TtmlNode.ATTR_TTS_BACKGROUND_COLOR, "completedColor", "completedValue", "cornerRadius", "incompleteColor", "paint", "Landroid/graphics/Paint;", "path", "Landroid/graphics/Path;", "progressHeight", "rectF", "Landroid/graphics/RectF;", "rewardColor", "rewardValue", "showAnimation", "", "targetCompletedValue", "targetRewardValue", "totalValue", "dp2px", "dpValue", "drawBackground", "", "canvas", "Landroid/graphics/Canvas;", "width", "height", "drawCompletedProgress", "ratio", "drawRewardProgress", "completedRatio", "rewardRatio", "finishAnimation", "initAttr", "onDetachedFromWindow", "onDraw", "onMeasure", "widthMeasureSpec", "heightMeasureSpec", "reset", "setAnimationDuration", "duration", "setColors", "completed", "incomplete", "reward", "background", "setCornerRadius", "radius", "setProgress", FileDownloadModel.TOTAL, "setProgressHeight", "setShowAnimation", br.b.V, "startAnimation", "stopAnimation", "updateCompletedProgress", "updateRewardProgress", "Companion", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class HorizontalProgressBarView extends View {
    private static final long DEFAULT_ANIMATION_DURATION = 1000;
    private static final float DEFAULT_CORNER_RADIUS = 4.0f;
    private static final float DEFAULT_HEIGHT = 8.0f;
    private long animationDuration;
    private float animationProgress;

    @Nullable
    private ValueAnimator animator;
    private int backgroundColor;
    private int completedColor;
    private float completedValue;
    private float cornerRadius;
    private int incompleteColor;

    @NotNull
    private final Paint paint;

    @NotNull
    private final Path path;
    private float progressHeight;

    @NotNull
    private final RectF rectF;
    private int rewardColor;
    private float rewardValue;
    private boolean showAnimation;
    private float targetCompletedValue;
    private float targetRewardValue;
    private float totalValue;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public HorizontalProgressBarView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final int dp2px(Context context, float dpValue) {
        return (int) ((dpValue * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    private final void drawBackground(Canvas canvas, int width, int height) {
        this.paint.setColor(this.backgroundColor);
        this.paint.setStyle(Paint.Style.FILL);
        this.rectF.set(0.0f, 0.0f, width, height);
        RectF rectF = this.rectF;
        float f = this.cornerRadius;
        canvas.drawRoundRect(rectF, f, f, this.paint);
    }

    private final void drawCompletedProgress(Canvas canvas, int width, int height, float ratio) {
        this.paint.setColor(this.completedColor);
        this.paint.setStyle(Paint.Style.FILL);
        this.rectF.set(0.0f, 0.0f, width * ratio, height);
        this.path.reset();
        Path path = this.path;
        RectF rectF = this.rectF;
        float f = this.cornerRadius;
        path.addRoundRect(rectF, new float[]{f, f, 0.0f, 0.0f, 0.0f, 0.0f, f, f}, Path.Direction.CW);
        canvas.drawPath(this.path, this.paint);
    }

    private final void drawRewardProgress(Canvas canvas, int width, int height, float completedRatio, float rewardRatio) {
        this.paint.setColor(this.rewardColor);
        this.paint.setStyle(Paint.Style.FILL);
        float f = width;
        float f2 = completedRatio * f;
        this.rectF.set(f2, 0.0f, (f * rewardRatio) + f2, height);
        this.path.reset();
        Path path = this.path;
        RectF rectF = this.rectF;
        float f3 = this.cornerRadius;
        path.addRoundRect(rectF, new float[]{0.0f, 0.0f, f3, f3, f3, f3, 0.0f, 0.0f}, Path.Direction.CW);
        canvas.drawPath(this.path, this.paint);
    }

    private final void initAttr(Context context, AttributeSet attrs) {
        if (attrs != null) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attrs, R.styleable.HorizontalProgressBarView);
            Intrinsics.checkNotNullExpressionValue(obtainStyledAttributes, "obtainStyledAttributes(...)");
            try {
                this.progressHeight = obtainStyledAttributes.getDimension(R.styleable.HorizontalProgressBarView_hpb_height, dp2px(context, 8.0f));
                this.cornerRadius = obtainStyledAttributes.getDimension(R.styleable.HorizontalProgressBarView_hpb_corner_radius, dp2px(context, DEFAULT_CORNER_RADIUS));
                this.completedColor = obtainStyledAttributes.getColor(R.styleable.HorizontalProgressBarView_hpb_completed_color, ContextCompat.getColor(context, R.color.color_primary));
                this.incompleteColor = obtainStyledAttributes.getColor(R.styleable.HorizontalProgressBarView_hpb_incomplete_color, ContextCompat.getColor(context, R.color.color_primary_weak));
                this.rewardColor = obtainStyledAttributes.getColor(R.styleable.HorizontalProgressBarView_hpb_reward_color, ContextCompat.getColor(context, R.color.color_module_1));
                this.backgroundColor = obtainStyledAttributes.getColor(R.styleable.HorizontalProgressBarView_hpb_background_color, ContextCompat.getColor(context, R.color.color_module_1_alpha));
                this.showAnimation = obtainStyledAttributes.getBoolean(R.styleable.HorizontalProgressBarView_hpb_show_animation, true);
                this.animationDuration = obtainStyledAttributes.getInteger(R.styleable.HorizontalProgressBarView_hpb_animation_duration, 1000);
                this.completedValue = obtainStyledAttributes.getFloat(R.styleable.HorizontalProgressBarView_hpb_completed_value, 0.0f);
                this.totalValue = obtainStyledAttributes.getFloat(R.styleable.HorizontalProgressBarView_hpb_total_value, 100.0f);
                this.rewardValue = obtainStyledAttributes.getFloat(R.styleable.HorizontalProgressBarView_hpb_reward_value, 0.0f);
            } finally {
                obtainStyledAttributes.recycle();
            }
        }
    }

    public static /* synthetic */ void setProgress$default(HorizontalProgressBarView horizontalProgressBarView, float f, float f2, float f3, int i, Object obj) {
        if ((i & 4) != 0) {
            f3 = 0.0f;
        }
        horizontalProgressBarView.setProgress(f, f2, f3);
    }

    private final void startAnimation() {
        stopAnimation();
        final float f = this.completedValue;
        final float f2 = this.rewardValue;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.setDuration(this.animationDuration);
        ofFloat.setInterpolator(new AccelerateDecelerateInterpolator());
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: zt
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                HorizontalProgressBarView.startAnimation$lambda$3$lambda$2(HorizontalProgressBarView.this, f, f2, valueAnimator);
            }
        });
        ofFloat.start();
        this.animator = ofFloat;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void startAnimation$lambda$3$lambda$2(HorizontalProgressBarView this$0, float f, float f2, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float floatValue = ((Float) animatedValue).floatValue();
        this$0.animationProgress = floatValue;
        this$0.completedValue = f + ((this$0.targetCompletedValue - f) * floatValue);
        this$0.rewardValue = f2 + ((this$0.targetRewardValue - f2) * floatValue);
        this$0.invalidate();
    }

    public final void finishAnimation() {
        stopAnimation();
        this.animationProgress = 1.0f;
        this.completedValue = this.targetCompletedValue;
        this.rewardValue = this.targetRewardValue;
        invalidate();
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        stopAnimation();
    }

    @Override // android.view.View
    public void onDraw(@NotNull Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        int width = (getWidth() - getPaddingLeft()) - getPaddingRight();
        int height = (getHeight() - getPaddingTop()) - getPaddingBottom();
        if (width <= 0 || height <= 0) {
            return;
        }
        float f = this.totalValue;
        float coerceIn = f > 0.0f ? RangesKt.coerceIn(this.completedValue / f, 0.0f, 1.0f) : 0.0f;
        float f2 = this.totalValue;
        float coerceIn2 = f2 > 0.0f ? RangesKt.coerceIn(this.rewardValue / f2, 0.0f, 1.0f) : 0.0f;
        float f3 = this.animationProgress;
        float f4 = coerceIn * f3;
        float f5 = coerceIn2 * f3;
        drawBackground(canvas, width, height);
        if (f4 > 0.0f) {
            drawCompletedProgress(canvas, width, height, f4);
        }
        if (f5 > 0.0f) {
            drawRewardProgress(canvas, width, height, f4, f5);
        }
    }

    @Override // android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        setMeasuredDimension(View.MeasureSpec.getSize(widthMeasureSpec), (int) (this.progressHeight + getPaddingTop() + getPaddingBottom()));
    }

    public final void reset() {
        stopAnimation();
        this.completedValue = 0.0f;
        this.rewardValue = 0.0f;
        this.targetCompletedValue = 0.0f;
        this.targetRewardValue = 0.0f;
        this.animationProgress = 1.0f;
        invalidate();
    }

    public final void setAnimationDuration(long duration) {
        this.animationDuration = duration;
    }

    public final void setColors(int completed, int incomplete, int reward, int background) {
        this.completedColor = completed;
        this.incompleteColor = incomplete;
        this.rewardColor = reward;
        this.backgroundColor = background;
        invalidate();
    }

    public final void setCornerRadius(float radius) {
        this.cornerRadius = radius;
        invalidate();
    }

    public final void setProgress(float completed, float total, float reward) {
        this.targetCompletedValue = RangesKt.coerceAtLeast(completed, 0.0f);
        this.targetRewardValue = RangesKt.coerceAtLeast(reward, 0.0f);
        this.totalValue = RangesKt.coerceAtLeast(total, 1.0f);
        if (this.showAnimation) {
            startAnimation();
            return;
        }
        this.completedValue = this.targetCompletedValue;
        this.rewardValue = this.targetRewardValue;
        invalidate();
    }

    public final void setProgressHeight(float height) {
        this.progressHeight = height;
        requestLayout();
    }

    public final void setShowAnimation(boolean show) {
        this.showAnimation = show;
    }

    public final void stopAnimation() {
        ValueAnimator valueAnimator = this.animator;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.animator = null;
    }

    public final void updateCompletedProgress(float completed) {
        float coerceAtLeast = RangesKt.coerceAtLeast(completed, 0.0f);
        this.targetCompletedValue = coerceAtLeast;
        if (this.showAnimation) {
            startAnimation();
        } else {
            this.completedValue = coerceAtLeast;
            invalidate();
        }
    }

    public final void updateRewardProgress(float reward) {
        float coerceAtLeast = RangesKt.coerceAtLeast(reward, 0.0f);
        this.targetRewardValue = coerceAtLeast;
        if (this.showAnimation) {
            startAnimation();
        } else {
            this.rewardValue = coerceAtLeast;
            invalidate();
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public HorizontalProgressBarView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ HorizontalProgressBarView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public HorizontalProgressBarView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.totalValue = 100.0f;
        this.completedColor = ContextCompat.getColor(context, R.color.color_primary);
        this.incompleteColor = ContextCompat.getColor(context, R.color.color_primary_weak);
        this.rewardColor = ContextCompat.getColor(context, R.color.color_module_1);
        this.backgroundColor = ContextCompat.getColor(context, R.color.color_module_1_alpha);
        this.progressHeight = dp2px(context, 8.0f);
        this.cornerRadius = dp2px(context, DEFAULT_CORNER_RADIUS);
        this.showAnimation = true;
        this.animationDuration = 1000L;
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setDither(true);
        this.paint = paint;
        this.path = new Path();
        this.rectF = new RectF();
        this.animationProgress = 1.0f;
        initAttr(context, attributeSet);
    }
}
