package cn.fly.verify;

import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import cn.fly.tools.utils.HashonHelper;
import cn.fly.verify.util.dh;
import com.alibaba.idst.nui.FileUtil;
import com.huawei.hms.framework.common.BundleUtil;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.huawei.hms.framework.common.hianalytics.WiseOpenHianalyticsData;
import com.huawei.hms.push.AttributionReporter;
import com.mob.tools.network.NetCommunicator;
import com.zjwh.android_wh_physicalfitness.utils.CacheDataUtils;
import java.util.HashMap;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public class g {

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        private static final g f1602a = new g();
    }

    private g() {
    }

    public static g a() {
        return a.f1602a;
    }

    public HashMap<String, Object> b() {
        HashMap<String, Object> hashMap = new HashMap<>();
        try {
            String e = cn.fly.verify.util.a.e();
            hashMap.put("appkey", cn.fly.verify.util.a.a());
            hashMap.put(AttributionReporter.APP_VERSION, dh.j());
            hashMap.put("plat", "1");
            hashMap.put("sdkVersion", 130706);
            hashMap.put(com.heytap.mcssdk.constant.b.e, e);
            hashMap.put("old", Boolean.FALSE);
            hashMap.put(NetCommunicator.KEY_DUID, 0);
            hashMap.put("md5", dh.a());
            return hashMap;
        } catch (Throwable th) {
            e.a().b(th, "[FlyVerify][%s][%s] ==>%s", "ParamBuilder", "buildInitParams", th.getMessage());
            return hashMap;
        }
    }

    private String a(int i, Object... objArr) {
        StringBuilder sb = new StringBuilder();
        StringBuilder sb2 = new StringBuilder();
        for (int i2 = 0; i2 < objArr.length; i2++) {
            Object obj = objArr[i2];
            if (sb.length() > 0) {
                sb.append("\u0001");
            }
            String valueOf = obj == null ? "" : String.valueOf(obj);
            sb.append(valueOf);
            if (i == 1 || (i > 1 && i2 > 0)) {
                sb2.append("[");
                sb2.append(i2 + i);
                sb2.append("]");
                sb2.append(valueOf);
            }
        }
        String sb3 = sb.toString();
        e.a().a("token " + ((Object) sb2));
        return sb3;
    }

    public HashMap<String, Object> a(b bVar) {
        HashMap<String, Object> hashMap = new HashMap<>();
        try {
            String b = bVar.b();
            String c = bVar.c().equals("preVerify") ? ah.a().c() : bVar.c().equals("verify") ? ah.a().b() : null;
            if (c != null && !c.equals(b)) {
                b = b + "," + c;
            }
            hashMap.put("serialId", b);
            hashMap.put("isFirstPre", Boolean.valueOf(bVar.a()));
            hashMap.put("type", bVar.c());
            hashMap.put("method", bVar.d());
            hashMap.put("appkey", cn.fly.verify.util.a.a());
            hashMap.put("plat", "1");
            hashMap.put("model", cn.fly.verify.util.a.j());
            hashMap.put(CacheDataUtils.DEVICE_KEY_DEVICE_NAME, cn.fly.verify.util.a.i());
            hashMap.put(NotificationCompat.CATEGORY_SYSTEM, String.valueOf(cn.fly.verify.util.a.f()));
            hashMap.put(NetCommunicator.KEY_DUID, cn.fly.verify.util.b.a());
            if (TextUtils.isEmpty(bVar.q())) {
                bVar.e(cn.fly.verify.util.h.b());
            }
            hashMap.put("operator", bVar.q());
            hashMap.put("mnc", cn.fly.verify.util.h.c());
            String s = bVar.s();
            if (TextUtils.isEmpty(s)) {
                s = "-1";
            }
            hashMap.put("pmask", s);
            hashMap.put("sdkver", FlyVerify.getVersion());
            hashMap.put("pkg", cn.fly.verify.util.a.e());
            hashMap.put("md5", dh.a());
            hashMap.put(CrashHianalyticsData.TIME, Long.valueOf(bVar.i()));
            hashMap.put("sdkMode", ag.f1587a);
            hashMap.put("romVersion", dh.f());
            hashMap.put(WiseOpenHianalyticsData.UNION_COSTTIME, Long.valueOf(bVar.j()));
            hashMap.put("stepTime", Long.valueOf(bVar.k()));
            hashMap.put("removeTelcom", Boolean.valueOf(bVar.m()));
            hashMap.put("isCache", Boolean.valueOf(bVar.l()));
            hashMap.put("appId", bVar.n());
            hashMap.put("isCdn", Boolean.valueOf(bVar.p()));
            hashMap.put("isError", Boolean.valueOf(bVar.o()));
            hashMap.put("resCode", Integer.valueOf(bVar.e()));
            hashMap.put("innerCode", Integer.valueOf(bVar.g()));
            if (bVar.h() != null) {
                hashMap.put("innerDesc", bVar.h());
            }
            if (bVar.f() != null) {
                hashMap.put("resDesc", bVar.f());
            }
            if (!ah.a().g().contains("deviceId")) {
                hashMap.put("deviceId", dh.e());
            }
            hashMap.put(com.hihonor.adsdk.base.g.j.e.a.hnadsw, dh.k());
            hashMap.put("slots", Integer.valueOf(cn.fly.verify.util.h.b(false)));
            hashMap.put("slots2", Integer.valueOf(cn.fly.verify.util.h.c(false)));
            hashMap.put("subids", cn.fly.verify.util.h.d(false));
            hashMap.put("factory", cn.fly.verify.util.a.h());
            hashMap.put("brand", cn.fly.verify.util.a.i());
            if (bVar.r() != null) {
                hashMap.put("auto", bVar.r());
            }
            hashMap.put("ui", 0);
            if (bVar.d().equals("preVerify") || bVar.d().equals("init")) {
                hashMap.put("netStatus", Integer.valueOf(cn.fly.verify.util.h.h()));
                hashMap.put("net", cn.fly.verify.util.h.a(300L));
            }
            if (bVar.t() != null) {
                hashMap.put("multiFlag", bVar.t());
            }
            if (bVar.v() != null) {
                hashMap.put("preVerifyWay", bVar.v());
            }
            if (bVar.u() != null) {
                hashMap.put("verifyWay", bVar.u());
            }
            if (bVar.w() != null) {
                hashMap.put("jsUseBackup", bVar.w());
            }
            e.a().a("append: method = " + bVar.d() + ", isError = " + bVar.o() + HashonHelper.fromHashMap(hashMap));
        } catch (Throwable th) {
            e.a().c("[FlyVerify] ==>%s", "buildLogParams " + cn.fly.verify.util.h.b(th));
        }
        return hashMap;
    }

    public String[] a(j jVar, String str, String str2, String str3) {
        Throwable th;
        try {
            String a2 = cn.fly.verify.util.b.a();
            String e = cn.fly.verify.util.a.e();
            String a3 = cn.fly.verify.util.a.a();
            String a4 = dh.a();
            String j = dh.j();
            if (j.contains("#")) {
                try {
                    j = j.replace("#", BundleUtil.UNDERLINE_TAG);
                } catch (Throwable th2) {
                    th = th2;
                    e.a().b(th, "[FlyVerify][%s][%s] ==>%s", "ParamBuilder", "getOriginToken", th.getMessage());
                    return null;
                }
            }
            String d = !ah.a().g().contains("imsi") ? dh.d() : "";
            String str4 = TextUtils.isEmpty(d) ? "" : d;
            String k = dh.k();
            String e2 = !ah.a().g().contains("deviceId") ? dh.e() : "";
            try {
            } catch (Throwable th3) {
                th = th3;
            }
            try {
                String a5 = a(1, a3, a2, "1", e, j, 130706, "", a4, TextUtils.isEmpty(e2) ? "" : e2, Long.valueOf(System.currentTimeMillis()), str4, k, "", "", cn.fly.verify.util.h.c(), "false", jVar.b, String.valueOf(ah.a().e()), String.valueOf(ah.a().f()), String.valueOf(ah.a().d()), String.valueOf(cn.fly.verify.util.h.e()), jVar.c() != null ? jVar.c().e() : "", TextUtils.isEmpty(str) ? "" : str);
                String a6 = cn.fly.verify.util.d.a(str2 + a5 + str3);
                int d2 = jVar.d();
                Integer e3 = jVar.e();
                String f = jVar.f();
                int b = cn.fly.verify.util.h.b(false);
                List<Integer> d3 = cn.fly.verify.util.h.d(false);
                StringBuilder sb = new StringBuilder();
                if (d3 != null && !d3.isEmpty()) {
                    for (Integer num : d3) {
                        if (sb.length() > 0) {
                            sb.append(FileUtil.FILE_EXTENSION_SEPARATOR);
                        }
                        sb.append(num);
                    }
                }
                String g = cn.fly.verify.util.a.g();
                String h = cn.fly.verify.util.a.h();
                String i = cn.fly.verify.util.a.i();
                String j2 = cn.fly.verify.util.a.j();
                int f2 = cn.fly.verify.util.a.f();
                return new String[]{a(23, a5, a6, "", Integer.valueOf(d2), e3, f, Integer.valueOf(b), sb.toString(), g, h, i, j2, Integer.valueOf(f2), null, null, null, null, null, null, null, null, null, null, null, null, ah.a().H()) + "\u0001", a6};
            } catch (Throwable th4) {
                th = th4;
                th = th;
                e.a().b(th, "[FlyVerify][%s][%s] ==>%s", "ParamBuilder", "getOriginToken", th.getMessage());
                return null;
            }
        } catch (Throwable th5) {
            th = th5;
        }
    }
}
