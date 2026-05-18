package com.hihonor.adsdk.base.bean;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class f {
    private int hnadsa;
    public String hnadsb;

    public f(int i, String str) {
        this.hnadsa = i;
        this.hnadsb = str;
    }

    public int hnadsa() {
        return this.hnadsa;
    }

    public String hnadsb() {
        return this.hnadsb;
    }

    public String toString() {
        return "ResultBean{code=" + this.hnadsa + ", msg='" + this.hnadsb + "'}";
    }

    public void hnadsa(int i) {
        this.hnadsa = i;
    }

    public void hnadsa(String str) {
        this.hnadsb = str;
    }
}
