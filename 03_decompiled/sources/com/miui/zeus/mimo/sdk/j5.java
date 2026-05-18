package com.miui.zeus.mimo.sdk;

import com.miui.zeus.mimo.sdk.server.api.AdRequest;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class j5 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AdRequest f6764a;
    public final /* synthetic */ k5 b;

    public j5(k5 k5Var, AdRequest adRequest) {
        this.b = k5Var;
        this.f6764a = adRequest;
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0033, code lost:
    
        if (r1.isConnectedOrConnecting() != false) goto L15;
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void run() {
        /*
            r7 = this;
            r0 = 10
            java.lang.String r1 = com.miui.zeus.mimo.sdk.k5.b
            r2 = 20
            r3 = 12
            byte[] r4 = new byte[r3]
            r4 = {x00ca: FILL_ARRAY_DATA , data: [22, 70, 2, 17, 18, 103, 4, 20, 71, 85, 68, 18} // fill-array
            java.lang.String r5 = "e2ccf5"
            java.lang.String r4 = ijiami_1011.s.s.s.d(r4, r5)
            com.miui.zeus.mimo.sdk.m.d(r1, r4)
            android.content.Context r1 = com.miui.zeus.mimo.sdk.p8.f6839a     // Catch: java.lang.Exception -> L58
            byte[] r3 = new byte[r3]     // Catch: java.lang.Exception -> L7a
            r3 = {x00d4: FILL_ARRAY_DATA , data: [90, 10, 13, 13, 86, 6, 21, 12, 68, 89, 67, 31} // fill-array     // Catch: java.lang.Exception -> L7a
            java.lang.String r4 = "9ecc3e"
            java.lang.String r3 = ijiami_1011.s.s.s.d(r3, r4)     // Catch: java.lang.Exception -> L7a
            java.lang.Object r1 = r1.getSystemService(r3)     // Catch: java.lang.Exception -> L7a
            android.net.ConnectivityManager r1 = (android.net.ConnectivityManager) r1     // Catch: java.lang.Exception -> L7a
            android.net.NetworkInfo r1 = r1.getActiveNetworkInfo()     // Catch: java.lang.Exception -> L7a
            if (r1 == 0) goto L36
            boolean r1 = r1.isConnectedOrConnecting()     // Catch: java.lang.Exception -> L7a
            if (r1 == 0) goto L36
            goto L7a
        L36:
            com.miui.zeus.mimo.sdk.server.api.AdRequest r1 = r7.f6764a     // Catch: java.lang.Exception -> L58
            com.miui.zeus.mimo.sdk.k4 r1 = r1.d     // Catch: java.lang.Exception -> L58
            if (r1 == 0) goto L5a
            com.miui.zeus.mimo.sdk.v6 r2 = new com.miui.zeus.mimo.sdk.v6     // Catch: java.lang.Exception -> L58
            com.miui.zeus.mimo.sdk.server.http.Error r3 = com.miui.zeus.mimo.sdk.server.http.Error.NETWORK     // Catch: java.lang.Exception -> L58
            int r3 = r3.value()     // Catch: java.lang.Exception -> L58
            byte[] r4 = new byte[r0]     // Catch: java.lang.Exception -> L58
            r4 = {x00de: FILL_ARRAY_DATA , data: [10, 86, 23, 87, 3, 65, 22, 10, 64, 91} // fill-array     // Catch: java.lang.Exception -> L58
            java.lang.String r5 = "d979f5"
            java.lang.String r4 = ijiami_1011.s.s.s.d(r4, r5)     // Catch: java.lang.Exception -> L58
            r2.<init>(r3, r4)     // Catch: java.lang.Exception -> L58
            com.miui.zeus.mimo.sdk.base.BaseAdImpl$a r1 = (com.miui.zeus.mimo.sdk.base.BaseAdImpl.a) r1     // Catch: java.lang.Exception -> L58
            r1.a(r2)     // Catch: java.lang.Exception -> L58
            goto L5a
        L58:
            r0 = move-exception
            goto La4
        L5a:
            com.miui.zeus.mimo.sdk.k5 r1 = r7.b     // Catch: java.lang.Exception -> L58
            com.miui.zeus.mimo.sdk.server.api.AdRequest r2 = r7.f6764a     // Catch: java.lang.Exception -> L58
            com.miui.zeus.mimo.sdk.server.http.Error r3 = com.miui.zeus.mimo.sdk.server.http.Error.NETWORK     // Catch: java.lang.Exception -> L58
            com.miui.zeus.mimo.sdk.d5 r4 = new com.miui.zeus.mimo.sdk.d5     // Catch: java.lang.Exception -> L58
            com.miui.zeus.mimo.sdk.diagnosis.DiagnosisStep r5 = com.miui.zeus.mimo.sdk.diagnosis.DiagnosisStep.KEY_FAIL_WHEN_NO_NETWORK     // Catch: java.lang.Exception -> L58
            byte[] r0 = new byte[r0]     // Catch: java.lang.Exception -> L58
            r0 = {x00e8: FILL_ARRAY_DATA , data: [88, 10, 23, 8, 87, 64, 22, 10, 64, 91} // fill-array     // Catch: java.lang.Exception -> L58
            java.lang.String r6 = "6e7f24"
            java.lang.String r0 = ijiami_1011.s.s.s.d(r0, r6)     // Catch: java.lang.Exception -> L58
            r4.<init>(r5, r0)     // Catch: java.lang.Exception -> L58
            com.miui.zeus.mimo.sdk.g5 r0 = com.miui.zeus.mimo.sdk.g5.a(r3, r4)     // Catch: java.lang.Exception -> L58
            r1.a(r2, r0)     // Catch: java.lang.Exception -> L58
            goto Lc9
        L7a:
            com.miui.zeus.mimo.sdk.k5 r0 = r7.b     // Catch: java.lang.Exception -> L58
            com.miui.zeus.mimo.sdk.m4 r0 = r0.f6776a     // Catch: java.lang.Exception -> L58
            com.miui.zeus.mimo.sdk.server.api.AdRequest r1 = r7.f6764a     // Catch: java.lang.Exception -> L58
            monitor-enter(r0)     // Catch: java.lang.Exception -> L58
            java.util.Deque<com.miui.zeus.mimo.sdk.server.api.AdRequest> r3 = r0.b     // Catch: java.lang.Throwable -> L99
            int r3 = r3.size()     // Catch: java.lang.Throwable -> L99
            if (r3 >= r2) goto L9b
            java.util.Deque<com.miui.zeus.mimo.sdk.server.api.AdRequest> r2 = r0.b     // Catch: java.lang.Throwable -> L99
            r2.add(r1)     // Catch: java.lang.Throwable -> L99
            java.util.concurrent.ExecutorService r2 = com.miui.zeus.mimo.sdk.o8.h     // Catch: java.lang.Throwable -> L99
            com.miui.zeus.mimo.sdk.l4 r3 = new com.miui.zeus.mimo.sdk.l4     // Catch: java.lang.Throwable -> L99
            r3.<init>(r0, r1)     // Catch: java.lang.Throwable -> L99
            r2.execute(r3)     // Catch: java.lang.Throwable -> L99
            goto La0
        L99:
            r1 = move-exception
            goto La2
        L9b:
            java.util.Deque<com.miui.zeus.mimo.sdk.server.api.AdRequest> r2 = r0.f6799a     // Catch: java.lang.Throwable -> L99
            r2.add(r1)     // Catch: java.lang.Throwable -> L99
        La0:
            monitor-exit(r0)     // Catch: java.lang.Exception -> L58
            goto Lc9
        La2:
            monitor-exit(r0)     // Catch: java.lang.Exception -> L58
            throw r1     // Catch: java.lang.Exception -> L58
        La4:
            com.miui.zeus.mimo.sdk.server.api.AdRequest r1 = r7.f6764a
            com.miui.zeus.mimo.sdk.k4 r1 = r1.d
            if (r1 == 0) goto Lb4
            com.miui.zeus.mimo.sdk.v6 r2 = new com.miui.zeus.mimo.sdk.v6
            r2.<init>()
            com.miui.zeus.mimo.sdk.base.BaseAdImpl$a r1 = (com.miui.zeus.mimo.sdk.base.BaseAdImpl.a) r1
            r1.a(r2)
        Lb4:
            com.miui.zeus.mimo.sdk.k5 r1 = r7.b
            com.miui.zeus.mimo.sdk.server.api.AdRequest r2 = r7.f6764a
            com.miui.zeus.mimo.sdk.server.http.Error r3 = com.miui.zeus.mimo.sdk.server.http.Error.UNKNOWN
            com.miui.zeus.mimo.sdk.d5 r4 = new com.miui.zeus.mimo.sdk.d5
            com.miui.zeus.mimo.sdk.diagnosis.DiagnosisStep r5 = com.miui.zeus.mimo.sdk.diagnosis.DiagnosisStep.KEY_EXCEPTION_WHEN_START_AD_REQUEST
            r6 = 0
            r4.<init>(r5, r6, r0)
            com.miui.zeus.mimo.sdk.g5 r0 = com.miui.zeus.mimo.sdk.g5.a(r3, r4)
            r1.a(r2, r0)
        Lc9:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.miui.zeus.mimo.sdk.j5.run():void");
    }
}
