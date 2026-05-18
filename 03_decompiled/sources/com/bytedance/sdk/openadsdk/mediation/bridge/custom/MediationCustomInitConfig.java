package com.bytedance.sdk.openadsdk.mediation.bridge.custom;

import com.byazt.od.st;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.bykv.vk.openvk.api.proto.ValueSet;

@st(st = {0, 86, 87, 88, 89, MediaPlayer.MEDIA_PLAYER_OPTION_LIVE_START_INDEX, 299, 300})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class MediationCustomInitConfig {
    private String dm;
    private String eb;
    private String ix;
    private String k;
    private String l;
    private String lg;
    private String m;
    private String mi;
    private String re;
    private String st;
    private String v;

    public MediationCustomInitConfig(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11) {
        this.l = str;
        this.st = str2;
        this.ix = str3;
        this.k = str4;
        this.eb = str5;
        this.re = str6;
        this.mi = str7;
        this.dm = str8;
        this.lg = str9;
        this.m = str10;
        this.v = str11;
    }

    public String getADNName() {
        return this.l;
    }

    public String getAdnInitClassName() {
        return this.k;
    }

    public String getAppId() {
        return this.st;
    }

    public String getAppKey() {
        return this.ix;
    }

    public String getBannerClassName() {
        return this.eb;
    }

    public String getDrawClassName() {
        return this.v;
    }

    public String getFeedClassName() {
        return this.m;
    }

    public String getFullVideoClassName() {
        return this.dm;
    }

    public String getInterstitialClassName() {
        return this.re;
    }

    public String getRewardClassName() {
        return this.mi;
    }

    public String getSplashClassName() {
        return this.lg;
    }

    public String toString() {
        return "MediationCustomInitConfig{mAppId='" + this.st + "', mAppKey='" + this.ix + "', mADNName='" + this.l + "', mAdnInitClassName='" + this.k + "', mBannerClassName='" + this.eb + "', mInterstitialClassName='" + this.re + "', mRewardClassName='" + this.mi + "', mFullVideoClassName='" + this.dm + "', mSplashClassName='" + this.lg + "', mFeedClassName='" + this.m + "', mDrawClassName='" + this.v + "'}";
    }

    public MediationCustomInitConfig(ValueSet valueSet) {
        if (valueSet != null) {
            this.l = valueSet.stringValue(8003);
            this.st = valueSet.stringValue(8534);
            this.ix = valueSet.stringValue(8535);
            this.k = valueSet.stringValue(8536);
            this.eb = valueSet.stringValue(8537);
            this.re = valueSet.stringValue(8538);
            this.mi = valueSet.stringValue(8539);
            this.dm = valueSet.stringValue(8540);
            this.lg = valueSet.stringValue(8541);
            this.m = valueSet.stringValue(8542);
            this.v = valueSet.stringValue(8543);
        }
    }
}
