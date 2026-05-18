package com.efs.sdk.base.core.config;

import android.text.TextUtils;
import com.cdo.oaps.ad.wrapper.download.RedirectRespWrapper;
import com.efs.sdk.base.protocol.file.section.AbsSection;
import com.efs.sdk.base.protocol.file.section.KVSection;
import com.huawei.hms.support.api.entity.common.CommonConstant;
import com.igexin.sdk.PushConsts;
import com.umeng.socialize.net.utils.SocializeProtocolConstants;
import com.umeng.umcrash.UMCrash;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    private Map<String, Object> f4067a = new ConcurrentHashMap();

    public final void a(String str, Object obj) {
        if (obj != null) {
            this.f4067a.put(str, obj);
        }
    }

    public final Object b(String str, Object obj) {
        Object obj2 = this.f4067a.get(str);
        return (obj2 != null || this.f4067a.containsKey(str)) ? obj2 : obj;
    }

    public final Map<String, Object> a() {
        HashMap hashMap = new HashMap(this.f4067a);
        com.efs.sdk.base.core.a.a.a();
        hashMap.put("ctime", Long.valueOf(com.efs.sdk.base.core.a.a.b() / 1000));
        com.efs.sdk.base.core.a.a.a();
        hashMap.put("w_tm", Long.valueOf(com.efs.sdk.base.core.a.a.b() / 1000));
        return hashMap;
    }

    public final List<AbsSection> a(String str) {
        ArrayList arrayList = new ArrayList();
        KVSection kVSection = new KVSection("global_head");
        KVSection put = kVSection.put("type", str).put("appid", this.f4067a.get("appid")).put("wid", this.f4067a.get("wid")).put(PushConsts.KEY_SERVICE_PIT, this.f4067a.get(PushConsts.KEY_SERVICE_PIT)).put("pkg", this.f4067a.get("pkg")).put("ver", this.f4067a.get("ver")).put(RedirectRespWrapper.KEY_VERCODE, this.f4067a.get(RedirectRespWrapper.KEY_VERCODE)).put("ps", this.f4067a.get("ps")).put("stime", this.f4067a.get("stime"));
        com.efs.sdk.base.core.a.a.a();
        KVSection put2 = put.put("ctime", Long.valueOf(com.efs.sdk.base.core.a.a.b() / 1000));
        com.efs.sdk.base.core.a.a.a();
        put2.put("w_tm", Long.valueOf(com.efs.sdk.base.core.a.a.b() / 1000)).put("sdk_ver", this.f4067a.get("sdk_ver"));
        String valueOf = String.valueOf(b("uid", ""));
        if (!TextUtils.isEmpty(valueOf)) {
            kVSection.put("uid", valueOf);
        }
        arrayList.add(kVSection);
        KVSection kVSection2 = new KVSection("device_info");
        kVSection2.put(CommonConstant.ReqAccessTokenParam.LANGUAGE_LABEL, this.f4067a.get(CommonConstant.ReqAccessTokenParam.LANGUAGE_LABEL)).put("brand", this.f4067a.get("brand")).put("model", this.f4067a.get("model")).put("build_model", this.f4067a.get("build_model")).put("rom", this.f4067a.get("rom")).put("sdk", this.f4067a.get("sdk")).put("dsp_h", this.f4067a.get("dsp_h")).put("dsp_w", this.f4067a.get("dsp_w")).put("tzone", this.f4067a.get("tzone")).put("net", this.f4067a.get("net")).put(SocializeProtocolConstants.PROTOCOL_KEY_FR, this.f4067a.get(SocializeProtocolConstants.PROTOCOL_KEY_FR));
        try {
            if (this.f4067a.containsKey(UMCrash.KEY_HEADER_ACCESS)) {
                kVSection2.put(UMCrash.KEY_HEADER_ACCESS, this.f4067a.get(UMCrash.KEY_HEADER_ACCESS));
            }
            if (this.f4067a.containsKey(UMCrash.KEY_HEADER_ACCESS_SUBTYPE)) {
                kVSection2.put(UMCrash.KEY_HEADER_ACCESS_SUBTYPE, this.f4067a.get(UMCrash.KEY_HEADER_ACCESS_SUBTYPE));
            }
            if (this.f4067a.containsKey(UMCrash.KEY_HEADER_NETWORK_TYPE)) {
                kVSection2.put(UMCrash.KEY_HEADER_NETWORK_TYPE, this.f4067a.get(UMCrash.KEY_HEADER_NETWORK_TYPE));
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        arrayList.add(kVSection2);
        return arrayList;
    }
}
