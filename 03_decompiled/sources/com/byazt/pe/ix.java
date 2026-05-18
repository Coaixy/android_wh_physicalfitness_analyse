package com.byazt.pe;

import android.content.Context;
import android.text.TextUtils;
import com.byazt.hd.ax;
import com.byazt.ys.qj;
import com.huawei.hms.framework.common.BundleUtil;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 1541, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ix implements st<com.byazt.pk.mi> {
    public Context st;

    public ix(Context context) {
        if (context != null) {
            this.st = context.getApplicationContext();
        }
    }

    private void l(com.byazt.pk.mi miVar) {
        if (this.st == null || miVar == null) {
            return;
        }
        qj st = qj.st("freqctl_" + miVar.ix(), this.st);
        JSONObject st2 = st(miVar, false);
        if (st2 != null) {
            st.st(miVar.k(), st2.toString());
        }
    }

    @Override // com.byazt.pe.eb
    public synchronized void delete(String str) {
        if (this.st != null && !TextUtils.isEmpty(str)) {
            qj.st("freqctl_".concat(String.valueOf(str)), this.st).re(str);
        }
    }

    @Override // com.byazt.pe.st
    /* renamed from: ix, reason: merged with bridge method [inline-methods] */
    public synchronized void st(com.byazt.pk.mi miVar) {
        if (miVar != null) {
            l(miVar);
        }
    }

    @Override // com.byazt.pe.eb
    /* renamed from: st, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public synchronized void ix(com.byazt.pk.mi miVar) {
        if (this.st != null && miVar != null) {
            qj st = qj.st("freqctl_" + miVar.ix(), this.st);
            String k = miVar.k();
            JSONObject st2 = st(miVar, true);
            if (st2 != null) {
                st.st(k, st2.toString());
            }
        }
    }

    @Override // com.byazt.pe.eb
    public synchronized com.byazt.pk.mi query(String str) {
        if (this.st == null) {
            return null;
        }
        return st(qj.st("freqctl_".concat(String.valueOf(str)), this.st).ix(str, ""), false);
    }

    @Override // com.byazt.pe.eb
    public synchronized void delete(String str, String str2) {
        if (this.st != null && !TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            qj.st("freqctl_".concat(String.valueOf(str)), this.st).re(str + BundleUtil.UNDERLINE_TAG + str2);
        }
    }

    @Override // com.byazt.pe.eb
    public synchronized com.byazt.pk.mi query(String str, String str2) {
        if (this.st == null) {
            return null;
        }
        return st(qj.st("freqctl_".concat(String.valueOf(str)), this.st).ix(str + BundleUtil.UNDERLINE_TAG + str2, ""), true);
    }

    private JSONObject st(com.byazt.pk.mi miVar, boolean z) {
        if (miVar == null) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("unity_id", miVar.k());
            if (miVar.st()) {
                jSONObject.put("adn_rit_show_rules_version", miVar.re());
            } else {
                jSONObject.put("waterfall_show_rules_version", miVar.eb());
            }
            jSONObject.put("timing_mode", miVar.mi());
            jSONObject.put("show_freqctl_rules", z ? miVar.lg() : miVar.m());
            return jSONObject;
        } catch (JSONException e) {
            ax.st(e);
            return null;
        }
    }

    private com.byazt.pk.mi st(String str, boolean z) {
        String string;
        String str2;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            String[] split = jSONObject.getString("unity_id").split(BundleUtil.UNDERLINE_TAG);
            String str3 = split.length > 0 ? split[0] : "";
            String str4 = split.length > 1 ? split[1] : "";
            if (z) {
                str2 = jSONObject.getString("adn_rit_show_rules_version");
                string = "";
            } else {
                string = jSONObject.getString("waterfall_show_rules_version");
                str2 = "";
            }
            return new com.byazt.pk.mi(str3, str4, string, str2, jSONObject.getInt("timing_mode"), jSONObject.getString("show_freqctl_rules"));
        } catch (JSONException e) {
            ax.st(e);
            return null;
        }
    }
}
