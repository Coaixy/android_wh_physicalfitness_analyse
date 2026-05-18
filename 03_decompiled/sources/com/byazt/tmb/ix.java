package com.byazt.tmb;

import java.util.ArrayList;
import java.util.Collection;
import org.json.JSONArray;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 167, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ix {
    public long dm;
    public ArrayList<Integer> eb;
    public int ix;
    public String k;
    public int l = 1;
    public long lg;
    public long m;
    public int mi;
    public com.byazt.cy.ix re;
    public JSONObject sl;
    public String st;
    public long v;

    public ArrayList<Integer> dm() {
        return this.eb;
    }

    public JSONObject eb() {
        return this.sl;
    }

    public int ix() {
        return this.ix;
    }

    public String k() {
        return this.k;
    }

    public int l() {
        return this.mi;
    }

    public long lg() {
        return this.dm;
    }

    public long m() {
        return this.lg;
    }

    public com.byazt.cy.ix mi() {
        return this.re;
    }

    public int re() {
        return this.l;
    }

    public long sl() {
        return this.v;
    }

    public String st() {
        return this.st;
    }

    public long v() {
        return this.m;
    }

    public void ix(int i) {
        this.mi = i;
    }

    public void k(long j) {
        this.v = j;
    }

    public void l(int i) {
        this.l = i;
    }

    public void st(String str) {
        this.st = str;
    }

    public void ix(String str) {
        this.k = str;
    }

    public void l(long j) {
        this.m = j;
    }

    public void st(int i) {
        this.ix = i;
    }

    public void ix(long j) {
        this.lg = j;
    }

    public void st(JSONObject jSONObject) {
        this.sl = jSONObject;
    }

    public void st(com.byazt.cy.ix ixVar) {
        this.re = ixVar;
    }

    public void st(ArrayList<Integer> arrayList) {
        this.eb = arrayList;
    }

    public static void st(ix ixVar) {
        int ix;
        if (ixVar == null || ixVar.mi() == null || (ix = ixVar.ix()) >= 0 || ix == -8) {
            return;
        }
        com.byazt.vl.ax.st().ix(new com.byazt.lvb.st() { // from class: com.byazt.tmb.ix.1
            @Override // com.byazt.lvb.st
            public com.byazt.ir.st st() throws Exception {
                JSONObject eb = ix.this.eb();
                if (eb == null) {
                    eb = new JSONObject();
                }
                eb.put("from", ix.this.re());
                eb.put("err_code", ix.this.ix());
                eb.put("err_msg", ix.this.k());
                eb.put("server_res_str", ix.this.st());
                if (ix.this.dm() != null && ix.this.dm().size() > 0) {
                    eb.put("mate_unavailable_code_list", new JSONArray((Collection) ix.this.dm()).toString());
                }
                com.byazt.hd.ax.st("AdLogInfoModel", "rd_client_custom_error = ", eb);
                return com.byazt.ir.ix.ix().st("rd_client_custom_error").st(ix.this.mi().g()).ix(eb.toString());
            }
        }, "rd_client_custom_error");
    }

    public void st(long j) {
        this.dm = j;
    }
}
