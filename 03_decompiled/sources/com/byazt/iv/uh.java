package com.byazt.iv;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageInfo;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.Looper;
import android.os.StatFs;
import android.text.TextUtils;
import android.webkit.WebSettings;
import com.baidu.mobads.sdk.internal.d;
import com.byazt.pw.BaseConstants;
import com.byazt.qc.SSWebView;
import com.byazt.rd.ix;
import com.byazt.tmb.a;
import com.byazt.tmb.ez;
import com.byazt.tmb.id;
import com.byazt.tmb.qm;
import com.byazt.tmb.vz;
import com.bytedance.component.sdk.annotation.HungeonFlag;
import com.bytedance.sdk.openadsdk.TTRewardVideoAd;
import com.bytedance.sdk.openadsdk.core.activity.base.TTNativePageActivity;
import com.bytedance.sdk.openadsdk.core.activity.base.TTSevenScreenWebPageActivity;
import com.bytedance.sdk.openadsdk.core.activity.base.TTVideoScrollWebPageActivity;
import com.bytedance.sdk.openadsdk.core.activity.base.TTVideoWebPageActivity;
import com.bytedance.sdk.openadsdk.core.activity.base.TTWebPageActivity;
import com.cdo.oaps.ad.OapsKey;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.huawei.hms.support.api.entity.common.CommonConstant;
import com.huawei.openalliance.ad.views.PPSLabelView;
import com.igexin.assist.util.AssistUtils;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FilenameFilter;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TimeZone;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 111, 220})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class uh {
    public static String ax = null;
    public static volatile int dm = -1;
    public static volatile long eb = 0;
    public static volatile int ix = 0;
    public static volatile String k = null;
    public static volatile int l = 0;
    public static volatile long mi = 0;
    public static volatile long re = 0;
    public static volatile boolean sl = false;
    public static volatile int st = 0;
    public static long v = -1;
    public static final AtomicBoolean t = new AtomicBoolean(false);
    public static volatile String ek = "";
    public static volatile String e = null;
    public static volatile String iy = null;
    public static volatile String f = null;
    public static String lg = null;
    public static String m = null;

    @com.byazt.od.st(st = {0, 1, 111, 1776})
    /* renamed from: com.byazt.iv.uh$3, reason: invalid class name */
    public static class AnonymousClass3 implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
            try {
                String unused = uh.ek = uh.f(new SSWebView(com.byazt.hv.jf.getContext()).getUserAgentString());
                com.byazt.eb.k.st().k("sdk_local_web_ua", uh.ek);
            } catch (Exception unused2) {
            }
        }
    }

    @com.byazt.od.st(st = {0, 1, 111, 1778})
    /* renamed from: com.byazt.iv.uh$4, reason: invalid class name */
    public static class AnonymousClass4 implements FilenameFilter {
        public Pattern st = Pattern.compile("^cpu[0-9]+$");

        @Override // java.io.FilenameFilter
        public boolean accept(File file, String str) {
            return this.st.matcher(str).matches();
        }
    }

    public static void ab() {
        String hx = com.byazt.hv.jf.ix().hx();
        try {
            Matcher matcher = Pattern.compile("\\|\\|([a-zA-Z0-9.-]+)\\^").matcher(hx);
            while (matcher.find()) {
                String group = matcher.group(1);
                if (!TextUtils.isEmpty(group)) {
                    com.byazt.tmb.vr.st.add(group);
                }
            }
        } catch (Throwable unused) {
        }
        if (TextUtils.isEmpty(hx)) {
            return;
        }
        Set<String> set = com.byazt.tmb.vr.st;
        if (set.isEmpty()) {
            set.add("empty");
        }
    }

    public static String ax(com.byazt.tmb.zw zwVar) {
        JSONObject iz = zwVar.iz();
        return iz != null ? iz.optString("customer_id", "") : "";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void by() {
        try {
            ek = f(WebSettings.getDefaultUserAgent(com.byazt.hv.jf.getContext()));
            com.byazt.eb.k.st().k("sdk_local_web_ua", ek);
            t.set(false);
        } catch (Throwable unused) {
        }
    }

    public static String c() {
        String format = String.format("https://%s", g(com.byazt.hv.jf.ix().qj()));
        return yq.ix(Uri.parse(format).buildUpon().appendQueryParameter("datetime", new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date(new Long(System.currentTimeMillis()).longValue()))).toString());
    }

    public static boolean dm(com.byazt.tmb.zw zwVar) {
        if (zwVar == null) {
            return false;
        }
        int v2 = v(zwVar);
        return v2 == 3 || v2 == 4;
    }

    public static String dw() {
        return yq.ix(String.format("https://%s", "applog.bytedance.net/service/2/app_log_test/"));
    }

    public static int eb(int i) {
        if (i == 1) {
            return 2;
        }
        if (i != 2) {
            return (i == 3 || i == 4 || i == 7 || i == 8) ? 5 : 3;
        }
        return 4;
    }

    public static double ek(com.byazt.tmb.zw zwVar) {
        return l(zwVar.iz());
    }

    public static int f(com.byazt.tmb.zw zwVar) {
        JSONObject iz = zwVar.iz();
        if (iz != null) {
            return iz.optInt(OapsKey.KEY_PRICE, 0);
        }
        return 0;
    }

    public static String g(com.byazt.tmb.zw zwVar) {
        return (zwVar.iv() == null || TextUtils.isEmpty(zwVar.iv().l())) ? !TextUtils.isEmpty(zwVar.ce()) ? zwVar.ce() : !TextUtils.isEmpty(zwVar.af()) ? zwVar.af() : "" : zwVar.iv().l();
    }

    public static String gi(com.byazt.tmb.zw zwVar) {
        Object obj;
        if (zwVar == null) {
            return "";
        }
        com.byazt.tmb.re yx = zwVar.yx();
        String t2 = yx != null ? yx.t() : "";
        if (!TextUtils.isEmpty(t2)) {
            return t2;
        }
        com.byazt.tmb.eb iv = zwVar.iv();
        if (iv != null) {
            t2 = iv.k();
        }
        if (!TextUtils.isEmpty(t2)) {
            return t2;
        }
        Map<String, Object> hn = zwVar.hn();
        if (hn != null && (obj = hn.get("ad_package_name")) != null) {
            t2 = obj.toString();
        }
        return !TextUtils.isEmpty(t2) ? t2 : zwVar.lv();
    }

    public static long i() {
        try {
            if (!j()) {
                return 0L;
            }
            StatFs statFs = new StatFs(com.byazt.nt.ix.st(com.byazt.hv.jf.getContext(), null).getPath());
            return statFs.getBlockCount() * statFs.getBlockSize();
        } catch (Throwable th) {
            com.byazt.hd.ax.k("ToolUtils", th.getMessage());
            return 0L;
        }
    }

    public static Intent ix(Context context, String str) {
        Intent launchIntentForPackage = context.getPackageManager().getLaunchIntentForPackage(str);
        if (launchIntentForPackage == null) {
            return null;
        }
        if (Build.VERSION.SDK_INT < 33 && !launchIntentForPackage.hasCategory("android.intent.category.LAUNCHER")) {
            launchIntentForPackage.addCategory("android.intent.category.LAUNCHER");
        }
        launchIntentForPackage.setPackage(null);
        launchIntentForPackage.addFlags(2097152);
        launchIntentForPackage.addFlags(268435456);
        return launchIntentForPackage;
    }

    private static boolean j() {
        try {
            return "mounted".equals(com.byazt.nf.l.st());
        } catch (Throwable unused) {
            return false;
        }
    }

    public static String jf(com.byazt.tmb.zw zwVar) {
        return !TextUtils.isEmpty(zwVar.af()) ? zwVar.af() : !TextUtils.isEmpty(zwVar.gc()) ? zwVar.gc() : "";
    }

    private static boolean k(Intent intent) {
        try {
            List<ResolveInfo> st2 = v.st(intent, 65536);
            if (st2 != null) {
                if (st2.size() > 0) {
                    return true;
                }
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    public static void l() {
        if (Looper.getMainLooper() == Looper.myLooper()) {
            com.byazt.hd.lg.st().post(new Runnable() { // from class: com.byazt.iv.uh.1
                @Override // java.lang.Runnable
                public void run() {
                    uh.vr();
                }
            });
        } else {
            vr();
        }
    }

    public static boolean lg(com.byazt.tmb.zw zwVar) {
        JSONObject iz;
        if (zwVar == null || (iz = zwVar.iz()) == null) {
            return false;
        }
        try {
            int optInt = new JSONObject(iz.optString("compliance_data")).optJSONObject("ad").optInt("pricing_type");
            return optInt == 3 || optInt == 6;
        } catch (Exception e2) {
            com.byazt.hd.ax.k("ToolUtils", "error:" + e2.getMessage());
            return false;
        }
    }

    public static String m(com.byazt.tmb.zw zwVar) {
        com.byazt.tmb.iy ps;
        if (zwVar == null || (ps = zwVar.ps()) == null) {
            return null;
        }
        return ps.ix();
    }

    public static boolean mi(com.byazt.tmb.zw zwVar) {
        if (zwVar == null) {
            return false;
        }
        int v2 = v(zwVar);
        return v2 == 5 || v2 == 1 || v2 == 2;
    }

    public static int p() {
        if (dm >= 0) {
            return dm;
        }
        int ix2 = com.byazt.eb.k.st().ix("is_root", -1);
        dm = ix2;
        return ix2;
    }

    public static String q(com.byazt.tmb.zw zwVar) {
        if (zwVar == null) {
            return "";
        }
        com.byazt.tmb.eb iv = zwVar.iv();
        String ix2 = iv != null ? iv.ix() : null;
        return TextUtils.isEmpty(ix2) ? zwVar.g() : ix2;
    }

    public static String qj(com.byazt.tmb.zw zwVar) {
        if (zwVar == null) {
            return null;
        }
        JSONObject ot = zwVar.ot();
        String optString = ot != null ? ot.optString("pkg") : null;
        return TextUtils.isEmpty(optString) ? gi(zwVar) : optString;
    }

    public static boolean re(com.byazt.tmb.zw zwVar) {
        int v2 = v(zwVar);
        return v2 == 3 || v2 == 4 || v2 == 9 || v2 == 7 || v2 == 8;
    }

    public static int sl(com.byazt.tmb.zw zwVar) {
        JSONObject iz;
        if (zwVar == null || (iz = zwVar.iz()) == null) {
            return 0;
        }
        return iz.optInt("rit", 0);
    }

    public static boolean st(Context context, String str) {
        Intent ix2;
        if (context != null && !TextUtils.isEmpty(str)) {
            try {
                if (gi()) {
                    if (!st(str) || (ix2 = ix(context, str)) == null) {
                        return false;
                    }
                    ix2.putExtra("START_ONLY_FOR_ANDROID", true);
                    com.byazt.hd.ix.st(context, ix2, null);
                    return true;
                }
                Intent ix3 = ix(context, str);
                if (ix3 == null) {
                    return false;
                }
                ix3.putExtra("START_ONLY_FOR_ANDROID", true);
                context.startActivity(ix3);
                return true;
            } catch (Throwable unused) {
            }
        }
        return false;
    }

    public static String t(com.byazt.tmb.zw zwVar) {
        JSONObject iz = zwVar.iz();
        return iz != null ? iz.optString("origin_req_id", "") : "";
    }

    private static void ut() {
        com.byazt.id.mi.ix(new com.byazt.id.lg("tt-webua") { // from class: com.byazt.iv.uh.2
            @Override // java.lang.Runnable
            public void run() {
                uh.by();
            }
        });
    }

    public static int v(com.byazt.tmb.zw zwVar) {
        JSONObject iz;
        if (zwVar == null || (iz = zwVar.iz()) == null) {
            return 0;
        }
        return iz.optInt("ad_slot_type", 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void vr() {
        List<String> tk;
        com.byazt.kl.v ix2 = com.byazt.hv.jf.ix();
        if (com.byazt.hv.dm.iy().a()) {
            com.byazt.hv.dm.iy().lg(false);
            return;
        }
        if (ix2.u() || (tk = ix2.tk()) == null) {
            return;
        }
        int yx = ix2.yx();
        for (int i = 0; i < yx && i < tk.size(); i++) {
            Uri parse = Uri.parse(tk.get(i));
            Intent intent = new Intent(CommonConstant.ACTION.HWID_SCHEME_URL);
            intent.setData(parse);
            st(intent, true);
        }
    }

    public static boolean x() {
        try {
            if (!new File("/system/bin/su").exists()) {
                if (!new File("/system/xbin/su").exists()) {
                    return false;
                }
            }
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    public static void z() {
        if (sl) {
            return;
        }
        sl = true;
        com.byazt.qa.st st2 = com.byazt.qa.st.st();
        st2.st("open_sass_live", new com.byazt.da.v());
        st2.st("open_miniapp", new com.byazt.da.sl());
        st2.st("open_landing_page", new com.byazt.da.m());
        st2.st("download", new com.byazt.da.mi());
        st2.st("open_scheme", new com.byazt.da.t());
        st2.st("open_policy", new com.byazt.da.ax());
        st2.st("end_card", new com.byazt.da.lg());
        st2.st("common_popup", new com.byazt.da.st());
        st2.st("desc_popup", new com.byazt.da.ix());
        st2.st("permission_popup", new com.byazt.da.l());
        st2.st("privacy_popup", new com.byazt.da.k());
        st2.st("registration_pop", new com.byazt.da.eb());
        st2.st("dislike_popup", new com.byazt.da.re());
        st2.st("download_popup", new com.byazt.da.dm());
        st2.st("reward_again", new com.byazt.da.f());
        st2.st("reward_continue", new com.byazt.da.f());
        st2.st("close_reward", new com.byazt.da.iy());
        st2.st("report_event", new com.byazt.da.ek());
        st2.st("report_stats", new com.byazt.da.e());
    }

    public static void dm() {
        if (com.byazt.hv.z.k()) {
            st(true);
        }
    }

    public static String e(com.byazt.tmb.zw zwVar) {
        JSONObject iz = zwVar.iz();
        return iz != null ? iz.optString("req_id", "") : "";
    }

    public static boolean eb(com.byazt.tmb.zw zwVar) {
        int v2 = v(zwVar);
        return (v2 == 9 || v2 == 8 || v2 == 7) && !TextUtils.isEmpty(ez.st(zwVar));
    }

    public static int ek() {
        if (st > 0) {
            return st;
        }
        int ix2 = com.byazt.eb.k.st().ix("cpu_cnt", 0);
        st = ix2;
        return ix2;
    }

    public static int iy(com.byazt.tmb.zw zwVar) {
        JSONObject iz = zwVar.iz();
        if (iz != null) {
            return iz.optInt("pricing", 0);
        }
        return 0;
    }

    public static double mi(String str) {
        return l(k(str));
    }

    public static int re(String str) {
        return ix(k(str));
    }

    public static boolean x(com.byazt.tmb.zw zwVar) {
        if (zwVar == null) {
            return true;
        }
        int re2 = com.byazt.hv.jf.ix().re(sl(zwVar));
        if (re2 == 1) {
            return com.byazt.hd.e.k(com.byazt.hv.jf.getContext());
        }
        if (re2 == 2) {
            return com.byazt.hd.e.eb(com.byazt.hv.jf.getContext()) || com.byazt.hd.e.k(com.byazt.hv.jf.getContext()) || com.byazt.hd.e.re(com.byazt.hv.jf.getContext());
        }
        if (re2 != 3) {
            return re2 != 5 || com.byazt.hd.e.k(com.byazt.hv.jf.getContext()) || com.byazt.hd.e.re(com.byazt.hv.jf.getContext());
        }
        return false;
    }

    public static boolean dw(com.byazt.tmb.zw zwVar) {
        return zwVar != null && TextUtils.equals(zwVar.bq(), zwVar.yj()) && zwVar.hb() == 3 && !TextUtils.isEmpty(gi(zwVar));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String f(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char charAt = str.charAt(i);
            if (charAt > 31 && charAt < 127) {
                sb.append(charAt);
            } else {
                sb.append(String.format("\\u%04x", Integer.valueOf(charAt)));
            }
        }
        return sb.toString();
    }

    public static boolean k() {
        return (com.byazt.hv.dm.iy() == null || com.byazt.hv.dm.iy().st()) ? false : true;
    }

    @HungeonFlag
    public static String m() {
        if (!TextUtils.isEmpty(f)) {
            return f;
        }
        if (com.byazt.hv.jf.getContext() != null) {
            try {
                f = com.byazt.hv.jf.getContext().getPackageName();
            } catch (Throwable th) {
                com.byazt.hd.ax.l("ToolUtils", "ToolUtils getPackageName throws exception :", th);
            }
        }
        return f;
    }

    public static String sl() {
        if (TextUtils.isEmpty(iy) && com.byazt.hv.jf.getContext() != null) {
            try {
                PackageInfo packageInfo = com.byazt.hv.jf.getContext().getPackageManager().getPackageInfo(m(), 0);
                e = String.valueOf(packageInfo.versionCode);
                iy = packageInfo.versionName;
            } catch (Throwable th) {
                com.byazt.hd.ax.l("ToolUtils", "ToolUtils getVersionName throws exception :", th);
            }
        }
        return iy;
    }

    public static String v() {
        if (TextUtils.isEmpty(e) && com.byazt.hv.jf.getContext() != null) {
            try {
                PackageInfo packageInfo = com.byazt.hv.jf.getContext().getPackageManager().getPackageInfo(m(), 0);
                e = String.valueOf(packageInfo.versionCode);
                iy = packageInfo.versionName;
            } catch (Throwable th) {
                com.byazt.hd.ax.l("ToolUtils", "ToolUtils getVersionCode throws exception :", th);
            }
        }
        return e;
    }

    public static int ax() {
        return Math.max(Runtime.getRuntime().availableProcessors(), 0);
    }

    public static String dm(String str) {
        FileReader fileReader;
        BufferedReader bufferedReader;
        String readLine;
        try {
            fileReader = new FileReader("/proc/meminfo");
            try {
                bufferedReader = new BufferedReader(fileReader, 4096);
                do {
                    try {
                        readLine = bufferedReader.readLine();
                        if (readLine == null) {
                            break;
                        }
                    } catch (Throwable th) {
                        th = th;
                        try {
                            com.byazt.hd.ax.st(th);
                            if (bufferedReader != null) {
                                try {
                                    bufferedReader.close();
                                } catch (Exception unused) {
                                }
                            }
                            if (fileReader != null) {
                                try {
                                    fileReader.close();
                                } catch (Exception unused2) {
                                }
                            }
                            return null;
                        } finally {
                        }
                    }
                } while (!readLine.contains(str));
                if (readLine == null) {
                    try {
                        bufferedReader.close();
                    } catch (Exception unused3) {
                    }
                    try {
                        fileReader.close();
                    } catch (Exception unused4) {
                    }
                    return null;
                }
                String str2 = readLine.split("\\s+")[1];
                try {
                    bufferedReader.close();
                } catch (Exception unused5) {
                }
                try {
                    fileReader.close();
                } catch (Exception unused6) {
                }
                return str2;
            } catch (Throwable th2) {
                th = th2;
                bufferedReader = null;
            }
        } catch (Throwable th3) {
            th = th3;
            fileReader = null;
            bufferedReader = null;
        }
    }

    public static int iy() {
        if (l > 0) {
            return l;
        }
        int ix2 = com.byazt.eb.k.st().ix("cpu_min_freq", 0);
        l = ix2;
        return ix2;
    }

    public static JSONObject k(String str) {
        if (TextUtils.isEmpty(str) || str == null || str.isEmpty()) {
            return null;
        }
        try {
            return new JSONObject(str);
        } catch (JSONException e2) {
            com.byazt.hd.ax.st(e2);
            return null;
        }
    }

    public static int l(String str) {
        str.hashCode();
        switch (str) {
            case "banner_ad":
                return 2;
            case "rewarded_video":
                return 7;
            case "fullscreen_interstitial_ad":
                return 5;
            case "splash_ad":
            case "cache_splash_ad":
                return 4;
            case "interaction":
                return 3;
            case "draw_ad":
                return 6;
            default:
                return 1;
        }
    }

    public static String mi() {
        if (!TextUtils.isEmpty(ek)) {
            return ek;
        }
        return st(false);
    }

    public static String re() {
        String str;
        try {
            str = System.getProperty("http.agent");
        } catch (Exception unused) {
            str = "unKnow";
        }
        StringBuilder sb = new StringBuilder();
        if (str == null) {
            return "";
        }
        int lastIndexOf = str.lastIndexOf(";");
        if (lastIndexOf != -1 && str.length() > lastIndexOf) {
            int i = lastIndexOf + 1;
            String substring = str.substring(0, i);
            str = substring.concat(PPSLabelView.Code + Locale.getDefault().getLanguage() + "-" + Locale.getDefault().getCountry() + ";").concat(str.substring(i));
        }
        int length = str.length();
        for (int i2 = 0; i2 < length; i2++) {
            char charAt = str.charAt(i2);
            if (charAt > 31 && charAt < 127) {
                sb.append(charAt);
            } else {
                sb.append(String.format("\\u%04x", Integer.valueOf(charAt)));
            }
        }
        return sb.toString();
    }

    public static String t() {
        if (!TextUtils.isEmpty(k) && !k.equals("0")) {
            return k;
        }
        String l2 = com.byazt.eb.k.st().l("total_memory", "0");
        k = l2;
        return l2;
    }

    public static boolean ax(String str) {
        long ek2 = ek(str);
        return ek2 != 0 && System.currentTimeMillis() - (ek2 * 1000) > 0;
    }

    public static int e() {
        if (ix > 0) {
            return ix;
        }
        int ix2 = com.byazt.eb.k.st().ix("cpu_max_freq", 0);
        ix = ix2;
        return ix2;
    }

    public static long eb(String str) {
        return st(k(str));
    }

    public static boolean l(com.byazt.tmb.zw zwVar) {
        return zwVar != null && v(zwVar) == 9;
    }

    public static boolean p(com.byazt.tmb.zw zwVar) {
        if (zwVar == null || com.byazt.tmb.q.k(zwVar)) {
            return false;
        }
        int i = zwVar.i();
        return i == 5 || i == 4;
    }

    public static String qj() {
        return m() + ".openadsdk.permission.TT_PANGOLIN";
    }

    public static long ek(String str) {
        if (TextUtils.isEmpty(str)) {
            return 0L;
        }
        Matcher matcher = Pattern.compile("/([^/]+)/video/tos/cn").matcher(str);
        if (matcher.find()) {
            String group = matcher.group(1);
            if (TextUtils.isEmpty(group)) {
                return 0L;
            }
            try {
                long parseLong = Long.parseLong(group, 16);
                return str.contains("v3-be-pack") ? parseLong + 10800 : parseLong;
            } catch (Exception unused) {
            }
        }
        return 0L;
    }

    public static long jf() {
        if (mi > 0) {
            return mi;
        }
        long ix2 = com.byazt.eb.k.st().ix("sdcard_storage", 0L);
        mi = ix2;
        return ix2;
    }

    private static double l(JSONObject jSONObject) {
        if (jSONObject != null) {
            return jSONObject.optDouble("pack_time", 0.0d);
        }
        return 0.0d;
    }

    public static long q() {
        try {
            StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
            return statFs.getBlockCountLong() * statFs.getBlockSizeLong();
        } catch (Throwable unused) {
            return 0L;
        }
    }

    public static long eb() {
        return v;
    }

    public static JSONObject i(com.byazt.tmb.zw zwVar) {
        if (zwVar == null) {
            return null;
        }
        return zwVar.iz();
    }

    public static boolean ix(String str) {
        String[] strArr = {"data", "media", "obb"};
        for (int i = 0; i < 3; i++) {
            if (st(strArr[i], str).exists()) {
                return true;
            }
        }
        return false;
    }

    public static int l(int i) {
        BufferedReader bufferedReader;
        Throwable th;
        int i2 = 0;
        FileReader fileReader = null;
        BufferedReader bufferedReader2 = null;
        while (true) {
            i--;
            if (i < 0) {
                return i2;
            }
            try {
                FileReader fileReader2 = new FileReader("/sys/devices/system/cpu/cpu" + i + "/cpufreq/cpuinfo_max_freq");
                try {
                    BufferedReader bufferedReader3 = new BufferedReader(fileReader2);
                    try {
                        int parseInt = Integer.parseInt(bufferedReader3.readLine());
                        if (parseInt > i2) {
                            i2 = parseInt;
                        }
                        try {
                            bufferedReader3.close();
                            fileReader2.close();
                        } catch (Exception unused) {
                        }
                        bufferedReader2 = bufferedReader3;
                        fileReader = fileReader2;
                    } catch (Throwable th2) {
                        th = th2;
                        bufferedReader = bufferedReader3;
                        fileReader = fileReader2;
                        try {
                            com.byazt.hd.ax.k("ToolUtils", th.getMessage());
                            if (bufferedReader != null) {
                                try {
                                    bufferedReader.close();
                                } catch (Exception unused2) {
                                    bufferedReader2 = bufferedReader;
                                }
                            }
                            bufferedReader2 = bufferedReader;
                        } finally {
                            if (bufferedReader != null) {
                                try {
                                    bufferedReader.close();
                                } catch (Exception unused3) {
                                }
                            }
                            if (fileReader != null) {
                                fileReader.close();
                            }
                        }
                    }
                } catch (Throwable th3) {
                    BufferedReader bufferedReader4 = bufferedReader2;
                    th = th3;
                    fileReader = fileReader2;
                    bufferedReader = bufferedReader4;
                }
            } catch (Throwable th4) {
                bufferedReader = bufferedReader2;
                th = th4;
            }
        }
    }

    public static String lg() {
        return UUID.randomUUID().toString();
    }

    public static long g() {
        if (re > 0) {
            return re;
        }
        long ix2 = com.byazt.eb.k.st().ix("free_storage", 0L);
        re = ix2;
        return ix2;
    }

    public static boolean k(com.byazt.tmb.zw zwVar) {
        if (zwVar != null) {
            boolean z = v(zwVar) == 5;
            if (a.ix(zwVar) == 7 && z) {
                return true;
            }
        }
        return false;
    }

    public static boolean lg(String str) {
        try {
            return Pattern.compile("[一-龥]").matcher(str).find();
        } catch (Throwable unused) {
            return false;
        }
    }

    public static int[] t(String str) {
        if (TextUtils.isEmpty(str)) {
            return new int[0];
        }
        String[] split = str.split(",");
        int[] iArr = new int[split.length];
        for (int i = 0; i < split.length; i++) {
            try {
                iArr[i] = Integer.parseInt(split[i]);
            } catch (Exception unused) {
            }
        }
        return iArr;
    }

    public static boolean c(com.byazt.tmb.zw zwVar) {
        return zwVar != null && zwVar.er() == 1;
    }

    public static String m(String str) {
        return st(str, false, 0);
    }

    private static String jf(String str) {
        try {
            return Uri.parse(str).buildUpon().appendQueryParameter("aid", "1371").appendQueryParameter("device_platform", "android").appendQueryParameter("version_code", v()).toString();
        } catch (Exception unused) {
            return str;
        }
    }

    public static int k(int i) {
        BufferedReader bufferedReader;
        Throwable th;
        FileReader fileReader;
        BufferedReader bufferedReader2;
        int i2 = 0;
        FileReader fileReader2 = null;
        BufferedReader bufferedReader3 = null;
        while (true) {
            i--;
            if (i < 0) {
                return i2;
            }
            try {
                fileReader = new FileReader("/sys/devices/system/cpu/cpu" + i + "/cpufreq/cpuinfo_min_freq");
                try {
                    bufferedReader2 = new BufferedReader(fileReader);
                } catch (Throwable th2) {
                    BufferedReader bufferedReader4 = bufferedReader3;
                    th = th2;
                    fileReader2 = fileReader;
                    bufferedReader = bufferedReader4;
                }
            } catch (Throwable th3) {
                bufferedReader = bufferedReader3;
                th = th3;
            }
            try {
                int parseInt = Integer.parseInt(bufferedReader2.readLine());
                if (parseInt < i2 || i2 == 0) {
                    i2 = parseInt;
                }
                try {
                    bufferedReader2.close();
                    fileReader.close();
                } catch (Exception unused) {
                }
                bufferedReader3 = bufferedReader2;
                fileReader2 = fileReader;
            } catch (Throwable th4) {
                th = th4;
                bufferedReader = bufferedReader2;
                fileReader2 = fileReader;
                try {
                    com.byazt.hd.ax.k("ToolUtils", th.getMessage());
                    if (bufferedReader != null) {
                        try {
                            bufferedReader.close();
                        } catch (Exception unused2) {
                            bufferedReader3 = bufferedReader;
                        }
                    }
                    bufferedReader3 = bufferedReader;
                } finally {
                    if (bufferedReader != null) {
                        try {
                            bufferedReader.close();
                        } catch (Exception unused3) {
                        }
                    }
                    if (fileReader2 != null) {
                        fileReader2.close();
                    }
                }
            }
        }
    }

    private static String q(String str) {
        if (TextUtils.isEmpty(str)) {
            lg = "empty";
            return "api-access.pangolin-sdk-toutiao1.com";
        }
        if (!str.contains("api-access")) {
            lg = str;
            return "api-access.pangolin-sdk-toutiao1.com";
        }
        lg = null;
        return str;
    }

    public static boolean st(String str) {
        Context context = com.byazt.hv.jf.getContext();
        if (context == null || TextUtils.isEmpty(str)) {
            return false;
        }
        if (gi()) {
            try {
                return context.getPackageManager().getPackageInfo(str, 0) != null;
            } catch (Throwable unused) {
                return false;
            }
        }
        if (com.byazt.hv.jf.ix().lv()) {
            return ix(str);
        }
        return false;
    }

    public static long f() {
        if (eb > 0) {
            return eb;
        }
        long ix2 = com.byazt.eb.k.st().ix("internal_storage", 0L);
        eb = ix2;
        return ix2;
    }

    public static boolean ix(Intent intent, boolean z) {
        Boolean st2;
        Uri data = intent.getData();
        if (data == null) {
            return false;
        }
        String st3 = z.st(data);
        if (z && (st2 = z.st(st3, 86400000L)) != null) {
            return st2.booleanValue();
        }
        boolean k2 = k(intent);
        z.st(st3, Boolean.valueOf(k2));
        return k2;
    }

    private static String g(String str) {
        if (TextUtils.isEmpty(str)) {
            m = "empty";
            return "log-api.pangolin-sdk-toutiao-b.com/service/2/app_log/";
        }
        if (!str.contains("service/2/app_log")) {
            m = str;
            return "log-api.pangolin-sdk-toutiao-b.com/service/2/app_log/";
        }
        m = null;
        return str;
    }

    public static String sl(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        if (str.contains("KLLK")) {
            return str.replace("KLLK", BaseConstants.ROM_OPPO_UPPER_CONSTANT);
        }
        return str.contains("kllk") ? str.replace("kllk", AssistUtils.BRAND_OPPO) : "";
    }

    public static String v(String str) {
        return st(str, false, 1);
    }

    public static boolean gi() {
        Context context = com.byazt.hv.jf.getContext();
        if (context == null) {
            com.byazt.hd.ax.l("params context is null");
            return false;
        }
        boolean z = context.getApplicationInfo().targetSdkVersion >= 30 && Build.VERSION.SDK_INT >= 30 && context.checkSelfPermission("android.permission.QUERY_ALL_PACKAGES") != 0;
        StringBuilder sb = new StringBuilder("can query all package = ");
        sb.append(!z);
        com.byazt.hd.ax.st("ToolUtils", sb.toString());
        return !z;
    }

    public static boolean ix() {
        try {
            PackageInfo packageInfo = com.byazt.hv.jf.getContext().getPackageManager().getPackageInfo(com.byazt.hv.jf.getContext().getPackageName(), 0);
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyyMMdd", Locale.ROOT);
            return simpleDateFormat.format(Long.valueOf(System.currentTimeMillis())).compareTo(simpleDateFormat.format(Long.valueOf(packageInfo.firstInstallTime))) > 0;
        } catch (Throwable unused) {
            return true;
        }
    }

    private static File st(String str, String str2) {
        if (ax == null) {
            String str3 = System.getenv("EXTERNAL_STORAGE");
            ax = str3;
            if (str3 == null) {
                ax = "/sdcard";
            }
        }
        return new File(ax, "Android/" + str + "/" + str2);
    }

    public static long l(Context context) {
        int i;
        try {
            i = context.getApplicationInfo().minSdkVersion;
            try {
                com.byazt.hd.ax.st("ToolUtils", "minSdkVersion = ", Integer.valueOf(i));
            } catch (Throwable unused) {
            }
        } catch (Throwable unused2) {
            i = -1;
        }
        return i;
    }

    public static Class re(int i) {
        if (i == 2) {
            return TTNativePageActivity.class;
        }
        if (i == 3) {
            return TTVideoWebPageActivity.class;
        }
        if (i == 4) {
            return TTVideoScrollWebPageActivity.class;
        }
        if (i != 5) {
            return TTWebPageActivity.class;
        }
        return TTSevenScreenWebPageActivity.class;
    }

    public static String k(Context context) {
        try {
            return context.getResources().getString(context.getPackageManager().getPackageInfo(context.getPackageName(), 0).applicationInfo.labelRes);
        } catch (Exception unused) {
            return "";
        }
    }

    public static void l(Intent intent) {
        if (intent == null) {
            return;
        }
        Uri data = intent.getData();
        if (data == null) {
            intent.addFlags(268435456);
        } else if (com.byazt.hv.jf.ix().f(data.getScheme())) {
            intent.addFlags(805339136);
        } else {
            intent.addFlags(268435456);
        }
    }

    public static boolean st(Intent intent, boolean z) {
        if (intent != null && gi()) {
            return ix(intent, z);
        }
        return false;
    }

    public static String ix(int i) {
        switch (i) {
            case 1:
                return "banner_ad";
            case 2:
                return "interaction";
            case 3:
            case 4:
                return "splash_ad";
            case 5:
            default:
                return "embeded_ad";
            case 6:
                return "stream";
            case 7:
                return "rewarded_video";
            case 8:
                return "fullscreen_interstitial_ad";
            case 9:
                return "draw_ad";
        }
    }

    public static boolean st(Intent intent) {
        if (intent != null && gi()) {
            return ix(intent, false);
        }
        return false;
    }

    public static List<String> st() {
        ArrayList arrayList = new ArrayList();
        if (com.byazt.hv.jf.ix().h() && com.byazt.hv.dm.iy().f().ix()) {
            Iterator<ResolveInfo> it = v.st(new Intent("android.intent.action.MAIN"), 131072).iterator();
            while (it.hasNext()) {
                ActivityInfo activityInfo = it.next().activityInfo;
                if (activityInfo != null) {
                    String str = activityInfo.packageName;
                    if (!TextUtils.isEmpty(str) && !arrayList.contains(str)) {
                        arrayList.add(str);
                    }
                }
            }
        }
        return arrayList;
    }

    public static String ix(com.byazt.tmb.zw zwVar) {
        if (zwVar == null) {
            return null;
        }
        try {
            return ix(v(zwVar));
        } catch (Throwable unused) {
            return null;
        }
    }

    private static int ix(JSONObject jSONObject) {
        if (jSONObject != null) {
            return jSONObject.optInt("ut", 0);
        }
        return 0;
    }

    public static Map<String, Object> ix(boolean z, com.byazt.tmb.zw zwVar, long j, long j2, String str) {
        HashMap hashMap = new HashMap();
        hashMap.put("creative_id", zwVar.yj());
        hashMap.put(d.b, Long.valueOf(j));
        if (!z) {
            hashMap.put("error_code", Long.valueOf(j2));
            if (TextUtils.isEmpty(str)) {
                str = "unknown";
            }
            hashMap.put("error_message", str);
        }
        return hashMap;
    }

    public static int st(com.byazt.tmb.zw zwVar) {
        int jf = com.byazt.hv.jf.ix().jf();
        int i = 0;
        if (jf != -1) {
            return (jf == 0 || jf != 1) ? 0 : 1;
        }
        try {
            vz mi2 = a.mi(zwVar);
            qm re2 = a.re(zwVar);
            if (mi2 != null) {
                String re3 = mi2.re();
                if (!TextUtils.isEmpty(re3)) {
                    i = Integer.valueOf(re3).intValue();
                }
            } else if (re2 != null) {
                String sl2 = re2.sl();
                if (!TextUtils.isEmpty(sl2)) {
                    i = Integer.valueOf(sl2).intValue();
                }
            }
            return i;
        } catch (Exception e2) {
            com.byazt.hd.ax.k("tl", e2.getMessage());
            return i;
        }
    }

    public static String ix(long j, long j2) {
        return String.valueOf(((int) (Math.abs(j2 - j) / 86400000)) + 1);
    }

    public static int ix(com.byazt.cy.ix ixVar) {
        if (ixVar == null) {
            return 0;
        }
        try {
            return Integer.parseInt(ixVar.k());
        } catch (Exception unused) {
            return 0;
        }
    }

    public static long ix(Context context) {
        int i;
        try {
            i = context.getApplicationInfo().targetSdkVersion;
            try {
                com.byazt.hd.ax.st("ToolUtils", "targetSdkVersion = ", Integer.valueOf(i));
            } catch (Throwable unused) {
            }
        } catch (Throwable unused2) {
            i = -1;
        }
        return i;
    }

    public static com.byazt.tmb.zw ix(Intent intent) {
        if (intent == null) {
            return null;
        }
        try {
            String stringExtra = intent.getStringExtra("multi_process_materialmeta");
            if (!TextUtils.isEmpty(stringExtra)) {
                com.byazt.tmb.zw st2 = com.byazt.hv.st.st(new JSONObject(stringExtra));
                if (st2 != null) {
                    return st2;
                }
            }
        } catch (Exception e2) {
            com.byazt.hd.ax.l("ToolUtils", "getMaterialMeta from intent failed", e2);
        }
        String stringExtra2 = intent.getStringExtra("multi_process_materialmeta_key");
        com.byazt.tmb.zw zwVar = (com.byazt.tmb.zw) com.byazt.hv.i.ix(stringExtra2, com.byazt.tmb.zw.class);
        if (zwVar != null) {
            return zwVar;
        }
        com.byazt.yk.l st3 = vr.st("sp_meta");
        String l2 = com.byazt.hd.st.l(st3.get(stringExtra2, ""));
        try {
            if (TextUtils.isEmpty(l2)) {
                com.byazt.hd.ax.k("ToolUtils", "getMaterialMeta from keva failed , md5" + stringExtra2);
                return null;
            }
            return com.byazt.hv.st.st(new JSONObject(l2));
        } catch (Exception e3) {
            com.byazt.hd.ax.st(e3);
            com.byazt.hd.ax.l("ToolUtils", "getMaterialMeta from keva failed", e3);
            return null;
        } finally {
            st3.remove(stringExtra2);
        }
    }

    public static String st(int i) {
        switch (i) {
            case 1:
                return "embeded_ad_landingpage";
            case 2:
                return "banner_ad_landingpage";
            case 3:
                return "interaction_landingpage";
            case 4:
                return "splash_ad_landingpage";
            case 5:
                return "fullscreen_interstitial_ad_landingpage";
            case 6:
                return "draw_ad_landingpage";
            case 7:
                return "rewarded_video_landingpage";
            default:
                return null;
        }
    }

    private static long st(JSONObject jSONObject) {
        if (jSONObject != null) {
            return jSONObject.optLong("uid", 0L);
        }
        return 0L;
    }

    public static String st(com.byazt.tmb.zw zwVar, String str) {
        JSONObject iz = zwVar.iz();
        return iz != null ? iz.optString("rit", str) : str;
    }

    private static String st(boolean z) {
        String str;
        long j;
        try {
            String l2 = com.byazt.eb.k.st().l("sdk_local_web_ua", "");
            if (TextUtils.isEmpty(l2)) {
                str = null;
                j = 0;
            } else {
                JSONObject jSONObject = new JSONObject(l2);
                str = jSONObject.getString("value");
                j = jSONObject.getLong(CrashHianalyticsData.TIME);
                ek = str;
            }
        } catch (Throwable unused) {
        }
        if (!z && com.byazt.hv.z.k()) {
            return ek;
        }
        if (TextUtils.isEmpty(str)) {
            by();
        } else if (System.currentTimeMillis() - j > 259200000 && t.compareAndSet(false, true)) {
            ut();
        }
        return ek;
    }

    public static String ix(com.byazt.tmb.zw zwVar, String str) {
        id xv;
        if (zwVar == null || (xv = zwVar.xv()) == null || xv.ix() != 1 || TextUtils.isEmpty(str)) {
            return str;
        }
        StringBuilder sb = new StringBuilder(str);
        if (str.indexOf("?") != -1) {
            sb.append("&");
        } else {
            sb.append("?");
        }
        sb.append("open_method=");
        if (!com.byazt.nc.k.l().st()) {
            sb.append(2);
            return sb.toString();
        }
        sb.append(xv.re());
        return sb.toString();
    }

    public static String st(com.byazt.cy.ix ixVar) {
        String str;
        try {
            JSONObject jSONObject = new JSONObject(ixVar.jf());
            int optInt = jSONObject.optInt("cypher");
            String optString = jSONObject.optString("message");
            if (optInt == 3) {
                str = com.byazt.hd.st.l(optString);
            } else if (optInt == 4) {
                com.byazt.ze.st ix2 = dw.ix();
                str = ix2 == null ? "" : ix2.decryptWithCBC(optString);
                if (str == null) {
                    str = "";
                }
            } else {
                str = null;
            }
            JSONArray optJSONArray = new JSONObject(str).optJSONArray("creatives");
            StringBuilder sb = new StringBuilder();
            if (optJSONArray != null) {
                for (int i = 0; i < optJSONArray.length(); i++) {
                    String optString2 = ((JSONObject) optJSONArray.get(i)).optString("material_key");
                    if (i != 0) {
                        sb.append("," + optString2);
                    } else {
                        sb.append(optString2);
                    }
                }
            }
            return sb.toString();
        } catch (Exception unused) {
            return null;
        }
    }

    public static Map<String, Object> st(long j, com.byazt.tmb.zw zwVar, com.byazt.us.lg lgVar) {
        HashMap hashMap = new HashMap();
        hashMap.put("video_start_duration", Long.valueOf(j));
        if (zwVar != null) {
            if (!TextUtils.isEmpty(zwVar.yj())) {
                hashMap.put("creative_id", zwVar.yj());
            }
            com.byazt.o.k ek2 = ez.ek(zwVar);
            if (ek2 != null) {
                hashMap.put("video_resolution", ek2.getResolution());
                hashMap.put("video_size", Long.valueOf(ek2.getSize()));
            }
        }
        st(hashMap, lgVar);
        return hashMap;
    }

    public static Map<String, Object> st(boolean z, com.byazt.tmb.zw zwVar, long j, long j2, String str) {
        HashMap hashMap = new HashMap();
        hashMap.put("creative_id", zwVar.yj());
        hashMap.put(d.b, Long.valueOf(j));
        com.byazt.o.k ek2 = ez.ek(zwVar);
        if (ek2 != null) {
            hashMap.put("video_size", Long.valueOf(ek2.getSize()));
            hashMap.put("video_resolution", ek2.getResolution());
            hashMap.put("video_preload_size", Long.valueOf(ek2.getVideoPreloadSize()));
        }
        if (!z) {
            hashMap.put("error_code", Long.valueOf(j2));
            if (TextUtils.isEmpty(str)) {
                str = "unknown";
            }
            hashMap.put("error_message", str);
        }
        return hashMap;
    }

    public static Map<String, Object> st(com.byazt.tmb.zw zwVar, long j, com.byazt.us.lg lgVar) {
        HashMap hashMap = new HashMap();
        hashMap.put("creative_id", zwVar.yj());
        hashMap.put("buffers_time", Long.valueOf(j));
        com.byazt.o.k ek2 = ez.ek(zwVar);
        if (ek2 != null) {
            hashMap.put("video_size", Long.valueOf(ek2.getSize()));
            hashMap.put("video_resolution", ek2.getResolution());
        }
        st(hashMap, lgVar);
        return hashMap;
    }

    private static void st(Map<String, Object> map, com.byazt.us.lg lgVar) {
        if (map.containsKey("video_resolution") || lgVar == null) {
            return;
        }
        try {
            map.put("video_resolution", String.format(Locale.getDefault(), "%d×%d", Integer.valueOf(lgVar.getVideoWidth()), Integer.valueOf(lgVar.getVideoHeight())));
        } catch (Throwable unused) {
        }
    }

    public static String st(Context context) {
        try {
            return context.getResources().getConfiguration().getLocales().get(0).getLanguage();
        } catch (Exception e2) {
            com.byazt.hd.ax.k("ToolUtils", e2.toString());
            return "";
        }
    }

    public static boolean st(boolean z, com.byazt.tmb.zw zwVar, String str, boolean z2) {
        if (z || zwVar == null) {
            return false;
        }
        try {
            com.byazt.tmb.iy ps = zwVar.ps();
            boolean z3 = ps != null && ps.l() == 2 && !ps.st() && com.byazt.hv.ix.st().get("dpl_reject_by_dialog", false);
            if (!zwVar.sx() && !z3) {
                return false;
            }
            String oc = zwVar.oc();
            if (TextUtils.isEmpty(oc) && ps != null && ps.eb() == 1 && !TextUtils.isEmpty(ps.k())) {
                oc = ps.k();
            }
            if (!TextUtils.isEmpty(oc)) {
                com.byazt.hv.ut.st(oc, zwVar, str, z2);
                return true;
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    public static String st(String str, boolean z) {
        return st(str, z, 0);
    }

    private static String st(String str, boolean z, int i) {
        String e2 = i == 0 ? com.byazt.hv.jf.ix().e() : q(com.byazt.hv.jf.ix().x());
        String str2 = "/ad_union_qa/sdk/get_ads";
        if (com.byazt.br.l.st() && com.byazt.hv.dm.iy().d() && TextUtils.equals(str, "/api/ad/union/sdk/get_ads/")) {
            e2 = com.byazt.hv.dm.iy().o();
            str = "/ad_union_qa/sdk/get_ads";
        }
        if (com.byazt.hv.dm.iy().vz() != null && m().equals("com.pangolin_demo.toutiao") && TextUtils.equals(str, "/api/ad/union/sdk/get_ads/")) {
            e2 = com.byazt.hv.dm.iy().o();
        } else {
            str2 = str;
        }
        String format = String.format("https://%s%s", e2, str2);
        if (yq.st()) {
            if (!z) {
                format = yq.ix(format);
            }
            String st2 = yq.st("testIp.txt");
            if (st2 != null) {
                format = yq.st(format, st2);
            }
        }
        return z ? jf(format) : format;
    }

    public static boolean st(long j, long j2) {
        long j3 = j2 - j;
        return j3 < 86400000 && j3 > -86400000 && st(j) == st(j2);
    }

    public static long st(long j) {
        return (j + TimeZone.getDefault().getOffset(j)) / 86400000;
    }

    public static void st(com.byazt.tmb.zw zwVar, JSONObject jSONObject) {
        Uri parse;
        int i;
        try {
            String m2 = m(zwVar);
            int i2 = 3;
            if (TextUtils.isEmpty(m2)) {
                i = 3;
                parse = null;
            } else {
                parse = Uri.parse(m2);
                i = 0;
            }
            boolean gi = gi();
            if (gi && parse != null) {
                Intent intent = new Intent(CommonConstant.ACTION.HWID_SCHEME_URL);
                intent.setData(parse);
                i = ix(intent, false) ? 1 : 2;
            }
            jSONObject.putOpt("scheme_status", Integer.valueOf(i));
            String qj = qj(zwVar);
            if (!TextUtils.isEmpty(qj)) {
                i2 = ix(qj) ? 1 : 2;
            }
            jSONObject.put("hit_status", i2);
            jSONObject.putOpt("alist", Boolean.valueOf(com.byazt.hv.dm.iy().f().ix()));
            jSONObject.putOpt("query_auth", Integer.valueOf(gi ? 1 : 0));
            jSONObject.putOpt("scheme", parse != null ? z.st(parse) : null);
            jSONObject.putOpt("hit_pkg", qj);
        } catch (Throwable th) {
            com.byazt.hd.ax.l("ToolUtils", th);
        }
    }

    public static Bundle st(int i, Bundle bundle) {
        int i2 = bundle.getInt("callback_extra_key_reward_amount");
        String string = bundle.getString("callback_extra_key_reward_name");
        int i3 = bundle.getInt("callback_extra_key_error_code");
        String string2 = bundle.getString("callback_extra_key_error_msg");
        float f2 = bundle.getFloat("callback_extra_key_reward_propose");
        boolean z = bundle.getBoolean("callback_extra_key_video_complete_reward");
        boolean z2 = bundle.getBoolean("callback_extra_key_is_server_verify");
        Bundle bundle2 = new Bundle();
        bundle2.putInt(TTRewardVideoAd.REWARD_EXTRA_KEY_ERROR_CODE, i3);
        bundle2.putString(TTRewardVideoAd.REWARD_EXTRA_KEY_ERROR_MSG, string2);
        bundle2.putString(TTRewardVideoAd.REWARD_EXTRA_KEY_REWARD_NAME, string);
        bundle2.putInt(TTRewardVideoAd.REWARD_EXTRA_KEY_REWARD_AMOUNT, i2);
        bundle2.putFloat(TTRewardVideoAd.REWARD_EXTRA_KEY_REWARD_PROPOSE, f2);
        bundle2.putBoolean(TTRewardVideoAd.REWARD_EXTRA_KEY_IS_SERVER_VERIFY, z2);
        if (i == 0) {
            bundle2.putBoolean(TTRewardVideoAd.REWARD_EXTRA_KEY_HAS_VIDEO_COMPLETE_REWARD, z);
        }
        return bundle2;
    }

    public static String st(int[] iArr) {
        if (iArr == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < iArr.length; i++) {
            if (i < iArr.length - 1) {
                sb.append(iArr[i] + ",");
            } else {
                sb.append(iArr[i]);
            }
        }
        return sb.toString();
    }

    public static void st(Intent intent, com.byazt.tmb.zw zwVar) {
        if (zwVar == null) {
            return;
        }
        if (!com.byazt.hv.jf.ix().mr()) {
            intent.putExtra("multi_process_materialmeta", zwVar.cb().toString());
            return;
        }
        String db = zwVar.db();
        intent.putExtra("multi_process_materialmeta_key", db);
        if (com.byazt.hd.q.st(com.byazt.hv.jf.getContext()) && !com.byazt.hv.z.k()) {
            com.byazt.hv.i.st(db, zwVar, com.byazt.tmb.zw.class);
        } else {
            vr.st("sp_meta").put(db, com.byazt.hd.st.ix(zwVar.cb().toString()));
        }
    }

    public static int st(Class cls) {
        if (TTSevenScreenWebPageActivity.class.equals(cls)) {
            return 5;
        }
        if (TTWebPageActivity.class.equals(cls)) {
            return 0;
        }
        if (TTNativePageActivity.class.equals(cls)) {
            return 2;
        }
        if (TTVideoWebPageActivity.class.equals(cls)) {
            return 3;
        }
        return TTVideoScrollWebPageActivity.class.equals(cls) ? 4 : 0;
    }

    public static void st(Map<String, Object> map, com.byazt.tmb.zw zwVar) {
        if (zwVar == null || map == null) {
            return;
        }
        if (!com.byazt.hv.jf.ix().mr()) {
            map.put("multi_process_materialmeta", zwVar.cb().toString());
            return;
        }
        String db = zwVar.db();
        map.put("multi_process_materialmeta_key", db);
        if (com.byazt.hd.q.st(com.byazt.hv.jf.getContext()) && !com.byazt.hv.z.k()) {
            com.byazt.hv.i.st(db, zwVar, com.byazt.tmb.zw.class);
        } else {
            vr.st("sp_meta").put(db, com.byazt.hd.st.ix(zwVar.cb().toString()));
        }
    }

    public static boolean st(String str, com.byazt.tmb.zw zwVar, Context context) {
        if (TextUtils.isEmpty(str) || zwVar == null || context == null) {
            return false;
        }
        z();
        HashMap hashMap = new HashMap();
        hashMap.put("material_meta", zwVar);
        hashMap.put("context", context);
        new ix.st(str).st(zwVar.cb()).st(hashMap).st().st();
        return true;
    }

    public static boolean st(String str, AtomicInteger atomicInteger) {
        if (TextUtils.isEmpty(str) || atomicInteger == null) {
            return true;
        }
        if (atomicInteger.get() == 1) {
            return false;
        }
        if (str.startsWith("bytedance") || str.startsWith("nativeapp")) {
            return true;
        }
        if (!str.startsWith("https:") && !str.startsWith("http:")) {
            return true;
        }
        Set<String> set = com.byazt.tmb.vr.st;
        if (set.isEmpty()) {
            ab();
        }
        String host = Uri.parse(str).getHost();
        if (TextUtils.isEmpty(host) || set.isEmpty()) {
            return true;
        }
        for (String str2 : set) {
            if (!TextUtils.isEmpty(str2) && host.contains(str2)) {
                return true;
            }
        }
        return false;
    }
}
