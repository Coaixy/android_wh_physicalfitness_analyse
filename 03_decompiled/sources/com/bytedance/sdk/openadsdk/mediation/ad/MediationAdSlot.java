package com.bytedance.sdk.openadsdk.mediation.ad;

import com.byazt.od.st;
import java.util.HashMap;
import java.util.Map;

@st(st = {0, 86, 87, 88, 89, 730, 1570})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class MediationAdSlot implements IMediationAdSlot {
    private float ax;
    private Map<String, Object> dm;
    private MediationSplashRequestInfo e;
    private float eb;
    private String ek;
    private boolean ix;
    private int k;
    private String l;
    private boolean lg;
    private String m;
    private boolean mi;
    private boolean re;
    private MediationNativeToBannerListener sl;
    private boolean st;
    private float t;
    private boolean v;

    @st(st = {0, 86, 87, 88, 89, 730, 1112})
    public static class Builder {
        private String dm;
        private MediationSplashRequestInfo e;
        private boolean eb;
        private String ek;
        private boolean ix;
        private float k;
        private boolean l;
        private int m;
        private boolean mi;
        private MediationNativeToBannerListener sl;
        private boolean st;
        private boolean v;
        private Map<String, Object> re = new HashMap();
        private String lg = "";
        private float t = 80.0f;
        private float ax = 80.0f;

        public MediationAdSlot build() {
            MediationAdSlot mediationAdSlot = new MediationAdSlot();
            mediationAdSlot.st = this.st;
            mediationAdSlot.ix = this.ix;
            mediationAdSlot.mi = this.l;
            mediationAdSlot.eb = this.k;
            mediationAdSlot.re = this.eb;
            mediationAdSlot.dm = this.re;
            mediationAdSlot.lg = this.mi;
            mediationAdSlot.m = this.dm;
            mediationAdSlot.l = this.lg;
            mediationAdSlot.k = this.m;
            mediationAdSlot.v = this.v;
            mediationAdSlot.sl = this.sl;
            mediationAdSlot.t = this.t;
            mediationAdSlot.ax = this.ax;
            mediationAdSlot.ek = this.ek;
            mediationAdSlot.e = this.e;
            return mediationAdSlot;
        }

        public Builder setAllowShowCloseBtn(boolean z) {
            this.v = z;
            return this;
        }

        public Builder setBidNotify(boolean z) {
            this.mi = z;
            return this;
        }

        public Builder setExtraObject(String str, Object obj) {
            Map<String, Object> map = this.re;
            if (map != null) {
                map.put(str, obj);
            }
            return this;
        }

        public Builder setMediationNativeToBannerListener(MediationNativeToBannerListener mediationNativeToBannerListener) {
            this.sl = mediationNativeToBannerListener;
            return this;
        }

        public Builder setMediationSplashRequestInfo(MediationSplashRequestInfo mediationSplashRequestInfo) {
            this.e = mediationSplashRequestInfo;
            return this;
        }

        public Builder setMuted(boolean z) {
            this.l = z;
            return this;
        }

        @Deprecated
        public Builder setRewardAmount(int i) {
            this.m = i;
            return this;
        }

        @Deprecated
        public Builder setRewardName(String str) {
            this.lg = str;
            return this;
        }

        public Builder setScenarioId(String str) {
            this.dm = str;
            return this;
        }

        public Builder setShakeViewSize(float f, float f2) {
            this.t = f;
            this.ax = f2;
            return this;
        }

        public Builder setSplashPreLoad(boolean z) {
            this.ix = z;
            return this;
        }

        public Builder setSplashShakeButton(boolean z) {
            this.st = z;
            return this;
        }

        public Builder setUseSurfaceView(boolean z) {
            this.eb = z;
            return this;
        }

        public Builder setVolume(float f) {
            this.k = f;
            return this;
        }

        public Builder setWxAppId(String str) {
            this.ek = str;
            return this;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.ad.IMediationAdSlot
    public Map<String, Object> getExtraObject() {
        return this.dm;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.ad.IMediationAdSlot
    public int getRewardAmount() {
        return this.k;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.ad.IMediationAdSlot
    public String getRewardName() {
        return this.l;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.ad.IMediationAdSlot
    public String getScenarioId() {
        return this.m;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.ad.IMediationAdSlot
    public float getShakeViewHeight() {
        return this.ax;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.ad.IMediationAdSlot
    public float getShakeViewWidth() {
        return this.t;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.ad.IMediationAdSlot
    public float getVolume() {
        return this.eb;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.ad.IMediationAdSlot
    public String getWxAppId() {
        return this.ek;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.ad.IMediationAdSlot
    public boolean isAllowShowCloseBtn() {
        return this.v;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.ad.IMediationAdSlot
    public boolean isBidNotify() {
        return this.lg;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.ad.IMediationAdSlot
    public boolean isMuted() {
        return this.mi;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.ad.IMediationAdSlot
    public boolean isSplashPreLoad() {
        return this.ix;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.ad.IMediationAdSlot
    public boolean isSplashShakeButton() {
        return this.st;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.ad.IMediationAdSlot
    public boolean isUseSurfaceView() {
        return this.re;
    }

    private MediationAdSlot() {
        this.l = "";
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.ad.IMediationAdSlot
    public MediationNativeToBannerListener getMediationNativeToBannerListener() {
        return this.sl;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.ad.IMediationAdSlot
    public MediationSplashRequestInfo getMediationSplashRequestInfo() {
        return this.e;
    }
}
