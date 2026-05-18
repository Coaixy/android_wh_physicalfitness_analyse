package com.byazt.sqp;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.byazt.hd.ax;
import com.byazt.hd.e;
import com.byazt.hd.l;
import com.byazt.hv.f;
import com.byazt.hv.jf;
import com.byazt.hv.re;
import com.byazt.hv.z;
import com.byazt.id.lg;
import com.byazt.iv.qj;
import com.byazt.iv.tp;
import com.byazt.iv.uh;
import com.byazt.iv.v;
import com.byazt.mr.x;
import com.byazt.nf.mi;
import com.byazt.tmb.j;
import com.byazt.tmb.yq;
import com.byazt.tmb.zw;
import com.byazt.va.ix;
import com.bytedance.android.metrics.ActionType;
import com.bytedance.android.metrics.EnterFromMerge;
import com.bytedance.android.metrics.EnterMethod;
import com.bytedance.android.metrics.LiveMetrics;
import com.bytedance.android.metrics.LiveMetricsBuilder;
import com.hihonor.adsdk.base.g.j.e.a;
import com.umeng.analytics.pro.bm;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 1712, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st {
    public static EnterFromMerge ix(int i) {
        return i == 7 ? EnterFromMerge.AD_UNION_EXCITATION : i == 8 ? EnterFromMerge.AD_UNION_INSERT : i == 5 ? EnterFromMerge.AD_UNION_FEED : i == 9 ? EnterFromMerge.AD_UNION_DRAW : EnterFromMerge.NO_VALUE;
    }

    private static String l(int i) {
        return i != 120 ? i != 160 ? i != 240 ? i != 320 ? i != 480 ? i != 640 ? "mdpi" : "xxxhdpi" : "xxhdpi" : "xhdpi" : "hdpi" : "mdpi" : "ldpi";
    }

    public static void st(final String str, final zw zwVar, final long j) {
        mi.ix(new lg("csj_live_log_event") { // from class: com.byazt.sqp.st.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    j dk = zwVar.dk();
                    String ld = zwVar.ld();
                    if (TextUtils.isEmpty(ld) && dk != null) {
                        ld = dk.ix();
                    }
                    if (TextUtils.isEmpty(ld)) {
                        return;
                    }
                    String re = dk != null ? dk.re() : null;
                    if (TextUtils.isEmpty(re)) {
                        re = zwVar.kr();
                    }
                    JSONObject filterParam = LiveMetrics.filterParam(new LiveMetricsBuilder().roomId(Long.parseLong(ld)).anchorId(dk != null ? dk.st() : "").requestId(re).enterFromMerge(st.ix(uh.v(zwVar))).enterMethod(st.st(uh.v(zwVar))).actionType(ActionType.CLICK).duration(j).build(), st.st(jf.getContext()));
                    filterParam.put("tob_extra", zwVar.oe());
                    re.ix(str, filterParam);
                } catch (Throwable th) {
                    ax.l("TTLiveVideoUtil", "Throwable : ", th);
                }
            }
        });
    }

    public static Map<String, String> st(Context context) {
        HashMap hashMap = new HashMap();
        hashMap.put("device_id", f.l());
        hashMap.put("sdk_version", z.eb);
        hashMap.put("os", "Android");
        hashMap.put("os_version", Build.VERSION.RELEASE);
        hashMap.put("device_model", v.ix());
        hashMap.put("resolution", tp.eb(context) + "x" + tp.k(context));
        hashMap.put("language", Locale.getDefault().getLanguage());
        hashMap.put(bm.M, String.valueOf(ix()));
        hashMap.put(bm.Q, e.mi(context));
        hashMap.put("openudid", v.st());
        hashMap.put("aid", "1371");
        hashMap.put("display_name", com.byazt.pv.st.re());
        hashMap.put("app_version", com.byazt.pv.st.eb());
        hashMap.put("package", uh.m());
        hashMap.put("region", Locale.getDefault().getCountry());
        hashMap.put("tz_name", Calendar.getInstance().getTimeZone().getID());
        hashMap.put("tz_offset", String.valueOf(Calendar.getInstance().getTimeZone().getOffset(System.currentTimeMillis()) / 1000));
        hashMap.put("rom", st());
        String str = Build.MANUFACTURER;
        hashMap.put(bm.H, str);
        ArrayList<String> st = l.st(context, "MD5");
        if (st != null && !st.isEmpty()) {
            hashMap.put("sig_hash", str);
        }
        hashMap.put("display_density", l(tp.dm(context)));
        hashMap.put("os_api", String.valueOf(Build.VERSION.SDK_INT));
        hashMap.put("density_dpi", String.valueOf(tp.dm(context)));
        hashMap.put(bm.F, Build.BRAND);
        hashMap.put("build_serial", v.v());
        hashMap.put("version_code", uh.v());
        hashMap.put("udid", v.dm());
        hashMap.put("cpu_abi", Build.CPU_ABI);
        hashMap.put(a.hnadsw, v.l(false));
        return hashMap;
    }

    public static void ix(zw zwVar) {
        if (zwVar != null && st(zwVar)) {
            String dm = yq.dm(zwVar);
            String lg = yq.lg(zwVar);
            if (!TextUtils.isEmpty(dm)) {
                ix.st(dm).to(new x() { // from class: com.byazt.sqp.st.2
                    @Override // com.byazt.mr.x
                    public void onFailed(int i, String str, Throwable th) {
                    }

                    @Override // com.byazt.mr.x
                    public void onSuccess(com.byazt.mr.e eVar) {
                    }
                });
            }
            if (TextUtils.isEmpty(lg)) {
                return;
            }
            ix.st(lg).to(new x() { // from class: com.byazt.sqp.st.3
                @Override // com.byazt.mr.x
                public void onFailed(int i, String str, Throwable th) {
                }

                @Override // com.byazt.mr.x
                public void onSuccess(com.byazt.mr.e eVar) {
                }
            });
        }
    }

    private static int ix() {
        int rawOffset = TimeZone.getDefault().getRawOffset() / 3600000;
        if (rawOffset < -12) {
            rawOffset = -12;
        }
        if (rawOffset > 12) {
            return 12;
        }
        return rawOffset;
    }

    public static EnterMethod st(int i) {
        if (i == 5) {
            return EnterMethod.LIVE_CARD;
        }
        if (i != 7 && i != 8 && i != 9) {
            return EnterMethod.NO_VALUE;
        }
        return EnterMethod.LIVE_CELL;
    }

    public static boolean st(zw zwVar) {
        return z.eb() && yq.st(zwVar);
    }

    private static String st() {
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
}
