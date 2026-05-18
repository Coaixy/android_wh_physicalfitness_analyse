package com.xiaomi.mipush.sdk;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import com.cdo.oaps.ad.wrapper.BaseWrapper;
import com.igexin.assist.sdk.AssistPushConsts;
import com.xiaomi.mipush.sdk.PushMessageHandler;
import com.xiaomi.push.bc;
import com.xiaomi.push.bo;
import com.xiaomi.push.ct;
import com.xiaomi.push.dt;
import com.xiaomi.push.du;
import com.xiaomi.push.ee;
import com.xiaomi.push.gg;
import com.xiaomi.push.gq;
import com.xiaomi.push.gs;
import com.xiaomi.push.gt;
import com.xiaomi.push.gu;
import com.xiaomi.push.gw;
import com.xiaomi.push.gx;
import com.xiaomi.push.hb;
import com.xiaomi.push.hc;
import com.xiaomi.push.hd;
import com.xiaomi.push.he;
import com.xiaomi.push.hf;
import com.xiaomi.push.hh;
import com.xiaomi.push.hj;
import com.xiaomi.push.hl;
import com.xiaomi.push.hn;
import com.xiaomi.push.hp;
import com.xiaomi.push.hq;
import com.xiaomi.push.hr;
import com.xiaomi.push.hv;
import com.xiaomi.push.service.ag;
import com.xiaomi.push.service.ah;
import com.xiaomi.push.service.ai;
import com.xiaomi.push.service.an;
import com.xiaomi.push.service.au;
import com.xiaomi.push.service.x;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.TimeZone;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class t {

    /* renamed from: a, reason: collision with root package name */
    private static t f11831a;

    /* renamed from: a, reason: collision with other field name */
    private static Object f104a = new Object();

    /* renamed from: a, reason: collision with other field name */
    private static Queue<String> f105a;

    /* renamed from: a, reason: collision with other field name */
    private Context f106a;

    /* renamed from: com.xiaomi.mipush.sdk.t$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f11832a;

        static {
            int[] iArr = new int[gg.values().length];
            f11832a = iArr;
            try {
                iArr[gg.SendMessage.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f11832a[gg.Registration.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f11832a[gg.UnRegistration.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f11832a[gg.Subscription.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f11832a[gg.UnSubscription.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f11832a[gg.Command.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f11832a[gg.Notification.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    private t(Context context) {
        Context applicationContext = context.getApplicationContext();
        this.f106a = applicationContext;
        if (applicationContext == null) {
            this.f106a = context;
        }
    }

    public static Intent a(Context context, String str, Map<String, String> map, int i) {
        return x.a(context, str, map, i);
    }

    private void b(gx gxVar) {
        Context context;
        d dVar;
        com.xiaomi.channel.commonutils.logger.b.c("ASSEMBLE_PUSH : " + gxVar.toString());
        String a2 = gxVar.a();
        Map<String, String> m592a = gxVar.m592a();
        if (m592a != null) {
            String str = m592a.get(Constants.ASSEMBLE_PUSH_REG_INFO);
            if (TextUtils.isEmpty(str)) {
                return;
            }
            if (str.contains("brand:" + q.FCM.name())) {
                com.xiaomi.channel.commonutils.logger.b.m131a("ASSEMBLE_PUSH : receive fcm token sync ack");
                context = this.f106a;
                dVar = d.ASSEMBLE_PUSH_FCM;
            } else {
                StringBuilder sb = new StringBuilder("brand:");
                q qVar = q.HUAWEI;
                sb.append(qVar.name());
                if (!str.contains(sb.toString())) {
                    if (!str.contains("channel:" + qVar.name())) {
                        StringBuilder sb2 = new StringBuilder("brand:");
                        q qVar2 = q.OPPO;
                        sb2.append(qVar2.name());
                        if (!str.contains(sb2.toString())) {
                            if (!str.contains("channel:" + qVar2.name())) {
                                StringBuilder sb3 = new StringBuilder("brand:");
                                q qVar3 = q.VIVO;
                                sb3.append(qVar3.name());
                                if (!str.contains(sb3.toString())) {
                                    if (!str.contains("channel:" + qVar3.name())) {
                                        return;
                                    }
                                }
                                com.xiaomi.channel.commonutils.logger.b.m131a("ASSEMBLE_PUSH : receive FTOS token sync ack");
                                Context context2 = this.f106a;
                                d dVar2 = d.ASSEMBLE_PUSH_FTOS;
                                f.b(context2, dVar2, str);
                                a(a2, gxVar.f647a, dVar2);
                                return;
                            }
                        }
                        com.xiaomi.channel.commonutils.logger.b.m131a("ASSEMBLE_PUSH : receive COS token sync ack");
                        context = this.f106a;
                        dVar = d.ASSEMBLE_PUSH_COS;
                    }
                }
                com.xiaomi.channel.commonutils.logger.b.m131a("ASSEMBLE_PUSH : receive hw token sync ack");
                context = this.f106a;
                dVar = d.ASSEMBLE_PUSH_HUAWEI;
            }
            f.b(context, dVar, str);
            a(a2, gxVar.f647a, dVar);
        }
    }

    private void b(hc hcVar) {
        gt m611a = hcVar.m611a();
        if (m611a != null) {
            m611a = au.a(m611a.m576a());
        }
        gw gwVar = new gw();
        gwVar.b(hcVar.m612a());
        gwVar.a(m611a.m577a());
        gwVar.a(m611a.m575a());
        if (!TextUtils.isEmpty(m611a.m582b())) {
            gwVar.c(m611a.m582b());
        }
        gwVar.a(hq.a(this.f106a, hcVar));
        u.a(this.f106a).a((u) gwVar, gg.AckMessage, false, m611a);
    }

    public PushMessageHandler.a a(Intent intent) {
        String str;
        du a2;
        String packageName;
        String str2;
        du a3;
        String packageName2;
        String format;
        String action = intent.getAction();
        com.xiaomi.channel.commonutils.logger.b.m131a("receive an intent from server, action=".concat(String.valueOf(action)));
        String stringExtra = intent.getStringExtra("mrt");
        if (stringExtra == null) {
            stringExtra = Long.toString(System.currentTimeMillis());
        }
        String stringExtra2 = intent.getStringExtra("messageId");
        int intExtra = intent.getIntExtra("eventMessageType", -1);
        if ("com.xiaomi.mipush.RECEIVE_MESSAGE".equals(action)) {
            byte[] byteArrayExtra = intent.getByteArrayExtra("mipush_payload");
            boolean booleanExtra = intent.getBooleanExtra("mipush_notified", false);
            if (byteArrayExtra == null) {
                com.xiaomi.channel.commonutils.logger.b.d("receiving an empty message, drop");
                du.a(this.f106a).a(this.f106a.getPackageName(), intent, "12");
                return null;
            }
            hc hcVar = new hc();
            try {
                hq.a(hcVar, byteArrayExtra);
                b m158a = b.m158a(this.f106a);
                gt m611a = hcVar.m611a();
                gg a4 = hcVar.a();
                gg ggVar = gg.SendMessage;
                if (a4 == ggVar && m611a != null && !m158a.m169e() && !booleanExtra) {
                    m611a.a("mrt", stringExtra);
                    m611a.a("mat", Long.toString(System.currentTimeMillis()));
                    if (m190a(hcVar)) {
                        com.xiaomi.channel.commonutils.logger.b.b("this is a mina's message, ack later");
                        m611a.a(Constants.EXTRA_KEY_HYBRID_MESSAGE_TS, String.valueOf(m611a.m575a()));
                        m611a.a(Constants.EXTRA_KEY_HYBRID_DEVICE_STATUS, String.valueOf((int) hq.a(this.f106a, hcVar)));
                    } else {
                        b(hcVar);
                    }
                }
                if (hcVar.a() == ggVar && !hcVar.m619b()) {
                    if (x.m841a(hcVar)) {
                        com.xiaomi.channel.commonutils.logger.b.m131a(String.format("drop an un-encrypted wake-up messages. %1$s, %2$s", hcVar.b(), m611a != null ? m611a.m577a() : ""));
                        a3 = du.a(this.f106a);
                        packageName2 = this.f106a.getPackageName();
                        format = String.format("13: %1$s", hcVar.b());
                    } else {
                        com.xiaomi.channel.commonutils.logger.b.m131a(String.format("drop an un-encrypted messages. %1$s, %2$s", hcVar.b(), m611a != null ? m611a.m577a() : ""));
                        a3 = du.a(this.f106a);
                        packageName2 = this.f106a.getPackageName();
                        format = String.format("14: %1$s", hcVar.b());
                    }
                    a3.a(packageName2, intent, format);
                    j.a(this.f106a, hcVar, intent, booleanExtra);
                    return null;
                }
                if (hcVar.a() == ggVar && hcVar.m619b() && x.m841a(hcVar) && (!booleanExtra || m611a == null || m611a.m578a() == null || !m611a.m578a().containsKey("notify_effect"))) {
                    com.xiaomi.channel.commonutils.logger.b.m131a(String.format("drop a wake-up messages which not has 'notify_effect' attr. %1$s, %2$s", hcVar.b(), m611a != null ? m611a.m577a() : ""));
                    du.a(this.f106a).a(this.f106a.getPackageName(), intent, String.format("25: %1$s", hcVar.b()));
                    j.b(this.f106a, hcVar, intent, booleanExtra);
                    return null;
                }
                if (m158a.m167c() || hcVar.f689a == gg.Registration) {
                    if (!m158a.m167c() || !m158a.m170f()) {
                        return a(hcVar, booleanExtra, byteArrayExtra, stringExtra2, intExtra, intent);
                    }
                    if (hcVar.f689a != gg.UnRegistration) {
                        j.f(this.f106a, hcVar, intent, booleanExtra);
                        MiPushClient.unregisterPush(this.f106a);
                    } else if (hcVar.m619b()) {
                        m158a.m160a();
                        MiPushClient.clearExtras(this.f106a);
                        PushMessageHandler.a();
                    } else {
                        com.xiaomi.channel.commonutils.logger.b.d("receiving an un-encrypt unregistration message");
                    }
                } else {
                    if (x.m841a(hcVar)) {
                        return a(hcVar, booleanExtra, byteArrayExtra, stringExtra2, intExtra, intent);
                    }
                    j.f(this.f106a, hcVar, intent, booleanExtra);
                    boolean m168d = m158a.m168d();
                    com.xiaomi.channel.commonutils.logger.b.d("receive message without registration. need re-register!registered?".concat(String.valueOf(m168d)));
                    du.a(this.f106a).a(this.f106a.getPackageName(), intent, "15");
                    if (m168d) {
                        a();
                    }
                }
            } catch (hv e) {
                e = e;
                a2 = du.a(this.f106a);
                packageName = this.f106a.getPackageName();
                str2 = "16";
                a2.a(packageName, intent, str2);
                com.xiaomi.channel.commonutils.logger.b.a(e);
                return null;
            } catch (Exception e2) {
                e = e2;
                a2 = du.a(this.f106a);
                packageName = this.f106a.getPackageName();
                str2 = "17";
                a2.a(packageName, intent, str2);
                com.xiaomi.channel.commonutils.logger.b.a(e);
                return null;
            }
        } else {
            if ("com.xiaomi.mipush.ERROR".equals(action)) {
                MiPushCommandMessage miPushCommandMessage = new MiPushCommandMessage();
                hc hcVar2 = new hc();
                try {
                    byte[] byteArrayExtra2 = intent.getByteArrayExtra("mipush_payload");
                    if (byteArrayExtra2 != null) {
                        hq.a(hcVar2, byteArrayExtra2);
                    }
                } catch (hv unused) {
                }
                miPushCommandMessage.setCommand(String.valueOf(hcVar2.a()));
                miPushCommandMessage.setResultCode(intent.getIntExtra("mipush_error_code", 0));
                miPushCommandMessage.setReason(intent.getStringExtra("mipush_error_msg"));
                com.xiaomi.channel.commonutils.logger.b.d("receive a error message. code = " + intent.getIntExtra("mipush_error_code", 0) + ", msg= " + intent.getStringExtra("mipush_error_msg"));
                return miPushCommandMessage;
            }
            if ("com.xiaomi.mipush.MESSAGE_ARRIVED".equals(action)) {
                byte[] byteArrayExtra3 = intent.getByteArrayExtra("mipush_payload");
                if (byteArrayExtra3 == null) {
                    com.xiaomi.channel.commonutils.logger.b.d("message arrived: receiving an empty message, drop");
                    return null;
                }
                hc hcVar3 = new hc();
                try {
                    hq.a(hcVar3, byteArrayExtra3);
                    b m158a2 = b.m158a(this.f106a);
                    if (x.m841a(hcVar3)) {
                        str = "message arrived: receive ignore reg message, ignore!";
                    } else if (!m158a2.m167c()) {
                        str = "message arrived: receive message without registration. need unregister or re-register!";
                    } else {
                        if (!m158a2.m167c() || !m158a2.m170f()) {
                            return a(hcVar3, byteArrayExtra3);
                        }
                        str = "message arrived: app info is invalidated";
                    }
                    com.xiaomi.channel.commonutils.logger.b.d(str);
                } catch (Exception e3) {
                    com.xiaomi.channel.commonutils.logger.b.d("fail to deal with arrived message. ".concat(String.valueOf(e3)));
                }
            }
        }
        return null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    private PushMessageHandler.a a(hc hcVar, boolean z, byte[] bArr, String str, int i, Intent intent) {
        du a2;
        String packageName;
        String m440a;
        String str2;
        String str3;
        String str4;
        MiPushMessage miPushMessage;
        boolean z2;
        boolean z3;
        du a3;
        String packageName2;
        String m440a2;
        int i2;
        String str5;
        ArrayList arrayList = null;
        try {
            hr a4 = r.a(this.f106a, hcVar);
            if (a4 == null) {
                com.xiaomi.channel.commonutils.logger.b.d("receiving an un-recognized message. " + hcVar.f689a);
                du.a(this.f106a).b(this.f106a.getPackageName(), dt.m440a(i), str, "18");
                j.c(this.f106a, hcVar, intent, z);
                return null;
            }
            gg a5 = hcVar.a();
            com.xiaomi.channel.commonutils.logger.b.m133a("processing a message, action=", a5, ", hasNotified=", Boolean.valueOf(z));
            switch (AnonymousClass1.f11832a[a5.ordinal()]) {
                case 1:
                    if (!hcVar.m619b()) {
                        com.xiaomi.channel.commonutils.logger.b.d("receiving an un-encrypt message(SendMessage).");
                        return null;
                    }
                    if (b.m158a(this.f106a).m169e() && !z) {
                        com.xiaomi.channel.commonutils.logger.b.m131a("receive a message in pause state. drop it");
                        du.a(this.f106a).a(this.f106a.getPackageName(), dt.m440a(i), str, "12");
                        return null;
                    }
                    hj hjVar = (hj) a4;
                    gs a6 = hjVar.a();
                    if (a6 == null) {
                        com.xiaomi.channel.commonutils.logger.b.d("receive an empty message without push content, drop it");
                        du.a(this.f106a).b(this.f106a.getPackageName(), dt.m440a(i), str, "22");
                        j.d(this.f106a, hcVar, intent, z);
                        return null;
                    }
                    int intExtra = intent.getIntExtra("notification_click_button", 0);
                    if (z) {
                        if (x.m841a(hcVar)) {
                            MiPushClient.reportIgnoreRegMessageClicked(this.f106a, a6.m569a(), hcVar.m611a(), hcVar.f696b, a6.b());
                        } else {
                            gt gtVar = hcVar.m611a() != null ? new gt(hcVar.m611a()) : new gt();
                            if (gtVar.m578a() == null) {
                                gtVar.a(new HashMap());
                            }
                            gtVar.m578a().put("notification_click_button", String.valueOf(intExtra));
                            MiPushClient.reportMessageClicked(this.f106a, a6.m569a(), gtVar, a6.b());
                        }
                    }
                    if (!z) {
                        if (!TextUtils.isEmpty(hjVar.d()) && MiPushClient.aliasSetTime(this.f106a, hjVar.d()) < 0) {
                            MiPushClient.addAlias(this.f106a, hjVar.d());
                        } else if (!TextUtils.isEmpty(hjVar.c()) && MiPushClient.topicSubscribedTime(this.f106a, hjVar.c()) < 0) {
                            MiPushClient.addTopic(this.f106a, hjVar.c());
                        }
                    }
                    gt gtVar2 = hcVar.f690a;
                    if (gtVar2 == null || gtVar2.m578a() == null) {
                        str3 = null;
                        str4 = null;
                    } else {
                        str3 = hcVar.f690a.f604a.get("jobkey");
                        str4 = str3;
                    }
                    if (TextUtils.isEmpty(str3)) {
                        str3 = a6.m569a();
                    }
                    if (z || !m189a(this.f106a, str3)) {
                        MiPushMessage generateMessage = PushMessageHelper.generateMessage(hjVar, hcVar.m611a(), z);
                        if (generateMessage.getPassThrough() == 0 && !z && x.m842a(generateMessage.getExtra())) {
                            x.m837a(this.f106a, hcVar, bArr);
                            return null;
                        }
                        String a7 = x.a(generateMessage.getExtra(), intExtra);
                        com.xiaomi.channel.commonutils.logger.b.m133a("receive a message, msgid=", a6.m569a(), ", jobkey=", str3, ", btn=", Integer.valueOf(intExtra), ", typeId=", a7, ", hasNotified=", Boolean.valueOf(z));
                        if (z && generateMessage.getExtra() != null && !TextUtils.isEmpty(a7)) {
                            Map<String, String> extra = generateMessage.getExtra();
                            if (intExtra != 0 && hcVar.m611a() != null) {
                                u.a(this.f106a).a(hcVar.m611a().c(), intExtra);
                            }
                            if (x.m841a(hcVar)) {
                                Intent a8 = a(this.f106a, hcVar.f696b, extra, intExtra);
                                if (a8 == null) {
                                    j.e(this.f106a, hcVar, intent, true);
                                    com.xiaomi.channel.commonutils.logger.b.m131a("Getting Intent fail from ignore reg message. ");
                                    du.a(this.f106a).b(this.f106a.getPackageName(), dt.m440a(i), str, "23");
                                    return null;
                                }
                                a8.putExtra("eventMessageType", i);
                                a8.putExtra("messageId", str);
                                a8.putExtra("jobkey", str4);
                                Bundle extras = a8.getExtras();
                                if (a(extras, "pushTargetComponent")) {
                                    z3 = true;
                                } else {
                                    z3 = true;
                                    a8.putExtra("pushTargetComponent", true);
                                }
                                if (!a(extras, "mipush_notified")) {
                                    a8.putExtra("mipush_notified", z3);
                                }
                                String c = a6.c();
                                if (!TextUtils.isEmpty(c)) {
                                    a8.putExtra(AssistPushConsts.MSG_TYPE_PAYLOAD, c);
                                }
                                long currentTimeMillis = System.currentTimeMillis();
                                this.f106a.startActivity(a8);
                                j.a(this.f106a, hcVar, intent, currentTimeMillis);
                                du.a(this.f106a).a(this.f106a.getPackageName(), dt.m440a(i), str, 3006, a7);
                                com.xiaomi.channel.commonutils.logger.b.m132a("PushMessageProcessor", "start business activity succ");
                            } else {
                                Context context = this.f106a;
                                Intent a9 = a(context, context.getPackageName(), extra, intExtra);
                                if (a9 != null) {
                                    if (!a7.equals(an.c)) {
                                        a9.putExtra(PushMessageHelper.KEY_MESSAGE, generateMessage);
                                        a9.putExtra("eventMessageType", i);
                                        a9.putExtra("messageId", str);
                                        a9.putExtra("jobkey", str4);
                                        Bundle extras2 = a9.getExtras();
                                        if (a(extras2, "pushTargetComponent")) {
                                            z2 = true;
                                        } else {
                                            z2 = true;
                                            a9.putExtra("pushTargetComponent", true);
                                        }
                                        if (!a(extras2, "mipush_notified")) {
                                            a9.putExtra("mipush_notified", z2);
                                        }
                                    }
                                    long currentTimeMillis2 = System.currentTimeMillis();
                                    this.f106a.startActivity(a9);
                                    j.a(this.f106a, hcVar, intent, currentTimeMillis2);
                                    com.xiaomi.channel.commonutils.logger.b.m132a("PushMessageProcessor", "start activity succ");
                                    du.a(this.f106a).a(this.f106a.getPackageName(), dt.m440a(i), str, 1006, a7);
                                    if (a7.equals(an.c)) {
                                        du.a(this.f106a).a(this.f106a.getPackageName(), dt.m440a(i), str, "13");
                                    }
                                } else {
                                    j.e(this.f106a, hcVar, intent, true);
                                    com.xiaomi.channel.commonutils.logger.b.d("PushMessageProcessor", "missing target intent for message: " + a6.m569a() + ", typeId=" + a7);
                                }
                            }
                            com.xiaomi.channel.commonutils.logger.b.m132a("PushMessageProcessor", "pre-def msg process done.");
                            return null;
                        }
                        miPushMessage = generateMessage;
                    } else {
                        com.xiaomi.channel.commonutils.logger.b.m131a("drop a duplicate message, key=".concat(String.valueOf(str3)));
                        du.a(this.f106a).c(this.f106a.getPackageName(), dt.m440a(i), str, "2:".concat(String.valueOf(str3)));
                        miPushMessage = null;
                    }
                    if (hcVar.m611a() == null && !z) {
                        a(hjVar, hcVar);
                    }
                    return miPushMessage;
                case 2:
                    hh hhVar = (hh) a4;
                    String str6 = b.m158a(this.f106a).f82a;
                    if (TextUtils.isEmpty(str6) || !TextUtils.equals(str6, hhVar.m641a())) {
                        com.xiaomi.channel.commonutils.logger.b.m131a("bad Registration result:");
                        du.a(this.f106a).b(this.f106a.getPackageName(), dt.m440a(i), str, "21");
                        return null;
                    }
                    long m199a = u.a(this.f106a).m199a();
                    if (m199a <= 0 || SystemClock.elapsedRealtime() - m199a <= 900000) {
                        b.m158a(this.f106a).f82a = null;
                        if (hhVar.f752a == 0) {
                            b.m158a(this.f106a).b(hhVar.f764e, hhVar.f765f, hhVar.f771l);
                            FCMPushHelper.persistIfXmsfSupDecrypt(this.f106a);
                            a3 = du.a(this.f106a);
                            packageName2 = this.f106a.getPackageName();
                            m440a2 = dt.m440a(i);
                            i2 = 6006;
                            str5 = "1";
                        } else {
                            a3 = du.a(this.f106a);
                            packageName2 = this.f106a.getPackageName();
                            m440a2 = dt.m440a(i);
                            i2 = 6006;
                            str5 = "2";
                        }
                        a3.a(packageName2, m440a2, str, i2, str5);
                        if (!TextUtils.isEmpty(hhVar.f764e)) {
                            arrayList = new ArrayList();
                            arrayList.add(hhVar.f764e);
                        }
                        MiPushCommandMessage generateCommandMessage = PushMessageHelper.generateCommandMessage(ee.COMMAND_REGISTER.f396a, arrayList, hhVar.f752a, hhVar.f763d, null, hhVar.m642a());
                        u.a(this.f106a).m208d();
                        return generateCommandMessage;
                    }
                    com.xiaomi.channel.commonutils.logger.b.m131a("The received registration result has expired.");
                    du.a(this.f106a).b(this.f106a.getPackageName(), dt.m440a(i), str, com.tencent.connect.common.Constants.VIA_REPORT_TYPE_CHAT_VIDEO);
                    return null;
                case 3:
                    if (!hcVar.m619b()) {
                        com.xiaomi.channel.commonutils.logger.b.d("receiving an un-encrypt message(UnRegistration).");
                        return null;
                    }
                    if (((hn) a4).f830a == 0) {
                        b.m158a(this.f106a).m160a();
                        MiPushClient.clearExtras(this.f106a);
                    }
                    PushMessageHandler.a();
                    return null;
                case 4:
                    hl hlVar = (hl) a4;
                    if (hlVar.f805a == 0) {
                        MiPushClient.addTopic(this.f106a, hlVar.b());
                    }
                    if (!TextUtils.isEmpty(hlVar.b())) {
                        arrayList = new ArrayList();
                        arrayList.add(hlVar.b());
                    }
                    StringBuilder sb = new StringBuilder("resp-cmd:");
                    ee eeVar = ee.COMMAND_SUBSCRIBE_TOPIC;
                    sb.append(eeVar);
                    sb.append(", ");
                    sb.append(hlVar.a());
                    com.xiaomi.channel.commonutils.logger.b.e(sb.toString());
                    return PushMessageHelper.generateCommandMessage(eeVar.f396a, arrayList, hlVar.f805a, hlVar.f811d, hlVar.c(), null);
                case 5:
                    hp hpVar = (hp) a4;
                    if (hpVar.f850a == 0) {
                        MiPushClient.removeTopic(this.f106a, hpVar.b());
                    }
                    if (!TextUtils.isEmpty(hpVar.b())) {
                        arrayList = new ArrayList();
                        arrayList.add(hpVar.b());
                    }
                    StringBuilder sb2 = new StringBuilder("resp-cmd:");
                    ee eeVar2 = ee.COMMAND_UNSUBSCRIBE_TOPIC;
                    sb2.append(eeVar2);
                    sb2.append(", ");
                    sb2.append(hpVar.a());
                    com.xiaomi.channel.commonutils.logger.b.e(sb2.toString());
                    return PushMessageHelper.generateCommandMessage(eeVar2.f396a, arrayList, hpVar.f850a, hpVar.f856d, hpVar.c(), null);
                case 6:
                    ct.a(this.f106a.getPackageName(), this.f106a, a4, gg.Command, bArr.length);
                    hb hbVar = (hb) a4;
                    String b = hbVar.b();
                    List<String> m605a = hbVar.m605a();
                    if (hbVar.f677a == 0) {
                        if (TextUtils.equals(b, ee.COMMAND_SET_ACCEPT_TIME.f396a) && m605a != null && m605a.size() > 1) {
                            MiPushClient.addAcceptTime(this.f106a, m605a.get(0), m605a.get(1));
                            if (!"00:00".equals(m605a.get(0)) || !"00:00".equals(m605a.get(1))) {
                                b.m158a(this.f106a).a(false);
                            } else {
                                b.m158a(this.f106a).a(true);
                            }
                            m605a = a(TimeZone.getTimeZone("GMT+08"), TimeZone.getDefault(), m605a);
                        } else if (TextUtils.equals(b, ee.COMMAND_SET_ALIAS.f396a) && m605a != null && m605a.size() > 0) {
                            MiPushClient.addAlias(this.f106a, m605a.get(0));
                        } else if (TextUtils.equals(b, ee.COMMAND_UNSET_ALIAS.f396a) && m605a != null && m605a.size() > 0) {
                            MiPushClient.removeAlias(this.f106a, m605a.get(0));
                        } else if (TextUtils.equals(b, ee.COMMAND_SET_ACCOUNT.f396a) && m605a != null && m605a.size() > 0) {
                            MiPushClient.addAccount(this.f106a, m605a.get(0));
                        } else if (TextUtils.equals(b, ee.COMMAND_UNSET_ACCOUNT.f396a) && m605a != null && m605a.size() > 0) {
                            MiPushClient.removeAccount(this.f106a, m605a.get(0));
                        } else if (TextUtils.equals(b, ee.COMMAND_CHK_VDEVID.f396a)) {
                            return null;
                        }
                    }
                    List<String> list = m605a;
                    com.xiaomi.channel.commonutils.logger.b.e("resp-cmd:" + b + ", " + hbVar.a());
                    return PushMessageHelper.generateCommandMessage(b, list, hbVar.f677a, hbVar.f685d, hbVar.c(), null);
                case 7:
                    ct.a(this.f106a.getPackageName(), this.f106a, a4, gg.Notification, bArr.length);
                    if (a4 instanceof gx) {
                        gx gxVar = (gx) a4;
                        String a10 = gxVar.a();
                        com.xiaomi.channel.commonutils.logger.b.e("resp-type:" + gxVar.b() + ", code:" + gxVar.f647a + ", " + a10);
                        if (gq.DisablePushMessage.f569a.equalsIgnoreCase(gxVar.f654d)) {
                            if (gxVar.f647a == 0) {
                                synchronized (p.class) {
                                    try {
                                        if (p.a(this.f106a).m188a(a10)) {
                                            p.a(this.f106a).c(a10);
                                            p a11 = p.a(this.f106a);
                                            v vVar = v.DISABLE_PUSH;
                                            if ("syncing".equals(a11.a(vVar))) {
                                                p.a(this.f106a).a(vVar, "synced");
                                                MiPushClient.clearNotification(this.f106a);
                                                MiPushClient.clearLocalNotificationType(this.f106a);
                                                PushMessageHandler.a();
                                                u.a(this.f106a).m205b();
                                            }
                                        }
                                    } finally {
                                    }
                                }
                            } else if ("syncing".equals(p.a(this.f106a).a(v.DISABLE_PUSH))) {
                                synchronized (p.class) {
                                    try {
                                        if (p.a(this.f106a).m188a(a10)) {
                                            if (p.a(this.f106a).a(a10) < 10) {
                                                p.a(this.f106a).b(a10);
                                                u.a(this.f106a).a(true, a10);
                                            } else {
                                                p.a(this.f106a).c(a10);
                                            }
                                        }
                                    } finally {
                                    }
                                }
                            }
                        } else if (gq.EnablePushMessage.f569a.equalsIgnoreCase(gxVar.f654d)) {
                            if (gxVar.f647a == 0) {
                                synchronized (p.class) {
                                    try {
                                        if (p.a(this.f106a).m188a(a10)) {
                                            p.a(this.f106a).c(a10);
                                            p a12 = p.a(this.f106a);
                                            v vVar2 = v.ENABLE_PUSH;
                                            if ("syncing".equals(a12.a(vVar2))) {
                                                p.a(this.f106a).a(vVar2, "synced");
                                            }
                                        }
                                    } finally {
                                    }
                                }
                            } else if ("syncing".equals(p.a(this.f106a).a(v.ENABLE_PUSH))) {
                                synchronized (p.class) {
                                    try {
                                        if (p.a(this.f106a).m188a(a10)) {
                                            if (p.a(this.f106a).a(a10) < 10) {
                                                p.a(this.f106a).b(a10);
                                                u.a(this.f106a).a(false, a10);
                                            } else {
                                                p.a(this.f106a).c(a10);
                                            }
                                        }
                                    } finally {
                                    }
                                }
                            }
                        } else if (gq.ThirdPartyRegUpdate.f569a.equalsIgnoreCase(gxVar.f654d)) {
                            b(gxVar);
                        } else if (gq.UploadTinyData.f569a.equalsIgnoreCase(gxVar.f654d)) {
                            a(gxVar);
                        }
                        p.a(this.f106a).c(a10);
                    } else if (a4 instanceof hf) {
                        hf hfVar = (hf) a4;
                        if ("registration id expired".equalsIgnoreCase(hfVar.f713d)) {
                            List<String> allAlias = MiPushClient.getAllAlias(this.f106a);
                            List<String> allTopic = MiPushClient.getAllTopic(this.f106a);
                            List<String> allUserAccount = MiPushClient.getAllUserAccount(this.f106a);
                            String acceptTime = MiPushClient.getAcceptTime(this.f106a);
                            com.xiaomi.channel.commonutils.logger.b.e("resp-type:" + hfVar.f713d + ", " + hfVar.m626a());
                            MiPushClient.reInitialize(this.f106a, gu.RegIdExpired);
                            for (String str7 : allAlias) {
                                MiPushClient.removeAlias(this.f106a, str7);
                                MiPushClient.setAlias(this.f106a, str7, null);
                            }
                            for (String str8 : allTopic) {
                                MiPushClient.removeTopic(this.f106a, str8);
                                MiPushClient.subscribe(this.f106a, str8, null);
                            }
                            for (String str9 : allUserAccount) {
                                MiPushClient.removeAccount(this.f106a, str9);
                                MiPushClient.setUserAccount(this.f106a, str9, null);
                            }
                            String[] split = acceptTime.split(",");
                            if (split.length == 2) {
                                MiPushClient.removeAcceptTime(this.f106a);
                                MiPushClient.addAcceptTime(this.f106a, split[0], split[1]);
                            }
                        } else if (!gq.ClientInfoUpdateOk.f569a.equalsIgnoreCase(hfVar.f713d)) {
                            try {
                                if (gq.NormalClientConfigUpdate.f569a.equalsIgnoreCase(hfVar.f713d)) {
                                    he heVar = new he();
                                    hq.a(heVar, hfVar.m632a());
                                    ai.a(ah.a(this.f106a), heVar);
                                } else if (gq.CustomClientConfigUpdate.f569a.equalsIgnoreCase(hfVar.f713d)) {
                                    hd hdVar = new hd();
                                    hq.a(hdVar, hfVar.m632a());
                                    ai.a(ah.a(this.f106a), hdVar);
                                } else if (gq.SyncInfoResult.f569a.equalsIgnoreCase(hfVar.f713d)) {
                                    w.a(this.f106a, hfVar);
                                } else if (gq.ForceSync.f569a.equalsIgnoreCase(hfVar.f713d)) {
                                    com.xiaomi.channel.commonutils.logger.b.m131a("receive force sync notification");
                                    w.a(this.f106a, false);
                                } else if (gq.CancelPushMessage.f569a.equals(hfVar.f713d)) {
                                    com.xiaomi.channel.commonutils.logger.b.e("resp-type:" + hfVar.f713d + ", " + hfVar.m626a());
                                    if (hfVar.m627a() != null) {
                                        int i3 = -2;
                                        if (hfVar.m627a().containsKey(an.R)) {
                                            String str10 = hfVar.m627a().get(an.R);
                                            if (!TextUtils.isEmpty(str10)) {
                                                try {
                                                    i3 = Integer.parseInt(str10);
                                                } catch (NumberFormatException e) {
                                                    e.printStackTrace();
                                                }
                                            }
                                        }
                                        if (i3 >= -1) {
                                            MiPushClient.clearNotification(this.f106a, i3);
                                        } else {
                                            MiPushClient.clearNotification(this.f106a, hfVar.m627a().containsKey(an.P) ? hfVar.m627a().get(an.P) : "", hfVar.m627a().containsKey(an.Q) ? hfVar.m627a().get(an.Q) : "");
                                        }
                                    }
                                    a(hfVar);
                                } else {
                                    try {
                                        if (gq.HybridRegisterResult.f569a.equals(hfVar.f713d)) {
                                            hh hhVar2 = new hh();
                                            hq.a(hhVar2, hfVar.m632a());
                                            MiPushClient4Hybrid.onReceiveRegisterResult(this.f106a, hhVar2);
                                        } else if (gq.HybridUnregisterResult.f569a.equals(hfVar.f713d)) {
                                            hn hnVar = new hn();
                                            hq.a(hnVar, hfVar.m632a());
                                            MiPushClient4Hybrid.onReceiveUnregisterResult(this.f106a, hnVar);
                                        } else if (!gq.PushLogUpload.f569a.equals(hfVar.f713d)) {
                                            if (gq.DetectAppAlive.f569a.equals(hfVar.f713d)) {
                                                com.xiaomi.channel.commonutils.logger.b.b("receive detect msg");
                                                b(hfVar);
                                            } else if (com.xiaomi.push.service.g.a(hfVar)) {
                                                com.xiaomi.channel.commonutils.logger.b.b("receive notification handle by cpra");
                                            }
                                        }
                                    } catch (hv e2) {
                                        com.xiaomi.channel.commonutils.logger.b.a(e2);
                                    }
                                }
                            } catch (hv unused) {
                            }
                        } else if (hfVar.m627a() != null && hfVar.m627a().containsKey("app_version")) {
                            b.m158a(this.f106a).m161a(hfVar.m627a().get("app_version"));
                        }
                    }
                    return null;
                default:
                    return null;
            }
        } catch (l e3) {
            com.xiaomi.channel.commonutils.logger.b.a(e3);
            a(hcVar);
            a2 = du.a(this.f106a);
            packageName = this.f106a.getPackageName();
            m440a = dt.m440a(i);
            str2 = "19";
            a2.b(packageName, m440a, str, str2);
            j.c(this.f106a, hcVar, intent, z);
            return null;
        } catch (hv e4) {
            com.xiaomi.channel.commonutils.logger.b.a(e4);
            com.xiaomi.channel.commonutils.logger.b.d("receive a message which action string is not valid. is the reg expired?");
            a2 = du.a(this.f106a);
            packageName = this.f106a.getPackageName();
            m440a = dt.m440a(i);
            str2 = BaseWrapper.ENTER_ID_SYSTEM_HELPER;
            a2.b(packageName, m440a, str, str2);
            j.c(this.f106a, hcVar, intent, z);
            return null;
        }
    }

    private void b(hf hfVar) {
        Map<String, String> m627a = hfVar.m627a();
        if (m627a == null) {
            com.xiaomi.channel.commonutils.logger.b.m131a("detect failed because null");
            return;
        }
        String str = (String) ag.a(m627a, "pkgList", (Object) null);
        if (TextUtils.isEmpty(str)) {
            com.xiaomi.channel.commonutils.logger.b.m131a("detect failed because empty");
            return;
        }
        Map<String, String> m530a = com.xiaomi.push.g.m530a(this.f106a, str);
        if (m530a == null) {
            com.xiaomi.channel.commonutils.logger.b.m131a("detect failed because get status illegal");
            return;
        }
        String str2 = m530a.get("alive");
        String str3 = m530a.get("notAlive");
        if (TextUtils.isEmpty(str2)) {
            com.xiaomi.channel.commonutils.logger.b.b("detect failed because no alive process");
            return;
        }
        hf hfVar2 = new hf();
        hfVar2.a(hfVar.m626a());
        hfVar2.b(hfVar.b());
        hfVar2.d(hfVar.d());
        hfVar2.c(gq.DetectAppAliveResult.f569a);
        HashMap hashMap = new HashMap();
        hfVar2.f708a = hashMap;
        hashMap.put("alive", str2);
        if (Boolean.parseBoolean((String) ag.a(m627a, "reportNotAliveApp", "false")) && !TextUtils.isEmpty(str3)) {
            hfVar2.f708a.put("notAlive", str3);
        }
        u.a(this.f106a).a((u) hfVar2, gg.Notification, false, (gt) null);
    }

    private PushMessageHandler.a a(hc hcVar, byte[] bArr) {
        String str;
        hr a2;
        String str2 = null;
        try {
            a2 = r.a(this.f106a, hcVar);
        } catch (l e) {
            com.xiaomi.channel.commonutils.logger.b.a(e);
            str = "message arrived: receive a message but decrypt failed. report when click.";
        } catch (hv e2) {
            com.xiaomi.channel.commonutils.logger.b.a(e2);
            str = "message arrived: receive a message which action string is not valid. is the reg expired?";
        }
        if (a2 == null) {
            com.xiaomi.channel.commonutils.logger.b.d("message arrived: receiving an un-recognized message. " + hcVar.f689a);
            return null;
        }
        gg a3 = hcVar.a();
        com.xiaomi.channel.commonutils.logger.b.m131a("message arrived: processing an arrived message, action=".concat(String.valueOf(a3)));
        if (AnonymousClass1.f11832a[a3.ordinal()] != 1) {
            return null;
        }
        if (hcVar.m619b()) {
            hj hjVar = (hj) a2;
            gs a4 = hjVar.a();
            if (a4 != null) {
                gt gtVar = hcVar.f690a;
                if (gtVar != null && gtVar.m578a() != null) {
                    str2 = hcVar.f690a.f604a.get("jobkey");
                }
                MiPushMessage generateMessage = PushMessageHelper.generateMessage(hjVar, hcVar.m611a(), false);
                generateMessage.setArrivedMessage(true);
                com.xiaomi.channel.commonutils.logger.b.m131a("message arrived: receive a message, msgid=" + a4.m569a() + ", jobkey=" + str2);
                return generateMessage;
            }
            str = "message arrived: receive an empty message without push content, drop it";
        } else {
            str = "message arrived: receiving an un-encrypt message(SendMessage).";
        }
        com.xiaomi.channel.commonutils.logger.b.d(str);
        return null;
    }

    public static t a(Context context) {
        if (f11831a == null) {
            f11831a = new t(context);
        }
        return f11831a;
    }

    public List<String> a(TimeZone timeZone, TimeZone timeZone2, List<String> list) {
        if (timeZone.equals(timeZone2)) {
            return list;
        }
        long rawOffset = ((timeZone.getRawOffset() - timeZone2.getRawOffset()) / 1000) / 60;
        long parseLong = Long.parseLong(list.get(0).split(":")[0]);
        long parseLong2 = ((((parseLong * 60) + Long.parseLong(list.get(0).split(":")[1])) - rawOffset) + 1440) % 1440;
        long parseLong3 = ((((Long.parseLong(list.get(1).split(":")[0]) * 60) + Long.parseLong(list.get(1).split(":")[1])) - rawOffset) + 1440) % 1440;
        ArrayList arrayList = new ArrayList();
        arrayList.add(String.format("%1$02d:%2$02d", Long.valueOf(parseLong2 / 60), Long.valueOf(parseLong2 % 60)));
        arrayList.add(String.format("%1$02d:%2$02d", Long.valueOf(parseLong3 / 60), Long.valueOf(parseLong3 % 60)));
        return arrayList;
    }

    private void a() {
        SharedPreferences sharedPreferences = this.f106a.getSharedPreferences("mipush_extra", 0);
        long currentTimeMillis = System.currentTimeMillis();
        if (Math.abs(currentTimeMillis - sharedPreferences.getLong(Constants.SP_KEY_LAST_REINITIALIZE, 0L)) > 1800000) {
            MiPushClient.reInitialize(this.f106a, gu.PackageUnregistered);
            sharedPreferences.edit().putLong(Constants.SP_KEY_LAST_REINITIALIZE, currentTimeMillis).commit();
        }
    }

    public static void a(Context context, String str) {
        synchronized (f104a) {
            f105a.remove(str);
            b.m158a(context);
            SharedPreferences a2 = b.a(context);
            String a3 = bc.a(f105a, ",");
            SharedPreferences.Editor edit = a2.edit();
            edit.putString("pref_msg_ids", a3);
            com.xiaomi.push.p.a(edit);
        }
    }

    private void a(gx gxVar) {
        String a2 = gxVar.a();
        com.xiaomi.channel.commonutils.logger.b.b("receive ack ".concat(String.valueOf(a2)));
        Map<String, String> m592a = gxVar.m592a();
        if (m592a != null) {
            String str = m592a.get("real_source");
            if (TextUtils.isEmpty(str)) {
                return;
            }
            com.xiaomi.channel.commonutils.logger.b.b("receive ack : messageId = " + a2 + "  realSource = " + str);
            bo.a(this.f106a).a(a2, str, Boolean.valueOf(gxVar.f647a == 0));
        }
    }

    private void a(hc hcVar) {
        com.xiaomi.channel.commonutils.logger.b.m131a("receive a message but decrypt failed. report now.");
        hf hfVar = new hf(hcVar.m611a().f602a, false);
        hfVar.c(gq.DecryptMessageFail.f569a);
        hfVar.b(hcVar.m612a());
        hfVar.d(hcVar.f696b);
        HashMap hashMap = new HashMap();
        hfVar.f708a = hashMap;
        hashMap.put("regid", MiPushClient.getRegId(this.f106a));
        u.a(this.f106a).a((u) hfVar, gg.Notification, false, (gt) null);
    }

    private void a(hf hfVar) {
        gx gxVar = new gx();
        gxVar.c(gq.CancelPushMessageACK.f569a);
        gxVar.a(hfVar.m626a());
        gxVar.a(hfVar.a());
        gxVar.b(hfVar.b());
        gxVar.e(hfVar.d());
        gxVar.a(0L);
        gxVar.d("success clear push message.");
        u.a(this.f106a).a(gxVar, gg.Notification, false, true, null, false, this.f106a.getPackageName(), b.m158a(this.f106a).m159a(), false);
    }

    private void a(hj hjVar, hc hcVar) {
        gt m611a = hcVar.m611a();
        if (m611a != null) {
            m611a = au.a(m611a.m576a());
        }
        gw gwVar = new gw();
        gwVar.b(hjVar.b());
        gwVar.a(hjVar.m650a());
        gwVar.a(hjVar.a().a());
        if (!TextUtils.isEmpty(hjVar.c())) {
            gwVar.c(hjVar.c());
        }
        if (!TextUtils.isEmpty(hjVar.d())) {
            gwVar.d(hjVar.d());
        }
        gwVar.a(hq.a(this.f106a, hcVar));
        u.a(this.f106a).a((u) gwVar, gg.AckMessage, m611a);
    }

    private void a(String str, long j, d dVar) {
        v m184a = g.m184a(dVar);
        if (m184a == null) {
            return;
        }
        if (j == 0) {
            synchronized (p.class) {
                try {
                    if (p.a(this.f106a).m188a(str)) {
                        p.a(this.f106a).c(str);
                        if ("syncing".equals(p.a(this.f106a).a(m184a))) {
                            p.a(this.f106a).a(m184a, "synced");
                        }
                    }
                } finally {
                }
            }
            return;
        }
        if (!"syncing".equals(p.a(this.f106a).a(m184a))) {
            p.a(this.f106a).c(str);
            return;
        }
        synchronized (p.class) {
            try {
                if (p.a(this.f106a).m188a(str)) {
                    if (p.a(this.f106a).a(str) < 10) {
                        p.a(this.f106a).b(str);
                        u.a(this.f106a).a(str, m184a, dVar, "retry");
                    } else {
                        p.a(this.f106a).c(str);
                    }
                }
            } finally {
            }
        }
    }

    /* renamed from: a, reason: collision with other method in class */
    private static boolean m189a(Context context, String str) {
        synchronized (f104a) {
            try {
                b.m158a(context);
                SharedPreferences a2 = b.a(context);
                if (f105a == null) {
                    String[] split = a2.getString("pref_msg_ids", "").split(",");
                    f105a = new LinkedList();
                    for (String str2 : split) {
                        f105a.add(str2);
                    }
                }
                if (f105a.contains(str)) {
                    return true;
                }
                f105a.add(str);
                if (f105a.size() > 25) {
                    f105a.poll();
                }
                String a3 = bc.a(f105a, ",");
                SharedPreferences.Editor edit = a2.edit();
                edit.putString("pref_msg_ids", a3);
                com.xiaomi.push.p.a(edit);
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private boolean a(Bundle bundle, String str) {
        if (bundle == null || TextUtils.isEmpty(str)) {
            return false;
        }
        return bundle.containsKey(str);
    }

    /* renamed from: a, reason: collision with other method in class */
    private boolean m190a(hc hcVar) {
        Map<String, String> m578a = hcVar.m611a() == null ? null : hcVar.m611a().m578a();
        if (m578a == null) {
            return false;
        }
        String str = m578a.get(Constants.EXTRA_KEY_PUSH_SERVER_ACTION);
        return TextUtils.equals(str, Constants.EXTRA_VALUE_HYBRID_MESSAGE) || TextUtils.equals(str, Constants.EXTRA_VALUE_PLATFORM_MESSAGE);
    }
}
