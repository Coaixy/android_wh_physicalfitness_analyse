package com.xiaomi.onetrack.c;

import android.os.Handler;
import android.os.HandlerThread;
import android.text.TextUtils;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.Closeable;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class l {
    private static volatile l f;
    private Handler h;
    private static final String c = ijiami_1011.s.s.s.d(new byte[]{96, Ascii.US, 17, 76, 1, 8, 40, 8, 66, 115, 86, 5, 91, 3, 47, 89, 10, 4, 6, 0, SignedBytes.MAX_POWER_OF_TWO}, "3fb8de");
    private static final String d = ijiami_1011.s.s.s.d(new byte[]{Ascii.NAK, SignedBytes.MAX_POWER_OF_TWO, 17, SignedBytes.MAX_POWER_OF_TWO, 82, 91, 8, 8, 66, 111, 84, 7, 5, 81, 7}, "f9b476");
    private static String e = ijiami_1011.s.s.s.d(new byte[]{65, 75, Ascii.ETB, 76, 87, 88, 8, 8, 66, 111, 84, 7, 81, 90, 1, 103, Ascii.ETB, 70}, "22d825");

    /* renamed from: a, reason: collision with root package name */
    public static final String f11943a = ijiami_1011.s.s.s.d(new byte[]{86, 66, 92, 90, 76, 121, 0, 8, 87}, "349487");
    public static final String b = ijiami_1011.s.s.s.d(new byte[]{83, 82, 69, 87}, "731674");
    private static String g = ijiami_1011.s.s.s.d(new byte[]{68, 26, SignedBytes.MAX_POWER_OF_TWO, SignedBytes.MAX_POWER_OF_TWO, 86, 92, 62, 12, 95, SignedBytes.MAX_POWER_OF_TWO, 104, 5, 86, 0, 91, 81, 108, 92, 0, 11, 83, 87, 82, Ascii.DC4}, "7c3431");

    private l() {
        try {
            HandlerThread handlerThread = new HandlerThread(g);
            handlerThread.start();
            this.h = new Handler(handlerThread.getLooper());
        } catch (Throwable th) {
            com.xiaomi.onetrack.util.p.b(ijiami_1011.s.s.s.d(new byte[]{106, 75, 17, 66, 87, 90, 40, 8, 66, 115, 86, 5, 81, 87, 47, 87, 92, 86, 6, 0, SignedBytes.MAX_POWER_OF_TWO}, "92b627"), ijiami_1011.s.s.s.d(new byte[]{97, 77, Ascii.DC2, 66, 87, 90, 40, 8, 66, 115, 86, 5, 90, 81, 44, 87, 92, 86, 6, 0, SignedBytes.MAX_POWER_OF_TWO, 16, 94, 8, 91, SignedBytes.MAX_POWER_OF_TWO, 65, 98, 90, 69, 14, Ascii.DC2, 83, 82, 91, 3, 8, Ascii.DC4}, "24a627") + th.getMessage());
        }
    }

    public static l a() {
        if (f == null) {
            b();
        }
        return f;
    }

    public static synchronized List<JSONObject> b(String str) {
        BufferedReader bufferedReader;
        ArrayList arrayList;
        File file;
        FileReader fileReader;
        synchronized (l.class) {
            FileReader fileReader2 = null;
            try {
                try {
                    file = new File(c(), String.format(e, str));
                } catch (Throwable th) {
                    th = th;
                    bufferedReader = null;
                }
            } catch (Exception e2) {
                e = e2;
                bufferedReader = null;
                arrayList = null;
            }
            if (!file.exists()) {
                com.xiaomi.onetrack.util.m.a((Closeable) null);
                com.xiaomi.onetrack.util.m.a((Closeable) null);
                return null;
            }
            ArrayList arrayList2 = new ArrayList();
            try {
                FileReader fileReader3 = new FileReader(file);
                try {
                    bufferedReader = new BufferedReader(fileReader3);
                    while (true) {
                        try {
                            String readLine = bufferedReader.readLine();
                            if (readLine == null) {
                                break;
                            }
                            arrayList2.add(new JSONObject(c.a(com.xiaomi.onetrack.d.c.a(readLine))));
                        } catch (Exception e3) {
                            fileReader = fileReader3;
                            arrayList = arrayList2;
                            e = e3;
                            fileReader2 = fileReader;
                            try {
                                com.xiaomi.onetrack.util.p.b(c, ijiami_1011.s.s.s.d(new byte[]{82, Ascii.DC2, 86, Ascii.SYN, 94, 4, Ascii.NAK, 38, 83, 83, 95, 3, 117, 7, 67, 87, Ascii.EM, 4, 19, Ascii.ETB, 93, 66, 13, 70}, "1f769a") + e.toString());
                                e.printStackTrace();
                                com.xiaomi.onetrack.util.m.a(bufferedReader);
                                com.xiaomi.onetrack.util.m.a(fileReader2);
                                arrayList2 = arrayList;
                                return arrayList2;
                            } catch (Throwable th2) {
                                th = th2;
                                com.xiaomi.onetrack.util.m.a(bufferedReader);
                                com.xiaomi.onetrack.util.m.a(fileReader2);
                                throw th;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            fileReader2 = fileReader3;
                            com.xiaomi.onetrack.util.m.a(bufferedReader);
                            com.xiaomi.onetrack.util.m.a(fileReader2);
                            throw th;
                        }
                    }
                    com.xiaomi.onetrack.util.m.a(bufferedReader);
                    com.xiaomi.onetrack.util.m.a(fileReader3);
                } catch (Exception e4) {
                    fileReader = fileReader3;
                    arrayList = arrayList2;
                    e = e4;
                    bufferedReader = null;
                } catch (Throwable th4) {
                    th = th4;
                    bufferedReader = null;
                }
            } catch (Exception e5) {
                arrayList = arrayList2;
                e = e5;
                bufferedReader = null;
            }
            return arrayList2;
        }
    }

    private static String c() {
        return com.xiaomi.onetrack.f.a.a().getFilesDir().getAbsolutePath() + File.separator + d;
    }

    public static void b() {
        if (f == null) {
            synchronized (l.class) {
                try {
                    if (f == null) {
                        f = new l();
                    }
                } finally {
                }
            }
        }
    }

    public synchronized void c(String str) {
        if (this.h != null && !TextUtils.isEmpty(str)) {
            this.h.post(new n(this, str));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void b(String str, String str2, String str3) {
        BufferedWriter bufferedWriter;
        FileWriter fileWriter = null;
        try {
            File file = new File(c(), String.format(e, str));
            if (!file.exists()) {
                if (!file.getParentFile().exists()) {
                    new File(file.getParentFile().getAbsolutePath()).mkdirs();
                }
                file.createNewFile();
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(f11943a, str2);
            jSONObject.put(b, str3);
            byte[] a2 = c.a(jSONObject.toString());
            FileWriter fileWriter2 = new FileWriter(file, true);
            try {
                bufferedWriter = new BufferedWriter(fileWriter2);
                try {
                    bufferedWriter.write(com.xiaomi.onetrack.d.c.a(a2));
                    bufferedWriter.newLine();
                } catch (Throwable th) {
                    th = th;
                    fileWriter = fileWriter2;
                    try {
                        com.xiaomi.onetrack.util.p.b(c, ijiami_1011.s.s.s.d(new byte[]{Ascii.DC2, 72, SignedBytes.MAX_POWER_OF_TWO, 16, 83, 9, 8, 8, 66, 16, 83, 9, 50, 80, 69, 1, 114, 5, Ascii.NAK, 4, Ascii.DC2, 85, 69, Ascii.DC4, 14, 67, 9, 68}, "a13d6d") + th.getMessage());
                        fileWriter2 = fileWriter;
                    } finally {
                        com.xiaomi.onetrack.util.m.a(bufferedWriter);
                        com.xiaomi.onetrack.util.m.a(fileWriter);
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                bufferedWriter = null;
            }
        } catch (Throwable th3) {
            th = th3;
            bufferedWriter = null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x003d, code lost:
    
        r0[r1].delete();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public synchronized void a(java.lang.String r4) {
        /*
            r3 = this;
            monitor-enter(r3)
            java.io.File r0 = new java.io.File     // Catch: java.lang.Throwable -> L43 java.lang.Exception -> L45
            java.lang.String r1 = c()     // Catch: java.lang.Throwable -> L43 java.lang.Exception -> L45
            r0.<init>(r1)     // Catch: java.lang.Throwable -> L43 java.lang.Exception -> L45
            boolean r1 = r0.exists()     // Catch: java.lang.Throwable -> L43 java.lang.Exception -> L45
            if (r1 == 0) goto L4a
            boolean r1 = r0.isDirectory()     // Catch: java.lang.Throwable -> L43 java.lang.Exception -> L45
            if (r1 != 0) goto L17
            goto L4a
        L17:
            java.lang.String r1 = com.xiaomi.onetrack.c.l.e     // Catch: java.lang.Throwable -> L43 java.lang.Exception -> L45
            java.lang.Object[] r4 = new java.lang.Object[]{r4}     // Catch: java.lang.Throwable -> L43 java.lang.Exception -> L45
            java.lang.String r4 = java.lang.String.format(r1, r4)     // Catch: java.lang.Throwable -> L43 java.lang.Exception -> L45
            java.io.File[] r0 = r0.listFiles()     // Catch: java.lang.Throwable -> L43 java.lang.Exception -> L45
            r1 = 0
        L26:
            int r2 = r0.length     // Catch: java.lang.Throwable -> L43 java.lang.Exception -> L45
            if (r1 >= r2) goto L71
            r2 = r0[r1]     // Catch: java.lang.Throwable -> L43 java.lang.Exception -> L45
            boolean r2 = r2.isFile()     // Catch: java.lang.Throwable -> L43 java.lang.Exception -> L45
            if (r2 == 0) goto L47
            r2 = r0[r1]     // Catch: java.lang.Throwable -> L43 java.lang.Exception -> L45
            java.lang.String r2 = r2.getName()     // Catch: java.lang.Throwable -> L43 java.lang.Exception -> L45
            boolean r2 = r2.equalsIgnoreCase(r4)     // Catch: java.lang.Throwable -> L43 java.lang.Exception -> L45
            if (r2 == 0) goto L47
            r4 = r0[r1]     // Catch: java.lang.Throwable -> L43 java.lang.Exception -> L45
            r4.delete()     // Catch: java.lang.Throwable -> L43 java.lang.Exception -> L45
            goto L71
        L43:
            r4 = move-exception
            goto L73
        L45:
            r4 = move-exception
            goto L4c
        L47:
            int r1 = r1 + 1
            goto L26
        L4a:
            monitor-exit(r3)
            return
        L4c:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L43
            r0.<init>()     // Catch: java.lang.Throwable -> L43
            r1 = 37
            byte[] r1 = new byte[r1]     // Catch: java.lang.Throwable -> L43
            r1 = {x0076: FILL_ARRAY_DATA , data: [16, 26, 64, 64, 7, 8, 8, 8, 66, 16, 69, 3, 14, 12, 69, 81, 45, 7, 18, 10, 94, 85, 67, 3, 38, 21, 86, 90, 22, 69, 4, 23, 64, 95, 69, 92, 67} // fill-array     // Catch: java.lang.Throwable -> L43
            java.lang.String r2 = "cc34be"
            java.lang.String r1 = ijiami_1011.s.s.s.d(r1, r2)     // Catch: java.lang.Throwable -> L43
            r0.append(r1)     // Catch: java.lang.Throwable -> L43
            java.lang.String r4 = r4.toString()     // Catch: java.lang.Throwable -> L43
            r0.append(r4)     // Catch: java.lang.Throwable -> L43
            java.lang.String r4 = r0.toString()     // Catch: java.lang.Throwable -> L43
            java.lang.String r0 = com.xiaomi.onetrack.c.l.c     // Catch: java.lang.Throwable -> L43
            com.xiaomi.onetrack.util.p.b(r0, r4)     // Catch: java.lang.Throwable -> L43
        L71:
            monitor-exit(r3)
            return
        L73:
            monitor-exit(r3)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xiaomi.onetrack.c.l.a(java.lang.String):void");
    }

    public void a(String str, String str2, String str3) {
        if (this.h == null || TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        this.h.post(new m(this, str, str2, str3));
    }
}
