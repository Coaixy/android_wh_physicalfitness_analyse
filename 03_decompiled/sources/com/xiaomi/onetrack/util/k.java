package com.xiaomi.onetrack.util;

import android.text.TextUtils;
import android.util.LruCache;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.Closeable;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class k {

    /* renamed from: a, reason: collision with root package name */
    private static final String f11986a = ijiami_1011.s.s.s.d(new byte[]{117, 95, 8, 7, 102, 76, 8, 9}, "36db38");
    private static final String b = ijiami_1011.s.s.s.d(new byte[]{91, 13, 81, 65, Ascii.ETB, 88, 2, 14}, "4c45e9");
    private static final String c = ijiami_1011.s.s.s.d(new byte[]{SignedBytes.MAX_POWER_OF_TWO, 95, 9, 91, 68, SignedBytes.MAX_POWER_OF_TWO, 14, 11, 87}, "40d974");
    private static LruCache<String, a> d = new l(1048576);

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        public String f11987a;

        private a() {
        }

        public /* synthetic */ a(l lVar) {
            this();
        }
    }

    public static String a() {
        return c(c);
    }

    private static String b() {
        return c(b);
    }

    private static String c(String str) {
        String str2 = com.xiaomi.onetrack.f.a.a().getFilesDir().getAbsolutePath() + File.separator + str;
        File file = new File(str2);
        if (!file.exists()) {
            try {
                file.mkdirs();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return str2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v4, types: [com.xiaomi.onetrack.util.l] */
    /* JADX WARN: Type inference failed for: r1v6, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r1v8 */
    public static String a(String str) {
        BufferedReader bufferedReader;
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        a aVar = d.get(str);
        if (aVar != null) {
            return aVar.f11987a;
        }
        ?? r1 = 0;
        BufferedReader bufferedReader2 = null;
        try {
            try {
                File file = new File(b(), str);
                StringBuilder sb = new StringBuilder();
                if (file.exists()) {
                    bufferedReader = new BufferedReader(new FileReader(file));
                    while (true) {
                        try {
                            String readLine = bufferedReader.readLine();
                            if (readLine == null) {
                                break;
                            }
                            sb.append(readLine);
                        } catch (Exception e) {
                            e = e;
                            r1 = bufferedReader;
                            p.c(f11986a, ijiami_1011.s.s.s.d(new byte[]{5, 81, 66, 68, 4, 19, 19, 10, SignedBytes.MAX_POWER_OF_TWO, 10}, "b46daa") + e.toString());
                            m.a((Closeable) r1);
                            return "";
                        } catch (Throwable th) {
                            th = th;
                            bufferedReader2 = bufferedReader;
                            m.a(bufferedReader2);
                            throw th;
                        }
                    }
                } else {
                    bufferedReader = null;
                }
                String sb2 = sb.toString();
                a aVar2 = new a(r1);
                aVar2.f11987a = sb2;
                d.put(str, aVar2);
                m.a(bufferedReader);
                return sb2;
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Exception e2) {
            e = e2;
        }
    }

    public static void b(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            d.remove(str);
            File file = new File(b(), str);
            if (file.exists() && file.isFile()) {
                file.delete();
            }
        } catch (Exception e) {
            p.c(f11986a, ijiami_1011.s.s.s.d(new byte[]{6, 89, 93, 5, 65, 70, 4, Ascii.ETB, SignedBytes.MAX_POWER_OF_TWO, 95, 69, 92}, "e58d3f") + e.toString());
        }
    }

    /* JADX WARN: Not initialized variable reg: 3, insn: 0x0033: MOVE (r1 I:??[OBJECT, ARRAY]) = (r3 I:??[OBJECT, ARRAY]), block:B:33:0x0033 */
    public static String a(String str, int i) {
        BufferedReader bufferedReader;
        Closeable closeable;
        Closeable closeable2 = null;
        try {
            try {
                File file = new File(str);
                StringBuilder sb = new StringBuilder();
                if (file.exists()) {
                    bufferedReader = new BufferedReader(new FileReader(file));
                    do {
                        try {
                            String readLine = bufferedReader.readLine();
                            if (readLine == null) {
                                break;
                            }
                            sb.append(readLine);
                            sb.append("\n");
                        } catch (Exception e) {
                            e = e;
                            p.c(f11986a, ijiami_1011.s.s.s.d(new byte[]{1, 93, 77, 16, 82, 65, 19, 10, SignedBytes.MAX_POWER_OF_TWO, 10}, "f89073") + e.toString());
                            m.a(bufferedReader);
                            return null;
                        }
                    } while (sb.length() <= i);
                } else {
                    bufferedReader = null;
                }
                if (sb.length() > i) {
                    String substring = sb.substring(0, i - 1);
                    m.a(bufferedReader);
                    return substring;
                }
                String sb2 = sb.toString();
                m.a(bufferedReader);
                return sb2;
            } catch (Throwable th) {
                th = th;
                closeable2 = closeable;
                m.a(closeable2);
                throw th;
            }
        } catch (Exception e2) {
            e = e2;
            bufferedReader = null;
        } catch (Throwable th2) {
            th = th2;
            m.a(closeable2);
            throw th;
        }
    }

    public static void a(File file) {
        try {
            if (file.exists() && file.isFile()) {
                file.delete();
            }
        } catch (Exception e) {
            p.c(f11986a, ijiami_1011.s.s.s.d(new byte[]{3, 86, 10, 91, 4, 7, 65, 17, 93, 16, 69, 3, 8, 88, Ascii.NAK, 82, 65, 5, 8, 9, 87, 10, Ascii.ETB}, "e7c7ac") + file.getName() + ijiami_1011.s.s.s.d(new byte[]{Ascii.FS}, "08b784") + e.toString());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [com.xiaomi.onetrack.util.l] */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8 */
    public static void a(String str, String str2) {
        Throwable th;
        BufferedWriter bufferedWriter;
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        ?? r1 = 0;
        r1 = 0;
        try {
            try {
                a aVar = new a(r1);
                aVar.f11987a = str2;
                d.put(str, aVar);
                String b2 = b();
                File file = new File(b2);
                if (!file.exists()) {
                    file.mkdirs();
                }
                File file2 = new File(b2, str);
                if (!file2.exists()) {
                    file2.createNewFile();
                }
                bufferedWriter = new BufferedWriter(new FileWriter(file2), 1024);
            } catch (Exception e) {
                e = e;
            }
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            bufferedWriter.write(str2);
            bufferedWriter.flush();
        } catch (Exception e2) {
            r1 = bufferedWriter;
            e = e2;
            String str3 = f11986a;
            try {
                StringBuilder sb = new StringBuilder();
                sb.append(ijiami_1011.s.s.s.d(new byte[]{68, 71, 68, Ascii.ETB, 83, 68, 19, 10, SignedBytes.MAX_POWER_OF_TWO, 10}, "420766"));
                sb.append(e.toString());
                p.c(str3, sb.toString());
                bufferedWriter = r1;
                m.a(bufferedWriter);
            } catch (Throwable th3) {
                th = th3;
                m.a((Closeable) r1);
                throw th;
            }
        } catch (Throwable th4) {
            th = th4;
            r1 = bufferedWriter;
            m.a((Closeable) r1);
            throw th;
        }
        m.a(bufferedWriter);
    }
}
