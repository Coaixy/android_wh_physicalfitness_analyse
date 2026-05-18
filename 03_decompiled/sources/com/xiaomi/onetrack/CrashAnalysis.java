package com.xiaomi.onetrack;

import android.content.Context;
import android.text.TextUtils;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import com.xiaomi.onetrack.api.m;
import com.xiaomi.onetrack.d.d;
import com.xiaomi.onetrack.f.a;
import com.xiaomi.onetrack.util.aa;
import com.xiaomi.onetrack.util.ac;
import com.xiaomi.onetrack.util.b;
import com.xiaomi.onetrack.util.i;
import com.xiaomi.onetrack.util.k;
import com.xiaomi.onetrack.util.p;
import ijiami_1011.s.s.s;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.io.encoding.Base64;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class CrashAnalysis {
    private static final int i = 604800000;
    private static final int j = 102400;
    private static final int k = 10;
    private static final int l = 20;
    private static final int r = 20;
    private static final boolean s = false;
    private final FileProcessor[] u;
    private final m v;

    /* renamed from: a, reason: collision with root package name */
    private static final String f11845a = s.d(new byte[]{112, Ascii.ETB, 86, Ascii.SYN, 93, 35, 15, 4, 94, 73, 68, 15, SignedBytes.MAX_POWER_OF_TWO}, "3e7e5b");
    private static final String b = s.d(new byte[]{91, 88, 92, Ascii.GS, 76, 15, 0, 10, 95, 89, Ascii.EM, 2, 81, 80, 84, SignedBytes.MAX_POWER_OF_TWO, SignedBytes.MAX_POWER_OF_TWO, 72, 37, 12, 85, 85, 68, Ascii.DC2, 109, 67, 88, 95}, "87134f");
    private static final String c = s.d(new byte[]{5, 4, 10, 84, Ascii.DC4, 85, Ascii.NAK, 0, 120, 81, 65, 7, 34, 12, 1, 82, Ascii.DC2, SignedBytes.MAX_POWER_OF_TWO}, "fef7a4");
    private static final String d = s.d(new byte[]{73, 17, 80, 80, 86, 17, 5, 74, 70, 95, 90, 4, Ascii.NAK, Ascii.SYN, 91, 93, 82}, "fb437c");
    private static final String e = s.d(new byte[]{80, 3, 81, 82, Ascii.SYN, 17, 0, 6, 87, 16, 81, 3, 83, Ascii.SYN, 71, 75, 7, 67, 8, 1, 8, 58, 62}, "2b29bc");
    private static final String f = s.d(new byte[]{80, 74, 17, 86, 66, 70, 19, 0, 83, 67, 88, 8, 15, 50, 106}, "58c90f");
    private static final String g = s.d(new byte[]{122, 75, 5, 67, 81, Ascii.SYN, Ascii.NAK, 12, 95, 85, 13, 70, Ascii.RS}, "99d096");
    public static final String JAVA_CRASH = s.d(new byte[]{92, 89, 69, 85}, "6834c1");
    public static final String ANR_CRASH = s.d(new byte[]{4, 11, 19}, "eeab05");
    public static final String NATIVE_CRASH = s.d(new byte[]{89, 81, SignedBytes.MAX_POWER_OF_TWO, 92, 79, 6}, "70459c");
    private static final String h = s.d(new byte[]{74, 73, 0, 69, 2, Ascii.SYN, 9}, "d1c7ce");
    private static final String m = s.d(new byte[]{36, 58, 85, 26, 8, 82, 76, 3, 115, Ascii.GS, 113, 59, Ascii.US, 80, 73, 6, 1, 78}, "dae713");
    private static final String n = s.d(new byte[]{104, Ascii.DC4, 99, 6, Ascii.GS, 91, 0, 72, 84, 113, 26, 32, 105, 75, 9, 26, 1, 82, Ascii.FS, 37, 105, 0, 26, 95, 85, Ascii.GS, 94, 119, Ascii.GS, 36, 60, Ascii.RS, 3, Ascii.FS, 6, 86, 73}, "40860b");
    private static final String o = s.d(new byte[]{0, 65, 98, 1, 76, 15, 0, 72, 84, 113, 26, 32, 109, 66, 8, Ascii.GS, 80, 6, Ascii.FS}, "0991a6");
    private static final String p = s.d(new byte[]{106, 82, Ascii.ESC, 104, 115, Ascii.GS, 42, 39, Ascii.RS, 125, 117, 59, Ascii.FS}, "660311");
    private static final String q = s.d(new byte[]{16, Ascii.EM, 95, 88, Ascii.DC2, 80, 91, 76, 78, Ascii.CAN, 91, 3, 86, 86, 65, 81, 89, Ascii.CAN, Ascii.GS, 77, 91, 94, 83, 3, SignedBytes.MAX_POWER_OF_TWO, 12, Ascii.FS, 69, 76, 120, 15, 1, 87, 72, 13, 79, 68, Ascii.EM, 102, 80, Ascii.RS, 84, 91, 76, Ascii.ESC, 108, 83, 77}, "8159d1");
    private static final AtomicBoolean t = new AtomicBoolean(false);

    public class FileProcessor {

        /* renamed from: a, reason: collision with root package name */
        public final List<File> f11848a = new ArrayList();
        public final String b;
        public final String c;

        public FileProcessor(String str) {
            this.c = str;
            this.b = str + s.d(new byte[]{Ascii.GS, 73, 82, 17, 81, 66, 9}, "311c01");
        }

        private String a(String str) {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            String[] split = str.split(s.d(new byte[]{111, 105}, "06ec8f"));
            if (split.length != 2) {
                return null;
            }
            String[] split2 = split[0].split(s.d(new byte[]{109}, "255a28"));
            if (split2.length == 3) {
                return split2[2];
            }
            return null;
        }

        public void a() {
            int i = 10;
            int i2 = 0;
            while (i2 < this.f11848a.size()) {
                String absolutePath = this.f11848a.get(i2).getAbsoluteFile().getAbsolutePath();
                String a2 = a(absolutePath);
                String a3 = k.a(absolutePath, 102400);
                if (!TextUtils.isEmpty(a3) && CrashAnalysis.this.v != null) {
                    String d = CrashAnalysis.d(a3, this.c);
                    String c = CrashAnalysis.c(a3, this.c);
                    long b = CrashAnalysis.b(a3);
                    StringBuilder sb = new StringBuilder();
                    byte[] bArr = new byte[i];
                    // fill-array-data instruction
                    bArr[0] = 85;
                    bArr[1] = 10;
                    bArr[2] = 84;
                    bArr[3] = 6;
                    bArr[4] = 120;
                    bArr[5] = 87;
                    bArr[6] = 12;
                    bArr[7] = 0;
                    bArr[8] = 8;
                    bArr[9] = 16;
                    sb.append(s.d(bArr, "3c8c66"));
                    sb.append(absolutePath);
                    p.a(s.d(new byte[]{119, 65, 84, 65, 14, 113, 15, 4, 94, 73, 68, 15, 71}, "4352f0"), sb.toString());
                    p.a(s.d(new byte[]{114, 75, 3, Ascii.DC2, 93, 114, 15, 4, 94, 73, 68, 15, 66}, "19ba53"), s.d(new byte[]{82, 83, 85, Ascii.NAK, 17, 66, 4, 69, 91, 84, 13, 70}, "464ad0") + d);
                    p.a(s.d(new byte[]{115, 74, 83, 65, 9, 32, 15, 4, 94, 73, 68, 15, 67}, "0822aa"), s.d(new byte[]{80, 16, 68, 13, 65, 88, 65}, "5b6b3b") + c);
                    p.a(s.d(new byte[]{32, SignedBytes.MAX_POWER_OF_TWO, 4, 74, 11, 120, 15, 4, 94, 73, 68, 15, 16}, "c2e9c9"), s.d(new byte[]{80, 68, 7, 75, 93, 99, 8, 8, 87, 99, 67, 7, 94, 70, 92, Ascii.CAN}, "36f857") + b);
                    CrashAnalysis.this.v.a(a3, c, this.c, a2, d, b);
                    k.a(new File(absolutePath));
                    p.a(s.d(new byte[]{119, 66, 0, 75, 12, 115, 15, 4, 94, 73, 68, 15, 71}, "40a8d2"), s.d(new byte[]{68, 4, 90, 11, Ascii.DC4, 4, 65, Ascii.ETB, 87, SignedBytes.MAX_POWER_OF_TWO, 88, Ascii.DC4, 66, 4, 83, 68, 1, 19, 0, Ascii.SYN, 90, 16, 81, 15, 90, 4}, "6a7dba"));
                }
                i2++;
                i = 10;
            }
        }

        public boolean a(File file) {
            if (!file.getName().contains(this.b)) {
                return false;
            }
            this.f11848a.add(file);
            return true;
        }
    }

    private CrashAnalysis(Context context, m mVar) {
        try {
            Object newInstance = Class.forName(s.d(new byte[]{78, 90, 74, 7, 71, 13, 79, Base64.padSymbol, 113, 66, 86, Ascii.NAK, 94, Ascii.GS, 113, 8, 93, 17, 49, 4, SignedBytes.MAX_POWER_OF_TWO, 81, 90, 3, 66, 92, 74, Ascii.NAK}, "698f4e")).getConstructor(null).newInstance(null);
            String d2 = s.d(new byte[]{Ascii.DC2, 81, 66, 42, 86, 76, 8, 19, 87, 116, 66, 11, 17, 117, 90, 8, 99, 80, 19, 0, 83, 84, 68}, "a46d78");
            Boolean bool = Boolean.FALSE;
            a(newInstance, d2, bool);
            a(newInstance, s.d(new byte[]{Ascii.ETB, 80, Ascii.ETB, 42, 94, 84, 37, 12, SignedBytes.MAX_POWER_OF_TWO}, "d5cf13"), a());
            a(newInstance, s.d(new byte[]{66, 92, 71, 119, 7, Ascii.NAK, 8, 19, 87, 116, 66, 11, 65, 116, 82, 73}, "1939fa"), bool);
            a(newInstance, s.d(new byte[]{67, 1, 66, 126, 0, 68, 8, 19, 87, 116, 66, 11, SignedBytes.MAX_POWER_OF_TWO, 34, 82, 67}, "0d60a0"), bool);
            a(newInstance, s.d(new byte[]{75, 7, 71, 47, 80, SignedBytes.MAX_POWER_OF_TWO, 0, 33, 71, 93, 71, 39, 84, 14, 103, 13, 67, 83, 0, 1, 65}, "8b3e16"), bool);
            a(newInstance, s.d(new byte[]{69, 80, 17, 39, 12, 68, 51, 0, 70, 88, 69, 9, 65}, "65efb6"), bool);
            Class.forName(s.d(new byte[]{79, 91, 68, 84, 70, 88, 79, Base64.padSymbol, 113, 66, 86, Ascii.NAK, 95}, "786550")).getDeclaredMethod(s.d(new byte[]{15, 95, 94, 67}, "f17722"), Context.class, newInstance.getClass()).invoke(null, context.getApplicationContext(), newInstance);
            p.a(s.d(new byte[]{116, 16, 0, 66, 11, 113, 15, 4, 94, 73, 68, 15, 68}, "7ba1c0"), s.d(new byte[]{111, 113, SignedBytes.MAX_POWER_OF_TWO, 0, 71, 80, 65, 12, 92, 89, 67, 70, 68, 71, 81, 2, 81, 75, Ascii.DC2}, "722a48"));
        } catch (Throwable th) {
            p.a(s.d(new byte[]{114, 74, 83, 67, 92, 36, 15, 4, 94, 73, 68, 15, 66}, "18204e"), s.d(new byte[]{57, 114, SignedBytes.MAX_POWER_OF_TWO, 0, 75, 93, 65, 12, 92, 89, 67, 70, 7, 80, 91, 13, 93, 81, 91, 69}, "a12a85") + th.toString());
        }
        this.v = mVar;
        this.u = new FileProcessor[]{new FileProcessor(s.d(new byte[]{12, 86, Ascii.NAK, 85}, "f7c476")), new FileProcessor(s.d(new byte[]{85, 15, 70}, "4a4e24")), new FileProcessor(s.d(new byte[]{90, 0, Ascii.DC2, 90, 71, 83}, "4af316"))};
    }

    private long b() {
        String str;
        String d2;
        long c2 = aa.c();
        if (c2 == 0) {
            str = f11845a;
            d2 = s.d(new byte[]{10, 89, Ascii.EM, Ascii.DC2, 10, 85, 10, 0, 70, 16, 83, 7, 16, 87, Ascii.EM, 0, 12, 67, 15, 1, Ascii.RS, 16, 69, 3, 16, 67, 75, 8, 67, 91, 0, Ascii.GS, Ascii.DC2, 83, 88, 19, 10, 66}, "d69fc6");
        } else {
            long b2 = ac.b();
            if (c2 / 100 == b2) {
                long j2 = c2 - (b2 * 100);
                p.a(f11845a, s.d(new byte[]{66, 88, 7, 81, 79, 68, Ascii.DC2, 69, SignedBytes.MAX_POWER_OF_TWO, 85, 90, 7, 95, 89, 67, 68, 95, 0, 10, 0, 70, 16, 94, Ascii.NAK, Ascii.SYN}, "67c06c") + j2);
                return j2;
            }
            str = f11845a;
            d2 = s.d(new byte[]{93, 87, 68, Ascii.DC2, 91, 83, 0, Ascii.FS, Ascii.NAK, 67, Ascii.ETB, Ascii.DC2, 90, 91, 15, 3, SignedBytes.MAX_POWER_OF_TWO, Ascii.ESC, 65, Ascii.ETB, 87, 68, 66, Ascii.DC4, 93, Ascii.CAN, 9, 7, 76, Ascii.ETB, 2, 10, 71, 94, 67}, "38df47");
        }
        p.a(str, d2);
        return 10L;
    }

    public static String calculateJavaDigest(String str) {
        String[] split = str.replaceAll(s.d(new byte[]{Base64.padSymbol, 16}, "ad1946"), "").split(s.d(new byte[]{108, 13}, "0cef78"));
        StringBuilder sb = new StringBuilder();
        int min = Math.min(split.length, 20);
        for (int i2 = 0; i2 < min; i2++) {
            split[i2] = split[i2].replaceAll(q, s.d(new byte[]{Ascii.FS, 9, 108, 62}, "884fde")).replaceAll(s.d(new byte[]{57, 69, 107, 0, 79, 88, 0, 72, 84, 113, 26, 32, 56, 26, 1, Ascii.FS, 83, 81, Ascii.FS, 37, 105, 0, 26, 95, 4, 76, 86, 113, 79, 39, 60, Ascii.RS, 3, Ascii.FS, 6, 86, Ascii.CAN, Ascii.GS, 112, 107, 82, 76, 88, 4, Ascii.US, 86, 118, 75, 35, 60, 75, 1, 78, 80, 81, Ascii.CAN, 78, 0, 79, Base64.padSymbol, 85, 76, 9, 81, 79, 7, 32, 72, 116, 109, 76, 87, 73, 80, 0, 77}, "ea00ba"), s.d(new byte[]{107, Base64.padSymbol}, "3ed822")).replaceAll(p, "");
        }
        for (int i3 = 0; i3 < min && (!split[i3].contains(s.d(new byte[]{75, Ascii.GS, 76}, "e3b9bf")) || !split[i3].contains(s.d(new byte[]{88, 90, 68, 3}, "556f26"))); i3++) {
            sb.append(split[i3]);
            sb.append('\n');
        }
        return d.h(sb.toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0049 -> B:3:0x006e). Please report as a decompilation issue!!! */
    public static String d(String str, String str2) {
        int i2;
        int indexOf;
        String substring;
        int indexOf2;
        if (!TextUtils.isEmpty(str)) {
            try {
                if (str2.equals(ANR_CRASH)) {
                    int indexOf3 = str.indexOf(s.d(new byte[]{Ascii.EM, 69, 93, 82, 89, 85, 65}, "9146dd"));
                    if (indexOf3 != -1 && (indexOf2 = str.indexOf("\n\n", indexOf3)) != -1) {
                        substring = calculateJavaDigest(str.substring(indexOf3, indexOf2));
                    }
                } else {
                    int indexOf4 = str.indexOf(e);
                    if (indexOf4 != -1 && (indexOf = str.indexOf("\n\n", (i2 = indexOf4 + 23))) != -1) {
                        substring = str.substring(i2, indexOf);
                    }
                }
            } catch (Exception e2) {
                p.b(f11845a, s.d(new byte[]{86, 87, 85, 0, 76, 89, 0, 17, 87, 118, 82, 7, 65, 67, 75, 6, 112, 81, 65, 0, SignedBytes.MAX_POWER_OF_TWO, 66, 88, Ascii.DC4, 15, Ascii.SYN}, "569c95") + e2.toString());
            }
            return substring;
        }
        substring = "";
        return substring;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e() {
        for (FileProcessor fileProcessor : this.u) {
            fileProcessor.a();
        }
    }

    public static boolean isSupport() {
        try {
            Class.forName(s.d(new byte[]{65, 1, 66, 7, 70, 14, 79, Base64.padSymbol, 113, 66, 86, Ascii.NAK, 81}, "9b0f5f"));
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    public static void start(final Context context, final m mVar) {
        if (t.compareAndSet(false, true)) {
            i.a(new Runnable() { // from class: com.xiaomi.onetrack.CrashAnalysis.1
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        CrashAnalysis crashAnalysis = new CrashAnalysis(context, mVar);
                        if (crashAnalysis.d()) {
                            crashAnalysis.e();
                        } else {
                            p.a(s.d(new byte[]{39, 67, 82, Ascii.DC2, 81, 32, 15, 4, 94, 73, 68, 15, Ascii.ETB}, "d13a9a"), s.d(new byte[]{93, 92, Ascii.ETB, 7, Ascii.ETB, 2, Ascii.DC2, 13, Ascii.DC2, 86, 94, 10, 86, 19, 81, 11, 16, 13, 5}, "337dec"));
                        }
                    } catch (Throwable th) {
                        p.b(s.d(new byte[]{114, Ascii.ETB, 84, 71, 94, 35, 15, 4, 94, 73, 68, 15, 66}, "1e546b"), s.d(new byte[]{68, 71, 88, 86, 86, 68, Ascii.DC2, 38, SignedBytes.MAX_POWER_OF_TWO, 81, 68, 14, Ascii.DC4, 80, 69, 71, 92, 69, 91, 69}, "457537") + th.toString());
                    }
                }
            });
        } else {
            p.b(f11845a, s.d(new byte[]{66, 19, 8, Ascii.DC4, 95, 0, Ascii.NAK, 13, 93, 84, Ascii.ETB, 14, 81, Ascii.NAK, 70, 86, 87, 0, 15, 69, 91, 94, 65, 9, 91, 3, 2, Ascii.DC4, 95, 10, 19, 0, Ascii.DC2, 68, 95, 7, 94, 70, 9, 90, 81, 0}, "0ff42e"));
        }
    }

    private static String a() {
        return k.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static long b(String str) {
        int i2;
        int indexOf;
        if (!TextUtils.isEmpty(str)) {
            try {
                int indexOf2 = str.indexOf(g);
                if (indexOf2 != -1 && (indexOf = str.indexOf(s.d(new byte[]{70, 60}, "a63d94"), (i2 = indexOf2 + 13))) != -1) {
                    return b.a(str.substring(i2, indexOf));
                }
            } catch (Exception e2) {
                p.b(f11845a, s.d(new byte[]{2, 86, Ascii.NAK, 32, 69, 0, Ascii.DC2, 13, 102, 89, 90, 3, 54, 71, 0, 14, 71, 65, 4, Ascii.ETB, SignedBytes.MAX_POWER_OF_TWO, 95, 69, 92, 69}, "e3ac7a") + e2.toString());
            }
        }
        return 0L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String c(String str, String str2) {
        int i2;
        int indexOf;
        int indexOf2;
        String d2 = s.d(new byte[]{SignedBytes.MAX_POWER_OF_TWO, 91, 86, 87, 65, 92, 6, 10, SignedBytes.MAX_POWER_OF_TWO, 89, 82, 2}, "555659");
        if (TextUtils.isEmpty(str)) {
            return d2;
        }
        try {
            if (str2.equals(ANR_CRASH)) {
                int indexOf3 = str.indexOf(s.d(new byte[]{19, 71, 8, 7, 15, 9, 65}, "33ac28"));
                if (indexOf3 == -1 || (indexOf2 = str.indexOf(s.d(new byte[]{107, 16, Ascii.CAN, 80, 66, Ascii.NAK}, "a08165"), indexOf3)) == -1 || (indexOf = str.indexOf(10, 6 + indexOf2)) == -1) {
                    return d2;
                }
                i2 = indexOf2 + 2;
            } else {
                int indexOf4 = str.indexOf(f);
                if (indexOf4 == -1 || (indexOf = str.indexOf("\n\n", (i2 = indexOf4 + 15))) == -1) {
                    return d2;
                }
            }
            d2 = str.substring(i2, indexOf);
            return d2;
        } catch (Exception e2) {
            p.b(f11845a, s.d(new byte[]{94, 4, 65, 36, 70, 71, 14, Ascii.ETB, 96, 85, 86, Ascii.NAK, 86, 15, 102, Ascii.NAK, 70, 92, 15, 2, Ascii.DC2, 85, 69, Ascii.DC4, 86, 19, 15, 65}, "9a5a45") + e2.toString());
            return d2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean d() {
        boolean z;
        int i2 = 16;
        List<File> c2 = c();
        long b2 = b();
        if (c2 == null || c2.size() <= 0) {
            z = false;
        } else {
            long currentTimeMillis = System.currentTimeMillis();
            long b3 = aa.b();
            long j2 = 604800000;
            if (b3 > currentTimeMillis) {
                b3 = currentTimeMillis - 604800000;
            }
            long j3 = 0;
            long j4 = 0;
            boolean z2 = false;
            for (File file : c2) {
                long lastModified = file.lastModified();
                if (lastModified < currentTimeMillis - j2 || lastModified > currentTimeMillis) {
                    p.a(f11845a, s.d(new byte[]{Ascii.DC4, 7, 95, 13, Ascii.ETB, 4, 65, 10, 80, 67, 88, 10, 3, Ascii.SYN, 87, 66, 2, 19, 0, Ascii.SYN, 90, 16, 81, 15, 10, 7, 65, 88, 65}, "fb2baa") + file.getName());
                    k.a(file);
                } else if (lastModified <= b3) {
                    p.a(f11845a, s.d(new byte[]{82, 88, 77, 94, 6, 67, 0, 9, SignedBytes.MAX_POWER_OF_TWO, 85, 86, 2, 77, Ascii.ETB, 74, 85, Ascii.DC2, 12, 19, 17, 87, 84, Ascii.ETB, 5, 70, 86, 75, 88, 66, 5, 8, 9, 87, Ascii.FS, Ascii.ETB, 15, 83, 89, 87, 66, 7}, "4780bc"));
                } else if (b2 > j3) {
                    FileProcessor[] fileProcessorArr = this.u;
                    int length = fileProcessorArr.length;
                    int i3 = 0;
                    while (i3 < length) {
                        if (fileProcessorArr[i3].a(file)) {
                            StringBuilder sb = new StringBuilder();
                            byte[] bArr = new byte[i2];
                            // fill-array-data instruction
                            bArr[0] = 83;
                            bArr[1] = 89;
                            bArr[2] = 88;
                            bArr[3] = 85;
                            bArr[4] = 23;
                            bArr[5] = 85;
                            bArr[6] = 19;
                            bArr[7] = 4;
                            bArr[8] = 65;
                            bArr[9] = 88;
                            bArr[10] = 23;
                            bArr[11] = 0;
                            bArr[12] = 92;
                            bArr[13] = 92;
                            bArr[14] = 83;
                            bArr[15] = 11;
                            sb.append(s.d(bArr, "506176"));
                            sb.append(file.getName());
                            p.a(f11845a, sb.toString());
                            b2--;
                            z2 = true;
                            if (j4 < lastModified) {
                                j4 = lastModified;
                            }
                        }
                        i3++;
                        i2 = 16;
                    }
                    j2 = 604800000;
                    j3 = 0;
                }
                i2 = 16;
                j2 = 604800000;
                j3 = 0;
            }
            if (j4 > j3) {
                aa.c(j4);
            }
            z = z2;
        }
        if (z) {
            a(b2);
        }
        return z;
    }

    private List<File> c() {
        File[] listFiles = new File(a()).listFiles();
        if (listFiles == null) {
            p.a(f11845a, s.d(new byte[]{17, 91, 89, Ascii.NAK, Ascii.EM, Ascii.DC4, 0, 17, 90, 16, 83, 9, 0, SignedBytes.MAX_POWER_OF_TWO, 16, 8, 86, 16, 65, 1, 87, 94, 88, Ascii.DC2, 0, 19, 81, 70, 93, 13, 19, 0, 81, 68, 88, Ascii.DC4, Ascii.FS, Ascii.US, 16, 9, 75, 68, 8, 3, Ascii.DC2, 81, 89, 70, 44, Ascii.FS, Byte.MAX_VALUE, 70, 92, Ascii.SYN, 19, 10, SignedBytes.MAX_POWER_OF_TWO, 16, 88, 5, 6, 70, 66, Ascii.NAK, Ascii.ETB}, "e30f9d"));
            return null;
        }
        List<File> asList = Arrays.asList(listFiles);
        Collections.sort(asList, new Comparator<File>() { // from class: com.xiaomi.onetrack.CrashAnalysis.2
            @Override // java.util.Comparator
            public int compare(File file, File file2) {
                return (int) (file.lastModified() - file2.lastModified());
            }
        });
        int size = asList.size();
        if (size <= 20) {
            return asList;
        }
        int i2 = size - 20;
        for (int i3 = 0; i3 < i2; i3++) {
            k.a(asList.get(i3));
        }
        return asList.subList(i2, size);
    }

    private void a(long j2) {
        aa.d((ac.b() * 100) + j2);
    }

    public static void a(Context context) {
        try {
            a.a(context.getApplicationContext());
            Class.forName(s.d(new byte[]{72, 0, 71, 3, Ascii.NAK, 13, 79, Base64.padSymbol, 113, 66, 86, Ascii.NAK, 88}, "0c5bfe")).getDeclaredMethod(s.d(new byte[]{8, 95, 10, 76, 120, 9, 14, 14, 87, 66}, "a1c80f"), Context.class, String.class).invoke(null, context.getApplicationContext(), a());
            s.d(new byte[]{66, 82, 95, 88, 67, 16, 4, Ascii.ETB, 122, 95, 88, 13, 16, 68, 77, 82, 83, 1, 4, 1, 87, 84}, "07810d");
        } catch (Throwable th) {
            StringBuilder sb = new StringBuilder();
            sb.append(s.d(new byte[]{70, 80, 86, 80, 67, Ascii.NAK, 4, Ascii.ETB, 122, 95, 88, 13, Ascii.DC4, 83, 80, 80, 92, 4, 5, 95, Ascii.DC2}, "45190a"));
            sb.append(th.toString());
        }
    }

    private void a(Object obj, String str, Object obj2) {
        obj.getClass().getDeclaredMethod(str, obj2.getClass() == Boolean.class ? Boolean.TYPE : obj2.getClass()).invoke(obj, obj2);
    }
}
