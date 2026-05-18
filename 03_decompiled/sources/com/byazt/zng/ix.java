package com.byazt.zng;

import android.os.Build;
import android.text.TextUtils;
import com.byazt.hd.e;
import com.byazt.hd.re;
import com.byazt.hv.dm;
import com.byazt.hv.jf;
import com.byazt.hv.z;
import com.byazt.id.lg;
import com.byazt.id.mi;
import com.byazt.iv.uh;
import com.byazt.iv.v;
import com.byazt.nt.PluginConstants;
import com.byazt.rf.eb;
import com.byazt.rf.k;
import com.hihonor.adsdk.base.g.j.e.a;
import java.io.IOException;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 667, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ix extends lg {

    @com.byazt.od.st(st = {0, 1, 667, 29})
    public static class st {
        public static final ix st = new ix();
    }

    private JSONObject k() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JSONObject ut = dm.iy().ut();
        boolean jx = jf.ix().jx();
        if (ut != null) {
            Iterator<String> keys = ut.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                if (!TextUtils.isEmpty(next)) {
                    JSONObject optJSONObject = ut.optJSONObject(next);
                    if (optJSONObject != null) {
                        optJSONObject.put("plugin_update_network", dm.iy().dw().st(next));
                    }
                    if (jx && next.equals("com.byted.live.lite")) {
                        jSONObject.putOpt(l.ix(), optJSONObject);
                    } else {
                        jSONObject.putOpt(next, optJSONObject);
                    }
                }
            }
        }
        return jSONObject;
    }

    private JSONObject l() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(a.hnadsw, v.l(false));
            jSONObject.put("conn_type", e.ix(jf.getContext()));
            jSONObject.put("os", 1);
            jSONObject.put("os_api", Build.VERSION.SDK_INT);
            jSONObject.put("sdk_version", z.eb);
            jSONObject.put(PluginConstants.KEY_PLUGIN_VERSION, "7.4.2.1");
            jSONObject.put("package_name", uh.m());
            jSONObject.put("app_version", uh.sl());
            jSONObject.put("app_code", uh.v());
            jSONObject.put("vendor", Build.MANUFACTURER);
            long currentTimeMillis = System.currentTimeMillis() / 1000;
            String i = dm.iy().i();
            jSONObject.put("ts", currentTimeMillis);
            jSONObject.put("app_id", i);
            jSONObject.put("req_sign", re.ix(i != null ? i.concat(String.valueOf(currentTimeMillis)).concat(z.eb) : ""));
            jSONObject.put("channel", z.dm);
            jSONObject.put("applog_did", v.iy());
            jSONObject.put("imei", v.dm());
            jSONObject.put("source", 1);
            jSONObject.put("device_abi", com.byazt.tg.ix.st());
            jSONObject.put("plugins", k());
            jSONObject.put("csj_type", dm.iy().uh() ? 1 : 0);
        } catch (Throwable unused) {
        }
        return jSONObject;
    }

    public static ix st() {
        return st.st;
    }

    public void ix() {
        if (e.st(jf.getContext())) {
            mi.ix(this);
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        eb ix = com.byazt.xn.eb.st().ix().ix();
        ix.st(uh.m("/api/ad/union/sdk/settings/plugins"));
        ix.ix("User-Agent", v.t());
        ix.st(com.byazt.hd.st.st(l()));
        ix.st(new com.byazt.ng.st() { // from class: com.byazt.zng.ix.1
            @Override // com.byazt.ng.st
            public void st(k kVar, com.byazt.kf.ix ixVar) {
                if (ixVar == null || !ixVar.lg() || TextUtils.isEmpty(ixVar.eb())) {
                    return;
                }
                try {
                    JSONObject jSONObject = new JSONObject(ixVar.eb());
                    if (jSONObject.optInt("cypher") == 3) {
                        String l = com.byazt.hd.st.l(jSONObject.optString("message"));
                        if (TextUtils.isEmpty(l)) {
                            return;
                        }
                        l.st().st(new JSONObject(l).optJSONArray("plugins"));
                    }
                } catch (JSONException unused) {
                }
            }

            @Override // com.byazt.ng.st
            public void st(k kVar, IOException iOException) {
                try {
                    Iterator<String> keys = dm.iy().ut().keys();
                    while (keys.hasNext()) {
                        l.st().st(keys.next(), 1007);
                    }
                } catch (Throwable unused) {
                }
            }
        });
    }

    private ix() {
        super("PluginSettingsFetchTask");
    }
}
