package com.getui.gs.a;

import android.app.usage.UsageEvents;
import android.app.usage.UsageStatsManager;
import android.content.Context;
import android.os.Build;
import android.os.RemoteException;
import android.text.TextUtils;
import com.getui.gs.a.b;
import com.getui.gs.b.e;
import com.getui.gs.d.a;
import com.getui.gs.d.b;
import com.getui.gs.e.h;
import com.getui.gs.g.f;
import com.getui.gs.g.g;
import com.getui.gs.h.b;
import com.getui.gs.ias.core.GsConfig;
import com.getui.gs.sdk.IGtcIdCallback;
import com.getui.gtc.api.GtcIdCallback;
import com.getui.gtc.api.GtcManager;
import com.getui.gtc.base.log.Logger;
import com.getui.gtc.base.util.CommonUtil;
import com.getui.gtc.base.util.NetworkUtil;
import com.getui.gtc.dim.Caller;
import com.getui.gtc.dim.DimManager;
import com.getui.gtc.server.ServerManager;
import com.huawei.hms.support.api.entity.common.CommonConstant;
import com.huawei.openalliance.ad.constant.ba;
import com.umeng.analytics.pro.aw;
import com.umeng.analytics.pro.bm;
import com.umeng.socialize.net.utils.SocializeProtocolConstants;
import com.xiaomi.mipush.sdk.Constants;
import com.yfanads.android.adx.thirdpart.filedownload.model.FileDownloadModel;
import com.zjwh.android_wh_physicalfitness.utils.CacheDataUtils;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public final class c {
    private static IGtcIdCallback d;

    /* renamed from: a, reason: collision with root package name */
    private static final AtomicBoolean f4558a = new AtomicBoolean(false);
    private static final AtomicInteger b = new AtomicInteger(0);
    private static final List<Runnable> c = new ArrayList();
    private static volatile boolean e = false;
    private static final AtomicBoolean f = new AtomicBoolean(false);
    private static long g = System.currentTimeMillis();
    private static final AtomicBoolean h = new AtomicBoolean(false);
    private static volatile boolean i = true;
    private static volatile long j = 0;
    private static volatile boolean k = false;
    private static boolean l = false;
    private static long m = 0;

    public static String b(String str) {
        final String optString;
        final JSONObject optJSONObject;
        HashMap hashMap = new HashMap();
        try {
            JSONObject jSONObject = new JSONObject(str);
            optString = jSONObject.optString("action");
            optJSONObject = jSONObject.optJSONObject("params");
        } catch (Throwable th) {
            b.a.f4600a.f4599a.e(th);
            hashMap.put("result", Boolean.FALSE);
        }
        if (aw.f11210a.equals(optString)) {
            hashMap.put("result", Boolean.TRUE);
            hashMap.put("sdkVersion", "GSIDO-1.4.12.0");
            return hashMap.toString();
        }
        if (optJSONObject == null) {
            hashMap.put("result", Boolean.FALSE);
            return hashMap.toString();
        }
        a(new Runnable() { // from class: com.getui.gs.a.c.12
            /* JADX WARN: Removed duplicated region for block: B:13:0x0040  */
            /* JADX WARN: Removed duplicated region for block: B:18:0x0051 A[Catch: all -> 0x0010, TRY_LEAVE, TryCatch #0 {all -> 0x0010, blocks: (B:2:0x0000, B:4:0x000a, B:5:0x0012, B:14:0x0043, B:18:0x0051, B:20:0x0027, B:23:0x0031), top: B:1:0x0000 }] */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void run() {
                /*
                    r5 = this;
                    org.json.JSONObject r0 = r1     // Catch: java.lang.Throwable -> L10
                    java.lang.String r1 = "attrs"
                    org.json.JSONObject r0 = r0.optJSONObject(r1)     // Catch: java.lang.Throwable -> L10
                    if (r0 != 0) goto L12
                    org.json.JSONObject r0 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L10
                    r0.<init>()     // Catch: java.lang.Throwable -> L10
                    goto L12
                L10:
                    r0 = move-exception
                    goto L67
                L12:
                    java.lang.String r1 = "getui_icafp"
                    r2 = 1
                    r0.put(r1, r2)     // Catch: java.lang.Throwable -> L10
                    java.lang.String r1 = r2     // Catch: java.lang.Throwable -> L10
                    int r3 = r1.hashCode()     // Catch: java.lang.Throwable -> L10
                    r4 = 1570(0x622, float:2.2E-42)
                    if (r3 == r4) goto L31
                    r4 = 1571(0x623, float:2.201E-42)
                    if (r3 == r4) goto L27
                    goto L3b
                L27:
                    java.lang.String r3 = "14"
                    boolean r1 = r1.equals(r3)     // Catch: java.lang.Throwable -> L10
                    if (r1 == 0) goto L3b
                    r1 = r2
                    goto L3c
                L31:
                    java.lang.String r3 = "13"
                    boolean r1 = r1.equals(r3)     // Catch: java.lang.Throwable -> L10
                    if (r1 == 0) goto L3b
                    r1 = 0
                    goto L3c
                L3b:
                    r1 = -1
                L3c:
                    java.lang.String r3 = "ext"
                    if (r1 == 0) goto L51
                    if (r1 == r2) goto L43
                    goto L50
                L43:
                    com.getui.gs.d.b r1 = com.getui.gs.d.b.a.a()     // Catch: java.lang.Throwable -> L10
                    org.json.JSONObject r4 = r1     // Catch: java.lang.Throwable -> L10
                    java.lang.String r3 = r4.optString(r3)     // Catch: java.lang.Throwable -> L10
                    r1.a(r0, r3, r2)     // Catch: java.lang.Throwable -> L10
                L50:
                    return
                L51:
                    com.getui.gs.d.b r1 = com.getui.gs.d.b.a.a()     // Catch: java.lang.Throwable -> L10
                    org.json.JSONObject r2 = r1     // Catch: java.lang.Throwable -> L10
                    java.lang.String r4 = "eventId"
                    java.lang.String r2 = r2.optString(r4)     // Catch: java.lang.Throwable -> L10
                    org.json.JSONObject r4 = r1     // Catch: java.lang.Throwable -> L10
                    java.lang.String r3 = r4.optString(r3)     // Catch: java.lang.Throwable -> L10
                    r1.a(r2, r0, r3)     // Catch: java.lang.Throwable -> L10
                    return
                L67:
                    java.lang.StringBuilder r1 = new java.lang.StringBuilder
                    java.lang.String r2 = "onBridgeEvent failed, cause: "
                    r1.<init>(r2)
                    java.lang.String r2 = r0.getMessage()
                    r1.append(r2)
                    java.lang.String r1 = r1.toString()
                    com.getui.gs.h.a.c(r1)
                    java.lang.String r1 = "onBridgeEvent failed"
                    com.getui.gs.h.b.a(r1, r0)
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.getui.gs.a.c.AnonymousClass12.run():void");
            }
        });
        hashMap.put("result", Boolean.TRUE);
        return hashMap.toString();
    }

    public static void c() {
        a(new Runnable() { // from class: com.getui.gs.a.c.2
            @Override // java.lang.Runnable
            public final void run() {
                f fVar;
                f fVar2;
                f fVar3;
                try {
                    long currentTimeMillis = System.currentTimeMillis();
                    if (c.m == 0) {
                        fVar3 = f.a.f4594a;
                        fVar3.a(currentTimeMillis);
                        c.p();
                    } else if (currentTimeMillis - c.m <= com.getui.gs.ias.core.a.a()) {
                        com.getui.gs.h.a.a("onActivityResumed: session update");
                        fVar = f.a.f4594a;
                        fVar.a(currentTimeMillis, false);
                    } else {
                        com.getui.gs.h.a.a("onActivityResumed: more than " + com.getui.gs.ias.core.a.a() + " from last end time, create a new session");
                        fVar2 = f.a.f4594a;
                        fVar2.b(currentTimeMillis);
                    }
                } catch (Throwable th) {
                    b.a.f4600a.f4599a.e("onActivityResumed error: " + th.getMessage());
                    com.getui.gs.h.a.c("onActivityResumed error: " + th.getMessage());
                }
            }
        });
    }

    public static void d() {
        a(new Runnable() { // from class: com.getui.gs.a.c.3
            @Override // java.lang.Runnable
            public final void run() {
                f fVar;
                f fVar2;
                try {
                    long unused = c.m = System.currentTimeMillis();
                    com.getui.gs.h.a.a("onActivityPaused: session update，" + c.m);
                    fVar = f.a.f4594a;
                    fVar.a(c.m, true);
                    fVar2 = f.a.f4594a;
                    fVar2.c(c.m);
                } catch (Throwable th) {
                    b.a.f4600a.f4599a.e("onActivityPaused error: " + th.getMessage());
                    com.getui.gs.h.a.c("onActivityPaused error: " + th.getMessage());
                }
            }
        });
    }

    public static void e() {
        a(new Runnable() { // from class: com.getui.gs.a.c.4
            @Override // java.lang.Runnable
            public final void run() {
                f fVar;
                try {
                    fVar = f.a.f4594a;
                    fVar.a();
                } catch (Throwable th) {
                    b.a.f4600a.f4599a.e("onActivityDestroyed error: " + th.getMessage());
                }
            }
        });
    }

    public static /* synthetic */ void h() {
        f fVar;
        e eVar;
        e eVar2;
        e eVar3;
        e eVar4;
        e eVar5;
        e eVar6;
        e eVar7;
        e eVar8;
        try {
            com.getui.gs.h.a.a("onSdkInit: this is a new session");
            fVar = f.a.f4594a;
            com.getui.gs.g.c.a();
            eVar = e.a.f4572a;
            long a2 = eVar.f4571a.a(6);
            eVar2 = e.a.f4572a;
            long a3 = eVar2.f4571a.a(7);
            if (a2 > 0 && a3 > a2) {
                b.a.f4600a.f4599a.d("Type11 history: last session found，(" + a2 + ", " + a3 + ")");
                fVar.a(11, a2, a3);
            }
            eVar3 = e.a.f4572a;
            long d2 = eVar3.f4571a.d();
            eVar4 = e.a.f4572a;
            long a4 = eVar4.f4571a.a(5);
            if (d2 > 0 && a4 > d2) {
                long j2 = a4 - d2;
                b.a.f4600a.f4599a.d("Type8 history: last session found，(" + d2 + ", " + a4 + ")");
                if (j2 >= GsConfig.getMinAppActiveDuration() && j2 <= GsConfig.getMaxAppActiveDuration()) {
                    fVar.a(8, d2, a4);
                }
                b.a.f4600a.f4599a.d("Type8 history: the last session duration " + j2 + " is invalid, must be the area of " + GsConfig.getMinAppActiveDuration() + Constants.WAVE_SEPARATOR + GsConfig.getMaxAppActiveDuration());
            }
            com.getui.gs.g.c.b();
            long currentTimeMillis = System.currentTimeMillis();
            b.a.f4600a.f4599a.d("type init : ".concat(String.valueOf(currentTimeMillis)));
            eVar5 = e.a.f4572a;
            eVar5.f4571a.a(4, currentTimeMillis);
            eVar6 = e.a.f4572a;
            eVar6.f4571a.a(5, currentTimeMillis);
            eVar7 = e.a.f4572a;
            eVar7.f4571a.a(6, currentTimeMillis);
            eVar8 = e.a.f4572a;
            eVar8.f4571a.a(7, currentTimeMillis);
            b.a.f4600a.f4599a.d("Type11 onNewSession: new session created");
            fVar.a(11, currentTimeMillis, currentTimeMillis);
            fVar.a(currentTimeMillis);
            a(new Runnable() { // from class: com.getui.gs.a.c.13
                @Override // java.lang.Runnable
                public final void run() {
                    f fVar2;
                    final g gVar;
                    String str;
                    fVar2 = f.a.f4594a;
                    fVar2.b();
                    gVar = g.a.f4597a;
                    Context a5 = d.a();
                    int i2 = Build.VERSION.SDK_INT;
                    if (i2 < 28) {
                        str = "ue-queryAndUpload :  sdk version < 28";
                    } else if (com.getui.gs.c.a.a("sdk.ido.type20.enable", false)) {
                        UsageStatsManager usageStatsManager = (UsageStatsManager) a5.getSystemService("usagestats");
                        gVar.f4595a = usageStatsManager;
                        if (usageStatsManager != null && i2 >= 28) {
                            com.getui.gs.h.c.b().execute(new Runnable() { // from class: com.getui.gs.g.g.1
                                @Override // java.lang.Runnable
                                public final void run() {
                                    com.getui.gs.b.e eVar9;
                                    UsageEvents queryEventsForSelf;
                                    String join;
                                    com.getui.gs.b.e eVar10;
                                    try {
                                        if (g.this.f4595a != null && Build.VERSION.SDK_INT >= 28) {
                                            eVar9 = e.a.f4572a;
                                            long a6 = eVar9.f4571a.a(32);
                                            long currentTimeMillis2 = System.currentTimeMillis();
                                            if (a6 > 0 && currentTimeMillis2 - a6 < 10000) {
                                                com.getui.gs.h.a.a("ue-queryAndUpload : last query time is too short, ".concat(String.valueOf(a6)));
                                                return;
                                            }
                                            com.getui.gs.h.a.a("ue-queryAndUpload : qefs, [" + a6 + "," + currentTimeMillis2 + "]");
                                            queryEventsForSelf = g.this.f4595a.queryEventsForSelf(a6, currentTimeMillis2);
                                            HashSet hashSet = new HashSet();
                                            while (queryEventsForSelf.hasNextEvent()) {
                                                UsageEvents.Event event = new UsageEvents.Event();
                                                queryEventsForSelf.getNextEvent(event);
                                                hashSet.add(String.valueOf(event.getEventType()));
                                            }
                                            if (hashSet.isEmpty()) {
                                                com.getui.gs.h.a.a("ue-queryAndUpload : no usage event");
                                                join = "noUsageEvent";
                                            } else {
                                                join = String.join(",", hashSet);
                                            }
                                            JSONObject jSONObject = new JSONObject();
                                            jSONObject.put("eventTypes", join);
                                            jSONObject.put("s11", com.getui.gs.h.f.a());
                                            String server = ServerManager.getServer("ido.as");
                                            JSONObject a7 = com.getui.gs.e.d.a();
                                            JSONArray jSONArray = new JSONArray();
                                            a7.put("data", jSONArray);
                                            jSONArray.put(jSONObject);
                                            String jSONObject2 = a7.toString();
                                            try {
                                                h.a(server, "%s/sdk/v2/used", "upload usage", jSONObject2);
                                            } catch (Throwable th) {
                                                if (!(th instanceof IOException) || !ServerManager.switchServer("ido.as", server)) {
                                                    throw th;
                                                }
                                                h.a(server, "%s/sdk/v2/used", "upload usage", jSONObject2);
                                            }
                                            eVar10 = e.a.f4572a;
                                            eVar10.f4571a.a(32, currentTimeMillis2);
                                        }
                                    } catch (Throwable th2) {
                                        b.a.f4600a.f4599a.e(th2);
                                    }
                                }
                            });
                            com.getui.gs.g.d.a();
                            c.m();
                        }
                        str = "ue-queryAndUpload : usageStatsManager is null or sdk version < 28";
                    } else {
                        str = "ue-queryAndUpload : type20 is disabled";
                    }
                    com.getui.gs.h.a.a(str);
                    com.getui.gs.g.d.a();
                    c.m();
                }
            });
        } catch (Throwable th) {
            com.getui.gs.h.b.a("onSdkInit error: ", th);
            com.getui.gs.h.a.c("onSdkInit error: " + th.getMessage());
        }
    }

    public static /* synthetic */ void i() {
        e eVar;
        if (e) {
            eVar = e.a.f4572a;
            if (eVar.f4571a.a() <= 0) {
                return;
            }
        }
        if (d == null || f.getAndSet(true)) {
            return;
        }
        d.onGetGtcId(d.f());
    }

    public static /* synthetic */ void j() {
        List<Runnable> list = c;
        ArrayList arrayList = new ArrayList(list);
        list.clear();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            a((Runnable) it.next());
        }
    }

    public static /* synthetic */ boolean k() {
        k = false;
        return false;
    }

    public static /* synthetic */ void m() {
        com.getui.gs.d.b bVar;
        try {
            c(false);
            if (!com.getui.gs.ias.core.a.a("$app_start")) {
                bVar = b.a.f4581a;
                bVar.a("$app_start", (JSONObject) null, (String) null);
            }
        } catch (Throwable th) {
            b.a.f4600a.f4599a.e("presetEvent error: " + th.getMessage());
            com.getui.gs.h.a.c("presetEvent error: " + th.getMessage());
        }
        if (CommonUtil.isAppForeground()) {
            p();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void p() {
        com.getui.gs.d.b bVar;
        if (l) {
            return;
        }
        try {
            com.getui.gs.h.a.a("onForegroundEvent");
            if (!com.getui.gs.ias.core.a.a("$foreground_start")) {
                bVar = b.a.f4581a;
                bVar.a("$foreground_start", (JSONObject) null, (String) null);
            }
            l = true;
        } catch (Throwable th) {
            b.a.f4600a.f4599a.e("onForegroundEvent error: " + th.getMessage());
            com.getui.gs.h.a.c("onForegroundEvent error: " + th.getMessage());
        }
    }

    public static String a() {
        e eVar;
        if (b.get() != 2) {
            com.getui.gs.h.a.b("getGtcId failed, sdk not init.");
            return "";
        }
        if (e) {
            eVar = e.a.f4572a;
            if (eVar.f4571a.a() <= 0) {
                return "";
            }
        }
        return d.f();
    }

    public static void b() {
        try {
            a("timer loop");
        } catch (Throwable th) {
            b.a.f4600a.f4599a.e(th);
        }
    }

    public static void c(final String str) {
        if (str == null) {
            com.getui.gs.h.a.c("setUserId failed, userId is null");
        } else {
            a(new Runnable() { // from class: com.getui.gs.a.c.5
                @Override // java.lang.Runnable
                public final void run() {
                    e eVar;
                    try {
                        eVar = e.a.f4572a;
                        com.getui.gs.b.b bVar = eVar.f4571a;
                        String str2 = str;
                        if (bVar.a(52, str2.getBytes())) {
                            bVar.f4570a.put(52, str2);
                        }
                    } catch (Throwable th) {
                        com.getui.gs.h.a.c("setUserId failed: " + th.getMessage());
                        com.getui.gs.h.b.a("setUserId failed", th);
                    }
                }
            });
        }
    }

    public static void a(Context context) {
        if (f4558a.getAndSet(true)) {
            com.getui.gs.h.a.a("gs preInit has already been invoked");
            return;
        }
        com.getui.gs.h.a.a("gs preInit start ");
        if (CommonUtil.isMainProcess()) {
            com.getui.gs.g.b.a(context);
        }
    }

    public static void b(final Context context) {
        if (!f4558a.get()) {
            throw new IllegalStateException("gs preInit method must be invoked before init");
        }
        AtomicInteger atomicInteger = b;
        if (atomicInteger.get() == 1 || atomicInteger.get() == 2) {
            throw new IllegalStateException("gs init method has already been invoked");
        }
        if (context == null) {
            throw new IllegalArgumentException("context cannot be null");
        }
        if (!CommonUtil.isMainProcess()) {
            throw new IllegalStateException("gs must init at the main process");
        }
        atomicInteger.set(1);
        com.getui.gs.h.a.a("gs init start : GSIDO-1.4.12.0");
        com.getui.gs.g.b.a(context);
        com.getui.gs.h.c.a().execute(new Runnable() { // from class: com.getui.gs.a.c.1
            @Override // java.lang.Runnable
            public final void run() {
                try {
                    d.a(context);
                    d.a(GtcManager.getInstance().initialize(context, Caller.IDO, new GtcIdCallback.Stub() { // from class: com.getui.gs.a.c.1.1
                        @Override // com.getui.gtc.api.GtcIdCallback
                        public final void onFailure(String str) throws RemoteException {
                            com.getui.gs.h.a.c("gs init failed: cause gtc init onFailure: ".concat(String.valueOf(str)));
                            b.a.f4600a.f4599a.e("gs init failed: cause gtc init onFailure: ".concat(String.valueOf(str)));
                            c.b.set(0);
                            c.c.clear();
                        }

                        @Override // com.getui.gtc.api.GtcIdCallback
                        public final void onSuccess(String str) throws RemoteException {
                            if (d.e().equals(str)) {
                                return;
                            }
                            d.a(str);
                        }
                    }));
                    d.b(context);
                    com.getui.gs.c.a.a(d.a());
                    c.h();
                    c.b.set(2);
                    GsConfig.idoEnable(context, true);
                    c.i();
                    com.getui.gs.h.a.a("gs init success: appid = " + d.d() + ", gtcId = " + d.e() + ", " + d.f());
                    if (TextUtils.isEmpty(d.e())) {
                        b.a.f4600a.f4599a.e(d.d() + " , gtcId is empty!!!!!");
                    }
                    c.j();
                    c.a("init");
                } catch (Throwable th) {
                    com.getui.gs.h.a.c("gs init failed, cause: " + th.getMessage());
                    com.getui.gs.h.b.a("gs init failed", th);
                    c.b.set(0);
                    c.c.clear();
                }
            }
        });
    }

    private static void c(boolean z) throws Throwable {
        com.getui.gs.d.b bVar;
        if (com.getui.gs.ias.core.a.a(CommonConstant.SCOPE.SCOPE_ACCOUNT_PROFILE)) {
            return;
        }
        bVar = b.a.f4581a;
        bVar.a((JSONObject) null, (String) null, z);
    }

    public static void a(IGtcIdCallback iGtcIdCallback) {
        d = iGtcIdCallback;
    }

    public static void b(final String str, final JSONObject jSONObject) {
        a(new Runnable() { // from class: com.getui.gs.a.c.11
            @Override // java.lang.Runnable
            public final void run() {
                com.getui.gs.d.b bVar;
                try {
                    bVar = b.a.f4581a;
                    String str2 = str;
                    JSONObject jSONObject2 = jSONObject;
                    String[] strArr = b.a.f4557a;
                    com.getui.gs.d.b.a(str2);
                    com.getui.gs.d.a a2 = com.getui.gs.d.b.a(str2, a.EnumC0389a.TYPE_NORMAL, jSONObject2, "");
                    JSONObject jSONObject3 = a2.e;
                    Iterator<String> keys = jSONObject3.keys();
                    while (keys.hasNext()) {
                        String next = keys.next();
                        if (TextUtils.isEmpty(next)) {
                            throw new IllegalArgumentException("the property key can't be empty");
                        }
                        if (!com.getui.gs.d.b.a(next, strArr)) {
                            if (a2.d != a.EnumC0389a.TYPE_PROFILE && next.startsWith("$")) {
                                throw new IllegalArgumentException("the property key can't start with $");
                            }
                            int length = next.length();
                            if (length <= 0 || length > 128) {
                                throw new IllegalArgumentException("The length of key must be > 0 && <= 128: ".concat(next));
                            }
                            Object obj = jSONObject3.get(next);
                            if (!(obj instanceof String) && !(obj instanceof Number) && !(obj instanceof Boolean) && !(obj instanceof Date)) {
                                throw new IllegalArgumentException("the property value must be instance of String/Number/Boolean/Date");
                            }
                            if (obj instanceof Date) {
                                jSONObject3.put(next, new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault()).format((Date) obj));
                            }
                        }
                    }
                    a2.i = new JSONObject();
                    bVar.b(a2);
                    com.getui.gs.h.a.a("onPopupEvent: ".concat(String.valueOf(a2)));
                    bVar.a(a2, true);
                } catch (Throwable th) {
                    com.getui.gs.h.a.c("onPopupEvent failed, cause: " + th.getMessage());
                    com.getui.gs.h.b.a("onPopupEvent failed", th);
                }
            }
        });
    }

    public static boolean c(Context context) {
        try {
        } catch (Throwable th) {
            com.getui.gs.h.a.a("close error: " + th.getMessage());
            b.a.f4600a.f4599a.e(th);
        }
        if (b.getAndSet(-1) == 2) {
            com.getui.gs.g.d.b();
            GsConfig.idoEnable(context, false);
            com.getui.gs.h.a.a("close success");
            return true;
        }
        com.getui.gs.h.a.a("close failed, sdk not init.");
        return false;
    }

    private static void a(Runnable runnable) {
        int i2 = b.get();
        if (i2 == -1) {
            com.getui.gs.h.a.a("task can't be exec, sdk is closed");
            return;
        }
        if (i2 == 1) {
            c.add(runnable);
            return;
        }
        if (i2 == 2) {
            com.getui.gs.h.c.a().execute(runnable);
        } else {
            if (!f4558a.get()) {
                throw new IllegalStateException("please init gs firstly : ".concat(String.valueOf(i2)));
            }
            com.getui.gs.h.a.a("gs init not invoked, cache request");
            c.add(runnable);
        }
    }

    public static void b(final String str, final JSONObject jSONObject, final String str2) {
        a(new Runnable() { // from class: com.getui.gs.a.c.9
            @Override // java.lang.Runnable
            public final void run() {
                com.getui.gs.d.b bVar;
                try {
                    bVar = b.a.f4581a;
                    bVar.a(str, jSONObject, str2);
                } catch (Throwable th) {
                    com.getui.gs.h.a.c("onEvent failed, eventId=" + str + ", cause: " + th.getMessage());
                    StringBuilder sb = new StringBuilder("onEvent failed, eventId=");
                    sb.append(str);
                    com.getui.gs.h.b.a(sb.toString(), th);
                }
            }
        });
    }

    public static void a(String str) throws Throwable {
        e eVar;
        long currentTimeMillis;
        e eVar2;
        e eVar3;
        e eVar4;
        e eVar5;
        e eVar6;
        String str2;
        Logger logger;
        e eVar7;
        e eVar8;
        e eVar9;
        e eVar10;
        e eVar11;
        eVar = e.a.f4572a;
        if (eVar.f4571a.a() > 0) {
            eVar11 = e.a.f4572a;
            currentTimeMillis = eVar11.f4571a.a();
        } else {
            currentTimeMillis = System.currentTimeMillis();
        }
        g = currentTimeMillis;
        long j2 = g;
        long random = ((long) (Math.random() * (r7[1] - r9))) + com.getui.gs.ias.core.a.c()[0];
        long currentTimeMillis2 = System.currentTimeMillis();
        Date a2 = com.getui.gs.h.d.a(currentTimeMillis2);
        Date a3 = com.getui.gs.h.d.a(j2);
        long time = a2.getTime();
        boolean z = time != a3.getTime() && currentTimeMillis2 >= time + random;
        b.a.f4600a.f4599a.d("crossDay(" + str + ") ret : " + z);
        if (z) {
            k = true;
            b.a.f4600a.f4599a.d("trigger preset type14");
            c(true);
        }
        AtomicBoolean atomicBoolean = h;
        if (atomicBoolean.getAndSet(true)) {
            return;
        }
        if (!NetworkUtil.isNetWorkAvailable(d.a())) {
            b.a.f4600a.f4599a.d("bindAction upload task is waiting for network");
            atomicBoolean.set(false);
            return;
        }
        long currentTimeMillis3 = System.currentTimeMillis();
        if (!i && currentTimeMillis3 - j < com.getui.gs.c.a.a("sdk.ido.bind.min", 60000L)) {
            atomicBoolean.set(false);
            return;
        }
        try {
            eVar2 = e.a.f4572a;
            final long a4 = eVar2.f4571a.a();
            boolean z2 = k;
            eVar3 = e.a.f4572a;
            String a5 = eVar3.f4571a.a(1, "");
            String b2 = com.getui.gs.h.d.b(d.a());
            b.a.f4600a.f4599a.d("checkPushCid: cacheId(" + a5 + "), newId(" + b2 + ")");
            boolean z3 = (TextUtils.isEmpty(b2) || b2.equalsIgnoreCase(a5)) ? false : true;
            if (z3) {
                b.a.f4600a.f4599a.d("need b: cid changed");
                eVar10 = e.a.f4572a;
                com.getui.gs.b.b bVar = eVar10.f4571a;
                if (bVar.a(1, b2.getBytes())) {
                    bVar.f4570a.put(1, b2);
                }
            }
            eVar4 = e.a.f4572a;
            String a6 = eVar4.f4571a.a(50, "");
            String e2 = d.e();
            b.a.f4600a.f4599a.d("checkGtcId: cacheId(" + a6 + "), newId(" + e2 + ")");
            boolean z4 = (TextUtils.isEmpty(e2) || e2.equalsIgnoreCase(a6)) ? false : true;
            if (z4) {
                b.a.f4600a.f4599a.d("need b: gtc id changed");
                eVar9 = e.a.f4572a;
                com.getui.gs.b.b bVar2 = eVar9.f4571a;
                if (bVar2.a(50, e2.getBytes())) {
                    bVar2.f4570a.put(50, e2);
                }
            }
            boolean z5 = z4 | z3;
            eVar5 = e.a.f4572a;
            String a7 = eVar5.f4571a.a(51, "");
            String b3 = com.getui.gs.h.a.a.b();
            b.a.f4600a.f4599a.d("checkOAId: cacheId(" + a7 + "), newId(" + b3 + ")");
            boolean z6 = (TextUtils.isEmpty(b3) || b3.equalsIgnoreCase(a7)) ? false : true;
            if (z6) {
                b.a.f4600a.f4599a.d("need b: oa id changed");
                eVar8 = e.a.f4572a;
                com.getui.gs.b.b bVar3 = eVar8.f4571a;
                if (bVar3.a(51, b3.getBytes())) {
                    bVar3.f4570a.put(51, b3);
                }
            }
            boolean z7 = z5 | z6;
            eVar6 = e.a.f4572a;
            String a8 = eVar6.f4571a.a(53, "");
            String a9 = com.getui.gs.h.d.a();
            b.a.f4600a.f4599a.d("checkOneAid: cacheId(" + a8 + "), newId(" + a9 + ")");
            boolean z8 = (TextUtils.isEmpty(a9) || a9.equalsIgnoreCase(a8)) ? false : true;
            if (z8) {
                b.a.f4600a.f4599a.d("need b: one aid changed");
                eVar7 = e.a.f4572a;
                com.getui.gs.b.b bVar4 = eVar7.f4571a;
                if (bVar4.a(53, a9.getBytes())) {
                    bVar4.f4570a.put(53, a9);
                }
            }
            if (!(z7 | z8)) {
                long b4 = com.getui.gs.ias.core.a.b();
                if (a4 == 0) {
                    str2 = "need b: never b";
                    logger = b.a.f4600a.f4599a;
                } else if (currentTimeMillis3 - a4 > b4) {
                    str2 = "need b: last b has ben greater than interval, ".concat(String.valueOf(b4));
                    logger = b.a.f4600a.f4599a;
                } else if (!z2) {
                    atomicBoolean.set(false);
                    return;
                } else {
                    str2 = "need b: trigger crossDay";
                    logger = b.a.f4600a.f4599a;
                }
                logger.d(str2);
            }
            j = currentTimeMillis3;
            b.a.f4600a.f4599a.d("checkBind: bind start");
            com.getui.gs.h.c.b().execute(new Runnable() { // from class: com.getui.gs.a.c.6
                @Override // java.lang.Runnable
                public final void run() {
                    e eVar12;
                    e eVar13;
                    e eVar14;
                    try {
                        String e3 = d.e();
                        int i2 = a4 == 0 ? 1 : 0;
                        JSONObject a10 = com.getui.gs.e.d.a();
                        a10.put("gtcid", e3);
                        a10.put("action", "bind");
                        a10.put("uid", d.l());
                        a10.put("userType", d.m());
                        a10.put("oneId", d.n());
                        a10.put("appType", "app");
                        a10.put("pkgName", d.h());
                        a10.put(CacheDataUtils.DEVICE_KEY_VERSION_NAME, d.g());
                        a10.put(ba.aX, d.k());
                        a10.put("channelId", d.i());
                        a10.put("isFirst", i2);
                        String str3 = (String) DimManager.getInstance().get(com.getui.gs.h.a.a.a("dim-2-1-1-1").useExpiredCacheForReserve(true).build());
                        String str4 = "";
                        if (str3 == null) {
                            str3 = "";
                        }
                        a10.put("imei", str3);
                        String str5 = (String) DimManager.getInstance().get(com.getui.gs.h.a.a.a("dim-2-1-3-1").useExpiredCacheForReserve(true).build());
                        if (str5 == null) {
                            str5 = "";
                        }
                        a10.put(SocializeProtocolConstants.PROTOCOL_KEY_MAC, str5);
                        a10.put("extended", com.getui.gs.h.d.a(d.a()) ? "1" : "0");
                        a10.put("phoneBrand", com.getui.gs.h.g.a());
                        String str6 = (String) DimManager.getInstance().get(com.getui.gs.h.a.a.a("dim-2-1-2-1").useExpiredCacheForReserve(true).build());
                        if (str6 == null) {
                            str6 = "";
                        }
                        a10.put("imsi", str6);
                        a10.put("phoneModel", com.getui.gs.h.g.c());
                        String str7 = (String) DimManager.getInstance().get(com.getui.gs.h.a.a.a("dim-2-1-7-1").storageCacheValidTime(0L).useExpiredCacheForReserve(true).build());
                        if (str7 == null) {
                            str7 = "";
                        }
                        a10.put(CacheDataUtils.DEVICE_KEY_ANDROID_ID, str7);
                        a10.put("systemVersion", com.getui.gs.h.a.a.a());
                        a10.put("sdkVersion", d.j());
                        String str8 = (String) DimManager.getInstance().get(com.getui.gs.h.a.a.a("dim-2-1-8-1").storageCacheValidTime(0L).useExpiredCacheForReserve(true).build());
                        if (str8 == null) {
                            str8 = "";
                        }
                        a10.put("aid", str8);
                        a10.put("idfa", "");
                        a10.put(com.hihonor.adsdk.base.g.j.e.a.hnadsw, com.getui.gs.h.a.a.b());
                        eVar12 = e.a.f4572a;
                        String a11 = eVar12.f4571a.a(1, "");
                        if (!TextUtils.isEmpty(a11)) {
                            str4 = a11;
                        }
                        a10.put(ba.D, str4);
                        a10.put("isForeground", com.getui.gs.h.d.b());
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put(FileDownloadModel.TOTAL, com.getui.gs.g.c.c());
                        jSONObject.put("s11", com.getui.gs.h.f.a());
                        a10.put(bm.ay, jSONObject);
                        com.getui.gs.e.b.a(a10.toString());
                        eVar13 = e.a.f4572a;
                        eVar13.f4571a.a(2, System.currentTimeMillis());
                        eVar14 = e.a.f4572a;
                        com.getui.gs.b.b bVar5 = eVar14.f4571a;
                        if (bVar5.a(55, e3.getBytes())) {
                            bVar5.f4570a.put(55, e3);
                        }
                        c.i();
                        boolean unused = c.i = true;
                        c.k();
                        b.a.f4600a.f4599a.d("checkBind: bind success");
                    } finally {
                        try {
                        } finally {
                        }
                    }
                }
            });
        } catch (Throwable th) {
            com.getui.gs.h.b.a("bind failed: ", th);
            h.set(false);
        }
    }

    public static void a(final String str, final JSONObject jSONObject) {
        a(new Runnable() { // from class: com.getui.gs.a.c.7
            final /* synthetic */ String c = null;

            @Override // java.lang.Runnable
            public final void run() {
                com.getui.gs.d.b bVar;
                try {
                    bVar = b.a.f4581a;
                    String str2 = str;
                    JSONObject jSONObject2 = jSONObject;
                    String str3 = this.c;
                    com.getui.gs.d.b.a(str2);
                    bVar.f4580a.put(str2, com.getui.gs.d.b.a(str2, a.EnumC0389a.TYPE_DURATION, jSONObject2, str3));
                    com.getui.gs.h.a.a("onBeginEvent: eventId=".concat(String.valueOf(str2)));
                } catch (Throwable th) {
                    com.getui.gs.h.a.c("onBeginEvent failed, eventId=" + str + ", cause: " + th.getMessage());
                    StringBuilder sb = new StringBuilder("onBeginEvent failed, eventId=");
                    sb.append(str);
                    com.getui.gs.h.b.a(sb.toString(), th);
                }
            }
        });
    }

    public static void a(final String str, final JSONObject jSONObject, final String str2) {
        a(new Runnable() { // from class: com.getui.gs.a.c.8
            @Override // java.lang.Runnable
            public final void run() {
                com.getui.gs.d.b bVar;
                try {
                    bVar = b.a.f4581a;
                    String str3 = str;
                    JSONObject jSONObject2 = jSONObject;
                    String str4 = str2;
                    com.getui.gs.d.b.a(str3);
                    if (!bVar.f4580a.containsKey(str3)) {
                        throw new IllegalStateException("eventId=" + str3 + " not begin or end already");
                    }
                    com.getui.gs.d.a a2 = com.getui.gs.d.b.a(str3, a.EnumC0389a.TYPE_DURATION, jSONObject2, str4);
                    bVar.a(a2);
                    com.getui.gs.d.a remove = bVar.f4580a.remove(str3);
                    long j2 = a2.c;
                    long j3 = remove.c;
                    a2.c = j3;
                    a2.e.put("$duration", j2 - j3);
                    com.getui.gs.h.a.a("onEndEvent: ".concat(String.valueOf(a2)));
                    bVar.a(a2, true);
                } catch (Throwable th) {
                    com.getui.gs.h.a.c("onEndEvent failed, eventId=" + str + ", cause: " + th.getMessage());
                    StringBuilder sb = new StringBuilder("onEndEvent failed, eventId=");
                    sb.append(str);
                    com.getui.gs.h.b.a(sb.toString(), th);
                }
            }
        });
    }

    public static void a(JSONObject jSONObject) {
        com.getui.gs.d.b bVar;
        try {
            bVar = b.a.f4581a;
            if (jSONObject == null) {
                throw new IllegalArgumentException("jsonObject can't be null");
            }
            Iterator<String> keys = jSONObject.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                if (TextUtils.isEmpty(next)) {
                    throw new IllegalArgumentException("the property key can't be empty");
                }
                if (next.startsWith("$")) {
                    throw new IllegalArgumentException("the property key can't start with $");
                }
                int length = next.length();
                if (length == 0 || length > 128) {
                    throw new IllegalArgumentException("The length of key must be > 0 && <= 128: ".concat(next));
                }
                Object opt = jSONObject.opt(next);
                if (!(opt instanceof String) && !(opt instanceof Number) && !(opt instanceof Boolean) && !(opt instanceof Date)) {
                    throw new IllegalArgumentException("the property value must be instance of String/Number/Boolean/Date");
                }
                if (opt instanceof Date) {
                    bVar.b.put(next, new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault()).format((Date) opt));
                } else {
                    bVar.b.put(next, opt);
                }
            }
            com.getui.gs.h.a.a("update global event properties: ".concat(String.valueOf(bVar.b.toString())));
        } catch (Throwable th) {
            com.getui.gs.h.a.c("registerEventProperties failed, cause: " + th.getMessage());
            com.getui.gs.h.b.a("registerEventProperties failed", th);
        }
    }

    public static void a(final JSONObject jSONObject, final String str) {
        a(new Runnable() { // from class: com.getui.gs.a.c.10
            @Override // java.lang.Runnable
            public final void run() {
                com.getui.gs.d.b bVar;
                try {
                    bVar = b.a.f4581a;
                    bVar.a(jSONObject, str, true);
                } catch (Throwable th) {
                    com.getui.gs.h.a.c("setProfile failed, cause: " + th.getMessage());
                    com.getui.gs.h.b.a("setProfile failed", th);
                }
            }
        });
    }

    public static void a(boolean z) {
        e = z;
    }
}
