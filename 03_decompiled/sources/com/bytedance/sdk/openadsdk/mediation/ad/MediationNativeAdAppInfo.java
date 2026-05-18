package com.bytedance.sdk.openadsdk.mediation.ad;

import com.byazt.od.st;
import java.util.Map;

@st(st = {0, 86, 87, 88, 89, 730, 1881})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class MediationNativeAdAppInfo {
    private String dm;
    private Map<String, String> eb;
    private String ix;
    private String k;
    private long l;
    private Map<String, Object> lg;
    private String m;
    private String mi;
    private String re;
    private String st;

    public Map<String, Object> getAppInfoExtra() {
        return this.lg;
    }

    public String getAppName() {
        return this.st;
    }

    public String getAuthorName() {
        return this.ix;
    }

    public String getFunctionDescUrl() {
        return this.dm;
    }

    public long getPackageSizeBytes() {
        return this.l;
    }

    public Map<String, String> getPermissionsMap() {
        return this.eb;
    }

    public String getPermissionsUrl() {
        return this.k;
    }

    public String getPrivacyAgreement() {
        return this.re;
    }

    public String getRegUrl() {
        return this.m;
    }

    public String getVersionName() {
        return this.mi;
    }

    public void setAppInfoExtra(Map<String, Object> map) {
        this.lg = map;
    }

    public void setAppName(String str) {
        this.st = str;
    }

    public void setAuthorName(String str) {
        this.ix = str;
    }

    public void setFunctionDescUrl(String str) {
        this.dm = str;
    }

    public void setPackageSizeBytes(long j) {
        this.l = j;
    }

    public void setPermissionsMap(Map<String, String> map) {
        this.eb = map;
    }

    public void setPermissionsUrl(String str) {
        this.k = str;
    }

    public void setPrivacyAgreement(String str) {
        this.re = str;
    }

    public void setRegUrl(String str) {
        this.m = str;
    }

    public void setVersionName(String str) {
        this.mi = str;
    }
}
