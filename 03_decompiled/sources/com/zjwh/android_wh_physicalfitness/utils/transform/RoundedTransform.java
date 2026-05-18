package com.zjwh.android_wh_physicalfitness.utils.transform;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool;
import com.bumptech.glide.load.resource.bitmap.BitmapTransformation;
import java.io.UnsupportedEncodingException;
import java.security.MessageDigest;
import org.xutils.common.util.DensityUtil;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class RoundedTransform extends BitmapTransformation {
    private static final String ID = "com.zjwh.android_wh_physicalfitness.utils.transform.RoundedTransform";

    @Override // com.bumptech.glide.load.Key
    public boolean equals(Object o) {
        return o instanceof RoundedTransform;
    }

    @Override // com.bumptech.glide.load.Key
    public int hashCode() {
        return 1012246617;
    }

    @Override // com.bumptech.glide.load.resource.bitmap.BitmapTransformation
    public Bitmap transform(@NonNull BitmapPool pool, @NonNull Bitmap toTransform, int outWidth, int outHeight) {
        Bitmap bitmap = pool.get(toTransform.getWidth(), toTransform.getHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmap);
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        Rect rect = new Rect(0, 0, toTransform.getWidth(), toTransform.getHeight());
        RectF rectF = new RectF(rect);
        float dip2px = DensityUtil.dip2px(4.0f);
        canvas.drawRoundRect(rectF, dip2px, dip2px, paint);
        float f = rectF.bottom;
        canvas.drawRect(0.0f, f - dip2px, dip2px, f, paint);
        float f2 = rectF.right;
        float f3 = rectF.bottom;
        canvas.drawRect(f2 - dip2px, f3 - dip2px, f2, f3, paint);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        canvas.drawBitmap(toTransform, rect, rect, paint);
        return bitmap;
    }

    @Override // com.bumptech.glide.load.Key
    public void updateDiskCacheKey(MessageDigest messageDigest) {
        try {
            messageDigest.update(ID.getBytes("UTF-8"));
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
        }
    }
}
