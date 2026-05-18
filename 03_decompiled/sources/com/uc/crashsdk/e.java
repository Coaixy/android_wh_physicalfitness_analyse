package com.uc.crashsdk;

import android.app.ActivityManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.ConditionVariable;
import android.os.Debug;
import android.os.Looper;
import android.os.ParcelFileDescriptor;
import android.os.Process;
import android.os.StatFs;
import android.os.StrictMode;
import com.cdo.oaps.ad.OapsKey;
import com.google.android.exoplayer2.ExoPlayer;
import com.huawei.hms.framework.common.BundleUtil;
import com.tencent.smtt.sdk.TbsListener;
import com.uc.crashsdk.a.h;
import com.uc.crashsdk.export.LogType;
import com.zjwh.android_wh_physicalfitness.config.MyKey;
import java.io.BufferedReader;
import java.io.Closeable;
import java.io.DataInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileReader;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.PrintStream;
import java.io.RandomAccessFile;
import java.lang.Thread;
import java.lang.reflect.Method;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class e implements Thread.UncaughtExceptionHandler {

    /* renamed from: a, reason: collision with root package name */
    static final /* synthetic */ boolean f11170a = true;
    private static long b;
    private static String i;
    private final List<FileInputStream> e = new ArrayList();
    private static final AtomicBoolean c = new AtomicBoolean(false);
    private static boolean d = false;
    private static long f = 0;
    private static long g = -1;
    private static boolean h = true;
    private static String j = "";
    private static String k = null;
    private static String l = null;
    private static String m = null;
    private static final Object n = new Object();
    private static final ConditionVariable o = new ConditionVariable();
    private static final Object p = new Object();
    private static final Object q = new Object();
    private static final Object r = new Object();
    private static final ArrayList<String> s = new ArrayList<>();
    private static int t = 0;
    private static String u = null;
    private static boolean v = false;
    private static String w = null;
    private static String x = null;
    private static final Object y = new Object();
    private static final Object z = new Object();
    private static Map<String, Integer> A = null;
    private static String B = null;
    private static int C = -1;
    private static int D = -1;
    private static int E = -1;
    private static int F = -1;
    private static int G = -1;
    private static int H = -1;
    private static int I = -1;
    private static String J = "?";
    private static boolean K = false;
    private static boolean L = false;
    private static int M = 0;
    private static int N = 0;
    private static boolean O = false;
    private static com.uc.crashsdk.a.e P = new com.uc.crashsdk.a.e(405);
    private static c Q = new c(0);
    private static boolean R = false;
    private static final com.uc.crashsdk.a.e S = new com.uc.crashsdk.a.e(412);
    private static Thread.UncaughtExceptionHandler T = null;
    private static Throwable U = null;
    private static boolean V = false;
    private static boolean W = false;
    private static Runnable X = null;
    private static final Object Y = new Object();
    private static int Z = 101;
    private static Runnable aa = new com.uc.crashsdk.a.e(407);
    private static final Object ab = new Object();
    private static volatile boolean ac = false;
    private static Object ad = new Object();
    private static ParcelFileDescriptor ae = null;
    private static boolean af = false;
    private static boolean ag = false;

    public static class b implements Comparator<File> {
        private b() {
        }

        @Override // java.util.Comparator
        public final /* synthetic */ int compare(File file, File file2) {
            File file3 = file;
            File file4 = file2;
            if (file3.lastModified() > file4.lastModified()) {
                return 1;
            }
            return file3.lastModified() < file4.lastModified() ? -1 : 0;
        }

        public /* synthetic */ b(byte b) {
            this();
        }
    }

    public static class c extends BroadcastReceiver {
        private c() {
        }

        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            String action = intent.getAction();
            if (!"android.intent.action.BATTERY_CHANGED".equals(action)) {
                if ("android.intent.action.BATTERY_LOW".equals(action) || "android.intent.action.BATTERY_OKAY".equals(action)) {
                    boolean unused = e.K = "android.intent.action.BATTERY_LOW".equals(action);
                    e.K();
                    return;
                } else {
                    if ("android.intent.action.ANR".equals(action)) {
                        try {
                            e.d(context);
                            return;
                        } catch (Throwable th) {
                            com.uc.crashsdk.a.g.a(th);
                            return;
                        }
                    }
                    return;
                }
            }
            int unused2 = e.C = intent.getIntExtra("level", -1);
            int unused3 = e.D = intent.getIntExtra("scale", -1);
            int unused4 = e.E = intent.getIntExtra("voltage", -1);
            int unused5 = e.F = intent.getIntExtra("health", -1);
            int unused6 = e.G = intent.getIntExtra("plugged", -1);
            int unused7 = e.H = intent.getIntExtra("status", -1);
            int unused8 = e.I = intent.getIntExtra("temperature", -1);
            String unused9 = e.J = intent.getStringExtra("technology");
            if (e.J() >= 2) {
                e.K();
                e.L();
            }
        }

        public /* synthetic */ c(byte b) {
            this();
        }
    }

    public e() {
        try {
            M();
        } catch (Throwable th) {
            com.uc.crashsdk.a.g.a(th);
        }
    }

    public static void A() {
        if (g.q()) {
            com.uc.crashsdk.a.f.a(0, new com.uc.crashsdk.a.e(403), 10000L);
        }
    }

    public static void B() {
        if (ac || com.uc.crashsdk.b.L()) {
            return;
        }
        com.uc.crashsdk.a.f.a(1, new com.uc.crashsdk.a.e(408), 1000L);
    }

    public static void C() {
        com.uc.crashsdk.a.f.a(1, new com.uc.crashsdk.a.e(409), 7000L);
    }

    public static void D() {
        int N2 = g.N();
        boolean z2 = false;
        boolean z3 = true;
        if (N2 != 0 && N2 != 3 && N2 != 4 && N2 == 1) {
            z3 = false;
        }
        if (!z3) {
            com.uc.crashsdk.a.a.a("crashsdk", "SIG 3 is disabled by settings");
        }
        boolean L2 = com.uc.crashsdk.b.L();
        if (Looper.getMainLooper() == Looper.myLooper() || !z3) {
            z2 = z3;
        } else {
            com.uc.crashsdk.a.f.a(2, new com.uc.crashsdk.a.e(413));
        }
        JNIBridge.nativeCmd(7, L2 ? 1L : 0L, null, null);
        if (z2) {
            JNIBridge.cmd(8);
        }
    }

    public static ParcelFileDescriptor E() {
        if (!com.uc.crashsdk.b.d) {
            com.uc.crashsdk.a.a.d("crashsdk", "Crash so is not loaded!");
            return null;
        }
        synchronized (ad) {
            try {
                ParcelFileDescriptor parcelFileDescriptor = ae;
                if (parcelFileDescriptor != null) {
                    return parcelFileDescriptor;
                }
                int cmd = (int) JNIBridge.cmd(14);
                if (cmd == -1) {
                    return null;
                }
                ParcelFileDescriptor adoptFd = ParcelFileDescriptor.adoptFd(cmd);
                ae = adoptFd;
                af = true;
                return adoptFd;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static boolean F() {
        return ag;
    }

    public static void G() {
        String X2 = g.X();
        File file = new File(X2);
        if (file.exists() && file.isDirectory()) {
            File[] listFiles = file.listFiles();
            if (listFiles == null) {
                com.uc.crashsdk.a.a.b("Ucebu can not list folder: " + X2);
                return;
            }
            for (File file2 : listFiles) {
                if (file2.isFile() && file2.getName().contains("ucebu")) {
                    a(false, false);
                    return;
                }
            }
        }
    }

    public static /* synthetic */ int J() {
        int i2 = M + 1;
        M = i2;
        return i2;
    }

    public static /* synthetic */ void K() {
        StringBuilder Y2;
        if (com.uc.crashsdk.b.d && (Y2 = Y()) != null) {
            JNIBridge.set(TbsListener.ErrorCode.DOWNLOAD_THROWABLE, Y2.toString());
        }
        L = true;
        Z();
    }

    public static /* synthetic */ int L() {
        M = 0;
        return 0;
    }

    private void M() {
        int I2 = g.I();
        for (int i2 = 0; i2 < I2; i2++) {
            try {
                this.e.add(new FileInputStream("/dev/null"));
            } catch (Exception e) {
                com.uc.crashsdk.a.g.a(e);
                return;
            }
        }
    }

    private void N() {
        Iterator<FileInputStream> it = this.e.iterator();
        while (it.hasNext()) {
            com.uc.crashsdk.a.g.a(it.next());
        }
        this.e.clear();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean O() {
        if (g.P()) {
            return true;
        }
        return a();
    }

    private static String P() {
        return g.e() + BundleUtil.UNDERLINE_TAG;
    }

    private static String Q() {
        return com.uc.crashsdk.b.B() ? "fg" : OapsKey.KEY_BG;
    }

    private static byte[] R() {
        byte[] bArr = null;
        int i2 = 1024;
        while (bArr == null && i2 > 0) {
            try {
                bArr = new byte[i2];
            } catch (Throwable unused) {
                i2 /= 2;
                if (i2 < 16) {
                    break;
                }
            }
        }
        return bArr;
    }

    private static String S() {
        return (!com.uc.crashsdk.b.F() || d) ? LogType.JAVA_TYPE : "ucebujava";
    }

    private static void T() {
        String str;
        BufferedReader bufferedReader;
        Throwable th;
        FileReader fileReader;
        String str2 = "-";
        try {
            str = Build.HARDWARE;
        } catch (Throwable th2) {
            com.uc.crashsdk.a.g.a(th2);
            str = "-";
        }
        try {
            fileReader = new FileReader(new File("/proc/cpuinfo"));
            try {
                bufferedReader = new BufferedReader(fileReader, 512);
                int i2 = 0;
                do {
                    try {
                        String readLine = bufferedReader.readLine();
                        if (readLine == null) {
                            break;
                        }
                        if (readLine.startsWith("Hardware")) {
                            str = readLine.substring(readLine.indexOf(":") + 1).trim();
                        } else if (readLine.startsWith("Processor")) {
                            str2 = readLine.substring(readLine.indexOf(":") + 1).trim();
                        }
                        i2++;
                    } catch (Throwable th3) {
                        th = th3;
                        try {
                            com.uc.crashsdk.a.g.a(th);
                            com.uc.crashsdk.a.g.a(fileReader);
                            com.uc.crashsdk.a.g.a(bufferedReader);
                            k = str;
                            l = str2;
                        } catch (Throwable th4) {
                            com.uc.crashsdk.a.g.a(fileReader);
                            com.uc.crashsdk.a.g.a(bufferedReader);
                            throw th4;
                        }
                    }
                } while (i2 < 2);
                com.uc.crashsdk.a.g.a(fileReader);
            } catch (Throwable th5) {
                bufferedReader = null;
                th = th5;
            }
        } catch (Throwable th6) {
            bufferedReader = null;
            th = th6;
            fileReader = null;
        }
        com.uc.crashsdk.a.g.a(bufferedReader);
        k = str;
        l = str2;
    }

    private static String U() {
        return g.W() + "bytes";
    }

    private static boolean V() {
        return Build.VERSION.SDK_INT < 29;
    }

    private static void W() {
        if (O || com.uc.crashsdk.b.F() || com.uc.crashsdk.b.L()) {
            return;
        }
        JNIBridge.cmd(18);
    }

    private static void X() {
        com.uc.crashsdk.a.f.a(3, new com.uc.crashsdk.a.e(414), 1000L);
    }

    private static StringBuilder Y() {
        String str;
        try {
            StringBuilder sb = new StringBuilder();
            sb.append("level: ");
            sb.append(C);
            sb.append("\n");
            sb.append("scale: ");
            sb.append(D);
            sb.append("\n");
            switch (F) {
                case 1:
                    str = " (Unknown)";
                    break;
                case 2:
                    str = " (Good)";
                    break;
                case 3:
                    str = " (Overheat)";
                    break;
                case 4:
                    str = " (Dead)";
                    break;
                case 5:
                    str = " (Over voltage)";
                    break;
                case 6:
                    str = " (Unspecified failure)";
                    break;
                case 7:
                    str = " (Cold)";
                    break;
                default:
                    str = " (?)";
                    break;
            }
            sb.append("health: ");
            sb.append(F);
            sb.append(str);
            sb.append("\n");
            int i2 = G;
            String str2 = i2 != 0 ? i2 != 1 ? i2 != 2 ? i2 != 4 ? " (?)" : " (Wireless)" : " (USB port)" : " (AC charger)" : " (None)";
            sb.append("pluged: ");
            sb.append(G);
            sb.append(str2);
            sb.append("\n");
            int i3 = H;
            String str3 = i3 != 1 ? i3 != 2 ? i3 != 3 ? i3 != 4 ? i3 != 5 ? " (?)" : " (Full)" : " (Not charging)" : " (Discharging)" : " (Charging)" : " (Unknown)";
            sb.append("status: ");
            sb.append(H);
            sb.append(str3);
            sb.append("\n");
            sb.append("voltage: ");
            sb.append(E);
            sb.append("\n");
            sb.append("temperature: ");
            sb.append(I);
            sb.append("\n");
            sb.append("technology: ");
            sb.append(J);
            sb.append("\n");
            sb.append("battery low: ");
            sb.append(K);
            sb.append("\n");
            return sb;
        } catch (Throwable th) {
            com.uc.crashsdk.a.g.a(th);
            return null;
        }
    }

    private static void Z() {
        if (com.uc.crashsdk.b.c && L && com.uc.crashsdk.a.c) {
            L = false;
            if (com.uc.crashsdk.a.f.b(P)) {
                return;
            }
            com.uc.crashsdk.a.f.a(0, P, ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS);
        }
    }

    public static boolean a() {
        if (f == 0) {
            f = 2L;
            if (h(com.uc.crashsdk.b.b("logs")) == 1) {
                f = 1L;
            }
        }
        return f == 1;
    }

    private static boolean aa() {
        return com.uc.crashsdk.b.d && JNIBridge.nativeIsCrashing();
    }

    private static void ab() {
        String Y2 = g.Y();
        File file = new File(Y2);
        if (file.isDirectory()) {
            try {
                File[] listFiles = file.listFiles();
                if (listFiles != null && listFiles.length > 150) {
                    Arrays.sort(listFiles, new b((byte) 0));
                    int length = listFiles.length - 150;
                    if (length < 0) {
                        length = 0;
                    }
                    long currentTimeMillis = System.currentTimeMillis();
                    int i2 = 0;
                    int i3 = 0;
                    int i4 = 0;
                    while (i2 < listFiles.length) {
                        File file2 = listFiles[i2];
                        boolean z2 = i2 < length;
                        if (!z2 && currentTimeMillis - file2.lastModified() >= 432000000) {
                            z2 = true;
                        }
                        if (!z2) {
                            break;
                        }
                        try {
                            file2.delete();
                            i3++;
                            i4 = 0;
                        } catch (Throwable th) {
                            i4++;
                            com.uc.crashsdk.a.g.a(th);
                        }
                        if (i4 >= 3) {
                            break;
                        } else {
                            i2++;
                        }
                    }
                    com.uc.crashsdk.a.a.a("Removed " + i3 + " logs in " + Y2);
                }
            } catch (Throwable th2) {
                com.uc.crashsdk.a.g.a(th2);
            }
        }
    }

    public static long b() {
        if (g == -1) {
            g = h(com.uc.crashsdk.b.b("local"));
        }
        return g;
    }

    private static String j(String str) {
        if (str == null) {
            str = String.valueOf(System.currentTimeMillis()) + new Random().nextInt(65536);
        }
        return String.format(Locale.US, "%s%s_%s_%s_%s_%s_", P(), g.T(), g.V(), i(Build.MODEL), i(Build.VERSION.RELEASE), str);
    }

    private static String k(String str) {
        return String.format(Locale.US, "%s%s_%s_%s.log", d(), n(), Q(), str);
    }

    private static String l(String str) {
        if (!com.uc.crashsdk.a.g.b(str)) {
            return "";
        }
        int indexOf = str.indexOf(0);
        if (indexOf >= 0) {
            str = str.substring(0, indexOf);
        }
        return str.trim();
    }

    private static String m(String str) {
        String a2 = com.uc.crashsdk.a.b.a(str, g.w(), g.v());
        if (!str.equals(a2)) {
            File file = new File(str);
            if (file.exists()) {
                file.delete();
            }
        }
        return a2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x0054, code lost:
    
        if (r8.endsWith(r4) != false) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x006c, code lost:
    
        if (r8.indexOf(".log", r8.lastIndexOf(95)) != r8.lastIndexOf(".log")) goto L28;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static boolean[] n(java.lang.String r8) {
        /*
            r0 = 0
            r1 = 1
            boolean r2 = com.uc.crashsdk.g.v()
            boolean r3 = com.uc.crashsdk.g.x()
            if (r2 != 0) goto Le
            if (r3 == 0) goto L6f
        Le:
            java.lang.String r4 = ".tmp"
            boolean r4 = r8.endsWith(r4)
            if (r4 != 0) goto L3b
            java.lang.String r4 = ".ec"
            boolean r4 = r8.contains(r4)
            if (r4 == 0) goto L1f
            goto L3b
        L1f:
            char r4 = java.io.File.separatorChar
            int r4 = r8.lastIndexOf(r4)
            if (r4 >= 0) goto L2a
            r4 = r0
            r5 = r4
            goto L2b
        L2a:
            r5 = r0
        L2b:
            r6 = 95
            int r4 = r8.indexOf(r6, r4)
            if (r4 < 0) goto L35
            int r5 = r5 + r1
            int r4 = r4 + r1
        L35:
            if (r4 >= 0) goto L2b
            r4 = 8
            if (r5 == r4) goto L3e
        L3b:
            r2 = r0
            r3 = r2
            goto L6f
        L3e:
            java.lang.String r4 = com.uc.crashsdk.g.w()
            java.lang.String r5 = ".log"
            boolean r7 = r8.endsWith(r5)
            if (r7 != 0) goto L59
            boolean r2 = com.uc.crashsdk.a.g.a(r4)
            if (r2 != 0) goto L3b
            boolean r8 = r8.endsWith(r4)
            if (r8 != 0) goto L57
            goto L3b
        L57:
            r2 = r0
            goto L6f
        L59:
            boolean r4 = com.uc.crashsdk.a.g.a(r4)
            if (r4 == 0) goto L60
            goto L57
        L60:
            int r4 = r8.lastIndexOf(r6)
            int r4 = r8.indexOf(r5, r4)
            int r8 = r8.lastIndexOf(r5)
            if (r4 == r8) goto L6f
            goto L57
        L6f:
            r8 = 2
            boolean[] r8 = new boolean[r8]
            r8[r0] = r2
            r8[r1] = r3
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.uc.crashsdk.e.n(java.lang.String):boolean[]");
    }

    /* JADX WARN: Can't wrap try/catch for region: R(12:3|4|(3:6|(3:9|(1:11)(15:12|13|14|(3:16|17|18)(1:51)|19|(1:47)(1:22)|23|(1:25)|26|27|28|29|30|31|32)|7)|52)|53|(0)|26|27|28|29|30|31|32) */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00d4, code lost:
    
        r15 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00df, code lost:
    
        com.uc.crashsdk.a.g.a(r15);
        r1 = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00db, code lost:
    
        r1 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00dc, code lost:
    
        r1 = null;
        r15 = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00d6, code lost:
    
        r1 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00d7, code lost:
    
        r1 = 0;
        r15 = r1;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00aa A[Catch: all -> 0x0053, TRY_LEAVE, TryCatch #1 {all -> 0x0053, blocks: (B:4:0x0003, B:6:0x002f, B:7:0x003d, B:9:0x0043, B:11:0x004e, B:13:0x0056, B:18:0x0069, B:19:0x007a, B:23:0x0085, B:25:0x00aa, B:31:0x00ce, B:32:0x00e3, B:41:0x00e5, B:42:0x00e8, B:50:0x0073), top: B:3:0x0003, inners: #5 }] */
    /* JADX WARN: Type inference failed for: r1v11, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v14, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r1v16, types: [java.util.Locale] */
    /* JADX WARN: Type inference failed for: r1v18, types: [java.util.regex.Pattern] */
    /* JADX WARN: Type inference failed for: r1v19, types: [java.util.regex.Matcher] */
    /* JADX WARN: Type inference failed for: r1v21 */
    /* JADX WARN: Type inference failed for: r1v22 */
    /* JADX WARN: Type inference failed for: r1v23 */
    /* JADX WARN: Type inference failed for: r1v24 */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r6v0, types: [java.lang.CharSequence, java.lang.StringBuffer] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static boolean o(java.lang.String r15) {
        /*
            Method dump skipped, instructions count: 235
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.uc.crashsdk.e.o(java.lang.String):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x00b3 A[Catch: all -> 0x0019, TryCatch #0 {all -> 0x0019, blocks: (B:4:0x0003, B:6:0x0008, B:7:0x001c, B:9:0x0027, B:10:0x0031, B:12:0x00b3, B:17:0x00d9, B:23:0x00f4, B:24:0x00e4, B:38:0x0101, B:41:0x010b, B:45:0x0037, B:47:0x003f, B:48:0x0048, B:50:0x0050, B:52:0x0058, B:54:0x0060, B:59:0x006f, B:61:0x0079, B:63:0x0086, B:65:0x0090, B:66:0x009b, B:68:0x00a5), top: B:3:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00a5 A[Catch: all -> 0x0019, TryCatch #0 {all -> 0x0019, blocks: (B:4:0x0003, B:6:0x0008, B:7:0x001c, B:9:0x0027, B:10:0x0031, B:12:0x00b3, B:17:0x00d9, B:23:0x00f4, B:24:0x00e4, B:38:0x0101, B:41:0x010b, B:45:0x0037, B:47:0x003f, B:48:0x0048, B:50:0x0050, B:52:0x0058, B:54:0x0060, B:59:0x006f, B:61:0x0079, B:63:0x0086, B:65:0x0090, B:66:0x009b, B:68:0x00a5), top: B:3:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00b0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static boolean p(java.lang.String r14) {
        /*
            Method dump skipped, instructions count: 271
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.uc.crashsdk.e.p(java.lang.String):boolean");
    }

    private static Map<String, Integer> q(String str) {
        HashMap hashMap = new HashMap();
        for (String str2 : str.split("\\|", 30)) {
            String[] split = str2.split(":", 3);
            if (split.length == 2) {
                String trim = split[0].trim();
                if (!com.uc.crashsdk.a.g.a(trim)) {
                    int i2 = 1;
                    try {
                        i2 = Integer.parseInt(split[1].trim(), 10);
                    } catch (Throwable th) {
                        com.uc.crashsdk.a.g.a(th);
                    }
                    hashMap.put(trim, Integer.valueOf(i2));
                }
            }
        }
        return hashMap;
    }

    private static void r(String str) {
        if (g.q()) {
            try {
                ab();
            } catch (Throwable th) {
                com.uc.crashsdk.a.g.a(th);
            }
            if (str == null || "".equals(str)) {
                return;
            }
            try {
                File file = new File(g.Y());
                if (!file.exists()) {
                    file.mkdirs();
                }
                com.uc.crashsdk.a.a.a("crashsdk", "copy log to: " + file);
                com.uc.crashsdk.a.g.a(new File(str), file);
            } catch (Throwable th2) {
                com.uc.crashsdk.a.g.a(th2);
            }
        }
    }

    private static String s(String str) {
        return String.format("$^%s^$", str);
    }

    public static void t() {
        Thread.setDefaultUncaughtExceptionHandler(T);
    }

    public static boolean u() {
        return c.get() || aa();
    }

    public static Throwable v() {
        return U;
    }

    public static int w() {
        if (com.uc.crashsdk.b.I() == 5) {
            return Z;
        }
        return 100;
    }

    public static void x() {
        long o2 = g.o();
        if (o2 < 0) {
            return;
        }
        boolean z2 = com.uc.crashsdk.b.I() == 5;
        com.uc.crashsdk.a.f.a(0, new com.uc.crashsdk.a.e(401));
        if (z2) {
            com.uc.crashsdk.a.e eVar = new com.uc.crashsdk.a.e(402);
            X = eVar;
            com.uc.crashsdk.a.f.a(0, eVar, o2);
        }
    }

    public static void y() {
        if (com.uc.crashsdk.b.c && com.uc.crashsdk.a.c && !com.uc.crashsdk.a.f.b(aa)) {
            com.uc.crashsdk.a.f.a(0, aa, 1000L);
        }
    }

    public static boolean z() {
        synchronized (Y) {
            try {
                Runnable runnable = X;
                if (runnable == null || W) {
                    return false;
                }
                com.uc.crashsdk.a.f.a(runnable);
                X = null;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable th) {
        a(thread, th, false);
    }

    public static String d() {
        String str = i;
        if (str != null) {
            return str;
        }
        String j2 = j(null);
        i = j2;
        return j2;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00a1 A[Catch: all -> 0x00bf, TRY_LEAVE, TryCatch #5 {all -> 0x00bf, blocks: (B:43:0x008f, B:45:0x00a1), top: B:42:0x008f }] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00cf A[Catch: all -> 0x00fe, TryCatch #4 {all -> 0x00fe, blocks: (B:50:0x00c9, B:52:0x00cf, B:54:0x00d7, B:55:0x0100, B:57:0x0106, B:59:0x010e), top: B:49:0x00c9 }] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0106 A[Catch: all -> 0x00fe, TryCatch #4 {all -> 0x00fe, blocks: (B:50:0x00c9, B:52:0x00cf, B:54:0x00d7, B:55:0x0100, B:57:0x0106, B:59:0x010e), top: B:49:0x00c9 }] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00c2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String e() {
        /*
            Method dump skipped, instructions count: 315
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.uc.crashsdk.e.e():java.lang.String");
    }

    public static String f() {
        if (com.uc.crashsdk.a.g.a(k)) {
            T();
        }
        return k;
    }

    private static long h(String str) {
        try {
            Method declaredMethod = Class.forName("android.os.SystemProperties").getDeclaredMethod("getLong", String.class, Long.TYPE);
            if (declaredMethod != null) {
                declaredMethod.setAccessible(true);
                return ((Long) declaredMethod.invoke(null, str, 0L)).longValue();
            }
        } catch (Throwable th) {
            com.uc.crashsdk.a.g.a(th);
        }
        return 0L;
    }

    private static String i(String str) {
        try {
            return str.replaceAll("[^0-9a-zA-Z-.]", "-");
        } catch (Throwable unused) {
            return "unknown";
        }
    }

    public static void s() {
        T = Thread.getDefaultUncaughtExceptionHandler();
        Thread.setDefaultUncaughtExceptionHandler(new e());
    }

    public static void c() {
        i = null;
    }

    public static boolean b(int i2, Object[] objArr) {
        if (i2 == 451) {
            if (f11170a || objArr != null) {
                return a((String) objArr[0], (d) objArr[1]);
            }
            throw new AssertionError();
        }
        if (i2 != 452) {
            if (f11170a) {
                return false;
            }
            throw new AssertionError();
        }
        if (!f11170a && objArr == null) {
            throw new AssertionError();
        }
        String str = (String) objArr[0];
        d dVar = (d) objArr[1];
        return com.uc.crashsdk.a.g.a(new File(str), String.format(Locale.US, "%d %d %d %d", Long.valueOf(dVar.f11172a), Long.valueOf(dVar.b), Integer.valueOf(dVar.c), Integer.valueOf(dVar.d)).getBytes());
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0080 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static void c(java.io.OutputStream r8) {
        /*
            java.lang.String r0 = "UTF-8"
            boolean r1 = com.uc.crashsdk.b.d
            r2 = 0
            if (r1 == 0) goto L3d
            java.lang.String r0 = com.uc.crashsdk.b.o()
            com.uc.crashsdk.e.h = r2
            r1 = 17
            long r1 = com.uc.crashsdk.JNIBridge.cmd(r1, r0)
            r3 = 1
            int r1 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            r2 = 1
            if (r1 != 0) goto L3a
            java.io.File r1 = new java.io.File
            r1.<init>(r0)
            byte[] r0 = com.uc.crashsdk.a.g.e(r1)     // Catch: java.lang.Throwable -> L29
            if (r0 == 0) goto L2d
            r8.write(r0)     // Catch: java.lang.Throwable -> L29
            goto L2d
        L29:
            r0 = move-exception
            a(r0, r8)
        L2d:
            r1.delete()     // Catch: java.lang.Throwable -> L31
            goto L35
        L31:
            r0 = move-exception
            a(r0, r8)
        L35:
            com.uc.crashsdk.e.h = r2
            a(r8)
        L3a:
            com.uc.crashsdk.e.h = r2
            return
        L3d:
            r1 = 0
            int r3 = com.uc.crashsdk.g.J()     // Catch: java.lang.Throwable -> L78
            java.io.File r4 = new java.io.File     // Catch: java.lang.Throwable -> L6c
            java.lang.String r5 = "/proc/self/fd"
            r4.<init>(r5)     // Catch: java.lang.Throwable -> L6c
            java.io.File[] r1 = r4.listFiles()     // Catch: java.lang.Throwable -> L6c
            if (r1 == 0) goto L6e
            java.util.Locale r4 = java.util.Locale.US     // Catch: java.lang.Throwable -> L6c
            java.lang.String r5 = "opened file count: %d, write limit: %d.\n"
            int r6 = r1.length     // Catch: java.lang.Throwable -> L6c
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)     // Catch: java.lang.Throwable -> L6c
            java.lang.Integer r7 = java.lang.Integer.valueOf(r3)     // Catch: java.lang.Throwable -> L6c
            java.lang.Object[] r6 = new java.lang.Object[]{r6, r7}     // Catch: java.lang.Throwable -> L6c
            java.lang.String r4 = java.lang.String.format(r4, r5, r6)     // Catch: java.lang.Throwable -> L6c
            byte[] r4 = r4.getBytes(r0)     // Catch: java.lang.Throwable -> L6c
            r8.write(r4)     // Catch: java.lang.Throwable -> L6c
            goto L7e
        L6c:
            r4 = move-exception
            goto L7b
        L6e:
            java.lang.String r4 = "[DEBUG] listFiles failed!\n"
            byte[] r4 = r4.getBytes(r0)     // Catch: java.lang.Throwable -> L6c
            r8.write(r4)     // Catch: java.lang.Throwable -> L6c
            goto L7e
        L78:
            r4 = move-exception
            r3 = 900(0x384, float:1.261E-42)
        L7b:
            a(r4, r8)
        L7e:
            if (r1 == 0) goto Lc5
            int r4 = r1.length     // Catch: java.lang.Throwable -> Lc1
            if (r4 < r3) goto Lc5
            java.lang.String r3 = "opened files:\n"
            byte[] r3 = r3.getBytes(r0)     // Catch: java.lang.Throwable -> Lc1
            r8.write(r3)     // Catch: java.lang.Throwable -> Lc1
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Lc1
            r3.<init>()     // Catch: java.lang.Throwable -> Lc1
            int r4 = r1.length     // Catch: java.lang.Throwable -> Lb1
        L92:
            if (r2 >= r4) goto Lb5
            r5 = r1[r2]     // Catch: java.lang.Throwable -> Lb1
            java.lang.String r6 = r5.getName()     // Catch: java.lang.Throwable -> Lb1
            r3.append(r6)     // Catch: java.lang.Throwable -> Lb1
            java.lang.String r6 = " -> "
            r3.append(r6)     // Catch: java.lang.Throwable -> Lb1
            java.lang.String r5 = r5.getCanonicalPath()     // Catch: java.lang.Throwable -> Lb1
            r3.append(r5)     // Catch: java.lang.Throwable -> Lb1
            java.lang.String r5 = "\n"
            r3.append(r5)     // Catch: java.lang.Throwable -> Lb1
            int r2 = r2 + 1
            goto L92
        Lb1:
            r1 = move-exception
            a(r1, r8)     // Catch: java.lang.Throwable -> Lc1
        Lb5:
            java.lang.String r1 = r3.toString()     // Catch: java.lang.Throwable -> Lc1
            byte[] r0 = r1.getBytes(r0)     // Catch: java.lang.Throwable -> Lc1
            r8.write(r0)     // Catch: java.lang.Throwable -> Lc1
            goto Lc5
        Lc1:
            r0 = move-exception
            a(r0, r8)
        Lc5:
            a(r8)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.uc.crashsdk.e.c(java.io.OutputStream):void");
    }

    public static String g() {
        try {
            StringBuilder sb = new StringBuilder();
            sb.append("JavaMax:    ");
            sb.append(Runtime.getRuntime().maxMemory() / 1024);
            sb.append(" kB\n");
            sb.append("JavaTotal:  ");
            sb.append(Runtime.getRuntime().totalMemory() / 1024);
            sb.append(" kB\n");
            sb.append("JavaFree:   ");
            sb.append(Runtime.getRuntime().freeMemory() / 1024);
            sb.append(" kB\n");
            sb.append("NativeHeap: ");
            sb.append(Debug.getNativeHeapSize() / 1024);
            sb.append(" kB\n");
            sb.append("NativeAllocated: ");
            sb.append(Debug.getNativeHeapAllocatedSize() / 1024);
            sb.append(" kB\n");
            sb.append("NativeFree: ");
            sb.append(Debug.getNativeHeapFreeSize() / 1024);
            sb.append(" kB\n");
            try {
                ActivityManager activityManager = (ActivityManager) com.uc.crashsdk.a.g.a().getSystemService("activity");
                if (activityManager != null) {
                    ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
                    activityManager.getMemoryInfo(memoryInfo);
                    sb.append("availMem:   ");
                    sb.append(memoryInfo.availMem / 1024);
                    sb.append(" kB\n");
                    sb.append("threshold:  ");
                    sb.append(memoryInfo.threshold / 1024);
                    sb.append(" kB\n");
                    sb.append("lowMemory:  ");
                    sb.append(memoryInfo.lowMemory);
                    sb.append("\n");
                }
            } catch (Throwable th) {
                com.uc.crashsdk.a.g.a(th);
            }
            return sb.toString();
        } catch (Throwable th2) {
            com.uc.crashsdk.a.g.a(th2);
            return "";
        }
    }

    public static boolean i() {
        return d;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0025 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0026 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static void d(java.io.OutputStream r9) {
        /*
            java.lang.String r0 = "UTF-8"
            r1 = 0
            r2 = 0
            int r3 = com.uc.crashsdk.g.K()     // Catch: java.lang.Throwable -> L1c
            java.io.File r4 = new java.io.File     // Catch: java.lang.Throwable -> L1a
            java.lang.String r5 = "/proc/self/task"
            r4.<init>(r5)     // Catch: java.lang.Throwable -> L1a
            java.io.File[] r1 = r4.listFiles()     // Catch: java.lang.Throwable -> L1a
            if (r1 != 0) goto L16
            return
        L16:
            int r4 = r1.length     // Catch: java.lang.Throwable -> L1a
            if (r4 >= r3) goto L23
            return
        L1a:
            r4 = move-exception
            goto L1f
        L1c:
            r4 = move-exception
            r3 = 300(0x12c, float:4.2E-43)
        L1f:
            com.uc.crashsdk.a.g.a(r4)
            r4 = r2
        L23:
            if (r1 != 0) goto L26
            return
        L26:
            java.lang.String r5 = "threads info:\n"
            byte[] r5 = r5.getBytes(r0)     // Catch: java.lang.Throwable -> L88
            r9.write(r5)     // Catch: java.lang.Throwable -> L88
            java.util.Locale r5 = java.util.Locale.US     // Catch: java.lang.Throwable -> L88
            java.lang.String r6 = "threads count: %d, dump limit: %d.\n"
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)     // Catch: java.lang.Throwable -> L88
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)     // Catch: java.lang.Throwable -> L88
            java.lang.Object[] r3 = new java.lang.Object[]{r4, r3}     // Catch: java.lang.Throwable -> L88
            java.lang.String r3 = java.lang.String.format(r5, r6, r3)     // Catch: java.lang.Throwable -> L88
            byte[] r3 = r3.getBytes(r0)     // Catch: java.lang.Throwable -> L88
            r9.write(r3)     // Catch: java.lang.Throwable -> L88
            java.lang.String r3 = " tid     name\n"
            byte[] r3 = r3.getBytes(r0)     // Catch: java.lang.Throwable -> L88
            r9.write(r3)     // Catch: java.lang.Throwable -> L88
            int r3 = r1.length     // Catch: java.lang.Throwable -> L88
            r4 = r2
        L55:
            if (r4 >= r3) goto L8c
            r5 = r1[r4]     // Catch: java.lang.Throwable -> L88
            java.io.File r6 = new java.io.File     // Catch: java.lang.Throwable -> L88
            java.lang.String r7 = r5.getPath()     // Catch: java.lang.Throwable -> L88
            java.lang.String r8 = "comm"
            r6.<init>(r7, r8)     // Catch: java.lang.Throwable -> L88
            r7 = 128(0x80, float:1.8E-43)
            java.lang.String r6 = com.uc.crashsdk.a.g.a(r6, r7, r2)     // Catch: java.lang.Throwable -> L88
            java.lang.String r6 = l(r6)     // Catch: java.lang.Throwable -> L88
            java.util.Locale r7 = java.util.Locale.US     // Catch: java.lang.Throwable -> L88
            java.lang.String r8 = "%5s %s\n"
            java.lang.String r5 = r5.getName()     // Catch: java.lang.Throwable -> L88
            java.lang.Object[] r5 = new java.lang.Object[]{r5, r6}     // Catch: java.lang.Throwable -> L88
            java.lang.String r5 = java.lang.String.format(r7, r8, r5)     // Catch: java.lang.Throwable -> L88
            byte[] r5 = r5.getBytes(r0)     // Catch: java.lang.Throwable -> L88
            r9.write(r5)     // Catch: java.lang.Throwable -> L88
            int r4 = r4 + 1
            goto L55
        L88:
            r0 = move-exception
            a(r0, r9)
        L8c:
            a(r9)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.uc.crashsdk.e.d(java.io.OutputStream):void");
    }

    private static void f(OutputStream outputStream) {
        String m2;
        try {
            outputStream.write("recent status:\n".getBytes("UTF-8"));
        } catch (Throwable th) {
            a(th, outputStream);
        }
        try {
            if (ag) {
                m2 = s("LASTVER");
            } else {
                m2 = com.uc.crashsdk.a.m();
            }
            outputStream.write(String.format(Locale.US, "last version: '%s'\n", m2).getBytes("UTF-8"));
        } catch (Throwable th2) {
            a(th2, outputStream);
        }
        try {
            ArrayList<String> arrayList = s;
            synchronized (arrayList) {
                try {
                    if (u != null) {
                        outputStream.write(String.format(Locale.US, "generating log: %s\n", u).getBytes("UTF-8"));
                    }
                    if (t > 0 || arrayList.size() > 0) {
                        outputStream.write(String.format(Locale.US, "generated %d logs, recent are:\n", Integer.valueOf(t)).getBytes("UTF-8"));
                        Iterator<String> it = arrayList.iterator();
                        while (it.hasNext()) {
                            outputStream.write(String.format(Locale.US, "* %s\n", it.next()).getBytes("UTF-8"));
                        }
                    }
                } finally {
                }
            }
            Locale locale = Locale.US;
            outputStream.write(String.format(locale, "dumping all threads: %s\n", Boolean.valueOf(v)).getBytes("UTF-8"));
            String str = w;
            if (str != null) {
                outputStream.write(String.format(locale, "dumping threads: %s\n", str).getBytes("UTF-8"));
            }
        } catch (Throwable th3) {
            a(th3, outputStream);
        }
        a(outputStream);
    }

    public static String k() {
        String str = x;
        if (com.uc.crashsdk.a.g.a(str)) {
            synchronized (y) {
                str = com.uc.crashsdk.a.g.a(com.uc.crashsdk.b.i(), g.y(), true);
                x = str;
            }
        }
        return str;
    }

    public static void a(int i2, Object[] objArr) {
        int i3;
        switch (i2) {
            case 401:
                JNIBridge.nativeCmd(10, com.uc.crashsdk.b.I() == 5 ? 1L : 0L, null, null);
                com.uc.crashsdk.a.c = true;
                com.uc.crashsdk.a.a(false);
                L = true;
                Z();
                y();
                return;
            case 402:
                Object obj = Y;
                synchronized (obj) {
                    try {
                        if (X == null) {
                            return;
                        }
                        W = true;
                        if (com.uc.crashsdk.b.q()) {
                            return;
                        }
                        if (!com.uc.crashsdk.a.d.e()) {
                            com.uc.crashsdk.a.a.c("DEBUG", com.uc.crashsdk.a.d.b());
                            return;
                        }
                        if (!d(LogType.UNEXP_TYPE)) {
                            com.uc.crashsdk.a.a.d("DEBUG", "unexp sample miss");
                            return;
                        }
                        int nativeGenerateUnexpLog = JNIBridge.nativeGenerateUnexpLog(g.o(), g.p());
                        if (nativeGenerateUnexpLog != 0) {
                            f.a(11);
                            if ((nativeGenerateUnexpLog & 4352) != 0) {
                                Z = 105;
                                i3 = 30;
                            } else if ((nativeGenerateUnexpLog & LogType.UNEXP_EXIT) != 0) {
                                Z = 104;
                                i3 = 31;
                            } else if ((nativeGenerateUnexpLog & LogType.UNEXP_RESTART) != 0) {
                                Z = 106;
                                i3 = 32;
                            } else {
                                if ((nativeGenerateUnexpLog & 1280) != 0) {
                                    Z = 103;
                                    f.a(10);
                                } else if ((nativeGenerateUnexpLog & LogType.UNEXP_LOW_MEMORY) != 0) {
                                    Z = 107;
                                    f.a(29);
                                } else {
                                    Z = 102;
                                }
                                a(true);
                            }
                            f.a(i3);
                            a(true);
                        }
                        synchronized (obj) {
                            X = null;
                        }
                        return;
                    } finally {
                    }
                }
            case 403:
                ab();
                return;
            case 404:
            default:
                if (!f11170a) {
                    throw new AssertionError();
                }
                return;
            case 405:
                L = false;
                StringBuilder Y2 = Y();
                String g2 = com.uc.crashsdk.b.g();
                if (Y2 != null) {
                    com.uc.crashsdk.a.g.a(new File(g2), Y2.toString());
                    return;
                }
                return;
            case 406:
                if (!f11170a && objArr == null) {
                    throw new AssertionError();
                }
                a((String) objArr[0], ((Boolean) objArr[1]).booleanValue(), ((Boolean) objArr[2]).booleanValue());
                return;
            case 407:
                try {
                    com.uc.crashsdk.a.d();
                    return;
                } catch (Throwable th) {
                    com.uc.crashsdk.a.g.a(th);
                    return;
                }
            case 408:
                synchronized (ab) {
                    try {
                        if (!ac && g.Q() && com.uc.crashsdk.b.z()) {
                            com.uc.crashsdk.b.s();
                            h.f();
                            f.c();
                            if (com.uc.crashsdk.b.F()) {
                                C();
                            }
                            if (g.Q()) {
                                a(Calendar.getInstance());
                            }
                            ac = true;
                            return;
                        }
                        return;
                    } finally {
                    }
                }
            case 409:
                d(false);
                return;
            case 410:
                a(false, true);
                return;
            case 411:
                if (com.uc.crashsdk.b.d) {
                    JNIBridge.set(28, d(LogType.NATIVE_TYPE));
                    JNIBridge.set(29, d(LogType.ANR_TYPE));
                    return;
                }
                return;
            case 412:
                if (!R && com.uc.crashsdk.b.B() && g.M()) {
                    b(com.uc.crashsdk.a.g.a());
                    return;
                }
                if (R) {
                    if (com.uc.crashsdk.b.B() && g.M()) {
                        return;
                    }
                    try {
                        com.uc.crashsdk.a.g.a().unregisterReceiver(Q);
                        R = false;
                        return;
                    } catch (Throwable th2) {
                        com.uc.crashsdk.a.g.a(th2);
                        return;
                    }
                }
                return;
            case 413:
                JNIBridge.cmd(8);
                return;
            case 414:
                try {
                    if (d(com.uc.crashsdk.a.g.a())) {
                        return;
                    }
                    int i4 = N + 1;
                    N = i4;
                    if (i4 < 10) {
                        X();
                        return;
                    } else {
                        if (com.uc.crashsdk.b.d) {
                            JNIBridge.set(130, "(get failed)");
                            return;
                        }
                        return;
                    }
                } catch (Throwable th3) {
                    com.uc.crashsdk.a.g.a(th3);
                    return;
                }
            case 415:
                if (!f11170a && objArr == null) {
                    throw new AssertionError();
                }
                long longValue = ((Long) objArr[0]).longValue();
                Calendar calendar = Calendar.getInstance();
                if (calendar.getTimeInMillis() >= longValue) {
                    h.g();
                    f.a(100);
                    d(true);
                    f.a(true);
                    h.b();
                } else {
                    h.h();
                    h.i();
                    h.c();
                }
                a(calendar);
                break;
            case 416:
                break;
        }
        W();
    }

    public static void l() {
        synchronized (y) {
            x = null;
        }
    }

    public static class a extends OutputStream {

        /* renamed from: a, reason: collision with root package name */
        private final long f11171a;
        private final OutputStream b;
        private int c = 0;
        private int d = 0;
        private boolean e = false;

        public a(long j, OutputStream outputStream) {
            this.f11171a = j;
            this.b = outputStream;
        }

        /* JADX WARN: Removed duplicated region for block: B:12:0x0027  */
        /* JADX WARN: Removed duplicated region for block: B:14:0x0037  */
        /* JADX WARN: Removed duplicated region for block: B:16:0x0030  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        private int a(byte[] r6, int r7, int r8) {
            /*
                r5 = this;
                int r0 = r5.d
                int r0 = r0 + r8
                r5.d = r0
                boolean r0 = r5.e
                if (r0 == 0) goto Lb
                r6 = 0
                return r6
            Lb:
                int r0 = com.uc.crashsdk.g.A()
                if (r0 <= 0) goto L19
                int r1 = r5.c
                int r2 = r1 + r8
                if (r2 <= r0) goto L19
                int r0 = r0 - r1
                goto L1a
            L19:
                r0 = r8
            L1a:
                int r1 = r5.c
                int r1 = r1 + r0
                r5.c = r1
                long r1 = r5.f11171a
                r3 = 0
                int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
                if (r1 == 0) goto L30
                java.lang.String r1 = new java.lang.String
                r1.<init>(r6, r7, r0)
                r5.b(r1)
                goto L35
            L30:
                java.io.OutputStream r1 = r5.b
                r1.write(r6, r7, r0)
            L35:
                if (r0 >= r8) goto L3a
                r6 = 1
                r5.e = r6
            L3a:
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.uc.crashsdk.e.a.a(byte[], int, int):int");
        }

        private void b(String str) {
            if (com.uc.crashsdk.b.d) {
                JNIBridge.nativeClientWriteData(this.f11171a, str);
            }
        }

        @Override // java.io.OutputStream
        public final void write(int i) {
            if (e.h && e.O()) {
                com.uc.crashsdk.a.a.d("DEBUG", String.format(Locale.US, "%c", Integer.valueOf(i)));
            }
            if (this.f11171a != 0) {
                b(String.format(Locale.US, "%c", Integer.valueOf(i)));
            } else {
                this.b.write(i);
            }
            this.c++;
            this.d++;
        }

        @Override // java.io.OutputStream
        public final void write(byte[] bArr, int i, int i2) {
            if (e.h && e.O()) {
                byte[] bArr2 = new byte[i2];
                System.arraycopy(bArr, i, bArr2, 0, i2);
                if (i2 != 1 || bArr2[0] != 10) {
                    try {
                        com.uc.crashsdk.a.a.d("DEBUG", new String(bArr2));
                    } catch (Throwable unused) {
                    }
                }
            }
            a(bArr, i, i2);
        }

        public final void a() {
            try {
                if (this.d - this.c > 0) {
                    a("\n");
                    a("--- --- --- --- --- --- --- --- --- --- --- --- --- --- --- ---\n");
                }
                a(String.format(Locale.US, "Full: %d bytes, write: %d bytes, limit: %d bytes, reject: %d bytes.\n", Integer.valueOf(this.d), Integer.valueOf(this.c), Integer.valueOf(g.A()), Integer.valueOf(this.d - this.c)));
            } catch (Throwable th) {
                com.uc.crashsdk.a.g.a(th);
            }
        }

        @Override // java.io.OutputStream
        public final void write(byte[] bArr) {
            if (e.h && e.O() && (bArr.length != 1 || bArr[0] != 10)) {
                try {
                    com.uc.crashsdk.a.a.d("DEBUG", new String(bArr));
                } catch (Throwable unused) {
                }
            }
            a(bArr, 0, bArr.length);
        }

        public final void a(String str) {
            if (e.h && e.O()) {
                com.uc.crashsdk.a.a.d("DEBUG", str);
            }
            if (this.f11171a != 0) {
                b(str);
            } else {
                this.b.write(str.getBytes("UTF-8"));
            }
        }
    }

    public static String h() {
        String str = m;
        if (str != null) {
            return str;
        }
        String a2 = a(Process.myPid());
        m = a2;
        return a2;
    }

    public static class d {

        /* renamed from: a, reason: collision with root package name */
        long f11172a;
        long b;
        int c;
        int d;
        boolean e;
        boolean f;
        boolean g;

        private d() {
            this.f11172a = 0L;
            this.b = 0L;
            this.c = 0;
            this.d = 0;
            this.e = false;
            this.f = false;
            this.g = false;
        }

        public /* synthetic */ d(byte b) {
            this();
        }
    }

    public static void j() {
        try {
            StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(StrictMode.getThreadPolicy()).permitNetwork().build());
        } catch (Throwable th) {
            com.uc.crashsdk.a.g.a(th);
        }
    }

    public static void m() {
        if (ag) {
            return;
        }
        com.uc.crashsdk.a.f.a(1, new com.uc.crashsdk.a.e(411), 1000L);
    }

    public static void p() {
        String str;
        Throwable th;
        if (com.uc.crashsdk.a.g.a(B)) {
            String str2 = null;
            try {
                File file = new File(g.W() + "unique");
                if (file.exists()) {
                    str = com.uc.crashsdk.a.g.a(file, 48, false);
                    try {
                        if (str != null) {
                            try {
                                if (str.length() == 36) {
                                    str2 = str.replaceAll("[^0-9a-zA-Z-]", "-");
                                }
                            } catch (Exception e) {
                                com.uc.crashsdk.a.g.a(e);
                            }
                        }
                        str2 = str;
                    } catch (Throwable th2) {
                        th = th2;
                        com.uc.crashsdk.a.g.a(th);
                        str2 = str;
                        B = str2;
                    }
                }
                if (com.uc.crashsdk.a.g.a(str2)) {
                    com.uc.crashsdk.b.G();
                    str2 = UUID.randomUUID().toString();
                    if (!com.uc.crashsdk.a.g.a(str2)) {
                        com.uc.crashsdk.a.g.a(file, str2.getBytes());
                    }
                }
            } catch (Throwable th3) {
                str = str2;
                th = th3;
            }
            B = str2;
        }
    }

    public static String q() {
        return B;
    }

    public static void r() {
        O = false;
        if (!com.uc.crashsdk.b.B()) {
            com.uc.crashsdk.a.f.a(3, new com.uc.crashsdk.a.e(416), 11000L);
        }
        if (V()) {
            return;
        }
        N = 0;
        X();
    }

    private static void b(OutputStream outputStream, String str, String str2) {
        String str3;
        String str4;
        try {
            outputStream.write("*** *** *** *** *** *** *** *** *** *** *** *** *** *** *** ***\n".getBytes("UTF-8"));
        } catch (Throwable th) {
            a(th, outputStream);
        }
        try {
            Locale locale = Locale.US;
            outputStream.write(String.format(locale, "Basic Information: 'pid: %d/tid: %d/time: %s'\n", Integer.valueOf(Process.myPid()), Integer.valueOf(Process.myTid()), n()).getBytes("UTF-8"));
            String e = e();
            if (com.uc.crashsdk.a.g.a(l)) {
                T();
            }
            outputStream.write(String.format(locale, "Cpu Information: 'abi: %s/processor: %s/hardware: %s'\n", e, l, f()).getBytes("UTF-8"));
        } catch (Throwable th2) {
            a(th2, outputStream);
        }
        try {
            Locale locale2 = Locale.US;
            outputStream.write(String.format(locale2, "Mobile Information: 'model: %s/version: %s/sdk: %d'\n", Build.MODEL, Build.VERSION.RELEASE, Integer.valueOf(Build.VERSION.SDK_INT)).getBytes("UTF-8"));
            outputStream.write(("Build fingerprint: '" + Build.FINGERPRINT + "'\n").getBytes("UTF-8"));
            outputStream.write(String.format(locale2, "Runtime Information: 'start: %s/maxheap: %s/primaryabi: %s/ground: %s'\n", a(new Date(b)), Long.valueOf(Runtime.getRuntime().maxMemory()), com.uc.crashsdk.a.g.d(), com.uc.crashsdk.b.B() ? "fg" : OapsKey.KEY_BG).getBytes("UTF-8"));
        } catch (Throwable th3) {
            a(th3, outputStream);
        }
        try {
            Locale locale3 = Locale.US;
            outputStream.write(String.format(locale3, "Application Information: 'version: %s/subversion: %s/buildseq: %s/versioncode: %d'\n", g.T(), g.U(), g.V(), Integer.valueOf(com.uc.crashsdk.a.c())).getBytes("UTF-8"));
            String str5 = "0";
            if (com.uc.crashsdk.b.d) {
                String nativeGet = JNIBridge.nativeGet(1, 0L, null);
                str4 = JNIBridge.nativeGet(2, 0L, null);
                str5 = nativeGet;
            } else {
                str4 = "";
            }
            outputStream.write(String.format(locale3, "CrashSDK Information: 'version: %s/nativeseq: %s/javaseq: %s/arch: %s/target: %s'\n", "3.3.2.2", str5, "211215141717", str4, "release").getBytes("UTF-8"));
            if (str == null) {
                str = "";
            }
            outputStream.write(("Report Name: " + str.substring(str.lastIndexOf(47) + 1) + "\n").getBytes("UTF-8"));
        } catch (Throwable th4) {
            a(th4, outputStream);
        }
        try {
            if (ag) {
                str3 = s(MyKey.UUID);
            } else {
                str3 = B;
            }
            outputStream.write(String.format("UUID: %s\n", str3).getBytes("UTF-8"));
            outputStream.write(("Log Type: " + str2 + "\n").getBytes("UTF-8"));
        } catch (Throwable th5) {
            a(th5, outputStream);
        }
        try {
            String E2 = com.uc.crashsdk.b.E();
            if (com.uc.crashsdk.a.g.a(E2)) {
                E2 = "(none)";
            }
            outputStream.write(("Activity: " + E2 + "\n").getBytes("UTF-8"));
        } catch (Throwable th6) {
            a(th6, outputStream);
        }
        a(outputStream);
        try {
            com.uc.crashsdk.a.a(outputStream, "UTF-8");
            if (ag) {
                h = false;
                outputStream.write(s("HEADER").getBytes("UTF-8"));
                h = true;
            }
        } catch (Throwable th7) {
            a(th7, outputStream);
        }
        a(outputStream);
    }

    public static String n() {
        return a(new Date());
    }

    public static boolean d(String str) {
        if (ag) {
            return true;
        }
        try {
            return p(str);
        } catch (Throwable th) {
            com.uc.crashsdk.a.g.a(th);
            return true;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void a(boolean z2) {
        File[] listFiles;
        try {
            if (com.uc.crashsdk.b.y() && (listFiles = new File(g.X()).listFiles()) != null) {
                int l2 = g.l();
                int m2 = g.m();
                if (listFiles.length < Math.min(l2, m2)) {
                    return;
                }
                Object[] objArr = 0;
                int i2 = 0;
                int i3 = 0;
                for (File file : listFiles) {
                    if (b(file)) {
                        i2++;
                    } else {
                        i3++;
                    }
                }
                int i4 = (!z2 || i2 < l2) ? 0 : (i2 - l2) + 1;
                int i5 = (z2 || i3 < m2) ? 0 : (i3 - m2) + 1;
                if (i4 == 0 && i5 == 0) {
                    return;
                }
                Arrays.sort(listFiles, new b(objArr == true ? 1 : 0));
                int i6 = i4;
                int i7 = i5;
                for (File file2 : listFiles) {
                    boolean b2 = b(file2);
                    if (b2 && i6 > 0) {
                        com.uc.crashsdk.a.a.a("crashsdk", "Delete oldest crash log: " + file2.getPath());
                        file2.delete();
                        i6 += -1;
                    } else if (!b2 && i7 > 0) {
                        com.uc.crashsdk.a.a.a("crashsdk", "Delete oldest custom log: " + file2.getPath());
                        file2.delete();
                        i7 += -1;
                    }
                    if (i6 == 0 && i7 == 0) {
                        break;
                    }
                }
                f.a(16, i4 + i5);
                if (i4 > 0) {
                    f.a(22, i4);
                }
                if (i5 > 0) {
                    f.a(23, i5);
                }
            }
        } catch (Throwable th) {
            com.uc.crashsdk.a.g.a(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean d(Context context) {
        List<ActivityManager.ProcessErrorStateInfo> processesInErrorState;
        ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
        if (activityManager == null || (processesInErrorState = activityManager.getProcessesInErrorState()) == null) {
            return false;
        }
        int myPid = Process.myPid();
        Iterator<ActivityManager.ProcessErrorStateInfo> it = processesInErrorState.iterator();
        while (true) {
            if (it.hasNext()) {
                ActivityManager.ProcessErrorStateInfo next = it.next();
                if (next.pid == myPid) {
                    O = true;
                    if (O()) {
                        com.uc.crashsdk.a.a.d("crashsdk", "ANR occurred in process: " + next.processName);
                    }
                    if (com.uc.crashsdk.b.d) {
                        JNIBridge.set(130, next.longMsg);
                    }
                }
            } else if (com.uc.crashsdk.b.d) {
                W();
            }
        }
        return true;
    }

    public static void o() {
        b = System.currentTimeMillis();
    }

    private static void e(OutputStream outputStream) {
        BufferedReader bufferedReader;
        int indexOf;
        if (com.uc.crashsdk.b.d) {
            try {
                outputStream.write("solib build id:\n".getBytes("UTF-8"));
            } catch (Throwable th) {
                a(th, outputStream);
            }
            FileReader fileReader = null;
            try {
                ArrayList arrayList = new ArrayList();
                FileReader fileReader2 = new FileReader(new File("/proc/self/maps"));
                try {
                    bufferedReader = new BufferedReader(fileReader2, 512);
                    while (true) {
                        try {
                            String readLine = bufferedReader.readLine();
                            if (readLine == null) {
                                break;
                            }
                            if (readLine.endsWith(".so") && (indexOf = readLine.indexOf(47)) != -1) {
                                String substring = readLine.substring(indexOf);
                                if (!substring.contains("/data/") && !substring.contains(com.uc.crashsdk.a.f11158a)) {
                                }
                                if (!arrayList.contains(substring)) {
                                    arrayList.add(substring);
                                    if (ag) {
                                        try {
                                            outputStream.write((String.format("$^%s`%s^$", "SOBUILDID", substring) + "\n").getBytes("UTF-8"));
                                        } catch (Throwable th2) {
                                            a(th2, outputStream);
                                        }
                                    } else {
                                        outputStream.write(String.format(Locale.US, "%s: %s\n", substring, JNIBridge.nativeGet(3, 0L, substring)).getBytes("UTF-8"));
                                    }
                                }
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            fileReader = fileReader2;
                            try {
                                a(th, outputStream);
                                com.uc.crashsdk.a.g.a(fileReader);
                                com.uc.crashsdk.a.g.a(bufferedReader);
                                a(outputStream);
                            } catch (Throwable th4) {
                                com.uc.crashsdk.a.g.a(fileReader);
                                com.uc.crashsdk.a.g.a(bufferedReader);
                                throw th4;
                            }
                        }
                    }
                    com.uc.crashsdk.a.g.a(fileReader2);
                } catch (Throwable th5) {
                    th = th5;
                    bufferedReader = null;
                }
            } catch (Throwable th6) {
                th = th6;
                bufferedReader = null;
            }
            com.uc.crashsdk.a.g.a(bufferedReader);
            a(outputStream);
        }
    }

    public static void c(String str) {
        synchronized (z) {
            com.uc.crashsdk.a.b.a(com.uc.crashsdk.b.l(), str + "\n");
        }
    }

    public static int f(boolean z2) {
        int b2;
        if (z2) {
            b2 = f.a(com.uc.crashsdk.b.c()) ? 1 : 0;
        } else {
            b2 = f.b();
        }
        int b3 = f.b(z2);
        return b3 > b2 ? b3 : b2;
    }

    public static void c(boolean z2) {
        if (R) {
            if (z2 && g.M()) {
                return;
            }
        } else if (!z2 || !g.M()) {
            return;
        }
        com.uc.crashsdk.a.e eVar = S;
        if (com.uc.crashsdk.a.f.b(eVar)) {
            com.uc.crashsdk.a.f.a(eVar);
        }
        com.uc.crashsdk.a.f.a(0, eVar, 3000L);
    }

    public static void d(boolean z2) {
        f.d(false);
        if (z2) {
            f.a(com.uc.crashsdk.b.c(), false);
            h.i();
        } else {
            f.a();
            h.i();
        }
    }

    public static StringBuilder f(String str) {
        return a(Thread.currentThread().getStackTrace(), str);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0044, code lost:
    
        if (r4.contains(r8) == false) goto L16;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String a(java.lang.String r7, java.lang.String r8) {
        /*
            java.lang.String r0 = "ps"
            java.lang.String r1 = "-ef"
            java.lang.String[] r0 = new java.lang.String[]{r0, r1}     // Catch: java.lang.Throwable -> L3c
            java.lang.Runtime r1 = java.lang.Runtime.getRuntime()     // Catch: java.lang.Throwable -> L3c
            java.lang.Process r0 = r1.exec(r0)     // Catch: java.lang.Throwable -> L3c
            java.io.BufferedReader r1 = new java.io.BufferedReader     // Catch: java.lang.Throwable -> L3c
            java.io.InputStreamReader r2 = new java.io.InputStreamReader     // Catch: java.lang.Throwable -> L3c
            java.io.InputStream r0 = r0.getInputStream()     // Catch: java.lang.Throwable -> L3c
            r2.<init>(r0)     // Catch: java.lang.Throwable -> L3c
            r1.<init>(r2)     // Catch: java.lang.Throwable -> L3c
            boolean r0 = com.uc.crashsdk.a.g.b(r7)     // Catch: java.lang.Throwable -> L3c
            boolean r2 = com.uc.crashsdk.a.g.b(r8)     // Catch: java.lang.Throwable -> L3c
            java.io.ByteArrayOutputStream r3 = new java.io.ByteArrayOutputStream     // Catch: java.lang.Throwable -> L3c
            r3.<init>()     // Catch: java.lang.Throwable -> L3c
        L2b:
            java.lang.String r4 = r1.readLine()     // Catch: java.lang.Throwable -> L3c
            java.lang.String r5 = "UTF-8"
            if (r4 == 0) goto L69
            if (r0 == 0) goto L3e
            boolean r6 = r4.contains(r7)     // Catch: java.lang.Throwable -> L3c
            if (r6 != 0) goto L58
            goto L3e
        L3c:
            r7 = move-exception
            goto L6e
        L3e:
            if (r2 == 0) goto L47
            boolean r6 = r4.contains(r8)     // Catch: java.lang.Throwable -> L3c
            if (r6 == 0) goto L47
            goto L58
        L47:
            r6 = 47
            int r6 = r4.indexOf(r6)     // Catch: java.lang.Throwable -> L3c
            if (r6 >= 0) goto L2b
            r6 = 46
            int r6 = r4.indexOf(r6)     // Catch: java.lang.Throwable -> L3c
            if (r6 > 0) goto L58
            goto L2b
        L58:
            byte[] r4 = r4.getBytes(r5)     // Catch: java.lang.Throwable -> L3c
            r3.write(r4)     // Catch: java.lang.Throwable -> L3c
            java.lang.String r4 = "\n"
            byte[] r4 = r4.getBytes(r5)     // Catch: java.lang.Throwable -> L3c
            r3.write(r4)     // Catch: java.lang.Throwable -> L3c
            goto L2b
        L69:
            java.lang.String r7 = r3.toString(r5)     // Catch: java.lang.Throwable -> L3c
            return r7
        L6e:
            com.uc.crashsdk.a.g.a(r7)
            java.lang.String r7 = "exception exists."
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.uc.crashsdk.e.a(java.lang.String, java.lang.String):java.lang.String");
    }

    private static BufferedReader a(InputStreamReader inputStreamReader) {
        BufferedReader bufferedReader = null;
        int i2 = 8192;
        while (bufferedReader == null && i2 > 0) {
            try {
                bufferedReader = new BufferedReader(inputStreamReader, i2);
            } catch (Throwable unused) {
                i2 /= 2;
                if (i2 < 512) {
                    break;
                }
            }
        }
        return bufferedReader;
    }

    public static boolean e(String str) {
        try {
            if (!com.uc.crashsdk.a.g.b(str) || !str.startsWith("lib") || !str.endsWith(".so")) {
                return false;
            }
            System.loadLibrary(str.substring(3, str.length() - 3));
            return true;
        } catch (Throwable th) {
            com.uc.crashsdk.a.g.a(th);
            return false;
        }
    }

    private static void a(OutputStream outputStream) {
        try {
            outputStream.write("--- --- --- --- --- --- --- --- --- --- --- --- --- --- --- ---\n".getBytes("UTF-8"));
        } catch (Throwable th) {
            a(th, outputStream);
        }
    }

    private static String a(File file) {
        String str;
        try {
            str = file.getCanonicalPath();
        } catch (Throwable unused) {
            str = null;
        }
        return com.uc.crashsdk.a.g.a(str) ? file.getPath() : str;
    }

    public static int e(boolean z2) {
        return f.a(z2);
    }

    private static long a(StatFs statFs, String str, String str2) {
        try {
            Method declaredMethod = StatFs.class.getDeclaredMethod(str, null);
            declaredMethod.setAccessible(true);
            Object invoke = declaredMethod.invoke(statFs, null);
            if (invoke != null && (invoke instanceof Long)) {
                return ((Long) invoke).longValue();
            }
        } catch (Throwable unused) {
        }
        try {
            Method declaredMethod2 = StatFs.class.getDeclaredMethod(str2, null);
            declaredMethod2.setAccessible(true);
            Object invoke2 = declaredMethod2.invoke(statFs, null);
            if (invoke2 == null || !(invoke2 instanceof Integer)) {
                return 0L;
            }
            return ((Integer) invoke2).intValue();
        } catch (Throwable th) {
            com.uc.crashsdk.a.g.a(th);
            return 0L;
        }
    }

    private static void b(OutputStream outputStream) {
        BufferedReader bufferedReader = null;
        try {
            outputStream.write("logcat:\n".getBytes("UTF-8"));
        } finally {
        }
        try {
            if (g.n() <= 0) {
                try {
                    outputStream.write("[DEBUG] custom java logcat lines count is 0!\n".getBytes("UTF-8"));
                } catch (Throwable th) {
                    a(th, outputStream);
                }
                a(outputStream);
                return;
            }
            int n2 = g.n();
            bufferedReader = a(new InputStreamReader(Runtime.getRuntime().exec(new String[]{"logcat", "-d", "-b", "events", "-b", "main", "-v", "threadtime", "-t", String.valueOf(n2)}).getInputStream()));
            if (bufferedReader == null) {
                try {
                    outputStream.write("[DEBUG] alloc buffer failed!\n".getBytes("UTF-8"));
                } catch (Throwable th2) {
                    a(th2, outputStream);
                }
                a(outputStream);
                return;
            }
            int i2 = 0;
            h = false;
            int i3 = 0;
            while (true) {
                String readLine = bufferedReader.readLine();
                if (readLine != null) {
                    i2++;
                    if (i3 < n2 && !readLine.contains(" I auditd ") && !readLine.contains(" I liblog ")) {
                        outputStream.write(readLine.getBytes("UTF-8"));
                        outputStream.write("\n".getBytes("UTF-8"));
                        i3++;
                    }
                } else {
                    try {
                        break;
                    } catch (Throwable th3) {
                        a(th3, outputStream);
                    }
                }
            }
            outputStream.write(String.format(Locale.US, "[DEBUG] Read %d lines, wrote %d lines.\n", Integer.valueOf(i2), Integer.valueOf(i3)).getBytes("UTF-8"));
            h = true;
            a(outputStream);
            return;
            a(outputStream);
            return;
        } finally {
        }
    }

    private static void a(a aVar) {
        try {
            aVar.a(String.format(Locale.US, "log end: %s\n", n()));
        } catch (Throwable th) {
            a(th, aVar);
        }
    }

    public static int a(OutputStream outputStream, String str, int i2) {
        int i3 = 0;
        if (str == null) {
            a(outputStream);
            return 0;
        }
        try {
            String a2 = com.uc.crashsdk.a.b.a(str);
            if (a2 == null) {
                a2 = "file: '" + str + "' not found or decode failed!";
            }
            int length = a2.length();
            if (length <= i2 + 32) {
                i2 = length;
            }
            if (i2 > 0) {
                try {
                    outputStream.write(a2.getBytes("UTF-8"), 0, i2);
                    outputStream.write("\n".getBytes("UTF-8"));
                } catch (Throwable th) {
                    th = th;
                    i3 = i2;
                    a(th, outputStream);
                    i2 = i3;
                    a(outputStream);
                    return i2;
                }
            }
            if (i2 < a2.length()) {
                outputStream.write(String.format(Locale.US, "(truncated %d bytes)\n", Integer.valueOf(a2.length() - i2)).getBytes("UTF-8"));
            }
        } catch (Throwable th2) {
            th = th2;
        }
        a(outputStream);
        return i2;
    }

    public static String a(int i2) {
        try {
            String a2 = com.uc.crashsdk.a.g.a(new File(String.format(Locale.US, "/proc/%d/cmdline", Integer.valueOf(i2))), 128, false);
            if (com.uc.crashsdk.a.g.b(a2)) {
                return l(a2);
            }
            return "unknown";
        } catch (Throwable th) {
            com.uc.crashsdk.a.g.a(th);
            return "unknown";
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(38:0|1|(8:2|3|4|(2:320|321)|6|(2:8|9)(1:319)|10|11)|(48:13|14|(1:16)|18|(2:20|21)|(2:26|27)|28|29|30|31|(1:33)|35|(1:39)|41|42|44|45|46|(2:47|48)|49|50|(2:284|285)|52|53|54|55|56|58|59|60|61|62|63|(4:65|66|67|68)|72|73|74|75|76|78|79|80|81|(1:83)(2:256|(1:258))|84|85|86|87)|(4:89|90|91|92)(3:212|213|(5:220|221|222|223|(40:225|227|228|229|230|231|232|233|234|94|95|96|97|(3:99|100|101)(7:172|173|(1:175)|176|(1:178)|179|(4:181|(1:183)(1:187)|184|185))|102|103|104|105|106|(5:108|109|110|111|112)|116|117|118|119|120|121|(5:123|124|125|126|127)|131|132|133|(1:135)|136|137|138|(1:140)|141|142|(1:144)(1:149)|145|146)))|93|94|95|96|97|(0)(0)|102|103|104|105|106|(0)|116|117|118|119|120|121|(0)|131|132|133|(0)|136|137|138|(0)|141|142|(0)(0)|145|146|(1:(0))) */
    /* JADX WARN: Can't wrap try/catch for region: R(45:0|1|2|3|4|(2:320|321)|6|(2:8|9)(1:319)|10|11|(48:13|14|(1:16)|18|(2:20|21)|(2:26|27)|28|29|30|31|(1:33)|35|(1:39)|41|42|44|45|46|(2:47|48)|49|50|(2:284|285)|52|53|54|55|56|58|59|60|61|62|63|(4:65|66|67|68)|72|73|74|75|76|78|79|80|81|(1:83)(2:256|(1:258))|84|85|86|87)|(4:89|90|91|92)(3:212|213|(5:220|221|222|223|(40:225|227|228|229|230|231|232|233|234|94|95|96|97|(3:99|100|101)(7:172|173|(1:175)|176|(1:178)|179|(4:181|(1:183)(1:187)|184|185))|102|103|104|105|106|(5:108|109|110|111|112)|116|117|118|119|120|121|(5:123|124|125|126|127)|131|132|133|(1:135)|136|137|138|(1:140)|141|142|(1:144)(1:149)|145|146)))|93|94|95|96|97|(0)(0)|102|103|104|105|106|(0)|116|117|118|119|120|121|(0)|131|132|133|(0)|136|137|138|(0)|141|142|(0)(0)|145|146|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:150:0x04a5, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:152:0x04af, code lost:
    
        com.uc.crashsdk.a.g.a(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:154:0x0467, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:156:0x0469, code lost:
    
        com.uc.crashsdk.a.g.a(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:158:0x043b, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:160:0x043d, code lost:
    
        a(r0, r15);
     */
    /* JADX WARN: Code restructure failed: missing block: B:162:0x0431, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:164:0x0433, code lost:
    
        com.uc.crashsdk.a.g.a(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:166:0x040a, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:168:0x040c, code lost:
    
        a(r0, r15);
     */
    /* JADX WARN: Code restructure failed: missing block: B:191:0x033f, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:192:0x0340, code lost:
    
        a(r0, r15);
     */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0413 A[Catch: all -> 0x0362, TRY_LEAVE, TryCatch #1 {all -> 0x0362, blocks: (B:94:0x0332, B:97:0x0343, B:102:0x03fc, B:106:0x040f, B:108:0x0413, B:112:0x042a, B:115:0x0426, B:121:0x0440, B:123:0x0444, B:127:0x045b, B:130:0x0457, B:131:0x045d, B:156:0x0469, B:160:0x043d, B:164:0x0433, B:168:0x040c, B:171:0x035d, B:192:0x0340, B:242:0x032f, B:110:0x0416, B:133:0x0463, B:117:0x042c, B:120:0x0437, B:96:0x0335, B:105:0x0406, B:125:0x0447), top: B:241:0x032f, inners: #4, #5, #12, #18, #21, #28, #32 }] */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0444 A[Catch: all -> 0x0362, TRY_LEAVE, TryCatch #1 {all -> 0x0362, blocks: (B:94:0x0332, B:97:0x0343, B:102:0x03fc, B:106:0x040f, B:108:0x0413, B:112:0x042a, B:115:0x0426, B:121:0x0440, B:123:0x0444, B:127:0x045b, B:130:0x0457, B:131:0x045d, B:156:0x0469, B:160:0x043d, B:164:0x0433, B:168:0x040c, B:171:0x035d, B:192:0x0340, B:242:0x032f, B:110:0x0416, B:133:0x0463, B:117:0x042c, B:120:0x0437, B:96:0x0335, B:105:0x0406, B:125:0x0447), top: B:241:0x032f, inners: #4, #5, #12, #18, #21, #28, #32 }] */
    /* JADX WARN: Removed duplicated region for block: B:135:0x046e  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0495  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x049c A[Catch: all -> 0x04a5, TryCatch #3 {all -> 0x04a5, blocks: (B:142:0x0498, B:144:0x049c, B:145:0x04a9), top: B:141:0x0498 }] */
    /* JADX WARN: Removed duplicated region for block: B:149:0x04a7  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0365 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:199:0x048a  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0347  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static java.lang.String a(java.lang.Throwable r23, java.lang.String r24, long r25, boolean r27) {
        /*
            Method dump skipped, instructions count: 1221
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.uc.crashsdk.e.a(java.lang.Throwable, java.lang.String, long, boolean):java.lang.String");
    }

    private static void b(a aVar) {
        h = false;
        try {
            aVar.write((s("LOG_END") + "\n").getBytes("UTF-8"));
        } catch (Throwable th) {
            com.uc.crashsdk.a.g.a(th);
        }
        h = true;
    }

    public static int b(OutputStream outputStream, String str, int i2) {
        int i3;
        DataInputStream dataInputStream = null;
        int i4 = 0;
        try {
            File file = new File(str);
            if (file.exists()) {
                byte[] R2 = R();
                if (R2 == null) {
                    outputStream.write("(alloc buffer failed!)\n".getBytes("UTF-8"));
                    return 0;
                }
                DataInputStream dataInputStream2 = new DataInputStream(new FileInputStream(file));
                int i5 = 0;
                int i6 = 0;
                boolean z2 = false;
                while (true) {
                    try {
                        int read = dataInputStream2.read(R2);
                        if (read == -1) {
                            break;
                        }
                        i5 += read;
                        int i7 = i2 - i6;
                        if (read <= i7 + 32) {
                            i7 = read;
                        }
                        if (i7 > 0 && !z2) {
                            outputStream.write(R2, 0, i7);
                            i6 += i7;
                        }
                        if (!z2) {
                            z2 = i7 < read || i6 >= i2;
                        }
                    } catch (Throwable th) {
                        th = th;
                        i4 = i6;
                        dataInputStream = dataInputStream2;
                        try {
                            a(th, outputStream);
                            a(outputStream);
                            return i4;
                        } finally {
                            com.uc.crashsdk.a.g.a(dataInputStream);
                        }
                    }
                }
                i3 = i5;
                i4 = i6;
                dataInputStream = dataInputStream2;
            } else {
                outputStream.write(("file: '" + str + "' not exists!\n").getBytes("UTF-8"));
                i3 = 0;
            }
            if (i4 > 0) {
                outputStream.write("\n".getBytes("UTF-8"));
            }
            if (i4 < i3) {
                outputStream.write(String.format(Locale.US, "(truncated %d bytes)\n", Integer.valueOf(i3 - i4)).getBytes("UTF-8"));
            }
        } catch (Throwable th2) {
            th = th2;
        }
        a(outputStream);
        return i4;
    }

    public static void b(boolean z2) {
        try {
            boolean z3 = g.r() && com.uc.crashsdk.b.F() && !d;
            if (!z3) {
                z3 = g.s();
            }
            if (z3) {
                if (z2) {
                    String k2 = k();
                    if (com.uc.crashsdk.a.g.a(k2)) {
                        return;
                    }
                    j();
                    a(k2, false, false);
                    return;
                }
                a(true, false);
            }
        } catch (Throwable th) {
            com.uc.crashsdk.a.g.a(th);
        }
    }

    private static boolean b(File file) {
        int indexOf;
        String name = file.getName();
        int lastIndexOf = name.lastIndexOf(95);
        if (lastIndexOf <= 0 || (indexOf = name.indexOf(46, lastIndexOf)) <= 0) {
            return false;
        }
        String substring = name.substring(lastIndexOf + 1, indexOf);
        return LogType.JAVA_TYPE.equals(substring) || "ucebujava".equals(substring) || LogType.NATIVE_TYPE.equals(substring) || "ucebujni".equals(substring) || LogType.UNEXP_TYPE.equals(substring) || LogType.ANR_TYPE.equals(substring);
    }

    private static String b(String str, boolean z2, boolean z3) {
        if (z2) {
            try {
                str = m(str);
            } catch (Throwable th) {
                com.uc.crashsdk.a.g.a(th);
            }
        }
        if (!z3) {
            return str;
        }
        try {
            return a(str);
        } catch (Throwable th2) {
            com.uc.crashsdk.a.g.a(th2);
            return str;
        }
    }

    public static void b(String str, String str2, boolean z2) {
        h.a(str, str2, false, z2);
    }

    public static void b(String str) {
        synchronized (y) {
            x = str;
            com.uc.crashsdk.a.b.a(com.uc.crashsdk.b.i(), str + "\n");
        }
    }

    private static void b(String str, String str2) {
        try {
            com.uc.crashsdk.d.a(str, h(), str2);
        } catch (Throwable th) {
            com.uc.crashsdk.a.g.a(th);
        }
    }

    public static void b(Context context) {
        if (g.M()) {
            try {
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("android.intent.action.BATTERY_CHANGED");
                intentFilter.addAction("android.intent.action.BATTERY_LOW");
                intentFilter.addAction("android.intent.action.BATTERY_OKAY");
                context.registerReceiver(Q, intentFilter, null, com.uc.crashsdk.a.f.a(1));
                R = true;
            } catch (Throwable th) {
                com.uc.crashsdk.a.g.a(th);
            }
        }
    }

    public static void b(int i2) {
        com.uc.crashsdk.a.f.a(0, new com.uc.crashsdk.a.e(410), i2 * 1000);
    }

    public static String a(String str) {
        int lastIndexOf;
        int indexOf;
        int i2;
        int indexOf2;
        File file;
        byte[] e;
        byte[] bArr;
        if (!g.x() || (lastIndexOf = str.lastIndexOf(47)) <= 0 || (indexOf = str.indexOf(95, lastIndexOf)) <= lastIndexOf || (indexOf2 = str.indexOf(95, (i2 = indexOf + 1))) <= indexOf) {
            return str;
        }
        String d2 = com.uc.crashsdk.a.g.d("CrashSDK" + str.substring(lastIndexOf + 1, indexOf) + str.substring(i2, indexOf2));
        if (d2 == null || (e = com.uc.crashsdk.a.g.e((file = new File(str)))) == null || e.length <= 0) {
            return str;
        }
        try {
            bArr = com.uc.crashsdk.a.c.b(e, d2.substring(0, 16).getBytes());
        } catch (Throwable th) {
            com.uc.crashsdk.a.g.a(th);
            bArr = null;
        }
        if (bArr == null) {
            return str;
        }
        String str2 = str + ".ec";
        File file2 = new File(str2 + ".tmp");
        if (!com.uc.crashsdk.a.g.a(file2, bArr)) {
            return str;
        }
        if (!file2.renameTo(new File(str2))) {
            file2.delete();
            return str;
        }
        file.delete();
        return str2;
    }

    public static void a(Throwable th, OutputStream outputStream) {
        if (outputStream != null) {
            try {
                outputStream.write("[DEBUG] CrashHandler occurred new exception:\n".getBytes("UTF-8"));
                th.printStackTrace(new PrintStream(outputStream));
                outputStream.write("\n\n".getBytes("UTF-8"));
            } catch (Throwable th2) {
                com.uc.crashsdk.a.g.a(th2);
            }
        }
        com.uc.crashsdk.a.g.a(th);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(18:(5:38|(3:186|43|(3:45|46|28))|42|43|(0))(1:187)|47|48|49|(2:51|(16:53|54|55|56|(1:58)|59|60|(5:62|(1:64)|65|(1:67)|68)|69|(1:71)(1:(1:173))|(1:73)(2:78|(8:83|(1:85)|86|(2:88|(4:90|91|92|(4:94|76|77|28)(3:95|(2:97|98)(2:99|(2:101|102)(11:103|(2:105|(8:107|(1:153)(1:111)|112|(5:114|(1:116)|117|(1:119)(1:148)|120)(3:149|(1:151)|152)|(2:122|123)|75|76|77))|154|(1:109)|153|112|(0)(0)|(0)|75|76|77))|28)))(1:167)|155|(2:157|(1:(2:162|91))(1:(2:166|91)))|92|(0)(0))(1:82))|74|75|76|77|28))|177|(0)|59|60|(0)|69|(0)(0)|(0)(0)|74|75|76|77|28) */
    /* JADX WARN: Code restructure failed: missing block: B:179:0x01af, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:180:0x01b0, code lost:
    
        r27 = r8;
     */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0340 A[Catch: all -> 0x0034, TryCatch #0 {all -> 0x0034, blocks: (B:5:0x000a, B:7:0x0010, B:9:0x001f, B:16:0x0037, B:18:0x003d, B:19:0x0050, B:21:0x0060, B:23:0x0068, B:28:0x03a6, B:29:0x0070, B:31:0x0080, B:33:0x0092, B:34:0x00b2, B:36:0x00c2, B:38:0x00d2, B:43:0x00fe, B:60:0x01bf, B:62:0x01d3, B:64:0x01d7, B:65:0x01d9, B:67:0x01de, B:68:0x01e0, B:69:0x01e5, B:73:0x0209, B:78:0x022a, B:80:0x0230, B:82:0x0239, B:83:0x023f, B:85:0x025e, B:86:0x026c, B:88:0x027e, B:90:0x028c, B:91:0x029d, B:92:0x02df, B:95:0x02e8, B:99:0x02f5, B:103:0x0305, B:105:0x0313, B:107:0x0320, B:109:0x0327, B:112:0x0334, B:114:0x0340, B:116:0x0359, B:117:0x035e, B:119:0x036d, B:120:0x037a, B:123:0x039e, B:125:0x03ba, B:127:0x03c1, B:129:0x03ca, B:131:0x03d1, B:133:0x03d8, B:135:0x03df, B:140:0x03f1, B:142:0x03f8, B:144:0x03ff, B:146:0x0406, B:147:0x03ea, B:148:0x0374, B:149:0x0392, B:151:0x0396, B:155:0x02a3, B:157:0x02a9, B:160:0x02b1, B:162:0x02b5, B:164:0x02c9, B:166:0x02cd, B:169:0x01f0, B:171:0x01fe, B:173:0x0204, B:176:0x01bc, B:183:0x00f0, B:190:0x040e), top: B:4:0x000a, outer: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:122:0x039e A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0392 A[Catch: all -> 0x0034, TryCatch #0 {all -> 0x0034, blocks: (B:5:0x000a, B:7:0x0010, B:9:0x001f, B:16:0x0037, B:18:0x003d, B:19:0x0050, B:21:0x0060, B:23:0x0068, B:28:0x03a6, B:29:0x0070, B:31:0x0080, B:33:0x0092, B:34:0x00b2, B:36:0x00c2, B:38:0x00d2, B:43:0x00fe, B:60:0x01bf, B:62:0x01d3, B:64:0x01d7, B:65:0x01d9, B:67:0x01de, B:68:0x01e0, B:69:0x01e5, B:73:0x0209, B:78:0x022a, B:80:0x0230, B:82:0x0239, B:83:0x023f, B:85:0x025e, B:86:0x026c, B:88:0x027e, B:90:0x028c, B:91:0x029d, B:92:0x02df, B:95:0x02e8, B:99:0x02f5, B:103:0x0305, B:105:0x0313, B:107:0x0320, B:109:0x0327, B:112:0x0334, B:114:0x0340, B:116:0x0359, B:117:0x035e, B:119:0x036d, B:120:0x037a, B:123:0x039e, B:125:0x03ba, B:127:0x03c1, B:129:0x03ca, B:131:0x03d1, B:133:0x03d8, B:135:0x03df, B:140:0x03f1, B:142:0x03f8, B:144:0x03ff, B:146:0x0406, B:147:0x03ea, B:148:0x0374, B:149:0x0392, B:151:0x0396, B:155:0x02a3, B:157:0x02a9, B:160:0x02b1, B:162:0x02b5, B:164:0x02c9, B:166:0x02cd, B:169:0x01f0, B:171:0x01fe, B:173:0x0204, B:176:0x01bc, B:183:0x00f0, B:190:0x040e), top: B:4:0x000a, outer: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:168:0x01ee  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01d3 A[Catch: all -> 0x0034, TryCatch #0 {all -> 0x0034, blocks: (B:5:0x000a, B:7:0x0010, B:9:0x001f, B:16:0x0037, B:18:0x003d, B:19:0x0050, B:21:0x0060, B:23:0x0068, B:28:0x03a6, B:29:0x0070, B:31:0x0080, B:33:0x0092, B:34:0x00b2, B:36:0x00c2, B:38:0x00d2, B:43:0x00fe, B:60:0x01bf, B:62:0x01d3, B:64:0x01d7, B:65:0x01d9, B:67:0x01de, B:68:0x01e0, B:69:0x01e5, B:73:0x0209, B:78:0x022a, B:80:0x0230, B:82:0x0239, B:83:0x023f, B:85:0x025e, B:86:0x026c, B:88:0x027e, B:90:0x028c, B:91:0x029d, B:92:0x02df, B:95:0x02e8, B:99:0x02f5, B:103:0x0305, B:105:0x0313, B:107:0x0320, B:109:0x0327, B:112:0x0334, B:114:0x0340, B:116:0x0359, B:117:0x035e, B:119:0x036d, B:120:0x037a, B:123:0x039e, B:125:0x03ba, B:127:0x03c1, B:129:0x03ca, B:131:0x03d1, B:133:0x03d8, B:135:0x03df, B:140:0x03f1, B:142:0x03f8, B:144:0x03ff, B:146:0x0406, B:147:0x03ea, B:148:0x0374, B:149:0x0392, B:151:0x0396, B:155:0x02a3, B:157:0x02a9, B:160:0x02b1, B:162:0x02b5, B:164:0x02c9, B:166:0x02cd, B:169:0x01f0, B:171:0x01fe, B:173:0x0204, B:176:0x01bc, B:183:0x00f0, B:190:0x040e), top: B:4:0x000a, outer: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01ec  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0209 A[Catch: all -> 0x0034, TryCatch #0 {all -> 0x0034, blocks: (B:5:0x000a, B:7:0x0010, B:9:0x001f, B:16:0x0037, B:18:0x003d, B:19:0x0050, B:21:0x0060, B:23:0x0068, B:28:0x03a6, B:29:0x0070, B:31:0x0080, B:33:0x0092, B:34:0x00b2, B:36:0x00c2, B:38:0x00d2, B:43:0x00fe, B:60:0x01bf, B:62:0x01d3, B:64:0x01d7, B:65:0x01d9, B:67:0x01de, B:68:0x01e0, B:69:0x01e5, B:73:0x0209, B:78:0x022a, B:80:0x0230, B:82:0x0239, B:83:0x023f, B:85:0x025e, B:86:0x026c, B:88:0x027e, B:90:0x028c, B:91:0x029d, B:92:0x02df, B:95:0x02e8, B:99:0x02f5, B:103:0x0305, B:105:0x0313, B:107:0x0320, B:109:0x0327, B:112:0x0334, B:114:0x0340, B:116:0x0359, B:117:0x035e, B:119:0x036d, B:120:0x037a, B:123:0x039e, B:125:0x03ba, B:127:0x03c1, B:129:0x03ca, B:131:0x03d1, B:133:0x03d8, B:135:0x03df, B:140:0x03f1, B:142:0x03f8, B:144:0x03ff, B:146:0x0406, B:147:0x03ea, B:148:0x0374, B:149:0x0392, B:151:0x0396, B:155:0x02a3, B:157:0x02a9, B:160:0x02b1, B:162:0x02b5, B:164:0x02c9, B:166:0x02cd, B:169:0x01f0, B:171:0x01fe, B:173:0x0204, B:176:0x01bc, B:183:0x00f0, B:190:0x040e), top: B:4:0x000a, outer: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x022a A[Catch: all -> 0x0034, TryCatch #0 {all -> 0x0034, blocks: (B:5:0x000a, B:7:0x0010, B:9:0x001f, B:16:0x0037, B:18:0x003d, B:19:0x0050, B:21:0x0060, B:23:0x0068, B:28:0x03a6, B:29:0x0070, B:31:0x0080, B:33:0x0092, B:34:0x00b2, B:36:0x00c2, B:38:0x00d2, B:43:0x00fe, B:60:0x01bf, B:62:0x01d3, B:64:0x01d7, B:65:0x01d9, B:67:0x01de, B:68:0x01e0, B:69:0x01e5, B:73:0x0209, B:78:0x022a, B:80:0x0230, B:82:0x0239, B:83:0x023f, B:85:0x025e, B:86:0x026c, B:88:0x027e, B:90:0x028c, B:91:0x029d, B:92:0x02df, B:95:0x02e8, B:99:0x02f5, B:103:0x0305, B:105:0x0313, B:107:0x0320, B:109:0x0327, B:112:0x0334, B:114:0x0340, B:116:0x0359, B:117:0x035e, B:119:0x036d, B:120:0x037a, B:123:0x039e, B:125:0x03ba, B:127:0x03c1, B:129:0x03ca, B:131:0x03d1, B:133:0x03d8, B:135:0x03df, B:140:0x03f1, B:142:0x03f8, B:144:0x03ff, B:146:0x0406, B:147:0x03ea, B:148:0x0374, B:149:0x0392, B:151:0x0396, B:155:0x02a3, B:157:0x02a9, B:160:0x02b1, B:162:0x02b5, B:164:0x02c9, B:166:0x02cd, B:169:0x01f0, B:171:0x01fe, B:173:0x0204, B:176:0x01bc, B:183:0x00f0, B:190:0x040e), top: B:4:0x000a, outer: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:94:0x02e3  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x02e8 A[Catch: all -> 0x0034, TryCatch #0 {all -> 0x0034, blocks: (B:5:0x000a, B:7:0x0010, B:9:0x001f, B:16:0x0037, B:18:0x003d, B:19:0x0050, B:21:0x0060, B:23:0x0068, B:28:0x03a6, B:29:0x0070, B:31:0x0080, B:33:0x0092, B:34:0x00b2, B:36:0x00c2, B:38:0x00d2, B:43:0x00fe, B:60:0x01bf, B:62:0x01d3, B:64:0x01d7, B:65:0x01d9, B:67:0x01de, B:68:0x01e0, B:69:0x01e5, B:73:0x0209, B:78:0x022a, B:80:0x0230, B:82:0x0239, B:83:0x023f, B:85:0x025e, B:86:0x026c, B:88:0x027e, B:90:0x028c, B:91:0x029d, B:92:0x02df, B:95:0x02e8, B:99:0x02f5, B:103:0x0305, B:105:0x0313, B:107:0x0320, B:109:0x0327, B:112:0x0334, B:114:0x0340, B:116:0x0359, B:117:0x035e, B:119:0x036d, B:120:0x037a, B:123:0x039e, B:125:0x03ba, B:127:0x03c1, B:129:0x03ca, B:131:0x03d1, B:133:0x03d8, B:135:0x03df, B:140:0x03f1, B:142:0x03f8, B:144:0x03ff, B:146:0x0406, B:147:0x03ea, B:148:0x0374, B:149:0x0392, B:151:0x0396, B:155:0x02a3, B:157:0x02a9, B:160:0x02b1, B:162:0x02b5, B:164:0x02c9, B:166:0x02cd, B:169:0x01f0, B:171:0x01fe, B:173:0x0204, B:176:0x01bc, B:183:0x00f0, B:190:0x040e), top: B:4:0x000a, outer: #3 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static void a(java.lang.String r30, boolean r31, boolean r32) {
        /*
            Method dump skipped, instructions count: 1078
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.uc.crashsdk.e.a(java.lang.String, boolean, boolean):void");
    }

    public static boolean a(boolean z2, boolean z3) {
        if (!d) {
            if (com.uc.crashsdk.b.d) {
                JNIBridge.set(1, true);
            }
            d = true;
        }
        try {
            String k2 = k();
            if (com.uc.crashsdk.a.g.a(k2)) {
                com.uc.crashsdk.a.a.a("crashsdk", "CrashHandler url is empty!");
                return false;
            }
            if (com.uc.crashsdk.a.f.a(z2 ? 1 : 0, new com.uc.crashsdk.a.e(406, new Object[]{k2, Boolean.valueOf(z3), Boolean.valueOf(z2)})) && z2) {
                o.close();
                if (!r6.block(3000L)) {
                    com.uc.crashsdk.a.a.a("crashsdk", "timeout to wait for uploading");
                    return false;
                }
            }
            return true;
        } catch (Throwable th) {
            com.uc.crashsdk.a.g.a(th);
            return false;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r5v7 */
    private static boolean a(String str, com.uc.crashsdk.a.e eVar) {
        boolean z2;
        FileChannel fileChannel;
        Exception e;
        synchronized (p) {
            File file = new File(str);
            if (!file.exists()) {
                try {
                    file.createNewFile();
                } catch (Exception e2) {
                    com.uc.crashsdk.a.g.a(e2);
                }
            }
            ?? r5 = 0;
            r5 = null;
            FileLock lock = null;
            z2 = false;
            try {
                try {
                    try {
                        fileChannel = new RandomAccessFile(file, "rw").getChannel();
                    } catch (Throwable th) {
                        th = th;
                        r5 = file;
                        com.uc.crashsdk.a.g.a((Closeable) r5);
                        throw th;
                    }
                } catch (Exception e3) {
                    try {
                        com.uc.crashsdk.a.g.a(e3);
                        fileChannel = null;
                    } catch (Exception e4) {
                        fileChannel = null;
                        e = e4;
                        com.uc.crashsdk.a.g.a(e);
                        com.uc.crashsdk.a.g.a(fileChannel);
                        return z2;
                    }
                }
                if (fileChannel != null) {
                    try {
                        lock = fileChannel.lock();
                    } catch (Exception e5) {
                        try {
                            com.uc.crashsdk.a.g.a(e5);
                        } catch (Exception e6) {
                            e = e6;
                            com.uc.crashsdk.a.g.a(e);
                            com.uc.crashsdk.a.g.a(fileChannel);
                            return z2;
                        }
                    }
                }
                try {
                    z2 = eVar.a();
                    com.uc.crashsdk.a.g.a(fileChannel);
                } finally {
                    if (lock != null) {
                        try {
                            lock.release();
                        } catch (Exception e7) {
                            com.uc.crashsdk.a.g.a(e7);
                        }
                    }
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }
        return z2;
    }

    private static boolean a(String str, d dVar) {
        String a2 = com.uc.crashsdk.a.g.a(new File(str), 64, false);
        if (a2 == null) {
            return false;
        }
        try {
            Matcher matcher = Pattern.compile("(\\d+)\\s+(\\d+)\\s+(\\d+)\\s+(\\d+)").matcher(a2);
            if (matcher.find()) {
                long parseLong = Long.parseLong(matcher.group(1));
                if (System.currentTimeMillis() - parseLong < 86400000) {
                    dVar.b = Long.parseLong(matcher.group(2));
                    dVar.c = Integer.parseInt(matcher.group(3));
                    dVar.d = Integer.parseInt(matcher.group(4));
                    dVar.f11172a = parseLong;
                }
            }
        } catch (Throwable th) {
            com.uc.crashsdk.a.g.a(th);
        }
        return true;
    }

    /* JADX WARN: Type inference failed for: r11v0 */
    /* JADX WARN: Type inference failed for: r11v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r11v3 */
    public static boolean a(StringBuffer stringBuffer, String str, long j2, ArrayList<String> arrayList, ArrayList<String> arrayList2, ArrayList<String> arrayList3, String str2) {
        long j3;
        boolean z2;
        boolean a2;
        if (c.get()) {
            com.uc.crashsdk.a.a.b("Processing java crash, skip generate custom log: " + str);
            return false;
        }
        boolean z3 = ag || com.uc.crashsdk.b.L();
        if (!z3 && !com.uc.crashsdk.a.d.e()) {
            com.uc.crashsdk.a.a.c("DEBUG", com.uc.crashsdk.a.d.b());
            return false;
        }
        if (!d(str)) {
            com.uc.crashsdk.a.a.d("DEBUG", "custom log sample miss: " + str);
            return false;
        }
        if (aa()) {
            com.uc.crashsdk.a.a.b("Processing native crash, skip generate custom log: " + str);
            return false;
        }
        if (stringBuffer == null || str == null) {
            return false;
        }
        String str3 = g.X() + k(str);
        ?? r11 = (j2 & 32) != 0 ? 1 : 0;
        if (z3) {
            long nativeClientCreateConnection = com.uc.crashsdk.b.d ? JNIBridge.nativeClientCreateConnection(str3, "custom", str, r11) : 0L;
            if (nativeClientCreateConnection == 0) {
                com.uc.crashsdk.a.a.d("DEBUG", "skip custom log: " + str);
                return false;
            }
            j3 = nativeClientCreateConnection;
        } else {
            if (a(h(), str, (boolean) r11)) {
                return false;
            }
            g.a();
            a(false);
            j3 = 0;
        }
        synchronized (q) {
            z2 = r11;
            a2 = a(str3, j3, stringBuffer, str, j2, arrayList, arrayList2, arrayList3, str2);
        }
        if (a2 && !z3) {
            b(h(), str, z2);
        }
        if (j3 != 0) {
            JNIBridge.nativeClientCloseConnection(j3);
        }
        if (!a2) {
            return false;
        }
        if (!z3) {
            r(str3);
        }
        if (!z3) {
            str3 = a(m(str3));
        }
        b(str3, str);
        if (!z2 || z3) {
            return true;
        }
        try {
            a(true, false);
            return true;
        } catch (Throwable th) {
            com.uc.crashsdk.a.g.a(th);
            return true;
        }
    }

    public static boolean a(String str, String str2, boolean z2) {
        if (!o(str2)) {
            return false;
        }
        h.a(str, str2, true, z2);
        com.uc.crashsdk.a.a.b(String.format(Locale.US, "Custom log '%s' has reach max count!", str2));
        return true;
    }

    private static void a(a aVar, String str, long j2) {
        String nativeDumpThreads;
        String str2 = null;
        if (com.uc.crashsdk.b.d) {
            try {
                aVar.flush();
            } catch (Throwable th) {
                com.uc.crashsdk.a.g.a(th);
            }
            nativeDumpThreads = JNIBridge.nativeDumpThreads(str, j2);
            if (ag || nativeDumpThreads == null || nativeDumpThreads.length() >= 512 || !nativeDumpThreads.startsWith("/") || nativeDumpThreads.indexOf(10) >= 0) {
                str2 = nativeDumpThreads;
            } else {
                if (!new File(nativeDumpThreads).exists()) {
                    str2 = "Can not found " + nativeDumpThreads;
                }
                String str3 = str2;
                str2 = nativeDumpThreads;
                nativeDumpThreads = str3;
            }
        } else {
            nativeDumpThreads = "Native not initialized, skip dump!";
        }
        if (nativeDumpThreads != null) {
            try {
                aVar.write(nativeDumpThreads.getBytes("UTF-8"));
                aVar.write("\n".getBytes("UTF-8"));
            } catch (Throwable th2) {
                com.uc.crashsdk.a.g.a(th2);
            }
            a((OutputStream) aVar);
        } else if (str2 != null && !ag) {
            b(aVar, str2, 1048576);
            File file = new File(str2);
            if (file.exists()) {
                file.delete();
            }
        }
        try {
            aVar.flush();
        } catch (Throwable th3) {
            com.uc.crashsdk.a.g.a(th3);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0045 A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0149 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static boolean a(java.lang.String r17, long r18, java.lang.StringBuffer r20, java.lang.String r21, long r22, java.util.ArrayList<java.lang.String> r24, java.util.ArrayList<java.lang.String> r25, java.util.ArrayList<java.lang.String> r26, java.lang.String r27) {
        /*
            Method dump skipped, instructions count: 400
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.uc.crashsdk.e.a(java.lang.String, long, java.lang.StringBuffer, java.lang.String, long, java.util.ArrayList, java.util.ArrayList, java.util.ArrayList, java.lang.String):boolean");
    }

    private static String a(Date date) {
        return String.format(Locale.US, "%d%02d%02d%02d%02d%02d", Integer.valueOf(date.getYear() + 1900), Integer.valueOf(date.getMonth() + 1), Integer.valueOf(date.getDate()), Integer.valueOf(date.getHours()), Integer.valueOf(date.getMinutes()), Integer.valueOf(date.getSeconds()));
    }

    public static void a(OutputStream outputStream, String str, String str2, int i2, boolean z2, boolean z3) {
        h = false;
        try {
            outputStream.write(String.format(Locale.US, "$^%s`%s`%d`%d,%d^$", str, str2, Integer.valueOf(i2), Integer.valueOf(z2 ? 1 : 0), Integer.valueOf(z3 ? 1 : 0)).getBytes("UTF-8"));
        } catch (Throwable th) {
            com.uc.crashsdk.a.g.a(th);
        }
        h = true;
        a(outputStream);
    }

    public static void a(OutputStream outputStream, String str, String str2) {
        h = false;
        try {
            outputStream.write(String.format(Locale.US, "$^%s`%s^$", str, str2).getBytes("UTF-8"));
        } catch (Throwable th) {
            com.uc.crashsdk.a.g.a(th);
        }
        h = true;
    }

    public static void a(Context context) {
        try {
            if (V()) {
                context.registerReceiver(new c((byte) 0), new IntentFilter("android.intent.action.ANR"), null, com.uc.crashsdk.a.f.a(3));
            }
        } catch (Throwable th) {
            com.uc.crashsdk.a.g.a(th);
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(15:(1:211)|(3:244|245|(15:248|249|250|(1:216)|217|218|220|221|(1:223)|224|(1:228)|229|(1:232)|234|(2:236|237)(1:238)))|213|(1:216)|217|218|220|221|(0)|224|(2:226|228)|229|(1:232)|234|(0)(0)) */
    /* JADX WARN: Can't wrap try/catch for region: R(15:335|(3:368|369|(15:372|373|374|(1:340)|341|342|343|344|(1:346)|347|(1:351)|352|(1:355)|357|(2:359|360)(1:361)))|337|(1:340)|341|342|343|344|(0)|347|(2:349|351)|352|(1:355)|357|(0)(0)) */
    /* JADX WARN: Can't wrap try/catch for region: R(15:384|(3:417|418|(15:421|422|423|(1:389)|390|391|392|393|(1:395)|396|(1:400)|401|(1:404)|406|(2:408|409)(1:410)))|386|(1:389)|390|391|392|393|(0)|396|(2:398|400)|401|(1:404)|406|(0)(0)) */
    /* JADX WARN: Can't wrap try/catch for region: R(15:79|(3:112|113|(15:116|117|118|(1:84)|85|86|87|88|(1:90)|91|(1:95)|96|(1:99)|101|(2:103|104)(1:105)))|81|(1:84)|85|86|87|88|(0)|91|(2:93|95)|96|(1:99)|101|(0)(0)) */
    /* JADX WARN: Can't wrap try/catch for region: R(16:156|(1:160)|(3:193|194|(15:197|198|199|(1:165)|166|167|169|170|(1:172)|173|(1:177)|178|(1:181)|183|(2:185|186)(1:187)))|162|(1:165)|166|167|169|170|(0)|173|(2:175|177)|178|(1:181)|183|(0)(0)) */
    /* JADX WARN: Can't wrap try/catch for region: R(18:11|(6:14|15|16|17|(2:19|20)(1:69)|12)|74|21|(3:55|56|(15:59|60|61|(1:26)|27|28|29|30|(1:32)|33|(1:37)|38|(1:41)|43|(2:45|46)(1:48)))|23|(1:26)|27|28|29|30|(0)|33|(2:35|37)|38|(1:41)|43|(0)(0)) */
    /* JADX WARN: Can't wrap try/catch for region: R(18:501|502|503|(2:505|(1:507))|(3:540|541|(15:544|545|546|(1:512)|513|514|515|516|(1:518)|519|(1:523)|524|(1:527)|529|(2:531|532)(1:533)))|509|(1:512)|513|514|515|516|(0)|519|(2:521|523)|524|(1:527)|529|(0)(0)) */
    /* JADX WARN: Can't wrap try/catch for region: R(28:0|1|(1:572)(1:5)|(3:6|7|(2:75|(36:126|(1:128)|129|(1:131)|132|133|134|135|136|137|138|(25:140|(1:142)|143|144|145|146|(8:326|327|328|329|(1:331)(1:435)|332|333|(15:335|(3:368|369|(15:372|373|374|(1:340)|341|342|343|344|(1:346)|347|(1:351)|352|(1:355)|357|(2:359|360)(1:361)))|337|(1:340)|341|342|343|344|(0)|347|(2:349|351)|352|(1:355)|357|(0)(0))(2:382|(15:384|(3:417|418|(15:421|422|423|(1:389)|390|391|392|393|(1:395)|396|(1:400)|401|(1:404)|406|(2:408|409)(1:410)))|386|(1:389)|390|391|392|393|(0)|396|(2:398|400)|401|(1:404)|406|(0)(0))(1:431)))(6:(1:149)|150|(1:152)(1:325)|153|154|(16:156|(1:160)|(3:193|194|(15:197|198|199|(1:165)|166|167|169|170|(1:172)|173|(1:177)|178|(1:181)|183|(2:185|186)(1:187)))|162|(1:165)|166|167|169|170|(0)|173|(2:175|177)|178|(1:181)|183|(0)(0))(1:(15:(1:211)|(3:244|245|(15:248|249|250|(1:216)|217|218|220|221|(1:223)|224|(1:228)|229|(1:232)|234|(2:236|237)(1:238)))|213|(1:216)|217|218|220|221|(0)|224|(2:226|228)|229|(1:232)|234|(0)(0))))|258|(6:263|(1:265)|266|267|268|269)|274|(1:278)|(3:311|312|(15:315|316|317|(1:283)|284|285|287|288|(1:290)|291|(1:295)|296|(1:299)|301|(2:303|304)(1:305)))|280|(1:283)|284|285|287|288|(0)|291|(2:293|295)|296|(1:299)|301|(0)(0))|556|143|144|145|146|(0)(0)|258|(7:261|263|(0)|266|267|268|269)|274|(2:276|278)|(0)|280|(0)|284|285|287|288|(0)|291|(0)|296|(0)|301|(0)(0))(15:79|(3:112|113|(15:116|117|118|(1:84)|85|86|87|88|(1:90)|91|(1:95)|96|(1:99)|101|(2:103|104)(1:105)))|81|(1:84)|85|86|87|88|(0)|91|(2:93|95)|96|(1:99)|101|(0)(0)))(18:11|(6:14|15|16|17|(2:19|20)(1:69)|12)|74|21|(3:55|56|(15:59|60|61|(1:26)|27|28|29|30|(1:32)|33|(1:37)|38|(1:41)|43|(2:45|46)(1:48)))|23|(1:26)|27|28|29|30|(0)|33|(2:35|37)|38|(1:41)|43|(0)(0)))|568|569|443|444|445|(1:447)|449|450|(1:454)|(3:487|488|(15:491|492|493|(1:459)|460|461|462|463|(1:465)|466|(1:470)|471|(1:474)|476|(2:478|479)(1:480)))|456|(1:459)|460|461|462|463|(0)|466|(2:468|470)|471|(1:474)|476|(0)(0)|(1:(1:439))) */
    /* JADX WARN: Can't wrap try/catch for region: R(30:0|1|(1:572)(1:5)|6|7|(2:75|(36:126|(1:128)|129|(1:131)|132|133|134|135|136|137|138|(25:140|(1:142)|143|144|145|146|(8:326|327|328|329|(1:331)(1:435)|332|333|(15:335|(3:368|369|(15:372|373|374|(1:340)|341|342|343|344|(1:346)|347|(1:351)|352|(1:355)|357|(2:359|360)(1:361)))|337|(1:340)|341|342|343|344|(0)|347|(2:349|351)|352|(1:355)|357|(0)(0))(2:382|(15:384|(3:417|418|(15:421|422|423|(1:389)|390|391|392|393|(1:395)|396|(1:400)|401|(1:404)|406|(2:408|409)(1:410)))|386|(1:389)|390|391|392|393|(0)|396|(2:398|400)|401|(1:404)|406|(0)(0))(1:431)))(6:(1:149)|150|(1:152)(1:325)|153|154|(16:156|(1:160)|(3:193|194|(15:197|198|199|(1:165)|166|167|169|170|(1:172)|173|(1:177)|178|(1:181)|183|(2:185|186)(1:187)))|162|(1:165)|166|167|169|170|(0)|173|(2:175|177)|178|(1:181)|183|(0)(0))(1:(15:(1:211)|(3:244|245|(15:248|249|250|(1:216)|217|218|220|221|(1:223)|224|(1:228)|229|(1:232)|234|(2:236|237)(1:238)))|213|(1:216)|217|218|220|221|(0)|224|(2:226|228)|229|(1:232)|234|(0)(0))))|258|(6:263|(1:265)|266|267|268|269)|274|(1:278)|(3:311|312|(15:315|316|317|(1:283)|284|285|287|288|(1:290)|291|(1:295)|296|(1:299)|301|(2:303|304)(1:305)))|280|(1:283)|284|285|287|288|(0)|291|(2:293|295)|296|(1:299)|301|(0)(0))|556|143|144|145|146|(0)(0)|258|(7:261|263|(0)|266|267|268|269)|274|(2:276|278)|(0)|280|(0)|284|285|287|288|(0)|291|(0)|296|(0)|301|(0)(0))(15:79|(3:112|113|(15:116|117|118|(1:84)|85|86|87|88|(1:90)|91|(1:95)|96|(1:99)|101|(2:103|104)(1:105)))|81|(1:84)|85|86|87|88|(0)|91|(2:93|95)|96|(1:99)|101|(0)(0)))(18:11|(6:14|15|16|17|(2:19|20)(1:69)|12)|74|21|(3:55|56|(15:59|60|61|(1:26)|27|28|29|30|(1:32)|33|(1:37)|38|(1:41)|43|(2:45|46)(1:48)))|23|(1:26)|27|28|29|30|(0)|33|(2:35|37)|38|(1:41)|43|(0)(0))|568|569|443|444|445|(1:447)|449|450|(1:454)|(3:487|488|(15:491|492|493|(1:459)|460|461|462|463|(1:465)|466|(1:470)|471|(1:474)|476|(2:478|479)(1:480)))|456|(1:459)|460|461|462|463|(0)|466|(2:468|470)|471|(1:474)|476|(0)(0)|(1:(1:439))) */
    /* JADX WARN: Can't wrap try/catch for region: R(35:126|(1:128)|129|(1:131)|132|(2:133|134)|135|136|137|138|(25:140|(1:142)|143|144|145|146|(8:326|327|328|329|(1:331)(1:435)|332|333|(15:335|(3:368|369|(15:372|373|374|(1:340)|341|342|343|344|(1:346)|347|(1:351)|352|(1:355)|357|(2:359|360)(1:361)))|337|(1:340)|341|342|343|344|(0)|347|(2:349|351)|352|(1:355)|357|(0)(0))(2:382|(15:384|(3:417|418|(15:421|422|423|(1:389)|390|391|392|393|(1:395)|396|(1:400)|401|(1:404)|406|(2:408|409)(1:410)))|386|(1:389)|390|391|392|393|(0)|396|(2:398|400)|401|(1:404)|406|(0)(0))(1:431)))(6:(1:149)|150|(1:152)(1:325)|153|154|(16:156|(1:160)|(3:193|194|(15:197|198|199|(1:165)|166|167|169|170|(1:172)|173|(1:177)|178|(1:181)|183|(2:185|186)(1:187)))|162|(1:165)|166|167|169|170|(0)|173|(2:175|177)|178|(1:181)|183|(0)(0))(1:(15:(1:211)|(3:244|245|(15:248|249|250|(1:216)|217|218|220|221|(1:223)|224|(1:228)|229|(1:232)|234|(2:236|237)(1:238)))|213|(1:216)|217|218|220|221|(0)|224|(2:226|228)|229|(1:232)|234|(0)(0))))|258|(6:263|(1:265)|266|267|268|269)|274|(1:278)|(3:311|312|(15:315|316|317|(1:283)|284|285|287|288|(1:290)|291|(1:295)|296|(1:299)|301|(2:303|304)(1:305)))|280|(1:283)|284|285|287|288|(0)|291|(2:293|295)|296|(1:299)|301|(0)(0))|556|143|144|145|146|(0)(0)|258|(7:261|263|(0)|266|267|268|269)|274|(2:276|278)|(0)|280|(0)|284|285|287|288|(0)|291|(0)|296|(0)|301|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x012c, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x013e, code lost:
    
        com.uc.crashsdk.a.g.a(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x0103, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x0104, code lost:
    
        com.uc.crashsdk.a.g.a(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:188:0x039f, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:190:0x03b1, code lost:
    
        com.uc.crashsdk.a.g.a(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:191:0x0376, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:192:0x0377, code lost:
    
        com.uc.crashsdk.a.g.a(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:239:0x041f, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:241:0x0431, code lost:
    
        com.uc.crashsdk.a.g.a(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:242:0x03f6, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:243:0x03f7, code lost:
    
        com.uc.crashsdk.a.g.a(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:306:0x0517, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:308:0x0529, code lost:
    
        com.uc.crashsdk.a.g.a(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:362:0x027e, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:364:0x0290, code lost:
    
        com.uc.crashsdk.a.g.a(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:366:0x0255, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:367:0x0256, code lost:
    
        com.uc.crashsdk.a.g.a(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:411:0x02fe, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:413:0x0310, code lost:
    
        com.uc.crashsdk.a.g.a(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:415:0x02d5, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:416:0x02d6, code lost:
    
        com.uc.crashsdk.a.g.a(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:481:0x05c5, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:483:0x05d7, code lost:
    
        com.uc.crashsdk.a.g.a(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:485:0x059c, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:486:0x059d, code lost:
    
        com.uc.crashsdk.a.g.a(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00a9, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00bb, code lost:
    
        com.uc.crashsdk.a.g.a(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0080, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0081, code lost:
    
        com.uc.crashsdk.a.g.a(r0);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:105:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0327  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x036d A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0385  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0397 A[Catch: all -> 0x039f, TryCatch #47 {all -> 0x039f, blocks: (B:170:0x037b, B:173:0x0386, B:175:0x0397, B:177:0x039b, B:178:0x03a1, B:181:0x03a9), top: B:169:0x037b }] */
    /* JADX WARN: Removed duplicated region for block: B:180:0x03a7 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:185:0x03bc  */
    /* JADX WARN: Removed duplicated region for block: B:187:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:215:0x03ed A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:223:0x0405  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x0417 A[Catch: all -> 0x041f, TryCatch #46 {all -> 0x041f, blocks: (B:221:0x03fb, B:224:0x0406, B:226:0x0417, B:228:0x041b, B:229:0x0421, B:232:0x0429), top: B:220:0x03fb }] */
    /* JADX WARN: Removed duplicated region for block: B:231:0x0427 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:236:0x043c  */
    /* JADX WARN: Removed duplicated region for block: B:238:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0077 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:260:0x0454 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:265:0x0474 A[Catch: all -> 0x03c4, TryCatch #27 {all -> 0x03c4, blocks: (B:258:0x0444, B:261:0x0456, B:263:0x045c, B:265:0x0474, B:266:0x0477, B:269:0x04a1, B:273:0x049e, B:156:0x0341, B:268:0x0498), top: B:146:0x01fd, inners: #45 }] */
    /* JADX WARN: Removed duplicated region for block: B:276:0x04c3  */
    /* JADX WARN: Removed duplicated region for block: B:282:0x04e5 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:290:0x04fd  */
    /* JADX WARN: Removed duplicated region for block: B:293:0x050f A[Catch: all -> 0x0517, TryCatch #38 {all -> 0x0517, blocks: (B:288:0x04f3, B:291:0x04fe, B:293:0x050f, B:295:0x0513, B:296:0x0519, B:299:0x0521), top: B:287:0x04f3 }] */
    /* JADX WARN: Removed duplicated region for block: B:298:0x051f A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:303:0x0534  */
    /* JADX WARN: Removed duplicated region for block: B:305:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:311:0x04cc A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:326:0x01ff A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:339:0x024c A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:346:0x0264  */
    /* JADX WARN: Removed duplicated region for block: B:349:0x0276 A[Catch: all -> 0x027e, TryCatch #18 {all -> 0x027e, blocks: (B:344:0x025a, B:347:0x0265, B:349:0x0276, B:351:0x027a, B:352:0x0280, B:355:0x0288), top: B:343:0x025a }] */
    /* JADX WARN: Removed duplicated region for block: B:354:0x0286 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:359:0x029b  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00a1 A[Catch: all -> 0x00a9, TryCatch #7 {all -> 0x00a9, blocks: (B:30:0x0085, B:33:0x0090, B:35:0x00a1, B:37:0x00a5, B:38:0x00ab, B:41:0x00b3), top: B:29:0x0085 }] */
    /* JADX WARN: Removed duplicated region for block: B:361:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:388:0x02cc A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:395:0x02e4  */
    /* JADX WARN: Removed duplicated region for block: B:398:0x02f6 A[Catch: all -> 0x02fe, TryCatch #17 {all -> 0x02fe, blocks: (B:393:0x02da, B:396:0x02e5, B:398:0x02f6, B:400:0x02fa, B:401:0x0300, B:404:0x0308), top: B:392:0x02da }] */
    /* JADX WARN: Removed duplicated region for block: B:403:0x0306 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:408:0x031b  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00b1 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:410:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:458:0x0593 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:465:0x05ab  */
    /* JADX WARN: Removed duplicated region for block: B:468:0x05bd A[Catch: all -> 0x05c5, TryCatch #28 {all -> 0x05c5, blocks: (B:463:0x05a1, B:466:0x05ac, B:468:0x05bd, B:470:0x05c1, B:471:0x05c7, B:474:0x05cf), top: B:462:0x05a1 }] */
    /* JADX WARN: Removed duplicated region for block: B:473:0x05cd A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:478:0x05e2  */
    /* JADX WARN: Removed duplicated region for block: B:480:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:48:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:511:0x0610 A[ADDED_TO_REGION, DONT_GENERATE, FINALLY_INSNS] */
    /* JADX WARN: Removed duplicated region for block: B:518:0x0628 A[DONT_GENERATE, FINALLY_INSNS] */
    /* JADX WARN: Removed duplicated region for block: B:521:0x063a A[Catch: all -> 0x0642, DONT_GENERATE, FINALLY_INSNS, TryCatch #22 {all -> 0x0642, blocks: (B:516:0x061e, B:519:0x0629, B:521:0x063a, B:523:0x063e, B:524:0x0644, B:527:0x064c), top: B:515:0x061e }] */
    /* JADX WARN: Removed duplicated region for block: B:526:0x064a A[ADDED_TO_REGION, DONT_GENERATE, FINALLY_INSNS] */
    /* JADX WARN: Removed duplicated region for block: B:531:0x065f A[DONT_GENERATE, FINALLY_INSNS] */
    /* JADX WARN: Removed duplicated region for block: B:533:? A[DONT_GENERATE, FINALLY_INSNS, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00fa A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0124 A[Catch: all -> 0x012c, TryCatch #9 {all -> 0x012c, blocks: (B:88:0x0108, B:91:0x0113, B:93:0x0124, B:95:0x0128, B:96:0x012e, B:99:0x0136), top: B:87:0x0108 }] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0134 A[ADDED_TO_REGION] */
    /* JADX WARN: Type inference failed for: r12v0, types: [long] */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v12 */
    /* JADX WARN: Type inference failed for: r12v2 */
    /* JADX WARN: Type inference failed for: r12v3 */
    /* JADX WARN: Type inference failed for: r12v4 */
    /* JADX WARN: Type inference failed for: r12v6, types: [long] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:428:0x0213 -> B:324:0x021b). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:431:0x0218 -> B:324:0x021b). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a(java.lang.Thread r20, java.lang.Throwable r21, boolean r22) {
        /*
            Method dump skipped, instructions count: 1639
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.uc.crashsdk.e.a(java.lang.Thread, java.lang.Throwable, boolean):void");
    }

    private static void a(Throwable th) {
        try {
            com.uc.crashsdk.a.a.d("DEBUG", a(th.getStackTrace(), (String) null).toString());
        } catch (Throwable unused) {
        }
    }

    private static void a(Calendar calendar) {
        if (g.S()) {
            long timeInMillis = calendar.getTimeInMillis();
            calendar.add(5, 1);
            calendar.set(11, 0);
            calendar.set(12, 0);
            calendar.set(13, 0);
            long timeInMillis2 = calendar.getTimeInMillis();
            long j2 = timeInMillis2 - timeInMillis;
            com.uc.crashsdk.a.f.a(0, new com.uc.crashsdk.a.e(415, new Object[]{Long.valueOf(timeInMillis2)}), j2 <= 3600000 ? 1000 + j2 : 3600000L);
        }
    }

    public static StringBuilder a(StackTraceElement[] stackTraceElementArr, String str) {
        StringBuilder sb = new StringBuilder();
        int i2 = 0;
        if (stackTraceElementArr != null && stackTraceElementArr.length > 0) {
            boolean z2 = str == null;
            int i3 = 0;
            for (StackTraceElement stackTraceElement : stackTraceElementArr) {
                i3++;
                sb.append("  at ");
                sb.append(stackTraceElement.toString());
                sb.append("\n");
                if (!z2 && stackTraceElement.getMethodName().contains(str)) {
                    sb.delete(0, sb.length());
                    i3 = 0;
                    z2 = true;
                }
            }
            i2 = i3;
        }
        if (i2 == 0) {
            sb.append("  (no java stack)\n");
        }
        return sb;
    }

    public static boolean a(ParcelFileDescriptor parcelFileDescriptor) {
        if (af) {
            com.uc.crashsdk.a.a.d("crashsdk", "Can not call setHostFd and getHostFd in the same process!");
            return false;
        }
        if (!com.uc.crashsdk.b.d) {
            com.uc.crashsdk.a.a.d("crashsdk", "Crash so is not loaded!");
            return false;
        }
        if (ae != null) {
            com.uc.crashsdk.a.a.c("crashsdk", "Has already set host fd!");
        }
        ae = parcelFileDescriptor;
        int fd = parcelFileDescriptor.getFd();
        int nativeCmd = (int) JNIBridge.nativeCmd(13, fd, null, null);
        ag = nativeCmd != -1;
        return fd == -1 || nativeCmd != -1;
    }
}
