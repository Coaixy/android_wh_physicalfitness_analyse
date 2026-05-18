package com.byazt.iv;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.text.TextUtils;
import com.byazt.un.eb;
import com.hihonor.adsdk.base.g.j.e.a;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 111, 169})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class c {
    public static volatile String ix = "";
    public static volatile boolean k = false;
    public static volatile boolean l = false;
    public static volatile String st = "";

    public static String ix(com.byazt.hmk.k kVar) {
        JSONObject st2;
        if (kVar != null) {
            String type = kVar.getType();
            if (TextUtils.equals(type, "error")) {
                return "error";
            }
            if (TextUtils.equals(type, "timeout")) {
                return "timeout";
            }
            eb.st st3 = kVar.st();
            if (st3 != null && !TextUtils.isEmpty(st3.st) && (st2 = st(st3)) != null) {
                return st2.toString();
            }
        }
        return "error";
    }

    public static String l(com.byazt.hmk.k kVar) {
        if (kVar == null) {
            return null;
        }
        String type = kVar.getType();
        if (TextUtils.equals(type, "error")) {
            return "error";
        }
        if (TextUtils.equals(type, "timeout")) {
            return "timeout";
        }
        eb.st st2 = kVar.st();
        return (st2 == null || TextUtils.isEmpty(st2.st)) ? "error" : st2.st;
    }

    public static void st(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            l = true;
            st = str;
            com.byazt.br.l.ix(7, st == null ? "" : st);
            k = false;
            update(false);
        } catch (Throwable unused) {
        }
    }

    private static void update(boolean z) {
        if (TextUtils.isEmpty(st)) {
            return;
        }
        String ix2 = com.byazt.hd.st.ix(st);
        com.byazt.eb.k.st().k("app_log_oaid", st);
        com.byazt.eb.k.st().k("new_app_log_oaid", ix2);
        com.byazt.eb.k.st().st("is_use_dev_oaid", z);
    }

    public static void st(com.byazt.hmk.k kVar) {
        com.byazt.mw.st.st(kVar);
        com.byazt.qd.ix.st().st(kVar);
    }

    public static eb.st l(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return new eb.st(str, false, st(com.byazt.hv.jf.getContext()));
    }

    private static JSONObject st(eb.st stVar) {
        if (stVar == null) {
            return null;
        }
        String str = stVar.st;
        long j = stVar.l;
        boolean z = stVar.ix;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt(a.hnadsw, str);
            jSONObject.putOpt("isTrackLimited", Boolean.valueOf(z));
            jSONObject.putOpt("hWIdVersionCode", Long.valueOf(j));
            return jSONObject;
        } catch (Exception unused) {
            return null;
        }
    }

    public static String ix(String str) {
        if (TextUtils.isEmpty(str)) {
            return "error";
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt(a.hnadsw, str);
            jSONObject.putOpt("isTrackLimited", Boolean.FALSE);
            jSONObject.putOpt("hWIdVersionCode", Integer.valueOf(st(com.byazt.hv.jf.getContext())));
            return jSONObject.toString();
        } catch (Exception unused) {
            return "error";
        }
    }

    private static void ix() {
        k = com.byazt.eb.k.st().ix("is_use_dev_oaid", false);
    }

    private static int st(Context context) {
        String str = "com.huawei.hwid.tv";
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager.getPackageInfo("com.huawei.hwid", 0) != null) {
                str = "com.huawei.hwid";
            } else if (packageManager.getPackageInfo("com.huawei.hwid.tv", 0) == null) {
                str = "com.huawei.hms";
            }
            PackageInfo packageInfo = packageManager.getPackageInfo(str, 0);
            if (packageInfo != null) {
                return packageInfo.versionCode;
            }
            return 0;
        } catch (Exception e) {
            com.byazt.hd.ax.st(e);
            return 0;
        }
    }

    public static String st(boolean z) {
        long j;
        if (!TextUtils.isEmpty(st)) {
            return st;
        }
        if (z && !TextUtils.isEmpty(ix)) {
            return ix;
        }
        try {
            String l2 = com.byazt.eb.k.st().l("new_app_log_oaid", (String) null);
            if (TextUtils.isEmpty(l2)) {
                j = 0;
            } else {
                JSONObject jSONObject = new JSONObject(l2);
                ix = com.byazt.hd.st.l(jSONObject.getString("value"));
                j = jSONObject.getLong(CrashHianalyticsData.TIME);
            }
        } catch (Exception unused) {
        }
        if (!TextUtils.isEmpty(ix) && (z || System.currentTimeMillis() - j < 86400000)) {
            ix();
            return ix;
        }
        if (!l) {
            com.byazt.hv.re.st().ix();
            com.byazt.cy.k g = com.byazt.hv.dm.iy().g();
            if (g != null && !TextUtils.isEmpty(g.sl())) {
                st = g.sl();
                boolean z2 = !TextUtils.isEmpty(g.sl());
                k = z2;
                update(z2);
            }
            com.byazt.br.l.ix(7, st == null ? "" : st);
        }
        return st == null ? "" : st;
    }

    public static int st() {
        return k ? 1 : 0;
    }
}
