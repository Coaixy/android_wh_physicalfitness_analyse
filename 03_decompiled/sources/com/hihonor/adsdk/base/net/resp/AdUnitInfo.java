package com.hihonor.adsdk.base.net.resp;

import androidx.annotation.Keep;
import java.util.List;

@Keep
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class AdUnitInfo {
    public String adUnitId;
    public int sameShow;
    public List<ThirdAdUnitInfo> thirdAdUnitInfos;
    public int timeout;

    @Keep
    public static class ThirdAdUnitInfo {
        public String adUnitType;
        public int level;
        public int renderType;
        public String thirdAdUnitId;
        public String thirdPlatformId;
    }
}
