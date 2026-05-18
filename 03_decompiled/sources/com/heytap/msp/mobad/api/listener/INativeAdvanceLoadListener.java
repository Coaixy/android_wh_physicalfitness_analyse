package com.heytap.msp.mobad.api.listener;

import com.heytap.msp.mobad.api.params.INativeAdvanceData;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public interface INativeAdvanceLoadListener {
    void onAdFailed(int i, String str);

    void onAdSuccess(List<INativeAdvanceData> list);
}
