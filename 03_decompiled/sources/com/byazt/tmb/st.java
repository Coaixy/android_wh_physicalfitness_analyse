package com.byazt.tmb;

import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 167, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st {
    public JSONObject eb;
    public int ix;
    public List<zw> k = new ArrayList();
    public String l;
    public long re;
    public String st;

    public void ix(String str) {
        this.l = str;
    }

    public JSONObject l() {
        return this.eb;
    }

    public void st(String str) {
        this.st = str;
    }

    public List<zw> ix() {
        return this.k;
    }

    public int st() {
        return this.ix;
    }

    public void st(int i) {
        this.ix = i;
    }

    public void st(zw zwVar) {
        this.k.add(zwVar);
    }

    public void st(List<zw> list) {
        this.k = list;
    }

    public void st(JSONObject jSONObject) {
        this.eb = jSONObject;
    }

    public void st(long j) {
        this.re = j;
    }
}
