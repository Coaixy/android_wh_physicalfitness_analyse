package com.efs.sdk.pa.a;

import android.util.Log;
import com.efs.sdk.pa.PAMsgListener;
import java.io.BufferedOutputStream;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
final class f implements d {

    /* renamed from: a, reason: collision with root package name */
    PAMsgListener f4144a;
    boolean b;
    String c;
    BufferedOutputStream d;

    /* JADX WARN: Removed duplicated region for block: B:28:0x008c A[Catch: Exception -> 0x002b, TryCatch #0 {Exception -> 0x002b, blocks: (B:7:0x000f, B:11:0x001c, B:13:0x0022, B:14:0x002f, B:17:0x0039, B:19:0x003f, B:22:0x004b, B:25:0x0055, B:26:0x0082, B:28:0x008c, B:30:0x0092, B:32:0x0098, B:34:0x00a0, B:35:0x00a8, B:40:0x005a, B:42:0x0060, B:44:0x0066, B:47:0x0072, B:50:0x007c), top: B:6:0x000f }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static com.efs.sdk.pa.b b(java.lang.String r9, long r10, long r12) {
        /*
            java.lang.String r0 = "{"
            java.lang.String r1 = ")"
            java.lang.String r2 = "("
            r3 = 0
            if (r9 != 0) goto La
            return r3
        La:
            com.efs.sdk.pa.b r4 = new com.efs.sdk.pa.b
            r4.<init>()
            java.lang.String r5 = ":"
            int r5 = r9.indexOf(r5)     // Catch: java.lang.Exception -> L2b
            java.lang.String r6 = ""
            r7 = -1
            if (r5 == r7) goto L2e
            int r5 = r5 + 2
            int r8 = r9.length()     // Catch: java.lang.Exception -> L2b
            if (r5 >= r8) goto L2e
            int r8 = r9.length()     // Catch: java.lang.Exception -> L2b
            java.lang.String r5 = r9.substring(r5, r8)     // Catch: java.lang.Exception -> L2b
            goto L2f
        L2b:
            r9 = move-exception
            goto Laf
        L2e:
            r5 = r6
        L2f:
            r4.f4147a = r5     // Catch: java.lang.Exception -> L2b
            boolean r5 = r9.contains(r2)     // Catch: java.lang.Exception -> L2b
            java.lang.String r8 = "}"
            if (r5 == 0) goto L5a
            boolean r5 = r9.contains(r1)     // Catch: java.lang.Exception -> L2b
            if (r5 == 0) goto L5a
            int r0 = r9.indexOf(r2)     // Catch: java.lang.Exception -> L2b
            int r1 = r9.indexOf(r1)     // Catch: java.lang.Exception -> L2b
            if (r0 == r7) goto L81
            if (r1 == r7) goto L81
            int r0 = r0 + 1
            int r2 = r9.length()     // Catch: java.lang.Exception -> L2b
            if (r0 >= r2) goto L81
            if (r1 <= r0) goto L81
            java.lang.String r0 = r9.substring(r0, r1)     // Catch: java.lang.Exception -> L2b
            goto L82
        L5a:
            boolean r1 = r9.contains(r0)     // Catch: java.lang.Exception -> L2b
            if (r1 == 0) goto L81
            boolean r1 = r9.contains(r8)     // Catch: java.lang.Exception -> L2b
            if (r1 == 0) goto L81
            int r0 = r9.indexOf(r0)     // Catch: java.lang.Exception -> L2b
            int r1 = r9.indexOf(r8)     // Catch: java.lang.Exception -> L2b
            if (r0 == r7) goto L81
            if (r1 == r7) goto L81
            int r0 = r0 + 1
            int r2 = r9.length()     // Catch: java.lang.Exception -> L2b
            if (r0 >= r2) goto L81
            if (r1 <= r0) goto L81
            java.lang.String r0 = r9.substring(r0, r1)     // Catch: java.lang.Exception -> L2b
            goto L82
        L81:
            r0 = r6
        L82:
            r4.b = r0     // Catch: java.lang.Exception -> L2b
            java.lang.String r0 = "null"
            boolean r0 = r9.contains(r0)     // Catch: java.lang.Exception -> L2b
            if (r0 != 0) goto La8
            boolean r0 = r9.contains(r8)     // Catch: java.lang.Exception -> L2b
            if (r0 == 0) goto La8
            int r0 = r9.lastIndexOf(r8)     // Catch: java.lang.Exception -> L2b
            if (r0 == r7) goto La8
            int r0 = r0 + 1
            int r1 = r9.length()     // Catch: java.lang.Exception -> L2b
            if (r0 >= r1) goto La8
            int r1 = r9.length()     // Catch: java.lang.Exception -> L2b
            java.lang.String r6 = r9.substring(r0, r1)     // Catch: java.lang.Exception -> L2b
        La8:
            r4.c = r6     // Catch: java.lang.Exception -> L2b
            r4.d = r10
            r4.e = r12
            return r4
        Laf:
            r9.printStackTrace()
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.efs.sdk.pa.a.f.b(java.lang.String, long, long):com.efs.sdk.pa.b");
    }

    @Override // com.efs.sdk.pa.a.d
    public final void a(String str, long j, long j2) {
        com.efs.sdk.pa.b b = b(str, j, j2);
        if (b != null) {
            if (this.b) {
                Log.e("PerformanceAnalyze", b.toString());
            }
            if (this.c != null) {
                try {
                    this.d.write((b.toString() + "\n").getBytes());
                } catch (Exception unused) {
                }
            }
            this.f4144a.msg(b);
        }
    }
}
