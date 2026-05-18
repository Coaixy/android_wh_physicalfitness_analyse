package com.byazt.hh;

import android.text.TextUtils;
import com.byazt.hv.dm;
import com.byazt.hv.jf;
import com.byazt.hv.z;
import com.byazt.nf.sl;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.qq.e.comm.managers.status.SDKStatus;
import com.tencent.smtt.sdk.TbsListener;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 1050, TbsListener.ErrorCode.DOWNLOAD_REDIRECT_EMPTY})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public class eb {
    public static String ix;
    public static int k;
    public static String l;
    public static String st;

    public static String dm() {
        if (!TextUtils.isEmpty(l)) {
            return l;
        }
        try {
            Object obj = Class.forName("com.miui.zeus.mimo.sdk.BuildConfig").getField("VERSION_NAME").get(null);
            if (obj instanceof String) {
                String str = (String) obj;
                l = str;
                return str;
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    public static int eb() {
        try {
            JSONObject fk = jf.ix().fk();
            if (fk != null) {
                return fk.optInt("load_pl_conf", 0);
            }
            return 0;
        } catch (Throwable unused) {
            return 0;
        }
    }

    public static boolean ix() {
        return z.k >= 7000;
    }

    public static boolean k() {
        JSONObject fk = jf.ix().fk();
        return fk == null || fk.optInt("can_req_plugin", 1) == 1;
    }

    public static boolean l() {
        return z.k >= 7300;
    }

    public static int lg() {
        if (k == 0) {
            k = sl.l("com.byted.mixed");
        }
        return k;
    }

    public static String mi() {
        if (!TextUtils.isEmpty(st)) {
            return st;
        }
        try {
            Object invoke = SDKStatus.class.getMethod("getIntegrationSDKVersion", null).invoke(null, null);
            if (invoke instanceof String) {
                String str = (String) invoke;
                st = str;
                return str;
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    public static String re() {
        if (!TextUtils.isEmpty(ix)) {
            return ix;
        }
        try {
            Object invoke = Class.forName("com.kwad.sdk.api.KsAdSDK").getMethod("getSDKVersion", null).invoke(null, null);
            if (invoke instanceof String) {
                String str = (String) invoke;
                ix = str;
                return str;
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    public static void st() {
        if (ix() && dm.iy().vr() && k()) {
            dm.iy().by();
        }
    }

    public static int ix(String str) {
        try {
            st stVar = (st) com.byazt.zx.l.st("adapter_dex");
            if (stVar == null) {
                return -1;
            }
            Map<String, Map<String, Object>> adnStatusMap = stVar.getAdnStatusMap();
            if (adnStatusMap == null) {
                return 0;
            }
            Map<String, Object> map = adnStatusMap.get("common_dex");
            int intValue = map != null ? ((Integer) map.get("dex_status")).intValue() : 0;
            Map<String, Object> map2 = str == null ? null : adnStatusMap.get(str);
            return intValue + (map2 != null ? ((Integer) map2.get("dex_status")).intValue() : 0);
        } catch (Throwable unused) {
            return -1;
        }
    }

    private static int l(String str) {
        try {
            JSONObject fk = jf.ix().fk();
            if (fk != null) {
                return fk.optInt(str, 0);
            }
        } catch (Throwable unused) {
        }
        return 0;
    }

    public static boolean st(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        boolean z = l("use_dex_load_".concat(String.valueOf(str))) == 1;
        MediationConstant.ADN_GDT.equals(str);
        return z;
    }

    public static void st(String str, String str2, int i) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            st stVar = (st) com.byazt.zx.l.st("adapter_dex");
            if (stVar != null) {
                Map<String, Map<String, Object>> adnStatusMap = stVar.getAdnStatusMap();
                Map<String, Object> map = adnStatusMap.get(str);
                if (map == null) {
                    map = new ConcurrentHashMap<>();
                    adnStatusMap.put(str, map);
                } else {
                    Object obj = map.get(str2);
                    int intValue = obj == null ? 0 : ((Integer) obj).intValue();
                    if (intValue != 0 && intValue >= i) {
                        return;
                    }
                }
                map.put(str2, Integer.valueOf(i));
            }
        } catch (Throwable unused) {
        }
    }

    public static void st(String str, int i) {
        st("common_dex", str, i);
    }
}
