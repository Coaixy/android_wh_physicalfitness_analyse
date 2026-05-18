package com.yfanads.android.core;

import android.app.Activity;
import android.content.Context;
import android.view.ViewGroup;
import com.yfanads.android.model.SdkSupplier;
import com.yfanads.android.model.YFAdError;
import com.yfanads.android.model.YFAdType;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class j extends BaseChanelAdapter {
    public j(SdkSupplier sdkSupplier) {
        this();
        this.sdkSupplier = sdkSupplier;
    }

    @Override // com.yfanads.android.core.BaseChanelAdapter
    public final void doDestroy() {
    }

    @Override // com.yfanads.android.core.BaseChanelAdapter
    /* renamed from: doLoadAD */
    public final void lambda$startAdapterADLoad$0(Context context) {
        handleFailed(YFAdError.ERROR_NONE_SDK, "");
    }

    @Override // com.yfanads.android.core.BaseChanelAdapter
    /* renamed from: doShowAD */
    public final void lambda$showAds$1(Activity activity, ViewGroup viewGroup) {
    }

    @Override // com.yfanads.android.core.BaseChanelAdapter
    public final int getAType() {
        return YFAdType.NONE.getValue();
    }

    @Override // com.yfanads.android.core.BaseChanelAdapter
    public final int getAdnId() {
        return 0;
    }

    public j() {
        super(null);
    }
}
