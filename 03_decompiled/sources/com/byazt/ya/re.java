package com.byazt.ya;

import android.graphics.Rect;
import android.util.LongSparseArray;
import android.util.SparseArray;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.bytedance.component.sdk.annotation.RestrictTo;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;

@com.byazt.od.st(st = {0, 1, 50, 14})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class re {
    public boolean ax;
    public LongSparseArray<com.byazt.gj.dm> dm;
    public k e;
    public Map<String, com.byazt.ni.l> eb;
    public ix f;
    public st g;
    public Map<String, lg> k;
    public Map<String, List<com.byazt.gj.dm>> l;
    public List<com.byazt.gj.dm> lg;
    public Rect m;
    public SparseArray<com.byazt.ni.k> mi;
    public l q;
    public List<com.byazt.ni.re> re;
    public float sl;
    public float t;
    public float v;
    public final f st = new f();
    public final HashSet<String> ix = new HashSet<>();
    public int ek = 0;
    public String iy = "";

    @com.byazt.od.st(st = {0, 1, 50, 1758})
    public static class ix {
        public int eb;
        public Map<String, Object> ix;
        public int k;
        public Map<String, Object> l;
        public JSONArray mi;
        public String re;
        public int st;
    }

    @com.byazt.od.st(st = {0, 1, 50, 1660})
    public static class k {
        public String dm;
        public int[] eb;
        public String ix;
        public String k;
        public String l;
        public JSONArray lg;
        public int m;
        public JSONArray mi;
        public String re;
        public String[] sl;
        public int st;
        public int v;
    }

    @com.byazt.od.st(st = {0, 1, 50, 72})
    public static class l {
        public String eb;
        public int[][] ix;
        public int k = 10;
        public JSONArray l;
        public String st;
    }

    @com.byazt.od.st(st = {0, 1, 50, MediaPlayer.MEDIA_PLAYER_OPTION_RTC_STATS_REPORT_INTERVAL})
    public static class st {
        public String ix;
        public String k;
        public String l;
        public String st;
        public float eb = -1.0f;
        public float re = -1.0f;
        public float mi = -1.0f;
        public float dm = -1.0f;

        public String toString() {
            return "area[" + this.st + "," + this.ix + "," + this.l + "," + this.k + "]->[" + this.eb + "," + this.re + "," + this.mi + "," + this.dm + "]";
        }
    }

    public List<com.byazt.gj.dm> ax() {
        return this.lg;
    }

    public k dm() {
        return this.e;
    }

    public Map<String, com.byazt.ni.l> e() {
        return this.eb;
    }

    public float eb() {
        return (long) ((f() / this.t) * 1000.0f);
    }

    public SparseArray<com.byazt.ni.k> ek() {
        return this.mi;
    }

    public float f() {
        return this.sl - this.v;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public int ix() {
        return this.ek;
    }

    public Map<String, lg> iy() {
        return this.k;
    }

    public Rect k() {
        return this.m;
    }

    public f l() {
        return this.st;
    }

    public String lg() {
        return this.iy;
    }

    public st m() {
        return this.g;
    }

    public float mi() {
        return this.sl;
    }

    public float re() {
        return this.v;
    }

    public ix sl() {
        return this.f;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public void st(Rect rect, float f, float f2, float f3, List<com.byazt.gj.dm> list, LongSparseArray<com.byazt.gj.dm> longSparseArray, Map<String, List<com.byazt.gj.dm>> map, Map<String, lg> map2, SparseArray<com.byazt.ni.k> sparseArray, Map<String, com.byazt.ni.l> map3, List<com.byazt.ni.re> list2, k kVar, String str, ix ixVar, l lVar, st stVar) {
        this.m = rect;
        this.v = f;
        this.sl = f2;
        this.t = f3;
        this.lg = list;
        this.dm = longSparseArray;
        this.l = map;
        this.k = map2;
        this.mi = sparseArray;
        this.eb = map3;
        this.re = list2;
        this.e = kVar;
        this.iy = str;
        this.f = ixVar;
        this.q = lVar;
        this.g = stVar;
    }

    public float t() {
        return this.t;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("LottieComposition:\n");
        Iterator<com.byazt.gj.dm> it = this.lg.iterator();
        while (it.hasNext()) {
            sb.append(it.next().st("\t"));
        }
        return sb.toString();
    }

    public l v() {
        return this.q;
    }

    public void ix(boolean z) {
        this.st.st(z);
    }

    public com.byazt.ni.re l(String str) {
        int size = this.re.size();
        for (int i = 0; i < size; i++) {
            com.byazt.ni.re reVar = this.re.get(i);
            if (reVar.st(str)) {
                return reVar;
            }
        }
        return null;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public List<com.byazt.gj.dm> ix(String str) {
        return this.l.get(str);
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public void st(String str) {
        com.byazt.fn.eb.ix(str);
        this.ix.add(str);
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public void st(boolean z) {
        this.ax = z;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public void st(int i) {
        this.ek += i;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public boolean st() {
        return this.ax;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public com.byazt.gj.dm st(long j) {
        return this.dm.get(j);
    }

    public float st(float f) {
        return com.byazt.fn.dm.st(this.v, this.sl, f);
    }
}
