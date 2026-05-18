package com.bytedance.sdk.openadsdk.mediation.manager;

import com.byazt.od.st;
import io.microshow.rxffmpeg.BuildConfig;
import java.util.HashMap;
import java.util.Map;

@st(st = {0, 86, 87, 88, 89, 489, BuildConfig.VERSION_CODE})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class MediationAdEcpmInfo {
    private String ax;
    private String dm;
    private Map<String, String> e;
    private String eb;
    private String ek;
    private String ix;
    private String k;
    private String l;
    private String lg;
    private String m;
    private String mi;
    private int re;
    private String sl;
    private String st;
    private String t;
    private String v;

    public MediationAdEcpmInfo() {
        this.e = new HashMap();
    }

    public String getAbTestId() {
        return this.ax;
    }

    public String getChannel() {
        return this.sl;
    }

    public Map<String, String> getCustomData() {
        return this.e;
    }

    public String getCustomSdkName() {
        return this.ix;
    }

    public String getEcpm() {
        return this.eb;
    }

    public String getErrorMsg() {
        return this.mi;
    }

    public String getLevelTag() {
        return this.k;
    }

    public int getReqBiddingType() {
        return this.re;
    }

    public String getRequestId() {
        return this.dm;
    }

    public String getRitType() {
        return this.lg;
    }

    public String getScenarioId() {
        return this.ek;
    }

    public String getSdkName() {
        return this.st;
    }

    public String getSegmentId() {
        return this.v;
    }

    public String getSlotId() {
        return this.l;
    }

    public String getSubChannel() {
        return this.t;
    }

    public String getSubRitType() {
        return this.m;
    }

    public MediationAdEcpmInfo(String str, String str2, String str3, String str4, String str5, int i, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, Map<String, String> map) {
        HashMap hashMap = new HashMap();
        this.e = hashMap;
        this.st = str;
        this.ix = str2;
        this.l = str3;
        this.k = str4;
        this.eb = str5;
        this.re = i;
        this.mi = str6;
        this.dm = str7;
        this.lg = str8;
        this.m = str9;
        this.v = str10;
        this.sl = str11;
        this.t = str12;
        this.ax = str13;
        this.ek = str14;
        if (map != null) {
            this.e = map;
        } else {
            hashMap.clear();
        }
    }
}
