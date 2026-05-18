package com.yfanads.android.core.nat;

import com.yfanads.android.callback.BaseAdapterNativeSetting;
import com.yfanads.android.model.ExpView;
import com.yfanads.android.model.SdkSupplier;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public interface YFNativeExpressSetting extends BaseAdapterNativeSetting {
    void adapterRenderSuccess(SdkSupplier sdkSupplier, List<ExpView> list);

    int getAdsNumbers();

    int getReadyIndex();
}
