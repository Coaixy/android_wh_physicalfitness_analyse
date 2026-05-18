package com.byazt.uo;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import android.util.SparseArray;
import com.byazt.hd.ax;
import com.byazt.hv.dm;
import com.byazt.hv.i;
import com.byazt.hv.jf;
import com.byazt.hv.z;
import com.byazt.iv.ut;
import com.byazt.kz.k;
import com.byazt.ln.lg;
import com.byazt.tmb.eb;
import com.byazt.tmb.g;
import com.byazt.tmb.zw;
import com.bytedance.pangle.provider.ContentProviderManager;
import java.util.Map;
import java.util.function.Function;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 253, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class l {
    /* JADX INFO: Access modifiers changed from: private */
    public static void ix(final Map<String, Object> map, zw zwVar) {
        lg.st(new Runnable() { // from class: com.byazt.uo.l.3
            @Override // java.lang.Runnable
            public void run() {
                if (dm.iy().j() != null) {
                    dm.iy().j().apply(k.st().st(12).st(Boolean.class).st(0, map).ix());
                }
            }
        }, zwVar);
    }

    public static void st(String str, String str2, zw zwVar, JSONObject jSONObject, int i) {
        Function<SparseArray<Object>, Object> j = dm.iy().j();
        if (j == null) {
            return;
        }
        if (zwVar == null) {
            st(true, j, str2, zwVar, jSONObject, str, "", null, i);
            return;
        }
        if (TextUtils.isEmpty(str)) {
            st(true, j, str2, zwVar, jSONObject, str, "", null, i);
            return;
        }
        String lv = zwVar.lv();
        if (TextUtils.isEmpty(lv) && zwVar.yx() != null) {
            lv = zwVar.yx().t();
        }
        st(false, j, str2, zwVar, jSONObject, str, "", lv, i);
    }

    public static void ix(int i, int i2) {
        Function<SparseArray<Object>, Object> j = dm.iy().j();
        if (j == null) {
            return;
        }
        j.apply(k.st().st(30).st(Void.class).st(0, new ut().st("hashCode", Integer.valueOf(i2)).st("downloadScene", Integer.valueOf(i))).ix());
    }

    public static void st(String str, zw zwVar, JSONObject jSONObject, int i) {
        String str2;
        String str3;
        String str4;
        Function<SparseArray<Object>, Object> j = dm.iy().j();
        if (j == null) {
            return;
        }
        if (zwVar == null) {
            st(true, j, str, zwVar, jSONObject, null, null, null, i);
            return;
        }
        eb iv = zwVar.iv();
        if (iv != null) {
            String ix = iv.ix();
            String l = iv.l();
            str4 = iv.k();
            str2 = ix;
            str3 = l;
        } else {
            str2 = "";
            str3 = str2;
            str4 = str3;
        }
        st(false, j, str, zwVar, jSONObject, str2, str3, str4, i);
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0153  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static void st(boolean r18, java.util.function.Function<android.util.SparseArray<java.lang.Object>, java.lang.Object> r19, java.lang.String r20, com.byazt.tmb.zw r21, org.json.JSONObject r22, java.lang.String r23, java.lang.String r24, java.lang.String r25, int r26) {
        /*
            Method dump skipped, instructions count: 556
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.uo.l.st(boolean, java.util.function.Function, java.lang.String, com.byazt.tmb.zw, org.json.JSONObject, java.lang.String, java.lang.String, java.lang.String, int):void");
    }

    public static void st(zw zwVar, int i, boolean z) {
        boolean z2;
        boolean z3;
        boolean z4;
        Function<SparseArray<Object>, Object> j = dm.iy().j();
        if (j == null) {
            return;
        }
        int eb = g.eb(zwVar);
        int re = g.re(zwVar);
        if (zwVar != null && (!TextUtils.isEmpty(zwVar.dq()) || z)) {
            re = 2;
        }
        if (zwVar == null || zwVar.ey() == null) {
            z2 = false;
            z3 = false;
            z4 = false;
        } else {
            z3 = zwVar.ey().st();
            z2 = zwVar.ey().ix();
            z4 = true;
        }
        j.apply(k.st().st(25).st(Void.class).st(0, new ut().st("autoOpen", Integer.valueOf(eb)).st("downloadMode", Integer.valueOf(re)).st("isHaveDownloadSdkConfig", Boolean.valueOf(z4)).st("hashCode", Integer.valueOf(i)).st("isEnableAH", Boolean.valueOf(z3)).st("isEnableAM", Boolean.valueOf(z2))).ix());
    }

    public static void st(int i, int i2) {
        Function<SparseArray<Object>, Object> j = dm.iy().j();
        if (j == null) {
            return;
        }
        j.apply(k.st().st(26).st(Void.class).st(0, new ut().st("hashCode", Integer.valueOf(i2)).st("downloadMode", Integer.valueOf(i))).ix());
    }

    public static void st(boolean z, int i) {
        Function<SparseArray<Object>, Object> j = dm.iy().j();
        if (j == null) {
            return;
        }
        j.apply(k.st().st(31).st(Void.class).st(0, new ut().st("hashCode", Integer.valueOf(i)).st("isShowToast", Boolean.valueOf(z))).ix());
    }

    public static int st(Function<SparseArray<Object>, Object> function, int i) {
        if (function == null) {
            return 0;
        }
        Object apply = function.apply(k.st().st(27).st(Integer.class).st(0, new ut().st("hashCode", Integer.valueOf(i))).ix());
        if (apply != null) {
            return ((Integer) apply).intValue();
        }
        return 0;
    }

    public static void st(boolean z, com.byazt.vy.k kVar, int i) {
        try {
            Function<SparseArray<Object>, Object> j = dm.iy().j();
            if (j == null) {
                return;
            }
            j.apply(k.st().st(28).st(Void.class).st(0, new ut().st("isEnableOppoAutoDownload", Boolean.valueOf(z)).st("hashCode", Integer.valueOf(i)).st("downloadMarketInterceptor", com.byazt.th.k.st(kVar))).ix());
        } catch (Throwable th) {
            ax.l("xgc_dof", "throwable", th);
        }
    }

    public static void st(com.byazt.vy.k kVar, int i) {
        Function<SparseArray<Object>, Object> j = dm.iy().j();
        if (j == null) {
            return;
        }
        j.apply(k.st().st(154).st(Void.class).st(0, new ut().st("hashCode", Integer.valueOf(i)).st("downloadMarketInterceptor", com.byazt.th.k.st(kVar))).ix());
    }

    public static void st(st stVar, String str, int i, Bitmap bitmap) {
        Function<SparseArray<Object>, Object> j = dm.iy().j();
        if (j == null || stVar == null) {
            return;
        }
        j.apply(k.st().st(160).st(Void.class).st(0, new ut().st("install_app_name", stVar.st()).st("install_icon_bitmap", bitmap).st("install_action_type", str).st("install_click_type", Integer.valueOf(i)).st("install_enable_target_34", Boolean.valueOf(Build.VERSION.SDK_INT >= 31 && jf.ix().wp() > 0)).st("install_package_name", stVar.l()).st("install_tag", stVar.mi()).st("install_value", stVar.dm()).st("install_log_extra", stVar.eb()).st("install_download_id", Integer.valueOf(stVar.k()))).ix());
    }

    public static com.byazt.vy.k st(zw zwVar, final boolean z) {
        if (zwVar == null) {
            return null;
        }
        String db = zwVar.db();
        if (!TextUtils.isEmpty(db) && z.k >= 6400) {
            final String kr2 = zwVar.kr();
            final String bq = zwVar.bq();
            final com.byazt.pll.ix ixVar = (com.byazt.pll.ix) i.st(db, com.byazt.pll.ix.class);
            if (ixVar != null && !TextUtils.isEmpty(zwVar.dq()) && zwVar.or().eb() == 1) {
                return new com.byazt.vy.k() { // from class: com.byazt.uo.l.1
                    @Override // com.byazt.suh.DownloadMarketInterceptor
                    public Map<String, Object> interceptObmMarket(Map<String, Object> map) {
                        if (map != null) {
                            if (!z) {
                                map.put("is_button", Boolean.FALSE);
                            }
                            Object obj = map.get("is_button");
                            ixVar.st(100, map);
                            l.st(map, obj, kr2, bq);
                        } else {
                            com.byazt.vl.ax st = com.byazt.vl.ax.st();
                            Boolean bool = Boolean.FALSE;
                            st.st(bool, bool, "param is null", kr2, bq);
                        }
                        return map;
                    }
                };
            }
            ax.st("dof", "bridge something invalid");
        }
        return null;
    }

    public static boolean st(Uri uri, zw zwVar, Context context, String str, int i) {
        if (dm.iy().j() == null || zwVar == null) {
            return false;
        }
        st(str, zwVar, (JSONObject) null, i);
        st(zwVar, i, false);
        st(str, i);
        ut<String, Object> st = new ut().st("hashCode", Integer.valueOf(i)).st(ContentProviderManager.PROVIDER_URI, uri);
        com.byazt.ewo.l lVar = new com.byazt.ewo.l(context, zwVar);
        lVar.st(new com.byazt.ewo.eb());
        if (st(zwVar, str, st, lVar)) {
            return true;
        }
        ix(st, zwVar);
        return true;
    }

    private static boolean st(final zw zwVar, String str, final Map<String, Object> map, com.byazt.ewo.l lVar) {
        if (!lVar.k(false)) {
            return false;
        }
        lVar.st(str, new com.byazt.qn.ix() { // from class: com.byazt.uo.l.2
            @Override // com.byazt.qn.ix
            public void st() {
                l.ix((Map<String, Object>) map, zwVar);
            }
        });
        return true;
    }

    public static void st(Map<String, Object> map, Object obj, String str, String str2) {
        Object obj2 = map.get("convert_result");
        if (obj2 != null) {
            com.byazt.vl.ax.st().st(obj, obj2, "success", str, str2);
            return;
        }
        com.byazt.vl.ax st = com.byazt.vl.ax.st();
        Boolean bool = Boolean.FALSE;
        st.st(bool, bool, "no intercept result", str, str2);
    }

    public static void st(String str, int i) {
        Function<SparseArray<Object>, Object> j = dm.iy().j();
        if (j == null) {
            return;
        }
        j.apply(k.st().st(29).st(Void.class).st(0, new ut().st("clickButtonTag", str).st("clickItemTag", str).st("hashCode", Integer.valueOf(i)).st("clickStartLabel", "click_start").st("clickContinueLabel", "click_continue").st("clickPauseLabel", "click_pause").st("storageDenyLabel", "download_failed").st("clickInstallLabel", "click_install").st("isEnableClickEvent", Boolean.TRUE).st("isEnableV3Event", Boolean.FALSE)).ix());
    }

    public static void st(String str, String str2, JSONObject jSONObject, int i) {
        Function<SparseArray<Object>, Object> j = dm.iy().j();
        if (j == null || jSONObject == null) {
            return;
        }
        j.apply(k.st().st(29).st(Void.class).st(0, new ut().st("clickButtonTag", str).st("clickItemTag", str2).st("clickStartLabel", "click_start").st("clickContinueLabel", "click_continue").st("clickPauseLabel", "click_pause").st("storageDenyLabel", "download_failed").st("clickInstallLabel", "click_install").st("isEnableClickEvent", Boolean.TRUE).st("hashCode", Integer.valueOf(i)).st("isEnableV3Event", Boolean.FALSE).st("extraEventObject", jSONObject)).ix());
    }

    public static void st(Map<String, Object> map, com.byazt.vy.ix ixVar) {
        if (z.k < 4400 || map == null || ixVar == null || map.get("downloadButtonClickListener") != null) {
            return;
        }
        map.put("downloadButtonClickListener", com.byazt.th.k.st(ixVar));
    }
}
