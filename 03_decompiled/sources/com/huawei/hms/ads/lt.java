package com.huawei.hms.ads;

import android.content.Context;
import android.view.View;
import com.huawei.openalliance.ad.beans.parameter.AdSlotParam;
import com.huawei.openalliance.ad.inter.data.AdContentData;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public interface lt extends gc, gl {
    boolean C();

    void Code(int i);

    void Code(int i, int i2, String str, boolean z, Integer num);

    void Code(int i, boolean z);

    void Code(View view);

    void Code(lv lvVar, Integer num);

    void Code(mg mgVar);

    void Code(AdContentData adContentData);

    void Code(AdContentData adContentData, int i);

    void I(int i);

    lv V(int i);

    Integer V(AdContentData adContentData);

    void Z();

    AdSlotParam getAdSlotParam();

    int getAdType();

    int getAudioFocusType();

    Context getContext();
}
