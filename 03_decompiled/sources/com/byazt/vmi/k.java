package com.byazt.vmi;

import android.text.TextUtils;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@com.byazt.od.st(st = {0, 1, 1186, 44})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class k {
    public int ax;
    public String dm;
    public String e;
    public String eb;
    public String ek;
    public long f;
    public String ix;
    public int iy;
    public String jf;
    public String k;
    public String l;
    public long lg;
    public String m;
    public String mi;
    public String re;
    public String sl;
    public String st;
    public String t;
    public String v;
    public int q = -1;
    public int g = -1;
    public Map<String, Object> i = new ConcurrentHashMap();
    public long p = -1;

    public k dm(String str) {
        this.re = str;
        return this;
    }

    public k eb(String str) {
        this.l = str;
        return this;
    }

    public k ix(String str) {
        this.dm = str;
        return this;
    }

    public k k(String str) {
        this.ix = str;
        return this;
    }

    public k l(String str) {
        this.m = str;
        return this;
    }

    public k lg(String str) {
        this.mi = str;
        return this;
    }

    public k m(String str) {
        this.v = str;
        return this;
    }

    public k mi(String str) {
        this.eb = str;
        return this;
    }

    public k re(String str) {
        this.k = str;
        return this;
    }

    public k setResult(int i) {
        this.q = i;
        return this;
    }

    public k st(int i) {
        this.t = String.valueOf(i);
        return this;
    }

    public k v(String str) {
        this.jf = str;
        return this;
    }

    public k eb(int i) {
        this.iy = i;
        return this;
    }

    public k ix(long j) {
        this.lg = j;
        return this;
    }

    public k k(int i) {
        this.e = String.valueOf(i);
        return this;
    }

    public k l(int i) {
        this.ek = String.valueOf(i);
        return this;
    }

    public k re(int i) {
        this.g = i;
        return this;
    }

    public k st(long j) {
        this.f = j;
        return this;
    }

    public k ix(int i) {
        this.ax = i;
        return this;
    }

    public k l(long j) {
        this.p = j;
        return this;
    }

    public k st(String str) {
        this.st = str;
        return this;
    }

    public static k ix() {
        return new k();
    }

    public static k l() {
        k kVar = new k();
        kVar.l(System.currentTimeMillis());
        return kVar;
    }

    public k st(String str, Object obj) {
        if (!TextUtils.isEmpty(str) && obj != null) {
            this.i.put(str, obj);
        }
        return this;
    }

    public k st(Map<String, Object> map) {
        if (map != null && map.size() > 0) {
            this.i.putAll(map);
        }
        return this;
    }

    public long st() {
        return this.p;
    }
}
