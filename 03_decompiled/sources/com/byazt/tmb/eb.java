package com.byazt.tmb;

import com.tencent.smtt.sdk.TbsListener;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 167, TbsListener.ErrorCode.DOWNLOAD_REDIRECT_EMPTY})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class eb {
    public int eb;
    public String ix;
    public int k;
    public String l;
    public String mi;
    public int re;
    public String st;

    public JSONObject dm() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("app_name", l());
            jSONObject.put("app_size", mi());
            jSONObject.put("comment_num", re());
            jSONObject.put("download_url", ix());
            jSONObject.put("package_name", k());
            jSONObject.put("score", eb());
        } catch (Exception e) {
            com.byazt.hd.ax.l(e.toString());
        }
        return jSONObject;
    }

    public int eb() {
        return this.k;
    }

    public String ix() {
        return this.st;
    }

    public String k() {
        return this.l;
    }

    public String l() {
        return this.ix;
    }

    public int mi() {
        return this.re;
    }

    public int re() {
        return this.eb;
    }

    public String st() {
        return this.mi;
    }

    public void ix(String str) {
        this.st = str;
    }

    public void k(String str) {
        this.l = str;
    }

    public void l(String str) {
        this.ix = str;
    }

    public void st(String str) {
        this.mi = str;
    }

    public void ix(int i) {
        this.eb = i;
    }

    public void l(int i) {
        this.re = i;
    }

    public void st(int i) {
        this.k = i;
    }
}
