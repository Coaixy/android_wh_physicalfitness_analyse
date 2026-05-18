package com.yfanads.android.adx.service;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.Base64;
import com.huawei.openalliance.ad.constant.x;
import com.yfanads.android.adx.components.base.e;
import com.yfanads.android.adx.service.c;
import com.yfanads.android.libs.thirdpart.gson.GsonBuilder;
import com.yfanads.android.oaid.utils.RomUtils;
import com.yfanads.android.utils.YFLog;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.net.SocketException;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.HashMap;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class c {
    public static String H = "";
    public String A;
    public boolean B;
    public String C;
    public long D;
    public long E;
    public long F;
    public long G;

    /* renamed from: a, reason: collision with root package name */
    public String f12504a;
    public String b;
    public int c;
    public int d;
    public String e;
    public float f;
    public int g;
    public String h;
    public String i;
    public int j;
    public String k;
    public String l;
    public String m;
    public String n;
    public String o;
    public String p;
    public volatile String q;
    public String r;
    public String s;
    public String t;
    public String u;
    public String v;
    public String w;
    public String x;
    public int[] y = {0, 0};
    public String z;

    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        public static final c f12505a = new c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b() {
        boolean z;
        com.yfanads.android.adx.utils.a.a("startIPV6Service start");
        HashMap hashMap = new HashMap();
        try {
            Enumeration<NetworkInterface> networkInterfaces = NetworkInterface.getNetworkInterfaces();
            while (networkInterfaces != null && networkInterfaces.hasMoreElements()) {
                NetworkInterface nextElement = networkInterfaces.nextElement();
                try {
                    z = nextElement.isUp();
                } catch (SocketException e) {
                    e.printStackTrace();
                    z = false;
                }
                if (z && !nextElement.isVirtual()) {
                    Enumeration<InetAddress> inetAddresses = nextElement.getInetAddresses();
                    ArrayList arrayList = new ArrayList();
                    while (inetAddresses != null && inetAddresses.hasMoreElements()) {
                        InetAddress nextElement2 = inetAddresses.nextElement();
                        if ((nextElement2 instanceof Inet6Address) && !nextElement2.isAnyLocalAddress() && !nextElement2.isLinkLocalAddress() && !nextElement2.isLoopbackAddress()) {
                            String hostAddress = nextElement2.getHostAddress();
                            int indexOf = hostAddress.indexOf(37);
                            if (indexOf > 0) {
                                hostAddress = hostAddress.substring(0, indexOf);
                            }
                            arrayList.add(hostAddress);
                        }
                    }
                    String name = nextElement.getName();
                    if (!TextUtils.isEmpty(name) && !arrayList.isEmpty()) {
                        hashMap.put(name, arrayList);
                    }
                }
            }
        } catch (SocketException unused) {
        }
        if (hashMap.isEmpty()) {
            com.yfanads.android.adx.utils.a.a("startIPV6Service empty end");
            return;
        }
        String json = new GsonBuilder().create().toJson(hashMap);
        if (!TextUtils.isEmpty(json)) {
            this.q = com.yfanads.android.adx.utils.b.a(Base64.encodeToString(json.getBytes(), 0));
        }
        com.yfanads.android.adx.utils.a.a("startIPV6Service end " + this.q);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(32:0|1|(1:3)(1:117)|4|(1:6)(1:116)|7|(2:8|9)|10|(3:70|71|(31:73|74|75|76|77|78|79|80|81|82|18|19|20|(1:22)(1:66)|23|24|25|26|28|29|30|31|32|33|(1:35)(2:51|(1:56)(1:55))|36|(1:38)|39|(1:41)(2:45|(1:47)(2:48|(1:50)))|42|43))(1:16)|17|18|19|20|(0)(0)|23|24|25|26|28|29|30|31|32|33|(0)(0)|36|(0)|39|(0)(0)|42|43|(1:(0))) */
    /* JADX WARN: Can't wrap try/catch for region: R(33:0|1|(1:3)(1:117)|4|(1:6)(1:116)|7|8|9|10|(3:70|71|(31:73|74|75|76|77|78|79|80|81|82|18|19|20|(1:22)(1:66)|23|24|25|26|28|29|30|31|32|33|(1:35)(2:51|(1:56)(1:55))|36|(1:38)|39|(1:41)(2:45|(1:47)(2:48|(1:50)))|42|43))(1:16)|17|18|19|20|(0)(0)|23|24|25|26|28|29|30|31|32|33|(0)(0)|36|(0)|39|(0)(0)|42|43|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x022d, code lost:
    
        r8 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x022e, code lost:
    
        com.yfanads.android.utils.YFLog.error("initUA fail " + r8.getMessage());
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x01f6, code lost:
    
        r8 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x01f7, code lost:
    
        com.yfanads.android.adx.components.base.e.a(r8, new java.lang.StringBuilder("initSysDiskSize error "));
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x01cb, code lost:
    
        r8 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x01cc, code lost:
    
        com.yfanads.android.adx.components.base.e.a(r8, new java.lang.StringBuilder("initSysMemSize error "));
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x0177, code lost:
    
        r1 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x018d, code lost:
    
        com.yfanads.android.utils.YFLog.error("getUpdateMark fail " + r1.getMessage());
     */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0156 A[Catch: all -> 0x0177, TryCatch #11 {all -> 0x0177, blocks: (B:20:0x014a, B:22:0x0156, B:66:0x0179), top: B:19:0x014a }] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0247  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0266  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0276  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x027a  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x024b  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0179 A[Catch: all -> 0x0177, TRY_LEAVE, TryCatch #11 {all -> 0x0177, blocks: (B:20:0x014a, B:22:0x0156, B:66:0x0179), top: B:19:0x014a }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a(android.content.Context r8, com.yfanads.android.adx.AdxSdkConfig r9) {
        /*
            Method dump skipped, instructions count: 665
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.yfanads.android.adx.service.c.a(android.content.Context, com.yfanads.android.adx.AdxSdkConfig):void");
    }

    public final void c() {
        try {
            if (!RomUtils.isOHuawei() && !RomUtils.isEmui()) {
                if (RomUtils.isVivo()) {
                    this.A = a(d.b, "com.bbk.appstore", 0);
                    return;
                }
                if (!RomUtils.isOppo() && !RomUtils.isOnePlus()) {
                    if (!RomUtils.isXiaomi() && !RomUtils.isMiui() && !RomUtils.isBlackShark()) {
                        if (RomUtils.isHonor()) {
                            this.A = a(d.b, "com.hihonor.appmarket", 0);
                            return;
                        }
                        return;
                    }
                    this.A = a(d.b, "com.xiaomi.market", 0);
                    return;
                }
                this.A = a(d.b, "com.oppo.market", 0);
                return;
            }
            this.z = a(d.b, "com.huawei.hwid", 128);
            this.A = a(d.b, x.af, 128);
        } catch (Exception e) {
            e.a(e, new StringBuilder("redAppStoreInfo error "));
        }
    }

    public final void d() {
        com.yfanads.android.adx.utils.b.f12509a.submit(new Runnable() { // from class: yi1
            @Override // java.lang.Runnable
            public final void run() {
                c.this.b();
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0076 A[Catch: Exception -> 0x0051, TRY_LEAVE, TryCatch #0 {Exception -> 0x0051, blocks: (B:19:0x003e, B:21:0x004c, B:24:0x0076, B:31:0x0053, B:33:0x0069, B:35:0x006f), top: B:18:0x003e }] */
    /* JADX WARN: Removed duplicated region for block: B:30:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int c(android.content.Context r5) {
        /*
            java.lang.String r0 = "android.permission.ACCESS_NETWORK_STATE"
            boolean r0 = com.yfanads.android.adx.utils.b.a(r5, r0)
            r1 = -1
            if (r0 == 0) goto L93
            java.lang.String r0 = "connectivity"
            java.lang.Object r0 = r5.getSystemService(r0)
            android.net.ConnectivityManager r0 = (android.net.ConnectivityManager) r0
            android.net.NetworkInfo r0 = r0.getActiveNetworkInfo()
            if (r0 != 0) goto L18
            return r1
        L18:
            int r2 = r0.getType()
            r3 = 6
            if (r2 == 0) goto L2a
            r0 = 1
            if (r2 == r0) goto L29
            if (r2 == r3) goto L29
            r4 = 9
            if (r2 == r4) goto L29
            goto L34
        L29:
            return r0
        L2a:
            int r0 = r0.getSubtype()
            switch(r0) {
                case 1: goto L91;
                case 2: goto L91;
                case 3: goto L8f;
                case 4: goto L8f;
                case 5: goto L8f;
                case 6: goto L8f;
                default: goto L31;
            }
        L31:
            switch(r0) {
                case 12: goto L8f;
                case 13: goto L8d;
                case 14: goto L8d;
                case 15: goto L8d;
                default: goto L34;
            }
        L34:
            r0 = 13
            if (r2 != r0) goto L98
            int r0 = android.os.Build.VERSION.SDK_INT
            r2 = 29
            if (r0 < r2) goto L8c
            java.lang.String r0 = "phone"
            java.lang.Object r5 = r5.getSystemService(r0)     // Catch: java.lang.Exception -> L51
            android.telephony.TelephonyManager r5 = (android.telephony.TelephonyManager) r5     // Catch: java.lang.Exception -> L51
            int r0 = android.telephony.SubscriptionManager.getDefaultDataSubscriptionId()     // Catch: java.lang.Exception -> L51
            if (r0 != r1) goto L53
            android.telephony.ServiceState r5 = r5.getServiceState()     // Catch: java.lang.Exception -> L51
            goto L73
        L51:
            r5 = move-exception
            goto L82
        L53:
            java.lang.Class r2 = java.lang.Integer.TYPE     // Catch: java.lang.Exception -> L51
            java.lang.Class[] r2 = new java.lang.Class[]{r2}     // Catch: java.lang.Exception -> L51
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)     // Catch: java.lang.Exception -> L51
            java.lang.Object[] r0 = new java.lang.Object[]{r0}     // Catch: java.lang.Exception -> L51
            java.lang.Object r0 = com.yfanads.android.adx.utils.c.a(r5, r2, r0)     // Catch: java.lang.Exception -> L51
            boolean r2 = r0 instanceof android.telephony.ServiceState     // Catch: java.lang.Exception -> L51
            if (r2 == 0) goto L6c
            android.telephony.ServiceState r0 = (android.telephony.ServiceState) r0     // Catch: java.lang.Exception -> L51
            goto L6d
        L6c:
            r0 = 0
        L6d:
            if (r0 != 0) goto L74
            android.telephony.ServiceState r5 = r5.getServiceState()     // Catch: java.lang.Exception -> L51
        L73:
            r0 = r5
        L74:
            if (r0 == 0) goto L8c
            java.lang.String r5 = r0.toString()     // Catch: java.lang.Exception -> L51
            boolean r5 = a(r5)     // Catch: java.lang.Exception -> L51
            if (r5 == 0) goto L8c
            r1 = r3
            goto L8c
        L82:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r2 = "adjustNetworkType "
            r0.<init>(r2)
            com.yfanads.android.adx.components.base.e.a(r5, r0)
        L8c:
            return r1
        L8d:
            r5 = 2
            return r5
        L8f:
            r5 = 3
            return r5
        L91:
            r5 = 4
            return r5
        L93:
            java.lang.String r5 = "networkType has no ACCESS_NETWORK_STATE"
            com.yfanads.android.adx.utils.a.d(r5)
        L98:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.yfanads.android.adx.service.c.c(android.content.Context):int");
    }

    public final String b(Context context) {
        if (com.yfanads.android.adx.utils.b.a(context, "android.permission.READ_PHONE_STATE")) {
            if (TextUtils.isEmpty(this.t) && Build.VERSION.SDK_INT < 29) {
                try {
                    TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
                    this.t = (String) telephonyManager.getClass().getMethod("getSubscriberId", null).invoke(telephonyManager, null);
                } catch (Exception e) {
                    YFLog.error("invoke getImsi fail " + e.getMessage());
                }
            }
            String str = this.t;
            return str == null ? "" : str;
        }
        com.yfanads.android.adx.utils.a.d("imsi has no READ_PHONE_STATE");
        return "";
    }

    public static String a(Context context, String str, int i) {
        try {
            PackageInfo packageInfo = null;
            if (!TextUtils.isEmpty(str) && context != null) {
                try {
                    PackageManager packageManager = context.getPackageManager();
                    if (packageManager != null) {
                        packageInfo = packageManager.getPackageInfo(str, i);
                    }
                } catch (Exception e) {
                    com.yfanads.android.adx.utils.a.b("ha no hms core " + e.getMessage());
                }
            }
            return packageInfo == null ? "" : String.valueOf(packageInfo.versionCode);
        } catch (Exception e2) {
            YFLog.error("getVersionCode fail " + e2.getMessage());
            return "";
        }
    }

    public final String a(Context context) {
        if (com.yfanads.android.adx.utils.b.a(context, "android.permission.READ_PHONE_STATE")) {
            if (TextUtils.isEmpty(this.s) && Build.VERSION.SDK_INT < 29) {
                try {
                    TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
                    this.s = (String) telephonyManager.getClass().getMethod("getImei", null).invoke(telephonyManager, null);
                } catch (Exception e) {
                    YFLog.error("invoke imei fail " + e.getMessage());
                }
            }
            String str = this.s;
            return str == null ? "" : str;
        }
        com.yfanads.android.adx.utils.a.d("imei has no READ_PHONE_STATE");
        return "";
    }

    public static boolean a(String str) {
        return !TextUtils.isEmpty(str) && (str.contains("nrState=NOT_RESTRICTED") || str.contains("nrState=CONNECTED"));
    }

    public static c a() {
        return a.f12505a;
    }
}
