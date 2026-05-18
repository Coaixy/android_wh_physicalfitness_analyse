package com.zjwh.android_wh_physicalfitness.config;

import com.zjwh.android_wh_physicalfitness.utils.log.Log;
import org.xutils.http.RequestParams;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class SystemRequestParams extends RequestParams {
    public SystemRequestParams(String action) {
        super(action);
    }

    @Override // org.xutils.http.BaseParams
    public void setBodyContent(String content) {
        Log.json("HttpUtil request", content);
        super.setBodyContent(content);
    }

    public SystemRequestParams(String action, boolean flag) {
        super(action);
    }
}
