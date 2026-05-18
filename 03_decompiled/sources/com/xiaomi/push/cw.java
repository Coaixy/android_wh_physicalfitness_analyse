package com.xiaomi.push;

import android.content.Context;
import com.huawei.hms.ads.jsb.constant.Constant;
import java.util.HashMap;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class cw {

    /* renamed from: a, reason: collision with root package name */
    private final String f12121a = "power_consumption_stats";
    private final String b = "off_up_ct";
    private final String c = "off_dn_ct";
    private final String d = "off_ping_ct";
    private final String e = "off_pong_ct";
    private final String f = "off_dur";
    private final String g = "on_up_ct";
    private final String h = "on_dn_ct";
    private final String i = "on_ping_ct";
    private final String j = "on_pong_ct";
    private final String k = "on_dur";
    private final String l = com.umeng.analytics.pro.f.p;
    private final String m = com.umeng.analytics.pro.f.q;
    private final String n = "xmsf_vc";
    private final String o = "android_vc";
    private final String p = Constant.MAP_KEY_UUID;

    public void a(Context context, cv cvVar) {
        if (cvVar == null) {
            return;
        }
        HashMap hashMap = new HashMap();
        hashMap.put("off_up_ct", Integer.valueOf(cvVar.a()));
        hashMap.put("off_dn_ct", Integer.valueOf(cvVar.b()));
        hashMap.put("off_ping_ct", Integer.valueOf(cvVar.c()));
        hashMap.put("off_pong_ct", Integer.valueOf(cvVar.d()));
        hashMap.put("off_dur", Long.valueOf(cvVar.m337a()));
        hashMap.put("on_up_ct", Integer.valueOf(cvVar.e()));
        hashMap.put("on_dn_ct", Integer.valueOf(cvVar.f()));
        hashMap.put("on_ping_ct", Integer.valueOf(cvVar.g()));
        hashMap.put("on_pong_ct", Integer.valueOf(cvVar.h()));
        hashMap.put("on_dur", Long.valueOf(cvVar.m338b()));
        hashMap.put(com.umeng.analytics.pro.f.p, Long.valueOf(cvVar.m339c()));
        hashMap.put(com.umeng.analytics.pro.f.q, Long.valueOf(cvVar.m340d()));
        hashMap.put("xmsf_vc", Integer.valueOf(cvVar.i()));
        hashMap.put("android_vc", Integer.valueOf(cvVar.j()));
        hashMap.put(Constant.MAP_KEY_UUID, com.xiaomi.push.service.q.m826a(context));
        ei.a().a("power_consumption_stats", hashMap);
    }
}
