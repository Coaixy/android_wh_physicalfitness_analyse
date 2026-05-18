package com.byazt.jt;

import java.util.Map;

@com.byazt.od.st(st = {0, 1, 664, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class l {
    public boolean st = false;
    public boolean ix = true;
    public Map<String, Integer> l = null;
    public Map<String, String> k = null;
    public int eb = 10;
    public int re = 1;
    public int mi = 1;
    public int dm = 10;
    public int lg = 1;
    public int m = 1;
    public int v = 900;
    public int sl = 120;
    public String t = null;
    public int ax = 0;
    public long ek = 0;

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(" localEnable: ");
        sb.append(this.st);
        sb.append(" probeEnable: ");
        sb.append(this.ix);
        sb.append(" hostFilter: ");
        Map<String, Integer> map = this.l;
        sb.append(map != null ? map.size() : 0);
        sb.append(" hostMap: ");
        Map<String, String> map2 = this.k;
        sb.append(map2 != null ? map2.size() : 0);
        sb.append(" reqTo: ");
        sb.append(this.eb);
        sb.append("#");
        sb.append(this.re);
        sb.append("#");
        sb.append(this.mi);
        sb.append(" reqErr: ");
        sb.append(this.dm);
        sb.append("#");
        sb.append(this.lg);
        sb.append("#");
        sb.append(this.m);
        sb.append(" updateInterval: ");
        sb.append(this.v);
        sb.append(" updateRandom: ");
        sb.append(this.sl);
        sb.append(" httpBlack: ");
        sb.append(this.t);
        return sb.toString();
    }
}
