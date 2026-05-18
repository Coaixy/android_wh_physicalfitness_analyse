package com.hihonor.adsdk.base.net.glide;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import androidx.annotation.NonNull;
import com.bumptech.glide.Glide;
import com.bumptech.glide.load.Transformation;
import com.bumptech.glide.load.engine.Resource;
import com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool;
import com.bumptech.glide.load.resource.bitmap.BitmapResource;
import java.security.MessageDigest;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class a implements Transformation<Bitmap> {
    private BitmapPool hnadsa;
    private float hnadsb;
    private boolean hnadsc;
    private boolean hnadsd;
    private boolean hnadse;
    private boolean hnadsf;

    public a(Context context, float f) {
        this.hnadsa = Glide.get(context).getBitmapPool();
        this.hnadsb = f;
    }

    public void hnadsa(boolean z, boolean z2, boolean z3, boolean z4) {
        this.hnadsc = z;
        this.hnadsd = z2;
        this.hnadse = z4;
        this.hnadsf = z3;
    }

    @Override // com.bumptech.glide.load.Transformation
    @NonNull
    public Resource<Bitmap> transform(@NonNull Context context, @NonNull Resource<Bitmap> resource, int i, int i2) {
        int height;
        int i3;
        Bitmap bitmap = resource.get();
        if (i > i2 && i != 0 && i2 != 0) {
            float f = i2;
            float f2 = i;
            height = bitmap.getWidth();
            i3 = (int) (bitmap.getWidth() * (f / f2));
            if (i3 > bitmap.getHeight()) {
                i3 = bitmap.getHeight();
                height = (int) (bitmap.getHeight() * (f2 / f));
            }
        } else if (i >= i2 || i == 0 || i2 == 0) {
            height = bitmap.getHeight();
            i3 = height;
        } else {
            float f3 = i;
            float f4 = i2;
            int height2 = bitmap.getHeight();
            int height3 = (int) (bitmap.getHeight() * (f3 / f4));
            if (height3 > bitmap.getWidth()) {
                height = bitmap.getWidth();
                i3 = (int) (bitmap.getWidth() * (f4 / f3));
            } else {
                height = height3;
                i3 = height2;
            }
        }
        if (i2 != 0 && i3 != 0) {
            this.hnadsb *= i3 / i2;
        }
        BitmapPool bitmapPool = this.hnadsa;
        Bitmap.Config config = Bitmap.Config.ARGB_8888;
        Bitmap bitmap2 = bitmapPool.get(height, i3, config);
        if (bitmap2 == null) {
            bitmap2 = Bitmap.createBitmap(height, i3, config);
        }
        Canvas canvas = new Canvas(bitmap2);
        Paint paint = new Paint();
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
        int width = (bitmap.getWidth() - height) / 2;
        int height4 = (bitmap.getHeight() - i3) / 2;
        if (width != 0 || height4 != 0) {
            Matrix matrix = new Matrix();
            matrix.setTranslate(-width, -height4);
            bitmapShader.setLocalMatrix(matrix);
        }
        paint.setShader(bitmapShader);
        paint.setAntiAlias(true);
        RectF rectF = new RectF(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight());
        float f5 = this.hnadsb;
        canvas.drawRoundRect(rectF, f5, f5, paint);
        if (!this.hnadsc) {
            float f6 = this.hnadsb;
            canvas.drawRect(0.0f, 0.0f, f6, f6, paint);
        }
        if (!this.hnadsd) {
            canvas.drawRect(canvas.getWidth() - this.hnadsb, 0.0f, canvas.getWidth(), this.hnadsb, paint);
        }
        if (!this.hnadse) {
            float height5 = canvas.getHeight();
            float f7 = this.hnadsb;
            canvas.drawRect(0.0f, height5 - f7, f7, canvas.getHeight(), paint);
        }
        if (!this.hnadsf) {
            canvas.drawRect(canvas.getWidth() - this.hnadsb, canvas.getHeight() - this.hnadsb, canvas.getWidth(), canvas.getHeight(), paint);
        }
        return BitmapResource.obtain(bitmap2, this.hnadsa);
    }

    @Override // com.bumptech.glide.load.Key
    public void updateDiskCacheKey(@NonNull MessageDigest messageDigest) {
    }
}
