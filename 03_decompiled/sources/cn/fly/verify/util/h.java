package cn.fly.verify.util;

import android.annotation.SuppressLint;
import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.Looper;
import android.security.NetworkSecurityPolicy;
import android.telephony.SubscriptionManager;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import androidx.core.view.InputDeviceCompat;
import cn.fly.commons.CSCenter;
import cn.fly.verify.ah;
import cn.fly.verify.l;
import cn.fly.verify.u;
import cn.fly.verify.w;
import cn.fly.verify.z;
import com.acse.ottn.p3;
import com.efs.sdk.base.core.util.NetworkUtil;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.io.Writer;
import java.net.Inet4Address;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public class h {

    /* renamed from: a, reason: collision with root package name */
    private static String f1650a;
    private static Integer b;
    private static Integer d;
    private static List<Integer> f;
    private static Object c = new Object();
    private static Object e = new Object();
    private static Object g = new Object();
    private static final char[] h = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    @SuppressLint({"MissingPermission"})
    public static int a(boolean z, cn.fly.verify.d dVar) {
        int intValue;
        synchronized (c) {
            try {
                if (b == null || z) {
                    try {
                        boolean b2 = a.b("android.permission.READ_PHONE_STATE");
                        boolean z2 = ah.a().r() == 1;
                        if (!z2) {
                            cn.fly.verify.e.a().a("not allowed slots");
                        }
                        boolean isPhoneStateDataEnable = f() ? CSCenter.getInstance().isPhoneStateDataEnable() : true;
                        if (!isPhoneStateDataEnable) {
                            cn.fly.verify.e.a().a("user not allowed slots");
                        }
                        if (!b2 || !z2) {
                            b = -1;
                        } else if (isPhoneStateDataEnable) {
                            b = Integer.valueOf(SubscriptionManager.from(a.c()).getActiveSubscriptionInfoCount());
                            cn.fly.verify.e.a().a("==== getSimCount");
                        } else {
                            Integer valueOf = Integer.valueOf(CSCenter.getInstance().getActiveSubscriptionInfoCount());
                            b = valueOf;
                            if (dVar != null) {
                                dVar.a("mcc_simcount", String.valueOf(valueOf));
                            }
                        }
                    } catch (Throwable th) {
                        cn.fly.verify.e.a().a(th);
                        b = -1;
                    }
                    if (b.intValue() == 0 && a(a.c())) {
                        b = -1;
                    }
                }
                intValue = b.intValue();
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return intValue;
    }

    public static int b(boolean z) {
        return a(z, (cn.fly.verify.d) null);
    }

    public static int c(Context context) {
        try {
            if (((TelephonyManager) a.a("phone")).getSimState() != 1) {
                return ((Boolean) a.a(context.getSystemService("connectivity"), "getMobileDataEnabled", new Object[0])).booleanValue() ? 1 : 0;
            }
            cn.fly.verify.e.a().a("NO SIM");
            return 0;
        } catch (Throwable th) {
            cn.fly.verify.e.a().a(th);
            return -1;
        }
    }

    public static List<Integer> d(boolean z) {
        return b(z, null);
    }

    public static int e() {
        int i;
        if (ah.a().p() == 0) {
            cn.fly.verify.e.a().a("not allowed sid");
            return -1;
        }
        try {
            i = Build.VERSION.SDK_INT >= 30 ? SubscriptionManager.getActiveDataSubscriptionId() : SubscriptionManager.getDefaultDataSubscriptionId();
        } catch (Exception unused) {
            i = -1;
        }
        if (i == -1) {
            return i;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(Integer.valueOf(i));
        List<Integer> a2 = a(a.c(), arrayList);
        return (a2 == null || a2.isEmpty()) ? i : a2.get(0).intValue();
    }

    public static boolean f() {
        try {
            CSCenter.getInstance();
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    public static String g() {
        try {
            return a.a(a.c().getPackageManager().getPackageInfo(a.c().getPackageName(), 64).signatures[0].toByteArray());
        } catch (Throwable th) {
            cn.fly.verify.e.a().a(th);
            return null;
        }
    }

    public static int h() {
        int c2 = c(a.c());
        String h2 = dh.h();
        if (c2 == 1 && NetworkUtil.NETWORK_TYPE_WIFI.equalsIgnoreCase(h2)) {
            return 1;
        }
        if (c2 == 1 && !"none".equalsIgnoreCase(h2)) {
            return 2;
        }
        if (c2 == 1) {
            return 3;
        }
        if (c2 == -1 && NetworkUtil.NETWORK_TYPE_WIFI.equalsIgnoreCase(h2)) {
            return 4;
        }
        if (c2 == -1 && !"none".equalsIgnoreCase(h2)) {
            return 5;
        }
        if (c2 == -1) {
            return 6;
        }
        if (c2 == 0 && NetworkUtil.NETWORK_TYPE_WIFI.equalsIgnoreCase(h2)) {
            return 7;
        }
        return (c2 != 0 || "none".equalsIgnoreCase(h2)) ? 9 : 8;
    }

    public static String[] i() {
        String[] strArr = new String[2];
        try {
            Enumeration<NetworkInterface> networkInterfaces = NetworkInterface.getNetworkInterfaces();
            String str = "";
            String str2 = "";
            while (networkInterfaces.hasMoreElements()) {
                NetworkInterface nextElement = networkInterfaces.nextElement();
                String lowerCase = nextElement.getName().toLowerCase();
                if (lowerCase.startsWith("rmnet") || lowerCase.startsWith("ccmni")) {
                    Enumeration<InetAddress> inetAddresses = nextElement.getInetAddresses();
                    while (inetAddresses.hasMoreElements()) {
                        InetAddress nextElement2 = inetAddresses.nextElement();
                        if (!nextElement2.isLoopbackAddress() && !nextElement2.isLinkLocalAddress() && !nextElement2.isMulticastAddress() && !nextElement2.isAnyLocalAddress() && ((nextElement2 instanceof Inet4Address) || (nextElement2 instanceof Inet6Address))) {
                            String hostAddress = nextElement2.getHostAddress();
                            if (!TextUtils.isEmpty(hostAddress)) {
                                if (nextElement2 instanceof Inet6Address) {
                                    if (!TextUtils.isEmpty(str2)) {
                                        str2 = str2 + ",";
                                    }
                                    str2 = str2 + hostAddress;
                                } else if (nextElement2 instanceof Inet4Address) {
                                    if (!TextUtils.isEmpty(str)) {
                                        str = str + ",";
                                    }
                                    str = str + hostAddress;
                                }
                            }
                        }
                    }
                }
            }
            strArr[0] = str;
            strArr[1] = str2;
        } catch (Throwable unused) {
        }
        return strArr;
    }

    public static void j() {
        try {
            cn.fly.verify.e.a().a("preDns start");
            new Thread() { // from class: cn.fly.verify.util.h.1
                @Override // java.lang.Thread, java.lang.Runnable
                public void run() {
                    try {
                        String[] strArr = {"rcs.cmpassport.com", "id6.me", "card.e.189.cn", "msv6.wosms.cn"};
                        for (int i = 0; i < 4; i++) {
                            String str = strArr[i];
                            InetAddress[] allByName = InetAddress.getAllByName(str);
                            if (allByName != null) {
                                for (InetAddress inetAddress : allByName) {
                                    if (inetAddress != null) {
                                        cn.fly.verify.e.a().a("preDns: " + str + ": " + inetAddress.getHostAddress());
                                    }
                                }
                            }
                        }
                    } catch (Throwable th) {
                        cn.fly.verify.e.a().b(th);
                    }
                }
            }.start();
        } catch (Throwable unused) {
        }
    }

    public static cn.fly.verify.j a(String str, String str2, String str3, int i, boolean z, Integer num, String str4, cn.fly.verify.d dVar) {
        cn.fly.verify.j jVar;
        if (i == 1) {
            cn.fly.verify.e.a().a("use multi operator");
            l lVar = new l();
            lVar.a(str2, str3, str, dVar);
            lVar.b(i);
            lVar.a(num);
            lVar.a(str4);
            return lVar;
        }
        if ("CMCC".equals(str) || "CMHK".equals(str)) {
            cn.fly.verify.j zVar = z ? new z() : new l();
            zVar.a(str2, str3, str, dVar);
            jVar = zVar;
        } else {
            String str5 = "CUCC";
            if ("CUCC".equals(str)) {
                jVar = new w();
            } else {
                str5 = "CTCC";
                if ("CTCC".equals(str)) {
                    jVar = new u();
                } else {
                    jVar = null;
                }
            }
            jVar.a(str2, str3, str5, dVar);
        }
        if (jVar != null) {
            jVar.a(num);
            jVar.a(str4);
        }
        return jVar;
    }

    public static String b() {
        String c2 = c();
        try {
            if ("45412".equals(c2)) {
                return "CMHK";
            }
            if (!"46000".equals(c2) && !"46002".equals(c2) && !"46004".equals(c2) && !"46007".equals(c2)) {
                if (!"46001".equals(c2) && !"46006".equals(c2) && !"46009".equals(c2)) {
                    if (!"46003".equals(c2) && !"46005".equals(c2)) {
                        if (!"46011".equals(c2)) {
                            return "UNKNOWN";
                        }
                    }
                    return "CTCC";
                }
                return "CUCC";
            }
            return "CMCC";
        } catch (Throwable unused) {
            return "UNKNOWN";
        }
    }

    public static int c(boolean z) {
        int intValue;
        synchronized (e) {
            if (d == null || z) {
                try {
                    boolean z2 = ah.a().r() == 1;
                    if (!z2) {
                        cn.fly.verify.e.a().a("not allowed slots");
                    }
                    if (z2) {
                        d = 0;
                        try {
                            Class<?> loadClass = a.c().getClassLoader().loadClass("android.os.SystemProperties");
                            String str = ((String) loadClass.getMethod(p3.f, String.class).invoke(loadClass, "gsm.sim.state")) + ((String) loadClass.getMethod(p3.f, String.class).invoke(loadClass, "gsm.sim.state.2"));
                            if (!TextUtils.isEmpty(str)) {
                                String[] split = str.split(",");
                                if (split.length > 0) {
                                    for (String str2 : split) {
                                        if (!TextUtils.isEmpty(str2) && !"ABSENT".equals(str2) && !"NOT_READY".equals(str2)) {
                                            d = Integer.valueOf(d.intValue() + 1);
                                        }
                                    }
                                }
                            }
                        } catch (Throwable th) {
                            cn.fly.verify.e.a().a(th);
                        }
                    } else {
                        d = -1;
                    }
                } catch (Throwable th2) {
                    cn.fly.verify.e.a().a(th2);
                    d = -1;
                }
            }
            intValue = d.intValue();
        }
        return intValue;
    }

    public static boolean d() {
        String h2 = dh.h();
        return NetworkUtil.NETWORK_CLASS_2G.equalsIgnoreCase(h2) || NetworkUtil.NETWORK_CLASS_3G.equalsIgnoreCase(h2) || NetworkUtil.NETWORK_CLASS_4G.equalsIgnoreCase(h2) || NetworkUtil.NETWORK_CLASS_5G.equalsIgnoreCase(h2) || NetworkUtil.NETWORK_TYPE_WIFI.equalsIgnoreCase(h2);
    }

    public static String a() {
        String b2 = b();
        return "CMHK".equals(b2) ? "CMCC" : b2;
    }

    public static String b(Throwable th) {
        if (th == null) {
            return "";
        }
        StringWriter stringWriter = new StringWriter();
        th.printStackTrace(new PrintWriter((Writer) stringWriter, true));
        stringWriter.getBuffer().toString();
        return stringWriter.getBuffer().toString();
    }

    public static String c() {
        return a(false);
    }

    public static boolean d(Context context) {
        if (context == null) {
            return true;
        }
        return NetworkUtil.NETWORK_TYPE_WIFI.equalsIgnoreCase(dh.h());
    }

    public static String a(int i, String str) {
        return str;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x010b A[Catch: all -> 0x0121, TryCatch #0 {all -> 0x0121, blocks: (B:4:0x0003, B:7:0x0123, B:8:0x0125, B:35:0x0103, B:37:0x010b, B:39:0x0119, B:62:0x00f5, B:13:0x0009, B:17:0x001e, B:18:0x002b, B:20:0x0031, B:22:0x003b, B:26:0x004a, B:28:0x0061, B:30:0x0067, B:31:0x0072, B:33:0x0078, B:40:0x008c, B:41:0x0091, B:42:0x0094, B:44:0x00a3, B:46:0x00a9, B:47:0x00b4, B:49:0x00ba, B:51:0x00d3, B:53:0x00d8, B:57:0x00e5, B:58:0x00dc, B:59:0x00ef), top: B:3:0x0003, inners: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.List<java.lang.Integer> b(boolean r5, cn.fly.verify.d r6) {
        /*
            Method dump skipped, instructions count: 297
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.fly.verify.util.h.b(boolean, cn.fly.verify.d):java.util.List");
    }

    public static boolean c(String str) {
        return str != null && str.startsWith("https");
    }

    @SuppressLint({"NewApi"})
    public static boolean d(String str) {
        try {
            Uri parse = Uri.parse(str.trim());
            if (parse != null) {
                String host = parse.getHost();
                if (a.f() >= 23 && !NetworkSecurityPolicy.getInstance().isCleartextTrafficPermitted()) {
                    if (a.f() >= 24) {
                        return ((Boolean) a.a(NetworkSecurityPolicy.getInstance(), "isCleartextTrafficPermitted", host)).booleanValue();
                    }
                    return false;
                }
            }
        } catch (Throwable unused) {
        }
        return true;
    }

    public static String a(long j) {
        try {
            int b2 = dh.b();
            String h2 = dh.h();
            if (b2 == -1 && !NetworkUtil.NETWORK_TYPE_WIFI.equalsIgnoreCase(h2)) {
                return h2;
            }
            if (Looper.myLooper() != Looper.getMainLooper() && b2 == -1 && j > 0) {
                while (dh.b() == -1) {
                    Thread.sleep(50L);
                    j -= 50;
                    if (j <= 0) {
                        break;
                    }
                }
                b2 = dh.b();
            }
            if (b2 == -1) {
                return "PENDING";
            }
            if (b2 == 20) {
                return "5G";
            }
            switch (b2) {
                case 1:
                case 2:
                case 4:
                case 7:
                case 11:
                    return "2G";
                case 3:
                case 5:
                case 6:
                case 8:
                case 9:
                case 10:
                case 12:
                case 14:
                case 15:
                    return "3G";
                case 13:
                    return "4G";
                default:
                    return "UNKNOWN";
            }
        } catch (Throwable unused) {
            return "UNKNOWN";
        }
    }

    public static boolean b(Context context) {
        return c(context) == 1;
    }

    public static String a(String str) {
        char[] charArray = str.toCharArray();
        int length = str.length() / 2;
        byte[] bArr = new byte[length];
        for (int i = 0; i < length; i++) {
            int i2 = i * 2;
            bArr[i] = (byte) ((("0123456789ABCDEF".indexOf(charArray[i2]) * 16) + "0123456789ABCDEF".indexOf(charArray[i2 + 1])) & 255);
        }
        return new String(bArr);
    }

    public static byte[] b(String str) {
        if (str == null) {
            return null;
        }
        char[] charArray = str.toCharArray();
        int length = charArray.length / 2;
        byte[] bArr = new byte[length];
        for (int i = 0; i < length; i++) {
            int i2 = i * 2;
            int digit = Character.digit(charArray[i2 + 1], 16) | (Character.digit(charArray[i2], 16) << 4);
            if (digit > 127) {
                digit += InputDeviceCompat.SOURCE_ANY;
            }
            bArr[i] = (byte) digit;
        }
        return bArr;
    }

    public static String a(Throwable th) {
        return a(th, 100);
    }

    public static String a(Throwable th, int i) {
        String b2 = b(th);
        return (b2 == null || b2.length() <= i) ? b2 : b2.substring(0, i);
    }

    public static String a(boolean z) {
        String str;
        try {
            str = dh.c();
        } catch (Throwable th) {
            cn.fly.verify.e.a().a(th, "[FlyVerify][%s][%s] ==>%s", "Util", "getMNC", "Check mobile data encountered exception");
            str = null;
        }
        if (!TextUtils.isEmpty(str) && !"-1".equalsIgnoreCase(str)) {
            return str;
        }
        if (TextUtils.isEmpty(f1650a) || z) {
            f1650a = dh.l();
        }
        return f1650a;
    }

    public static String a(byte[] bArr) {
        if (bArr == null || bArr.length == 0) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < bArr.length; i++) {
            char[] cArr = h;
            sb.append(cArr[(bArr[i] >> 4) & 15]);
            sb.append(cArr[bArr[i] & 15]);
        }
        return sb.toString();
    }

    /* JADX WARN: Code restructure failed: missing block: B:59:0x00d9, code lost:
    
        if (r2 == null) goto L54;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.List<java.lang.Integer> a(android.content.Context r10, java.util.List<java.lang.Integer> r11) {
        /*
            java.lang.String r0 = "sim_id"
            java.lang.String r1 = "_id"
            r2 = 0
            if (r11 == 0) goto L32
            boolean r3 = r11.isEmpty()
            if (r3 != 0) goto L32
            java.util.Iterator r3 = r11.iterator()
        L11:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L32
            java.lang.Object r4 = r3.next()
            java.lang.Integer r4 = (java.lang.Integer) r4
            if (r4 == 0) goto L11
            int r5 = r4.intValue()
            if (r5 == 0) goto L2c
            int r4 = r4.intValue()
            r5 = 1
            if (r4 != r5) goto L11
        L2c:
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            goto L33
        L32:
            r3 = r2
        L33:
            if (r3 != 0) goto L36
            return r11
        L36:
            java.lang.String r3 = "HUAWEI"
            java.lang.String r4 = cn.fly.verify.util.a.i()
            boolean r3 = r3.equalsIgnoreCase(r4)
            if (r3 != 0) goto L4e
            java.lang.String r3 = "HONOR"
            java.lang.String r4 = cn.fly.verify.util.a.i()
            boolean r3 = r3.equalsIgnoreCase(r4)
            if (r3 == 0) goto Le3
        L4e:
            int r3 = android.os.Build.VERSION.SDK_INT
            r4 = 28
            if (r3 > r4) goto Le3
            java.lang.String r3 = "content://telephony/siminfo"
            android.net.Uri r5 = android.net.Uri.parse(r3)
            android.content.ContentResolver r4 = r10.getContentResolver()     // Catch: java.lang.Throwable -> Lca
            java.lang.String[] r6 = new java.lang.String[]{r1, r0}     // Catch: java.lang.Throwable -> Lca
            java.lang.String r7 = "sim_id>=?"
            java.lang.String r10 = "0"
            java.lang.String[] r8 = new java.lang.String[]{r10}     // Catch: java.lang.Throwable -> Lca
            r9 = 0
            android.database.Cursor r2 = r4.query(r5, r6, r7, r8, r9)     // Catch: java.lang.Throwable -> Lca
            if (r2 == 0) goto Lcc
        L71:
            boolean r10 = r2.moveToNext()     // Catch: java.lang.Throwable -> Lca
            if (r10 == 0) goto Lcc
            int r10 = r2.getColumnIndex(r0)     // Catch: java.lang.Throwable -> Lbd
            int r10 = r2.getInt(r10)     // Catch: java.lang.Throwable -> Lbd
            int r3 = r2.getColumnIndex(r1)     // Catch: java.lang.Throwable -> Lbd
            int r3 = r2.getInt(r3)     // Catch: java.lang.Throwable -> Lbd
            r4 = 0
        L88:
            int r5 = r11.size()     // Catch: java.lang.Throwable -> Lbd
            if (r4 >= r5) goto L71
            java.lang.Object r5 = r11.get(r4)     // Catch: java.lang.Throwable -> Lbd
            java.lang.Integer r5 = (java.lang.Integer) r5     // Catch: java.lang.Throwable -> Lbd
            int r5 = r5.intValue()     // Catch: java.lang.Throwable -> Lbd
            r6 = -1
            if (r5 == r6) goto Lbf
            if (r5 != r10) goto Lbf
            java.lang.Integer r10 = java.lang.Integer.valueOf(r3)     // Catch: java.lang.Throwable -> Lbd
            r11.set(r4, r10)     // Catch: java.lang.Throwable -> Lbd
            cn.fly.verify.e r10 = cn.fly.verify.e.a()     // Catch: java.lang.Throwable -> Lbd
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Lbd
            r4.<init>()     // Catch: java.lang.Throwable -> Lbd
            java.lang.String r5 = "fixed = "
            r4.append(r5)     // Catch: java.lang.Throwable -> Lbd
            r4.append(r3)     // Catch: java.lang.Throwable -> Lbd
            java.lang.String r3 = r4.toString()     // Catch: java.lang.Throwable -> Lbd
            r10.a(r3)     // Catch: java.lang.Throwable -> Lbd
            goto L71
        Lbd:
            r10 = move-exception
            goto Lc2
        Lbf:
            int r4 = r4 + 1
            goto L88
        Lc2:
            cn.fly.verify.e r3 = cn.fly.verify.e.a()     // Catch: java.lang.Throwable -> Lca
            r3.a(r10)     // Catch: java.lang.Throwable -> Lca
            goto L71
        Lca:
            r10 = move-exception
            goto Ld2
        Lcc:
            if (r2 == 0) goto Le3
        Lce:
            r2.close()
            goto Le3
        Ld2:
            cn.fly.verify.e r0 = cn.fly.verify.e.a()     // Catch: java.lang.Throwable -> Ldc
            r0.a(r10)     // Catch: java.lang.Throwable -> Ldc
            if (r2 == 0) goto Le3
            goto Lce
        Ldc:
            r10 = move-exception
            if (r2 == 0) goto Le2
            r2.close()
        Le2:
            throw r10
        Le3:
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.fly.verify.util.h.a(android.content.Context, java.util.List):java.util.List");
    }

    public static void a(g gVar) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            gVar.newThreadStart();
        } else {
            gVar.run();
        }
    }

    public static boolean a(Context context) {
        try {
            TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
            if (telephonyManager.getSimState() == 1 || telephonyManager.getSimState() == 0) {
                cn.fly.verify.e.a().b("[FlyVerify] ==>%s", "NO SIM");
                return false;
            }
        } catch (Throwable unused) {
        }
        return true;
    }
}
