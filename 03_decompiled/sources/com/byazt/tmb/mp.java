package com.byazt.tmb;

import android.text.TextUtils;

@com.byazt.od.st(st = {0, 1, 167, 77})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class mp {
    public boolean eb;
    public int ix;
    public double k;
    public int l;
    public String re;
    public String st;

    @com.byazt.od.st(st = {0, 1, 167, 575})
    public static final class st extends com.byazt.uj.sl {
        public int ix;
        public double k;
        public String l;
        public int st;

        public st(int i, int i2, String str, double d) {
            this.st = i;
            this.ix = i2;
            this.l = str;
            this.k = d;
        }

        @Override // com.byazt.uj.sl
        public boolean eb() {
            String str;
            return this.st > 0 && this.ix > 0 && (str = this.l) != null && str.length() > 0;
        }

        @Override // com.byazt.uj.sl
        public int ix() {
            return this.ix;
        }

        @Override // com.byazt.uj.sl
        public double k() {
            return this.k;
        }

        @Override // com.byazt.uj.sl
        public String l() {
            return this.l;
        }

        @Override // com.byazt.uj.sl
        public int st() {
            return this.st;
        }
    }

    public boolean eb() {
        return !TextUtils.isEmpty(this.st) && this.ix > 0 && this.l > 0;
    }

    public int ix() {
        return this.ix;
    }

    public double k() {
        return this.k;
    }

    public int l() {
        return this.l;
    }

    public String mi() {
        return this.re;
    }

    public boolean re() {
        return this.eb;
    }

    public String st() {
        return this.st;
    }

    public void ix(int i) {
        this.l = i;
    }

    public void st(String str) {
        this.st = str;
    }

    public void ix(String str) {
        this.re = str;
    }

    public void st(int i) {
        this.ix = i;
    }

    public void st(double d) {
        this.k = d;
    }

    public void st(boolean z) {
        this.eb = z;
    }

    public static com.byazt.uj.sl st(mp mpVar) {
        if (mpVar == null || !mpVar.eb()) {
            return null;
        }
        return new st(mpVar.l(), mpVar.ix(), mpVar.st(), mpVar.k());
    }

    public static final com.byazt.uj.sl st(int i, int i2, String str, double d) {
        return new st(i, i2, str, d);
    }
}
