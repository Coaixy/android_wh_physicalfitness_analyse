package com.byazt.lkz;

import com.huawei.openalliance.ad.constant.ai;

@com.byazt.od.st(st = {0, 1, ai.w, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st {
    public String eb;
    public String ix;
    public String k;
    public String l;
    public String st;

    @com.byazt.od.st(st = {0, 1, ai.w, 230})
    /* renamed from: com.byazt.lkz.st$st, reason: collision with other inner class name */
    public static class C0207st {
        public String eb;
        public String ix;
        public String k;
        public String l;
        public String st;

        public C0207st ix(String str) {
            this.ix = str;
            return this;
        }

        public C0207st k(String str) {
            this.eb = str;
            return this;
        }

        public C0207st l(String str) {
            this.k = str;
            return this;
        }

        public C0207st st(String str) {
            this.st = str;
            return this;
        }

        public st st() {
            return new st(this);
        }
    }

    public st(C0207st c0207st) {
        this.ix = "";
        this.st = c0207st.st;
        this.ix = c0207st.ix;
        this.l = c0207st.l;
        this.k = c0207st.k;
        this.eb = c0207st.eb;
    }
}
