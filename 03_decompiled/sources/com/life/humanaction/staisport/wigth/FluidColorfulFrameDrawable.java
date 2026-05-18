package com.life.humanaction.staisport.wigth;

import android.animation.ObjectAnimator;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.SweepGradient;
import android.graphics.drawable.Drawable;
import android.view.animation.LinearInterpolator;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.google.android.exoplayer2.ExoPlayer;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.huawei.hms.ads.jsb.constant.Constant;
import com.life.humanaction.staisport.utils.AiSDKExtKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0014\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0017\u001a\u00020\u0018J\u0010\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u001bH\u0016J\b\u0010\u001c\u001a\u00020\u001dH\u0016J\u0010\u0010\u001e\u001a\u00020\u00182\u0006\u0010\u001f\u001a\u00020\u001dH\u0016J(\u0010 \u001a\u00020\u00182\u0006\u0010!\u001a\u00020\u001d2\u0006\u0010\"\u001a\u00020\u001d2\u0006\u0010#\u001a\u00020\u001d2\u0006\u0010$\u001a\u00020\u001dH\u0016J\u000e\u0010%\u001a\u00020\u00182\u0006\u0010&\u001a\u00020\u001dJ\u0012\u0010'\u001a\u00020\u00182\b\u0010(\u001a\u0004\u0018\u00010)H\u0016J\u0006\u0010*\u001a\u00020\u0018R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u000b\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b@BX\u0082\u000e¢\u0006\b\n\u0000\"\u0004\b\f\u0010\rR\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006+"}, d2 = {"Lcom/life/humanaction/staisport/wigth/FluidColorfulFrameDrawable;", "Landroid/graphics/drawable/Drawable;", "()V", "bounds", "Landroid/graphics/RectF;", "colors", "", "defaultRadius", "", "defaultStrokeWidth", "value", "degree", "setDegree", "(F)V", "fluidAnim", "Landroid/animation/ObjectAnimator;", "mtx", "Landroid/graphics/Matrix;", "paint", "Landroid/graphics/Paint;", "positions", "", "rectF", "cancelFluid", "", MediationConstant.RIT_TYPE_DRAW, "canvas", "Landroid/graphics/Canvas;", "getOpacity", "", "setAlpha", "alpha", "setBounds", TtmlNode.LEFT, Constant.MAP_KEY_TOP, "right", "bottom", "setColor", "level", "setColorFilter", "colorFilter", "Landroid/graphics/ColorFilter;", "startFluid", "STAIsport_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFluidColorfulFrameDrawable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FluidColorfulFrameDrawable.kt\ncom/life/humanaction/staisport/wigth/FluidColorfulFrameDrawable\n+ 2 Color.kt\nandroidx/core/graphics/ColorKt\n*L\n1#1,145:1\n441#2:146\n441#2:147\n441#2:148\n441#2:149\n441#2:150\n441#2:151\n441#2:152\n441#2:153\n441#2:154\n441#2:155\n441#2:156\n441#2:157\n441#2:158\n441#2:159\n441#2:160\n441#2:161\n441#2:162\n441#2:163\n441#2:164\n441#2:165\n441#2:166\n441#2:167\n441#2:168\n441#2:169\n441#2:170\n*S KotlinDebug\n*F\n+ 1 FluidColorfulFrameDrawable.kt\ncom/life/humanaction/staisport/wigth/FluidColorfulFrameDrawable\n*L\n47#1:146\n48#1:147\n49#1:148\n50#1:149\n51#1:150\n105#1:151\n106#1:152\n107#1:153\n108#1:154\n109#1:155\n112#1:156\n113#1:157\n114#1:158\n115#1:159\n116#1:160\n119#1:161\n120#1:162\n121#1:163\n122#1:164\n123#1:165\n127#1:166\n128#1:167\n129#1:168\n130#1:169\n131#1:170\n*E\n"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class FluidColorfulFrameDrawable extends Drawable {
    private RectF bounds;

    @NotNull
    private int[] colors;
    private final float defaultRadius;
    private final float defaultStrokeWidth;
    private float degree;

    @Nullable
    private ObjectAnimator fluidAnim;

    @NotNull
    private final Matrix mtx;

    @NotNull
    private final Paint paint;

    @NotNull
    private final float[] positions;

    @NotNull
    private final RectF rectF;

    public FluidColorfulFrameDrawable() {
        Paint paint = new Paint(1);
        this.paint = paint;
        this.rectF = new RectF();
        this.defaultRadius = AiSDKExtKt.getDp(12);
        float dp = AiSDKExtKt.getDp(5);
        this.defaultStrokeWidth = dp;
        this.mtx = new Matrix();
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(dp);
        this.colors = new int[]{Color.parseColor("#00000000"), Color.parseColor("#00000000"), Color.parseColor("#00000000"), Color.parseColor("#00000000"), Color.parseColor("#00000000")};
        this.positions = new float[]{0.0f, 0.1f, 0.5f, 0.7f, 1.0f};
    }

    private final void setDegree(float f) {
        this.degree = f;
        invalidateSelf();
    }

    public final void cancelFluid() {
        ObjectAnimator objectAnimator = this.fluidAnim;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(@NotNull Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        this.mtx.reset();
        Matrix matrix = this.mtx;
        float f = this.degree;
        RectF rectF = this.bounds;
        RectF rectF2 = null;
        if (rectF == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bounds");
            rectF = null;
        }
        float centerX = rectF.centerX();
        RectF rectF3 = this.bounds;
        if (rectF3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bounds");
        } else {
            rectF2 = rectF3;
        }
        matrix.setRotate(f, centerX, rectF2.centerY());
        Shader shader = this.paint.getShader();
        Intrinsics.checkNotNull(shader, "null cannot be cast to non-null type android.graphics.SweepGradient");
        ((SweepGradient) shader).setLocalMatrix(this.mtx);
        RectF rectF4 = this.rectF;
        float f2 = this.defaultRadius;
        canvas.drawRoundRect(rectF4, f2, f2, this.paint);
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int alpha) {
        this.paint.setAlpha(alpha);
    }

    @Override // android.graphics.drawable.Drawable
    public void setBounds(int left, int top2, int right, int bottom) {
        super.setBounds(left, top2, right, bottom);
        RectF rectF = new RectF(left, top2, right, bottom);
        this.bounds = rectF;
        RectF rectF2 = this.rectF;
        float f = this.defaultStrokeWidth;
        float f2 = 2;
        rectF2.left = f / f2;
        rectF2.top = f / f2;
        rectF2.right = rectF.width() - (this.defaultStrokeWidth / f2);
        RectF rectF3 = this.rectF;
        RectF rectF4 = this.bounds;
        RectF rectF5 = null;
        if (rectF4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bounds");
            rectF4 = null;
        }
        rectF3.bottom = rectF4.height() - (this.defaultStrokeWidth / f2);
        Paint paint = this.paint;
        RectF rectF6 = this.bounds;
        if (rectF6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bounds");
            rectF6 = null;
        }
        float centerX = rectF6.centerX();
        RectF rectF7 = this.bounds;
        if (rectF7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bounds");
        } else {
            rectF5 = rectF7;
        }
        paint.setShader(new SweepGradient(centerX, rectF5.centerY(), this.colors, this.positions));
    }

    public final void setColor(int level) {
        this.colors = level != 2 ? level != 3 ? level != 4 ? new int[]{Color.parseColor("#00000000"), Color.parseColor("#00000000"), Color.parseColor("#00000000"), Color.parseColor("#00000000"), Color.parseColor("#00000000")} : new int[]{Color.parseColor("#1C04A1"), Color.parseColor("#1C04A1"), Color.parseColor("#1C04A1"), Color.parseColor("#DF00F1"), Color.parseColor("#1C04A1")} : new int[]{Color.parseColor("#AAFE71"), Color.parseColor("#AAFE71"), Color.parseColor("#AAFE71"), Color.parseColor("#FA6400"), Color.parseColor("#AAFE71")} : new int[]{Color.parseColor("#FFD79A"), Color.parseColor("#FFD79A"), Color.parseColor("#FFD79A"), Color.parseColor("#FA6400"), Color.parseColor("#FFD79A")};
        Paint paint = this.paint;
        RectF rectF = this.bounds;
        RectF rectF2 = null;
        if (rectF == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bounds");
            rectF = null;
        }
        float centerX = rectF.centerX();
        RectF rectF3 = this.bounds;
        if (rectF3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bounds");
        } else {
            rectF2 = rectF3;
        }
        paint.setShader(new SweepGradient(centerX, rectF2.centerY(), this.colors, this.positions));
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(@Nullable ColorFilter colorFilter) {
        this.paint.setColorFilter(colorFilter);
    }

    public final void startFluid() {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this, "degree", 0.0f, 360.0f);
        ofFloat.setDuration(ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS);
        ofFloat.setInterpolator(new LinearInterpolator());
        ofFloat.setRepeatCount(-1);
        ofFloat.start();
        this.fluidAnim = ofFloat;
    }
}
