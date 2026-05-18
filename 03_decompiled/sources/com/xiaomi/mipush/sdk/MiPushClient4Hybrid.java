package com.xiaomi.mipush.sdk;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.igexin.sdk.PushConsts;
import com.xiaomi.mipush.sdk.b;
import com.xiaomi.push.bc;
import com.xiaomi.push.ee;
import com.xiaomi.push.g;
import com.xiaomi.push.gg;
import com.xiaomi.push.gq;
import com.xiaomi.push.gt;
import com.xiaomi.push.gu;
import com.xiaomi.push.gw;
import com.xiaomi.push.hf;
import com.xiaomi.push.hg;
import com.xiaomi.push.hh;
import com.xiaomi.push.hm;
import com.xiaomi.push.hn;
import com.xiaomi.push.hq;
import com.xiaomi.push.service.aj;
import com.xiaomi.push.service.au;
import com.xiaomi.push.service.x;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class MiPushClient4Hybrid {
    private static MiPushCallback sCallback;
    private static Map<String, b.a> dataMap = new HashMap();
    private static Map<String, Long> sRegisterTimeMap = new HashMap();

    public static class MiPushCallback {
        public void onCommandResult(String str, MiPushCommandMessage miPushCommandMessage) {
        }

        public void onReceiveRegisterResult(String str, MiPushCommandMessage miPushCommandMessage) {
        }

        public void onReceiveUnregisterResult(String str, MiPushCommandMessage miPushCommandMessage) {
        }
    }

    private static void addPullNotificationTime(Context context, String str) {
        SharedPreferences sharedPreferences = context.getSharedPreferences("mipush_extra", 0);
        sharedPreferences.edit().putLong("last_pull_notification_".concat(String.valueOf(str)), System.currentTimeMillis()).commit();
    }

    private static short getDeviceStatus(MiPushMessage miPushMessage, boolean z) {
        String str = miPushMessage.getExtra() == null ? "" : miPushMessage.getExtra().get(Constants.EXTRA_KEY_HYBRID_DEVICE_STATUS);
        int intValue = !TextUtils.isEmpty(str) ? Integer.valueOf(str).intValue() : 0;
        if (!z) {
            intValue = (intValue & (-4)) + g.b.NOT_ALLOWED.a();
        }
        return (short) intValue;
    }

    public static boolean isRegistered(Context context, String str) {
        return b.m158a(context).a(str) != null;
    }

    public static void onReceiveRegisterResult(Context context, hh hhVar) {
        ArrayList arrayList;
        b.a aVar;
        String c = hhVar.c();
        if (hhVar.a() == 0 && (aVar = dataMap.get(c)) != null) {
            aVar.a(hhVar.f764e, hhVar.f765f);
            b.m158a(context).a(c, aVar);
        }
        if (TextUtils.isEmpty(hhVar.f764e)) {
            arrayList = null;
        } else {
            arrayList = new ArrayList();
            arrayList.add(hhVar.f764e);
        }
        MiPushCommandMessage generateCommandMessage = PushMessageHelper.generateCommandMessage(ee.COMMAND_REGISTER.f396a, arrayList, hhVar.f752a, hhVar.f763d, null, null);
        MiPushCallback miPushCallback = sCallback;
        if (miPushCallback != null) {
            miPushCallback.onReceiveRegisterResult(c, generateCommandMessage);
        }
    }

    public static void onReceiveUnregisterResult(Context context, hn hnVar) {
        MiPushCommandMessage generateCommandMessage = PushMessageHelper.generateCommandMessage(ee.COMMAND_UNREGISTER.f396a, null, hnVar.f830a, hnVar.f838d, null, null);
        String a2 = hnVar.a();
        MiPushCallback miPushCallback = sCallback;
        if (miPushCallback != null) {
            miPushCallback.onReceiveUnregisterResult(a2, generateCommandMessage);
        }
    }

    public static void registerPush(Context context, String str, String str2, String str3) {
        if (b.m158a(context).m163a(str2, str3, str)) {
            ArrayList arrayList = new ArrayList();
            b.a a2 = b.m158a(context).a(str);
            if (a2 != null) {
                arrayList.add(a2.c);
                MiPushCommandMessage generateCommandMessage = PushMessageHelper.generateCommandMessage(ee.COMMAND_REGISTER.f396a, arrayList, 0L, null, null, null);
                MiPushCallback miPushCallback = sCallback;
                if (miPushCallback != null) {
                    miPushCallback.onReceiveRegisterResult(str, generateCommandMessage);
                }
            }
            if (shouldPullNotification(context, str)) {
                hf hfVar = new hf();
                hfVar.b(str2);
                hfVar.c(gq.PullOfflineMessage.f569a);
                hfVar.a(aj.a());
                hfVar.a(false);
                u.a(context).a(hfVar, gg.Notification, false, true, null, false, str, str2);
                com.xiaomi.channel.commonutils.logger.b.b("MiPushClient4Hybrid pull offline pass through message");
                addPullNotificationTime(context, str);
                return;
            }
            return;
        }
        long currentTimeMillis = System.currentTimeMillis();
        if (Math.abs(currentTimeMillis - (sRegisterTimeMap.get(str) != null ? sRegisterTimeMap.get(str).longValue() : 0L)) < 5000) {
            com.xiaomi.channel.commonutils.logger.b.m131a("MiPushClient4Hybrid  Could not send register message within 5s repeatedly.");
            return;
        }
        sRegisterTimeMap.put(str, Long.valueOf(currentTimeMillis));
        String a3 = bc.a(6);
        b.a aVar = new b.a(context);
        aVar.c(str2, str3, a3);
        dataMap.put(str, aVar);
        hg hgVar = new hg();
        hgVar.a(aj.a());
        hgVar.b(str2);
        hgVar.e(str3);
        hgVar.d(str);
        hgVar.f(a3);
        hgVar.c(com.xiaomi.push.g.m529a(context, context.getPackageName()));
        hgVar.b(com.xiaomi.push.g.a(context, context.getPackageName()));
        hgVar.h("6_0_1-C");
        hgVar.a(PushConsts.MIN_OPEN_FEEDBACK_ACTION);
        hgVar.a(gu.Init);
        if (!com.xiaomi.push.j.m714d()) {
            String c = com.xiaomi.push.i.c(context);
            if (!TextUtils.isEmpty(c)) {
                hgVar.i(bc.a(c));
            }
        }
        int a4 = com.xiaomi.push.i.a();
        if (a4 >= 0) {
            hgVar.c(a4);
        }
        hf hfVar2 = new hf();
        hfVar2.c(gq.HybridRegister.f569a);
        hfVar2.b(b.m158a(context).m159a());
        hfVar2.d(context.getPackageName());
        hfVar2.a(hq.a(hgVar));
        hfVar2.a(aj.a());
        u.a(context).a((u) hfVar2, gg.Notification, (gt) null);
    }

    public static void removeDuplicateCache(Context context, MiPushMessage miPushMessage) {
        String str = miPushMessage.getExtra() != null ? miPushMessage.getExtra().get("jobkey") : null;
        if (TextUtils.isEmpty(str)) {
            str = miPushMessage.getMessageId();
        }
        t.a(context, str);
    }

    public static void reportMessageArrived(Context context, MiPushMessage miPushMessage, boolean z) {
        if (miPushMessage == null || miPushMessage.getExtra() == null) {
            com.xiaomi.channel.commonutils.logger.b.m131a("do not ack message, message is null");
            return;
        }
        try {
            gw gwVar = new gw();
            gwVar.b(b.m158a(context).m159a());
            gwVar.a(miPushMessage.getMessageId());
            gwVar.a(Long.valueOf(miPushMessage.getExtra().get(Constants.EXTRA_KEY_HYBRID_MESSAGE_TS)).longValue());
            gwVar.a(getDeviceStatus(miPushMessage, z));
            if (!TextUtils.isEmpty(miPushMessage.getTopic())) {
                gwVar.c(miPushMessage.getTopic());
            }
            u.a(context).a((u) gwVar, gg.AckMessage, false, au.a(PushMessageHelper.generateMessage(miPushMessage)));
            com.xiaomi.channel.commonutils.logger.b.b("MiPushClient4Hybrid ack mina message, messageId is " + miPushMessage.getMessageId());
        } catch (Throwable th) {
            try {
                com.xiaomi.channel.commonutils.logger.b.a(th);
            } finally {
                miPushMessage.getExtra().remove(Constants.EXTRA_KEY_HYBRID_MESSAGE_TS);
                miPushMessage.getExtra().remove(Constants.EXTRA_KEY_HYBRID_DEVICE_STATUS);
            }
        }
    }

    public static void reportMessageClicked(Context context, MiPushMessage miPushMessage) {
        MiPushClient.reportMessageClicked(context, miPushMessage);
    }

    public static void setCallback(MiPushCallback miPushCallback) {
        sCallback = miPushCallback;
    }

    private static boolean shouldPullNotification(Context context, String str) {
        return Math.abs(System.currentTimeMillis() - context.getSharedPreferences("mipush_extra", 0).getLong("last_pull_notification_".concat(String.valueOf(str)), -1L)) > 300000;
    }

    public static void unregisterPush(Context context, String str) {
        sRegisterTimeMap.remove(str);
        b.a a2 = b.m158a(context).a(str);
        if (a2 == null) {
            return;
        }
        hm hmVar = new hm();
        hmVar.a(aj.a());
        hmVar.d(str);
        hmVar.b(a2.f85a);
        hmVar.c(a2.c);
        hmVar.e(a2.b);
        hf hfVar = new hf();
        hfVar.c(gq.HybridUnregister.f569a);
        hfVar.b(b.m158a(context).m159a());
        hfVar.d(context.getPackageName());
        hfVar.a(hq.a(hmVar));
        hfVar.a(aj.a());
        u.a(context).a((u) hfVar, gg.Notification, (gt) null);
        b.m158a(context).b(str);
    }

    public static void uploadClearMessageData(Context context, LinkedList<? extends Object> linkedList) {
        x.a(context, linkedList);
    }
}
