package com.byazt.tmb;

import com.cdo.oaps.ad.OapsKey;
import org.json.JSONArray;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 167, 106})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class e {
    public double ix;
    public double k;
    public double l;
    public double st;

    public e(double d, double d2, double d3, double d4) {
        this.st = d;
        this.ix = d2;
        this.l = d3;
        this.k = d4;
    }

    public static e ix(e eVar, e eVar2) {
        if (eVar == null) {
            return eVar2;
        }
        if (eVar2 == null) {
            return null;
        }
        double d = eVar.st;
        double d2 = eVar.ix;
        double d3 = eVar.l + d;
        double d4 = eVar.k + d2;
        double d5 = eVar2.st;
        double d6 = eVar2.ix;
        double d7 = eVar2.l + d5;
        double d8 = eVar2.k + d6;
        double min = Math.min(d, d5);
        double min2 = Math.min(d2, d6);
        return new e(min, min2, Math.abs(Math.max(d3, d7) - min), Math.abs(Math.max(d4, d8) - min2));
    }

    public boolean st(double d, double d2) {
        double d3 = this.l;
        if (d3 <= 0.0d) {
            return false;
        }
        double d4 = this.k;
        if (d4 <= 0.0d) {
            return false;
        }
        double d5 = this.st;
        if (d <= d5 || d >= d5 + d3) {
            return false;
        }
        double d6 = this.ix;
        return d2 > d6 && d2 < d6 + d4;
    }

    public static e st(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        JSONArray optJSONArray = jSONObject.optJSONArray(OapsKey.KEY_POINT);
        JSONArray optJSONArray2 = jSONObject.optJSONArray(OapsKey.KEY_SIZE);
        if (optJSONArray == null || optJSONArray.length() != 2 || optJSONArray2 == null || optJSONArray2.length() != 2) {
            return null;
        }
        return new e(optJSONArray.optDouble(0), optJSONArray.optDouble(1), optJSONArray2.optInt(0), optJSONArray2.optInt(1));
    }

    public static JSONObject st(e eVar) {
        if (eVar == null) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            JSONArray jSONArray = new JSONArray();
            jSONArray.put(0, eVar.st);
            jSONArray.put(1, eVar.ix);
            jSONObject.put(OapsKey.KEY_POINT, jSONArray);
            JSONArray jSONArray2 = new JSONArray();
            jSONArray2.put(0, eVar.l);
            jSONArray2.put(1, eVar.k);
            jSONObject.put(OapsKey.KEY_SIZE, jSONArray2);
            return jSONObject;
        } catch (Exception e) {
            com.byazt.hd.ax.st("xeasy", "json:" + e.getMessage());
            return null;
        }
    }

    public static double st(e eVar, e eVar2) {
        if (eVar == null || eVar2 == null) {
            return 0.0d;
        }
        double d = eVar.st;
        double d2 = eVar.ix;
        double d3 = eVar.l + d;
        double d4 = eVar.k + d2;
        double d5 = eVar2.st;
        double d6 = eVar2.ix;
        double d7 = eVar2.l + d5;
        double d8 = eVar2.k + d6;
        double max = Math.max(d, d5);
        double max2 = Math.max(d2, d6);
        double min = (Math.min(d3, d7) - max) * (Math.min(d4, d8) - max2);
        if (d2 >= d8 || d3 <= d5 || d4 <= d6 || d >= d7) {
            return 0.0d;
        }
        return min;
    }
}
