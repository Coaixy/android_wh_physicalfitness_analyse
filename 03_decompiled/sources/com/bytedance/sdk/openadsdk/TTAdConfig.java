package com.bytedance.sdk.openadsdk;

import com.byazt.od.st;
import com.bytedance.sdk.openadsdk.CSJConfig;
import com.bytedance.sdk.openadsdk.mediation.init.IMediationConfig;

@st(st = {0, 86, 87, 88, 2420})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public final class TTAdConfig extends CSJConfig {

    @st(st = {0, 86, 87, 88, 2161})
    public static class Builder {
        private CSJConfig.st st = new CSJConfig.st();

        public Builder addExtra(String str, Object obj) {
            this.st.st(str, obj);
            return this;
        }

        public Builder allowShowNotify(boolean z) {
            this.st.ix(z);
            return this;
        }

        public Builder appId(String str) {
            this.st.st(str);
            return this;
        }

        public Builder appName(String str) {
            this.st.ix(str);
            return this;
        }

        public TTAdConfig build() {
            return new TTAdConfig(this.st);
        }

        public Builder customController(TTCustomController tTCustomController) {
            this.st.st(tTCustomController);
            return this;
        }

        public Builder data(String str) {
            this.st.k(str);
            return this;
        }

        public Builder debug(boolean z) {
            this.st.l(z);
            return this;
        }

        public Builder directDownloadNetworkType(int... iArr) {
            this.st.st(iArr);
            return this;
        }

        public Builder keywords(String str) {
            this.st.l(str);
            return this;
        }

        public Builder paid(boolean z) {
            this.st.st(z);
            return this;
        }

        public Builder setAgeGroup(int i) {
            this.st.k(i);
            return this;
        }

        public Builder setMediationConfig(IMediationConfig iMediationConfig) {
            this.st.st(iMediationConfig);
            return this;
        }

        public Builder setPluginUpdateConfig(int i) {
            this.st.l(i);
            return this;
        }

        public Builder supportMultiProcess(boolean z) {
            this.st.k(z);
            return this;
        }

        public Builder themeStatus(int i) {
            this.st.ix(i);
            return this;
        }

        public Builder titleBarTheme(int i) {
            this.st.st(i);
            return this;
        }

        public Builder useMediation(boolean z) {
            this.st.eb(z);
            return this;
        }
    }

    private TTAdConfig(CSJConfig.st stVar) {
        super(stVar);
    }
}
