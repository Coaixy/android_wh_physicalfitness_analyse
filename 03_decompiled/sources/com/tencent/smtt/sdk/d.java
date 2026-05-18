package com.tencent.smtt.sdk;

import android.content.Context;
import com.tencent.smtt.export.external.DexLoader;
import com.tencent.smtt.utils.TbsLog;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class d {

    /* renamed from: a, reason: collision with root package name */
    private static String f10192a = "EmergencyManager";
    private static int b = 0;
    private static int c = 1;
    private static int d = 2;
    private static int e = 3;
    private static int f = 4;
    private static int g = 5;
    private static d h;
    private long i = 60000;
    private long j = 86400000;
    private boolean k = false;

    private d() {
    }

    public static synchronized d a() {
        d dVar;
        synchronized (d.class) {
            try {
                if (h == null) {
                    h = new d();
                }
                dVar = h;
            } catch (Throwable th) {
                throw th;
            }
        }
        return dVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0095 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0051 A[Catch: all -> 0x0029, TryCatch #2 {all -> 0x0029, blocks: (B:3:0x0001, B:5:0x001d, B:6:0x0025, B:7:0x0041, B:9:0x0049, B:10:0x004d, B:11:0x0060, B:12:0x008f, B:15:0x0095, B:20:0x00a1, B:23:0x00a7, B:26:0x00ab, B:29:0x00c0, B:40:0x00cd, B:37:0x00c9, B:45:0x0051, B:48:0x002c, B:52:0x003c), top: B:2:0x0001, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0049 A[Catch: all -> 0x0029, TryCatch #2 {all -> 0x0029, blocks: (B:3:0x0001, B:5:0x001d, B:6:0x0025, B:7:0x0041, B:9:0x0049, B:10:0x004d, B:11:0x0060, B:12:0x008f, B:15:0x0095, B:20:0x00a1, B:23:0x00a7, B:26:0x00ab, B:29:0x00c0, B:40:0x00cd, B:37:0x00c9, B:45:0x0051, B:48:0x002c, B:52:0x003c), top: B:2:0x0001, inners: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private synchronized void b(final android.content.Context r11) {
        /*
            r10 = this;
            monitor-enter(r10)
            com.tencent.smtt.sdk.a.c r0 = new com.tencent.smtt.sdk.a.c     // Catch: java.lang.Throwable -> L29
            r0.<init>()     // Catch: java.lang.Throwable -> L29
            java.lang.String r1 = com.tencent.smtt.utils.b.a(r11)     // Catch: java.lang.Throwable -> L29
            r0.a(r1)     // Catch: java.lang.Throwable -> L29
            java.lang.String r1 = com.tencent.smtt.utils.b.d(r11)     // Catch: java.lang.Throwable -> L29
            r0.b(r1)     // Catch: java.lang.Throwable -> L29
            com.tencent.smtt.sdk.TbsPrivacyAccess r1 = com.tencent.smtt.sdk.TbsPrivacyAccess.AndroidVersion     // Catch: java.lang.Throwable -> L29
            boolean r1 = r1.isEnabled()     // Catch: java.lang.Throwable -> L29
            r2 = 0
            if (r1 == 0) goto L2c
            int r1 = com.tencent.smtt.utils.b.b(r11)     // Catch: java.lang.Throwable -> L29
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)     // Catch: java.lang.Throwable -> L29
        L25:
            r0.a(r1)     // Catch: java.lang.Throwable -> L29
            goto L41
        L29:
            r11 = move-exception
            goto Leb
        L2c:
            com.tencent.smtt.sdk.TbsPrivacyAccess$ConfigurablePrivacy r1 = com.tencent.smtt.sdk.TbsPrivacyAccess.ConfigurablePrivacy.ANDROID_VERSION     // Catch: java.lang.Throwable -> L29
            java.lang.String r3 = "0"
            java.lang.String r1 = com.tencent.smtt.sdk.TbsPrivacyAccess.getConfigurePrivacy(r11, r1, r3)     // Catch: java.lang.Throwable -> L29
            int r1 = java.lang.Integer.parseInt(r1)     // Catch: java.lang.Throwable -> L39
            goto L3a
        L39:
            r1 = r2
        L3a:
            if (r1 == 0) goto L41
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)     // Catch: java.lang.Throwable -> L29
            goto L25
        L41:
            com.tencent.smtt.sdk.TbsPrivacyAccess r1 = com.tencent.smtt.sdk.TbsPrivacyAccess.DeviceModel     // Catch: java.lang.Throwable -> L29
            boolean r1 = r1.isEnabled()     // Catch: java.lang.Throwable -> L29
            if (r1 == 0) goto L51
            java.lang.String r1 = com.tencent.smtt.utils.b.c(r11)     // Catch: java.lang.Throwable -> L29
        L4d:
            r0.c(r1)     // Catch: java.lang.Throwable -> L29
            goto L60
        L51:
            com.tencent.smtt.sdk.TbsPrivacyAccess$ConfigurablePrivacy r1 = com.tencent.smtt.sdk.TbsPrivacyAccess.ConfigurablePrivacy.DEVICE_MODEL     // Catch: java.lang.Throwable -> L29
            java.lang.String r3 = ""
            java.lang.String r1 = com.tencent.smtt.sdk.TbsPrivacyAccess.getConfigurePrivacy(r11, r1, r3)     // Catch: java.lang.Throwable -> L29
            boolean r3 = android.text.TextUtils.isEmpty(r1)     // Catch: java.lang.Throwable -> L29
            if (r3 != 0) goto L60
            goto L4d
        L60:
            java.lang.String r1 = "x5webview"
            r0.d(r1)     // Catch: java.lang.Throwable -> L29
            int r1 = com.tencent.smtt.sdk.QbSdk.getTbsSdkVersion()     // Catch: java.lang.Throwable -> L29
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)     // Catch: java.lang.Throwable -> L29
            r0.b(r1)     // Catch: java.lang.Throwable -> L29
            int r1 = com.tencent.smtt.sdk.QbSdk.getTbsVersion(r11)     // Catch: java.lang.Throwable -> L29
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)     // Catch: java.lang.Throwable -> L29
            r0.c(r1)     // Catch: java.lang.Throwable -> L29
            com.tencent.smtt.sdk.a.g r1 = com.tencent.smtt.sdk.a.g.a()     // Catch: java.lang.Throwable -> L29
            java.lang.String r3 = "emergence_ids"
            java.util.List r1 = r1.a(r11, r3)     // Catch: java.lang.Throwable -> L29
            java.util.Iterator r1 = r1.iterator()     // Catch: java.lang.Throwable -> L29
            java.util.ArrayList r3 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L29
            r3.<init>()     // Catch: java.lang.Throwable -> L29
        L8f:
            boolean r4 = r1.hasNext()     // Catch: java.lang.Throwable -> L29
            if (r4 == 0) goto Lcd
            java.lang.Object r4 = r1.next()     // Catch: java.lang.Throwable -> L29 java.lang.Exception -> Lc8
            java.lang.String r4 = (java.lang.String) r4     // Catch: java.lang.Throwable -> L29 java.lang.Exception -> Lc8
            boolean r5 = android.text.TextUtils.isEmpty(r4)     // Catch: java.lang.Throwable -> L29 java.lang.Exception -> Lc8
            if (r5 != 0) goto L8f
            java.lang.String[] r4 = com.tencent.smtt.sdk.a.g.a(r4)     // Catch: java.lang.Throwable -> L29 java.lang.Exception -> Lc8
            if (r4 == 0) goto L8f
            int r5 = r4.length     // Catch: java.lang.Throwable -> L29 java.lang.Exception -> Lc8
            r6 = 4
            if (r5 != r6) goto L8f
            r5 = r4[r2]     // Catch: java.lang.Throwable -> L29 java.lang.Exception -> Lc8
            int r5 = java.lang.Integer.parseInt(r5)     // Catch: java.lang.Throwable -> L29 java.lang.Exception -> Lc8
            r6 = 3
            r4 = r4[r6]     // Catch: java.lang.Throwable -> L29 java.lang.Exception -> Lc8
            long r6 = java.lang.Long.parseLong(r4)     // Catch: java.lang.Throwable -> L29 java.lang.Exception -> Lc8
            long r8 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> L29 java.lang.Exception -> Lc8
            int r4 = (r8 > r6 ? 1 : (r8 == r6 ? 0 : -1))
            if (r4 >= 0) goto L8f
            java.lang.Integer r4 = java.lang.Integer.valueOf(r5)     // Catch: java.lang.Throwable -> L29 java.lang.Exception -> Lc8
            r3.add(r4)     // Catch: java.lang.Throwable -> L29 java.lang.Exception -> Lc8
            goto L8f
        Lc8:
            r4 = move-exception
            r4.printStackTrace()     // Catch: java.lang.Throwable -> L29
            goto L8f
        Lcd:
            r0.a(r3)     // Catch: java.lang.Throwable -> L29
            com.tencent.smtt.sdk.a.e r1 = new com.tencent.smtt.sdk.a.e     // Catch: java.lang.Throwable -> L29
            com.tencent.smtt.utils.n r2 = com.tencent.smtt.utils.n.a(r11)     // Catch: java.lang.Throwable -> L29
            java.lang.String r2 = r2.j()     // Catch: java.lang.Throwable -> L29
            java.lang.String r0 = r0.a()     // Catch: java.lang.Throwable -> L29
            r1.<init>(r11, r2, r0)     // Catch: java.lang.Throwable -> L29
            com.tencent.smtt.sdk.d$1 r0 = new com.tencent.smtt.sdk.d$1     // Catch: java.lang.Throwable -> L29
            r0.<init>()     // Catch: java.lang.Throwable -> L29
            r1.a(r0)     // Catch: java.lang.Throwable -> L29
            monitor-exit(r10)
            return
        Leb:
            monitor-exit(r10)
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.d.b(android.content.Context):void");
    }

    public synchronized void a(Context context) {
        com.tencent.smtt.sdk.a.g a2;
        if (!this.k) {
            this.k = true;
            com.tencent.smtt.sdk.a.g a3 = com.tencent.smtt.sdk.a.g.a();
            if (a3.b()) {
                a(context, f, new ArrayList());
            } else {
                try {
                    a3.a(context);
                    try {
                        long b2 = com.tencent.smtt.sdk.a.g.a().b(context, "emergence_timestamp");
                        long b3 = com.tencent.smtt.sdk.a.g.a().b(context, "emergence_req_interval");
                        long currentTimeMillis = System.currentTimeMillis();
                        long j = currentTimeMillis - b2;
                        long min = Math.min(Math.max(this.i, b3), this.j);
                        if (j > min) {
                            TbsLog.d(f10192a, "Emergency configuration is out of date, attempt to query again, " + (j / 1000) + " seconds has past");
                            com.tencent.smtt.sdk.a.g.a().a(context, "emergence_timestamp", currentTimeMillis);
                            b(context);
                        } else {
                            a(context, c, new ArrayList());
                            TbsLog.d(f10192a, "Emergency configuration is up to date, " + (j / 1000) + " seconds has past, need " + (Math.abs(j - min) / 1000) + " more seconds for an another request");
                        }
                        a2 = com.tencent.smtt.sdk.a.g.a();
                    } catch (Exception e2) {
                        a(context, g, new ArrayList());
                        TbsLog.d(f10192a, "Unexpected exception happened when query emergency configuration: " + e2.getMessage());
                        a2 = com.tencent.smtt.sdk.a.g.a();
                    }
                    a2.c();
                } catch (Throwable th) {
                    com.tencent.smtt.sdk.a.g.a().c();
                    throw th;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void a(Context context, int i, List<com.tencent.smtt.sdk.a.b> list) {
        String str;
        String str2;
        try {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            com.tencent.smtt.sdk.a.g a2 = com.tencent.smtt.sdk.a.g.a();
            List<String> a3 = a2.a(context, "emergence_ids");
            HashSet hashSet = new HashSet();
            if (a3 != null && !a3.isEmpty()) {
                Iterator<String> it = a3.iterator();
                while (it.hasNext()) {
                    String[] a4 = com.tencent.smtt.sdk.a.g.a(it.next());
                    if (a4 != null && a4.length == 4) {
                        hashSet.add(Integer.valueOf(Integer.parseInt(a4[0])));
                    }
                }
            }
            for (com.tencent.smtt.sdk.a.b bVar : list) {
                int b2 = bVar.b();
                int a5 = bVar.a();
                if (hashSet.contains(Integer.valueOf(a5))) {
                    str = f10192a;
                    str2 = "Command has been executed: " + bVar.toString() + ", ignored";
                } else if (bVar.e()) {
                    str = f10192a;
                    str2 = "Command is out of date: " + bVar.toString() + ", now: " + com.tencent.smtt.sdk.a.a.a(System.currentTimeMillis());
                } else {
                    linkedHashMap.put(Integer.valueOf(b2), bVar.c());
                    a2.a(context, "emergence_ids", com.tencent.smtt.sdk.a.g.a(new String[]{String.valueOf(a5), String.valueOf(bVar.b()), String.valueOf(bVar.c()), String.valueOf(bVar.d())}));
                }
                TbsLog.d(str, str2);
            }
            a(context, Integer.valueOf(i), linkedHashMap);
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void a(Context context, Integer num, Map<Integer, String> map) {
        try {
            c.a().b(context);
            TbsLog.e(f10192a, "Dispatch emergency commands on tbs extension");
            QbSdk.a(context, num, map);
            g a2 = g.a(true);
            if (a2 == null) {
                return;
            }
            v a3 = a2.a();
            if (a3 == null) {
                return;
            }
            DexLoader b2 = a3.b();
            if (b2 != null) {
                TbsLog.e(f10192a, "Dispatch emergency commands on tbs shell");
                b2.invokeStaticMethod("com.tencent.tbs.tbsshell.TBSShell", "dispatchEmergencyCommand", new Class[]{Integer.class, Map.class}, num, map);
            } else {
                TbsLog.e(f10192a, "Dex loader is null, cancel commands dispatching of tbs shell");
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
