package cn.fly.commons.c;

import android.content.Context;
import android.content.Intent;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public class f extends h {
    public f(Context context) {
        super(context);
    }

    @Override // cn.fly.commons.c.h
    public Intent a() {
        Intent intent = new Intent();
        intent.setAction(cn.fly.commons.m.a("028eYfmfhfnXj-fkGj)fm_g-fmflfnfkfefnhmXgYijGf'ggfegnSh4flfffkMeh"));
        intent.setPackage(cn.fly.commons.m.a("014e=fmfhfnMj[fk4jOfmRgHfmflfnfkfe"));
        return intent;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(8:0|1|(2:2|3)|4|5|6|(1:8)(2:10|11)|(1:(0))) */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x007e A[RETURN] */
    @Override // cn.fly.commons.c.h
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public cn.fly.commons.c.h.b a(android.os.IBinder r10) {
        /*
            r9 = this;
            java.util.concurrent.CountDownLatch r0 = new java.util.concurrent.CountDownLatch
            r1 = 1
            r0.<init>(r1)
            cn.fly.commons.t r1 = new cn.fly.commons.t
            r1.<init>()
            r1.a(r0)
            long r2 = java.lang.System.currentTimeMillis()
            android.os.Parcel r4 = android.os.Parcel.obtain()
            android.os.Parcel r5 = android.os.Parcel.obtain()
            r6 = 0
            java.lang.String r7 = "042e]fmfhfn5jKfkXj@fm>g,fmflfn:ei^fmfifehkGh-flfffk=eh;fnfm2fSfkfefnggijhfgghngnJh^flfffk'eh"
            java.lang.String r7 = cn.fly.commons.m.a(r7)     // Catch: java.lang.Throwable -> L3c
            r4.writeInterfaceToken(r7)     // Catch: java.lang.Throwable -> L3c
            r4.writeStrongBinder(r1)     // Catch: java.lang.Throwable -> L3c
            r7 = 2
            r10.transact(r7, r4, r5, r6)     // Catch: java.lang.Throwable -> L3c
            r5.readException()     // Catch: java.lang.Throwable -> L3c
            java.util.concurrent.TimeUnit r10 = java.util.concurrent.TimeUnit.MILLISECONDS     // Catch: java.lang.Throwable -> L3c
            r7 = 2000(0x7d0, double:9.88E-321)
            r0.await(r7, r10)     // Catch: java.lang.Throwable -> L3c
        L35:
            r4.recycle()     // Catch: java.lang.Throwable -> L45
            r5.recycle()     // Catch: java.lang.Throwable -> L45
            goto L45
        L3c:
            r10 = move-exception
            cn.fly.tools.log.NLog r0 = cn.fly.tools.FlyLog.getInstance()     // Catch: java.lang.Throwable -> L8c
            r0.d(r10)     // Catch: java.lang.Throwable -> L8c
            goto L35
        L45:
            cn.fly.tools.log.NLog r10 = cn.fly.tools.FlyLog.getInstance()
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r4 = "hord is null ? "
            r0.append(r4)
            java.lang.String r4 = r1.a()
            boolean r4 = android.text.TextUtils.isEmpty(r4)
            r0.append(r4)
            java.lang.String r4 = " cost "
            r0.append(r4)
            long r4 = java.lang.System.currentTimeMillis()
            long r4 = r4 - r2
            r0.append(r4)
            java.lang.String r0 = r0.toString()
            java.lang.Object[] r2 = new java.lang.Object[r6]
            r10.d(r0, r2)
            java.lang.String r10 = r1.a()
            boolean r10 = android.text.TextUtils.isEmpty(r10)
            if (r10 == 0) goto L80
            r10 = 0
            return r10
        L80:
            cn.fly.commons.c.h$b r10 = new cn.fly.commons.c.h$b
            r10.<init>()
            java.lang.String r0 = r1.a()
            r10.f1214a = r0
            return r10
        L8c:
            r10 = move-exception
            r4.recycle()     // Catch: java.lang.Throwable -> L93
            r5.recycle()     // Catch: java.lang.Throwable -> L93
        L93:
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.fly.commons.c.f.a(android.os.IBinder):cn.fly.commons.c.h$b");
    }
}
