package com.vivo.push;

import android.os.Handler;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
final class j implements Handler.Callback {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ i f11668a;

    public j(i iVar) {
        this.f11668a = iVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0054, code lost:
    
        if (r5.get() == 2) goto L13;
     */
    @Override // android.os.Handler.Callback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean handleMessage(android.os.Message r5) {
        /*
            r4 = this;
            java.lang.String r0 = "AidlManager"
            if (r5 != 0) goto Lb
            java.lang.String r5 = "handleMessage error : msg is null"
            com.vivo.push.util.t.a(r0, r5)
            r5 = 0
            return r5
        Lb:
            int r1 = r5.what
            r2 = 2
            r3 = 1
            if (r1 == r3) goto L45
            if (r1 == r2) goto L2d
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "unknow msg what ["
            r1.<init>(r2)
            int r5 = r5.what
            r1.append(r5)
            java.lang.String r5 = "]"
            r1.append(r5)
            java.lang.String r5 = r1.toString()
            com.vivo.push.util.t.b(r0, r5)
            goto L57
        L2d:
            com.vivo.push.i r5 = r4.f11668a
            java.util.concurrent.atomic.AtomicInteger r5 = com.vivo.push.i.a(r5)
            int r5 = r5.get()
            r0 = 4
            if (r5 != r0) goto L3f
            com.vivo.push.i r5 = r4.f11668a
            com.vivo.push.i.c(r5)
        L3f:
            com.vivo.push.i r5 = r4.f11668a
            com.vivo.push.i.b(r5)
            goto L57
        L45:
            java.lang.String r5 = "In connect, bind core service time out"
            com.vivo.push.util.t.a(r0, r5)
            com.vivo.push.i r5 = r4.f11668a
            java.util.concurrent.atomic.AtomicInteger r5 = com.vivo.push.i.a(r5)
            int r5 = r5.get()
            if (r5 != r2) goto L57
            goto L3f
        L57:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.vivo.push.j.handleMessage(android.os.Message):boolean");
    }
}
