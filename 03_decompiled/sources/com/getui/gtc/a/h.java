package com.getui.gtc.a;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import com.getui.gtc.BuildConfig;
import com.getui.gtc.base.GtcProvider;
import com.getui.gtc.base.util.CommonUtil;
import com.getui.gtc.e.c;
import com.hihonor.adsdk.base.g.j.e.a;
import com.huawei.openalliance.ad.constant.ba;
import com.igexin.sdk.PushManager;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.UUID;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public final class h implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    private final Intent f4652a;

    public h(Intent intent) {
        this.f4652a = intent;
    }

    public static String a() {
        Bundle bundle;
        String string;
        String str = com.getui.gtc.c.b.f4672a;
        String packageName = GtcProvider.context().getPackageName();
        if (!packageName.equals(str)) {
            return str;
        }
        try {
            bundle = CommonUtil.getAppInfoForSelf(GtcProvider.context()).metaData;
            string = bundle.getString("GETUI_APPID");
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
        }
        if (!TextUtils.isEmpty(string)) {
            return string;
        }
        String string2 = bundle.getString("GETUI_APP_ID");
        if (!TextUtils.isEmpty(string2)) {
            return string2;
        }
        String string3 = bundle.getString(com.igexin.push.core.b.b);
        if (!TextUtils.isEmpty(string3)) {
            return string3;
        }
        String string4 = bundle.getString("GI_APPID");
        if (!TextUtils.isEmpty(string4)) {
            return string4;
        }
        String string5 = bundle.getString("GI_APP_ID");
        if (!TextUtils.isEmpty(string5)) {
            return string5;
        }
        String string6 = bundle.getString("GS_APPID");
        if (!TextUtils.isEmpty(string6)) {
            return string6;
        }
        String string7 = bundle.getString("GS_APP_ID");
        if (!TextUtils.isEmpty(string7)) {
            return string7;
        }
        String string8 = bundle.getString("GY_APPID");
        if (!TextUtils.isEmpty(string8)) {
            return string8;
        }
        String string9 = bundle.getString("GY_APP_ID");
        if (!TextUtils.isEmpty(string9)) {
            return string9;
        }
        String string10 = bundle.getString("com.sdk.plus.appid");
        return !TextUtils.isEmpty(string10) ? string10 : packageName;
    }

    public static String b() {
        try {
            Object invoke = PushManager.class.getDeclaredMethod("getClientid", Context.class).invoke(PushManager.class.getDeclaredMethod("getInstance", null).invoke(null, null), GtcProvider.context());
            return invoke != null ? (String) invoke : "";
        } catch (Throwable unused) {
            return "";
        }
    }

    public static String c() {
        try {
            Class<?> cls = Class.forName("com.getui.oneid.OneIDManager");
            Object invoke = cls.getDeclaredMethod("getOneResponse", null).invoke(cls.getDeclaredMethod("getInstance", null).invoke(null, null), null);
            if (invoke == null) {
                return "";
            }
            Object invoke2 = Class.forName("com.getui.oneid.OneResponse").getDeclaredMethod("getOneAID", null).invoke(invoke, null);
            return invoke2 instanceof String ? (String) invoke2 : "";
        } catch (Throwable unused) {
            return "";
        }
    }

    private static String d() {
        try {
            String string = CommonUtil.getAppInfoForSelf(GtcProvider.context()).metaData.getString("GTC_HW_BS");
            return !TextUtils.isEmpty(string) ? string : "https://b-qj.gepush.com/doslogcenter/json/hwscene/v1/type";
        } catch (Throwable th) {
            com.getui.gtc.i.c.a.a(th);
            return "https://b-qj.gepush.com/doslogcenter/json/hwscene/v1/type";
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0055 A[Catch: all -> 0x0040, TryCatch #0 {all -> 0x0040, blocks: (B:2:0x0000, B:40:0x003c, B:6:0x0044, B:8:0x0051, B:10:0x0055, B:11:0x0072, B:12:0x0077, B:16:0x0081, B:18:0x0093, B:24:0x0096, B:21:0x0090, B:28:0x0066, B:31:0x004c, B:15:0x007d), top: B:1:0x0000, inners: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x007d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0066 A[Catch: all -> 0x0040, TryCatch #0 {all -> 0x0040, blocks: (B:2:0x0000, B:40:0x003c, B:6:0x0044, B:8:0x0051, B:10:0x0055, B:11:0x0072, B:12:0x0077, B:16:0x0081, B:18:0x0093, B:24:0x0096, B:21:0x0090, B:28:0x0066, B:31:0x004c, B:15:0x007d), top: B:1:0x0000, inners: #3 }] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void run() {
        /*
            r7 = this;
            com.getui.gtc.e.c r0 = com.getui.gtc.e.c.a.a()     // Catch: java.lang.Throwable -> L40
            com.getui.gtc.e.d r0 = r0.f4734a     // Catch: java.lang.Throwable -> L40
            java.lang.String r0 = r0.g     // Catch: java.lang.Throwable -> L40
            java.lang.String r1 = "HW-SF his data from db = "
            java.lang.String r2 = java.lang.String.valueOf(r0)     // Catch: java.lang.Throwable -> L40
            java.lang.String r1 = r1.concat(r2)     // Catch: java.lang.Throwable -> L40
            com.getui.gtc.i.c.a.a(r1)     // Catch: java.lang.Throwable -> L40
            boolean r1 = android.text.TextUtils.isEmpty(r0)     // Catch: java.lang.Throwable -> L40
            r2 = 0
            if (r1 != 0) goto L42
            org.json.JSONArray r1 = new org.json.JSONArray     // Catch: java.lang.Throwable -> L3b
            r1.<init>(r0)     // Catch: java.lang.Throwable -> L3b
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L38
            java.lang.String r2 = "HW-SF his data length = "
            r0.<init>(r2)     // Catch: java.lang.Throwable -> L38
            int r2 = r1.length()     // Catch: java.lang.Throwable -> L38
            r0.append(r2)     // Catch: java.lang.Throwable -> L38
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Throwable -> L38
            com.getui.gtc.i.c.a.a(r0)     // Catch: java.lang.Throwable -> L38
            r2 = r1
            goto L42
        L38:
            r0 = move-exception
            r2 = r1
            goto L3c
        L3b:
            r0 = move-exception
        L3c:
            com.getui.gtc.i.c.a.b(r0)     // Catch: java.lang.Throwable -> L40
            goto L42
        L40:
            r0 = move-exception
            goto La2
        L42:
            if (r2 == 0) goto L4c
            int r0 = r2.length()     // Catch: java.lang.Throwable -> L40
            r1 = 200(0xc8, float:2.8E-43)
            if (r0 < r1) goto L51
        L4c:
            org.json.JSONArray r2 = new org.json.JSONArray     // Catch: java.lang.Throwable -> L40
            r2.<init>()     // Catch: java.lang.Throwable -> L40
        L51:
            android.content.Intent r0 = r7.f4652a     // Catch: java.lang.Throwable -> L40
            if (r0 == 0) goto L66
            r7.a(r2)     // Catch: java.lang.Throwable -> L40
            com.getui.gtc.e.c r0 = com.getui.gtc.e.c.a.a()     // Catch: java.lang.Throwable -> L40
            com.getui.gtc.e.d r0 = r0.f4734a     // Catch: java.lang.Throwable -> L40
            java.lang.String r1 = r2.toString()     // Catch: java.lang.Throwable -> L40
            r0.a(r1)     // Catch: java.lang.Throwable -> L40
            goto L72
        L66:
            java.lang.String r0 = "HW-SF interval start check his data"
            com.getui.gtc.i.c.a.a(r0)     // Catch: java.lang.Throwable -> L40
            int r0 = r2.length()     // Catch: java.lang.Throwable -> L40
            if (r0 != 0) goto L72
            return
        L72:
            java.lang.String r0 = d()     // Catch: java.lang.Throwable -> L40
            r1 = 0
        L77:
            int r3 = r2.length()     // Catch: java.lang.Throwable -> L40
            if (r1 >= r3) goto L96
            org.json.JSONObject r3 = r2.getJSONObject(r1)     // Catch: java.lang.Throwable -> L8f
            java.lang.String r4 = "reportTime"
            long r5 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> L40
            r3.put(r4, r5)     // Catch: java.lang.Throwable -> L40
            com.getui.gtc.h.a.a(r3, r0)     // Catch: java.lang.Throwable -> L40
            goto L93
        L8f:
            r3 = move-exception
            com.getui.gtc.i.c.a.a(r3)     // Catch: java.lang.Throwable -> L40
        L93:
            int r1 = r1 + 1
            goto L77
        L96:
            com.getui.gtc.e.c r0 = com.getui.gtc.e.c.a.a()     // Catch: java.lang.Throwable -> L40
            com.getui.gtc.e.d r0 = r0.f4734a     // Catch: java.lang.Throwable -> L40
            java.lang.String r1 = ""
            r0.a(r1)     // Catch: java.lang.Throwable -> L40
            return
        La2:
            com.getui.gtc.i.c.a.b(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.getui.gtc.a.h.run():void");
    }

    private void a(JSONArray jSONArray) {
        com.getui.gtc.e.c cVar;
        com.getui.gtc.e.c cVar2;
        com.getui.gtc.e.c cVar3;
        com.getui.gtc.e.c cVar4;
        com.getui.gtc.e.c cVar5;
        try {
            String str = com.getui.gtc.c.b.d;
            if (TextUtils.isEmpty(str)) {
                cVar5 = c.a.f4735a;
                str = cVar5.f4734a.d;
            }
            cVar = c.a.f4735a;
            String str2 = cVar.f4734a.e;
            int i = 1;
            if (TextUtils.isEmpty(str) && TextUtils.isEmpty(str2)) {
                StringBuilder sb = new StringBuilder();
                sb.append("random_");
                String a2 = com.getui.gtc.i.a.a.a(UUID.randomUUID().toString() + "-" + System.currentTimeMillis() + "-" + GtcProvider.context().getPackageName());
                sb.append(a2);
                char charAt = a2.charAt(a2.length() - 1);
                if (charAt < 16) {
                    sb.append("0");
                }
                sb.append(Integer.toHexString(charAt));
                str2 = sb.toString();
                cVar4 = c.a.f4735a;
                com.getui.gtc.e.d dVar = cVar4.f4734a;
                if (dVar.a(21, str2)) {
                    dVar.e = str2;
                }
                com.getui.gtc.i.c.a.a("HW-SF create randomId = " + str2 + " because no gtcId");
            }
            long currentTimeMillis = System.currentTimeMillis();
            String a3 = a();
            String format = new SimpleDateFormat("yyyy-MM-dd", Locale.CHINA).format(new Date());
            try {
                cVar3 = c.a.f4735a;
                String str3 = cVar3.f4734a.f;
                com.getui.gtc.i.c.a.a("HW-SF num from db = ".concat(String.valueOf(str3)));
                if (!TextUtils.isEmpty(str3)) {
                    JSONObject jSONObject = new JSONObject(str3);
                    if (format.equals(jSONObject.optString("day"))) {
                        int optInt = jSONObject.optInt("num", 0);
                        if (optInt > 0) {
                            i = 1 + optInt;
                        }
                    }
                }
            } catch (Throwable th) {
                com.getui.gtc.i.c.a.b(th);
            }
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("day", format);
            jSONObject2.put("num", i);
            String jSONObject3 = jSONObject2.toString();
            cVar2 = c.a.f4735a;
            com.getui.gtc.e.d dVar2 = cVar2.f4734a;
            if (dVar2.a(22, jSONObject3)) {
                dVar2.f = jSONObject3;
            }
            com.getui.gtc.i.c.a.a("HW-SF save num to db  = ".concat(String.valueOf(jSONObject3)));
            JSONObject jSONObject4 = new JSONObject();
            jSONObject4.put("gtcId", str);
            jSONObject4.put("randomId", str2);
            jSONObject4.put("appId", a3);
            jSONObject4.put("createTime", currentTimeMillis);
            jSONObject4.put("num", i);
            jSONObject4.put("brand", Build.BRAND);
            jSONObject4.put("model", Build.MODEL);
            jSONObject4.put("manufacturer", Build.MANUFACTURER);
            jSONObject4.put("systemVersion", Build.VERSION.RELEASE);
            jSONObject4.put("sdkVersion", BuildConfig.VERSION_NAME);
            jSONObject4.put(ba.D, b());
            jSONObject4.put("oneId", c());
            Bundle extras = this.f4652a.getExtras();
            if (extras != null) {
                JSONObject jSONObject5 = new JSONObject();
                for (String str4 : extras.keySet()) {
                    jSONObject5.put(str4, extras.get(str4));
                }
                jSONObject4.put(a.InterfaceC0463a.hnadsd, jSONObject5);
            }
            com.getui.gtc.i.c.a.a("HW-SF cur data = " + jSONObject4.toString());
            jSONArray.put(jSONObject4);
        } catch (Throwable th2) {
            com.getui.gtc.i.c.a.b(th2);
        }
    }
}
