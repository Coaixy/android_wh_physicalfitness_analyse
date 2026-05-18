package com.hihonor.adsdk.base.net.resp;

import androidx.annotation.Keep;
import java.util.List;

@Keep
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class InitResp {
    public List<AdUnitInfo> adUnitInfos;
    public Media media;
    public List<ThirdPlatform> thirdPlatforms;

    @Keep
    public static class Media {
        public String appIdWx;
        public int dpMethod;
        public int enable;
        public int enableAdCopy;
        public int enableRetrofitSubCallback;
        public int expire;
        public int httpDns;
        public String mediaId;
        public String mediaName;
        public int mediaSrc;
    }
}
