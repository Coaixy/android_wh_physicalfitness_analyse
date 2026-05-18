package com.bytedance.sdk.openadsdk;

import com.byazt.od.st;
import com.bytedance.sdk.openadsdk.mediation.ad.IMediationAdSlot;
import org.json.JSONObject;

@st(st = {0, 86, 87, 88, 686})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class AdSlot implements SlotType {
    private int ax;
    private IMediationAdSlot c;
    private boolean dm;
    private int dw;
    private int[] e;
    private float eb;
    private boolean ek;
    private String f;
    private String g;
    private String gi;
    private String i;
    private int ix;
    private int iy;
    private String jf;
    private float k;
    private int l;
    private boolean lg;
    private String m;
    private boolean mi;
    private String p;
    private String q;
    private int re;
    private int sl;
    private String st;
    private int t;
    private String v;
    private TTAdLoadType x;

    @st(st = {0, 86, 87, 88, 946})
    public static class Builder {
        private float ax;
        private IMediationAdSlot c;
        private String dm;
        private int dw;
        private int[] e;
        private String f;
        private String g;
        private String gi;
        private String i;
        private int iy;
        private String p;
        private String q;
        private int sl;
        private String st;
        private float t;
        private int v;
        private String x;
        private int ix = 640;
        private int l = 320;
        private boolean k = true;
        private boolean eb = false;
        private boolean re = false;
        private int mi = 1;
        private String lg = "defaultUser";
        private int m = 2;
        private boolean ek = true;
        private TTAdLoadType jf = TTAdLoadType.UNKNOWN;

        public AdSlot build() {
            AdSlot adSlot = new AdSlot();
            adSlot.st = this.st;
            adSlot.re = this.mi;
            adSlot.mi = this.k;
            adSlot.dm = this.eb;
            adSlot.lg = this.re;
            adSlot.ix = this.ix;
            adSlot.l = this.l;
            adSlot.k = this.t;
            adSlot.eb = this.ax;
            adSlot.m = this.dm;
            adSlot.v = this.lg;
            adSlot.sl = this.m;
            adSlot.ax = this.v;
            adSlot.ek = this.ek;
            adSlot.e = this.e;
            adSlot.iy = this.iy;
            adSlot.f = this.f;
            adSlot.g = this.i;
            adSlot.jf = this.p;
            adSlot.i = this.x;
            adSlot.t = this.sl;
            adSlot.q = this.q;
            adSlot.p = this.g;
            adSlot.x = this.jf;
            adSlot.gi = this.gi;
            adSlot.dw = this.dw;
            adSlot.c = this.c;
            return adSlot;
        }

        public Builder setAdCount(int i) {
            if (i <= 0) {
                i = 1;
            }
            if (i > 20) {
                i = 20;
            }
            this.mi = i;
            return this;
        }

        public Builder setAdId(String str) {
            this.i = str;
            return this;
        }

        public Builder setAdLoadType(TTAdLoadType tTAdLoadType) {
            this.jf = tTAdLoadType;
            return this;
        }

        public Builder setAdType(int i) {
            this.sl = i;
            return this;
        }

        public Builder setAdloadSeq(int i) {
            this.iy = i;
            return this;
        }

        public Builder setCodeId(String str) {
            this.st = str;
            return this;
        }

        public Builder setCreativeId(String str) {
            this.p = str;
            return this;
        }

        public Builder setExpressViewAcceptedSize(float f, float f2) {
            this.t = f;
            this.ax = f2;
            return this;
        }

        public Builder setExt(String str) {
            this.x = str;
            return this;
        }

        public Builder setExternalABVid(int... iArr) {
            this.e = iArr;
            return this;
        }

        public Builder setImageAcceptedSize(int i, int i2) {
            this.ix = i;
            this.l = i2;
            return this;
        }

        public Builder setIsAutoPlay(boolean z) {
            this.ek = z;
            return this;
        }

        public Builder setMediaExtra(String str) {
            this.dm = str;
            return this;
        }

        public Builder setMediationAdSlot(IMediationAdSlot iMediationAdSlot) {
            this.c = iMediationAdSlot;
            return this;
        }

        @Deprecated
        public Builder setNativeAdType(int i) {
            this.v = i;
            return this;
        }

        public Builder setOrientation(int i) {
            this.m = i;
            return this;
        }

        public Builder setPrimeRit(String str) {
            this.f = str;
            return this;
        }

        public Builder setRewardAmount(int i) {
            this.dw = i;
            return this;
        }

        public Builder setRewardName(String str) {
            this.gi = str;
            return this;
        }

        public Builder setSupportDeepLink(boolean z) {
            this.k = z;
            return this;
        }

        public Builder setUserData(String str) {
            this.g = str;
            return this;
        }

        public Builder setUserID(String str) {
            this.lg = str;
            return this;
        }

        public Builder supportIconStyle() {
            this.re = true;
            return this;
        }

        public Builder supportRenderControl() {
            this.eb = true;
            return this;
        }

        public Builder withBid(String str) {
            if (str == null) {
                return this;
            }
            this.q = str;
            return this;
        }
    }

    public int getAdCount() {
        return this.re;
    }

    public String getAdId() {
        return this.g;
    }

    public TTAdLoadType getAdLoadType() {
        return this.x;
    }

    public int getAdType() {
        return this.t;
    }

    public int getAdloadSeq() {
        return this.iy;
    }

    public String getBidAdm() {
        return this.q;
    }

    public String getCodeId() {
        return this.st;
    }

    public String getCreativeId() {
        return this.jf;
    }

    public float getExpressViewAcceptedHeight() {
        return this.eb;
    }

    public float getExpressViewAcceptedWidth() {
        return this.k;
    }

    public String getExt() {
        return this.i;
    }

    public int[] getExternalABVid() {
        return this.e;
    }

    public int getImgAcceptedHeight() {
        return this.l;
    }

    public int getImgAcceptedWidth() {
        return this.ix;
    }

    public String getMediaExtra() {
        return this.m;
    }

    public IMediationAdSlot getMediationAdSlot() {
        return this.c;
    }

    @Deprecated
    public int getNativeAdType() {
        return this.ax;
    }

    public int getOrientation() {
        return this.sl;
    }

    public String getPrimeRit() {
        String str = this.f;
        return str == null ? "" : str;
    }

    public int getRewardAmount() {
        return this.dw;
    }

    public String getRewardName() {
        return this.gi;
    }

    public String getUserData() {
        return this.p;
    }

    public String getUserID() {
        return this.v;
    }

    public boolean isAutoPlay() {
        return this.ek;
    }

    public boolean isSupportDeepLink() {
        return this.mi;
    }

    public boolean isSupportIconStyle() {
        return this.lg;
    }

    public boolean isSupportRenderConrol() {
        return this.dm;
    }

    public void setAdCount(int i) {
        this.re = i;
    }

    public void setAdLoadType(TTAdLoadType tTAdLoadType) {
        this.x = tTAdLoadType;
    }

    public void setExternalABVid(int... iArr) {
        this.e = iArr;
    }

    public void setNativeAdType(int i) {
        this.ax = i;
    }

    public void setUserData(String str) {
        this.p = str;
    }

    public JSONObject toJsonObj() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("mCodeId", this.st);
            jSONObject.put("mIsAutoPlay", this.ek);
            jSONObject.put("mImgAcceptedWidth", this.ix);
            jSONObject.put("mImgAcceptedHeight", this.l);
            jSONObject.put("mExpressViewAcceptedWidth", this.k);
            jSONObject.put("mExpressViewAcceptedHeight", this.eb);
            jSONObject.put("mAdCount", this.re);
            jSONObject.put("mSupportDeepLink", this.mi);
            jSONObject.put("mSupportRenderControl", this.dm);
            jSONObject.put("mSupportIconStyle", this.lg);
            jSONObject.put("mMediaExtra", this.m);
            jSONObject.put("mUserID", this.v);
            jSONObject.put("mOrientation", this.sl);
            jSONObject.put("mNativeAdType", this.ax);
            jSONObject.put("mAdloadSeq", this.iy);
            jSONObject.put("mPrimeRit", this.f);
            jSONObject.put("mAdId", this.g);
            jSONObject.put("mCreativeId", this.jf);
            jSONObject.put("mExt", this.i);
            jSONObject.put("mBidAdm", this.q);
            jSONObject.put("mUserData", this.p);
            jSONObject.put("mAdLoadType", this.x);
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    public String toString() {
        return "AdSlot{mCodeId='" + this.st + "', mImgAcceptedWidth=" + this.ix + ", mImgAcceptedHeight=" + this.l + ", mExpressViewAcceptedWidth=" + this.k + ", mExpressViewAcceptedHeight=" + this.eb + ", mAdCount=" + this.re + ", mSupportDeepLink=" + this.mi + ", mSupportRenderControl=" + this.dm + ", mSupportIconStyle=" + this.lg + ", mMediaExtra='" + this.m + "', mUserID='" + this.v + "', mOrientation=" + this.sl + ", mNativeAdType=" + this.ax + ", mIsAutoPlay=" + this.ek + ", mPrimeRit" + this.f + ", mAdloadSeq" + this.iy + ", mAdId" + this.g + ", mCreativeId" + this.jf + ", mExt" + this.i + ", mUserData" + this.p + ", mAdLoadType" + this.x + '}';
    }

    private AdSlot() {
        this.sl = 2;
        this.ek = true;
    }
}
