package com.huawei.hms.ads;

import android.graphics.drawable.Drawable;
import com.huawei.openalliance.ad.inter.data.ImageInfo;
import com.huawei.openalliance.ad.inter.data.VideoInfo;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public interface lm extends gc {
    void Code(long j);

    void Code(ImageInfo imageInfo, Drawable drawable);

    void Code(VideoInfo videoInfo, boolean z);

    void Code(String str);

    void S();

    void setNativeAd(com.huawei.openalliance.ad.inter.data.g gVar);

    void setPpsNativeView(lr lrVar);
}
