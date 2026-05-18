package com.oplus.stdid.sdk;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import com.oplus.stdid.sdk.b;
import s_a.s_a.s_a.c.h;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class c extends s_a.s_a.s_a.a.c {

    public class a implements ServiceConnection {
        public a() {
        }

        /* JADX WARN: Removed duplicated region for block: B:6:0x0028 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        @Override // android.content.ServiceConnection
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void onServiceConnected(android.content.ComponentName r2, android.os.IBinder r3) {
            /*
                r1 = this;
                java.lang.String r2 = "2014"
                s_a.s_a.s_a.c.h.a(r2)
                com.oplus.stdid.sdk.c r2 = com.oplus.stdid.sdk.c.this
                s_a.s_a.s_a.b r0 = s_a.s_a.s_a.b.a.a(r3)
                r2.f12787a = r0
                com.oplus.stdid.sdk.c r2 = com.oplus.stdid.sdk.c.this     // Catch: java.lang.Exception -> L16 android.os.RemoteException -> L18
                android.os.IBinder$DeathRecipient r2 = r2.m     // Catch: java.lang.Exception -> L16 android.os.RemoteException -> L18
                r0 = 0
                r3.linkToDeath(r2, r0)     // Catch: java.lang.Exception -> L16 android.os.RemoteException -> L18
                goto L23
            L16:
                r2 = move-exception
                goto L1a
            L18:
                r2 = move-exception
                goto L20
            L1a:
                java.lang.String r3 = "1077"
            L1c:
                s_a.s_a.s_a.c.h.a(r3, r2)
                goto L23
            L20:
                java.lang.String r3 = "1076"
                goto L1c
            L23:
                com.oplus.stdid.sdk.c r2 = com.oplus.stdid.sdk.c.this
                java.lang.Object r2 = r2.d
                monitor-enter(r2)
                java.lang.String r3 = "2015"
                s_a.s_a.s_a.c.h.a(r3)     // Catch: java.lang.Throwable -> L36
                com.oplus.stdid.sdk.c r3 = com.oplus.stdid.sdk.c.this     // Catch: java.lang.Throwable -> L36
                java.lang.Object r3 = r3.d     // Catch: java.lang.Throwable -> L36
                r3.notify()     // Catch: java.lang.Throwable -> L36
                monitor-exit(r2)     // Catch: java.lang.Throwable -> L36
                return
            L36:
                r3 = move-exception
                monitor-exit(r2)     // Catch: java.lang.Throwable -> L36
                throw r3
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.stdid.sdk.c.a.onServiceConnected(android.content.ComponentName, android.os.IBinder):void");
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            h.a("2016");
            c.this.f12787a = null;
        }
    }

    public static class b {

        /* renamed from: a, reason: collision with root package name */
        public static final c f7173a = new c();
    }

    public c() {
        this.e = new a();
    }

    @Override // s_a.s_a.s_a.a.c
    public Intent a() {
        Intent intent = new Intent();
        intent.setComponent(new ComponentName("com.oplus.stdid", "com.oplus.stdid.IdentifyService"));
        intent.setAction("action.com.oplus.stdid.ID_SERVICE");
        h.a("2012");
        return intent;
    }

    @Override // s_a.s_a.s_a.a.c
    public boolean b(String str) {
        return b.a.f7171a.b(str);
    }

    @Override // s_a.s_a.s_a.a.c
    public boolean c(String str) {
        return b.a.f7171a.a(str);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0027 A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x002a A[ORIG_RETURN, RETURN] */
    @Override // s_a.s_a.s_a.a.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String a(java.lang.String r4) {
        /*
            r3 = this;
            boolean r0 = r3.i     // Catch: java.lang.Exception -> L9 java.lang.NullPointerException -> Lb
            if (r0 == 0) goto Ld
            java.lang.String r4 = r3.d(r4)     // Catch: java.lang.Exception -> L9 java.lang.NullPointerException -> Lb
            goto L19
        L9:
            r0 = move-exception
            goto L1a
        Lb:
            r0 = move-exception
            goto L20
        Ld:
            android.os.IInterface r0 = r3.f12787a     // Catch: java.lang.Exception -> L9 java.lang.NullPointerException -> Lb
            s_a.s_a.s_a.b r0 = (s_a.s_a.s_a.b) r0     // Catch: java.lang.Exception -> L9 java.lang.NullPointerException -> Lb
            java.lang.String r1 = r3.b     // Catch: java.lang.Exception -> L9 java.lang.NullPointerException -> Lb
            java.lang.String r2 = r3.c     // Catch: java.lang.Exception -> L9 java.lang.NullPointerException -> Lb
            java.lang.String r4 = r0.a(r1, r2, r4)     // Catch: java.lang.Exception -> L9 java.lang.NullPointerException -> Lb
        L19:
            return r4
        L1a:
            java.lang.String r1 = "1081"
        L1c:
            s_a.s_a.s_a.c.h.a(r1, r0)
            goto L23
        L20:
            java.lang.String r1 = "1080"
            goto L1c
        L23:
            java.lang.String r0 = "OUID_STATUS"
            if (r4 != r0) goto L2a
            java.lang.String r4 = "FALSE"
            goto L2c
        L2a:
            java.lang.String r4 = ""
        L2c:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.stdid.sdk.c.a(java.lang.String):java.lang.String");
    }

    @Override // s_a.s_a.s_a.a.c
    public void a(Context context, String str, String str2) {
        b.a.f7171a.a(context, str, str2);
    }
}
