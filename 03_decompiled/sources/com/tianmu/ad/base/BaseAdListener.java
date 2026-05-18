package com.tianmu.ad.base;

import com.tianmu.ad.error.TianmuError;
import com.tianmu.c.b.b.b;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public interface BaseAdListener<T extends b> {
    void onAdClick(T t);

    void onAdClose(T t);

    void onAdExpose(T t);

    void onAdFailed(TianmuError tianmuError);
}
