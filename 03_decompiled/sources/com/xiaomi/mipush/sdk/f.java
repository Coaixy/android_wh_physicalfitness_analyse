package com.xiaomi.mipush.sdk;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import android.os.Bundle;
import android.text.TextUtils;
import com.byazt.pw.BaseConstants;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.huawei.openalliance.ad.constant.x;
import com.meizu.cloud.pushsdk.constants.PushConstants;
import com.xiaomi.push.af;
import com.xiaomi.push.av;
import com.xiaomi.push.ax;
import com.xiaomi.push.bb;
import com.xiaomi.push.hc;
import com.xiaomi.push.service.ah;
import com.zjwh.android_wh_physicalfitness.statistics.UMengHelper;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class f {

    /* renamed from: com.xiaomi.mipush.sdk.f$2, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass2 {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f11817a;

        static {
            int[] iArr = new int[d.values().length];
            f11817a = iArr;
            try {
                iArr[d.ASSEMBLE_PUSH_HUAWEI.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f11817a[d.ASSEMBLE_PUSH_FCM.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f11817a[d.ASSEMBLE_PUSH_COS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f11817a[d.ASSEMBLE_PUSH_FTOS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public static int a() {
        Integer num = (Integer) ax.a("com.xiaomi.assemble.control.AssembleConstants", "ASSEMBLE_VERSION_CODE");
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }

    public static String b(d dVar) {
        return a(dVar) + "_version";
    }

    public static String c(d dVar) {
        int i = AnonymousClass2.f11817a[dVar.ordinal()];
        if (i == 1) {
            return "hms_push_error";
        }
        if (i == 2) {
            return "fcm_push_error";
        }
        if (i == 3) {
            return "cos_push_error";
        }
        if (i != 4) {
            return null;
        }
        return "ftos_push_error";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static synchronized void d(Context context, d dVar, String str) {
        synchronized (f.class) {
            String a2 = a(dVar);
            if (TextUtils.isEmpty(a2)) {
                com.xiaomi.channel.commonutils.logger.b.m131a("ASSEMBLE_PUSH : can not find the key of token used in sp file");
                return;
            }
            SharedPreferences.Editor edit = context.getSharedPreferences("mipush_extra", 0).edit();
            edit.putString(a2, str).putString("last_check_token", b.m158a(context).m166c());
            if (m183a(dVar)) {
                edit.putInt(b(dVar), a());
            }
            edit.putString("syncingToken", "");
            com.xiaomi.push.p.a(edit);
            com.xiaomi.channel.commonutils.logger.b.m131a("ASSEMBLE_PUSH : update sp file success!  ".concat(String.valueOf(str)));
        }
    }

    private static int a(Context context, d dVar, String str) {
        SharedPreferences sharedPreferences = context.getSharedPreferences("mipush_extra", 0);
        String a2 = a(dVar);
        String string = sharedPreferences.getString(a2, "");
        String m166c = b.m158a(context).m166c();
        String string2 = sharedPreferences.getString("last_check_token", "");
        if (TextUtils.isEmpty(a2)) {
            com.xiaomi.channel.commonutils.logger.b.m131a("ASSEMBLE_PUSH : can not find the key of token used in sp file");
            return 0;
        }
        if (TextUtils.isEmpty(string)) {
            return 1;
        }
        if (!string.equals(str)) {
            return 2;
        }
        if (!TextUtils.equals(m166c, string2)) {
            return 3;
        }
        if (m183a(dVar)) {
            if (a() != sharedPreferences.getInt(b(dVar), 0)) {
                return 4;
            }
        }
        return 0;
    }

    public static void b(Context context) {
        e.a(context).register();
    }

    public static void c(Context context) {
        e.a(context).unregister();
    }

    public static MiPushMessage a(String str) {
        MiPushMessage miPushMessage = new MiPushMessage();
        if (!TextUtils.isEmpty(str)) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                if (jSONObject.has("messageId")) {
                    miPushMessage.setMessageId(jSONObject.getString("messageId"));
                }
                if (jSONObject.has("description")) {
                    miPushMessage.setDescription(jSONObject.getString("description"));
                }
                if (jSONObject.has("title")) {
                    miPushMessage.setTitle(jSONObject.getString("title"));
                }
                if (jSONObject.has("content")) {
                    miPushMessage.setContent(jSONObject.getString("content"));
                }
                if (jSONObject.has("passThrough")) {
                    miPushMessage.setPassThrough(jSONObject.getInt("passThrough"));
                }
                if (jSONObject.has("notifyType")) {
                    miPushMessage.setNotifyType(jSONObject.getInt("notifyType"));
                }
                if (jSONObject.has("messageType")) {
                    miPushMessage.setMessageType(jSONObject.getInt("messageType"));
                }
                if (jSONObject.has(PushConstants.SUB_ALIAS_STATUS_NAME)) {
                    miPushMessage.setAlias(jSONObject.getString(PushConstants.SUB_ALIAS_STATUS_NAME));
                }
                if (jSONObject.has(UMengHelper.UMengEventId.TOPIC)) {
                    miPushMessage.setTopic(jSONObject.getString(UMengHelper.UMengEventId.TOPIC));
                }
                if (jSONObject.has("user_account")) {
                    miPushMessage.setUserAccount(jSONObject.getString("user_account"));
                }
                if (jSONObject.has(RemoteMessageConst.Notification.NOTIFY_ID)) {
                    miPushMessage.setNotifyId(jSONObject.getInt(RemoteMessageConst.Notification.NOTIFY_ID));
                }
                if (jSONObject.has(x.cy)) {
                    miPushMessage.setCategory(jSONObject.getString(x.cy));
                }
                if (jSONObject.has("isNotified")) {
                    miPushMessage.setNotified(jSONObject.getBoolean("isNotified"));
                }
                if (jSONObject.has(BaseConstants.EVENT_LABEL_EXTRA)) {
                    JSONObject jSONObject2 = jSONObject.getJSONObject(BaseConstants.EVENT_LABEL_EXTRA);
                    Iterator<String> keys = jSONObject2.keys();
                    HashMap hashMap = new HashMap();
                    while (keys != null && keys.hasNext()) {
                        String next = keys.next();
                        hashMap.put(next, jSONObject2.getString(next));
                    }
                    if (hashMap.size() > 0) {
                        miPushMessage.setExtra(hashMap);
                    }
                }
            } catch (Exception e) {
                com.xiaomi.channel.commonutils.logger.b.d(e.toString());
            }
        }
        return miPushMessage;
    }

    public static void b(final Context context, final d dVar, final String str) {
        af.a(context).a(new Runnable() { // from class: com.xiaomi.mipush.sdk.f.1
            @Override // java.lang.Runnable
            public final void run() {
                String str2;
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                String[] split = str.split(Constants.WAVE_SEPARATOR);
                int length = split.length;
                int i = 0;
                while (true) {
                    if (i >= length) {
                        str2 = "";
                        break;
                    }
                    String str3 = split[i];
                    if (!TextUtils.isEmpty(str3) && str3.startsWith("token:")) {
                        str2 = str3.substring(str3.indexOf(":") + 1);
                        break;
                    }
                    i++;
                }
                if (TextUtils.isEmpty(str2)) {
                    com.xiaomi.channel.commonutils.logger.b.m131a("ASSEMBLE_PUSH : receive incorrect token");
                    return;
                }
                com.xiaomi.channel.commonutils.logger.b.m131a("ASSEMBLE_PUSH : receive correct token");
                f.d(context, dVar, str2);
                f.m178a(context);
            }
        });
    }

    public static PushMessageReceiver a(Context context) {
        ResolveInfo resolveInfo;
        Intent intent = new Intent("com.xiaomi.mipush.RECEIVE_MESSAGE");
        intent.setPackage(context.getPackageName());
        try {
            List<ResolveInfo> queryBroadcastReceivers = context.getPackageManager().queryBroadcastReceivers(intent, 32);
            if (queryBroadcastReceivers != null) {
                Iterator<ResolveInfo> it = queryBroadcastReceivers.iterator();
                while (it.hasNext()) {
                    resolveInfo = it.next();
                    ActivityInfo activityInfo = resolveInfo.activityInfo;
                    if (activityInfo != null && activityInfo.packageName.equals(context.getPackageName())) {
                        break;
                    }
                }
            }
            resolveInfo = null;
            if (resolveInfo != null) {
                return (PushMessageReceiver) com.xiaomi.push.s.a(context, resolveInfo.activityInfo.name).newInstance();
            }
            return null;
        } catch (Exception e) {
            com.xiaomi.channel.commonutils.logger.b.d(e.toString());
            return null;
        }
    }

    public static String a(Context context, d dVar) {
        return a(context, dVar, false);
    }

    public static synchronized String a(Context context, d dVar, boolean z) {
        synchronized (f.class) {
            SharedPreferences sharedPreferences = context.getSharedPreferences("mipush_extra", 0);
            if (z) {
                String string = sharedPreferences.getString("syncingToken", "");
                if (!TextUtils.isEmpty(string)) {
                    return string;
                }
            }
            String a2 = a(dVar);
            if (TextUtils.isEmpty(a2)) {
                return "";
            }
            return sharedPreferences.getString(a2, "");
        }
    }

    public static String a(d dVar) {
        int i = AnonymousClass2.f11817a[dVar.ordinal()];
        if (i == 1) {
            return "hms_push_token";
        }
        if (i == 2) {
            return "fcm_push_token_v2";
        }
        if (i == 3) {
            return "cos_push_token";
        }
        if (i != 4) {
            return null;
        }
        return "ftos_push_token";
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x004d, code lost:
    
        if (r12 != 0) goto L13;
     */
    /* renamed from: a, reason: collision with other method in class */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.HashMap<java.lang.String, java.lang.String> m177a(android.content.Context r11, com.xiaomi.mipush.sdk.d r12) {
        /*
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            int[] r1 = com.xiaomi.mipush.sdk.f.AnonymousClass2.f11817a
            int r2 = r12.ordinal()
            r1 = r1[r2]
            java.lang.String r2 = "package_name"
            java.lang.String r3 = "token"
            java.lang.String r4 = "brand"
            java.lang.String r5 = "~"
            java.lang.String r6 = ":"
            r7 = 1
            r8 = 0
            if (r1 == r7) goto La7
            r9 = 2
            java.lang.String r10 = "version"
            if (r1 == r9) goto L7c
            r9 = 3
            if (r1 == r9) goto L5c
            r9 = 4
            if (r1 == r9) goto L2a
            goto Lf5
        L2a:
            com.xiaomi.push.t$a r1 = new com.xiaomi.push.t$a
            r1.<init>(r6, r5)
            com.xiaomi.mipush.sdk.q r5 = com.xiaomi.mipush.sdk.q.VIVO
            java.lang.String r5 = r5.name()
            com.xiaomi.push.t$a r1 = r1.a(r4, r5)
            java.lang.String r12 = a(r11, r12, r7)
            com.xiaomi.push.t$a r12 = r1.a(r3, r12)
            java.lang.String r11 = r11.getPackageName()
            com.xiaomi.push.t$a r11 = r12.a(r2, r11)
            int r12 = a()
            if (r12 == 0) goto L56
        L4f:
            java.lang.Integer r12 = java.lang.Integer.valueOf(r12)
            r11.a(r10, r12)
        L56:
            java.lang.String r8 = r11.toString()
            goto Lf5
        L5c:
            com.xiaomi.push.t$a r1 = new com.xiaomi.push.t$a
            r1.<init>(r6, r5)
            com.xiaomi.mipush.sdk.q r5 = com.xiaomi.mipush.sdk.q.OPPO
            java.lang.String r5 = r5.name()
            com.xiaomi.push.t$a r1 = r1.a(r4, r5)
            java.lang.String r12 = a(r11, r12, r7)
            com.xiaomi.push.t$a r12 = r1.a(r3, r12)
            java.lang.String r11 = r11.getPackageName()
            com.xiaomi.push.t$a r11 = r12.a(r2, r11)
            goto L56
        L7c:
            com.xiaomi.push.t$a r1 = new com.xiaomi.push.t$a
            r1.<init>(r6, r5)
            com.xiaomi.mipush.sdk.q r5 = com.xiaomi.mipush.sdk.q.FCM
            java.lang.String r5 = r5.name()
            com.xiaomi.push.t$a r1 = r1.a(r4, r5)
            r4 = 0
            java.lang.String r12 = a(r11, r12, r4)
            com.xiaomi.push.t$a r12 = r1.a(r3, r12)
            java.lang.String r11 = r11.getPackageName()
            com.xiaomi.push.t$a r11 = r12.a(r2, r11)
            int r12 = a()
            if (r12 == 0) goto La3
        La2:
            goto L4f
        La3:
            r12 = 60001(0xea61, float:8.408E-41)
            goto La2
        La7:
            android.content.pm.PackageManager r1 = r11.getPackageManager()     // Catch: java.lang.Exception -> Lb6
            java.lang.String r9 = r11.getPackageName()     // Catch: java.lang.Exception -> Lb6
            r10 = 128(0x80, float:1.8E-43)
            android.content.pm.ApplicationInfo r8 = r1.getApplicationInfo(r9, r10)     // Catch: java.lang.Exception -> Lb6
            goto Lbe
        Lb6:
            r1 = move-exception
            java.lang.String r1 = r1.toString()
            com.xiaomi.channel.commonutils.logger.b.d(r1)
        Lbe:
            if (r8 == 0) goto Lc9
            android.os.Bundle r1 = r8.metaData
            java.lang.String r8 = "com.huawei.hms.client.appid"
            int r1 = r1.getInt(r8)
            goto Lca
        Lc9:
            r1 = -1
        Lca:
            com.xiaomi.push.t$a r8 = new com.xiaomi.push.t$a
            r8.<init>(r6, r5)
            com.xiaomi.mipush.sdk.q r5 = com.xiaomi.mipush.sdk.q.HUAWEI
            java.lang.String r5 = r5.name()
            com.xiaomi.push.t$a r4 = r8.a(r4, r5)
            java.lang.String r12 = a(r11, r12, r7)
            com.xiaomi.push.t$a r12 = r4.a(r3, r12)
            java.lang.String r11 = r11.getPackageName()
            com.xiaomi.push.t$a r11 = r12.a(r2, r11)
            java.lang.Integer r12 = java.lang.Integer.valueOf(r1)
            java.lang.String r1 = "app_id"
            com.xiaomi.push.t$a r11 = r11.a(r1, r12)
            goto L56
        Lf5:
            java.lang.String r11 = "RegInfo"
            r0.put(r11, r8)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xiaomi.mipush.sdk.f.m177a(android.content.Context, com.xiaomi.mipush.sdk.d):java.util.HashMap");
    }

    /* renamed from: a, reason: collision with other method in class */
    public static void m178a(Context context) {
        SharedPreferences sharedPreferences = context.getSharedPreferences("mipush_extra", 0);
        String a2 = a(d.ASSEMBLE_PUSH_HUAWEI);
        String a3 = a(d.ASSEMBLE_PUSH_FCM);
        if (TextUtils.isEmpty(sharedPreferences.getString(a2, "")) || !TextUtils.isEmpty(sharedPreferences.getString(a3, ""))) {
            return;
        }
        u.a(context).a(2, a2);
    }

    /* renamed from: a, reason: collision with other method in class */
    public static void m179a(Context context, d dVar) {
        String a2 = a(dVar);
        if (TextUtils.isEmpty(a2)) {
            return;
        }
        com.xiaomi.push.p.a(context.getSharedPreferences("mipush_extra", 0).edit().putString(a2, ""));
    }

    /* renamed from: a, reason: collision with other method in class */
    public static void m180a(Context context, d dVar, String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        int a2 = a(context, dVar, str);
        if (a2 == 0) {
            com.xiaomi.channel.commonutils.logger.b.m131a("ASSEMBLE_PUSH : do not need to send token");
            return;
        }
        com.xiaomi.channel.commonutils.logger.b.m131a("ASSEMBLE_PUSH : send token upload, check:".concat(String.valueOf(a2)));
        a(context, str);
        v m184a = g.m184a(dVar);
        if (m184a == null) {
            return;
        }
        u.a(context).a((String) null, m184a, dVar, "upload");
    }

    private static synchronized void a(Context context, String str) {
        synchronized (f.class) {
            SharedPreferences.Editor edit = context.getSharedPreferences("mipush_extra", 0).edit();
            edit.putString("syncingToken", str);
            edit.apply();
        }
    }

    public static void a(Intent intent) {
        Bundle extras;
        if (intent == null || (extras = intent.getExtras()) == null || !extras.containsKey("pushMsg")) {
            return;
        }
        intent.putExtra(PushMessageHelper.KEY_MESSAGE, a(extras.getString("pushMsg")));
    }

    public static void a(String str, int i) {
        MiTinyDataClient.upload("hms_push_error", str, 1L, "error code = ".concat(String.valueOf(i)));
    }

    /* renamed from: a, reason: collision with other method in class */
    public static boolean m181a(Context context) {
        if (context == null) {
            return false;
        }
        return av.m234a(context);
    }

    /* renamed from: a, reason: collision with other method in class */
    public static boolean m182a(Context context, d dVar) {
        if (g.m185a(dVar) != null) {
            return ah.a(context).a(g.m185a(dVar).a(), true);
        }
        return false;
    }

    /* renamed from: a, reason: collision with other method in class */
    public static boolean m183a(d dVar) {
        return dVar == d.ASSEMBLE_PUSH_FTOS || dVar == d.ASSEMBLE_PUSH_FCM;
    }

    public static boolean a(hc hcVar, d dVar) {
        if (hcVar == null || hcVar.m611a() == null || hcVar.m611a().m578a() == null) {
            return false;
        }
        return (dVar == d.ASSEMBLE_PUSH_FCM ? "FCM" : "").equalsIgnoreCase(hcVar.m611a().m578a().get("assemble_push_type"));
    }

    public static byte[] a(Context context, hc hcVar, d dVar) {
        if (a(hcVar, dVar)) {
            return bb.m259a(a(context, dVar));
        }
        return null;
    }
}
