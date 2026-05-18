package com.zjwh.android_wh_physicalfitness.view;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import androidx.core.content.ContextCompat;
import com.baidu.mobads.sdk.api.IAdInterListener;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.google.android.exoplayer2.ExoPlayer;
import com.tencent.smtt.sdk.TbsListener;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.utils.AppExtendKt;
import com.zjwh.android_wh_physicalfitness.view.DownloadProgressView;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u001a\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u0010\u0010E\u001a\u00020,2\u0006\u0010F\u001a\u00020\u000eH\u0014J(\u0010G\u001a\u00020,2\u0006\u0010H\u001a\u00020\u00152\u0006\u0010I\u001a\u00020\u00152\u0006\u0010J\u001a\u00020\u00152\u0006\u0010K\u001a\u00020\u0015H\u0014J\u0006\u0010L\u001a\u00020,J\u000e\u0010M\u001a\u00020,2\u0006\u0010N\u001a\u00020\u0015J\u0014\u0010O\u001a\u00020,2\f\u0010P\u001a\b\u0012\u0004\u0012\u00020,0+J\b\u0010Q\u001a\u00020,H\u0002J\u0006\u0010R\u001a\u00020,R\u000e\u0010\u0007\u001a\u00020\bX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001dX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u001fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010 \u001a\u0004\u0018\u00010\u001fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020#X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020#X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020)X\u0082\u000e¢\u0006\u0002\n\u0000R\"\u0010*\u001a\n\u0012\u0004\u0012\u00020,\u0018\u00010+X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\u0016\u00101\u001a\n 2*\u0004\u0018\u00010\u001d0\u001dX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00103\u001a\u00020\u0015X\u0082D¢\u0006\u0002\n\u0000R\u000e\u00104\u001a\u00020#X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00105\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00106\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00107\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00108\u001a\u0004\u0018\u000109X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010:\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010;\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010<\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010=\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010>\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010?\u001a\u00020\u001dX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010@\u001a\u0004\u0018\u00010\u001fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010A\u001a\u00020#X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010B\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010C\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010D\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006S"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/view/DownloadProgressView;", "Landroid/view/View;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "TAG", "", "arcPaint", "Landroid/graphics/Paint;", "bitmap", "Landroid/graphics/Bitmap;", "bitmapCanvas", "Landroid/graphics/Canvas;", "bitmapHeight", "", "bitmapWidth", "centerY", "circlePaint", "colorArc", "", "colorFork", "colorsoild", "currentProgress", "dotRadius", "downLength", "downPaint", "forkAnimation", "Landroid/animation/ValueAnimator;", "forkMeasure", "Landroid/graphics/PathMeasure;", "forkMeasure2", "forkPaint", "forkPath", "Landroid/graphics/Path;", "forkPath2", "forkPercent", "forkStatus", "height", "isRise", "", "loadingComplete", "Lkotlin/Function0;", "", "getLoadingComplete", "()Lkotlin/jvm/functions/Function0;", "setLoadingComplete", "(Lkotlin/jvm/functions/Function0;)V", "mRotateAnimation", "kotlin.jvm.PlatformType", "maxProgress", "path", "percent", "progressPaint", "radius", "rectF", "Landroid/graphics/RectF;", "roundPaint", "solidCirclePaint", "space", "status", "strokeWidth", "tickAnimation", "tickMeasure", "tickPath", "tickPercent", "waveHeight", "width", "onDraw", "canvas", "onSizeChanged", IAdInterListener.AdReqParam.WIDTH, "h", "oldw", "oldh", "onStop", "setCurrent", "_current", "setLoadingCompleteS", "callBack", "start", "startLoad", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDownloadProgressView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DownloadProgressView.kt\ncom/zjwh/android_wh_physicalfitness/view/DownloadProgressView\n+ 2 Animator.kt\nandroidx/core/animation/AnimatorKt\n*L\n1#1,312:1\n30#2:313\n91#2,14:314\n*S KotlinDebug\n*F\n+ 1 DownloadProgressView.kt\ncom/zjwh/android_wh_physicalfitness/view/DownloadProgressView\n*L\n139#1:313\n139#1:314,14\n*E\n"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class DownloadProgressView extends View {

    @NotNull
    private final String TAG;

    @NotNull
    private final Paint arcPaint;

    @Nullable
    private Bitmap bitmap;

    @Nullable
    private Canvas bitmapCanvas;
    private float bitmapHeight;
    private float bitmapWidth;
    private float centerY;

    @NotNull
    private final Paint circlePaint;
    private int colorArc;
    private int colorFork;
    private int colorsoild;
    private int currentProgress;
    private float dotRadius;
    private float downLength;

    @NotNull
    private final Paint downPaint;

    @NotNull
    private final ValueAnimator forkAnimation;

    @Nullable
    private PathMeasure forkMeasure;

    @Nullable
    private PathMeasure forkMeasure2;

    @NotNull
    private final Paint forkPaint;

    @NotNull
    private final Path forkPath;

    @NotNull
    private final Path forkPath2;
    private float forkPercent;
    private int forkStatus;
    private float height;
    private boolean isRise;

    @Nullable
    private Function0<Unit> loadingComplete;
    private final ValueAnimator mRotateAnimation;
    private final int maxProgress;

    @NotNull
    private final Path path;
    private float percent;

    @NotNull
    private final Paint progressPaint;
    private float radius;

    @Nullable
    private RectF rectF;

    @NotNull
    private final Paint roundPaint;

    @NotNull
    private final Paint solidCirclePaint;
    private float space;
    private int status;
    private float strokeWidth;

    @NotNull
    private final ValueAnimator tickAnimation;

    @Nullable
    private PathMeasure tickMeasure;

    @NotNull
    private final Path tickPath;
    private float tickPercent;
    private float waveHeight;
    private float width;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DownloadProgressView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.TAG = "DownloadProgressView";
        Paint paint = new Paint();
        this.downPaint = paint;
        Paint paint2 = new Paint();
        this.arcPaint = paint2;
        Paint paint3 = new Paint(paint2);
        this.circlePaint = paint3;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.mRotateAnimation = ofFloat;
        Paint paint4 = new Paint();
        this.progressPaint = paint4;
        this.path = new Path();
        Paint paint5 = new Paint();
        this.roundPaint = paint5;
        this.maxProgress = 100;
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
        Intrinsics.checkNotNullExpressionValue(ofFloat2, "ofFloat(...)");
        this.tickAnimation = ofFloat2;
        this.tickPath = new Path();
        ValueAnimator ofFloat3 = ValueAnimator.ofFloat(0.0f, 1.0f);
        Intrinsics.checkNotNullExpressionValue(ofFloat3, "ofFloat(...)");
        this.forkAnimation = ofFloat3;
        this.forkPath = new Path();
        this.forkPath2 = new Path();
        Paint paint6 = new Paint();
        this.forkPaint = paint6;
        Paint paint7 = new Paint();
        this.solidCirclePaint = paint7;
        this.colorArc = ContextCompat.getColor(context, R.color.color_primary);
        this.colorsoild = ContextCompat.getColor(context, R.color.color_module_1);
        this.colorFork = Color.argb(255, TbsListener.ErrorCode.TPATCH_FAIL, 0, 0);
        paint2.setAntiAlias(true);
        paint2.setColor(this.colorArc);
        paint2.setStrokeWidth(this.strokeWidth);
        Paint.Style style = Paint.Style.STROKE;
        paint2.setStyle(style);
        paint3.setColor(this.colorsoild);
        paint.setAntiAlias(true);
        paint.setColor(this.colorsoild);
        paint5.setAntiAlias(true);
        paint5.setColor(ContextCompat.getColor(context, R.color.white));
        paint5.setAntiAlias(true);
        paint4.setAntiAlias(true);
        paint4.setColor(this.colorsoild);
        paint7.setColor(this.colorsoild);
        paint6.setStyle(style);
        paint6.setStrokeWidth(this.strokeWidth);
        paint6.setColor(this.colorFork);
        paint6.setAntiAlias(true);
        paint4.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        ofFloat.setDuration(ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS);
        ofFloat.setRepeatCount(100);
        ofFloat.setStartDelay(0L);
        ofFloat.setInterpolator(new AccelerateDecelerateInterpolator());
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: oh
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                DownloadProgressView._init_$lambda$0(DownloadProgressView.this, valueAnimator);
            }
        });
        ofFloat.addListener(new AnimatorListenerAdapter() { // from class: com.zjwh.android_wh_physicalfitness.view.DownloadProgressView.2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationCancel(@NotNull Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                DownloadProgressView.this.status = 1;
                DownloadProgressView.this.tickAnimation.start();
            }
        });
        ofFloat2.setStartDelay(200L);
        ofFloat2.setDuration(500L);
        ofFloat2.setInterpolator(new AccelerateInterpolator());
        ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: ph
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                DownloadProgressView._init_$lambda$1(DownloadProgressView.this, valueAnimator);
            }
        });
        ofFloat2.addListener(new Animator.AnimatorListener() { // from class: com.zjwh.android_wh_physicalfitness.view.DownloadProgressView$special$$inlined$doOnEnd$1
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(@NotNull Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(@NotNull Animator animator) {
                boolean z;
                z = DownloadProgressView.this.isRise;
                if (z) {
                    return;
                }
                Function0<Unit> loadingComplete = DownloadProgressView.this.getLoadingComplete();
                if (loadingComplete != null) {
                    loadingComplete.invoke();
                }
                DownloadProgressView.this.isRise = true;
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(@NotNull Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(@NotNull Animator animator) {
            }
        });
        ofFloat3.setStartDelay(200L);
        ofFloat3.setDuration(500L);
        ofFloat3.setInterpolator(new AccelerateInterpolator());
        ofFloat3.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: qh
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                DownloadProgressView._init_$lambda$3(DownloadProgressView.this, valueAnimator);
            }
        });
        ofFloat3.addListener(new AnimatorListenerAdapter() { // from class: com.zjwh.android_wh_physicalfitness.view.DownloadProgressView.6
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(@NotNull Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                if (DownloadProgressView.this.forkStatus == 0) {
                    DownloadProgressView.this.forkPercent = 0.0f;
                    DownloadProgressView.this.forkAnimation.start();
                    DownloadProgressView.this.forkStatus = 1;
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void _init_$lambda$0(DownloadProgressView this$0, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        this$0.percent = ((Float) animatedValue).floatValue();
        Object animatedValue2 = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue2, "null cannot be cast to non-null type kotlin.Float");
        this$0.downLength = ((Float) animatedValue2).floatValue() * ((this$0.radius * 2.0f) + (2 * this$0.dotRadius));
        this$0.invalidate();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void _init_$lambda$1(DownloadProgressView this$0, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        this$0.tickPercent = ((Float) animatedValue).floatValue();
        AppExtendKt.log(animation.getAnimatedValue().toString());
        Object animatedValue2 = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue2, "null cannot be cast to non-null type kotlin.Float");
        if (((Float) animatedValue2).floatValue() > 0.9f && !this$0.isRise) {
            Function0<Unit> function0 = this$0.loadingComplete;
            if (function0 != null) {
                function0.invoke();
            }
            this$0.isRise = true;
        }
        this$0.invalidate();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void _init_$lambda$3(DownloadProgressView this$0, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        this$0.forkPercent = ((Float) animatedValue).floatValue();
        this$0.invalidate();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onStop$lambda$5(DownloadProgressView this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.mRotateAnimation.cancel();
    }

    private final void start() {
        post(new Runnable() { // from class: rh
            @Override // java.lang.Runnable
            public final void run() {
                DownloadProgressView.start$lambda$4(DownloadProgressView.this);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void start$lambda$4(DownloadProgressView this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.mRotateAnimation.start();
    }

    @Nullable
    public final Function0<Unit> getLoadingComplete() {
        return this.loadingComplete;
    }

    @Override // android.view.View
    public void onDraw(@NotNull Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        int i = this.status;
        if (i != 0) {
            if (i == 1) {
                RectF rectF = this.rectF;
                Intrinsics.checkNotNull(rectF);
                canvas.drawArc(rectF, 0.0f, 360.0f, false, this.solidCirclePaint);
                RectF rectF2 = this.rectF;
                Intrinsics.checkNotNull(rectF2);
                canvas.drawArc(rectF2, 0.0f, 360.0f, false, this.arcPaint);
                Path path = new Path();
                PathMeasure pathMeasure = this.tickMeasure;
                Intrinsics.checkNotNull(pathMeasure);
                float f = this.tickPercent;
                PathMeasure pathMeasure2 = this.tickMeasure;
                Intrinsics.checkNotNull(pathMeasure2);
                pathMeasure.getSegment(0.0f, f * pathMeasure2.getLength(), path, true);
                path.rLineTo(0.0f, 0.0f);
                canvas.drawPath(path, this.arcPaint);
                return;
            }
            if (i == 2) {
                RectF rectF3 = this.rectF;
                Intrinsics.checkNotNull(rectF3);
                canvas.drawArc(rectF3, 0.0f, 360.0f, false, this.solidCirclePaint);
                RectF rectF4 = this.rectF;
                Intrinsics.checkNotNull(rectF4);
                canvas.drawArc(rectF4, 0.0f, 360.0f, false, this.arcPaint);
                Path path2 = new Path();
                this.forkPaint.setStrokeWidth(this.strokeWidth);
                if (this.forkStatus == 0) {
                    PathMeasure pathMeasure3 = this.forkMeasure;
                    Intrinsics.checkNotNull(pathMeasure3);
                    float f2 = this.forkPercent;
                    PathMeasure pathMeasure4 = this.forkMeasure;
                    Intrinsics.checkNotNull(pathMeasure4);
                    pathMeasure3.getSegment(0.0f, f2 * pathMeasure4.getLength(), path2, true);
                } else {
                    canvas.drawPath(this.forkPath, this.forkPaint);
                    PathMeasure pathMeasure5 = this.forkMeasure2;
                    Intrinsics.checkNotNull(pathMeasure5);
                    float f3 = this.forkPercent;
                    PathMeasure pathMeasure6 = this.forkMeasure2;
                    Intrinsics.checkNotNull(pathMeasure6);
                    pathMeasure5.getSegment(0.0f, f3 * pathMeasure6.getLength(), path2, true);
                }
                path2.rLineTo(0.0f, 0.0f);
                canvas.drawPath(path2, this.forkPaint);
                return;
            }
            return;
        }
        this.arcPaint.setStrokeWidth(this.strokeWidth);
        this.circlePaint.setStrokeWidth(this.strokeWidth);
        RectF rectF5 = this.rectF;
        Intrinsics.checkNotNull(rectF5);
        canvas.drawArc(rectF5, 0.0f, 360.0f, false, this.circlePaint);
        RectF rectF6 = this.rectF;
        Intrinsics.checkNotNull(rectF6);
        float f4 = this.percent;
        canvas.drawArc(rectF6, (-90) - (360 * f4), -(20 + (f4 * MediaPlayer.MEDIA_PLAYER_OPTION_GET_FIRST_AUDIO_PTS)), false, this.arcPaint);
        Bitmap bitmap = this.bitmap;
        Intrinsics.checkNotNull(bitmap);
        float f5 = this.width;
        float f6 = 2;
        float f7 = this.radius;
        float f8 = this.strokeWidth;
        canvas.drawBitmap(bitmap, ((f5 / f6) - f7) + (f8 / f6), ((f5 / f6) - f7) + (f8 / f6), this.downPaint);
        Canvas canvas2 = this.bitmapCanvas;
        Intrinsics.checkNotNull(canvas2);
        float f9 = this.bitmapWidth;
        canvas2.drawCircle(f9 / f6, this.bitmapHeight / f6, f9 / f6, this.roundPaint);
        this.path.reset();
        float f10 = this.bitmapWidth;
        float f11 = 1;
        int i2 = (int) ((((int) ((f10 / f6) + f11)) * 2) / this.space);
        float f12 = (f11 - (this.currentProgress / this.maxProgress)) * this.bitmapHeight;
        this.waveHeight = f12;
        this.path.moveTo((-f10) + f12, f12);
        float f13 = (f11 - (this.currentProgress / this.maxProgress)) * this.space;
        for (int i3 = 0; i3 < i2; i3++) {
            Path path3 = this.path;
            float f14 = this.space;
            path3.rQuadTo(f14, -f13, f14 * f6, 0.0f);
            Path path4 = this.path;
            float f15 = this.space;
            path4.rQuadTo(f15, f13, f15 * f6, 0.0f);
        }
        this.path.lineTo(this.bitmapWidth, this.waveHeight);
        this.path.lineTo(this.bitmapWidth, this.bitmapHeight);
        this.path.lineTo(0.0f, this.bitmapHeight);
        this.path.close();
        Canvas canvas3 = this.bitmapCanvas;
        Intrinsics.checkNotNull(canvas3);
        canvas3.drawPath(this.path, this.progressPaint);
        float f16 = this.width / f6;
        float f17 = ((this.height - (this.radius * f6)) - (this.strokeWidth * f6)) + this.downLength;
        float f18 = this.dotRadius;
        canvas.drawCircle(f16, f17 - (f6 * f18), f18, this.downPaint);
    }

    @Override // android.view.View
    public void onSizeChanged(int w, int h, int oldw, int oldh) {
        this.height = getMeasuredHeight();
        float measuredWidth = getMeasuredWidth();
        this.width = measuredWidth;
        float f = measuredWidth / 18;
        this.strokeWidth = f;
        float f2 = 2;
        this.dotRadius = f / f2;
        this.space = measuredWidth / 12;
        this.radius = (Math.min(measuredWidth, this.height) / f2) - (this.strokeWidth / f2);
        float f3 = this.strokeWidth;
        float f4 = this.width;
        this.rectF = new RectF(f3 / f2, f3 / f2, f4 - (f3 / f2), f4 - (f3 / f2));
        float f5 = this.height;
        float f6 = this.radius;
        float f7 = this.strokeWidth;
        this.centerY = (f5 - f6) - (3 * f7);
        float f8 = (f6 - (f7 / f2)) * f2;
        this.bitmapWidth = f8;
        this.bitmapHeight = f8;
        this.bitmap = Bitmap.createBitmap((int) f8, (int) f8, Bitmap.Config.ARGB_8888);
        Bitmap bitmap = this.bitmap;
        Intrinsics.checkNotNull(bitmap);
        this.bitmapCanvas = new Canvas(bitmap);
        this.tickPath.moveTo((this.width / f2) - (this.radius * 0.5f), this.height / f2);
        Path path = this.tickPath;
        float f9 = this.width / f2;
        float f10 = this.radius;
        path.lineTo((f9 - (f10 * 0.5f)) + (0.4f * f10), (this.height / f2) + (f10 * 0.3f));
        Path path2 = this.tickPath;
        float f11 = this.width / f2;
        float f12 = this.radius;
        path2.lineTo((f11 - (f12 * 0.5f)) + f12, (this.height / f2) - (f12 * 0.3f));
        this.tickMeasure = new PathMeasure(this.tickPath, false);
        Path path3 = this.forkPath;
        float f13 = this.width / f2;
        float f14 = this.radius;
        path3.moveTo(f13 - (f14 * 0.5f), (this.height / f2) - (f14 * 0.5f));
        Path path4 = this.forkPath;
        float f15 = this.width / f2;
        float f16 = this.radius;
        path4.lineTo(f15 + (f16 * 0.5f), (this.height / f2) + (f16 * 0.5f));
        this.forkMeasure = new PathMeasure(this.forkPath, false);
        Path path5 = this.forkPath2;
        float f17 = this.width / f2;
        float f18 = this.radius;
        path5.moveTo(f17 + (f18 * 0.5f), (this.height / f2) - (f18 * 0.5f));
        Path path6 = this.forkPath2;
        float f19 = this.width / f2;
        float f20 = this.radius;
        path6.lineTo(f19 - (f20 * 0.5f), (this.height / f2) + (f20 * 0.5f));
        this.forkMeasure2 = new PathMeasure(this.forkPath2, false);
        super.onSizeChanged(w, h, oldw, oldh);
    }

    public final void onStop() {
        post(new Runnable() { // from class: sh
            @Override // java.lang.Runnable
            public final void run() {
                DownloadProgressView.onStop$lambda$5(DownloadProgressView.this);
            }
        });
    }

    public final void setCurrent(int _current) {
        int i = this.maxProgress;
        StringBuilder sb = new StringBuilder();
        sb.append("当前值：");
        sb.append(_current);
        sb.append("，最大值：");
        sb.append(i);
        this.currentProgress = _current;
        invalidate();
    }

    public final void setLoadingComplete(@Nullable Function0<Unit> function0) {
        this.loadingComplete = function0;
    }

    public final void setLoadingCompleteS(@NotNull Function0<Unit> callBack) {
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        this.loadingComplete = callBack;
    }

    public final void startLoad() {
        this.isRise = false;
        start();
    }
}
