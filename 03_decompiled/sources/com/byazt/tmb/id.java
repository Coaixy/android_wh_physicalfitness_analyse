package com.byazt.tmb;

import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 167, 116})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class id {
    public String dm;
    public int eb;
    public int ix;
    public String k;
    public String l;
    public String mi;
    public int re;
    public String st;

    public String dm() {
        return this.dm;
    }

    public int eb() {
        return this.eb;
    }

    public int ix() {
        return this.ix;
    }

    public String k() {
        return this.k;
    }

    public String l() {
        return this.l;
    }

    public JSONObject lg() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("wc_skip_type", ix());
            jSONObject.put("wc_miniapp_link", st());
            jSONObject.put("adv_id", l());
            jSONObject.put("site_id", k());
            jSONObject.put("wc_open_method", re());
            jSONObject.put("wc_miniapp_sdk", mi());
            jSONObject.put("wc_appid", dm());
        } catch (Throwable th) {
            com.byazt.hd.ax.ix("toString failed:" + th.getMessage());
        }
        return jSONObject;
    }

    public String mi() {
        return this.mi;
    }

    public int re() {
        return this.re;
    }

    public String st() {
        return this.st;
    }

    public String toString() {
        return lg().toString();
    }

    public void eb(String str) {
        this.dm = str;
    }

    public void ix(String str) {
        this.l = str;
    }

    public void k(String str) {
        this.mi = str;
    }

    public void l(String str) {
        this.k = str;
    }

    public void st(String str) {
        this.st = str;
    }

    public void ix(int i) {
        this.eb = i;
    }

    public void l(int i) {
        this.re = i;
    }

    public void st(int i) {
        this.ix = i;
    }

    public static id st(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        id idVar = new id();
        try {
            idVar.st(jSONObject.optInt("wc_skip_type"));
            idVar.st(jSONObject.optString("wc_miniapp_link"));
            idVar.ix(jSONObject.optString("adv_id"));
            idVar.l(jSONObject.optString("site_id"));
            idVar.l(jSONObject.optInt("wc_open_method"));
            idVar.k(jSONObject.optString("wc_miniapp_sdk"));
            idVar.eb(jSONObject.optString("wc_appid"));
        } catch (Throwable th) {
            com.byazt.hd.ax.ix("parse WechatData failed:" + th.getMessage());
        }
        return idVar;
    }
}
