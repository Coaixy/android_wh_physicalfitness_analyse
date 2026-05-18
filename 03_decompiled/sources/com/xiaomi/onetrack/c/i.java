package com.xiaomi.onetrack.c;

import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class i {

    /* renamed from: a, reason: collision with root package name */
    public static final long f11940a = 0;
    public static final long b = 1;
    public static final long c = 2;
    private static final String f = ijiami_1011.s.s.s.d(new byte[]{124, 4, 67, 67, 95, 69, 10, 36, 81, 83, 82, Ascii.NAK, 65, 44, 86, 90, 81, 80, 4, Ascii.ETB}, "2a7407");
    private static final String g = ijiami_1011.s.s.s.d(new byte[]{10, 6, 76, 17, 93, 19, 10, 36, 81, 83, 82, Ascii.NAK, Ascii.ETB}, "dc8f2a");
    private static String h = ijiami_1011.s.s.s.d(new byte[]{94, 89, 82, Ascii.NAK, 67, 4, 2, 14, 109, 94, 82, Ascii.DC2, 80, 84, 84, 4, 66, Ascii.SYN, 62, SignedBytes.MAX_POWER_OF_TWO, 65}, "177a1e");
    public static final String d = ijiami_1011.s.s.s.d(new byte[]{85, Ascii.ETB, 4, 13, 66, 122, 0, 8, 87}, "0aac64");
    public static final String e = ijiami_1011.s.s.s.d(new byte[]{93, 86, 66, 0}, "976ac8");
    private static SimpleDateFormat i = new SimpleDateFormat(ijiami_1011.s.s.s.d(new byte[]{76, 74, Ascii.GS, 77, 40, 121, 5, 1}, "53d4e4"));
    private static boolean j = false;
    private static volatile boolean k = true;
    private static volatile boolean l = false;

    public static synchronized void a(com.xiaomi.onetrack.api.j jVar) {
        synchronized (i.class) {
            if (d()) {
                if (jVar != null && b()) {
                    l = true;
                    com.xiaomi.onetrack.util.i.a(new k(jVar));
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00ae A[Catch: all -> 0x005c, TryCatch #5 {all -> 0x005c, blocks: (B:4:0x0004, B:10:0x002b, B:21:0x0055, B:22:0x00a6, B:24:0x00ae, B:25:0x00bb, B:27:0x00c1, B:40:0x00c6, B:41:0x00cc, B:34:0x0078, B:37:0x00a0), top: B:3:0x0004 }] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00c1 A[Catch: all -> 0x005c, TRY_LEAVE, TryCatch #5 {all -> 0x005c, blocks: (B:4:0x0004, B:10:0x002b, B:21:0x0055, B:22:0x00a6, B:24:0x00ae, B:25:0x00bb, B:27:0x00c1, B:40:0x00c6, B:41:0x00cc, B:34:0x0078, B:37:0x00a0), top: B:3:0x0004 }] */
    /* JADX WARN: Type inference failed for: r2v7, types: [java.util.List] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static synchronized java.util.List<org.json.JSONObject> c() {
        /*
            r0 = 1
            java.lang.Class<com.xiaomi.onetrack.c.i> r1 = com.xiaomi.onetrack.c.i.class
            monitor-enter(r1)
            java.text.SimpleDateFormat r2 = com.xiaomi.onetrack.c.i.i     // Catch: java.lang.Throwable -> L5c
            java.util.Date r3 = new java.util.Date     // Catch: java.lang.Throwable -> L5c
            r3.<init>()     // Catch: java.lang.Throwable -> L5c
            java.lang.String r2 = r2.format(r3)     // Catch: java.lang.Throwable -> L5c
            java.lang.String r3 = com.xiaomi.onetrack.c.i.h     // Catch: java.lang.Throwable -> L5c
            java.lang.Object[] r2 = new java.lang.Object[]{r2}     // Catch: java.lang.Throwable -> L5c
            java.lang.String r2 = java.lang.String.format(r3, r2)     // Catch: java.lang.Throwable -> L5c
            java.io.File r3 = new java.io.File     // Catch: java.lang.Throwable -> L5c
            java.lang.String r4 = e()     // Catch: java.lang.Throwable -> L5c
            r3.<init>(r4, r2)     // Catch: java.lang.Throwable -> L5c
            boolean r2 = r3.exists()     // Catch: java.lang.Throwable -> L5c
            r4 = 0
            if (r2 != 0) goto L2b
            monitor-exit(r1)
            return r4
        L2b:
            java.util.ArrayList r2 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L5c
            r2.<init>()     // Catch: java.lang.Throwable -> L5c
            java.io.FileReader r5 = new java.io.FileReader     // Catch: java.lang.Throwable -> L70 java.lang.Exception -> L72
            r5.<init>(r3)     // Catch: java.lang.Throwable -> L70 java.lang.Exception -> L72
            java.io.BufferedReader r3 = new java.io.BufferedReader     // Catch: java.lang.Throwable -> L66 java.lang.Exception -> L68
            r3.<init>(r5)     // Catch: java.lang.Throwable -> L66 java.lang.Exception -> L68
        L3a:
            java.lang.String r4 = r3.readLine()     // Catch: java.lang.Throwable -> L51 java.lang.Exception -> L53
            if (r4 == 0) goto L55
            byte[] r4 = com.xiaomi.onetrack.d.c.a(r4)     // Catch: java.lang.Throwable -> L51 java.lang.Exception -> L53
            java.lang.String r4 = com.xiaomi.onetrack.c.c.a(r4)     // Catch: java.lang.Throwable -> L51 java.lang.Exception -> L53
            org.json.JSONObject r6 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L51 java.lang.Exception -> L53
            r6.<init>(r4)     // Catch: java.lang.Throwable -> L51 java.lang.Exception -> L53
            r2.add(r6)     // Catch: java.lang.Throwable -> L51 java.lang.Exception -> L53
            goto L3a
        L51:
            r0 = move-exception
            goto L5f
        L53:
            r4 = move-exception
            goto L62
        L55:
            com.xiaomi.onetrack.util.m.a(r3)     // Catch: java.lang.Throwable -> L5c
            com.xiaomi.onetrack.util.m.a(r5)     // Catch: java.lang.Throwable -> L5c
            goto La6
        L5c:
            r0 = move-exception
            goto Lcd
        L5f:
            r4 = r5
            goto Lc6
        L62:
            r10 = r5
            r5 = r4
        L64:
            r4 = r10
            goto L78
        L66:
            r0 = move-exception
            goto L6a
        L68:
            r3 = move-exception
            goto L6c
        L6a:
            r3 = r4
            goto L5f
        L6c:
            r10 = r5
            r5 = r3
            r3 = r4
            goto L64
        L70:
            r0 = move-exception
            goto L74
        L72:
            r3 = move-exception
            goto L76
        L74:
            r3 = r4
            goto Lc6
        L76:
            r5 = r3
            r3 = r4
        L78:
            java.lang.String r6 = com.xiaomi.onetrack.c.i.f     // Catch: java.lang.Throwable -> L5c
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Lc5
            r7.<init>()     // Catch: java.lang.Throwable -> Lc5
            r8 = 24
            byte[] r8 = new byte[r8]     // Catch: java.lang.Throwable -> Lc5
            r8 = {x00d0: FILL_ARRAY_DATA , data: [80, 77, 85, 20, 1, 1, 21, 38, 83, 83, 95, 3, 119, 88, 64, 85, 70, 1, 19, 23, 93, 66, 13, 70} // fill-array     // Catch: java.lang.Throwable -> Lc5
            java.lang.String r9 = "3944fd"
            java.lang.String r8 = ijiami_1011.s.s.s.d(r8, r9)     // Catch: java.lang.Throwable -> Lc5
            r7.append(r8)     // Catch: java.lang.Throwable -> Lc5
            java.lang.String r8 = r5.toString()     // Catch: java.lang.Throwable -> Lc5
            r7.append(r8)     // Catch: java.lang.Throwable -> Lc5
            java.lang.String r7 = r7.toString()     // Catch: java.lang.Throwable -> Lc5
            com.xiaomi.onetrack.util.p.b(r6, r7)     // Catch: java.lang.Throwable -> Lc5
            r5.printStackTrace()     // Catch: java.lang.Throwable -> Lc5
            com.xiaomi.onetrack.util.m.a(r3)     // Catch: java.lang.Throwable -> L5c
            com.xiaomi.onetrack.util.m.a(r4)     // Catch: java.lang.Throwable -> L5c
        La6:
            int r3 = r2.size()     // Catch: java.lang.Throwable -> L5c
            r4 = 200(0xc8, float:2.8E-43)
            if (r3 <= r4) goto Lbb
            int r3 = r2.size()     // Catch: java.lang.Throwable -> L5c
            int r3 = r3 - r4
            int r4 = r2.size()     // Catch: java.lang.Throwable -> L5c
            java.util.List r2 = r2.subList(r3, r4)     // Catch: java.lang.Throwable -> L5c
        Lbb:
            int r3 = r2.size()     // Catch: java.lang.Throwable -> L5c
            if (r3 <= 0) goto Lc3
            com.xiaomi.onetrack.c.i.k = r0     // Catch: java.lang.Throwable -> L5c
        Lc3:
            monitor-exit(r1)
            return r2
        Lc5:
            r0 = move-exception
        Lc6:
            com.xiaomi.onetrack.util.m.a(r3)     // Catch: java.lang.Throwable -> L5c
            com.xiaomi.onetrack.util.m.a(r4)     // Catch: java.lang.Throwable -> L5c
            throw r0     // Catch: java.lang.Throwable -> L5c
        Lcd:
            monitor-exit(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xiaomi.onetrack.c.i.c():java.util.List");
    }

    public static boolean d() {
        return !l && k;
    }

    private static String e() {
        return com.xiaomi.onetrack.f.a.a().getFilesDir().getAbsolutePath() + File.separator + g;
    }

    public static void a(String str, String str2) {
        com.xiaomi.onetrack.util.i.a(new j(str, str2));
    }

    public static void b(boolean z) {
        File file = new File(com.xiaomi.onetrack.f.a.a().getFilesDir(), ijiami_1011.s.s.s.d(new byte[]{Ascii.FS, 92, Ascii.NAK, 59, 13, 1, Ascii.NAK, 58, 83, 92, 91, 9, 69, 86, 5}, "23adcd"));
        File file2 = new File(com.xiaomi.onetrack.f.a.a().getFilesDir(), ijiami_1011.s.s.s.d(new byte[]{74, 14, 66, 108, 11, 86, Ascii.NAK, 58, 86, 89, 68, 7, 8, 13, 89, 68, 0, 87}, "da63e3"));
        try {
            if (z) {
                file.createNewFile();
                if (file2.exists()) {
                    file2.delete();
                }
            } else {
                file2.createNewFile();
                if (file.exists()) {
                    file.delete();
                }
            }
        } catch (IOException e2) {
            com.xiaomi.onetrack.util.p.b(f, ijiami_1011.s.s.s.d(new byte[]{16, 82, 17, 44, 93, 65, Ascii.SYN, 10, SignedBytes.MAX_POWER_OF_TWO, 91, 118, 5, 0, 82, Ascii.SYN, 17, 107, 65, 0, 17, 87, 117, 89, 7, 1, 91, 0, 6, 2, Ascii.NAK}, "c7eb85") + z + ijiami_1011.s.s.s.d(new byte[]{80, 84, 81, 89, 7, 82, 65}, "6585b6"), e2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static synchronized void c(String str, String str2) {
        BufferedWriter bufferedWriter;
        FileWriter fileWriter;
        synchronized (i.class) {
            File file = new File(e(), String.format(h, i.format(new Date())));
            FileWriter fileWriter2 = null;
            try {
                if (!file.exists()) {
                    if (!file.getParentFile().exists()) {
                        new File(file.getParentFile().getAbsolutePath()).mkdirs();
                    }
                    file.createNewFile();
                }
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(d, str);
                jSONObject.put(e, str2);
                byte[] a2 = c.a(jSONObject.toString());
                fileWriter = new FileWriter(file, true);
                try {
                    bufferedWriter = new BufferedWriter(fileWriter);
                    try {
                        bufferedWriter.write(com.xiaomi.onetrack.d.c.a(a2));
                        bufferedWriter.newLine();
                        k = true;
                    } catch (Exception e2) {
                        e = e2;
                        fileWriter2 = fileWriter;
                        try {
                            com.xiaomi.onetrack.util.p.b(f, ijiami_1011.s.s.s.d(new byte[]{0, 17, 3, Ascii.NAK, 0, 10, 50, 4, 68, 85, 115, 7, Ascii.ETB, 4, 66, 80, Ascii.SYN, Ascii.ETB, 14, Ascii.ETB, 8, 16}, "ceb5de") + e.toString());
                            e.printStackTrace();
                            fileWriter = fileWriter2;
                            com.xiaomi.onetrack.util.m.a(bufferedWriter);
                            com.xiaomi.onetrack.util.m.a(fileWriter);
                        } catch (Throwable th) {
                            th = th;
                            com.xiaomi.onetrack.util.m.a(bufferedWriter);
                            com.xiaomi.onetrack.util.m.a(fileWriter2);
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        fileWriter2 = fileWriter;
                        com.xiaomi.onetrack.util.m.a(bufferedWriter);
                        com.xiaomi.onetrack.util.m.a(fileWriter2);
                        throw th;
                    }
                } catch (Exception e3) {
                    e = e3;
                    bufferedWriter = null;
                } catch (Throwable th3) {
                    th = th3;
                    bufferedWriter = null;
                }
            } catch (Exception e4) {
                e = e4;
                bufferedWriter = null;
            } catch (Throwable th4) {
                th = th4;
                bufferedWriter = null;
            }
            com.xiaomi.onetrack.util.m.a(bufferedWriter);
            com.xiaomi.onetrack.util.m.a(fileWriter);
        }
    }

    public static void a(boolean z) {
        j = z;
    }

    public static boolean b() {
        return !new File(com.xiaomi.onetrack.f.a.a().getFilesDir(), ijiami_1011.s.s.s.d(new byte[]{79, 90, Ascii.ETB, 104, 90, 86, Ascii.NAK, 58, 86, 89, 68, 7, 13, 89, 12, SignedBytes.MAX_POWER_OF_TWO, 81, 87}, "a5c743")).exists();
    }

    public static synchronized void c(boolean z) {
        File file;
        synchronized (i.class) {
            try {
                try {
                    file = new File(e());
                } catch (Exception e2) {
                    com.xiaomi.onetrack.util.p.b(f, ijiami_1011.s.s.s.d(new byte[]{0, 68, 88, 19, 17, 86, 12, 10, 68, 85, 120, 4, 16, 95, 85, 86, Ascii.ETB, 86, 36, 19, 87, 94, 67, 70, 6, 66, 75, 92, 17, 9, 65}, "c093c3") + e2.toString());
                    e2.printStackTrace();
                }
                if (file.exists() && file.isDirectory()) {
                    String format = String.format(h, i.format(new Date()));
                    File[] listFiles = file.listFiles();
                    for (int i2 = 0; i2 < listFiles.length; i2++) {
                        if (listFiles[i2].isFile() && (z || !listFiles[i2].getName().equalsIgnoreCase(format))) {
                            listFiles[i2].delete();
                        }
                    }
                    if (file.listFiles().length == 0) {
                        k = false;
                    }
                    return;
                }
                k = false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static boolean a() {
        return j;
    }
}
