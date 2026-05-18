package com.tianmu.c.l;

import android.content.Context;
import android.text.TextUtils;
import com.huawei.hms.push.AttributionReporter;
import com.huawei.hms.support.api.entity.common.CommonConstant;
import com.huawei.openalliance.ad.constant.ba;
import com.tianmu.TianmuSDK;
import com.tianmu.biz.utils.k0;
import com.tianmu.biz.utils.m0;
import com.tianmu.c.p.j;
import com.tianmu.c.p.m;
import com.tianmu.c.p.t;
import com.umeng.socialize.net.utils.SocializeProtocolConstants;
import com.zjwh.android_wh_physicalfitness.utils.CacheDataUtils;
import java.util.HashMap;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class c extends a {
    public c(String str, Map<String, Object> map, Map<String, Object> map2, com.tianmu.c.l.g.d dVar) {
        super(str, map, map2, dVar);
    }

    @Override // com.tianmu.c.l.a
    public Map<String, Object> a() {
        HashMap hashMap = new HashMap();
        String appId = TianmuSDK.getInstance().getAppId();
        Context context = TianmuSDK.getInstance().getContext();
        if (!TextUtils.isEmpty(appId) && context != null) {
            hashMap.put("os", "1");
            hashMap.put(AttributionReporter.APP_VERSION, k0.b(context));
            hashMap.put(CacheDataUtils.DEVICE_KEY_OS_VERSION, j.L().p());
            hashMap.put(CommonConstant.ReqAccessTokenParam.PACKAGE_NAME, k0.c(context));
            hashMap.put("machine", m.b().a());
            hashMap.put(com.hihonor.adsdk.base.g.j.e.a.hnadsw, j.L().m());
            hashMap.put(CacheDataUtils.DEVICE_KEY_ANDROID_ID, m0.k().a());
            hashMap.put("imei", m0.k().b());
            hashMap.put(SocializeProtocolConstants.PROTOCOL_KEY_MAC, m0.k().g());
            hashMap.put("imsi", m0.k().c());
            hashMap.put("ip_v6", m0.k().d());
            hashMap.put("network", j.L().h(context));
            hashMap.put("vendor", j.L().s());
            hashMap.put("modelNo", j.L().l());
            hashMap.put(ba.e, j.L().a(context));
        }
        return hashMap;
    }

    @Override // com.tianmu.c.l.a
    public String b() {
        return this.c.containsKey("initApiFirstRequest") ? ((Boolean) this.c.get("initApiFirstRequest")).booleanValue() : false ? "" : t.b().a();
    }
}
