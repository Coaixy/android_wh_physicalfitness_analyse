package com.byazt.tmb;

import android.text.TextUtils;

@com.byazt.od.st(st = {0, 1, 167, 185})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ek {
    public String eb;
    public String ix;
    public double k;
    public int l;
    public double mi;
    public double re;
    public int st;

    public boolean dm() {
        return !TextUtils.isEmpty(this.eb);
    }

    public String eb() {
        return this.eb;
    }

    public String ix() {
        return this.ix;
    }

    public double k() {
        return this.k;
    }

    public int l() {
        return this.l;
    }

    public double mi() {
        return this.mi;
    }

    public double re() {
        return this.re;
    }

    public int st() {
        return this.st;
    }

    public void ix(int i) {
        this.l = i;
    }

    public void l(double d) {
        this.mi = d;
    }

    public void st(int i) {
        this.st = i;
    }

    public void ix(String str) {
        this.eb = str;
    }

    public void st(String str) {
        this.ix = str;
    }

    public void ix(double d) {
        this.re = d;
    }

    public void st(double d) {
        this.k = d;
    }
}
