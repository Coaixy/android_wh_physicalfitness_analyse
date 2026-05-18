package com.xiaomi.push.service;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.text.TextUtils;
import com.cdo.oaps.ad.OapsKey;
import com.xiaomi.push.ct;
import com.xiaomi.push.du;
import com.xiaomi.push.es;
import com.xiaomi.push.fj;
import com.xiaomi.push.fm;
import com.xiaomi.push.fo;
import com.xiaomi.push.fp;
import com.xiaomi.push.ga;
import com.xiaomi.push.gg;
import com.xiaomi.push.gq;
import com.xiaomi.push.gt;
import com.xiaomi.push.gw;
import com.xiaomi.push.gx;
import com.xiaomi.push.hc;
import com.xiaomi.push.hf;
import com.xiaomi.push.hh;
import com.xiaomi.push.hq;
import com.xiaomi.push.hr;
import com.xiaomi.push.hv;
import com.xiaomi.push.service.XMPushService;
import com.xiaomi.push.service.am;
import com.xiaomi.push.service.x;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class u {
    public static Intent a(byte[] bArr, long j) {
        hc a2 = a(bArr);
        if (a2 == null) {
            return null;
        }
        Intent intent = new Intent("com.xiaomi.mipush.RECEIVE_MESSAGE");
        intent.putExtra("mipush_payload", bArr);
        intent.putExtra("mrt", Long.toString(j));
        intent.setPackage(a2.f696b);
        return intent;
    }

    private static void b(Context context, hc hcVar, byte[] bArr) {
        if (x.m841a(hcVar)) {
            return;
        }
        String a2 = x.a(hcVar);
        if (TextUtils.isEmpty(a2) || a(context, a2, bArr)) {
            return;
        }
        du.a(context).b(a2, x.b(hcVar), hcVar.m611a().m577a(), "1");
    }

    private static void c(final XMPushService xMPushService, final hc hcVar) {
        xMPushService.a(new XMPushService.j(4) { // from class: com.xiaomi.push.service.u.3
            @Override // com.xiaomi.push.service.XMPushService.j
            public final String a() {
                return "send ack message for obsleted message.";
            }

            @Override // com.xiaomi.push.service.XMPushService.j
            /* renamed from: a */
            public final void mo462a() {
                try {
                    hc a2 = u.a((Context) xMPushService, hcVar);
                    a2.m611a().a("message_obsleted", "1");
                    w.a(xMPushService, a2);
                } catch (fj e) {
                    com.xiaomi.channel.commonutils.logger.b.a(e);
                    xMPushService.a(10, e);
                }
            }
        });
    }

    private static void d(final XMPushService xMPushService, final hc hcVar) {
        xMPushService.a(new XMPushService.j(4) { // from class: com.xiaomi.push.service.u.4
            @Override // com.xiaomi.push.service.XMPushService.j
            public final String a() {
                return "send ack message for unrecognized new miui message.";
            }

            @Override // com.xiaomi.push.service.XMPushService.j
            /* renamed from: a */
            public final void mo462a() {
                try {
                    hc a2 = u.a((Context) xMPushService, hcVar);
                    a2.m611a().a("miui_message_unrecognized", "1");
                    w.a(xMPushService, a2);
                } catch (fj e) {
                    com.xiaomi.channel.commonutils.logger.b.a(e);
                    xMPushService.a(10, e);
                }
            }
        });
    }

    public static hc a(Context context, hc hcVar) {
        return a(context, hcVar, (Map<String, String>) null);
    }

    private static void b(final XMPushService xMPushService, final hc hcVar) {
        xMPushService.a(new XMPushService.j(4) { // from class: com.xiaomi.push.service.u.2
            @Override // com.xiaomi.push.service.XMPushService.j
            public final String a() {
                return "send ack message for message.";
            }

            @Override // com.xiaomi.push.service.XMPushService.j
            /* renamed from: a */
            public final void mo462a() {
                Map<String, String> a2;
                try {
                    if (com.xiaomi.push.j.m708a((Context) xMPushService)) {
                        try {
                            a2 = v.a((Context) xMPushService, hcVar);
                        } catch (Throwable th) {
                            com.xiaomi.channel.commonutils.logger.b.d("error creating params for ack message :".concat(String.valueOf(th)));
                        }
                        w.a(xMPushService, u.a(xMPushService, hcVar, a2));
                    }
                    a2 = null;
                    w.a(xMPushService, u.a(xMPushService, hcVar, a2));
                } catch (fj e) {
                    com.xiaomi.channel.commonutils.logger.b.d("error sending ack message :".concat(String.valueOf(e)));
                    xMPushService.a(10, e);
                }
            }
        });
    }

    private static boolean c(hc hcVar) {
        if (hcVar.m611a() == null || hcVar.m611a().m578a() == null) {
            return false;
        }
        return "1".equals(hcVar.m611a().m578a().get("obslete_ads_message"));
    }

    public static hc a(Context context, hc hcVar, Map<String, String> map) {
        gw gwVar = new gw();
        gwVar.b(hcVar.m612a());
        gt m611a = hcVar.m611a();
        if (m611a != null) {
            gwVar.a(m611a.m577a());
            gwVar.a(m611a.m575a());
            if (!TextUtils.isEmpty(m611a.m582b())) {
                gwVar.c(m611a.m582b());
            }
        }
        gwVar.a(hq.a(context, hcVar));
        hc a2 = w.a(hcVar.b(), hcVar.m612a(), gwVar, gg.AckMessage);
        gt m611a2 = hcVar.m611a();
        if (m611a2 != null) {
            m611a2 = au.a(m611a2.m576a());
            Map<String, String> m578a = m611a2.m578a();
            String str = m578a != null ? m578a.get("channel_id") : null;
            m611a2.a("mat", Long.toString(System.currentTimeMillis()));
            m611a2.a(OapsKey.KEY_CHECKSUM, String.valueOf(f.a(context, hcVar.f696b, str)));
        }
        if (map != null) {
            try {
                if (map.size() > 0) {
                    for (String str2 : map.keySet()) {
                        m611a2.a(str2, map.get(str2));
                    }
                }
            } catch (Throwable th) {
                com.xiaomi.channel.commonutils.logger.b.d("error adding params to ack message :".concat(String.valueOf(th)));
            }
        }
        a2.a(m611a2);
        return a2;
    }

    private static boolean b(hc hcVar) {
        Map<String, String> m578a = hcVar.m611a().m578a();
        return m578a != null && m578a.containsKey("notify_effect");
    }

    public static hc a(byte[] bArr) {
        hc hcVar = new hc();
        try {
            hq.a(hcVar, bArr);
            return hcVar;
        } catch (Throwable th) {
            com.xiaomi.channel.commonutils.logger.b.a(th);
            return null;
        }
    }

    public static void a(Context context, hc hcVar, byte[] bArr) {
        try {
            x.c m837a = x.m837a(context, hcVar, bArr);
            if (m837a.f12423a > 0 && !TextUtils.isEmpty(m837a.f1067a)) {
                ga.a(context, m837a.f1067a, m837a.f12423a, true, false, System.currentTimeMillis());
            }
            if (!com.xiaomi.push.j.m708a(context) || !v.a(context, hcVar, m837a.f1068a)) {
                b(context, hcVar, bArr);
            } else {
                v.m832a(context, hcVar);
                com.xiaomi.channel.commonutils.logger.b.m131a("consume this broadcast by tts");
            }
        } catch (Exception e) {
            com.xiaomi.channel.commonutils.logger.b.m131a("notify push msg error ".concat(String.valueOf(e)));
            e.printStackTrace();
        }
    }

    public void a(Context context, am.b bVar, boolean z, int i, String str) {
        p m825a;
        if (z || (m825a = q.m825a(context)) == null || !"token-expired".equals(str)) {
            return;
        }
        q.a(context, m825a.f, m825a.d, m825a.e);
    }

    public void a(XMPushService xMPushService, es esVar, am.b bVar) {
        HashMap hashMap;
        try {
            byte[] m478a = esVar.m478a(bVar.h);
            if (e.b(esVar)) {
                hashMap = new HashMap();
                hashMap.put("t_im", String.valueOf(esVar.m479b()));
                hashMap.put("t_rt", String.valueOf(esVar.m472a()));
            } else {
                hashMap = null;
            }
            a(xMPushService, m478a, esVar.c(), hashMap);
        } catch (IllegalArgumentException e) {
            com.xiaomi.channel.commonutils.logger.b.a(e);
        }
    }

    public void a(XMPushService xMPushService, fp fpVar, am.b bVar) {
        if (!(fpVar instanceof fo)) {
            com.xiaomi.channel.commonutils.logger.b.m131a("not a mipush message");
            return;
        }
        fo foVar = (fo) fpVar;
        fm a2 = foVar.a("s");
        if (a2 != null) {
            try {
                a(xMPushService, ar.a(ar.a(bVar.h, foVar.j()), a2.c()), ga.a(fpVar.mo514a()));
            } catch (IllegalArgumentException e) {
                com.xiaomi.channel.commonutils.logger.b.a(e);
            }
        }
    }

    private static void a(final XMPushService xMPushService, final hc hcVar) {
        xMPushService.a(new XMPushService.j(4) { // from class: com.xiaomi.push.service.u.1
            @Override // com.xiaomi.push.service.XMPushService.j
            public final String a() {
                return "send app absent message.";
            }

            @Override // com.xiaomi.push.service.XMPushService.j
            /* renamed from: a */
            public final void mo462a() {
                try {
                    w.a(xMPushService, w.a(hcVar.b(), hcVar.m612a()));
                } catch (fj e) {
                    com.xiaomi.channel.commonutils.logger.b.a(e);
                    xMPushService.a(10, e);
                }
            }
        });
    }

    private static void a(final XMPushService xMPushService, final hc hcVar, final hf hfVar) {
        xMPushService.a(new XMPushService.j(4) { // from class: com.xiaomi.push.service.u.7
            @Override // com.xiaomi.push.service.XMPushService.j
            public final String a() {
                return "send ack message for clear push message.";
            }

            @Override // com.xiaomi.push.service.XMPushService.j
            /* renamed from: a */
            public final void mo462a() {
                try {
                    gx gxVar = new gx();
                    gxVar.c(gq.CancelPushMessageACK.f569a);
                    gxVar.a(hfVar.m626a());
                    gxVar.a(hfVar.a());
                    gxVar.b(hfVar.b());
                    gxVar.e(hfVar.d());
                    gxVar.a(0L);
                    gxVar.d("success clear push message.");
                    w.a(xMPushService, w.b(hcVar.b(), hcVar.m612a(), gxVar, gg.Notification));
                } catch (fj e) {
                    com.xiaomi.channel.commonutils.logger.b.d("clear push message. ".concat(String.valueOf(e)));
                    xMPushService.a(10, e);
                }
            }
        });
    }

    private static void a(final XMPushService xMPushService, final hc hcVar, final String str) {
        xMPushService.a(new XMPushService.j(4) { // from class: com.xiaomi.push.service.u.5
            @Override // com.xiaomi.push.service.XMPushService.j
            public final String a() {
                return "send app absent ack message for message.";
            }

            @Override // com.xiaomi.push.service.XMPushService.j
            /* renamed from: a */
            public final void mo462a() {
                try {
                    hc a2 = u.a((Context) xMPushService, hcVar);
                    a2.m611a().a("absent_target_package", str);
                    w.a(xMPushService, a2);
                } catch (fj e) {
                    com.xiaomi.channel.commonutils.logger.b.a(e);
                    xMPushService.a(10, e);
                }
            }
        });
    }

    private static void a(final XMPushService xMPushService, final hc hcVar, final String str, final String str2) {
        xMPushService.a(new XMPushService.j(4) { // from class: com.xiaomi.push.service.u.6
            @Override // com.xiaomi.push.service.XMPushService.j
            public final String a() {
                return "send wrong message ack for message.";
            }

            @Override // com.xiaomi.push.service.XMPushService.j
            /* renamed from: a */
            public final void mo462a() {
                try {
                    hc a2 = u.a((Context) xMPushService, hcVar);
                    a2.f690a.a("error", str);
                    a2.f690a.a("reason", str2);
                    w.a(xMPushService, a2);
                } catch (fj e) {
                    com.xiaomi.channel.commonutils.logger.b.a(e);
                    xMPushService.a(10, e);
                }
            }
        });
    }

    public static void a(XMPushService xMPushService, String str, byte[] bArr, Intent intent) {
        du a2;
        String b;
        String m577a;
        int i;
        String str2;
        String str3;
        du a3;
        String b2;
        String b3;
        String m577a2;
        String str4;
        String str5;
        hc a4 = a(bArr);
        gt m611a = a4.m611a();
        hr hrVar = null;
        if (bArr != null) {
            ct.a(a4.b(), xMPushService.getApplicationContext(), null, a4.a(), bArr.length);
        }
        if (c(a4) && a(xMPushService, str)) {
            if (x.e(a4)) {
                du.a(xMPushService.getApplicationContext()).a(a4.b(), x.b(a4), m611a.m577a(), "5");
            }
            c(xMPushService, a4);
            return;
        }
        if (!a(a4) || a(xMPushService, str) || b(a4)) {
            if ((!x.m841a(a4) || !com.xiaomi.push.g.c(xMPushService, a4.f696b)) && !a(xMPushService, intent)) {
                if (!com.xiaomi.push.g.c(xMPushService, a4.f696b)) {
                    if (x.e(a4)) {
                        du.a(xMPushService.getApplicationContext()).b(a4.b(), x.b(a4), m611a.m577a(), "2");
                    }
                    a(xMPushService, a4);
                    return;
                } else {
                    com.xiaomi.channel.commonutils.logger.b.m131a("receive a mipush message, we can see the app, but we can't see the receiver.");
                    if (x.e(a4)) {
                        du.a(xMPushService.getApplicationContext()).b(a4.b(), x.b(a4), m611a.m577a(), "3");
                        return;
                    }
                    return;
                }
            }
            boolean z = false;
            if (gg.Registration == a4.a()) {
                String b4 = a4.b();
                SharedPreferences.Editor edit = xMPushService.getSharedPreferences("pref_registered_pkg_names", 0).edit();
                edit.putString(b4, a4.f692a);
                edit.commit();
                hh a5 = l.a(a4);
                if (a5.a() != 0 || TextUtils.isEmpty(a5.b())) {
                    com.xiaomi.channel.commonutils.logger.b.d("read regSecret failed");
                } else {
                    l.a(xMPushService, b4, a5.b());
                }
                r.a(xMPushService).e(b4);
                r.a(xMPushService).f(b4);
                du.a(xMPushService.getApplicationContext()).a(b4, "E100003", m611a.m577a(), 6003, null);
                if (!TextUtils.isEmpty(m611a.m577a())) {
                    intent.putExtra("messageId", m611a.m577a());
                    intent.putExtra("eventMessageType", 6000);
                }
            }
            if (x.c(a4)) {
                du.a(xMPushService.getApplicationContext()).a(a4.b(), x.b(a4), m611a.m577a(), 1001, System.currentTimeMillis(), null);
                if (!TextUtils.isEmpty(m611a.m577a())) {
                    intent.putExtra("messageId", m611a.m577a());
                    intent.putExtra("eventMessageType", 1000);
                }
            }
            if (x.m845b(a4)) {
                du.a(xMPushService.getApplicationContext()).a(a4.b(), x.b(a4), m611a.m577a(), 2001, System.currentTimeMillis(), null);
                if (!TextUtils.isEmpty(m611a.m577a())) {
                    intent.putExtra("messageId", m611a.m577a());
                    intent.putExtra("eventMessageType", 2000);
                }
            }
            if (x.m841a(a4)) {
                du.a(xMPushService.getApplicationContext()).a(a4.b(), x.b(a4), m611a.m577a(), 3001, System.currentTimeMillis(), null);
                if (!TextUtils.isEmpty(m611a.m577a())) {
                    intent.putExtra("messageId", m611a.m577a());
                    intent.putExtra("eventMessageType", 3000);
                }
            }
            if (m611a != null && !TextUtils.isEmpty(m611a.m585c()) && !TextUtils.isEmpty(m611a.d()) && m611a.f606b != 1 && !x.m840a((Context) xMPushService, a4.f696b, x.m842a(m611a.m578a()))) {
                Map<String, String> map = m611a.f604a;
                String str6 = map != null ? map.get("jobkey") : null;
                if (TextUtils.isEmpty(str6)) {
                    str6 = m611a.m577a();
                }
                if (y.a(xMPushService, a4.f696b, str6)) {
                    du.a(xMPushService.getApplicationContext()).c(a4.b(), x.b(a4), m611a.m577a(), "1:".concat(String.valueOf(str6)));
                    str5 = "drop a duplicate message, key=".concat(String.valueOf(str6));
                } else if (com.xiaomi.push.j.m708a((Context) xMPushService) && v.m833a(a4)) {
                    str5 = "receive pull down message";
                } else {
                    a(xMPushService, a4, bArr);
                    b(xMPushService, a4);
                }
                com.xiaomi.channel.commonutils.logger.b.m131a(str5);
                b(xMPushService, a4);
            } else if (!"com.xiaomi.xmsf".contains(a4.f696b) || a4.m619b() || m611a == null || m611a.m578a() == null || !m611a.m578a().containsKey("ab")) {
                if (a(xMPushService, str, a4, m611a)) {
                    if (m611a != null && !TextUtils.isEmpty(m611a.m577a())) {
                        if (x.m845b(a4)) {
                            a2 = du.a(xMPushService.getApplicationContext());
                            b = a4.b();
                            str3 = x.b(a4);
                            m577a = m611a.m577a();
                            i = 2002;
                            str2 = null;
                        } else {
                            if (x.m841a(a4)) {
                                a3 = du.a(xMPushService.getApplicationContext());
                                b2 = a4.b();
                                b3 = x.b(a4);
                                m577a2 = m611a.m577a();
                                str4 = "7";
                            } else if (x.c(a4)) {
                                a3 = du.a(xMPushService.getApplicationContext());
                                b2 = a4.b();
                                b3 = x.b(a4);
                                m577a2 = m611a.m577a();
                                str4 = "8";
                            } else if (x.d(a4)) {
                                a2 = du.a(xMPushService.getApplicationContext());
                                b = a4.b();
                                m577a = m611a.m577a();
                                i = 6004;
                                str2 = null;
                                str3 = "E100003";
                            }
                            a3.a(b2, b3, m577a2, str4);
                        }
                        a2.a(b, str3, m577a, i, str2);
                    }
                    if (gg.Notification == a4.f689a) {
                        try {
                            hrVar = bc.a(xMPushService, a4);
                            if (hrVar == null) {
                                com.xiaomi.channel.commonutils.logger.b.d("receiving an un-recognized notification message. " + a4.f689a);
                            } else {
                                z = true;
                            }
                        } catch (hv e) {
                            com.xiaomi.channel.commonutils.logger.b.d("receive a message which action string is not valid. ".concat(String.valueOf(e)));
                        }
                        if (z && (hrVar instanceof hf)) {
                            hf hfVar = (hf) hrVar;
                            if (gq.CancelPushMessage.f569a.equals(hfVar.f713d) && hfVar.m627a() != null) {
                                String str7 = hfVar.m627a().get(an.R);
                                int i2 = -2;
                                if (!TextUtils.isEmpty(str7)) {
                                    try {
                                        i2 = Integer.parseInt(str7);
                                    } catch (NumberFormatException e2) {
                                        com.xiaomi.channel.commonutils.logger.b.m131a("parse notifyId from STRING to INT failed: ".concat(String.valueOf(e2)));
                                    }
                                }
                                if (i2 >= -1) {
                                    com.xiaomi.channel.commonutils.logger.b.m131a("try to retract a message by notifyId=".concat(String.valueOf(i2)));
                                    x.a(xMPushService, a4.f696b, i2);
                                } else {
                                    String str8 = hfVar.m627a().get(an.P);
                                    String str9 = hfVar.m627a().get(an.Q);
                                    com.xiaomi.channel.commonutils.logger.b.m131a("try to retract a message by title&description.");
                                    x.a(xMPushService, a4.f696b, str8, str9);
                                }
                                if (m611a != null && m611a.m578a() != null && com.xiaomi.push.j.m708a((Context) xMPushService) && "pulldown".equals(ag.a((Object) m611a.m578a()))) {
                                    v.a(a4);
                                }
                                a(xMPushService, a4, hfVar);
                            } else if (gq.SettingAppNotificationPermission.f569a.equals(hfVar.c())) {
                                if (com.xiaomi.push.j.m708a((Context) xMPushService)) {
                                    v.a(xMPushService, a4, hfVar);
                                }
                            }
                        }
                    }
                    com.xiaomi.channel.commonutils.logger.b.m131a("broadcast passthrough message.");
                    xMPushService.sendBroadcast(intent, w.a(a4.f696b));
                } else {
                    du.a(xMPushService.getApplicationContext()).a(a4.b(), x.b(a4), m611a.m577a(), "9");
                }
            } else {
                b(xMPushService, a4);
                com.xiaomi.channel.commonutils.logger.b.c("receive abtest message. ack it." + m611a.m577a());
            }
            if (a4.a() != gg.UnRegistration || "com.xiaomi.xmsf".equals(xMPushService.getPackageName())) {
                return;
            }
            xMPushService.stopSelf();
            return;
        }
        if (x.e(a4)) {
            du.a(xMPushService.getApplicationContext()).a(a4.b(), x.b(a4), m611a.m577a(), "6");
        }
        d(xMPushService, a4);
    }

    private static void a(XMPushService xMPushService, byte[] bArr, long j) {
        a(xMPushService, bArr, j, (Map<String, String>) null);
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00ad  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static void a(com.xiaomi.push.service.XMPushService r16, byte[] r17, long r18, java.util.Map<java.lang.String, java.lang.String> r20) {
        /*
            Method dump skipped, instructions count: 596
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xiaomi.push.service.u.a(com.xiaomi.push.service.XMPushService, byte[], long, java.util.Map):void");
    }

    private static boolean a(Context context, Intent intent) {
        try {
            List<ResolveInfo> queryBroadcastReceivers = context.getPackageManager().queryBroadcastReceivers(intent, 32);
            if (queryBroadcastReceivers != null) {
                return !queryBroadcastReceivers.isEmpty();
            }
            return false;
        } catch (Exception unused) {
            return true;
        }
    }

    private static boolean a(Context context, String str) {
        Intent intent = new Intent("com.xiaomi.mipush.miui.CLICK_MESSAGE");
        intent.setPackage(str);
        Intent intent2 = new Intent("com.xiaomi.mipush.miui.RECEIVE_MESSAGE");
        intent2.setPackage(str);
        PackageManager packageManager = context.getPackageManager();
        try {
            List<ResolveInfo> queryBroadcastReceivers = packageManager.queryBroadcastReceivers(intent2, 32);
            List<ResolveInfo> queryIntentServices = packageManager.queryIntentServices(intent, 32);
            if (queryBroadcastReceivers.isEmpty()) {
                return !queryIntentServices.isEmpty();
            }
            return true;
        } catch (Exception e) {
            com.xiaomi.channel.commonutils.logger.b.a(e);
            return false;
        }
    }

    public static boolean a(Context context, String str, byte[] bArr) {
        if (!com.xiaomi.push.g.m531a(context, str)) {
            return false;
        }
        Intent intent = new Intent("com.xiaomi.mipush.MESSAGE_ARRIVED");
        intent.putExtra("mipush_payload", bArr);
        intent.setPackage(str);
        try {
            if (context.getPackageManager().queryBroadcastReceivers(intent, 0).isEmpty()) {
                return false;
            }
            com.xiaomi.channel.commonutils.logger.b.m131a("broadcast message arrived.");
            context.sendBroadcast(intent, w.a(str));
            return true;
        } catch (Exception e) {
            com.xiaomi.channel.commonutils.logger.b.m131a("meet error when broadcast message arrived. ".concat(String.valueOf(e)));
            return false;
        }
    }

    private static boolean a(hc hcVar) {
        return "com.xiaomi.xmsf".equals(hcVar.f696b) && hcVar.m611a() != null && hcVar.m611a().m578a() != null && hcVar.m611a().m578a().containsKey("miui_package_name");
    }

    private static boolean a(XMPushService xMPushService, String str, hc hcVar, gt gtVar) {
        boolean z = true;
        if (gtVar != null && gtVar.m578a() != null && gtVar.m578a().containsKey("__check_alive") && gtVar.m578a().containsKey("__awake")) {
            hf hfVar = new hf();
            hfVar.b(hcVar.m612a());
            hfVar.d(str);
            hfVar.c(gq.AwakeSystemApp.f569a);
            hfVar.a(gtVar.m577a());
            hfVar.f708a = new HashMap();
            boolean m531a = com.xiaomi.push.g.m531a(xMPushService.getApplicationContext(), str);
            hfVar.f708a.put("app_running", Boolean.toString(m531a));
            if (!m531a) {
                boolean parseBoolean = Boolean.parseBoolean(gtVar.m578a().get("__awake"));
                hfVar.f708a.put("awaked", Boolean.toString(parseBoolean));
                if (!parseBoolean) {
                    z = false;
                }
            }
            try {
                w.a(xMPushService, w.a(hcVar.b(), hcVar.m612a(), hfVar, gg.Notification));
            } catch (fj e) {
                com.xiaomi.channel.commonutils.logger.b.a(e);
            }
        }
        return z;
    }
}
