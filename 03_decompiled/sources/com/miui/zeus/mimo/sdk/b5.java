package com.miui.zeus.mimo.sdk;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import com.miui.zeus.mimo.sdk.diagnosis.DiagnosisStep;
import com.miui.zeus.mimo.sdk.p4;
import com.miui.zeus.mimo.sdk.server.cache.MsaDiskLruCacheProxyService;
import com.miui.zeus.mimo.sdk.x4.a;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CopyOnWriteArraySet;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class b5 {

    /* renamed from: a, reason: collision with root package name */
    public final CopyOnWriteArraySet<b> f6639a = new CopyOnWriteArraySet<>();
    public final List<String> b = new CopyOnWriteArrayList();
    public v4 c;
    public y4 d;
    public w4 e;

    public class a implements w4 {
        public a() {
        }
    }

    public interface b {
        void a(String str);

        void b(String str);
    }

    public b5(y4 y4Var, v4 v4Var) {
        a aVar = new a();
        this.e = aVar;
        this.d = y4Var;
        this.c = v4Var;
        if (v4Var != null) {
            v4Var.a(aVar);
        }
    }

    public synchronized void a(b bVar) {
        if (bVar != null) {
            this.f6639a.add(bVar);
        }
    }

    public boolean b(String str, boolean z) {
        n4<Boolean> a2 = a(str, z);
        Boolean bool = a2.f6810a;
        if (bool != null && a2.b == null && a2.c == null) {
            return bool.booleanValue();
        }
        return false;
    }

    public String c(String str, boolean z) {
        y4 y4Var;
        if (TextUtils.isEmpty(str) || (y4Var = this.d) == null) {
            return null;
        }
        String b2 = ((a5) y4Var).b(str);
        if (b2 != null) {
            m.d(ijiami_1011.s.s.s.d(new byte[]{32, 94, Ascii.DC4, 94, 13, 87, 0, 1, 87, 66}, "d1c0a8"), ijiami_1011.s.s.s.d(new byte[]{100, 92, 7, 87, Ascii.SYN, 85, 14, 6, 83, 92, Ascii.ETB, 5, 87, 90, 14, 86, Ascii.SYN, 75, 4, Ascii.SYN, 93, 69, 69, 5, 83, Ascii.EM, Ascii.NAK, 70, 85, 90, 4, Ascii.SYN, 65}, "69f369"));
            return b2;
        }
        if (z) {
            try {
                MsaDiskLruCacheProxyService msaDiskLruCacheProxyService = new MsaDiskLruCacheProxyService(p8.f6839a);
                ((a5) this.d).getClass();
                int b3 = msaDiskLruCacheProxyService.b(q8.a(str) + ijiami_1011.s.s.s.d(new byte[]{26, 3}, "433a8d"));
                if (b3 == 0) {
                    m.d(ijiami_1011.s.s.s.d(new byte[]{124, 9, Ascii.NAK, 15, 94, 10, 0, 1, 87, 66}, "8fba2e"), ijiami_1011.s.s.s.d(new byte[]{32, 12, Ascii.DC4, Ascii.ESC, 16, 90, 0, 6, 90, 85, Ascii.ETB, Ascii.DC4, 6, 16, 11, Ascii.ETB, 66, 90, 4, 69, 84, 66, 88, 11, 67, 14, Ascii.ETB, 3, 16, 74, Ascii.DC4, 6, 81, 85, 68, Ascii.NAK}, "ccdb09"));
                    y4 y4Var2 = this.d;
                    if (y4Var2 != null) {
                        ((a5) y4Var2).a(str);
                    }
                    b(str, true);
                } else {
                    m.d(ijiami_1011.s.s.s.d(new byte[]{112, 90, 65, 87, 8, 89, 0, 1, 87, 66}, "4569d6"), ijiami_1011.s.s.s.d(new byte[]{32, 10, 67, 79, 17, 81, 0, 6, 90, 85, Ascii.ETB, Ascii.DC4, 6, Ascii.SYN, 92, 67, 67, 81, 4, 69, 84, 66, 88, 11, 67, 8, SignedBytes.MAX_POWER_OF_TWO, 87, 17, 84, 0, 12, 94, Ascii.FS, Ascii.ETB}, "ce3612") + b3);
                }
            } catch (Throwable th) {
                m.d(ijiami_1011.s.s.s.d(new byte[]{114, 12, 70, 88, 9, 91, 0, 1, 87, 66}, "6c16e4"), ijiami_1011.s.s.s.d(new byte[]{34, 86, Ascii.DC4, Ascii.ESC, 68, 83, 0, 6, 90, 85, Ascii.ETB, Ascii.DC4, 4, 74, 11, Ascii.ETB, Ascii.SYN, 83, 4, 69, 84, 66, 88, 11, 65, 84, Ascii.ETB, 3, 68, 86, 0, 12, 94, Ascii.FS, Ascii.ETB}, "a9dbd0") + th.getMessage());
            }
        }
        return ((a5) this.d).b(str);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x00cb A[Catch: all -> 0x0069, TryCatch #0 {all -> 0x0069, blocks: (B:5:0x0012, B:7:0x005d, B:8:0x0097, B:9:0x009a, B:11:0x00ab, B:12:0x00c5, B:14:0x00cb, B:17:0x00d3, B:27:0x006d, B:29:0x007f), top: B:4:0x0012 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void a(com.miui.zeus.mimo.sdk.b5 r10, java.lang.String r11, com.miui.zeus.mimo.sdk.z4 r12, long r13, com.miui.zeus.mimo.sdk.d5 r15) {
        /*
            r0 = 2
            r1 = 30
            monitor-enter(r10)
            r2 = 1
            r3 = 10
            byte[] r3 = new byte[r3]
            r3 = {x00dc: FILL_ARRAY_DATA , data: [37, 94, 66, 15, 14, 91, 0, 1, 87, 66} // fill-array
            java.lang.String r4 = "a15ab4"
            java.lang.String r3 = ijiami_1011.s.s.s.d(r3, r4)
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L69
            r4.<init>()     // Catch: java.lang.Throwable -> L69
            byte[] r1 = new byte[r1]     // Catch: java.lang.Throwable -> L69
            r1 = {x00e6: FILL_ARRAY_DATA , data: [33, 89, 21, 86, 90, 95, 0, 1, 18, 66, 82, 21, 10, 67, 16, 91, 83, 16, 7, 4, 91, 92, 27, 70, 16, 68, 14, 24, 11, 16} // fill-array     // Catch: java.lang.Throwable -> L69
            java.lang.String r5 = "e6b860"
            java.lang.String r1 = ijiami_1011.s.s.s.d(r1, r5)     // Catch: java.lang.Throwable -> L69
            r4.append(r1)     // Catch: java.lang.Throwable -> L69
            r4.append(r11)     // Catch: java.lang.Throwable -> L69
            r1 = 9
            byte[] r1 = new byte[r1]     // Catch: java.lang.Throwable -> L69
            r1 = {x00fa: FILL_ARRAY_DATA , data: [30, 69, 65, 18, 123, 85, 65, 88, 18} // fill-array     // Catch: java.lang.Throwable -> L69
            java.lang.String r5 = "2e4b21"
            java.lang.String r1 = ijiami_1011.s.s.s.d(r1, r5)     // Catch: java.lang.Throwable -> L69
            r4.append(r1)     // Catch: java.lang.Throwable -> L69
            java.lang.String r1 = r12.f7000a     // Catch: java.lang.Throwable -> L69
            r4.append(r1)     // Catch: java.lang.Throwable -> L69
            byte[] r1 = new byte[r0]     // Catch: java.lang.Throwable -> L69
            r1 = {x0104: FILL_ARRAY_DATA , data: [30, 18} // fill-array     // Catch: java.lang.Throwable -> L69
            java.lang.String r5 = "22b7b4"
            java.lang.String r1 = ijiami_1011.s.s.s.d(r1, r5)     // Catch: java.lang.Throwable -> L69
            r4.append(r1)     // Catch: java.lang.Throwable -> L69
            java.lang.String r1 = r15.d()     // Catch: java.lang.Throwable -> L69
            r4.append(r1)     // Catch: java.lang.Throwable -> L69
            java.lang.String r1 = r4.toString()     // Catch: java.lang.Throwable -> L69
            com.miui.zeus.mimo.sdk.m.b(r3, r1)     // Catch: java.lang.Throwable -> L69
            int r1 = r15.e     // Catch: java.lang.Throwable -> L69
            if (r1 != 0) goto L6b
            java.lang.String r0 = r12.f7000a     // Catch: java.lang.Throwable -> L69
            com.miui.zeus.mimo.sdk.diagnosis.DiagnosisStep r1 = r15.f6680a     // Catch: java.lang.Throwable -> L69
            com.miui.zeus.mimo.sdk.h4 r2 = new com.miui.zeus.mimo.sdk.h4     // Catch: java.lang.Throwable -> L69
            r2.<init>()     // Catch: java.lang.Throwable -> L69
            r2.f6729a = r1     // Catch: java.lang.Throwable -> L69
            goto L97
        L69:
            r11 = move-exception
            goto Ld9
        L6b:
            if (r1 != r2) goto L7d
            java.lang.String r0 = r12.f7000a     // Catch: java.lang.Throwable -> L69
            com.miui.zeus.mimo.sdk.diagnosis.DiagnosisStep r1 = r15.f6680a     // Catch: java.lang.Throwable -> L69
            java.lang.String r2 = r15.c()     // Catch: java.lang.Throwable -> L69
            com.miui.zeus.mimo.sdk.h4 r1 = com.miui.zeus.mimo.sdk.h4.a(r1, r2)     // Catch: java.lang.Throwable -> L69
            com.miui.zeus.mimo.sdk.b.a(r0, r1)     // Catch: java.lang.Throwable -> L69
            goto L9a
        L7d:
            if (r1 != r0) goto L9a
            java.lang.String r0 = r12.f7000a     // Catch: java.lang.Throwable -> L69
            com.miui.zeus.mimo.sdk.diagnosis.DiagnosisStep r1 = r15.f6680a     // Catch: java.lang.Throwable -> L69
            int r2 = r15.a()     // Catch: java.lang.Throwable -> L69
            java.lang.String r3 = r15.b()     // Catch: java.lang.Throwable -> L69
            com.miui.zeus.mimo.sdk.h4 r4 = new com.miui.zeus.mimo.sdk.h4     // Catch: java.lang.Throwable -> L69
            r4.<init>()     // Catch: java.lang.Throwable -> L69
            r4.f6729a = r1     // Catch: java.lang.Throwable -> L69
            r4.c = r2     // Catch: java.lang.Throwable -> L69
            r4.d = r3     // Catch: java.lang.Throwable -> L69
            r2 = r4
        L97:
            com.miui.zeus.mimo.sdk.b.a(r0, r2)     // Catch: java.lang.Throwable -> L69
        L9a:
            java.lang.String r0 = r12.f7000a     // Catch: java.lang.Throwable -> L69
            com.miui.zeus.mimo.sdk.n3 r2 = r12.c     // Catch: java.lang.Throwable -> L69
            r12 = 8
            byte[] r12 = new byte[r12]
            r12 = {x010a: FILL_ARRAY_DATA , data: [124, 42, 52, 118, 121, 45, 32, 33} // fill-array
            java.lang.String r1 = "8ec85b"
            java.lang.String r3 = ijiami_1011.s.s.s.d(r12, r1)
            com.miui.zeus.mimo.sdk.diagnosis.DiagnosisStep r12 = r15.f6680a     // Catch: java.lang.Throwable -> L69
            java.lang.String r4 = r12.name()     // Catch: java.lang.Throwable -> L69
            java.lang.String r8 = com.miui.zeus.mimo.sdk.g5.a(r15)     // Catch: java.lang.Throwable -> L69
            java.lang.String r9 = com.miui.zeus.mimo.sdk.g5.b(r15)     // Catch: java.lang.Throwable -> L69
            r1 = 0
            r5 = r11
            r6 = r13
            com.miui.zeus.mimo.sdk.b.a(r0, r1, r2, r3, r4, r5, r6, r8, r9)     // Catch: java.lang.Throwable -> L69
            java.util.concurrent.CopyOnWriteArraySet<com.miui.zeus.mimo.sdk.b5$b> r12 = r10.f6639a     // Catch: java.lang.Throwable -> L69
            java.util.Iterator r12 = r12.iterator()     // Catch: java.lang.Throwable -> L69
        Lc5:
            boolean r13 = r12.hasNext()     // Catch: java.lang.Throwable -> L69
            if (r13 == 0) goto Ld7
            java.lang.Object r13 = r12.next()     // Catch: java.lang.Throwable -> L69
            com.miui.zeus.mimo.sdk.b5$b r13 = (com.miui.zeus.mimo.sdk.b5.b) r13     // Catch: java.lang.Throwable -> L69
            if (r13 == 0) goto Lc5
            r13.a(r11)     // Catch: java.lang.Throwable -> L69
            goto Lc5
        Ld7:
            monitor-exit(r10)
            return
        Ld9:
            monitor-exit(r10)
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.miui.zeus.mimo.sdk.b5.a(com.miui.zeus.mimo.sdk.b5, java.lang.String, com.miui.zeus.mimo.sdk.z4, long, com.miui.zeus.mimo.sdk.d5):void");
    }

    public final n4<Boolean> a(String str, boolean z) {
        y4 y4Var = this.d;
        if (y4Var == null) {
            return new n4<>(DiagnosisStep.KEY_FAIL_WHEN_DOWNLOAD_COMMIT_FILE_CACHE, ijiami_1011.s.s.s.d(new byte[]{6, 11, SignedBytes.MAX_POWER_OF_TWO, 13, 45, 16, Ascii.DC4, 38, 83, 83, 95, 3, 66, 11, SignedBytes.MAX_POWER_OF_TWO, 70, 15, Ascii.ETB, 13, 9}, "bb3fab"));
        }
        a5 a5Var = (a5) y4Var;
        p4.b bVar = a5Var.f6546a.get(str);
        a5Var.f6546a.remove(str);
        if (bVar != null) {
            try {
                if (z) {
                    p4.a(p4.this, bVar, true);
                } else {
                    bVar.a();
                }
                p4 p4Var = a5Var.b;
                if (p4Var == null) {
                    return new n4<>(DiagnosisStep.KEY_FAIL_WHEN_DOWNLOAD_COMMIT_FILE_CACHE, ijiami_1011.s.s.s.d(new byte[]{2, 92, 17, 8, 126, Ascii.DC4, Ascii.DC4, 38, 83, 83, 95, 3, 70, 92, 17, 67, 92, 19, 13, 9}, "f5bc2f"));
                }
                synchronized (p4Var) {
                    p4Var.a();
                    p4Var.f();
                    p4Var.l.flush();
                }
            } catch (Exception e) {
                return new n4<>(DiagnosisStep.KEY_FAIL_WHEN_DOWNLOAD_COMMIT_FILE_CACHE, ijiami_1011.s.s.s.d(new byte[]{6, 12, 89, 9, 81, 68, 65, 3, 91, 92, 82, 70, 6, 2, 87, 12, 93, 16, 4, Ascii.GS, 81, 85, 71, Ascii.DC2, 12, 12, 90, 68, 2, 16}, "ec4d80") + e.getMessage());
            }
        }
        return new n4<>(Boolean.TRUE);
    }

    public void a(String str, @NonNull z4 z4Var) {
        if (TextUtils.isEmpty(str) || this.b.contains(str)) {
            return;
        }
        m.a(ijiami_1011.s.s.s.d(new byte[]{125, 93, SignedBytes.MAX_POWER_OF_TWO, 13, 13, 95, 0, 1, 87, 66}, "927ca0"), ijiami_1011.s.s.s.d(new byte[]{103, SignedBytes.MAX_POWER_OF_TWO, 0, SignedBytes.MAX_POWER_OF_TWO, 16, 16, Ascii.NAK, 10, Ascii.DC2, 84, 88, 17, 90, 88, 14, 83, 0, 16, 19, 0, 65, 95, 66, Ascii.DC4, 87, 81, 77, Ascii.DC2, 17, 66, 13, 69, 15, 16}, "44a2d0") + str + ijiami_1011.s.s.s.d(new byte[]{77, 67, 69, 71, 40, 6, 65, 88, Ascii.DC2}, "ac07ab") + z4Var.f7000a);
        this.b.add(str);
        v4 v4Var = this.c;
        if (v4Var != null) {
            String a2 = ((a5) this.d).a(str);
            x4 x4Var = (x4) v4Var;
            if (x4Var.b.contains(str) || TextUtils.isEmpty(a2)) {
                return;
            }
            x4Var.b.add(str);
            x4Var.c.execute(x4Var.new a(str, a2, z4Var));
        }
    }
}
