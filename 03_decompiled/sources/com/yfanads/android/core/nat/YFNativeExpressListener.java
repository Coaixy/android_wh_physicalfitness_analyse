package com.yfanads.android.core.nat;

import com.yfanads.android.callback.BaseExpAdListener;
import com.yfanads.android.model.ExpView;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public interface YFNativeExpressListener extends BaseExpAdListener<ExpView> {
    void onAdRenderSuccess(List<ExpView> list);
}
