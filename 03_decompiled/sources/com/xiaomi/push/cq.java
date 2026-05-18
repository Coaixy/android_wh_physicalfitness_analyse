package com.xiaomi.push;

import android.content.Context;
import com.huawei.hms.ads.jsb.constant.Constant;
import java.util.HashMap;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class cq {

    /* renamed from: a, reason: collision with root package name */
    private final String f12113a = "disconnection_event";
    private final String b = com.hihonor.adsdk.base.g.j.e.a.Q0;
    private final String c = "host";
    private final String d = "network_state";
    private final String e = "reason";
    private final String f = "ping_interval";
    private final String g = "network_type";
    private final String h = "wifi_digest";
    private final String i = "duration";
    private final String j = "disconnect_time";
    private final String k = "connect_time";
    private final String l = "xmsf_vc";
    private final String m = "android_vc";
    private final String n = Constant.MAP_KEY_UUID;

    public void a(Context context, List<cp> list) {
        if (list == null || list.size() == 0) {
            return;
        }
        co.a("upload size = " + list.size());
        String m826a = com.xiaomi.push.service.q.m826a(context);
        for (cp cpVar : list) {
            HashMap hashMap = new HashMap();
            hashMap.put(com.hihonor.adsdk.base.g.j.e.a.Q0, Integer.valueOf(cpVar.a()));
            hashMap.put("host", cpVar.m327a());
            hashMap.put("network_state", Integer.valueOf(cpVar.b()));
            hashMap.put("reason", Integer.valueOf(cpVar.c()));
            hashMap.put("ping_interval", Long.valueOf(cpVar.m326a()));
            hashMap.put("network_type", Integer.valueOf(cpVar.d()));
            hashMap.put("wifi_digest", cpVar.m329b());
            hashMap.put("connected_network_type", Integer.valueOf(cpVar.e()));
            hashMap.put("duration", Long.valueOf(cpVar.m328b()));
            hashMap.put("disconnect_time", Long.valueOf(cpVar.m330c()));
            hashMap.put("connect_time", Long.valueOf(cpVar.m331d()));
            hashMap.put("xmsf_vc", Integer.valueOf(cpVar.f()));
            hashMap.put("android_vc", Integer.valueOf(cpVar.g()));
            hashMap.put(Constant.MAP_KEY_UUID, m826a);
            ei.a().a("disconnection_event", hashMap);
        }
    }
}
