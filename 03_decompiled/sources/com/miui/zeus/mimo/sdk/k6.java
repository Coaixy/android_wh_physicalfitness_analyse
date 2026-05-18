package com.miui.zeus.mimo.sdk;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.Key;
import com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool;
import com.bumptech.glide.load.resource.bitmap.BitmapTransformation;
import com.bumptech.glide.load.resource.bitmap.TransformationUtils;
import com.google.common.base.Ascii;
import java.nio.ByteBuffer;
import java.security.MessageDigest;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class k6 extends BitmapTransformation {
    public static final byte[] d = ijiami_1011.s.s.s.d(new byte[]{83, 94, 8, 75, 91, 8, Ascii.DC4, 12, Ascii.FS, 74, 82, 19, 67, Ascii.US, 8, 12, 91, 14, 79, Ascii.SYN, 86, 91, Ascii.EM, 19, 68, 88, 9, Ascii.SYN, Ascii.CAN, 35, 14, Ascii.ETB, 86, 85, 69, 49, 89, 69, 13, 55, 89, Ascii.DC4, 15, 1, 87, 84, 116, 9, 66, 95, 0, Ascii.ETB, 69, 53, 19, 4, 92, 67, 81, 9, 66, 92, 4, 17, 95, 14, 15}, "01ee6a").getBytes(Key.CHARSET);

    /* renamed from: a, reason: collision with root package name */
    public int f6777a;
    public int b;
    public int c;

    public k6(int i, int i2, int i3) {
        this.f6777a = i;
        this.b = i2;
        this.c = i3;
    }

    @Override // com.bumptech.glide.load.Key
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || k6.class != obj.getClass()) {
            return false;
        }
        k6 k6Var = (k6) obj;
        return this.f6777a == k6Var.f6777a && this.b == k6Var.b && this.c == k6Var.c;
    }

    @Override // com.bumptech.glide.load.Key
    public int hashCode() {
        return (((this.f6777a * 31) + this.b) * 31) + this.c;
    }

    @Override // com.bumptech.glide.load.resource.bitmap.BitmapTransformation
    public Bitmap transform(@NonNull BitmapPool bitmapPool, @NonNull Bitmap bitmap, int i, int i2) {
        Bitmap roundedCorners = TransformationUtils.roundedCorners(bitmapPool, bitmap, this.f6777a);
        if (roundedCorners == null) {
            roundedCorners = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
        }
        Canvas canvas = new Canvas(roundedCorners);
        if (this.b > 0) {
            Paint paint = new Paint(1);
            paint.setStyle(Paint.Style.STROKE);
            paint.setColor(this.c);
            paint.setStrokeWidth(this.b);
            RectF rectF = new RectF(0.0f, 0.0f, i, i2);
            float f = this.f6777a;
            canvas.drawRoundRect(rectF, f, f, paint);
        }
        return roundedCorners;
    }

    @Override // com.bumptech.glide.load.Key
    public void updateDiskCacheKey(@NonNull MessageDigest messageDigest) {
        messageDigest.update(d);
        messageDigest.update(ByteBuffer.allocate(12).putInt(this.f6777a).putInt(this.b).putInt(this.c).array());
    }
}
