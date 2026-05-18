package com.tianmu.c.l;

import android.content.Context;
import android.os.Build;
import android.os.SystemClock;
import android.text.TextUtils;
import com.huawei.hms.push.AttributionReporter;
import com.huawei.hms.support.api.entity.common.CommonConstant;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.huawei.openalliance.ad.constant.ba;
import com.tianmu.TianmuSDK;
import com.tianmu.biz.utils.c1;
import com.tianmu.biz.utils.k0;
import com.tianmu.biz.utils.q;
import com.tianmu.biz.utils.v;
import com.tianmu.biz.utils.x;
import com.tianmu.biz.utils.z;
import com.tianmu.c.p.j;
import com.tianmu.c.p.m;
import com.tianmu.c.p.t;
import com.umeng.socialize.net.utils.SocializeProtocolConstants;
import com.zjwh.android_wh_physicalfitness.utils.CacheDataUtils;
import java.util.HashMap;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class b extends a {
    public b(String str, Map<String, Object> map, Map<String, Object> map2, com.tianmu.c.l.g.d dVar) {
        super(str, map, map2, dVar);
    }

    @Override // com.tianmu.c.l.a
    public Map<String, Object> a() {
        HashMap hashMap = new HashMap(14);
        String appId = TianmuSDK.getInstance().getAppId();
        Context context = TianmuSDK.getInstance().getContext();
        if (!TextUtils.isEmpty(appId) && context != null) {
            hashMap.put("os", "1");
            hashMap.put(CommonConstant.ReqAccessTokenParam.PACKAGE_NAME, k0.c(context));
            hashMap.put(AttributionReporter.APP_VERSION, k0.b(context));
            hashMap.put(CacheDataUtils.DEVICE_KEY_OS_VERSION, j.L().p());
            hashMap.put("machine", m.b().a());
            hashMap.put(com.hihonor.adsdk.base.g.j.e.a.hnadsw, j.L().m());
            hashMap.put(CacheDataUtils.DEVICE_KEY_ANDROID_ID, j.L().b(context));
            hashMap.put(SocializeProtocolConstants.PROTOCOL_KEY_MAC, j.L().g(context));
            hashMap.put("imei", j.L().c(context));
            hashMap.put("imsi", j.L().d(context));
            hashMap.put("network", j.L().h(context));
            hashMap.put("vendor", j.L().s());
            hashMap.put("modelNo", j.L().l());
            hashMap.put("longitude", j.L().f(context));
            hashMap.put("latitude", j.L().e(context));
            hashMap.put("screenWidth", Integer.valueOf(z.d()));
            hashMap.put("screenHeight", Integer.valueOf(z.c()));
            hashMap.put("ppi", Integer.valueOf(z.a()));
            hashMap.put(ba.e, j.L().a(context));
            hashMap.put("phoneName", j.L().s());
            hashMap.put("diskSize", j.L().e());
            hashMap.put("memorySize", Long.valueOf(v.a(TianmuSDK.getInstance().getContext())));
            hashMap.put("cpuNumber", Integer.valueOf(q.c()));
            hashMap.put("cpuFrequency", Float.valueOf(q.a()));
            String b = j.L().b();
            if (!TextUtils.isEmpty(b)) {
                hashMap.put("osUpdateMark", b);
            }
            hashMap.put("androidApiLevel", Integer.valueOf(Build.VERSION.SDK_INT));
            hashMap.put("osElapseTime", Long.valueOf(SystemClock.elapsedRealtime() / 1000));
            hashMap.put("vaid", j.L().r());
            hashMap.put("language", x.b());
            hashMap.put("timeZone", c1.b());
            hashMap.put("storeVersion", com.tianmu.biz.utils.f.a(context));
            hashMap.put(HiAnalyticsConstant.HaKey.BI_KEY_HMSVERSION, com.tianmu.biz.utils.f.b(context));
            hashMap.put("harmonyOsVer", com.tianmu.biz.utils.f.c());
            hashMap.put("osUiVersion", com.tianmu.biz.utils.f.a());
            hashMap.put("ip_v6", j.L().a());
            hashMap.put("country", j.L().d());
            long n = j.L().n();
            String b2 = c1.b(n);
            long o = j.L().o();
            String a2 = c1.a(o);
            String b3 = c1.b(o);
            hashMap.put("osBootTime", (n / 1000) + "");
            if (!TextUtils.isEmpty(a2)) {
                hashMap.put("osUpdateTime", a2);
            }
            if (!TextUtils.isEmpty(b2)) {
                hashMap.put("osBootTimeNanoSec", b2);
            }
            if (!TextUtils.isEmpty(b3)) {
                hashMap.put("osUpdateTimeNanoSec", b3);
            }
            j.L().v();
        }
        return hashMap;
    }

    @Override // com.tianmu.c.l.a
    public String b() {
        return t.b().a();
    }

    @Override // com.tianmu.c.l.a
    public boolean d() {
        return false;
    }
}
