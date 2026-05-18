package com.byazt.tcp;

import android.util.SparseArray;
import java.util.function.Function;

@com.byazt.od.st(st = {0, 1, 500, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class l implements com.byazt.hh.l {
    public Function<SparseArray<Object>, Object> ix;
    public String l;
    public String st;

    public l(String str) {
        this.st = str;
    }

    private String st() {
        String str = this.st;
        str.hashCode();
        switch (str) {
            case "sigmob":
                return "s";
            case "xiaomi":
                return "x";
            case "ks":
                return "k";
            case "gdt":
                return "g";
            case "admob":
                return "a";
            case "baidu":
                return "b";
            case "unity":
                return "u";
            default:
                return null;
        }
    }

    @Override // com.byazt.hh.l
    public String getAdnName() {
        return this.st;
    }

    @Override // com.byazt.hh.l
    public String getAdnVersion() {
        String str = this.st;
        str.hashCode();
        switch (str) {
            case "xiaomi":
                return com.byazt.hh.eb.dm();
            case "ks":
                return com.byazt.hh.eb.re();
            case "gdt":
                return com.byazt.hh.eb.mi();
            default:
                return null;
        }
    }

    @Override // com.byazt.hh.l
    public String getAdnVersionListKey() {
        return st() + "_adn_version";
    }

    @Override // com.byazt.hh.l
    public String getClassName() {
        return st() + "_class_name";
    }

    @Override // com.byazt.hh.l
    public Function<SparseArray<Object>, Object> getInitBridge() {
        return eb.ix(this.st);
    }

    @Override // com.byazt.hh.l
    public Function<SparseArray<Object>, Object> getManager() {
        return this.ix;
    }

    @Override // com.byazt.hh.l
    public String getUnSupportVersion() {
        return this.l;
    }

    @Override // com.byazt.hh.l
    public void saveManager(Function<SparseArray<Object>, Object> function) {
        this.ix = function;
    }

    @Override // com.byazt.hh.l
    public void saveUnSupportVersion(String str) {
        this.l = str;
    }
}
