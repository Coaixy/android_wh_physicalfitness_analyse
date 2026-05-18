package com.huawei.hms.ads.templatead;

import com.huawei.hms.ads.annotation.AllApi;
import java.util.List;
import java.util.Map;

@AllApi
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public interface TemplateAdListener {
    void onAdLoaded(Map<String, List<TemplateAd>> map);

    void onError(int i);
}
