package com.byazt.eb;

import android.content.SharedPreferences;
import android.text.TextUtils;
import com.byazt.hd.ax;
import com.byazt.hv.jf;
import com.byazt.nt.PluginConstants;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.hihonor.adsdk.base.c;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.tencent.smtt.sdk.TbsListener;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, TbsListener.ErrorCode.DOWNLOAD_REDIRECT_EMPTY, 44})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class k {
    public volatile String ab;
    public volatile String ax;
    public volatile JSONArray c;
    public volatile String dm;
    public volatile String dw;
    public volatile String eb;
    public volatile String f;
    public volatile String gi;
    public volatile String i;
    public volatile String ix;
    public volatile String iy;
    public volatile String jf;
    public volatile String k;
    public volatile String l;
    public volatile String lg;
    public volatile String m;
    public volatile String mi;
    public volatile String p;
    public volatile String qj;
    public volatile String re;
    public volatile String st;
    public volatile String t;
    public volatile String x;
    public volatile int sl = -1;
    public volatile int ek = -1;
    public volatile int e = -1;
    public volatile int q = -1;
    public volatile int g = -1;
    public volatile int z = -1;
    public volatile SharedPreferences v = com.byazt.nt.ix.ix(jf.getContext(), "sp_exec_getad_config", 0);

    @com.byazt.od.st(st = {0, 1, TbsListener.ErrorCode.DOWNLOAD_REDIRECT_EMPTY, MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_SAVED_HOST_TIME})
    public static class st {
        public static k st = new k();
    }

    public static k st() {
        return st.st;
    }

    private void x() {
        try {
            this.p = com.byazt.hv.re.st().eb();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(PluginConstants.KEY_PLUGIN_VERSION, 7421);
            jSONObject.put("log_version", this.p);
            ix("logsdk_version", jSONObject.toString());
        } catch (JSONException unused) {
        }
    }

    public String ax() {
        if (this.lg == null) {
            this.lg = l("dev09", (String) null);
        }
        return this.lg;
    }

    public String dm(String str) {
        if (this.jf == null) {
            this.jf = l("extra_data", str);
        }
        return this.jf;
    }

    public String e() {
        if (this.m == null) {
            this.m = l("dev11", (String) null);
        }
        return this.m;
    }

    public String eb() {
        if (this.ax == null) {
            this.ax = l("app_name", "");
        }
        return this.ax;
    }

    public String ek() {
        if (this.x == null) {
            this.x = l("dev10", (String) null);
        }
        return this.x;
    }

    public String f() {
        if (this.dw == null) {
            this.dw = l("dev13", (String) null);
        }
        return this.dw;
    }

    public int g() {
        return ix("sp_device_app_direction", -1);
    }

    public String i() {
        if (this.ab == null) {
            this.ab = l("spl_strategy", "");
        }
        return this.ab;
    }

    public SharedPreferences ix() {
        return this.v;
    }

    public JSONArray iy() {
        String l;
        if (this.c == null && (l = l("dev12", (String) null)) != null) {
            try {
                this.c = new JSONArray(l);
            } catch (JSONException e) {
                ax.st(e);
            }
        }
        return this.c;
    }

    public String jf() {
        if (this.qj == null) {
            this.qj = l("dev16", "");
        }
        return this.qj;
    }

    public String k() {
        if (this.t == null) {
            this.t = l("app_id", "");
        }
        return this.t;
    }

    public int l() {
        if (this.sl == -1) {
            this.sl = ix("live_ad_clk_cnt", 0);
        }
        return this.sl;
    }

    public void lg(String str) {
        if (str == null || !str.equals(this.i)) {
            this.i = str;
            ix("extra_internal_data", str);
        }
    }

    public String m(String str) {
        if (this.i == null) {
            this.i = l("extra_internal_data", str);
        }
        return this.i;
    }

    public boolean mi(int i) {
        return i == 3 || i == 4;
    }

    public void p() {
        try {
            SharedPreferences.Editor edit = ix().edit();
            edit.clear();
            edit.apply();
        } catch (Throwable unused) {
        }
    }

    public String q() {
        if (this.gi == null) {
            this.gi = l("dev15", (String) null);
        }
        return this.gi;
    }

    public String re(String str) {
        if (this.f == null) {
            this.f = l(c.y.hnadsa, str);
        }
        return this.f;
    }

    public String sl() {
        if (this.mi == null) {
            this.mi = l("dev17", (String) null);
        }
        return this.mi;
    }

    public String t() {
        if (this.dm == null) {
            this.dm = l("dev18", (String) null);
        }
        return this.dm;
    }

    public String v(String str) {
        if (this.st == null) {
            this.st = l("dev01", str);
        }
        return this.st;
    }

    public void ix(String str) {
        if (str == null || !str.equals(this.ax)) {
            this.ax = str;
            ix("app_name", str);
        }
    }

    public void mi(String str) {
        if (str == null || !str.equals(this.jf)) {
            this.jf = str;
            ix("extra_data", str);
        }
    }

    public void st(int i) {
        if (this.sl == i) {
            return;
        }
        this.sl = i;
        st("live_ad_clk_cnt", i);
    }

    @com.byazt.od.st(st = {0, 1, TbsListener.ErrorCode.DOWNLOAD_REDIRECT_EMPTY, MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_RENDER_ERROR})
    public static class ix {
        public Map<String, Object> st = new HashMap();

        public ix dm(String str) {
            if (str == null || str.equals(k.st().mi)) {
                return this;
            }
            k.st().mi = str;
            this.st.put("dev17", str);
            return this;
        }

        public ix eb(String str) {
            if (str == null || str.equals(k.st().m)) {
                return this;
            }
            k.st().m = str;
            this.st.put("dev11", str);
            return this;
        }

        public ix ix(String str) {
            if (str == null || str.equals(k.st().ix)) {
                return this;
            }
            k.st().ix = str;
            this.st.put("dev02", com.byazt.hd.st.ix(str));
            return this;
        }

        public ix k(String str) {
            if (str == null || str.equals(k.st().k)) {
                return this;
            }
            k.st().k = str;
            this.st.put("dev05", str);
            return this;
        }

        public ix l(String str) {
            if (str == null || str.equals(k.st().l)) {
                return this;
            }
            k.st().l = str;
            this.st.put("dev04", str);
            return this;
        }

        public ix lg(String str) {
            if (str == null || str.equals(k.st().dm)) {
                return this;
            }
            k.st().dm = str;
            this.st.put("dev18", str);
            return this;
        }

        public ix m(String str) {
            if (str == null || str.equals(k.st().lg)) {
                return this;
            }
            k.st().lg = str;
            this.st.put("dev09", str);
            return this;
        }

        public ix mi(String str) {
            if (str == null || str.equals(k.st().re)) {
                return this;
            }
            k.st().re = str;
            this.st.put("dev08", str);
            return this;
        }

        public ix re(String str) {
            if (str == null || str.equals(k.st().eb)) {
                return this;
            }
            k.st().eb = str;
            this.st.put("dev07", str);
            return this;
        }

        public ix st(String str) {
            if (str == null || str.equals(k.st().st)) {
                return this;
            }
            k.st().st = str;
            this.st.put("dev01", str);
            return this;
        }

        public void st() {
            try {
                if (l.st().ix()) {
                    for (Map.Entry<String, Object> entry : this.st.entrySet()) {
                        String key = entry.getKey();
                        Object value = entry.getValue();
                        if (value instanceof Boolean) {
                            com.byazt.xz.ix.st("sp_exec_getad_config", key, (Boolean) value);
                        } else if (value instanceof Long) {
                            com.byazt.xz.ix.st("sp_exec_getad_config", key, (Long) value);
                        } else if (value instanceof Float) {
                            com.byazt.xz.ix.st("sp_exec_getad_config", key, (Float) value);
                        } else if (value instanceof Integer) {
                            com.byazt.xz.ix.st("sp_exec_getad_config", key, (Integer) value);
                        } else if (value instanceof String) {
                            com.byazt.xz.ix.st("sp_exec_getad_config", key, (String) value);
                        }
                    }
                    return;
                }
                SharedPreferences.Editor edit = k.st().ix().edit();
                for (Map.Entry<String, Object> entry2 : this.st.entrySet()) {
                    String key2 = entry2.getKey();
                    Object value2 = entry2.getValue();
                    if (value2 instanceof Boolean) {
                        edit.putBoolean(key2, ((Boolean) value2).booleanValue());
                    } else if (value2 instanceof Long) {
                        edit.putLong(key2, ((Long) value2).longValue());
                    } else if (value2 instanceof Float) {
                        edit.putFloat(key2, ((Float) value2).floatValue());
                    } else if (value2 instanceof Integer) {
                        edit.putInt(key2, ((Integer) value2).intValue());
                    } else if (value2 instanceof String) {
                        edit.putString(key2, (String) value2);
                    }
                }
                edit.apply();
            } catch (Exception e) {
                ax.st(e);
            }
        }
    }

    public void ax(String str) {
        if (str == null || str.equals(this.gi)) {
            return;
        }
        this.gi = str;
        k("dev15", str);
    }

    public String dm() {
        if (this.l == null) {
            this.l = l("dev04", (String) null);
        }
        return this.l;
    }

    public void e(String str) {
        if (str == null || !str.equals(this.ab)) {
            this.ab = str;
            ix("spl_strategy", this.ab);
        }
    }

    public void eb(String str) {
        if (str == null || !str.equals(this.f)) {
            this.f = str;
            ix(c.y.hnadsa, str);
        }
    }

    public void ek(String str) {
        if (str == null || !str.equals(this.qj)) {
            this.qj = str;
            ix("dev16", str);
        }
    }

    public void k(String str) {
        this.iy = str;
        ix("dev03", str);
    }

    public String l(String str) {
        if (this.iy == null) {
            this.iy = l("dev03", str);
        }
        return this.iy;
    }

    public String lg() {
        if (this.k == null) {
            this.k = l("dev05", (String) null);
        }
        return this.k;
    }

    public String m() {
        if (this.eb == null) {
            this.eb = l("dev07", (String) null);
        }
        return this.eb;
    }

    public int re() {
        if (this.q == -1) {
            this.q = ix("age_group", Integer.MIN_VALUE);
        }
        return this.q;
    }

    public void sl(String str) {
        if (str == null || str.equals(this.x)) {
            return;
        }
        this.x = str;
        ix("dev10", str);
    }

    public void t(String str) {
        if (str == null || str.equals(this.dw)) {
            return;
        }
        this.dw = str;
        k("dev13", str);
    }

    public String v() {
        if (this.re == null) {
            this.re = l("dev08", (String) null);
        }
        return this.re;
    }

    public void ix(boolean z) {
        this.ek = z ? 1 : 2;
        st("is_paid", this.ek);
    }

    public String mi() {
        if (this.ix == null) {
            this.ix = com.byazt.hd.st.l(l("dev02", (String) null));
        }
        return this.ix;
    }

    public void st(String str) {
        if (str == null || !str.equals(this.t)) {
            this.t = str;
            ix("app_id", str);
        }
    }

    public int k(int i) {
        if (this.g == -1) {
            this.g = ix("sdk_theme_status", i);
        }
        return this.g;
    }

    public void dm(int i) {
        if (this.z == i) {
            return;
        }
        this.z = i;
        st("dev_level", i);
    }

    public String eb(int i) {
        if (TextUtils.isEmpty(this.p)) {
            try {
                String l = l("logsdk_version", "");
                if (!TextUtils.isEmpty(l)) {
                    JSONObject jSONObject = new JSONObject(l);
                    int optInt = jSONObject.optInt(PluginConstants.KEY_PLUGIN_VERSION);
                    this.p = jSONObject.optString("log_version");
                    if (optInt != 7421 || TextUtils.isEmpty(this.p)) {
                        x();
                    }
                } else {
                    x();
                }
            } catch (Exception unused) {
            }
        }
        return this.p;
    }

    public void ix(int i) {
        if (i == this.q) {
            return;
        }
        this.q = i;
        st("age_group", i);
    }

    public void l(int i) {
        if (i == this.g) {
            return;
        }
        this.g = i;
        st("sdk_theme_status", i);
    }

    public void re(int i) {
        st("sp_device_app_direction", i);
    }

    public boolean st(boolean z) {
        if (this.ek == -1) {
            this.ek = ix("is_paid", z ? 1 : 2);
        }
        return this.ek == 1;
    }

    public void k(boolean z) {
        int i = z ? 1 : 2;
        if (this.e != i) {
            this.e = i;
            st("is_use_mediation", i);
        }
    }

    public boolean ix(String str, boolean z) {
        try {
            if (l.st().ix()) {
                return com.byazt.xz.ix.st("sp_exec_getad_config", str, z);
            }
            return ix().getBoolean(str, z);
        } catch (Throwable unused) {
            return z;
        }
    }

    public boolean l(boolean z) {
        if (this.e == -1) {
            this.e = ix("is_use_mediation", z ? 1 : 2);
        }
        return this.e == 1;
    }

    public String st(String str, String str2) {
        return l("code_group_rit_".concat(String.valueOf(str)), str2);
    }

    public String k(String str, long j) {
        String l;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            l = l(str, "");
        } catch (Exception unused) {
        }
        if (TextUtils.isEmpty(l)) {
            return null;
        }
        JSONObject jSONObject = new JSONObject(l);
        if (System.currentTimeMillis() - jSONObject.getLong(CrashHianalyticsData.TIME) <= j) {
            return jSONObject.getString("value");
        }
        return null;
    }

    public void st(JSONArray jSONArray) {
        if (jSONArray == null) {
            return;
        }
        if (jSONArray.toString().equals(this.c == null ? null : this.c.toString())) {
            return;
        }
        this.c = jSONArray;
        ix("dev12", jSONArray.toString());
    }

    public long ix(String str, long j) {
        try {
            if (l.st().ix()) {
                return com.byazt.xz.ix.st("sp_exec_getad_config", str, j);
            }
            return ix().getLong(str, j);
        } catch (Throwable unused) {
            return j;
        }
    }

    public String l(String str, String str2) {
        try {
            if (l.st().ix()) {
                return com.byazt.xz.ix.ix("sp_exec_getad_config", str, str2);
            }
            return ix().getString(str, str2);
        } catch (Throwable unused) {
            return str2;
        }
    }

    public int ix(String str, int i) {
        try {
            if (l.st().ix()) {
                return com.byazt.xz.ix.st("sp_exec_getad_config", str, i);
            }
            return ix().getInt(str, i);
        } catch (Throwable unused) {
            return i;
        }
    }

    public String l(String str, long j) {
        String l;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            l = l(str, "");
        } catch (Exception unused) {
        }
        if (TextUtils.isEmpty(l)) {
            return null;
        }
        JSONObject jSONObject = new JSONObject(l);
        if (System.currentTimeMillis() - jSONObject.getLong(CrashHianalyticsData.TIME) <= j) {
            return jSONObject.getString("value");
        }
        return null;
    }

    public void st(String str, boolean z) {
        try {
            if (l.st().ix()) {
                com.byazt.xz.ix.st("sp_exec_getad_config", str, Boolean.valueOf(z));
                return;
            }
            SharedPreferences.Editor edit = ix().edit();
            edit.putBoolean(str, z);
            edit.apply();
        } catch (Throwable unused) {
        }
    }

    public void ix(String str, String str2) {
        try {
            if (l.st().ix()) {
                com.byazt.xz.ix.st("sp_exec_getad_config", str, str2);
                return;
            }
            SharedPreferences.Editor edit = ix().edit();
            edit.putString(str, str2);
            edit.apply();
        } catch (Throwable unused) {
        }
    }

    public void k(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("value", str2);
            jSONObject.put(CrashHianalyticsData.TIME, System.currentTimeMillis());
            jSONObject.put("p_version", 7421);
            ix(str, jSONObject.toString());
        } catch (JSONException e) {
            ax.st(e);
        }
    }

    public void st(String str, long j) {
        try {
            if (l.st().ix()) {
                com.byazt.xz.ix.st("sp_exec_getad_config", str, Long.valueOf(j));
                return;
            }
            SharedPreferences.Editor edit = ix().edit();
            edit.putLong(str, j);
            edit.apply();
        } catch (Throwable unused) {
        }
    }

    public void st(String str, int i) {
        try {
            if (l.st().ix()) {
                com.byazt.xz.ix.st("sp_exec_getad_config", str, Integer.valueOf(i));
                return;
            }
            SharedPreferences.Editor edit = ix().edit();
            edit.putInt(str, i);
            edit.apply();
        } catch (Throwable unused) {
        }
    }
}
