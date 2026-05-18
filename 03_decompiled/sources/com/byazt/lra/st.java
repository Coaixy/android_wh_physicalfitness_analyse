package com.byazt.lra;

import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 771, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st {
    public int eb;
    public String ix;
    public int k;
    public String l;
    public JSONObject mi;
    public long re;
    public String st;

    @com.byazt.od.st(st = {0, 1, 771, 230})
    /* renamed from: com.byazt.lra.st$st, reason: collision with other inner class name */
    public static class C0209st {
        public int eb;
        public String ix;
        public int k;
        public String l;
        public JSONObject mi;
        public long re;
        public String st;

        public C0209st ix(String str) {
            this.ix = str;
            return this;
        }

        public C0209st l(String str) {
            this.l = str;
            return this;
        }

        public C0209st st(String str) {
            this.st = str;
            return this;
        }

        public C0209st ix(int i) {
            this.eb = i;
            return this;
        }

        public C0209st st(int i) {
            this.k = i;
            return this;
        }

        public C0209st st(long j) {
            this.re = j;
            return this;
        }

        public C0209st st(JSONObject jSONObject) {
            this.mi = jSONObject;
            return this;
        }

        public st st() {
            st stVar = new st();
            stVar.st = this.st;
            stVar.ix = this.ix;
            stVar.l = this.l;
            stVar.k = this.k;
            stVar.eb = this.eb;
            stVar.re = this.re;
            stVar.mi = this.mi;
            return stVar;
        }
    }

    public int eb() {
        return this.eb;
    }

    public int k() {
        return this.k;
    }

    public JSONObject mi() {
        return this.mi;
    }

    public long re() {
        return this.re;
    }

    public String l() {
        return this.l;
    }

    public String ix() {
        return this.ix;
    }

    public String st() {
        return this.st;
    }
}
