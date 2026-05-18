package com.zjwh.android_wh_physicalfitness.view;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.zjwh.android_wh_physicalfitness.utils.ViewUtils;
import java.util.HashMap;
import org.xutils.common.util.DensityUtil;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class Star {
    static HashMap<Integer, Bitmap> bitmapMap = new HashMap<>();
    Bitmap bitmap;
    int height;
    float rotation;
    float rotationSpeed;
    float speed;
    int width;
    float x;
    float y;

    public static Star createStar(float xRange, int resId, Context context) {
        Star star = new Star();
        Bitmap decodeResource = BitmapFactory.decodeResource(context.getResources(), resId);
        star.width = decodeResource.getWidth();
        star.height = decodeResource.getHeight();
        star.x = ((float) Math.random()) * (xRange - star.width);
        star.y = 0.0f - (star.height + (((float) Math.random()) * DensityUtil.getScreenHeight()));
        star.speed = ViewUtils.dip2Px(200.0f, context) + (((float) Math.random()) * ViewUtils.dip2Px(200.0f, context));
        star.rotation = (((float) Math.random()) * 180.0f) - 90.0f;
        star.rotationSpeed = (((float) Math.random()) * 90.0f) - 45.0f;
        Bitmap bitmap = bitmapMap.get(Integer.valueOf(resId));
        star.bitmap = bitmap;
        if (bitmap == null) {
            star.bitmap = Bitmap.createScaledBitmap(decodeResource, star.width, star.height, true);
            bitmapMap.put(Integer.valueOf(resId), star.bitmap);
        }
        return star;
    }
}
