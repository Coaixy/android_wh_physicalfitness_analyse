package com.bytedance.sdk.openadsdk.mediation.init;

import com.byazt.od.st;
import java.util.Map;
import org.json.JSONObject;

@st(st = {0, 86, 87, 88, 89, 90, 1757})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class MediationConfig implements IMediationConfig {
    private String dm;
    private boolean eb;
    private boolean ix;
    private Map<String, Object> k;
    private MediationConfigUserInfoForSegment l;
    private boolean lg;
    private boolean m;
    private boolean mi;
    private JSONObject re;
    private String st;
    private String v;

    @st(st = {0, 86, 87, 88, 89, 90, 1925})
    public static class Builder {
        private String dm;
        private boolean eb;
        private boolean ix;
        private Map<String, Object> k;
        private MediationConfigUserInfoForSegment l;
        private boolean lg;
        private boolean m;
        private boolean mi;
        private JSONObject re;
        private String st;
        private String v;

        public MediationConfig build() {
            MediationConfig mediationConfig = new MediationConfig();
            mediationConfig.st = this.st;
            mediationConfig.ix = this.ix;
            mediationConfig.l = this.l;
            mediationConfig.k = this.k;
            mediationConfig.eb = this.eb;
            mediationConfig.re = this.re;
            mediationConfig.mi = this.mi;
            mediationConfig.dm = this.dm;
            mediationConfig.lg = this.lg;
            mediationConfig.m = this.m;
            mediationConfig.v = this.v;
            return mediationConfig;
        }

        public Builder setCustomLocalConfig(JSONObject jSONObject) {
            this.re = jSONObject;
            return this;
        }

        public Builder setHttps(boolean z) {
            this.eb = z;
            return this;
        }

        @Deprecated
        public Builder setLocalExtra(Map<String, Object> map) {
            this.k = map;
            return this;
        }

        public Builder setMediationConfigUserInfoForSegment(MediationConfigUserInfoForSegment mediationConfigUserInfoForSegment) {
            this.l = mediationConfigUserInfoForSegment;
            return this;
        }

        public Builder setOpenAdnTest(boolean z) {
            this.ix = z;
            return this;
        }

        public Builder setOpensdkVer(String str) {
            this.dm = str;
            return this;
        }

        public Builder setPublisherDid(String str) {
            this.st = str;
            return this;
        }

        public Builder setSupportH265(boolean z) {
            this.lg = z;
            return this;
        }

        public Builder setSupportSplashZoomout(boolean z) {
            this.m = z;
            return this;
        }

        public Builder setWxAppId(String str) {
            this.v = str;
            return this;
        }

        public Builder setWxInstalled(boolean z) {
            this.mi = z;
            return this;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.init.IMediationConfig
    public JSONObject getCustomLocalConfig() {
        return this.re;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.init.IMediationConfig
    public boolean getHttps() {
        return this.eb;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.init.IMediationConfig
    public Map<String, Object> getLocalExtra() {
        return this.k;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.init.IMediationConfig
    public MediationConfigUserInfoForSegment getMediationConfigUserInfoForSegment() {
        return this.l;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.init.IMediationConfig
    public String getOpensdkVer() {
        return this.dm;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.init.IMediationConfig
    public String getPublisherDid() {
        return this.st;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.init.IMediationConfig
    public boolean isOpenAdnTest() {
        return this.ix;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.init.IMediationConfig
    public boolean isSupportH265() {
        return this.lg;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.init.IMediationConfig
    public boolean isSupportSplashZoomout() {
        return this.m;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.init.IMediationConfig
    public boolean isWxInstalled() {
        return this.mi;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.init.IMediationConfig
    public String wxAppId() {
        return this.v;
    }

    private MediationConfig() {
    }
}
