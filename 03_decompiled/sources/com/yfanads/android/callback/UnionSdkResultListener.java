package com.yfanads.android.callback;

import com.yfanads.android.core.BaseChanelAdapter;
import com.yfanads.android.model.YFAdError;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public interface UnionSdkResultListener {
    void onResultFailed(BaseChanelAdapter baseChanelAdapter, YFAdError yFAdError);

    void onResultSuccess(BaseChanelAdapter baseChanelAdapter);

    void onTimeoutSuccess(BaseChanelAdapter baseChanelAdapter);
}
