package com.kwad.sdk.utils;

import android.annotation.SuppressLint;
import android.app.ActivityManager;
import android.content.Context;
import android.graphics.Insets;
import android.graphics.Rect;
import android.media.AudioManager;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.BatteryManager;
import android.os.Build;
import android.os.Environment;
import android.os.LocaleList;
import android.os.Process;
import android.os.SystemClock;
import android.provider.Settings;
import android.system.Os;
import android.system.StructStat;
import android.system.StructTimespec;
import android.telephony.SubscriptionManager;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.Pair;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.view.WindowMetrics;
import android.view.accessibility.AccessibilityManager;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.idst.nui.FileUtil;
import com.efs.sdk.base.core.util.NetworkUtil;
import com.kwad.sdk.service.ServiceProvider;
import com.umeng.socialize.net.utils.SocializeProtocolConstants;
import com.zjwh.android_wh_physicalfitness.utils.DeviceInfo;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.net.Inet4Address;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Random;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class bt {
    private static String bpR = null;
    private static String bpS = "";
    private static boolean bpT = false;
    private static String bpU = "";
    private static String bpV = "";
    private static int bpW = 0;
    private static boolean bpX = false;
    private static int bpY = 0;
    private static boolean bpZ = false;
    private static String bqe;
    private static String bqf;
    private static int bqn;
    private static long bqo;
    private static final String[] bqa = {"", ""};
    private static String bqb = "";
    private static String bqc = "";
    private static String bqd = "";
    private static int bqg = -1;
    private static boolean bqh = false;
    private static boolean bqi = false;
    private static boolean bqj = false;
    private static boolean bqk = false;
    private static boolean bql = false;
    private static boolean bqm = false;
    private static String bqp = "";
    private static String bqq = "";
    public static String bqr = "";
    private static final List<String> bqs = Arrays.asList("a5f5faddde9e9f02", "8e17f7422b35fbea", "b88c3c236923d9d9", "cb36bf76cca443d0", "5d4e49ed381836c5", "cffa38e9136f93e9", "62bd2daa59ea0173", "b7aad49a2d5bc5d9", "f2138912c5e5dd5c", "330a1e81a2bf9f31", "59c0f432ccbef844", "521376155e535f39", "aa5ec6ce14abd680", "5522a09bb500d82f", "6dfe4a96800edfb4", "ecc9a2dded8cdf72", "399f868043955b11", "34dc327c00dbff94", "d1b4e3862c309f8b", "68bdbf71f863ccac", "01558dd995085a35", "351174200a06da52", "fa0988506c76ff4b", "8eb8ef823312c61a", "a72e81be65c4638b", "416d15a015c8f324", "474086ea2d737519", "befdddf908c8d749", "780ee58a6f57aab6", "cfe86fa07cae3601", "704ff4d1534f0ff4", "9298b9e9bbd7cdea", "7b634c42f236c6e8", "11eacf22b9ceab7d", "2941a4f39eec5864", "87d134dc5ba45550", "fdd2313bb1750eb9", "6560ef232d8424bb", "5d876286e1064482", "f66fefb916f4962d", "7baf82d0ac49f596", "57748921d8d88ed4", "120cd57f1a50b8f5", "e164f9610ddd9fc8", "6256f0e8da6389de", "bcb22df712476416", "714fa9aff63f7adb", "cb8252e4da7cf610", "e18f649aa80e140c", "966790a9db5ea8d8", "e1769e681af901dd", "d23f2574a60964a4", "d717e6298d3c9cb2", "f5ea5e8ba730864e", "a8a0a223d1a42232", "6675a4f231f5c8db", "3edb7c2103e5c75a", "8ce6a9a216b326c4", "af606153eb3be0a7", "7ae255c3d760c920", "e50e94c40048c5fd", "55009bca30f9dc4c", "c37566487909214a", "891b74f7e534d14a", "726e190aae663525", "df473127d30fb669", "bfbcc646d92dfd48", "a4a1954c44751936", "da4a44a3d7c4d8be", "5ff5bca4a775dd30", "14917461e1917c53", "14ce20d0a80955fa", "a56a63de4d3f3d39", "f780246adc7bd556", "3495a541aea0da72", "f7f205ce47fed2a5", "f52db3f434279c3a", "dca17088c97dee5e", "dd53a8b3a2a4ccc0", "52e07629290d45e4", "cda522b0f8f50d9a", "b85a1c8bcd51d82c", "e344a00cd3f5e93a", "fa59d8a66d7bdd88", "68fb1f1393a216e8", "4c30ab1fb10af181", "b1376e0578099143", "88752f72d8d305fd", "fddf20078d27bf3c", "dab2120bffa2be8c", "c7c8dde481793471", "e4b1bdbcabfc284d");

    public static String B(@Nullable Context context, boolean z) {
        if (be.usePhoneStateDisable() && !TextUtils.isEmpty(be.getDevImei())) {
            return be.getDevImei();
        }
        String et = et(context);
        return (TextUtils.isEmpty(et) && !z && TextUtils.isEmpty(com.kwad.sdk.core.e.a.getAppOAID(context))) ? ((com.kwad.sdk.service.a.h) ServiceProvider.get(com.kwad.sdk.service.a.h.class)).FI() : et;
    }

    public static int WA() {
        int i = bqn;
        if (i > 0) {
            return i;
        }
        int availableProcessors = Runtime.getRuntime().availableProcessors();
        bqn = availableProcessors;
        return availableProcessors;
    }

    public static String WB() {
        return Build.MODEL;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x006f A[Catch: all -> 0x001a, TRY_LEAVE, TryCatch #0 {all -> 0x001a, blocks: (B:4:0x0003, B:6:0x0009, B:8:0x0013, B:12:0x0021, B:14:0x0027, B:16:0x002d, B:17:0x0030, B:19:0x0036, B:21:0x0040, B:22:0x0043, B:24:0x0049, B:26:0x0053, B:27:0x0056, B:29:0x005c, B:31:0x0066, B:32:0x0069, B:34:0x006f), top: B:3:0x0003 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static synchronized long WC() {
        /*
            java.lang.Class<com.kwad.sdk.utils.bt> r0 = com.kwad.sdk.utils.bt.class
            monitor-enter(r0)
            boolean r1 = com.kwad.sdk.utils.be.usePhoneStateDisable()     // Catch: java.lang.Throwable -> L1a
            if (r1 == 0) goto L1f
            java.lang.String r1 = com.kwad.sdk.utils.be.getDevImei()     // Catch: java.lang.Throwable -> L1a
            boolean r1 = android.text.TextUtils.isEmpty(r1)     // Catch: java.lang.Throwable -> L1a
            if (r1 == 0) goto L1c
            java.lang.String[] r1 = com.kwad.sdk.utils.be.getDevImeis()     // Catch: java.lang.Throwable -> L1a
            if (r1 == 0) goto L1f
            goto L1c
        L1a:
            r1 = move-exception
            goto L7a
        L1c:
            r1 = 1
            goto L21
        L1f:
            r1 = 0
        L21:
            boolean r3 = com.kwad.sdk.utils.be.readLocationDisable()     // Catch: java.lang.Throwable -> L1a
            if (r3 == 0) goto L30
            com.kwad.sdk.internal.api.a r3 = com.kwad.sdk.utils.be.VW()     // Catch: java.lang.Throwable -> L1a
            if (r3 == 0) goto L30
            r3 = 64
            long r1 = r1 | r3
        L30:
            boolean r3 = com.kwad.sdk.utils.be.usePhoneStateDisable()     // Catch: java.lang.Throwable -> L1a
            if (r3 == 0) goto L43
            java.lang.String r3 = com.kwad.sdk.utils.be.getDevAndroidId()     // Catch: java.lang.Throwable -> L1a
            boolean r3 = android.text.TextUtils.isEmpty(r3)     // Catch: java.lang.Throwable -> L1a
            if (r3 != 0) goto L43
            r3 = 2
            long r1 = r1 | r3
        L43:
            boolean r3 = com.kwad.sdk.utils.be.useMacAddressDisable()     // Catch: java.lang.Throwable -> L1a
            if (r3 == 0) goto L56
            java.lang.String r3 = com.kwad.sdk.utils.be.getDevMacAddress()     // Catch: java.lang.Throwable -> L1a
            boolean r3 = android.text.TextUtils.isEmpty(r3)     // Catch: java.lang.Throwable -> L1a
            if (r3 != 0) goto L56
            r3 = 4
            long r1 = r1 | r3
        L56:
            boolean r3 = com.kwad.sdk.utils.be.useOaidDisable()     // Catch: java.lang.Throwable -> L1a
            if (r3 == 0) goto L69
            java.lang.String r3 = com.kwad.sdk.utils.be.getDevOaid()     // Catch: java.lang.Throwable -> L1a
            boolean r3 = android.text.TextUtils.isEmpty(r3)     // Catch: java.lang.Throwable -> L1a
            if (r3 != 0) goto L69
            r3 = 2048(0x800, double:1.012E-320)
            long r1 = r1 | r3
        L69:
            boolean r3 = com.kwad.sdk.utils.be.readInstalledPackagesDisable()     // Catch: java.lang.Throwable -> L1a
            if (r3 == 0) goto L78
            java.util.List r3 = com.kwad.sdk.utils.be.getDevInstalledPackages()     // Catch: java.lang.Throwable -> L1a
            if (r3 == 0) goto L78
            r3 = 16
            long r1 = r1 | r3
        L78:
            monitor-exit(r0)
            return r1
        L7a:
            monitor-exit(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kwad.sdk.utils.bt.WC():long");
    }

    public static String WD() {
        return Build.BRAND;
    }

    public static String WE() {
        return Build.CPU_ABI;
    }

    public static synchronized long WF() {
        long elapsedRealtime;
        synchronized (bt.class) {
            elapsedRealtime = SystemClock.elapsedRealtime() / 1000;
        }
        return elapsedRealtime;
    }

    public static synchronized long WG() {
        long j;
        synchronized (bt.class) {
            j = Build.TIME;
        }
        return j;
    }

    public static synchronized String WH() {
        String str;
        synchronized (bt.class) {
            str = Build.FINGERPRINT;
        }
        return str;
    }

    public static synchronized String WI() {
        synchronized (bt.class) {
            if (!TextUtils.isEmpty(bpR)) {
                return bpR;
            }
            String radioVersion = Build.getRadioVersion();
            bpR = radioVersion;
            return radioVersion;
        }
    }

    public static synchronized String WJ() {
        String name;
        synchronized (bt.class) {
            name = bd.getName();
        }
        return name;
    }

    public static synchronized String WK() {
        String version;
        synchronized (bt.class) {
            version = bd.getVersion();
        }
        return version;
    }

    public static String WL() {
        return Build.MANUFACTURER;
    }

    public static int WM() {
        if (bqg == -1) {
            bqg = eA(((com.kwad.sdk.service.a.f) ServiceProvider.get(com.kwad.sdk.service.a.f.class)).getContext()) ? 4 : 3;
        }
        return bqg;
    }

    public static String WN() {
        if (TextUtils.isEmpty(bqf)) {
            try {
                bqf = System.getProperty("os.arch");
            } catch (Exception e) {
                com.kwad.sdk.core.d.c.printStackTraceOnly(e);
            }
        }
        return bqf;
    }

    public static int WO() {
        return Build.VERSION.SDK_INT;
    }

    public static String WP() {
        if (be.useNetworkStateDisable() || ((com.kwad.sdk.service.a.h) ServiceProvider.get(com.kwad.sdk.service.a.h.class)).al(8L)) {
            return "";
        }
        if (TextUtils.isEmpty(bqr)) {
            return bqr;
        }
        try {
            Enumeration<NetworkInterface> networkInterfaces = NetworkInterface.getNetworkInterfaces();
            while (networkInterfaces.hasMoreElements()) {
                Enumeration<InetAddress> inetAddresses = networkInterfaces.nextElement().getInetAddresses();
                while (inetAddresses.hasMoreElements()) {
                    InetAddress nextElement = inetAddresses.nextElement();
                    if ((nextElement instanceof Inet4Address) && !nextElement.isLoopbackAddress()) {
                        String hostAddress = nextElement.getHostAddress();
                        bqr = hostAddress;
                        return hostAddress;
                    }
                }
            }
        } catch (Throwable unused) {
        }
        return "";
    }

    private static String WQ() {
        String i = ai.i("ksadsdk_pref", "random_android_id", "");
        if (!TextUtils.isEmpty(i)) {
            return i;
        }
        String WR = WR();
        if (TextUtils.isEmpty(WR)) {
            return "";
        }
        io(WR);
        ai.a("ksadsdk_pref", "random_android_id", WR, true);
        return WR;
    }

    private static String WR() {
        try {
            return a(Long.toHexString(new Random(System.currentTimeMillis()).nextLong()), 16, '0');
        } catch (Throwable unused) {
            return null;
        }
    }

    private static String WS() {
        if (((com.kwad.sdk.service.a.f) ServiceProvider.get(com.kwad.sdk.service.a.f.class)).getContext() == null) {
            return null;
        }
        String i = ai.i("ksadsdk_pref", SocializeProtocolConstants.PROTOCOL_KEY_ANDROID_ID, null);
        ai.j(i, "ksadsdk_pref", SocializeProtocolConstants.PROTOCOL_KEY_ANDROID_ID);
        return i;
    }

    private static long Wv() {
        BufferedReader bufferedReader;
        Throwable th;
        String readLine;
        BufferedReader bufferedReader2 = null;
        try {
            bufferedReader = new BufferedReader(new FileReader("/proc/meminfo"), 8192);
            do {
                try {
                    readLine = bufferedReader.readLine();
                    if (readLine == null) {
                        com.kwad.sdk.crash.utils.b.closeQuietly(bufferedReader);
                        return 0L;
                    }
                } catch (Exception unused) {
                    bufferedReader2 = bufferedReader;
                    com.kwad.sdk.crash.utils.b.closeQuietly(bufferedReader2);
                    return 0L;
                } catch (Throwable th2) {
                    th = th2;
                    com.kwad.sdk.crash.utils.b.closeQuietly(bufferedReader);
                    throw th;
                }
            } while (!readLine.contains("MemTotal"));
            long longValue = Long.valueOf(readLine.split("\\s+")[1]).longValue() << 10;
            com.kwad.sdk.crash.utils.b.closeQuietly(bufferedReader);
            return longValue;
        } catch (Exception unused2) {
        } catch (Throwable th3) {
            bufferedReader = null;
            th = th3;
        }
    }

    public static long Wx() {
        return com.kwad.sdk.crash.utils.h.L(Environment.getDataDirectory());
    }

    public static long Wy() {
        if (((com.kwad.sdk.service.a.h) ServiceProvider.get(com.kwad.sdk.service.a.h.class)).al(1024L)) {
            return 0L;
        }
        return com.kwad.sdk.crash.utils.h.K(Environment.getDataDirectory());
    }

    public static long Wz() {
        long freeMemory;
        try {
            freeMemory = Runtime.getRuntime().freeMemory();
        } catch (Throwable unused) {
        }
        if (freeMemory > 0) {
            return freeMemory;
        }
        return 0L;
    }

    private static String a(String str, int i, char c) {
        StringBuilder sb = new StringBuilder();
        while (sb.length() + str.length() < 16) {
            sb.append('0');
        }
        sb.append(str);
        return sb.toString();
    }

    public static String cE(boolean z) {
        com.kwad.sdk.service.a.f fVar = (com.kwad.sdk.service.a.f) ServiceProvider.get(com.kwad.sdk.service.a.f.class);
        if (fVar == null) {
            return "";
        }
        Context context = fVar.getContext();
        String appOAID = com.kwad.sdk.core.e.a.getAppOAID(context);
        return (TextUtils.isEmpty(appOAID) && !z && TextUtils.isEmpty(et(context))) ? ((com.kwad.sdk.service.a.h) ServiceProvider.get(com.kwad.sdk.service.a.h.class)).FJ() : appOAID;
    }

    public static int checkSelfPermission(@NonNull Context context, @NonNull String str) {
        return context.checkPermission(str, Process.myPid(), Process.myUid());
    }

    @SuppressLint({"HardwareIds"})
    public static String dO(Context context) {
        if (!TextUtils.isEmpty(bqd) || context == null || bqk) {
            return bqd;
        }
        if (be.usePhoneStateDisable()) {
            return be.getDevAndroidId();
        }
        if (!t.Ux()) {
            return bqd;
        }
        try {
            String string = Settings.Secure.getString(context.getContentResolver(), SocializeProtocolConstants.PROTOCOL_KEY_ANDROID_ID);
            bqd = string;
            if (!in(string)) {
                bqd = "";
            }
        } catch (Exception unused) {
        }
        if (TextUtils.isEmpty(bqd)) {
            bqk = true;
        }
        return bqd;
    }

    @SuppressLint({"HardwareIds", "MissingPermission"})
    public static synchronized String dS(Context context) {
        synchronized (bt.class) {
            if (context != null) {
                if (!bqi && TextUtils.isEmpty(bqb) && SystemUtil.en(context) && !be.usePhoneStateDisable() && t.UE()) {
                    try {
                        bqb = ((TelephonyManager) context.getApplicationContext().getSystemService("phone")).getSubscriberId();
                    } catch (Exception unused) {
                    }
                    bqi = TextUtils.isEmpty(bqb);
                    return bqb;
                }
            }
            return bqb;
        }
    }

    private static boolean eA(Context context) {
        return (context == null || context.getResources() == null || context.getResources().getConfiguration() == null || (context.getResources().getConfiguration().screenLayout & 15) < 3) ? false : true;
    }

    @SuppressLint({"HardwareIds"})
    public static synchronized String eB(@Nullable Context context) {
        synchronized (bt.class) {
            if (TextUtils.isEmpty(bpS) && context != null && !bpT) {
                if (be.useMacAddressDisable()) {
                    String devMacAddress = be.getDevMacAddress();
                    bpS = devMacAddress;
                    return devMacAddress;
                }
                if (!t.Uy()) {
                    return bpS;
                }
                try {
                    WifiInfo connectionInfo = ((WifiManager) context.getApplicationContext().getSystemService(NetworkUtil.NETWORK_TYPE_WIFI)).getConnectionInfo();
                    if (connectionInfo != null) {
                        bpS = connectionInfo.getMacAddress();
                    }
                    if (il(bpS)) {
                        Iterator it = Collections.list(NetworkInterface.getNetworkInterfaces()).iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                break;
                            }
                            NetworkInterface networkInterface = (NetworkInterface) it.next();
                            if (networkInterface != null && "wlan0".equals(networkInterface.getName())) {
                                byte[] hardwareAddress = networkInterface.getHardwareAddress();
                                if (hardwareAddress != null && hardwareAddress.length != 0) {
                                    StringBuilder sb = new StringBuilder();
                                    for (byte b : hardwareAddress) {
                                        sb.append(String.format("%02X:", Byte.valueOf(b)));
                                    }
                                    if (sb.length() > 0) {
                                        sb.deleteCharAt(sb.length() - 1);
                                    }
                                    bpS = sb.toString();
                                }
                            }
                        }
                    }
                    if (il(bpS)) {
                        bpS = com.kwad.sdk.crash.utils.h.c(Runtime.getRuntime().exec("cat /sys/class/net/wlan0/address ").getInputStream());
                    }
                    if (!il(bpS)) {
                        bpS = bpS.toUpperCase(Locale.US);
                    }
                } catch (Exception unused) {
                    bpT = true;
                }
                bpT = il(bpS);
                return bpS;
            }
            return bpS;
        }
    }

    @Nullable
    public static List<String> eC(@NonNull Context context) {
        String[] list;
        if (!d.cL(context) && eD(context)) {
            File file = new File(Environment.getExternalStorageDirectory().getAbsolutePath() + "/Android/data");
            if (!file.exists() || !file.isDirectory() || (list = file.list()) == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            for (String str : list) {
                if (!TextUtils.isEmpty(str) && !str.startsWith(FileUtil.FILE_EXTENSION_SEPARATOR)) {
                    arrayList.add(str);
                }
            }
            return arrayList;
        }
        return new ArrayList();
    }

    public static boolean eD(@NonNull Context context) {
        if (context.getApplicationInfo().targetSdkVersion < 30 || Build.VERSION.SDK_INT < 30) {
            return context.checkCallingOrSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") == 0;
        }
        return false;
    }

    public static Pair<Boolean, Boolean> eE(Context context) {
        boolean z;
        boolean z2 = false;
        try {
            AccessibilityManager accessibilityManager = (AccessibilityManager) context.getSystemService("accessibility");
            accessibilityManager.getEnabledAccessibilityServiceList(16);
            boolean isEnabled = accessibilityManager.isEnabled();
            try {
                z2 = !accessibilityManager.getEnabledAccessibilityServiceList(16).isEmpty();
                return new Pair<>(Boolean.valueOf(isEnabled), Boolean.valueOf(z2));
            } catch (Throwable th) {
                th = th;
                z = z2;
                z2 = isEnabled;
                com.kwad.sdk.core.d.c.printStackTrace(th);
                return new Pair<>(Boolean.valueOf(z2), Boolean.valueOf(z));
            }
        } catch (Throwable th2) {
            th = th2;
            z = false;
        }
    }

    public static long eo(Context context) {
        if (context == null || ((com.kwad.sdk.service.a.h) ServiceProvider.get(com.kwad.sdk.service.a.h.class)).al(1024L)) {
            return 0L;
        }
        try {
            ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
            ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
            activityManager.getMemoryInfo(memoryInfo);
            return memoryInfo.availMem;
        } catch (Exception unused) {
            return 0L;
        }
    }

    public static int er(Context context) {
        if (((com.kwad.sdk.service.a.h) ServiceProvider.get(com.kwad.sdk.service.a.h.class)).al(512L)) {
            return 0;
        }
        try {
            return ((BatteryManager) context.getApplicationContext().getSystemService("batterymanager")).getIntProperty(4);
        } catch (Exception unused) {
            return 0;
        }
    }

    public static long es(Context context) {
        long j = bqo;
        if (j > 0) {
            return j;
        }
        if (context == null) {
            return 0L;
        }
        try {
            ActivityManager activityManager = (ActivityManager) context.getApplicationContext().getSystemService("activity");
            ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
            activityManager.getMemoryInfo(memoryInfo);
            long j2 = memoryInfo.totalMem;
            if (j2 <= 0) {
                j2 = Wv();
            }
            bqo = j2;
            return j2;
        } catch (Exception unused) {
            return 0L;
        }
    }

    @SuppressLint({"HardwareIds", "MissingPermission"})
    private static synchronized String et(@Nullable Context context) {
        boolean z;
        synchronized (bt.class) {
            if (be.usePhoneStateDisable() && !TextUtils.isEmpty(be.getDevImei())) {
                return be.getDevImei();
            }
            if (bqh) {
                return bpU;
            }
            if (TextUtils.isEmpty(bpU) && context != null) {
                if (Build.VERSION.SDK_INT >= 29) {
                    return bpU;
                }
                if (be.usePhoneStateDisable()) {
                    return bpU;
                }
                if (!t.UD()) {
                    return bpU;
                }
                try {
                    z = SystemUtil.en(context);
                    if (z) {
                        try {
                            String deviceId = ((TelephonyManager) context.getSystemService("phone")).getDeviceId();
                            bpU = deviceId;
                            if (TextUtils.isEmpty(deviceId)) {
                                bqh = true;
                            }
                        } catch (Exception e) {
                            e = e;
                            com.kwad.sdk.core.d.c.printStackTrace(e);
                            if (z) {
                                bqh = true;
                            }
                            return bpU;
                        }
                    }
                } catch (Exception e2) {
                    e = e2;
                    z = false;
                }
                return bpU;
            }
            return bpU;
        }
    }

    @SuppressLint({"HardwareIds", "MissingPermission"})
    public static synchronized String eu(@Nullable Context context) {
        boolean z;
        synchronized (bt.class) {
            if (bqm) {
                return bpV;
            }
            if (TextUtils.isEmpty(bpV) && context != null) {
                if (be.usePhoneStateDisable()) {
                    return bpV;
                }
                if (!t.UC()) {
                    return bqd;
                }
                try {
                    z = SystemUtil.en(context);
                    if (z) {
                        try {
                            TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
                            if (telephonyManager != null) {
                                String meid = telephonyManager.getMeid();
                                bpV = meid;
                                if (TextUtils.isEmpty(meid)) {
                                    bqm = true;
                                }
                            }
                        } catch (Exception e) {
                            e = e;
                            com.kwad.sdk.core.d.c.printStackTrace(e);
                            if (z) {
                                bqm = true;
                            }
                            return bpV;
                        }
                    }
                } catch (Exception e2) {
                    e = e2;
                    z = false;
                }
                return bpV;
            }
            return bpV;
        }
    }

    @SuppressLint({"HardwareIds", "MissingPermission"})
    public static synchronized String[] ev(@Nullable Context context) {
        synchronized (bt.class) {
            if (be.usePhoneStateDisable() && be.getDevImeis() != null) {
                return be.getDevImeis();
            }
            if (bql) {
                return bqa;
            }
            if (Build.VERSION.SDK_INT >= 29) {
                return bqa;
            }
            String[] strArr = bqa;
            boolean z = false;
            if (TextUtils.isEmpty(strArr[0]) && TextUtils.isEmpty(strArr[1]) && context != null) {
                if (be.usePhoneStateDisable()) {
                    return strArr;
                }
                if (!t.UD()) {
                    return strArr;
                }
                try {
                    boolean en = SystemUtil.en(context);
                    if (en) {
                        try {
                            TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
                            if (telephonyManager != null) {
                                int min = Math.min(ew(context), 2);
                                for (int i = 0; i < min; i++) {
                                    bqa[i] = telephonyManager.getImei(i);
                                }
                                String[] strArr2 = bqa;
                                if (TextUtils.isEmpty(strArr2[0]) && TextUtils.isEmpty(strArr2[1])) {
                                    bql = true;
                                }
                            }
                        } catch (Exception e) {
                            e = e;
                            z = en;
                            com.kwad.sdk.core.d.c.printStackTraceOnly(e);
                            if (z) {
                                bql = true;
                            }
                            return bqa;
                        }
                    }
                } catch (Exception e2) {
                    e = e2;
                }
                return bqa;
            }
            return strArr;
        }
    }

    public static synchronized int ew(Context context) {
        synchronized (bt.class) {
            if (bpX || bpW > 0 || context == null || be.usePhoneStateDisable()) {
                return bpW;
            }
            try {
                bpW = ((TelephonyManager) context.getSystemService("phone")).getPhoneCount();
            } catch (Exception unused) {
            }
            int i = bpW;
            bpX = i == 0;
            return i;
        }
    }

    @SuppressLint({"MissingPermission"})
    public static int ex(Context context) {
        if (context == null || bpY > 0 || bpZ || !SystemUtil.en(context) || be.usePhoneStateDisable()) {
            return bpY;
        }
        try {
            bpY = ((SubscriptionManager) context.getSystemService("telephony_subscription_service")).getActiveSubscriptionInfoCount();
        } catch (Throwable unused) {
        }
        int i = bpY;
        bpZ = i != 0;
        return i;
    }

    @SuppressLint({"HardwareIds", "MissingPermission"})
    public static String ey(Context context) {
        if (!TextUtils.isEmpty(bqc) || context == null) {
            return bqc;
        }
        if (!bqj && !be.usePhoneStateDisable() && t.UF()) {
            try {
                if (SystemUtil.en(context)) {
                    bqc = ((TelephonyManager) context.getApplicationContext().getSystemService("phone")).getSimSerialNumber();
                }
            } catch (Exception e) {
                com.kwad.sdk.core.d.c.printStackTrace(e);
                bqc = null;
            }
            if (TextUtils.isEmpty(bqc)) {
                bqj = true;
            }
            String str = TextUtils.isEmpty(bqc) ? "" : bqc;
            bqc = str;
            return str;
        }
        return bqc;
    }

    public static synchronized int ez(Context context) {
        int ringerMode;
        synchronized (bt.class) {
            try {
                ringerMode = ((AudioManager) context.getSystemService("audio")).getRingerMode();
            } catch (Exception unused) {
                return -1;
            }
        }
        return ringerMode;
    }

    public static String getDeviceId() {
        try {
        } catch (Exception e) {
            com.kwad.sdk.core.d.c.printStackTraceOnly(e);
        }
        if (!TextUtils.isEmpty(bqe)) {
            return bqe;
        }
        String WS = WS();
        if (!TextUtils.isEmpty(WS)) {
            String str = "ANDROID_" + WS;
            bqe = str;
            return str;
        }
        String dO = dO(((com.kwad.sdk.service.a.f) ServiceProvider.get(com.kwad.sdk.service.a.f.class)).getContext());
        if (!TextUtils.isEmpty(dO) && !im(dO) && in(dO)) {
            String str2 = "ANDROID_" + dO;
            bqe = str2;
            return str2;
        }
        String WQ = WQ();
        if (!TextUtils.isEmpty(WQ)) {
            String str3 = "ANDROID_" + WQ;
            bqe = str3;
            return str3;
        }
        return "ANDROID_";
    }

    public static String getLanguage() {
        return Locale.getDefault().getLanguage();
    }

    public static String getLocale() {
        Locale locale = LocaleList.getDefault().get(0);
        if (locale == null) {
            locale = Locale.CHINESE;
        }
        return String.valueOf(locale);
    }

    public static String getOsVersion() {
        return Build.VERSION.RELEASE;
    }

    public static int getScreenHeight(Context context) {
        WindowMetrics currentWindowMetrics;
        Rect bounds;
        WindowInsets windowInsets;
        int systemBars;
        Insets insets;
        int i;
        int i2;
        try {
            DisplayMetrics displayMetrics = new DisplayMetrics();
            WindowManager windowManager = (WindowManager) context.getSystemService("window");
            if (Build.VERSION.SDK_INT < 35) {
                windowManager.getDefaultDisplay().getMetrics(displayMetrics);
                return displayMetrics.heightPixels;
            }
            currentWindowMetrics = windowManager.getCurrentWindowMetrics();
            bounds = currentWindowMetrics.getBounds();
            windowInsets = currentWindowMetrics.getWindowInsets();
            systemBars = WindowInsets.Type.systemBars();
            insets = windowInsets.getInsets(systemBars);
            int height = bounds.height();
            i = insets.top;
            i2 = insets.bottom;
            return (height - i) - i2;
        } catch (Exception unused) {
            return 0;
        }
    }

    public static int getScreenWidth(Context context) {
        WindowMetrics currentWindowMetrics;
        Rect bounds;
        WindowInsets windowInsets;
        int systemBars;
        Insets insets;
        int i;
        int i2;
        try {
            DisplayMetrics displayMetrics = new DisplayMetrics();
            WindowManager windowManager = (WindowManager) context.getSystemService("window");
            if (Build.VERSION.SDK_INT < 35) {
                windowManager.getDefaultDisplay().getMetrics(displayMetrics);
                return displayMetrics.widthPixels;
            }
            currentWindowMetrics = windowManager.getCurrentWindowMetrics();
            bounds = currentWindowMetrics.getBounds();
            windowInsets = currentWindowMetrics.getWindowInsets();
            systemBars = WindowInsets.Type.systemBars();
            insets = windowInsets.getInsets(systemBars);
            int width = bounds.width();
            i = insets.left;
            i2 = insets.right;
            return (width - i) - i2;
        } catch (Exception unused) {
            return 0;
        }
    }

    private static boolean il(String str) {
        return TextUtils.isEmpty(str) || str.equals(DeviceInfo.DEFAULT_MAC_ADDRESS);
    }

    private static boolean im(String str) {
        return bqs.contains(str.toLowerCase(Locale.US));
    }

    private static boolean in(String str) {
        for (int i = 0; i < str.length(); i++) {
            try {
                if (str.charAt(i) != '0') {
                    return true;
                }
            } catch (Throwable unused) {
            }
        }
        return false;
    }

    private static void io(String str) {
        if (((com.kwad.sdk.service.a.f) ServiceProvider.get(com.kwad.sdk.service.a.f.class)).getContext() == null) {
            return;
        }
        ai.a("ksadsdk_pref", SocializeProtocolConstants.PROTOCOL_KEY_ANDROID_ID, str, true);
    }

    public static String ip(String str) {
        StructStat stat;
        StructTimespec structTimespec;
        StructTimespec structTimespec2;
        long j;
        StructTimespec structTimespec3;
        long j2;
        String valueOf;
        if (!TextUtils.isEmpty(bqq) || TextUtils.isEmpty(str)) {
            return bqq;
        }
        int i = Build.VERSION.SDK_INT;
        try {
            stat = Os.stat(str);
        } catch (Exception e) {
            com.kwad.sdk.core.d.c.printStackTrace(e);
        }
        if (stat == null) {
            return bqq;
        }
        String str2 = "";
        if (i >= 27) {
            structTimespec = stat.st_atim;
            if (structTimespec == null) {
                valueOf = "";
            } else {
                structTimespec2 = stat.st_atim;
                j = structTimespec2.tv_sec;
                str2 = String.valueOf(j);
                structTimespec3 = stat.st_atim;
                j2 = structTimespec3.tv_nsec;
                valueOf = String.valueOf(j2);
            }
            bqq = str2 + FileUtil.FILE_EXTENSION_SEPARATOR + valueOf;
        } else {
            long j3 = stat.st_atime;
            if (j3 != 0) {
                str2 = String.valueOf(j3);
            }
            bqq = str2;
        }
        return bqq;
    }
}
