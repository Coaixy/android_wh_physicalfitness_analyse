package com.byazt.rc;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import java.util.HashMap;
import java.util.Map;

@com.byazt.od.st(st = {0, 1, 1425, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class l {
    public String ax;
    public String dm;
    public String e;
    public String eb;
    public String ek;
    public String ix;
    public final Map<String, String> iy = new HashMap();
    public String k;
    public String l;
    public String lg;
    public String m;
    public int mi;
    public String re;
    public String sl;
    public int st;
    public String t;
    public String v;

    @Nullable
    public String ax() {
        return this.eb;
    }

    @Nullable
    public String dm() {
        return this.e;
    }

    @Nullable
    public String e() {
        return this.dm;
    }

    @Nullable
    public String eb() {
        return this.t;
    }

    public int ek() {
        return this.mi;
    }

    @Nullable
    public String ix() {
        return this.m;
    }

    @Nullable
    public String iy() {
        return this.lg;
    }

    @Nullable
    public String k() {
        return this.sl;
    }

    @Nullable
    public String l() {
        return this.v;
    }

    @Nullable
    public String lg() {
        return this.ix;
    }

    @Nullable
    public String m() {
        return this.l;
    }

    @Nullable
    public String mi() {
        return this.ek;
    }

    @Nullable
    public String re() {
        return this.ax;
    }

    @Nullable
    public String sl() {
        return TextUtils.isEmpty(this.l) ? this.ix : this.l;
    }

    public void st(Map<String, String> map) {
        if (map == null || map.isEmpty()) {
            return;
        }
        this.iy.clear();
        this.iy.putAll(map);
    }

    @Nullable
    public String t() {
        return this.re;
    }

    public String toString() {
        return "{mSdkNum='" + this.st + "', mSlotId='" + this.k + "', mLevelTag='" + this.eb + "', mEcpm=" + this.re + ", mReqBiddingType=" + this.mi + "', mRequestId=" + this.lg + ", mSubRitType=" + this.v + '}';
    }

    @Nullable
    public String v() {
        return this.k;
    }

    public void ax(String str) {
        this.lg = str;
    }

    public void dm(String str) {
        this.ix = str;
    }

    public void eb(String str) {
        this.ax = str;
    }

    public void ix(String str) {
        this.v = str;
    }

    public void k(String str) {
        this.t = str;
    }

    public void l(String str) {
        this.sl = str;
    }

    public void lg(String str) {
        this.l = str;
    }

    public void m(String str) {
        this.k = str;
    }

    public void mi(String str) {
        this.e = str;
    }

    public void re(String str) {
        this.ek = str;
    }

    public void sl(String str) {
        this.eb = str;
    }

    public void t(String str) {
        this.dm = str;
    }

    public void v(String str) {
        this.re = str;
    }

    public void ix(int i) {
        this.mi = i;
    }

    public Map<String, String> st() {
        return this.iy;
    }

    public void st(String str) {
        this.m = str;
    }

    public void st(int i) {
        this.st = i;
    }
}
