package com.byazt.np;

import android.text.TextUtils;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 1457, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st {
    public String ix;
    public com.byazt.exi.ix k;
    public String l;
    public String st;

    public st(String str, String str2, String str3) {
        this.st = str;
        this.ix = str2;
        this.l = str3;
        this.k = new com.byazt.exi.ix();
    }

    public boolean eb() {
        com.byazt.exi.ix ixVar = this.k;
        return ixVar != null && ixVar.k();
    }

    public String ix() {
        return this.ix;
    }

    public com.byazt.exi.ix k() {
        return this.k;
    }

    public String l() {
        return this.l;
    }

    public String re() {
        com.byazt.exi.ix ixVar = this.k;
        if (ixVar != null) {
            return ixVar.ix();
        }
        return null;
    }

    public String st() {
        return this.st;
    }

    public String toString() {
        return "AdNetworkConfValue{mAdnName='" + this.st + "'mAppId='" + this.ix + "', mAppKey='" + this.l + "', mGMCustomConfig=" + this.k + '}';
    }

    public static st st(String str, JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        String optString = jSONObject.optString("app_id");
        String optString2 = jSONObject.optString("app_key");
        String optString3 = jSONObject.optString("custom_type");
        return !TextUtils.equals(optString3, "1") ? new st(str, optString, optString2) : new st(str, optString, optString2, jSONObject.optString("init_class_name"), jSONObject.optString("banner_class_name"), jSONObject.optString("interstitial_class_name"), jSONObject.optString("reward_class_name"), jSONObject.optString("full_video_class_name"), jSONObject.optString("splash_class_name"), jSONObject.optString("feed_class_name"), jSONObject.optString("draw_class_name"), optString3);
    }

    public st(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12) {
        this.st = str;
        this.ix = str2;
        this.l = str3;
        this.k = new com.byazt.exi.ix(str, str2, str3, str4, str5, str6, str7, str8, str9, str10, str11, str12);
    }
}
