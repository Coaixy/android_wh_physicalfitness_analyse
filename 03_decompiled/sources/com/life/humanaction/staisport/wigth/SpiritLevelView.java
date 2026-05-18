package com.life.humanaction.staisport.wigth;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import android.graphics.RectF;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import com.baidu.mobads.sdk.api.IAdInterListener;
import com.huawei.openalliance.ad.constant.br;
import com.life.humanaction.staisport.R;
import com.life.humanaction.staisport.utils.AiSDKExtKt;
import com.life.humanaction.staisport.wigth.SpiritLevelView;
import com.umeng.socialize.net.dplus.CommonNetImpl;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0006\u00109\u001a\u000202J\b\u0010:\u001a\u00020\rH\u0002J\u0012\u0010;\u001a\u0002022\b\u0010<\u001a\u0004\u0018\u00010=H\u0014J(\u0010>\u001a\u0002022\u0006\u0010?\u001a\u00020\u00162\u0006\u0010@\u001a\u00020\u00162\u0006\u0010A\u001a\u00020\u00162\u0006\u0010B\u001a\u00020\u0016H\u0014J\u001e\u0010C\u001a\u0002022\u0006\u0010D\u001a\u00020\"2\u0006\u0010E\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u0016J\u0010\u0010F\u001a\u0002022\u0006\u0010E\u001a\u00020\u000bH\u0002J\b\u0010G\u001a\u000202H\u0002R\u0016\u0010\u0007\u001a\n \t*\u0004\u0018\u00010\b0\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\f\u001a\u00020\r8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u000e\u0010\u000fR\u001b\u0010\u0012\u001a\u00020\r8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u0011\u001a\u0004\b\u0013\u0010\u000fR\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u0017\u001a\u00020\r8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u0011\u001a\u0004\b\u0018\u0010\u000fR\u000e\u0010\u001a\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\"X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020%X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020'X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020'X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020%X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020'X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020'X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010-\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\"\u00100\u001a\n\u0012\u0004\u0012\u000202\u0018\u000101X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b3\u00104\"\u0004\b5\u00106R\u000e\u00107\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00108\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006H"}, d2 = {"Lcom/life/humanaction/staisport/wigth/SpiritLevelView;", "Landroid/view/View;", "context", "Landroid/content/Context;", "attributeSet", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "arcAnimator", "Landroid/animation/ValueAnimator;", "kotlin.jvm.PlatformType", "arcSweepAngle", "", "arrowDownBitmap", "Landroid/graphics/Bitmap;", "getArrowDownBitmap", "()Landroid/graphics/Bitmap;", "arrowDownBitmap$delegate", "Lkotlin/Lazy;", "arrowOkBitmap", "getArrowOkBitmap", "arrowOkBitmap$delegate", "arrowStatus", "", "arrowUpBitmap", "getArrowUpBitmap", "arrowUpBitmap$delegate", "bgColor", "circleRadius", "circleX", "circleY", "defaultResColor", "dottedCircleRadius", "heightResColor", "isPreparing", "", "lastMoveAnimatorValue", "mArcRect", "Landroid/graphics/RectF;", "mCirclePaint", "Landroid/graphics/Paint;", "mDottedPaint", "mRect", "mRectPaint", "mSolidPaint", "maxMoveValue", "moveAnimator", "moveAnimatorValue", "moveValue", "prepareSuccessCallback", "Lkotlin/Function0;", "", "getPrepareSuccessCallback", "()Lkotlin/jvm/functions/Function0;", "setPrepareSuccessCallback", "(Lkotlin/jvm/functions/Function0;)V", "rectHorPadding", "rectVerPadding", CommonNetImpl.CANCEL, "getArrowBitmap", "onDraw", "canvas", "Landroid/graphics/Canvas;", "onSizeChanged", IAdInterListener.AdReqParam.WIDTH, "h", "oldw", "oldh", br.b.Code, "isSuccess", "percent", "setMovePercent", "startMoveAnimator", "STAIsport_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSpiritLevelView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SpiritLevelView.kt\ncom/life/humanaction/staisport/wigth/SpiritLevelView\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,227:1\n1#2:228\n*E\n"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class SpiritLevelView extends View {
    private final ValueAnimator arcAnimator;
    private float arcSweepAngle;

    /* renamed from: arrowDownBitmap$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy arrowDownBitmap;

    /* renamed from: arrowOkBitmap$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy arrowOkBitmap;
    private int arrowStatus;

    /* renamed from: arrowUpBitmap$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy arrowUpBitmap;
    private final int bgColor;
    private float circleRadius;
    private float circleX;
    private float circleY;
    private final int defaultResColor;
    private float dottedCircleRadius;
    private final int heightResColor;
    private boolean isPreparing;
    private float lastMoveAnimatorValue;
    private RectF mArcRect;

    @NotNull
    private final Paint mCirclePaint;

    @NotNull
    private final Paint mDottedPaint;
    private RectF mRect;

    @NotNull
    private final Paint mRectPaint;

    @NotNull
    private final Paint mSolidPaint;
    private float maxMoveValue;

    @Nullable
    private ValueAnimator moveAnimator;
    private float moveAnimatorValue;
    private float moveValue;

    @Nullable
    private Function0<Unit> prepareSuccessCallback;
    private final int rectHorPadding;
    private final int rectVerPadding;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SpiritLevelView(@NotNull final Context context, @NotNull AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attributeSet, "attributeSet");
        int parseColor = Color.parseColor("#929191");
        this.bgColor = parseColor;
        int parseColor2 = Color.parseColor("#929191");
        this.defaultResColor = parseColor2;
        int resourceColor = AiSDKExtKt.toResourceColor(R.color.tt_tv_orange, context);
        this.heightResColor = resourceColor;
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint.setStrokeWidth(AiSDKExtKt.getDp(4));
        paint.setColor(parseColor);
        this.mRectPaint = paint;
        Paint paint2 = new Paint();
        paint2.setAntiAlias(true);
        paint2.setStyle(Paint.Style.FILL);
        paint2.setColor(parseColor2);
        this.mCirclePaint = paint2;
        Paint paint3 = new Paint();
        paint3.setAntiAlias(true);
        paint3.setStyle(style);
        paint3.setStrokeWidth(AiSDKExtKt.getDp(2));
        paint3.setColor(parseColor);
        paint3.setPathEffect(new DashPathEffect(new float[]{AiSDKExtKt.getDp(4), AiSDKExtKt.getDp(4)}, 0.0f));
        this.mDottedPaint = paint3;
        Paint paint4 = new Paint();
        paint4.setAntiAlias(true);
        paint4.setStyle(style);
        paint4.setStrokeWidth(AiSDKExtKt.getDp(6));
        paint4.setColor(resourceColor);
        paint4.setStrokeCap(Paint.Cap.ROUND);
        this.mSolidPaint = paint4;
        this.rectVerPadding = AiSDKExtKt.getDp(30);
        this.rectHorPadding = AiSDKExtKt.getDp(4);
        final ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 360.0f);
        ofFloat.setInterpolator(new AccelerateInterpolator());
        ofFloat.setDuration(1500L);
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: xu0
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                SpiritLevelView.arcAnimator$lambda$7$lambda$6(SpiritLevelView.this, ofFloat, valueAnimator);
            }
        });
        this.arcAnimator = ofFloat;
        this.arrowUpBitmap = LazyKt.lazy(new Function0<Bitmap>() { // from class: com.life.humanaction.staisport.wigth.SpiritLevelView$arrowUpBitmap$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final Bitmap invoke() {
                Bitmap decodeResource = BitmapFactory.decodeResource(context.getResources(), R.mipmap.ai_arrow_up);
                Intrinsics.checkNotNullExpressionValue(decodeResource, "decodeResource(\n        …map.ai_arrow_up\n        )");
                return AiSDKExtKt.postScale(decodeResource, 0.78f);
            }
        });
        this.arrowDownBitmap = LazyKt.lazy(new Function0<Bitmap>() { // from class: com.life.humanaction.staisport.wigth.SpiritLevelView$arrowDownBitmap$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final Bitmap invoke() {
                Bitmap decodeResource = BitmapFactory.decodeResource(context.getResources(), R.mipmap.ai_arrow_down);
                Intrinsics.checkNotNullExpressionValue(decodeResource, "decodeResource(\n        …p.ai_arrow_down\n        )");
                return AiSDKExtKt.postScale(decodeResource, 0.78f);
            }
        });
        this.arrowOkBitmap = LazyKt.lazy(new Function0<Bitmap>() { // from class: com.life.humanaction.staisport.wigth.SpiritLevelView$arrowOkBitmap$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final Bitmap invoke() {
                Bitmap decodeResource = BitmapFactory.decodeResource(context.getResources(), R.mipmap.ai_arrow_ok);
                Intrinsics.checkNotNullExpressionValue(decodeResource, "decodeResource(\n        …map.ai_arrow_ok\n        )");
                return AiSDKExtKt.postScale(decodeResource, 0.78f);
            }
        });
        this.arrowStatus = 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void arcAnimator$lambda$7$lambda$6(final SpiritLevelView this$0, ValueAnimator valueAnimator, ValueAnimator valueAnimator2) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Object animatedValue = valueAnimator2.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float floatValue = ((Float) animatedValue).floatValue();
        this$0.arcSweepAngle = floatValue;
        if (floatValue == 360.0f) {
            this$0.mRectPaint.setColor(this$0.heightResColor);
            this$0.arrowStatus = 0;
            AiSDKExtKt.hapticFeedback(this$0);
            Handler handler = this$0.getHandler();
            if (handler != null) {
                handler.postDelayed(new Runnable() { // from class: wu0
                    @Override // java.lang.Runnable
                    public final void run() {
                        SpiritLevelView.arcAnimator$lambda$7$lambda$6$lambda$4(SpiritLevelView.this);
                    }
                }, 500L);
            } else {
                Function0<Unit> function0 = this$0.prepareSuccessCallback;
                if (function0 != null) {
                    function0.invoke();
                }
            }
        }
        this$0.invalidate();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void arcAnimator$lambda$7$lambda$6$lambda$4(SpiritLevelView this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Function0<Unit> function0 = this$0.prepareSuccessCallback;
        if (function0 != null) {
            function0.invoke();
        }
    }

    private final Bitmap getArrowBitmap() {
        int i = this.arrowStatus;
        return i != 1 ? i != 2 ? getArrowOkBitmap() : getArrowDownBitmap() : getArrowUpBitmap();
    }

    private final Bitmap getArrowDownBitmap() {
        return (Bitmap) this.arrowDownBitmap.getValue();
    }

    private final Bitmap getArrowOkBitmap() {
        return (Bitmap) this.arrowOkBitmap.getValue();
    }

    private final Bitmap getArrowUpBitmap() {
        return (Bitmap) this.arrowUpBitmap.getValue();
    }

    private final void setMovePercent(float percent) {
        this.moveValue = this.maxMoveValue * percent;
        startMoveAnimator();
        this.lastMoveAnimatorValue = this.moveValue;
    }

    private final void startMoveAnimator() {
        ValueAnimator valueAnimator;
        ValueAnimator valueAnimator2 = this.moveAnimator;
        if (valueAnimator2 != null && valueAnimator2.isRunning() && (valueAnimator = this.moveAnimator) != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.lastMoveAnimatorValue, this.moveValue);
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: yu0
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator3) {
                SpiritLevelView.startMoveAnimator$lambda$9$lambda$8(SpiritLevelView.this, valueAnimator3);
            }
        });
        ofFloat.setDuration(200L);
        ofFloat.setInterpolator(new AccelerateInterpolator());
        this.moveAnimator = ofFloat;
        ofFloat.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void startMoveAnimator$lambda$9$lambda$8(SpiritLevelView this$0, ValueAnimator valueAnimator) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Object animatedValue = valueAnimator.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        this$0.moveAnimatorValue = ((Float) animatedValue).floatValue();
        this$0.invalidate();
    }

    public final void cancel() {
        this.arrowStatus = 0;
        this.isPreparing = false;
        this.arcAnimator.cancel();
        invalidate();
    }

    @Nullable
    public final Function0<Unit> getPrepareSuccessCallback() {
        return this.prepareSuccessCallback;
    }

    @Override // android.view.View
    public void onDraw(@Nullable Canvas canvas) {
        RectF rectF;
        super.onDraw(canvas);
        if (canvas != null) {
            RectF rectF2 = this.mRect;
            if (rectF2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mRect");
                rectF2 = null;
            }
            canvas.drawRoundRect(rectF2, getWidth() / 2.0f, getWidth() / 2.0f, this.mRectPaint);
        }
        this.mCirclePaint.setColor(this.isPreparing ? this.heightResColor : this.defaultResColor);
        if (canvas != null) {
            canvas.drawCircle(this.circleX, this.circleY + this.moveAnimatorValue, this.circleRadius, this.mCirclePaint);
        }
        Bitmap arrowBitmap = getArrowBitmap();
        if (canvas != null) {
            canvas.drawBitmap(arrowBitmap, this.circleX - (arrowBitmap.getWidth() / 2.0f), (this.circleY + this.moveAnimatorValue) - (arrowBitmap.getHeight() / 2), this.mCirclePaint);
        }
        if (canvas != null) {
            canvas.drawCircle(getWidth() / 2.0f, getHeight() / 2.0f, this.dottedCircleRadius, this.mDottedPaint);
        }
        if (!this.isPreparing || canvas == null) {
            return;
        }
        RectF rectF3 = this.mArcRect;
        if (rectF3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mArcRect");
            rectF = null;
        } else {
            rectF = rectF3;
        }
        canvas.drawArc(rectF, -90.0f, this.arcSweepAngle, false, this.mSolidPaint);
    }

    @Override // android.view.View
    public void onSizeChanged(int w, int h, int oldw, int oldh) {
        super.onSizeChanged(w, h, oldw, oldh);
        this.mRect = new RectF(this.rectVerPadding, this.rectHorPadding, getWidth() - this.rectVerPadding, getHeight() - this.rectHorPadding);
        float width = (getWidth() / 2.0f) * 0.9f;
        this.dottedCircleRadius = width;
        this.circleRadius = width * 0.8f;
        this.circleX = getWidth() / 2.0f;
        this.circleY = this.circleRadius + 25.0f;
        float f = 2;
        this.maxMoveValue = getHeight() - (this.circleRadius * f);
        float width2 = (getWidth() - (this.dottedCircleRadius * f)) / 2.0f;
        float height = (getHeight() - (this.dottedCircleRadius * f)) / 2.0f;
        float f2 = this.dottedCircleRadius;
        this.mArcRect = new RectF(width2, height, (f2 * f) + width2, (f2 * f) + height);
    }

    public final void prepare(boolean isSuccess, float percent, int arrowStatus) {
        if (this.arcSweepAngle == 360.0f) {
            return;
        }
        setMovePercent(percent);
        if (!isSuccess) {
            this.arrowStatus = arrowStatus;
            this.isPreparing = false;
            this.arcAnimator.cancel();
            invalidate();
            return;
        }
        if (this.isPreparing) {
            return;
        }
        this.isPreparing = true;
        this.arcAnimator.start();
        AiSDKExtKt.hapticFeedback(this);
    }

    public final void setPrepareSuccessCallback(@Nullable Function0<Unit> function0) {
        this.prepareSuccessCallback = function0;
    }
}
