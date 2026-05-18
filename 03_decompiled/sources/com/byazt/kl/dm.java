package com.byazt.kl;

import android.annotation.SuppressLint;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.text.TextUtils;
import com.byazt.hd.ax;
import com.byazt.hd.e;
import com.byazt.hv.jf;
import com.byazt.hv.q;
import com.byazt.hv.z;
import com.byazt.iv.c;
import com.byazt.iv.gu;
import com.byazt.iv.uh;
import com.byazt.iv.vr;
import com.byazt.nt.PluginConstants;
import com.hihonor.adsdk.base.g.j.e.a;
import com.tencent.smtt.sdk.TbsListener;
import java.io.IOException;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicLong;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

@com.byazt.od.st(st = {0, 1, 1300, TbsListener.ErrorCode.INCR_UPDATE_EXCEPTION})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class dm extends com.byazt.id.lg {

    @SuppressLint({"StaticFieldLeak"})
    public static volatile dm k;
    public final Context ix;
    public volatile Runnable mi;
    public final eb st;
    public static final AtomicLong l = new AtomicLong(0);
    public static boolean eb = true;
    public static volatile boolean re = false;

    @com.byazt.od.st(st = {0, 1, 1300, 109})
    public class st extends BroadcastReceiver {
        private st() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent == null) {
                return;
            }
            ax.st("SdkSettingsHelper", "onReceive: ");
            int intExtra = intent.getIntExtra("b_msg_id", -1);
            if (intExtra == 1) {
                long longExtra = intent.getLongExtra("b_msg_time", -1L);
                if (longExtra > 0) {
                    dm.l.set(longExtra);
                    return;
                }
                return;
            }
            if (intExtra == 2) {
                try {
                    if (dm.this.st != null) {
                        dm.this.st.st();
                    }
                } catch (Throwable unused) {
                }
            }
        }
    }

    private dm(eb ebVar) {
        super("SdkSettingsHelper");
        this.st = ebVar == null ? jf.ix() : ebVar;
        Context context = jf.getContext();
        this.ix = context;
        if (com.byazt.zq.ix.l()) {
            try {
                context.registerReceiver(new st(), new IntentFilter("com.bytedance.openadsdk.settingReceiver"), uh.qj(), com.byazt.hd.lg.st());
            } catch (Throwable unused) {
            }
        }
    }

    private boolean dm() {
        return TextUtils.isEmpty(com.byazt.hv.dm.iy().i());
    }

    public static boolean k() {
        return re;
    }

    private static JSONObject lg() {
        JSONObject optJSONObject;
        JSONObject ut = com.byazt.hv.dm.iy().ut();
        if (ut == null) {
            return new JSONObject();
        }
        Iterator<String> keys = ut.keys();
        while (keys.hasNext()) {
            String next = keys.next();
            if (!TextUtils.isEmpty(next) && (optJSONObject = ut.optJSONObject(next)) != null) {
                try {
                    optJSONObject.put("plugin_update_network", com.byazt.hv.dm.iy().dw().st(next));
                } catch (JSONException e) {
                    ax.st(e);
                }
            }
        }
        return ut;
    }

    public JSONObject eb() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(IjkMediaPlayer.OnNativeInvokeListener.ARG_IP, com.byazt.iv.v.ax());
            jSONObject.put("ipv6", com.byazt.iv.v.ek());
            jSONObject.put(a.hnadsw, com.byazt.iv.v.l(false));
            jSONObject.put("oaid_source", c.st());
            jSONObject.put("model", com.byazt.iv.v.ix());
            jSONObject.put("conn_type", e.ix(this.ix));
            jSONObject.put("os", 1);
            jSONObject.put("oversea_version_type", 0);
            jSONObject.put("os_api", Build.VERSION.SDK_INT);
            jSONObject.put("os_version", String.valueOf(Build.VERSION.RELEASE));
            jSONObject.put("sdk_version", z.eb);
            jSONObject.put(PluginConstants.KEY_PLUGIN_VERSION, "7.4.2.1");
            jSONObject.put("is_plugin", z.st());
            jSONObject.put("is_boost", true);
            jSONObject.put("sdk_boost_type", com.byazt.kb.st.k());
            jSONObject.put("download_sdk_version", com.byazt.ln.lg.k());
            jSONObject.put("package_name", uh.m());
            jSONObject.put("position", uh.k() ? 1 : 2);
            jSONObject.put("app_version", uh.sl());
            jSONObject.put("app_code", uh.v());
            String str = Build.MANUFACTURER;
            jSONObject.put("vendor", str);
            jSONObject.put("app_id", com.byazt.hv.dm.iy().i());
            long currentTimeMillis = System.currentTimeMillis() / 1000;
            jSONObject.put("ts", currentTimeMillis);
            jSONObject.put("req_sign", com.byazt.hd.re.ix(com.byazt.hv.dm.iy().i() != null ? com.byazt.hv.dm.iy().i().concat(String.valueOf(currentTimeMillis)).concat(z.eb) : ""));
            ax.st("isApplicationForeground", "app_version:" + uh.sl() + "，vendor:" + str);
            jSONObject.put("locale_language", com.byazt.iv.v.l());
            jSONObject.put("channel", z.dm);
            jSONObject.put("applog_did", com.byazt.iv.v.iy());
            jSONObject.put("can_use_sensor", com.byazt.hv.dm.iy().re());
            com.byazt.hmk.ix.st(this.ix, jSONObject);
            com.byazt.hmk.ix.ix(this.ix, jSONObject);
            jSONObject.put("system_app", z.l());
            if (z.st()) {
                jSONObject.put("plugins", lg());
            }
            jSONObject.put("imei", com.byazt.iv.v.dm());
            jSONObject.put("source", 1);
            jSONObject.put("device_abi", com.byazt.tg.ix.st());
            String s = com.byazt.hv.dm.iy().s();
            if (!TextUtils.isEmpty(s)) {
                jSONObject.put("rit_list", s);
            }
            long an = jf.ix().an();
            if (an > 0) {
                jSONObject.put("data_time", an);
            }
            Object ja = jf.ix().ja();
            if (ja != null) {
                jSONObject.put("digest", ja);
            }
            try {
                jSONObject.put("device_score", Double.parseDouble(com.byazt.ad.st.st().st("DeviceRate", "bytebench_value")));
            } catch (NumberFormatException unused) {
                jSONObject.put("device_score", -1);
            }
            jSONObject.put("csj_type", com.byazt.hv.dm.iy().uh() ? 1 : 0);
        } catch (Throwable unused2) {
        }
        return jSONObject;
    }

    public void l() {
        st(false);
    }

    @Override // java.lang.Runnable
    public void run() {
        if (!e.st(this.ix)) {
            try {
                this.st.st();
                return;
            } catch (Throwable unused) {
                return;
            }
        }
        if (dm()) {
            return;
        }
        if (!lg.st() || q.st) {
            JSONObject eb2 = eb();
            gu guVar = new gu(com.byazt.xn.eb.st().ix().re());
            guVar.st(com.byazt.rr.l.st(guVar, uh.m("/api/ad/union/sdk/settings/")));
            guVar.ix("User-Agent", com.byazt.iv.v.t());
            guVar.ix(eb2, "settings");
            com.byazt.rr.l.st(eb2, 1);
            guVar.st(new com.byazt.ng.st() { // from class: com.byazt.kl.dm.2
                @Override // com.byazt.ng.st
                public void st(com.byazt.rf.k kVar, com.byazt.kf.ix ixVar) {
                    if (ixVar == null || !ixVar.lg()) {
                        try {
                            dm.this.st.st();
                            jf.ix().gi();
                        } catch (Throwable unused2) {
                        }
                        q.ix();
                        return;
                    }
                    try {
                        try {
                            final JSONObject jSONObject = (JSONObject) com.byazt.eb.re.st(ixVar, "settings", false).second;
                            if (jSONObject == null) {
                                return;
                            }
                            try {
                                if (!dm.this.st(jSONObject)) {
                                    ax.ix("SdkSettingsHelper", "can not update settings");
                                    return;
                                }
                            } catch (Throwable unused3) {
                            }
                            dm.this.st.st(jSONObject);
                            if (m.l() || m.re() || m.k()) {
                                com.byazt.tg.l.st();
                            }
                            if (z.mi) {
                                dm.this.st.ix(jSONObject);
                            }
                            new com.byazt.kb.ix(64).st(5).st(new Runnable() { // from class: com.byazt.kl.dm.2.1
                                @Override // java.lang.Runnable
                                public void run() {
                                    JSONArray optJSONArray;
                                    JSONArray optJSONArray2 = jSONObject.optJSONArray("plugins");
                                    if (optJSONArray2 != null) {
                                        com.byazt.zng.l.st().st(optJSONArray2);
                                    }
                                    JSONObject optJSONObject = jSONObject.optJSONObject("app_common_config");
                                    if (optJSONObject == null || (optJSONArray = optJSONObject.optJSONArray("plugins")) == null) {
                                        return;
                                    }
                                    com.byazt.zng.l.st().st(optJSONArray);
                                }
                            });
                            try {
                                dm.this.st.l(jSONObject);
                                q.st();
                                if (!dm.re) {
                                    boolean unused4 = dm.re = true;
                                }
                                com.byazt.hv.dm.iy().dw().eb();
                                com.byazt.oz.st.ix();
                            } catch (Throwable th) {
                                com.byazt.vl.ax.st().st("setting_saveData_failed", dm.this.st(th), th);
                            }
                            com.byazt.vl.ax.st().ix();
                            if (com.byazt.zq.ix.l()) {
                                dm.ix();
                            }
                            com.byazt.rr.l.ix(jSONObject, 1);
                        } catch (Throwable th2) {
                            com.byazt.vl.ax.st().st("setting_decrypt", th2);
                        }
                    } catch (Throwable th3) {
                        com.byazt.vl.ax.st().st("setting_parse", th3);
                    }
                }

                @Override // com.byazt.ng.st
                public void st(com.byazt.rf.k kVar, IOException iOException) {
                    try {
                        Iterator<String> keys = com.byazt.hv.dm.iy().ut().keys();
                        while (keys.hasNext()) {
                            com.byazt.zng.l.st().st(keys.next(), 1007);
                        }
                    } catch (Throwable unused2) {
                    }
                    try {
                        dm.this.st.st();
                        jf.ix().gi();
                    } catch (Throwable unused3) {
                    }
                    q.ix();
                }
            });
        }
    }

    public static void ix() {
        if (jf.getContext() != null) {
            try {
                Intent intent = new Intent();
                intent.setPackage(uh.m());
                intent.setAction("com.bytedance.openadsdk.settingReceiver");
                intent.putExtra("b_msg_id", 2);
                jf.getContext().sendBroadcast(intent, uh.m() + ".openadsdk.permission.TT_PANGOLIN");
            } catch (Throwable unused) {
            }
        }
    }

    public static dm st(eb ebVar) {
        if (k == null) {
            synchronized (dm.class) {
                try {
                    if (k == null) {
                        k = new dm(ebVar);
                    }
                } finally {
                }
            }
        }
        return k;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ix(long j) {
        l.set(j);
        if (com.byazt.zq.ix.l()) {
            st(j);
        }
        com.byazt.id.mi.st(this, 10);
    }

    public static void st() {
        try {
            vr.st("tt_sdk_settings_other").clear();
            vr.st("tt_sdk_settings_other_bst").clear();
            vr.st("tt_sdk_settings_slot").clear();
            vr.st("tt_sdk_settings_slot_bst").clear();
            vr.st("tt_sdk_settings_slot_splash").clear();
            vr.st("tt_sdk_settings_slot_splash_bst").clear();
        } catch (Throwable unused) {
        }
    }

    public static void st(long j) {
        if (j > 0 && jf.getContext() != null) {
            try {
                Intent intent = new Intent();
                intent.setPackage(uh.m());
                intent.setAction("com.bytedance.openadsdk.settingReceiver");
                intent.putExtra("b_msg_id", 1);
                intent.putExtra("b_msg_time", j);
                jf.getContext().sendBroadcast(intent, uh.qj());
            } catch (Throwable unused) {
            }
        }
    }

    public void st(boolean z) {
        try {
            if (dm()) {
                return;
            }
            long currentTimeMillis = System.currentTimeMillis();
            if (!z) {
                if (currentTimeMillis - l.get() < 600000) {
                    return;
                }
                ix(currentTimeMillis);
            } else {
                if (this.mi != null) {
                    ax.ix("SdkSettingsHelper", "current task is not null !");
                    return;
                }
                long j = (l.get() + 60000) - currentTimeMillis;
                if (j > 0) {
                    this.mi = new Runnable() { // from class: com.byazt.kl.dm.1
                        @Override // java.lang.Runnable
                        public void run() {
                            dm.this.mi = null;
                            dm.this.ix(System.currentTimeMillis());
                        }
                    };
                    com.byazt.hd.lg.st().postDelayed(this.mi, j);
                } else {
                    this.mi = null;
                    ix(currentTimeMillis);
                }
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean st(JSONObject jSONObject) {
        try {
            JSONObject optJSONObject = jSONObject.optJSONObject("app_common_config");
            if (optJSONObject != null) {
                int optInt = optJSONObject.optInt("active_control", 1);
                lg.st(optInt);
                ax.st("SdkSettingsHelper", "sdk status: ".concat(String.valueOf(optInt)));
                return optInt == 1;
            }
        } catch (Throwable unused) {
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public JSONObject st(Throwable th) {
        JSONObject jSONObject = new JSONObject();
        if (th == null) {
            return jSONObject;
        }
        int i = 0;
        for (StackTraceElement stackTraceElement : th.getStackTrace()) {
            i++;
            if (stackTraceElement != null) {
                try {
                    jSONObject.putOpt(String.valueOf(i), stackTraceElement.toString());
                } catch (JSONException unused) {
                }
            }
        }
        return jSONObject;
    }
}
