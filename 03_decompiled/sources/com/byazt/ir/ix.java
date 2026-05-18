package com.byazt.ir;

import android.os.Build;
import android.text.TextUtils;
import com.byazt.hd.ax;
import com.byazt.hd.e;
import com.byazt.hv.dm;
import com.byazt.hv.jf;
import com.byazt.hv.z;
import com.byazt.ir.ix;
import com.byazt.iv.uh;
import com.byazt.iv.v;
import com.byazt.nt.PluginConstants;
import com.byazt.pw.BaseConstants;
import com.hihonor.adsdk.base.g.j.e.a;
import com.umeng.socialize.net.utils.SocializeProtocolConstants;
import org.json.JSONObject;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

@com.byazt.od.st(st = {0, 1, 1399, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ix<T extends ix> implements st {
    public String ax;
    public String dm;
    public String eb;
    public String ek;
    public String ix;
    public String l;
    public String m;
    public String sl;
    public String st;
    public String t;
    public String v;
    public String k = z.eb;
    public long re = System.currentTimeMillis() / 1000;
    public int mi = 0;
    public int lg = 0;

    private T f() {
        return this;
    }

    public static ix<ix> ix() {
        return new ix<>();
    }

    private JSONObject iy() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("os", 1);
            com.byazt.hmk.ix.ix(jf.getContext(), jSONObject);
            jSONObject.put(a.hnadsw, v.l(false));
            jSONObject.put("model", v.ix());
            jSONObject.put(SocializeProtocolConstants.PROTOCOL_KEY_ANDROID_ID, v.st());
            jSONObject.put("vendor", Build.MANUFACTURER);
            jSONObject.put("package_name", uh.m());
            jSONObject.put("ua", v.t());
            jSONObject.put("applog_did", v.iy());
            jSONObject.put(IjkMediaPlayer.OnNativeInvokeListener.ARG_IP, v.ax());
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    public String ax() {
        return this.v;
    }

    public String dm() {
        return this.eb;
    }

    public String e() {
        return this.ek;
    }

    public String eb() {
        return this.l;
    }

    public String ek() {
        return this.sl;
    }

    public String getType() {
        return this.st;
    }

    public String k() {
        return this.ix;
    }

    public String l() {
        return this.t;
    }

    public long lg() {
        return this.re;
    }

    public int m() {
        return this.mi;
    }

    public String mi() {
        return this.ax;
    }

    public String re() {
        return this.k;
    }

    public int sl() {
        return this.lg;
    }

    @Override // com.byazt.ir.st
    public JSONObject st() {
        JSONObject jSONObject = new JSONObject();
        try {
            if (!TextUtils.isEmpty(getType())) {
                jSONObject.put("type", getType());
            }
            if (!TextUtils.isEmpty(k())) {
                jSONObject.put("rit", k());
            }
            if (!TextUtils.isEmpty(eb())) {
                jSONObject.put("creative_id", eb());
            }
            if (!TextUtils.isEmpty(re())) {
                jSONObject.put("ad_sdk_version", re());
            }
            if (TextUtils.isEmpty(dm())) {
                jSONObject.put("app_version", uh.sl());
            } else {
                jSONObject.put("app_version", dm());
            }
            if (lg() > 0) {
                jSONObject.put("timestamp", lg());
            }
            if (m() > 0) {
                jSONObject.put("adtype", m());
            }
            if (!TextUtils.isEmpty(v())) {
                jSONObject.put("req_id", v());
            }
            jSONObject.put("error_code", sl());
            if (!TextUtils.isEmpty(t())) {
                jSONObject.put(a.hnadst, t());
            }
            if (!TextUtils.isEmpty(ax())) {
                jSONObject.put(BaseConstants.EVENT_LABEL_EXTRA, ax());
            }
            if (!TextUtils.isEmpty(ek())) {
                jSONObject.put("image_url", ek());
            }
            if (!TextUtils.isEmpty(l())) {
                jSONObject.put("event_extra", l());
            }
            if (!TextUtils.isEmpty(mi())) {
                jSONObject.put("duration", mi());
            }
            if (!TextUtils.isEmpty(dm.iy().i())) {
                jSONObject.put("appid", dm.iy().i());
            }
            if (!TextUtils.isEmpty(e())) {
                jSONObject.put("ad_info", e());
            }
            jSONObject.put(PluginConstants.KEY_PLUGIN_VERSION, "7.4.2.1");
            jSONObject.put("is_plugin", z.st());
            jSONObject.put("os_api", Build.VERSION.SDK_INT);
            jSONObject.put("conn_type", e.ix(jf.getContext()));
        } catch (Exception e) {
            ax.st(e);
        }
        try {
            jSONObject.put("device_info", iy());
        } catch (Throwable unused) {
        }
        return jSONObject;
    }

    public String t() {
        return this.m;
    }

    public String v() {
        return this.dm;
    }

    public T dm(String str) {
        this.v = str;
        return f();
    }

    public T eb(String str) {
        this.ax = str;
        return f();
    }

    public T ix(String str) {
        this.t = str;
        return f();
    }

    public T k(String str) {
        this.l = str;
        return f();
    }

    public T l(String str) {
        this.ix = str;
        return f();
    }

    public T lg(String str) {
        this.ek = str;
        return f();
    }

    public T mi(String str) {
        this.m = str;
        return f();
    }

    public T re(String str) {
        this.dm = str;
        return f();
    }

    public T ix(int i) {
        this.lg = i;
        return f();
    }

    public T st(String str) {
        this.st = str;
        return f();
    }

    public T st(long j) {
        this.re = j;
        return f();
    }

    public T st(int i) {
        this.mi = i;
        return f();
    }
}
