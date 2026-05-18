package com.tianmu.listener;

import com.tianmu.ad.error.TianmuError;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public interface TianmuInitListener {
    void onInitFailed(TianmuError tianmuError);

    void onInitFinished();
}
