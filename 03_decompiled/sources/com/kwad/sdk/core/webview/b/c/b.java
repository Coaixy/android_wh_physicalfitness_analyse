package com.kwad.sdk.core.webview.b.c;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.huawei.hms.framework.common.BundleUtil;
import com.kwad.components.offline.api.core.api.ILoggerReporter;
import com.kwad.sdk.commercial.model.HybridLoadMsg;
import com.kwad.sdk.commercial.model.WebViewLoadMsg;
import com.kwad.sdk.utils.ac;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class b {
    public static final Map<String, JSONObject> bbW = new HashMap();
    public static boolean bbX = true;

    public static class a {
        public String msg;
    }

    public static void a(com.kwad.sdk.h.a.b bVar, int i) {
        com.kwad.sdk.commercial.c.a(ILoggerReporter.Category.APM_LOG, new HybridLoadMsg().setSceneId(bVar.bfI).setH5Version(bVar.version).setLoadType(bVar.loadType).setState(i).setPackageUrl(bVar.packageUrl).setInterval(String.valueOf(System.currentTimeMillis() - bVar.QU())));
    }

    public static void ag(String str, String str2) {
        ac.putValue(fP(str), "c_" + str2, System.currentTimeMillis());
    }

    private static void ah(String str, String str2) {
        a(str, str2, 1, "");
    }

    public static void ai(String str, String str2) {
        a(str, "", 2, str2);
    }

    public static void d(String str, String str2, String str3) {
        if (str3.contains("/")) {
            str3 = str3.substring(str3.lastIndexOf("/") + 1);
        }
        ac.putValue(fP(str), "c_responseStart_" + str2 + BundleUtil.UNDERLINE_TAG + str3, System.currentTimeMillis());
    }

    public static void e(String str, String str2, String str3) {
        if (str3.contains("/")) {
            str3 = str3.substring(str3.lastIndexOf("/") + 1);
        }
        ac.putValue(fP(str), "c_responseEnd_" + str2 + BundleUtil.UNDERLINE_TAG + str3, System.currentTimeMillis());
    }

    private static JSONObject fP(String str) {
        Map<String, JSONObject> map = bbW;
        JSONObject jSONObject = map.get(str);
        if (jSONObject != null) {
            return jSONObject;
        }
        JSONObject jSONObject2 = new JSONObject();
        map.put(str, jSONObject2);
        return jSONObject2;
    }

    private static void fQ(String str) {
        bbW.remove(str);
    }

    public static void fR(String str) {
        JSONObject fP = fP(str);
        long wM = com.kwad.sdk.core.webview.b.a.Px().wM();
        long currentTimeMillis = wM <= 0 ? -1L : System.currentTimeMillis() - wM;
        ac.putValue(fP, "c_loadUrl", System.currentTimeMillis());
        ac.putValue(fP, "c_init_interval", currentTimeMillis);
        ac.putValue(fP, "c_init_state", bbX ? 1 : 2);
        bbX = false;
    }

    public static void a(com.kwad.sdk.h.a.b bVar, int i, int i2, String str) {
        com.kwad.sdk.commercial.c.a(ILoggerReporter.Category.ERROR_LOG, new HybridLoadMsg().setSceneId(bVar.bfI).setH5Version(bVar.version).setLoadType(bVar.loadType).setState(0).setPackageUrl(bVar.packageUrl).setFailState(i2).setInterval(String.valueOf(System.currentTimeMillis() - bVar.QU())).setFailReason(str));
    }

    public static void a(String str, String str2, int i, String str3, long j) {
        String str4;
        if (i == 2) {
            str4 = ILoggerReporter.Category.ERROR_LOG;
        } else {
            str4 = ILoggerReporter.Category.APM_LOG;
        }
        if (j > 60000 || j < 0) {
            j = -1;
        }
        com.kwad.sdk.commercial.c.b(str4, new HybridLoadMsg().setSceneId(str2).setUrl(str).setState(i).setInterval(String.valueOf(j)).setFailReason(str3));
    }

    public static void a(String str, String str2, String str3, String str4) {
        JSONObject fP = fP(str2);
        ac.putValue(fP, "c_" + str3, System.currentTimeMillis());
        if (str3.equals("pageStatus")) {
            try {
                if (TextUtils.isEmpty(str4)) {
                    return;
                }
                try {
                    JSONObject jSONObject = new JSONObject(str4);
                    int optInt = jSONObject.optInt("status");
                    String optString = jSONObject.optString(MediationConstant.KEY_ERROR_MSG, "");
                    String optString2 = jSONObject.optString("webViewCostParams", "");
                    if (!TextUtils.isEmpty(optString2)) {
                        JSONObject jSONObject2 = new JSONObject(optString2);
                        Iterator<String> keys = jSONObject2.keys();
                        while (keys.hasNext()) {
                            String next = keys.next();
                            fP.put(next, jSONObject2.opt(next));
                        }
                    }
                    if (!TextUtils.isEmpty(str)) {
                        if (optInt == 1) {
                            ah(str, str2);
                        } else {
                            ai(str, optString);
                        }
                    }
                    fQ(str2);
                } catch (Exception e) {
                    com.kwad.sdk.core.d.c.printStackTrace(e);
                    fQ(str2);
                }
            } catch (Throwable th) {
                fQ(str2);
                throw th;
            }
        }
    }

    private static void a(String str, String str2, int i, String str3) {
        long currentTimeMillis;
        String str4;
        JSONObject jSONObject = bbW.get(str2);
        if (jSONObject == null) {
            currentTimeMillis = -3;
        } else {
            long optLong = jSONObject.optLong("c_loadUrl");
            if (optLong <= 0) {
                currentTimeMillis = -2;
            } else {
                currentTimeMillis = System.currentTimeMillis() - optLong;
                if (currentTimeMillis > 100000 || currentTimeMillis < 0) {
                    currentTimeMillis = -1;
                }
            }
        }
        if (i == 2) {
            str4 = ILoggerReporter.Category.ERROR_LOG;
        } else {
            str4 = ILoggerReporter.Category.APM_LOG;
        }
        com.kwad.sdk.commercial.c.a(str4, new WebViewLoadMsg().setUrl(str).setState(i).setCostTime(jSONObject != null ? jSONObject.toString() : "").setInterval(String.valueOf(currentTimeMillis)).setFailReason(str3));
        fQ(str2);
    }
}
