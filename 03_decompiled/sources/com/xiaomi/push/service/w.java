package com.xiaomi.push.service;

import android.content.Context;
import android.os.Messenger;
import android.text.TextUtils;
import com.xiaomi.mipush.sdk.ErrorCode;
import com.xiaomi.push.ct;
import com.xiaomi.push.es;
import com.xiaomi.push.fb;
import com.xiaomi.push.fj;
import com.xiaomi.push.fp;
import com.xiaomi.push.gg;
import com.xiaomi.push.gq;
import com.xiaomi.push.gt;
import com.xiaomi.push.gv;
import com.xiaomi.push.hc;
import com.xiaomi.push.hf;
import com.xiaomi.push.hq;
import com.xiaomi.push.hr;
import com.xiaomi.push.hv;
import com.xiaomi.push.service.am;
import com.xiaomi.push.service.ay;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
final class w {
    public static es a(XMPushService xMPushService, byte[] bArr) {
        hc hcVar = new hc();
        try {
            hq.a(hcVar, bArr);
            return a(q.m825a((Context) xMPushService), xMPushService, hcVar);
        } catch (hv e) {
            com.xiaomi.channel.commonutils.logger.b.a(e);
            return null;
        }
    }

    public static hc b(String str, String str2) {
        hf hfVar = new hf();
        hfVar.b(str2);
        hfVar.c(gq.AppDataCleared.f569a);
        hfVar.a(aj.a());
        hfVar.a(false);
        return a(str, str2, hfVar, gg.Notification);
    }

    public static es a(p pVar, Context context, hc hcVar) {
        try {
            es esVar = new es();
            esVar.a(5);
            esVar.c(pVar.f1039a);
            esVar.b(a(hcVar));
            esVar.a("SECMSG", "message");
            String str = pVar.f1039a;
            hcVar.f691a.f618a = str.substring(0, str.indexOf("@"));
            hcVar.f691a.f622c = str.substring(str.indexOf("/") + 1);
            esVar.a(hq.a(hcVar), pVar.c);
            esVar.a((short) 1);
            com.xiaomi.channel.commonutils.logger.b.m131a("try send mi push message. packagename:" + hcVar.f696b + " action:" + hcVar.f689a);
            return esVar;
        } catch (NullPointerException e) {
            com.xiaomi.channel.commonutils.logger.b.a(e);
            return null;
        }
    }

    public static <T extends hr<T, ?>> hc b(String str, String str2, T t, gg ggVar) {
        return a(str, str2, t, ggVar, false);
    }

    public static hc a(String str, String str2) {
        hf hfVar = new hf();
        hfVar.b(str2);
        hfVar.c("package uninstalled");
        hfVar.a(fp.i());
        hfVar.a(false);
        return a(str, str2, hfVar, gg.Notification);
    }

    public static <T extends hr<T, ?>> hc a(String str, String str2, T t, gg ggVar) {
        return a(str, str2, t, ggVar, true);
    }

    private static <T extends hr<T, ?>> hc a(String str, String str2, T t, gg ggVar, boolean z) {
        byte[] a2 = hq.a(t);
        hc hcVar = new hc();
        gv gvVar = new gv();
        gvVar.f617a = 5L;
        gvVar.f618a = "fakeid";
        hcVar.a(gvVar);
        hcVar.a(ByteBuffer.wrap(a2));
        hcVar.a(ggVar);
        hcVar.b(z);
        hcVar.b(str);
        hcVar.a(false);
        hcVar.a(str2);
        return hcVar;
    }

    private static String a(hc hcVar) {
        Map<String, String> map;
        gt gtVar = hcVar.f690a;
        if (gtVar != null && (map = gtVar.f608b) != null) {
            String str = map.get("ext_traffic_source_pkg");
            if (!TextUtils.isEmpty(str)) {
                return str;
            }
        }
        return hcVar.f696b;
    }

    public static String a(String str) {
        return str + ".permission.MIPUSH_RECEIVE";
    }

    public static void a(XMPushService xMPushService) {
        p m825a = q.m825a(xMPushService.getApplicationContext());
        if (m825a != null) {
            am.b a2 = q.m825a(xMPushService.getApplicationContext()).a(xMPushService);
            com.xiaomi.channel.commonutils.logger.b.m131a("prepare account. " + a2.f970a);
            a(xMPushService, a2);
            am.a().a(a2);
            a(xMPushService, m825a, 172800);
        }
    }

    public static void a(XMPushService xMPushService, hc hcVar) {
        ct.a(hcVar.b(), xMPushService.getApplicationContext(), hcVar, -1);
        fb m744a = xMPushService.m744a();
        if (m744a == null) {
            throw new fj("try send msg while connection is null.");
        }
        if (!m744a.mo490a()) {
            throw new fj("Don't support XMPP connection.");
        }
        es a2 = a(q.m825a((Context) xMPushService), xMPushService, hcVar);
        if (a2 != null) {
            m744a.b(a2);
        }
    }

    public static void a(final XMPushService xMPushService, am.b bVar) {
        bVar.a((Messenger) null);
        bVar.a(new am.b.a() { // from class: com.xiaomi.push.service.w.2
            @Override // com.xiaomi.push.service.am.b.a
            public final void a(am.c cVar, am.c cVar2, int i) {
                if (cVar2 == am.c.binded) {
                    t.a(XMPushService.this, true);
                    t.a(XMPushService.this);
                } else if (cVar2 == am.c.unbind) {
                    com.xiaomi.channel.commonutils.logger.b.m131a("onChange unbind");
                    t.a(XMPushService.this, ErrorCode.ERROR_SERVICE_UNAVAILABLE, " the push is not connected.");
                }
            }
        });
    }

    private static void a(final XMPushService xMPushService, final p pVar, int i) {
        ay.a(xMPushService).a(new ay.a("MSAID", i) { // from class: com.xiaomi.push.service.w.1
            @Override // com.xiaomi.push.service.ay.a
            public final void a(ay ayVar) {
                com.xiaomi.push.ao a2 = com.xiaomi.push.ao.a(xMPushService);
                String a3 = ayVar.a("MSAID", "msaid");
                String mo219a = a2.mo219a();
                if (TextUtils.isEmpty(mo219a) || TextUtils.equals(a3, mo219a)) {
                    return;
                }
                ayVar.a("MSAID", "msaid", mo219a);
                hf hfVar = new hf();
                hfVar.b(pVar.d);
                hfVar.c(gq.ClientInfoUpdate.f569a);
                hfVar.a(aj.a());
                hfVar.a(new HashMap());
                a2.a(hfVar.m627a());
                byte[] a4 = hq.a(w.a(xMPushService.getPackageName(), pVar.d, hfVar, gg.Notification));
                XMPushService xMPushService2 = xMPushService;
                xMPushService2.a(xMPushService2.getPackageName(), a4, true);
            }
        });
    }

    public static void a(XMPushService xMPushService, String str, byte[] bArr) {
        ct.a(str, xMPushService.getApplicationContext(), bArr);
        fb m744a = xMPushService.m744a();
        if (m744a == null) {
            throw new fj("try send msg while connection is null.");
        }
        if (!m744a.mo490a()) {
            throw new fj("Don't support XMPP connection.");
        }
        es a2 = a(xMPushService, bArr);
        if (a2 != null) {
            m744a.b(a2);
        } else {
            t.a(xMPushService, str, bArr, ErrorCode.ERROR_INVALID_PAYLOAD, "not a valid message");
        }
    }
}
