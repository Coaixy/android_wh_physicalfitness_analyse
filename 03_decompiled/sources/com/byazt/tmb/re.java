package com.byazt.tmb;

import android.text.TextUtils;
import java.util.HashMap;
import org.json.JSONArray;

@com.byazt.od.st(st = {0, 1, 167, 14})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class re {
    public HashMap<String, String> ax = new HashMap<>();
    public String dm;
    public String eb;
    public String ix;
    public String k;
    public String l;
    public JSONArray lg;
    public String m;
    public String mi;
    public String re;
    public float sl;
    public String st;
    public JSONArray t;
    public String v;

    public String ax() {
        return this.v;
    }

    public String dm() {
        return this.k;
    }

    public String eb() {
        return this.st;
    }

    public String ix() {
        return this.eb;
    }

    public JSONArray k() {
        return this.t;
    }

    public float l() {
        return this.sl;
    }

    public String lg() {
        return this.re;
    }

    public String m() {
        return this.mi;
    }

    public String mi() {
        return this.l;
    }

    public String re() {
        return this.ix;
    }

    public JSONArray sl() {
        return this.lg;
    }

    public void st(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.ax.put(str, str2);
    }

    public String t() {
        return this.m;
    }

    public String v() {
        return this.dm;
    }

    public void dm(String str) {
        this.dm = str;
    }

    public void eb(String str) {
        this.k = str;
    }

    public void ix(String str) {
        this.st = str;
    }

    public void k(String str) {
        this.l = str;
    }

    public void l(String str) {
        this.ix = str;
    }

    public void lg(String str) {
        this.m = str;
    }

    public void m(String str) {
        this.v = str;
    }

    public void mi(String str) {
        this.mi = str;
    }

    public void re(String str) {
        this.re = str;
    }

    public void ix(JSONArray jSONArray) {
        this.lg = jSONArray;
    }

    public HashMap<String, String> st() {
        return this.ax;
    }

    public void st(String str) {
        this.eb = str;
    }

    public void st(float f) {
        this.sl = f;
    }

    public void st(JSONArray jSONArray) {
        this.t = jSONArray;
    }
}
