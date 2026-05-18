package com.byazt.ya;

import android.graphics.Bitmap;
import com.bytedance.component.sdk.annotation.RestrictTo;
import com.huawei.openalliance.ad.constant.ai;
import java.util.List;
import org.json.JSONArray;

@com.byazt.od.st(st = {0, 1, 50, 57})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class lg {
    public final ix ax;
    public final String dm;
    public Bitmap e;
    public final String eb;
    public final String ek;
    public final int ix;
    public final String k;
    public final String l;
    public final List<l> lg;
    public final String m;
    public final String mi;
    public final String re;
    public final JSONArray sl;
    public final int st;
    public final st t;
    public final int[][] v;

    @com.byazt.od.st(st = {0, 1, 50, 51})
    public static class ix {
        public int ix;
        public int l;
        public int st;
    }

    @com.byazt.od.st(st = {0, 1, 50, 1346})
    public static class l {
        public int ax;
        public int dm;
        public String eb;
        public int ix;
        public String k;
        public String l;
        public int lg;
        public String m;
        public String mi;
        public int re;
        public st sl;
        public int st;
        public int t;
        public st v;

        @com.byazt.od.st(st = {0, 1, 50, 1329})
        public static class st {
            public String ix;
            public int st;
        }
    }

    @com.byazt.od.st(st = {0, 1, 50, ai.s})
    public static class st {
        public boolean ix;
        public C0314st st = null;

        @com.byazt.od.st(st = {0, 1, 50, 41})
        /* renamed from: com.byazt.ya.lg$st$st, reason: collision with other inner class name */
        public static class C0314st {
            public float st = 5.0f;
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public lg(int i, int i2, String str, String str2, String str3, String str4, List<l> list, String str5, int[][] iArr, JSONArray jSONArray, String str6, String str7, st stVar, ix ixVar, String str8) {
        this.st = i;
        this.ix = i2;
        this.l = str;
        this.k = str2;
        this.eb = str3;
        this.re = str4;
        this.mi = str6;
        this.dm = str7;
        this.lg = list;
        this.m = str5;
        this.v = iArr;
        this.sl = jSONArray;
        this.t = stVar;
        this.ax = ixVar;
        this.ek = str8;
    }

    public String ax() {
        return this.eb;
    }

    public int[][] dm() {
        return this.v;
    }

    public String e() {
        return this.ek;
    }

    public String eb() {
        return this.mi;
    }

    public Bitmap ek() {
        return this.e;
    }

    public int ix() {
        return this.ix;
    }

    public String k() {
        return this.re;
    }

    public List<l> l() {
        return this.lg;
    }

    public JSONArray lg() {
        return this.sl;
    }

    public st m() {
        return this.t;
    }

    public String mi() {
        return this.m;
    }

    public String re() {
        return this.dm;
    }

    public String sl() {
        return this.l;
    }

    public int st() {
        return this.st;
    }

    public String t() {
        return this.k;
    }

    public ix v() {
        return this.ax;
    }

    public void st(Bitmap bitmap) {
        this.e = bitmap;
    }
}
