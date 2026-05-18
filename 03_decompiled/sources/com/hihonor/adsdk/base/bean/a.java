package com.hihonor.adsdk.base.bean;

import com.hihonor.adsdk.base.AdSlot;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class a {
    private AdSlot hnadsa;
    private com.hihonor.adsdk.base.callback.e<BaseAdInfoResp> hnadsb;
    private int hnadsc;
    private String hnadsd;

    /* renamed from: com.hihonor.adsdk.base.bean.a$a, reason: collision with other inner class name */
    public static class C0451a {
        private AdSlot hnadsa;
        private com.hihonor.adsdk.base.callback.e<BaseAdInfoResp> hnadsb;
        private int hnadsc;
        private String hnadsd;

        public C0451a hnadsa(AdSlot adSlot) {
            this.hnadsa = adSlot;
            return this;
        }

        public C0451a hnadsa(com.hihonor.adsdk.base.callback.e<BaseAdInfoResp> eVar) {
            this.hnadsb = eVar;
            return this;
        }

        public C0451a hnadsa(int i) {
            this.hnadsc = i;
            return this;
        }

        public C0451a hnadsa(String str) {
            this.hnadsd = str;
            return this;
        }

        public a hnadsa() {
            return new a(this);
        }
    }

    public a(C0451a c0451a) {
        this.hnadsa = c0451a.hnadsa;
        this.hnadsb = c0451a.hnadsb;
        this.hnadsc = c0451a.hnadsc;
        this.hnadsd = c0451a.hnadsd;
    }

    public AdSlot hnadsa() {
        return this.hnadsa;
    }

    public int hnadsb() {
        return this.hnadsc;
    }

    public com.hihonor.adsdk.base.callback.e<BaseAdInfoResp> hnadsc() {
        return this.hnadsb;
    }

    public String hnadsd() {
        return this.hnadsd;
    }
}
