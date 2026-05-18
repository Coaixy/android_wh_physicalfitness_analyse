package com.byazt.vl;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.byakv.z.TTEncryptUtils;
import com.byazt.hd.e;
import com.byazt.hv.f;
import com.byazt.hv.jf;
import com.byazt.hv.z;
import com.byazt.iv.dw;
import com.byazt.iv.q;
import com.byazt.iv.qj;
import com.byazt.iv.tp;
import com.byazt.iv.uh;
import com.byazt.nt.PluginConstants;
import com.hihonor.adsdk.base.g.j.e.a;
import com.hihonor.adsdk.base.mediation.adn.AdnConfig;
import com.umeng.analytics.pro.bm;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import java.util.zip.GZIPOutputStream;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 445, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st implements com.byazt.ul.dm {
    public static final st st = new st();
    public long ix;
    public String k;
    public int l;

    private st() {
    }

    public static int sl() {
        int rawOffset = TimeZone.getDefault().getRawOffset() / 3600000;
        if (rawOffset < -12) {
            rawOffset = -12;
        }
        if (rawOffset > 12) {
            return 12;
        }
        return rawOffset;
    }

    public static String v() {
        StringBuilder sb = new StringBuilder();
        try {
            if (qj.e()) {
                sb.append("MIUI-");
            } else if (qj.g()) {
                sb.append("FLYME-");
            } else {
                String jf = qj.jf();
                if (qj.st(jf)) {
                    sb.append("EMUI-");
                }
                if (!TextUtils.isEmpty(jf)) {
                    sb.append(jf);
                    sb.append("-");
                }
            }
            sb.append(Build.VERSION.INCREMENTAL);
        } catch (Throwable unused) {
        }
        return sb.toString();
    }

    @Override // com.byazt.ul.dm
    public boolean dm() {
        return z.st();
    }

    @Override // com.byazt.ul.dm
    public com.byazt.pc.re eb() {
        return new sl(com.byazt.xn.eb.st().ix().ix());
    }

    @Override // com.byazt.ul.dm
    public byte[] ix(JSONObject jSONObject, int i) {
        byte[] ix = ix(jSONObject);
        com.byazt.ze.st ix2 = dw.ix();
        if (ix == null || ix2 == null || !ix2.getArmorLoadStatus() || i <= 3) {
            return null;
        }
        byte[] encrypt = ix2.encrypt(ix);
        if (encrypt != null) {
            return encrypt;
        }
        ax.st().st(3, -1L, "stats");
        return encrypt;
    }

    @Override // com.byazt.ul.dm
    public int k() {
        int y = jf.ix().y();
        if (y < 0 || y == Integer.MAX_VALUE) {
            return 10;
        }
        return y;
    }

    @Override // com.byazt.ul.dm
    public long l() {
        long wy = jf.ix().wy();
        if (wy < 0 || wy == 2147483647L) {
            return 5000L;
        }
        return wy;
    }

    @Override // com.byazt.ul.dm
    public JSONObject lg() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("device_id", f.l());
            return jSONObject;
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // com.byazt.ul.dm
    public int m() {
        return jf.ix().mj() ? 4 : 3;
    }

    @Override // com.byazt.ul.dm
    public String mi() {
        return uh.v("/api/ad/union/sdk/stats/batch/");
    }

    @Override // com.byazt.ul.dm
    public String re() {
        return uh.c();
    }

    public String st(Context context) {
        try {
            return com.byazt.iv.sl.l(context) ? "tv" : com.byazt.iv.sl.ix(context) ? "android_pad" : "android";
        } catch (Throwable unused) {
            return "android";
        }
    }

    private byte[] ix(JSONObject jSONObject) {
        GZIPOutputStream gZIPOutputStream;
        GZIPOutputStream gZIPOutputStream2 = null;
        if (jSONObject == null) {
            return null;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(8192);
        try {
            try {
                try {
                    gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
                } catch (Exception e) {
                    e = e;
                }
            } catch (Throwable th) {
                th = th;
            }
        } catch (IOException e2) {
            com.byazt.hd.ax.st(e2);
        }
        try {
            gZIPOutputStream.write(jSONObject.toString().getBytes());
            gZIPOutputStream.close();
        } catch (Exception e3) {
            e = e3;
            gZIPOutputStream2 = gZIPOutputStream;
            com.byazt.hd.ax.st(e);
            if (gZIPOutputStream2 != null) {
                gZIPOutputStream2.close();
            }
            return byteArrayOutputStream.toByteArray();
        } catch (Throwable th2) {
            th = th2;
            gZIPOutputStream2 = gZIPOutputStream;
            if (gZIPOutputStream2 != null) {
                try {
                    gZIPOutputStream2.close();
                } catch (IOException e4) {
                    com.byazt.hd.ax.st(e4);
                }
            }
            throw th;
        }
        return byteArrayOutputStream.toByteArray();
    }

    @SuppressLint({"HardwareIds"})
    private JSONObject st(List<com.byazt.ul.ix> list, boolean z, boolean z2) {
        JSONObject jSONObject = new JSONObject();
        Context context = jf.getContext();
        if (z) {
            try {
                jSONObject.put("sdk_version", z.eb);
                jSONObject.put("display_name", com.byazt.pv.st.re());
                jSONObject.put("app_version", com.byazt.pv.st.eb());
                jSONObject.put("package", uh.m());
                jSONObject.put("region", Locale.getDefault().getCountry());
                jSONObject.put("tz_name", Calendar.getInstance().getTimeZone().getID());
                jSONObject.put("tz_offset", Calendar.getInstance().getTimeZone().getOffset(System.currentTimeMillis()) / 1000);
                ArrayList<String> st2 = com.byazt.hd.l.st(context, "MD5");
                if (st2 != null && !st2.isEmpty()) {
                    jSONObject.put("sig_hash", st2.get(0));
                }
                jSONObject.put("version_code", uh.v());
            } catch (Throwable th) {
                com.byazt.hd.ax.k("log_net", th.getMessage());
            }
        }
        jSONObject.put("ua", com.byazt.iv.v.t());
        com.byazt.hmk.ix.l(context, jSONObject);
        jSONObject.put("openudid", com.byazt.iv.v.st());
        jSONObject.put(a.hnadsw, com.byazt.iv.v.l(false));
        jSONObject.put("ad_sdk_version", z.eb);
        jSONObject.put(PluginConstants.KEY_PLUGIN_VERSION, "7.4.2.1");
        jSONObject.put("is_plugin", z.st());
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("client_ipv4", q.st((String) null));
        jSONObject2.put("client_ipv6", com.byazt.iv.v.ek());
        jSONObject.put("custom", jSONObject2);
        jSONObject.put("sim_op", f.v());
        jSONObject.put("root", z2 ? 1 : 0);
        jSONObject.put(bm.M, com.byazt.iv.v.q());
        jSONObject.put(bm.Q, e.mi(context));
        jSONObject.put("os", "Android");
        jSONObject.put("os_version", Build.VERSION.RELEASE);
        jSONObject.put("os_api", Build.VERSION.SDK_INT);
        if (TextUtils.isEmpty(this.k)) {
            this.k = st(context);
        }
        jSONObject.put(bm.ai, this.k);
        jSONObject.put("device_model", com.byazt.iv.v.ix());
        jSONObject.put(bm.F, Build.BRAND);
        jSONObject.put(bm.H, Build.MANUFACTURER);
        jSONObject.put("language", Locale.getDefault().getLanguage());
        jSONObject.put("resolution", tp.eb(context) + "x" + tp.k(context));
        jSONObject.put("display_density", st(tp.dm(context)));
        jSONObject.put("density_dpi", tp.dm(context));
        jSONObject.put("device_id", f.l());
        int l = com.byazt.bw.st.l(list, com.byazt.go.st.k(AdnConfig.a.hnadsb));
        if (l != 0) {
            jSONObject.put("aid", String.valueOf(l));
        } else {
            jSONObject.put("aid", "1371");
        }
        jSONObject.put("rom", com.byazt.iv.v.g());
        jSONObject.put("cpu_abi", Build.CPU_ABI);
        jSONObject.put("build_serial", com.byazt.iv.v.v());
        jSONObject.put("ut", this.l);
        jSONObject.put("uid", this.ix);
        jSONObject.put("locale_language", com.byazt.iv.v.l());
        jSONObject.put("screen_bright", Math.ceil(com.byazt.iv.sl.mi() * 10.0f) / 10.0d);
        jSONObject.put("is_screen_off", !com.byazt.iv.sl.st() ? 1 : 0);
        if (context != null) {
            jSONObject.put("download_channel", com.byazt.pv.st.st(context));
        }
        if (com.byazt.hv.qj.l() > 0) {
            jSONObject.put("screenshot_time", String.valueOf(com.byazt.hv.qj.l()));
        }
        jSONObject.put("mnc", com.byazt.iv.v.eb());
        jSONObject.put("mcc", com.byazt.iv.v.k());
        jSONObject.put("pan_code_serial", "1000");
        return jSONObject;
    }

    @Override // com.byazt.ul.dm
    public String ix() {
        return uh.dw();
    }

    @Override // com.byazt.ul.dm
    public JSONObject st(List<com.byazt.ul.ix> list, boolean z) {
        if (list != null && !list.isEmpty()) {
            JSONObject jSONObject = new JSONObject();
            boolean z2 = false;
            try {
                st(list.get(0));
                JSONArray jSONArray = new JSONArray();
                Iterator<com.byazt.ul.ix> it = list.iterator();
                while (it.hasNext()) {
                    JSONObject mi = it.next().mi();
                    if (TextUtils.equals("pangle_live_sdk_monitor", mi.optString("event"))) {
                        if (!z2) {
                            z2 = true;
                        }
                        mi.putOpt("nt", Integer.valueOf(e.l(jf.getContext())));
                    }
                    jSONArray.put(mi);
                }
                jSONObject.put("header", st(list, z2, z));
                jSONObject.put("event_v3", jSONArray);
                jSONObject.put("magic_tag", "ss_app_log");
                jSONObject.put("_gen_time", System.currentTimeMillis());
                return jSONObject;
            } catch (JSONException e) {
                com.byazt.hd.ax.l(e.getMessage());
            }
        }
        return null;
    }

    @Override // com.byazt.ul.dm
    public byte[] st(JSONObject jSONObject, int i) {
        byte[] ix = ix(jSONObject);
        if (ix == null) {
            return null;
        }
        com.byazt.ze.st ix2 = dw.ix();
        if (i > 3 && ix2 != null) {
            byte[] encrypt = ix2.encrypt(ix);
            if (encrypt != null) {
                return encrypt;
            }
            ax.st().st(3, -1L, "applog");
            return encrypt;
        }
        return TTEncryptUtils.st(ix, ix.length);
    }

    @Override // com.byazt.ul.dm
    public boolean st() {
        return com.byazt.hv.dm.iy().oj();
    }

    @Override // com.byazt.ul.dm
    public JSONObject st(JSONObject jSONObject) {
        return com.byazt.hd.st.st(jSONObject);
    }

    private void st(com.byazt.ul.ix ixVar) {
        String optString;
        if (ixVar == null) {
            return;
        }
        JSONObject mi = ixVar.mi();
        JSONObject optJSONObject = mi.optJSONObject("params");
        if (optJSONObject != null) {
            optString = optJSONObject.optString("log_extra", "");
        } else {
            optString = mi.optString("log_extra", "");
        }
        long eb = uh.eb(optString);
        int re = uh.re(optString);
        if (eb == 0) {
            eb = this.ix;
        }
        this.ix = eb;
        if (re == 0) {
            re = this.l;
        }
        this.l = re;
    }

    public static String st(int i) {
        if (i == 120) {
            return "ldpi";
        }
        if (i == 160) {
            return "mdpi";
        }
        if (i == 240) {
            return "hdpi";
        }
        if (i == 320) {
            return "xhdpi";
        }
        if (i == 480) {
            return "xxhdpi";
        }
        if (i != 640) {
            return "mdpi";
        }
        return "xxxhdpi";
    }
}
