package com.getui.gtc.dim.b;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Process;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.Base64;
import com.getui.gtc.base.GtcProvider;
import com.getui.gtc.base.util.CommonUtil;
import com.getui.gtc.dim.b.d;
import com.huawei.openalliance.ad.views.PPSLabelView;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.io.Writer;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public final class b {
    private static final b i = new b();
    private long j = 0;

    /* renamed from: a, reason: collision with root package name */
    long f4685a = 10;
    long b = -1;
    long c = 3600;
    long d = -1;
    long e = -1;
    private long l = -1;
    boolean f = false;
    boolean g = false;
    boolean h = true;
    private boolean m = true;
    private final Map<String, a> k = new HashMap(4);

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        public String f4686a;
        public long b;
        public String c;
        public String d;
        public int e;
        public int f;
        public int g;
        public int h;

        public final String toString() {
            return "Config{key='" + this.f4686a + "', sdkTotalRuntimeCondition=" + this.b + ", timeRangeStart='" + this.c + "', timeRangeEnd='" + this.d + "', timeRangeState=" + this.e + ", weekState=" + this.f + ", sdkAccessCountCondition=" + this.g + ", installDurationDayCondition=" + this.h + '}';
        }
    }

    /* renamed from: com.getui.gtc.dim.b.b$b, reason: collision with other inner class name */
    public static class C0400b {
        public static Calendar a(long j, String str) {
            String[] split = str.split(":");
            int parseInt = Integer.parseInt(split[0]);
            int parseInt2 = Integer.parseInt(split[1]);
            int parseInt3 = Integer.parseInt(split[2]);
            Calendar calendar = Calendar.getInstance();
            calendar.setTimeInMillis(j);
            calendar.set(11, parseInt);
            calendar.set(12, parseInt2);
            calendar.set(13, parseInt3);
            calendar.set(14, 0);
            return calendar;
        }

        public static boolean a(long j) {
            Calendar calendar = Calendar.getInstance();
            calendar.setTimeInMillis(j);
            int i = calendar.get(7);
            return i == 1 || i == 7;
        }
    }

    private b() {
    }

    public static b a() {
        return i;
    }

    private long b() {
        long j;
        synchronized (this) {
            try {
                if (this.l < 0) {
                    this.l = b("dim-key-sdk-sync-install-time");
                }
                j = this.l;
            } catch (Throwable th) {
                throw th;
            }
        }
        return j;
    }

    private static boolean c() {
        if (e(f("ZGUucm9idi5hbmRyb2lkLnhwb3NlZC5pbnN0YWxsZXI=")) || e(f("Y29tLnNhdXJpay5zdWJzdHJhdGU="))) {
            return true;
        }
        try {
            ClassLoader.getSystemClassLoader().loadClass(f("ZGUucm9idi5hbmRyb2lkLnhwb3NlZC5YcG9zZWRIZWxwZXJz"));
            return true;
        } catch (Exception e) {
            String f = f("ZGUucm9idi5hbmRyb2lkLnhwb3NlZC5YcG9zZWRCcmlkZ2U=");
            String f2 = f("bWFpbg==");
            String f3 = f("aGFuZGxlSG9va2VkTWV0aG9k");
            for (StackTraceElement stackTraceElement : e.getStackTrace()) {
                if (stackTraceElement.getClassName().equals(f) && (stackTraceElement.getMethodName().equals(f2) || stackTraceElement.getMethodName().equals(f3))) {
                    return true;
                }
            }
            StringWriter stringWriter = new StringWriter();
            PrintWriter printWriter = new PrintWriter((Writer) stringWriter, true);
            e.printStackTrace(printWriter);
            printWriter.flush();
            stringWriter.flush();
            if (stringWriter.toString().contains(f("eHBvc2Vk"))) {
                return true;
            }
            try {
                HashSet<String> hashSet = new HashSet();
                FileReader fileReader = new FileReader("/proc/" + Process.myPid() + "/maps");
                BufferedReader bufferedReader = new BufferedReader(fileReader);
                while (true) {
                    try {
                        String readLine = bufferedReader.readLine();
                        if (readLine == null) {
                            break;
                        }
                        if (!readLine.endsWith(".so") && !readLine.endsWith(".jar")) {
                        }
                        hashSet.add(readLine.substring(readLine.lastIndexOf(PPSLabelView.Code) + 1));
                    } catch (Throwable th) {
                        try {
                            com.getui.gtc.dim.e.b.b(th);
                            fileReader.close();
                            bufferedReader.close();
                            return false;
                        } finally {
                            fileReader.close();
                            bufferedReader.close();
                        }
                    }
                }
                String f4 = f("Y29tLnNhdXJpay5zdWJzdHJhdGU=");
                String f5 = f("WHBvc2VkQnJpZGdlLmphcg==");
                for (String str : hashSet) {
                    if (str.contains(f4)) {
                        return true;
                    }
                    if (str.contains(f5)) {
                        return true;
                    }
                }
                fileReader.close();
                bufferedReader.close();
            } catch (Throwable th2) {
                com.getui.gtc.dim.e.b.b(th2);
                return false;
            }
            return false;
        }
    }

    public static List<a> d(String str) {
        String[] strArr;
        int i2;
        String str2;
        long parseLong;
        String str3;
        ArrayList arrayList = new ArrayList();
        try {
            String[] split = str.split(",");
            int length = split.length;
            char c = 0;
            int i3 = 0;
            while (i3 < length) {
                String str4 = split[i3];
                if (!TextUtils.isEmpty(str4)) {
                    String[] split2 = str4.split("\\|");
                    if (split2.length == 6) {
                        try {
                            str2 = split2[c];
                            parseLong = Long.parseLong(split2[1]);
                            str3 = split2[2];
                        } catch (Throwable th) {
                            th = th;
                            strArr = split;
                            i2 = length;
                        }
                        if (Pattern.compile("^\\d{2}:\\d{2}:\\d{2}-\\d{2}:\\d{2}:\\d{2}#[0-3]$").matcher(str3).matches()) {
                            String[] split3 = str3.split("#");
                            String[] split4 = split3[c].split("-");
                            String str5 = split4[c];
                            String str6 = split4[1];
                            int parseInt = Integer.parseInt(split3[1]);
                            int parseInt2 = Integer.parseInt(split2[3]);
                            int parseInt3 = Integer.parseInt(split2[4]);
                            int parseInt4 = Integer.parseInt(split2[5]);
                            long j = parseInt3;
                            b bVar = i;
                            strArr = split;
                            i2 = length;
                            try {
                                if (j > bVar.f4685a) {
                                    bVar.f4685a = j;
                                }
                                if (parseLong > bVar.c) {
                                    bVar.c = parseLong;
                                }
                                a aVar = new a();
                                aVar.f4686a = str2;
                                aVar.b = parseLong;
                                aVar.c = str5;
                                aVar.d = str6;
                                aVar.e = parseInt;
                                aVar.f = parseInt2;
                                aVar.g = parseInt3;
                                aVar.h = parseInt4;
                                arrayList.add(aVar);
                            } catch (Throwable th2) {
                                th = th2;
                                com.getui.gtc.dim.e.b.b(th);
                                i3++;
                                split = strArr;
                                length = i2;
                                c = 0;
                            }
                            i3++;
                            split = strArr;
                            length = i2;
                            c = 0;
                        }
                    }
                }
                strArr = split;
                i2 = length;
                i3++;
                split = strArr;
                length = i2;
                c = 0;
            }
        } catch (Throwable th3) {
            com.getui.gtc.dim.e.b.b(th3);
        }
        return arrayList;
    }

    private static boolean e(String str) {
        try {
            com.getui.gtc.dim.e.d.a(str, 0);
            com.getui.gtc.dim.e.b.a("specific " + str + " p info hit success");
            return true;
        } catch (Throwable unused) {
            com.getui.gtc.dim.e.b.a("specific " + str + " p info hit failed");
            return false;
        }
    }

    private static String f(String str) {
        return new String(Base64.decode(str, 0));
    }

    public static long b(String str) {
        try {
            d unused = d.a.f4690a;
            h a2 = d.a(str);
            Object obj = a2 != null ? a2.f4698a : null;
            r0 = obj instanceof String ? Long.parseLong((String) obj) : -1L;
            com.getui.gtc.dim.e.b.a("dim sys get " + str + " from db: " + r0);
        } catch (Throwable th) {
            com.getui.gtc.dim.e.b.b(th);
        }
        if (r0 < 0) {
            return 0L;
        }
        return r0;
    }

    public final void a(long j) {
        if (this.m) {
            this.j = j;
            synchronized (this) {
                try {
                    if (b() == 0) {
                        this.l = System.currentTimeMillis() + j;
                        d unused = d.a.f4690a;
                        d.a("dim-key-sdk-sync-install-time", (Object) String.valueOf(this.l));
                        com.getui.gtc.dim.e.b.a("dim sys server install time set: " + this.l);
                    }
                } catch (Throwable th) {
                    com.getui.gtc.dim.e.b.b(th);
                } finally {
                }
            }
        }
        com.getui.gtc.dim.e.b.a("dim sys syncTime set: " + j + ", syncTime: " + this.m);
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x009d, code lost:
    
        if (r5 <= 0) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00a0, code lost:
    
        if (r5 > 3) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00a2, code lost:
    
        if (r5 != 1) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00a8, code lost:
    
        if (com.getui.gtc.dim.b.b.C0400b.a(r3) != false) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00ad, code lost:
    
        if (r2.f != 2) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00b3, code lost:
    
        if (com.getui.gtc.dim.b.b.C0400b.a(r3) != false) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00b6, code lost:
    
        r5 = r2.g;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00b8, code lost:
    
        if (r5 <= 0) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00bf, code lost:
    
        if (r13.b >= r5) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00c1, code lost:
    
        com.getui.gtc.dim.e.b.a("check filed condition : " + r14 + " , 4 not passed, " + r13.b);
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00da, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00db, code lost:
    
        r9 = b();
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00e1, code lost:
    
        if (r9 != 0) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00e3, code lost:
    
        r9 = com.getui.gtc.dim.e.d.a(com.getui.gtc.base.GtcProvider.context().getPackageName(), 0).firstInstallTime;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00f3, code lost:
    
        if (r2.h <= 0) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00fd, code lost:
    
        if ((r3 - r9) >= (r2 * 86400000)) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00ff, code lost:
    
        com.getui.gtc.dim.e.b.a("check filed condition : " + r14 + " , 5 not passed, " + r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0116, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0117, code lost:
    
        com.getui.gtc.dim.e.b.a("check filed condition : " + r14 + " , passed");
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x012b, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x012c, code lost:
    
        com.getui.gtc.dim.e.b.a("check filed condition : " + r14 + " , 3 not passed");
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x0140, code lost:
    
        return false;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean c(java.lang.String r14) {
        /*
            Method dump skipped, instructions count: 363
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.getui.gtc.dim.b.b.c(java.lang.String):boolean");
    }

    public final void a(String str) {
        try {
            for (String str2 : str.split(",")) {
                String[] split = str2.split(":");
                String str3 = split[0];
                boolean z = true;
                if (Integer.parseInt(split[1]) != 1) {
                    z = false;
                }
                if ("dim".equals(str3)) {
                    this.f = z;
                } else if ("xp".equals(str3)) {
                    this.g = z;
                } else if (com.umeng.analytics.pro.f.ac.equals(str3)) {
                    this.h = z;
                } else if ("st".equals(str3)) {
                    this.m = z;
                }
            }
        } catch (Throwable th) {
            com.getui.gtc.dim.e.b.b(th);
        }
        com.getui.gtc.dim.e.b.a("dim sys globalHC policy set: ".concat(String.valueOf(str)));
    }

    public final void a(String str, a aVar) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.k.put(str, aVar);
        com.getui.gtc.dim.e.b.a("dim sys globalHC set: " + str + " : " + aVar);
    }

    private static boolean a(Context context) {
        try {
            if (!CommonUtil.isAppForeground()) {
                Intent registerReceiver = context.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
                return registerReceiver == null || registerReceiver.getExtras() == null || registerReceiver.getExtras().getInt("plugged") == 2;
            }
            boolean z = Settings.Secure.getInt(context.getContentResolver(), "adb_enabled", 0) > 0;
            Intent registerReceiver2 = context.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
            if (registerReceiver2 != null && registerReceiver2.getExtras() != null) {
                return z && registerReceiver2.getExtras().getInt("plugged") == 2;
            }
            return true;
        } catch (Throwable th) {
            com.getui.gtc.dim.e.b.b(th);
        }
        return true;
    }

    public static boolean a(boolean z, boolean z2) {
        if (z) {
            try {
                if (CommonUtil.isAppDebugEnable()) {
                    com.getui.gtc.dim.e.b.b("check safe f: debuggable");
                    return false;
                }
            } catch (Throwable th) {
                com.getui.gtc.dim.e.b.b(th);
                return false;
            }
        }
        if (z && a(GtcProvider.context())) {
            com.getui.gtc.dim.e.b.b("check safe f: u-model");
            return false;
        }
        if (!z2 || !c()) {
            String str = Build.FINGERPRINT;
            if (!str.contains("generic") && !str.contains("unknown") && !str.contains("generic_x86") && !str.contains("vbox")) {
                String str2 = Build.MODEL;
                if (!str2.contains("google_sdk") && !str2.contains("Emulator") && !str2.contains("Android SDK built for x86") && !Build.MANUFACTURER.contains("Genymotion")) {
                    String str3 = Build.HARDWARE;
                    if (!"goldfish".equals(str3) && !"ranchu".equals(str3)) {
                        com.getui.gtc.dim.e.b.a("check safe s");
                        return true;
                    }
                }
            }
            com.getui.gtc.dim.e.b.b("check safe f: emulator");
            return false;
        }
        com.getui.gtc.dim.e.b.b("check safe f: xp");
        return false;
    }
}
