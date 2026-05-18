package com.byazt.pe;

import android.content.Context;
import android.text.TextUtils;
import com.byazt.hd.ax;
import com.byazt.pk.lg;
import com.byazt.ys.qj;
import com.hihonor.adsdk.base.g.j.e.a;
import com.huawei.hms.framework.common.BundleUtil;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 1541, 44})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class k implements l<lg> {
    public Context st;

    public k(Context context) {
        if (context != null) {
            this.st = context.getApplicationContext();
        }
    }

    @Override // com.byazt.pe.eb
    public synchronized void delete(String str) {
        if (str.contains(BundleUtil.UNDERLINE_TAG)) {
            throw new RuntimeException(" has slotId");
        }
        if (this.st != null && !TextUtils.isEmpty(str)) {
            qj.st("pacing_".concat(str), this.st).re(str);
        }
    }

    @Override // com.byazt.pe.eb
    /* renamed from: st, reason: merged with bridge method [inline-methods] */
    public synchronized void ix(lg lgVar) {
        try {
            if (this.st != null && lgVar != null) {
                qj st = qj.st("pacing_" + lgVar.ix(), this.st);
                String k = lgVar.k();
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("unity_id", lgVar.k());
                    if (!lgVar.st()) {
                        jSONObject.put("waterfall_show_rules_version", lgVar.eb());
                        jSONObject.put("adn_rit_show_rules_version", lgVar.re());
                    }
                    jSONObject.put("timing_mode", lgVar.mi());
                    StringBuilder sb = new StringBuilder();
                    sb.append(lgVar.lg());
                    jSONObject.put("show_pacing", sb.toString());
                    jSONObject.put("show_pacing_rule_id", lgVar.m());
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(lgVar.v());
                    jSONObject.put(a.U0, sb2.toString());
                    st.st(k, jSONObject.toString());
                } catch (JSONException e) {
                    ax.st(e);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.byazt.pe.eb
    public synchronized lg query(String str) {
        if (!str.contains(BundleUtil.UNDERLINE_TAG)) {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            return st(qj.st("pacing_".concat(str), this.st).ix(str, ""), false);
        }
        throw new RuntimeException(" has slotId");
    }

    @Override // com.byazt.pe.eb
    public synchronized void delete(String str, String str2) {
        if (!str.contains(BundleUtil.UNDERLINE_TAG)) {
            if (this.st != null && !TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
                qj.st("pacing_".concat(str), this.st).re(str + BundleUtil.UNDERLINE_TAG + str2);
            }
        } else {
            throw new RuntimeException(" has slotId");
        }
    }

    @Override // com.byazt.pe.eb
    public synchronized lg query(String str, String str2) {
        if (!str.contains(BundleUtil.UNDERLINE_TAG)) {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            return st(qj.st("pacing_".concat(str), this.st).ix(str + BundleUtil.UNDERLINE_TAG + str2, ""), true);
        }
        throw new RuntimeException(" has slotId");
    }

    private lg st(String str, boolean z) {
        String str2;
        String str3;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            String[] split = jSONObject.getString("unity_id").split(BundleUtil.UNDERLINE_TAG);
            String str4 = split.length > 0 ? split[0] : "";
            String str5 = split.length > 1 ? split[1] : "";
            if (z) {
                str2 = "";
                str3 = str2;
            } else {
                String string = jSONObject.getString("waterfall_show_rules_version");
                str3 = jSONObject.getString("adn_rit_show_rules_version");
                str2 = string;
            }
            return new lg(str4, str5, str2, str3, jSONObject.getInt("timing_mode"), jSONObject.getString("show_pacing"), jSONObject.getString("show_pacing_rule_id"), jSONObject.getString(a.U0));
        } catch (JSONException e) {
            ax.st(e);
            return null;
        }
    }

    @Override // com.byazt.pe.l
    public synchronized void st(String str, long j) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        lg query = query(str);
        if (query != null) {
            query.st(j);
            ix(query);
        }
    }

    @Override // com.byazt.pe.l
    public synchronized void st(String str, String str2, long j) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            lg query = query(str, str2);
            if (query != null) {
                query.st(j);
                ix(query);
            }
        }
    }
}
