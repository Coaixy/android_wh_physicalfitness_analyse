package com.zjwh.android_wh_physicalfitness.net.glide;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.SweepGradient;
import android.os.Build;
import android.util.DisplayMetrics;
import android.view.WindowManager;
import com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool;
import com.bumptech.glide.load.resource.bitmap.BitmapTransformation;
import java.security.MessageDigest;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u001dB-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0010H\u0002J$\u0010\u0014\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0010H\u0002J*\u0010\u0015\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u0005H\u0014J\u0010\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001cH\u0016R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/net/glide/GlideCircleTransform;", "Lcom/bumptech/glide/load/resource/bitmap/BitmapTransformation;", "context", "Landroid/content/Context;", "borderWidth", "", "borderColor", "round", "borderColors", "", "(Landroid/content/Context;III[I)V", "mBorderPaint", "Landroid/graphics/Paint;", "mBorderWidth", "", "circleCrop", "Landroid/graphics/Bitmap;", "pool", "Lcom/bumptech/glide/load/engine/bitmap_recycle/BitmapPool;", "source", "filletCrop", "transform", "toTransform", "outWidth", "outHeight", "updateDiskCacheKey", "", "messageDigest", "Ljava/security/MessageDigest;", "ScreenUtil", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class GlideCircleTransform extends BitmapTransformation {

    @NotNull
    private int[] borderColors;

    @NotNull
    private final Context context;

    @Nullable
    private final Paint mBorderPaint;
    private final float mBorderWidth;
    private final int round;

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\bÂ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\bJ\u000e\u0010\t\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\bR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/net/glide/GlideCircleTransform$ScreenUtil;", "", "()V", "screenHeight", "", "screenWidth", "getScreenHeight", "context", "Landroid/content/Context;", "getScreenWidth", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class ScreenUtil {

        @NotNull
        public static final ScreenUtil INSTANCE = new ScreenUtil();
        private static int screenHeight;
        private static int screenWidth;

        private ScreenUtil() {
        }

        public final int getScreenHeight(@NotNull Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            int i = screenHeight;
            if (i != 0) {
                return i;
            }
            DisplayMetrics displayMetrics = new DisplayMetrics();
            Object systemService = context.getSystemService("window");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.WindowManager");
            ((WindowManager) systemService).getDefaultDisplay().getMetrics(displayMetrics);
            int i2 = displayMetrics.heightPixels;
            screenHeight = i2;
            return i2;
        }

        public final int getScreenWidth(@NotNull Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            int i = screenWidth;
            if (i != 0) {
                return i;
            }
            DisplayMetrics displayMetrics = new DisplayMetrics();
            Object systemService = context.getSystemService("window");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.WindowManager");
            ((WindowManager) systemService).getDefaultDisplay().getMetrics(displayMetrics);
            int i2 = displayMetrics.widthPixels;
            screenWidth = i2;
            return i2;
        }
    }

    public GlideCircleTransform(@NotNull Context context, int i, int i2, int i3, @NotNull int[] borderColors) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(borderColors, "borderColors");
        this.context = context;
        this.round = i3;
        this.borderColors = borderColors;
        float f = i;
        this.mBorderWidth = Resources.getSystem().getDisplayMetrics().density * f;
        Paint paint = new Paint();
        this.mBorderPaint = paint;
        paint.setDither(true);
        paint.setAntiAlias(true);
        paint.setColor(i2 == -1 ? -16777216 : i2);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(i == -1 ? 4.0f : f);
    }

    private final Bitmap circleCrop(BitmapPool pool, Bitmap source) {
        if (source == null) {
            return null;
        }
        float f = 2;
        int min = (int) (Math.min(source.getWidth(), source.getHeight()) - (this.mBorderWidth / f));
        Bitmap createBitmap = Bitmap.createBitmap(source, (source.getWidth() - min) / 2, (source.getHeight() - min) / 2, min, min);
        Intrinsics.checkNotNullExpressionValue(createBitmap, "createBitmap(...)");
        Bitmap bitmap = pool.get(min, min, Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmap, "get(...)");
        Canvas canvas = new Canvas(bitmap);
        Paint paint = new Paint();
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        paint.setShader(new BitmapShader(createBitmap, tileMode, tileMode));
        paint.setAntiAlias(true);
        float f2 = min / 2.0f;
        canvas.drawCircle(f2, f2, f2, paint);
        if (this.mBorderPaint != null) {
            if ((true ^ (this.borderColors.length == 0)) && Build.VERSION.SDK_INT >= 29) {
                this.mBorderPaint.setShader(new SweepGradient(f2, f2, this.borderColors, (float[]) null));
            }
            canvas.drawCircle(f2, f2, f2 - (this.mBorderWidth / f), this.mBorderPaint);
        }
        return bitmap;
    }

    private final Bitmap filletCrop(Context context, BitmapPool pool, Bitmap source) {
        if (source == null) {
            return null;
        }
        int width = source.getWidth();
        ScreenUtil screenUtil = ScreenUtil.INSTANCE;
        int min = Math.min(width, screenUtil.getScreenWidth(context));
        int min2 = Math.min(source.getHeight(), screenUtil.getScreenHeight(context));
        float f = this.mBorderWidth;
        int i = (int) (min - f);
        int i2 = (int) (min2 - f);
        Bitmap createBitmap = Bitmap.createBitmap(source, 0, 0, i, i2);
        Intrinsics.checkNotNullExpressionValue(createBitmap, "createBitmap(...)");
        Bitmap bitmap = pool.get(min, min2, Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmap, "get(...)");
        Canvas canvas = new Canvas(bitmap);
        Paint paint = new Paint();
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        paint.setShader(new BitmapShader(createBitmap, tileMode, tileMode));
        paint.setAntiAlias(true);
        float f2 = this.mBorderWidth;
        float f3 = i;
        float f4 = i2;
        RectF rectF = new RectF(f2, f2, f3, f4);
        int i3 = this.round;
        canvas.drawRoundRect(rectF, i3, i3, paint);
        if (this.mBorderPaint != null) {
            if ((true ^ (this.borderColors.length == 0)) && Build.VERSION.SDK_INT >= 29) {
                float min3 = Math.min(min, min2) / 2.0f;
                this.mBorderPaint.setShader(new SweepGradient(min3, min3, this.borderColors, (float[]) null));
            }
            float f5 = this.mBorderWidth;
            RectF rectF2 = new RectF(f5, f5, f3, f4);
            int i4 = this.round;
            canvas.drawRoundRect(rectF2, i4, i4, this.mBorderPaint);
        }
        return bitmap;
    }

    @Override // com.bumptech.glide.load.resource.bitmap.BitmapTransformation
    @Nullable
    public Bitmap transform(@NotNull BitmapPool pool, @NotNull Bitmap toTransform, int outWidth, int outHeight) {
        Intrinsics.checkNotNullParameter(pool, "pool");
        Intrinsics.checkNotNullParameter(toTransform, "toTransform");
        return this.round > 0 ? filletCrop(this.context, pool, toTransform) : circleCrop(pool, toTransform);
    }

    @Override // com.bumptech.glide.load.Key
    public void updateDiskCacheKey(@NotNull MessageDigest messageDigest) {
        Intrinsics.checkNotNullParameter(messageDigest, "messageDigest");
    }
}
