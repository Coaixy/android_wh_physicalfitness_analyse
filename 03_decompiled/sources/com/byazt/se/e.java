package com.byazt.se;

import android.text.TextUtils;

@com.byazt.od.st(st = {0, 1, 512, 106})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class e {
    public final String dm;
    public final String eb;
    public final String ix;
    public final String k;
    public final String l;
    public final String mi;
    public final String re;
    public final int st;

    @com.byazt.od.st(st = {0, 1, 512, 1828})
    public static final class st {
        public String eb;
        public String ix;
        public String k;
        public String l;
        public String mi;
        public String re;
        public String st;

        private st() {
        }

        public st eb(String str) {
            this.eb = str;
            return this;
        }

        public st ix(String str) {
            this.ix = str;
            return this;
        }

        public st k(String str) {
            this.k = str;
            return this;
        }

        public st l(String str) {
            this.l = str;
            return this;
        }

        public st mi(String str) {
            this.mi = str;
            return this;
        }

        public st re(String str) {
            this.re = str;
            return this;
        }

        public st st(String str) {
            this.st = str;
            return this;
        }

        public e st() {
            return new e(this);
        }
    }

    public static st st() {
        return new st();
    }

    public String toString() {
        return "methodName: " + this.k + ", params: " + this.eb + ", callbackId: " + this.re + ", type: " + this.l + ", version: " + this.ix + ", ";
    }

    private e(String str, int i) {
        this.ix = null;
        this.l = null;
        this.k = null;
        this.eb = null;
        this.re = str;
        this.mi = null;
        this.st = i;
        this.dm = null;
    }

    public static e st(String str, int i) {
        return new e(str, i);
    }

    public static boolean st(e eVar) {
        return eVar == null || eVar.st != 1 || TextUtils.isEmpty(eVar.k) || TextUtils.isEmpty(eVar.eb);
    }

    private e(st stVar) {
        this.ix = stVar.st;
        this.l = stVar.ix;
        this.k = stVar.l;
        this.eb = stVar.k;
        this.re = stVar.eb;
        this.mi = stVar.re;
        this.st = 1;
        this.dm = stVar.mi;
    }
}
