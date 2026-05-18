package cn.fly.verify.pure.core;

import android.text.TextUtils;
import android.util.Log;
import cn.fly.verify.ab;
import cn.fly.verify.ae;
import cn.fly.verify.ag;
import cn.fly.verify.ah;
import cn.fly.verify.util.dh;
import cn.fly.verify.util.g;
import cn.fly.verify.util.h;
import java.util.ArrayList;
import java.util.HashMap;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public class c {

    /* renamed from: a, reason: collision with root package name */
    private static boolean f1620a;

    private static Integer a(HashMap hashMap, String str, Integer num) {
        if (hashMap != null && hashMap.containsKey(str)) {
            Object obj = hashMap.get(str);
            if (obj instanceof Integer) {
                return (Integer) obj;
            }
        }
        return num;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void b(final cn.fly.verify.d dVar) {
        final a aVar;
        HashMap<String, a> c = a.c();
        if (c == null || (aVar = c.get("CMCC")) == null || !aVar.a()) {
            return;
        }
        new g() { // from class: cn.fly.verify.pure.core.c.2
            @Override // cn.fly.verify.util.g
            public void safeRun() {
                new ab().a(cn.fly.verify.util.a.c(), a.this.b, dVar);
            }
        }.newThreadStart();
    }

    private static void c(HashMap hashMap, boolean z) {
        int i;
        int i2;
        int i3;
        int i4;
        HashMap a2;
        boolean z2;
        cn.fly.verify.e a3;
        String str;
        HashMap a4;
        HashMap a5;
        HashMap a6;
        ah.a().c(a(hashMap, "cdnKey", "LphSZLqaUeFdyaQq"));
        ah.a().g(a(hashMap, "cmPreReqUrl", "http://crbt.i139.cn:8181/may/pretoken/V2"));
        HashMap a7 = a(hashMap, "clientConfig", (HashMap) null);
        if (a7 != null) {
            ah.a().c(a(a7, "oppoNet", (Integer) 0).intValue());
            boolean a8 = a(a7, "autoPre", false);
            cn.fly.verify.e.a().b("[FlyVerify] ==>%s", "autoPre = " + a8);
            ah.a().a(a8);
            ArrayList<String> a9 = a(a7, "notUpload", (ArrayList) null);
            if (a9 != null && !a9.isEmpty()) {
                ah.a().a(a9);
            }
            ah.a().a(Boolean.valueOf(a(a7, "unknownTry", (Integer) 0).intValue() == 1));
            ah.a().d(a(a7, "autoRefresh", (Integer) 1).intValue());
            ah.a().e(a(a7, "logSwitch", (Integer) 1).intValue());
            ah.a().f(a(a7, "cmSwitchData", (Integer) 1).intValue());
            ah.a().g(a(a7, "cuSwitchData", (Integer) 1).intValue());
            ah.a().h(a(a7, "subIdEnable", (Integer) 1).intValue());
            ah.a().i(a(a7, "subIdsEnable", (Integer) 1).intValue());
            ah.a().j(a(a7, "slotsEnable", (Integer) 1).intValue());
            ah.a().d(a(a7, "factoryBlst", (String) null));
            ah.a().k(a(a7, "isOperatorCode", (Integer) 0).intValue());
            ah.a().l(a(a7, "switchTimeout", (Integer) 3000).intValue());
            ah.a().m(a(a7, "ignoreSwitchError", (Integer) 1).intValue());
            ah.a().n(a(a7, "preVerifyWay", (Integer) 0).intValue());
            ah.a().o(a(a7, "verifyWay", (Integer) 0).intValue());
            ah.a().p(a(a7, "preTimeout", (Integer) 5000).intValue());
            ah.a().q(a(a7, "verifyTimeout", (Integer) 5000).intValue());
            ah.a().r(a(a7, "cmExpire", (Integer) 0).intValue());
            ah.a().s(a(a7, "checkAppId", (Integer) 0).intValue());
            ah.a().t(a(a7, "switchType", (Integer) 0).intValue());
            ah.a().e(a(a7, "cmIp", (String) null));
            i = a(a7, "useNewCmccConfAndPreType", (Integer) 1).intValue();
            ah.a().u(a(a7, "cmVerifyCacheExpire", (Integer) 2).intValue());
            ah.a().v(a(a7, "jsUseBackup", (Integer) 0).intValue());
        } else {
            i = 1;
        }
        HashMap hashMap2 = new HashMap();
        HashMap a10 = a(hashMap, "loginSwitch", (HashMap) null);
        if (a10 != null) {
            i3 = a(a10, "cucc", (Integer) 0).intValue();
            i4 = a(a10, "ctcc", (Integer) 0).intValue();
            i2 = a(a10, "cmcc", (Integer) 0).intValue();
        } else {
            i2 = 0;
            i3 = 0;
            i4 = 0;
        }
        HashMap a11 = a(hashMap, "multiLogin", (HashMap) null);
        if (a11 != null && a11.containsKey("clientId") && a11.containsKey("clientSecret")) {
            String a12 = a(a11, "clientId", (String) null);
            String a13 = a(a11, "clientSecret", (String) null);
            Integer a14 = a(a11, "channel", (Integer) null);
            String a15 = a(a11, "channelAccount", (String) null);
            if (i3 == 1) {
                hashMap2.put("CUCC", new a("CUCC", a12, a13, false, 1, a14, a15));
            }
            if (i2 == 1) {
                hashMap2.put("CMCC", new a("CMCC", a12, a13, false, 1, a14, a15));
            }
            if (i4 == 1) {
                hashMap2.put("CTCC", new a("CTCC", a12, a13, false, 1, a14, a15));
            }
        }
        if (i3 == 0 && (a6 = a(hashMap, "cuccLogin", (HashMap) null)) != null && a6.containsKey("clientId") && a6.containsKey("clientSecret")) {
            String a16 = a(a6, "clientId", (String) null);
            String a17 = a(a6, "clientSecret", (String) null);
            Integer a18 = a(a6, "channel", (Integer) null);
            String a19 = a(a6, "channelAccount", (String) null);
            ah.a().i(a(a6, "agreement", "https://msv6.wosms.cn/html/oauth/protocol2.html"));
            hashMap2.put("CUCC", new a("CUCC", a16, a17, false, 0, a18, a19));
        }
        if (i4 == 0 && (a5 = a(hashMap, "ctccLogin", (HashMap) null)) != null && a5.containsKey("clientId") && a5.containsKey("clientSecret")) {
            hashMap2.put("CTCC", new a("CTCC", a(a5, "clientId", (String) null), a(a5, "clientSecret", (String) null), false, 0, a(a5, "channel", (Integer) null), a(a5, "channelAccount", (String) null)));
        }
        if (i2 == 0) {
            if ((i == 2 || i == 3) && (a2 = a(hashMap, "newCmccLogin", (HashMap) null)) != null && a2.containsKey("clientId") && a2.containsKey("clientSecret")) {
                a aVar = new a("CMCC", a(a2, "clientId", (String) null), a(a2, "clientSecret", ""), false, 0, a(a2, "channel", (Integer) null), a(a2, "channelAccount", (String) null));
                if (i == 2) {
                    String c = ae.c();
                    if (h.c(c) || h.d(c)) {
                        aVar.a(2);
                        a3 = cn.fly.verify.e.a();
                        str = "cmPreType == 2";
                    } else if (ah.a().E() == 0) {
                        aVar.a(4);
                        a3 = cn.fly.verify.e.a();
                        str = "cmPreType == 2 not support http";
                    } else {
                        if (ah.a().E() == 1) {
                            cn.fly.verify.e.a().a("cmPreType == 2 not support http use cm");
                            z2 = true;
                            ah.a().f(a(a2, "agreement", "https://dashboard.ccidcall.cn/docs/privacy.html"));
                        }
                        z2 = false;
                        ah.a().f(a(a2, "agreement", "https://dashboard.ccidcall.cn/docs/privacy.html"));
                    }
                    a3.a(str);
                    z2 = false;
                    ah.a().f(a(a2, "agreement", "https://dashboard.ccidcall.cn/docs/privacy.html"));
                } else {
                    z2 = false;
                }
                hashMap2.put("CMCC", aVar);
            } else {
                z2 = false;
            }
            if ((i == 1 || z2) && (a4 = a(hashMap, "cmccLogin", (HashMap) null)) != null && a4.containsKey("clientId") && a4.containsKey("clientSecret")) {
                a aVar2 = new a("CMCC", a(a4, "clientId", (String) null), a(a4, "clientSecret", (String) null), false, 0, a(a4, "channel", (Integer) null), a(a4, "channelAccount", (String) null));
                if (z2) {
                    aVar2.a(3);
                }
                hashMap2.put("CMCC", aVar2);
            }
        }
        a.a(hashMap2, z);
        b.a((HashMap<String, a>) hashMap2);
    }

    private static String a(HashMap hashMap, String str, String str2) {
        if (hashMap != null && hashMap.containsKey(str)) {
            Object obj = hashMap.get(str);
            if (obj instanceof String) {
                String str3 = (String) obj;
                if (!TextUtils.isEmpty(str3)) {
                    return str3;
                }
            }
        }
        return str2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void b(HashMap hashMap, boolean z) {
        if (hashMap == null) {
            return;
        }
        c(hashMap, z);
    }

    private static ArrayList a(HashMap hashMap, String str, ArrayList arrayList) {
        if (hashMap != null && hashMap.containsKey(str)) {
            Object obj = hashMap.get(str);
            if (obj instanceof ArrayList) {
                return (ArrayList) obj;
            }
        }
        return arrayList;
    }

    public static HashMap<String, a> a(long j, long j2, cn.fly.verify.d dVar) {
        HashMap<String, a> a2 = a(j, true);
        if (a2 != null) {
            cn.fly.verify.e.a().b("[FlyVerify] ==>%s", "get first config");
            if (dVar != null) {
                dVar.a("use_sync_cdn", "1");
            }
            return a2;
        }
        a(false);
        cn.fly.verify.e.a().b("[FlyVerify] ==>%s", "retry config");
        HashMap<String, a> a3 = a(j2, false);
        if (a3 != null && dVar != null) {
            dVar.a("use_sync_cdn", a.d() ? "2" : "3");
        }
        return a3;
    }

    private static HashMap<String, a> a(long j, boolean z) {
        int i = (int) (j / 50);
        int i2 = 0;
        while (a.c() == null && (!z || f1620a)) {
            try {
                Thread.sleep(50L);
            } catch (InterruptedException unused) {
            }
            i2++;
            if (i2 == i) {
                break;
            }
        }
        return a.c();
    }

    private static HashMap a(HashMap hashMap, String str, HashMap hashMap2) {
        if (hashMap != null && hashMap.containsKey(str)) {
            Object obj = hashMap.get(str);
            if (obj instanceof HashMap) {
                return (HashMap) obj;
            }
        }
        return hashMap2;
    }

    public static void a(final boolean z) {
        if (z) {
            f1620a = true;
        }
        new g() { // from class: cn.fly.verify.pure.core.c.1
            @Override // cn.fly.verify.util.g
            public void safeRun() {
                if (cn.fly.verify.util.a.b()) {
                    Log.e("[FlyVerify] ==>%s", "privacy is forb");
                    boolean unused = c.f1620a = false;
                } else if (!cn.fly.verify.util.a.d()) {
                    Log.e("[FlyVerify] ==>%s", "not main process");
                    boolean unused2 = c.f1620a = false;
                } else {
                    final cn.fly.verify.d dVar = new cn.fly.verify.d(cn.fly.verify.f.INIT);
                    ag.d = dVar;
                    dVar.b("start");
                    dh.a(new g() { // from class: cn.fly.verify.pure.core.c.1.1
                        /* JADX WARN: Removed duplicated region for block: B:12:0x0048 A[Catch: all -> 0x0026, VerifyException -> 0x0029, TRY_LEAVE, TryCatch #1 {VerifyException -> 0x0029, blocks: (B:4:0x0007, B:7:0x001f, B:10:0x0042, B:12:0x0048, B:16:0x006e, B:28:0x002b, B:30:0x0035, B:32:0x003b), top: B:3:0x0007, outer: #3 }] */
                        /* JADX WARN: Removed duplicated region for block: B:16:0x006e A[Catch: all -> 0x0026, VerifyException -> 0x0029, TRY_ENTER, TRY_LEAVE, TryCatch #1 {VerifyException -> 0x0029, blocks: (B:4:0x0007, B:7:0x001f, B:10:0x0042, B:12:0x0048, B:16:0x006e, B:28:0x002b, B:30:0x0035, B:32:0x003b), top: B:3:0x0007, outer: #3 }] */
                        @Override // cn.fly.verify.util.g
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct add '--show-bad-code' argument
                        */
                        public void safeRun() {
                            /*
                                Method dump skipped, instructions count: 325
                                To view this dump add '--comments-level debug' option
                            */
                            throw new UnsupportedOperationException("Method not decompiled: cn.fly.verify.pure.core.c.AnonymousClass1.C00391.safeRun():void");
                        }
                    }, true, dVar);
                }
            }
        }.newThreadStart();
    }

    private static boolean a(HashMap hashMap, String str, boolean z) {
        if (hashMap != null && hashMap.containsKey(str)) {
            Object obj = hashMap.get(str);
            if (obj instanceof Boolean) {
                return ((Boolean) obj).booleanValue();
            }
        }
        return z;
    }
}
