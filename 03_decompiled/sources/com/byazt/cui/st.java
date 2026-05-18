package com.byazt.cui;

import android.content.Context;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import com.byazt.hd.ax;
import com.byazt.hd.e;
import com.byazt.hv.dm;
import com.byazt.hv.f;
import com.byazt.hv.jf;
import com.byazt.hv.z;
import com.byazt.lx.m;
import com.byazt.nt.PluginConstants;
import com.cdo.oaps.ad.OapsKey;
import com.huawei.openalliance.ad.constant.ba;
import com.tencent.connect.common.Constants;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 155, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public abstract class st {
    public String ix;
    public String l;
    public String mi;
    public JSONObject re;
    public com.byazt.zm.st st;
    public AtomicBoolean k = new AtomicBoolean(false);
    public AtomicBoolean eb = new AtomicBoolean(false);

    /* renamed from: com.byazt.cui.st$st, reason: collision with other inner class name */
    public interface InterfaceC0142st {
        void st(boolean z, Map<String, Object> map);
    }

    public st(com.byazt.zm.st stVar, String str, String str2, JSONObject jSONObject, String str3, String str4) {
        this.st = stVar;
        this.ix = str;
        this.mi = str4;
        this.l = str2;
        JSONObject jSONObject2 = new JSONObject();
        this.re = jSONObject2;
        try {
            if (this instanceof ix) {
                jSONObject2.putOpt("log_extra", str3);
                this.re.putOpt("resource_type", "union");
                this.re.putOpt("ts", Long.valueOf(System.currentTimeMillis() / 1000));
            } else if (this instanceof l) {
                jSONObject2.putOpt("timestamp", Long.valueOf(System.currentTimeMillis() / 1000));
                this.re.putOpt("ad_id", jSONObject.optString("ad_id"));
                this.re.putOpt("customer_id", jSONObject.optString("customer_id"));
            }
            this.re.putOpt(ba.D, str);
            this.re.putOpt(OapsKey.KEY_ACTIVE_CODE, Integer.valueOf(e.l(jf.getContext())));
            this.re.putOpt("app_name", dm.iy().p());
            this.re.putOpt("app_id", dm.iy().i());
            this.re.putOpt("app_version", com.byazt.pv.st.eb());
            this.re.putOpt("sdk_version", z.eb);
            this.re.putOpt(PluginConstants.KEY_PLUGIN_VERSION, "7.4.2.1");
            this.re.putOpt(Constants.PARAM_PLATFORM, "Android");
            this.re.putOpt("device_id", f.l());
            this.re.putOpt("web_url", str4);
        } catch (JSONException e) {
            ax.st(e);
        }
        st(str, str2);
    }

    public void ix() {
        st();
    }

    public abstract void ix(Context context, String str, com.byazt.zm.ix ixVar, WebResourceResponse webResourceResponse, m mVar, Map<String, Object> map);

    public abstract void l();

    public abstract void st();

    public abstract void st(Context context, String str, com.byazt.zm.ix ixVar, WebResourceResponse webResourceResponse, m mVar, Map<String, Object> map);

    public abstract void st(com.byazt.zm.ix ixVar, WebResourceResponse webResourceResponse, m mVar, InterfaceC0142st interfaceC0142st);

    public abstract void st(String str);

    public abstract void st(String str, String str2);

    public abstract void st(JSONObject jSONObject, String str, m mVar, String str2, String str3, Map<String, String> map, Map<String, Object> map2);

    public abstract boolean st(WebView webView);

    public abstract boolean st(m mVar);
}
