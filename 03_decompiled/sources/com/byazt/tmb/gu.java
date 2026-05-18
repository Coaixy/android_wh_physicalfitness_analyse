package com.byazt.tmb;

import com.huawei.openalliance.ad.constant.bf;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 167, 1477})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class gu {
    public long dm;
    public int eb;
    public int ix;
    public int k;
    public int l;
    public int lg;
    public int m = 0;
    public long mi;
    public long re;
    public zw st;

    public gu(zw zwVar) {
        this.st = zwVar;
    }

    public void ix(int i) {
        this.l = i;
        if (i == 2) {
            this.eb++;
        }
    }

    public void k(int i) {
        this.lg = i;
        this.dm = System.currentTimeMillis();
    }

    public void l(int i) {
        this.k = i;
    }

    public void st(JSONObject jSONObject, boolean z) {
        if (jSONObject == null) {
            return;
        }
        try {
            jSONObject.put("ca_send_ts", this.st.ci());
            jSONObject.put("ca_bid_rst", this.k);
            jSONObject.put("ca_reuse_cnt", this.eb);
            jSONObject.put("ca_obj_ts", this.re);
            jSONObject.put("ca_fnl_st", this.lg);
            jSONObject.put("ca_rpt_show_cnt", this.m);
            jSONObject.put("ca_libra_group", dm.st(com.byazt.iv.uh.v(this.st)).t());
            jSONObject.put("ca_ad_index", this.st.sw());
            if (z) {
                String str = this.st.kr() + this.st.yj();
                Integer remove = com.byazt.ve.st.ix().remove(str);
                int valueOf = remove == null ? 1 : Integer.valueOf(remove.intValue() + 1);
                com.byazt.ve.st.ix().put(str, valueOf);
                jSONObject.put("meta_show_count", valueOf);
                String str2 = com.byazt.iv.uh.t(this.st) + this.st.yj();
                Integer remove2 = com.byazt.ve.st.l().remove(str2);
                int valueOf2 = remove2 == null ? 1 : Integer.valueOf(remove2.intValue() + 1);
                com.byazt.ve.st.l().put(str2, valueOf2);
                jSONObject.put("meta_origin_show_count", valueOf2);
                com.byazt.ve.l.st(this.st);
                JSONObject st = com.byazt.ve.l.st(com.byazt.iv.uh.v(this.st));
                if (st != null) {
                    jSONObject.put("ca_interval_info", st);
                }
            }
        } catch (JSONException unused) {
        }
    }

    public void l() {
        this.mi = System.currentTimeMillis();
        this.m++;
        k(1);
    }

    public void ix() {
        this.re = System.currentTimeMillis();
    }

    public gu(zw zwVar, JSONObject jSONObject) {
        this.st = zwVar;
        if (jSONObject != null) {
            this.ix = jSONObject.optInt("req_type", 0);
            this.l = jSONObject.optInt(com.hihonor.adsdk.base.g.j.e.a.hnadsd, 0);
            this.k = jSONObject.optInt(bf.aW, 0);
            this.eb = jSONObject.optInt("reuse_count", 0);
            this.re = jSONObject.optLong("object_create_time", 0L);
            this.mi = jSONObject.optLong(com.hihonor.adsdk.base.g.j.e.a.U0, 0L);
            this.dm = jSONObject.optLong("final_ts", 0L);
            this.lg = jSONObject.optInt("final_status", 0);
        }
    }

    public JSONObject st() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("req_type", this.ix);
            jSONObject.put(com.hihonor.adsdk.base.g.j.e.a.hnadsd, this.l);
            jSONObject.put(bf.aW, this.k);
            jSONObject.put("reuse_count", this.eb);
            jSONObject.put("object_create_time", this.re);
            jSONObject.put(com.hihonor.adsdk.base.g.j.e.a.U0, this.mi);
            jSONObject.put("final_ts", this.dm);
            jSONObject.put("final_status", this.lg);
            jSONObject.put("show_count", this.m);
        } catch (JSONException unused) {
        }
        return jSONObject;
    }

    public void st(int i) {
        this.ix = i;
    }
}
