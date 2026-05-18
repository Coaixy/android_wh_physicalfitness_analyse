package com.byazt.gk;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.alipay.sdk.cons.b;
import com.tencent.smtt.sdk.TbsListener;
import java.util.ArrayList;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 1488, TbsListener.ErrorCode.INCR_UPDATE_EXCEPTION})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class dm {
    public final SharedPreferences eb;
    public final com.byazt.un.dm ix;
    public final SharedPreferences k;
    public final SharedPreferences l;
    public volatile JSONObject mi;
    public volatile JSONObject re;
    public final Context st;

    public dm(Context context, com.byazt.un.dm dmVar) {
        this.st = context;
        this.ix = dmVar;
        this.eb = com.byazt.nt.ix.ix(context, "embed_applog_stats", 0);
        this.l = com.byazt.nt.ix.ix(context, "embed_header_custom", 0);
        this.k = com.byazt.nt.ix.ix(context, "embed_last_sp_session", 0);
    }

    public int ab() {
        return this.ix.ek();
    }

    public String ax() {
        return this.ix.mi();
    }

    public String by() {
        return this.ix.jf();
    }

    public long c() {
        return this.eb.getLong("batch_event_interval", 30000L);
    }

    public long dm() {
        return this.eb.getLong("app_log_last_config_time", 0L);
    }

    public String dw() {
        return null;
    }

    public String e() {
        return this.l.getString("ab_sdk_version", "");
    }

    public SharedPreferences eb() {
        return this.eb;
    }

    public String ek() {
        return this.l.getString("header_custom_info", null);
    }

    public boolean f() {
        if (this.ix.lg() == 0) {
            String st = com.byazt.oeb.t.st(this.st);
            if (TextUtils.isEmpty(st)) {
                this.ix.st(0);
            } else {
                this.ix.st(st.contains(":") ? 2 : 1);
            }
        }
        return this.ix.lg() == 1;
    }

    public String g() {
        return !TextUtils.isEmpty(this.ix.g()) ? this.ix.g() : this.l.getString("ab_version", null);
    }

    public String gi() {
        return this.ix.st();
    }

    public boolean gu() {
        return this.ix.gi();
    }

    public boolean i() {
        return this.eb.getBoolean("bav_ab_config", false);
    }

    public String ix() {
        return this.ix.dm();
    }

    public String iy() {
        return this.l.getString("user_unique_id", null);
    }

    public String j() {
        return this.ix.i();
    }

    public JSONObject jf() {
        JSONObject jSONObject = this.re;
        if (jSONObject == null) {
            synchronized (this) {
                try {
                    if (i()) {
                        jSONObject = new JSONObject(this.l.getString("ab_configure", ""));
                    }
                } catch (JSONException unused) {
                }
                if (jSONObject == null) {
                    jSONObject = new JSONObject();
                }
                this.re = jSONObject;
            }
        }
        return jSONObject;
    }

    public CharSequence jz() {
        return this.ix.x();
    }

    public int k() {
        return this.k.getInt("session_order", 0);
    }

    public String l() {
        return this.k.getString("session_last_day", "");
    }

    public int lg() {
        return this.eb.getInt("bav_monitor_rate", 0);
    }

    public String m() {
        return this.ix.l();
    }

    public JSONObject mi() {
        return this.mi;
    }

    public int mp() {
        return this.ix.iy();
    }

    public com.byazt.un.dm oj() {
        return this.ix;
    }

    public boolean p() {
        return this.eb.getBoolean("bav_log_collect", false);
    }

    public long q() {
        return this.eb.getLong("abtest_fetch_interval", 0L);
    }

    @Nullable
    public String qj() {
        return this.eb.getString(b.b, null);
    }

    public boolean re() {
        return this.ix.ix();
    }

    public String rt() {
        return this.ix.z();
    }

    public String sl() {
        return this.ix.eb();
    }

    public boolean st(ArrayList<com.byazt.oyg.st> arrayList) {
        return true;
    }

    public String t() {
        return this.ix.re();
    }

    public String tp() {
        return this.ix.wy() == null ? "" : this.ix.wy();
    }

    public String uh() {
        return this.ix.ab() == null ? "" : this.ix.ab();
    }

    public String ut() {
        return this.ix.q();
    }

    public String v() {
        return this.ix.k();
    }

    public String vr() {
        return this.ix.ax();
    }

    public int wy() {
        return this.ix.e();
    }

    public long x() {
        return this.eb.getLong("session_interval", 30000L);
    }

    public String y() {
        return this.ix.t();
    }

    public String yq() {
        return this.ix.p();
    }

    public String z() {
        return this.ix.sl();
    }

    public boolean zw() {
        return this.ix.dw();
    }

    public static String st() {
        return "embed_applog_stats";
    }

    public void ix(JSONObject jSONObject) {
        this.l.edit().putString("header_custom_info", jSONObject != null ? jSONObject.toString() : "").apply();
    }

    public void l(JSONObject jSONObject) {
        com.byazt.oeb.m.st("setAbConfig, " + jSONObject.toString(), null);
        this.l.edit().putString("ab_configure", jSONObject.toString()).apply();
        this.re = null;
    }

    public void st(String str, int i) {
        this.k.edit().putString("session_last_day", str).putInt("session_order", i).apply();
    }

    public void st(JSONObject jSONObject) {
        if (com.byazt.oeb.m.ix) {
            com.byazt.oeb.m.st("setConfig, " + jSONObject.toString(), null);
        }
        this.mi = jSONObject;
        long currentTimeMillis = System.currentTimeMillis();
        SharedPreferences.Editor edit = this.eb.edit();
        long optInt = jSONObject.optInt("session_interval", 0);
        if (optInt > 0 && optInt <= 604800) {
            edit.putLong("session_interval", optInt * 1000);
        } else {
            edit.remove("session_interval");
        }
        long optInt2 = jSONObject.optInt("batch_event_interval", 0);
        if (optInt2 > 0 && optInt2 <= 604800) {
            edit.putLong("batch_event_interval", optInt2 * 1000);
        } else {
            edit.remove("batch_event_interval");
        }
        int optInt3 = jSONObject.optInt("send_launch_timely", 0);
        if (optInt3 > 0 && optInt3 <= 604800) {
            edit.putInt("send_launch_timely", optInt3);
        } else {
            edit.remove("send_launch_timely");
        }
        long optInt4 = jSONObject.optInt("abtest_fetch_interval", 0);
        if (optInt4 > 20 && optInt4 <= 604800) {
            edit.putLong("abtest_fetch_interval", optInt4 * 1000);
        } else {
            edit.remove("abtest_fetch_interval");
        }
        boolean optBoolean = jSONObject.optBoolean("bav_log_collect", true);
        if (optBoolean) {
            edit.putBoolean("bav_log_collect", true);
        } else {
            edit.remove("bav_log_collect");
        }
        com.byazt.oeb.m.st = optBoolean;
        if (jSONObject.optBoolean("bav_ab_config", false)) {
            edit.putBoolean("bav_ab_config", true);
        } else {
            edit.remove("bav_ab_config");
        }
        int optInt5 = jSONObject.optInt("bav_monitor_rate", 0);
        if (optInt5 > 0 && optInt5 <= 100) {
            edit.putInt("bav_monitor_rate", optInt5);
            com.byazt.oeb.mi.st(true);
        } else {
            edit.remove("bav_monitor_rate");
            com.byazt.oeb.mi.st(false);
        }
        edit.putLong("app_log_last_config_time", currentTimeMillis);
        edit.apply();
    }
}
