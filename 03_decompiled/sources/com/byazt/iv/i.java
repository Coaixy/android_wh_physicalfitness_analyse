package com.byazt.iv;

import android.content.Context;
import android.text.TextUtils;
import com.heytap.mcssdk.constant.a;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 111, 171})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class i {
    public static long ix = -1;
    public static final String st = null;

    private static List<String> k(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return Arrays.asList(str.split(","));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void l(Context context) {
        try {
            List<String> st2 = com.byazt.kl.l.st().st(context);
            if (st2 != null && !st2.isEmpty()) {
                List<String> k = k(com.byazt.hv.ix.st().get("install_app_string", st));
                ix(st(st2));
                if (k != null && !k.isEmpty()) {
                    st2.removeAll(k);
                }
                l(st(st2));
            }
        } catch (Exception unused) {
        }
    }

    public static JSONArray st(final Context context) {
        if (System.currentTimeMillis() - ix <= 1000) {
            return null;
        }
        ix = System.currentTimeMillis();
        if (!com.byazt.kl.dm.k() || !ix() || !com.byazt.hv.jf.ix().us() || !com.byazt.hv.dm.iy().f().ix()) {
            return null;
        }
        com.byazt.id.mi.st(new com.byazt.id.lg("getIncrementalInstallApps") { // from class: com.byazt.iv.i.1
            @Override // java.lang.Runnable
            public void run() {
                i.l(context);
            }
        }, 1);
        return st();
    }

    private static void ix(String str) {
        com.byazt.hv.ix.st().put("install_app_string", str);
    }

    private static boolean ix() {
        long j = com.byazt.hv.ix.st().get("apptime", -1L);
        return j == -1 || System.currentTimeMillis() - j > a.g;
    }

    private static void l(String str) {
        com.byazt.yk.l st2 = com.byazt.hv.ix.st();
        st2.put("install_app_incremental_string", str);
        st2.put("apptime", System.currentTimeMillis());
    }

    private static JSONArray st() {
        try {
            String str = com.byazt.hv.ix.st().get("install_app_incremental_string", st);
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            return new JSONArray((Collection) k(str));
        } catch (Throwable unused) {
            return null;
        }
    }

    private static String st(List<String> list) {
        if (list == null || list.isEmpty()) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < list.size(); i++) {
            sb.append(list.get(i));
            if (i != list.size() - 1) {
                sb.append(",");
            }
        }
        return sb.toString().trim();
    }

    public static boolean st(String str) {
        if (TextUtils.isEmpty(str)) {
            st(0, 0, null);
            return false;
        }
        if (uh.gi() && !uh.st(str)) {
            st(0, 0, null);
        }
        return false;
    }

    private static void st(final int i, final int i2, final String str) {
        com.byazt.vl.ix.l().st(new com.byazt.lvb.st() { // from class: com.byazt.iv.i.2
            @Override // com.byazt.lvb.st
            public com.byazt.ir.st st() {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("call_api_status", i);
                    jSONObject.put("has_actived", i2);
                    if (!TextUtils.isEmpty(str)) {
                        jSONObject.put(com.hihonor.adsdk.base.g.j.e.a.hnadst, str);
                    }
                } catch (Throwable unused) {
                }
                return com.byazt.ir.ix.ix().st("call_active_api").ix(jSONObject.toString());
            }
        }, "call_active_api", true);
    }
}
