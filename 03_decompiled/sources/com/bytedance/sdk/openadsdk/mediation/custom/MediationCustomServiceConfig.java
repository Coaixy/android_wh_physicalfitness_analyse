package com.bytedance.sdk.openadsdk.mediation.custom;

import com.byazt.od.st;
import com.bykv.vk.component.ttvideo.mediakit.medialoader.AVMDLDataLoader;
import com.bykv.vk.openvk.api.proto.ValueSet;
import java.util.HashMap;
import java.util.Map;

@st(st = {0, 86, 87, 88, 89, 299, 1617})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public final class MediationCustomServiceConfig {
    private String eb;
    private String ix;
    private int k;
    private int l;
    private Map<String, Object> re = new HashMap();
    private String st;

    public MediationCustomServiceConfig(String str, String str2, int i, int i2, String str3) {
        this.st = str;
        this.ix = str2;
        this.l = i;
        this.k = i2;
        this.eb = str3;
    }

    public String getADNNetworkName() {
        return this.st;
    }

    public String getADNNetworkSlotId() {
        return this.ix;
    }

    public int getAdStyleType() {
        return this.l;
    }

    public String getCustomAdapterJson() {
        return this.eb;
    }

    public Map<String, Object> getExtraData() {
        return this.re;
    }

    public int getSubAdtype() {
        return this.k;
    }

    public String toString() {
        return "MediationCustomServiceConfig{mADNNetworkName='" + this.st + "', mADNNetworkSlotId='" + this.ix + "', mAdStyleType=" + this.l + ", mSubAdtype=" + this.k + ", mCustomAdapterJson='" + this.eb + "'}";
    }

    public MediationCustomServiceConfig(ValueSet valueSet) {
        if (valueSet != null) {
            this.st = valueSet.stringValue(8003);
            this.ix = valueSet.stringValue(2);
            this.l = valueSet.intValue(AVMDLDataLoader.KeyIsLiveMaxTrySwitchP2pTimes);
            this.k = valueSet.intValue(8094);
            this.eb = valueSet.stringValue(8547);
            Map<? extends String, ? extends Object> map = (Map) valueSet.objectValue(8075, Map.class);
            if (map == null || map.size() <= 0) {
                return;
            }
            this.re.putAll(map);
        }
    }
}
