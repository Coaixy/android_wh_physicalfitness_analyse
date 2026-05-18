package com.byazt.tmb;

import android.os.Bundle;
import com.byazt.ve.l;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 167, 1389})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class rt {
    public int e;
    public Bundle ek;
    public l.st g;
    public String ix;
    public String iy;
    public int k;
    public int l;
    public long lg;
    public long m;
    public long v;
    public String q = com.byazt.iv.uh.lg();
    public int st = -1;
    public JSONArray eb = null;
    public int re = 1;
    public long mi = System.currentTimeMillis();
    public long dm = System.currentTimeMillis();
    public JSONObject sl = null;
    public int t = -1;
    public com.byazt.hv.p ax = com.byazt.hv.p.st("");
    public boolean f = false;

    public String ix() {
        return this.q;
    }

    public rt st() {
        rt rtVar = new rt();
        rtVar.st = this.st;
        rtVar.eb = this.eb;
        rtVar.re = this.re;
        rtVar.mi = this.mi;
        rtVar.lg = this.lg;
        rtVar.m = this.m;
        rtVar.v = this.v;
        rtVar.t = this.t;
        return rtVar;
    }

    public void st(String str) {
        this.q = str;
    }

    public void st(String str, boolean z) {
        com.byazt.hv.p pVar;
        if (!z || (pVar = this.ax) == null || str == null) {
            return;
        }
        pVar.ix("cst_".concat(str));
    }

    public void st(String str, long j, boolean z) {
        com.byazt.hv.p pVar;
        if (!z || (pVar = this.ax) == null || str == null) {
            return;
        }
        pVar.st("cst_".concat(str), j);
    }

    public void st(int i, String str, int i2) {
        this.g = new l.st(i, str, i2, System.currentTimeMillis());
    }

    public void st(Object obj, int i) {
        int i2 = obj != null ? 1 : 0;
        try {
            if (obj instanceof List) {
                i2 = ((List) obj).size();
            }
        } catch (Exception unused) {
        }
        l.st stVar = this.g;
        if (stVar != null) {
            stVar.st(i2);
            com.byazt.ve.l.st(this.g, i);
            this.g = null;
        }
    }
}
