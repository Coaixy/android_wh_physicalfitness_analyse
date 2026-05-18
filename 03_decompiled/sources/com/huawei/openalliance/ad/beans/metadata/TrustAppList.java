package com.huawei.openalliance.ad.beans.metadata;

import com.huawei.openalliance.ad.annotations.DataKeep;
import java.util.List;
import java.util.Map;

@DataKeep
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class TrustAppList {
    Map<String, List<String>> trustAppList;

    public Map<String, List<String>> Code() {
        return this.trustAppList;
    }

    public void Code(Map<String, List<String>> map) {
        this.trustAppList = map;
    }
}
