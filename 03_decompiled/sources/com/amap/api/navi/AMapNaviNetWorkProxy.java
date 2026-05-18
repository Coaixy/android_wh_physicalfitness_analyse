package com.amap.api.navi;

import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public interface AMapNaviNetWorkProxy {
    Map<String, String> getExtRequestParamByPath(String str);

    String getHostByPath(String str);

    void onResponseExtParam(String str, String str2);
}
