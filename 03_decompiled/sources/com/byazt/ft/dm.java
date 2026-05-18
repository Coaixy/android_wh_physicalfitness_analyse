package com.byazt.ft;

import android.text.TextUtils;
import com.tencent.smtt.sdk.TbsListener;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 971, TbsListener.ErrorCode.INCR_UPDATE_EXCEPTION})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class dm {
    public boolean ax;
    public float dm;
    public float eb;
    public float ix;
    public float k;
    public float l;
    public eb lg;
    public List<dm> m;
    public float mi;
    public float re;
    public List<List<dm>> sl;
    public String st;
    public String t;
    public dm v;
    public Map<String, String> ek = new HashMap();
    public Map<Integer, String> e = new HashMap();

    public int ax() {
        re eb = this.lg.eb();
        return eb.rt() + eb.oj();
    }

    public float dm() {
        return this.re;
    }

    public float e() {
        re eb = this.lg.eb();
        return ax() + eb.iy() + eb.ax() + (eb.sl() * 2.0f);
    }

    public float eb() {
        return this.eb;
    }

    public float ek() {
        re eb = this.lg.eb();
        return t() + eb.ek() + eb.e() + (eb.sl() * 2.0f);
    }

    public boolean f() {
        List<dm> list = this.m;
        return list == null || list.size() <= 0;
    }

    public Map<String, String> g() {
        return this.ek;
    }

    public boolean i() {
        return TextUtils.equals(this.lg.eb().qj(), "flex");
    }

    public Map<Integer, String> ix() {
        return this.e;
    }

    public List<List<dm>> iy() {
        return this.sl;
    }

    public void jf() {
        List<List<dm>> list = this.sl;
        if (list == null || list.size() <= 0) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (List<dm> list2 : this.sl) {
            if (list2 != null && list2.size() > 0) {
                arrayList.add(list2);
            }
        }
        this.sl = arrayList;
    }

    public float k() {
        return this.k;
    }

    public String l() {
        return this.st;
    }

    public float lg() {
        return this.mi;
    }

    public eb m() {
        return this.lg;
    }

    public float mi() {
        return this.l;
    }

    public String p() {
        return this.lg.eb().p();
    }

    public boolean q() {
        return this.ax;
    }

    public float re() {
        return this.ix;
    }

    public dm sl() {
        return this.v;
    }

    public String st() {
        return this.t;
    }

    public int t() {
        re eb = this.lg.eb();
        return eb.jz() + eb.b();
    }

    public String toString() {
        return "DynamicLayoutUnit{id='" + this.st + "', x=" + this.ix + ", y=" + this.l + ", width=" + this.re + ", height=" + this.mi + ", remainWidth=" + this.dm + ", rootBrick=" + this.lg + ", childrenBrickUnits=" + this.m + '}';
    }

    public List<dm> v() {
        return this.m;
    }

    public boolean x() {
        return this.lg.eb().uj() < 0 || this.lg.eb().gh() < 0 || this.lg.eb().wg() < 0 || this.lg.eb().vu() < 0;
    }

    public void eb(float f) {
        this.re = f;
    }

    public void ix(String str) {
        this.st = str;
    }

    public void k(float f) {
        this.l = f;
    }

    public void l(float f) {
        this.ix = f;
    }

    public void mi(float f) {
        this.dm = f;
    }

    public void re(float f) {
        this.mi = f;
    }

    public void st(String str) {
        this.t = str;
    }

    public void ix(float f) {
        this.eb = f;
    }

    public void l(String str) {
        this.lg.eb().re(str);
    }

    public void st(JSONArray jSONArray) {
        if (jSONArray != null) {
            try {
                if (jSONArray.length() == 0) {
                    return;
                }
                for (int i = 0; i < jSONArray.length(); i++) {
                    JSONObject optJSONObject = jSONArray.optJSONObject(i);
                    this.e.put(Integer.valueOf(optJSONObject.optInt("id")), optJSONObject.optString("value"));
                }
            } catch (Throwable unused) {
            }
        }
    }

    public void ix(List<List<dm>> list) {
        this.sl = list;
    }

    public void st(float f) {
        this.k = f;
    }

    public void st(eb ebVar) {
        this.lg = ebVar;
    }

    public void st(List<dm> list) {
        this.m = list;
    }

    public void st(dm dmVar) {
        this.v = dmVar;
    }

    public void st(boolean z) {
        this.ax = z;
    }

    public void st(String str, String str2) {
        this.ek.put(str, str2);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public String st(int i) {
        boolean z;
        int i2;
        StringBuilder sb = new StringBuilder();
        sb.append(this.lg.getType());
        sb.append(":");
        sb.append(this.st);
        if (this.lg.eb() != null) {
            sb.append(":");
            sb.append(this.lg.eb().qk());
        }
        sb.append(":");
        sb.append(i);
        if (this.lg.eb() != null) {
            sb.append(":");
            String by = this.lg.eb().by();
            by.hashCode();
            switch (by.hashCode()) {
                case 57:
                    if (by.equals("9")) {
                        z = false;
                        break;
                    }
                    z = -1;
                    break;
                case 1573:
                    if (by.equals("16")) {
                        z = true;
                        break;
                    }
                    z = -1;
                    break;
                case 1607:
                    if (by.equals("29")) {
                        z = 2;
                        break;
                    }
                    z = -1;
                    break;
                default:
                    z = -1;
                    break;
            }
            switch (z) {
                case false:
                case true:
                case true:
                    i2 = 1;
                    break;
                default:
                    i2 = 0;
                    break;
            }
            String by2 = this.lg.eb().by();
            by2.hashCode();
            if (by2.equals("17") || by2.equals("18")) {
                i2 = (i2 * 10) + 2;
            }
            String by3 = this.lg.eb().by();
            by3.hashCode();
            switch (by3) {
                case "0":
                case "5":
                case "10":
                case "12":
                case "13":
                case "20":
                case "22":
                case "24":
                case "29":
                    i2 = (i2 * 10) + 3;
                    break;
            }
            sb.append(i2);
        }
        return sb.toString();
    }
}
