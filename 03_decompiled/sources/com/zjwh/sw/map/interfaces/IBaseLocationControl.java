package com.zjwh.sw.map.interfaces;

import android.content.Context;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public interface IBaseLocationControl {
    void disableBackgroundLocation();

    void enableBackgroundLocation();

    void initLocation(Context context);

    void onDestroy();

    void startLocation();

    void stopLocation();
}
