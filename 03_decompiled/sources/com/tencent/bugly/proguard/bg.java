package com.tencent.bugly.proguard;

import android.os.Handler;
import android.os.Looper;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class bg extends Thread {

    /* renamed from: a, reason: collision with root package name */
    public bf f9923a;
    private a g;
    private boolean c = false;
    private boolean d = true;
    private boolean e = false;
    private int f = 1;
    public boolean b = true;

    public interface a {
    }

    public final boolean a() {
        this.c = true;
        if (!isAlive()) {
            return false;
        }
        try {
            interrupt();
        } catch (Exception e) {
            al.b(e);
        }
        al.d("MainHandlerChecker is reset to null.", new Object[0]);
        this.f9923a = null;
        return true;
    }

    public final boolean b() {
        Handler handler = new Handler(Looper.getMainLooper());
        bf bfVar = this.f9923a;
        if (bfVar != null) {
            bfVar.b = 5000L;
        } else {
            this.f9923a = new bf(handler, handler.getLooper().getThread().getName());
        }
        if (isAlive()) {
            return false;
        }
        try {
            start();
            return true;
        } catch (Exception e) {
            al.b(e);
            return false;
        }
    }

    public final synchronized void c() {
        this.d = false;
        al.c("Record stack trace is disabled.", new Object[0]);
    }

    public final synchronized void d() {
        this.e = true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x0073, code lost:
    
        r2.d();
     */
    @Override // java.lang.Thread, java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void run() {
        /*
            r8 = this;
            long r0 = java.lang.System.currentTimeMillis()
        L4:
            boolean r2 = r8.c
            if (r2 != 0) goto L9c
            com.tencent.bugly.proguard.bf r2 = r8.f9923a     // Catch: java.lang.OutOfMemoryError -> L15 java.lang.Exception -> L18
            r3 = 0
            if (r2 != 0) goto L1b
            java.lang.String r2 = "Main handler checker is null. Stop thread monitor."
            java.lang.Object[] r3 = new java.lang.Object[r3]     // Catch: java.lang.OutOfMemoryError -> L15 java.lang.Exception -> L18
            com.tencent.bugly.proguard.al.c(r2, r3)     // Catch: java.lang.OutOfMemoryError -> L15 java.lang.Exception -> L18
            return
        L15:
            r2 = move-exception
            goto L92
        L18:
            r2 = move-exception
            goto L97
        L1b:
            boolean r4 = r2.c     // Catch: java.lang.OutOfMemoryError -> L15 java.lang.Exception -> L18
            if (r4 == 0) goto L2c
            r2.c = r3     // Catch: java.lang.OutOfMemoryError -> L15 java.lang.Exception -> L18
            long r4 = android.os.SystemClock.uptimeMillis()     // Catch: java.lang.OutOfMemoryError -> L15 java.lang.Exception -> L18
            r2.d = r4     // Catch: java.lang.OutOfMemoryError -> L15 java.lang.Exception -> L18
            android.os.Handler r4 = r2.f9922a     // Catch: java.lang.OutOfMemoryError -> L15 java.lang.Exception -> L18
            r4.post(r2)     // Catch: java.lang.OutOfMemoryError -> L15 java.lang.Exception -> L18
        L2c:
            r8.a(r2)     // Catch: java.lang.OutOfMemoryError -> L15 java.lang.Exception -> L18
            boolean r4 = r8.b     // Catch: java.lang.OutOfMemoryError -> L15 java.lang.Exception -> L18
            if (r4 == 0) goto L71
            boolean r4 = r8.d     // Catch: java.lang.OutOfMemoryError -> L15 java.lang.Exception -> L18
            if (r4 != 0) goto L38
            goto L71
        L38:
            long r4 = r2.b()     // Catch: java.lang.OutOfMemoryError -> L15 java.lang.Exception -> L18
            r6 = 1510(0x5e6, double:7.46E-321)
            int r6 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r6 <= 0) goto L71
            r6 = 199990(0x30d36, double:9.8808E-319)
            int r6 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r6 < 0) goto L4a
            goto L71
        L4a:
            r6 = 5010(0x1392, double:2.4753E-320)
            int r4 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            r5 = 1
            if (r4 > 0) goto L5c
            r8.f = r5     // Catch: java.lang.OutOfMemoryError -> L15 java.lang.Exception -> L18
            java.lang.String r4 = "timeSinceMsgSent in [2s, 5s], record stack"
            java.lang.Object[] r3 = new java.lang.Object[r3]     // Catch: java.lang.OutOfMemoryError -> L15 java.lang.Exception -> L18
            com.tencent.bugly.proguard.al.c(r4, r3)     // Catch: java.lang.OutOfMemoryError -> L15 java.lang.Exception -> L18
        L5a:
            r3 = r5
            goto L71
        L5c:
            int r4 = r8.f     // Catch: java.lang.OutOfMemoryError -> L15 java.lang.Exception -> L18
            int r6 = r4 + 1
            r8.f = r6     // Catch: java.lang.OutOfMemoryError -> L15 java.lang.Exception -> L18
            r4 = r4 & r6
            if (r4 != 0) goto L66
            goto L67
        L66:
            r5 = r3
        L67:
            if (r5 == 0) goto L5a
            java.lang.String r4 = "timeSinceMsgSent in (5s, 200s), should record stack:true"
            java.lang.Object[] r3 = new java.lang.Object[r3]     // Catch: java.lang.OutOfMemoryError -> L15 java.lang.Exception -> L18
            com.tencent.bugly.proguard.al.c(r4, r3)     // Catch: java.lang.OutOfMemoryError -> L15 java.lang.Exception -> L18
            goto L5a
        L71:
            if (r3 == 0) goto L76
            r2.d()     // Catch: java.lang.OutOfMemoryError -> L15 java.lang.Exception -> L18
        L76:
            com.tencent.bugly.proguard.bg$a r3 = r8.g     // Catch: java.lang.OutOfMemoryError -> L15 java.lang.Exception -> L18
            if (r3 == 0) goto L84
            boolean r3 = r8.d     // Catch: java.lang.OutOfMemoryError -> L15 java.lang.Exception -> L18
            if (r3 == 0) goto L84
            r2.a()     // Catch: java.lang.OutOfMemoryError -> L15 java.lang.Exception -> L18
            r2.b()     // Catch: java.lang.OutOfMemoryError -> L15 java.lang.Exception -> L18
        L84:
            long r2 = java.lang.System.currentTimeMillis()     // Catch: java.lang.OutOfMemoryError -> L15 java.lang.Exception -> L18
            long r2 = r2 - r0
            r4 = 500(0x1f4, double:2.47E-321)
            long r2 = r2 % r4
            long r4 = r4 - r2
            com.tencent.bugly.proguard.ap.b(r4)     // Catch: java.lang.OutOfMemoryError -> L15 java.lang.Exception -> L18
            goto L4
        L92:
            com.tencent.bugly.proguard.al.b(r2)
            goto L4
        L97:
            com.tencent.bugly.proguard.al.b(r2)
            goto L4
        L9c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.bugly.proguard.bg.run():void");
    }

    private synchronized void a(bf bfVar) {
        if (this.d) {
            return;
        }
        if (this.e && !bfVar.a()) {
            al.c("Restart getting main stack trace.", new Object[0]);
            this.d = true;
            this.e = false;
        }
    }
}
