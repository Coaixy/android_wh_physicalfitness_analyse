package com.byazt.kl;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 1300, 75})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class mi {
    public boolean st = false;
    public boolean ix = false;
    public boolean l = false;
    public boolean k = false;
    public boolean eb = false;

    public static mi st(String str) {
        mi miVar = new mi();
        if (TextUtils.isEmpty(str)) {
            com.byazt.nf.re.st().delete();
            return miVar;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            miVar.st = jSONObject.optBoolean("use_csj_main", false);
            miVar.ix = jSONObject.optBoolean("use_layze_layout", false);
            miVar.l = jSONObject.optBoolean("create_ad_in_io", false);
            miVar.k = jSONObject.optBoolean("opt_panel_view", false);
            boolean optBoolean = jSONObject.optBoolean("so_lock", false);
            miVar.eb = optBoolean;
            if (optBoolean) {
                com.byazt.nf.re.st().mkdirs();
            } else {
                com.byazt.nf.re.st().delete();
            }
        } catch (Throwable unused) {
        }
        return miVar;
    }

    @NonNull
    public String toString() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("use_csj_main", this.st);
            jSONObject.put("use_layze_layout", this.ix);
            jSONObject.put("create_ad_in_io", this.l);
            jSONObject.put("opt_panel_view", this.k);
            jSONObject.put("so_lock", this.eb);
            return jSONObject.toString();
        } catch (Throwable unused) {
            return "";
        }
    }
}
