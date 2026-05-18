package com.xiaomi.push.service;

import android.content.Context;
import android.util.Log;
import com.xiaomi.push.gg;
import com.xiaomi.push.gq;
import com.xiaomi.push.hf;
import com.xiaomi.push.hq;
import com.xiaomi.push.service.XMPushService;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class bd implements XMPushService.n {

    /* renamed from: a, reason: collision with root package name */
    private static Context f12383a;

    /* renamed from: a, reason: collision with other field name */
    private static final boolean f1009a = Log.isLoggable("UNDatas", 3);

    /* renamed from: a, reason: collision with other field name */
    private static final Map<Integer, Map<String, List<String>>> f1008a = new HashMap();

    public bd(Context context) {
        f12383a = context;
    }

    private static void b() {
        HashMap hashMap = new HashMap();
        hashMap.putAll(f1008a);
        if (hashMap.size() > 0) {
            for (Integer num : hashMap.keySet()) {
                Map map = (Map) hashMap.get(num);
                if (map != null && map.size() > 0) {
                    StringBuilder sb = new StringBuilder();
                    for (String str : map.keySet()) {
                        sb.append(str);
                        sb.append(":");
                        List list = (List) map.get(str);
                        if (!com.xiaomi.push.t.a(list)) {
                            for (int i = 0; i < list.size(); i++) {
                                if (i != 0) {
                                    sb.append(",");
                                }
                                sb.append((String) list.get(i));
                            }
                        }
                        sb.append(";");
                    }
                    hf a2 = a(null, aj.a(), gq.NotificationRemoved.f569a, null);
                    a2.a("removed_reason", String.valueOf(num));
                    a2.a("all_delete_msgId_appId", sb.toString());
                    com.xiaomi.channel.commonutils.logger.b.b("UNDatas upload all removed messages reason: " + num + " allIds: " + sb.toString());
                    a(f12383a, a2);
                }
                f1008a.remove(num);
            }
        }
    }

    private static hf a(String str, String str2, String str3, String str4) {
        hf hfVar = new hf();
        if (str3 != null) {
            hfVar.c(str3);
        }
        if (str != null) {
            hfVar.b(str);
        }
        if (str2 != null) {
            hfVar.a(str2);
        }
        if (str4 != null) {
            hfVar.d(str4);
        }
        hfVar.a(false);
        return hfVar;
    }

    @Override // com.xiaomi.push.service.XMPushService.n
    /* renamed from: a */
    public void mo540a() {
        Map<Integer, Map<String, List<String>>> map = f1008a;
        if (map.size() > 0) {
            synchronized (map) {
                b();
            }
        }
    }

    private static void a(Context context, final hf hfVar) {
        if (f1009a) {
            com.xiaomi.channel.commonutils.logger.b.b("UNDatas upload message notification:".concat(String.valueOf(hfVar)));
        }
        com.xiaomi.push.af.a(context).a(new Runnable() { // from class: com.xiaomi.push.service.bd.1
            @Override // java.lang.Runnable
            public final void run() {
                byte[] a2 = hq.a(w.a(hf.this.d(), hf.this.b(), hf.this, gg.Notification));
                if (bd.f12383a instanceof XMPushService) {
                    ((XMPushService) bd.f12383a).a(hf.this.d(), a2, true);
                } else {
                    com.xiaomi.channel.commonutils.logger.b.m131a("UNDatas UploadNotificationDatas failed because not xmsf");
                }
            }
        });
    }
}
