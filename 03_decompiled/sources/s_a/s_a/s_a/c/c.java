package s_a.s_a.s_a.c;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import s_a.s_a.s_a.c.b;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes9.dex */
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
                s_a.s_a.s_a.c.c r2 = s_a.s_a.s_a.c.c.this
                s_a.s_a.s_a.a r0 = s_a.s_a.s_a.a.AbstractBinderC1252a.a(r3)
                r2.f12787a = r0
                s_a.s_a.s_a.c.c r2 = s_a.s_a.s_a.c.c.this     // Catch: java.lang.Exception -> L16 android.os.RemoteException -> L18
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
                java.lang.String r3 = "1067"
            L1c:
                s_a.s_a.s_a.c.h.a(r3, r2)
                goto L23
            L20:
                java.lang.String r3 = "1028"
                goto L1c
            L23:
                s_a.s_a.s_a.c.c r2 = s_a.s_a.s_a.c.c.this
                java.lang.Object r2 = r2.d
                monitor-enter(r2)
                java.lang.String r3 = "2015"
                s_a.s_a.s_a.c.h.a(r3)     // Catch: java.lang.Throwable -> L36
                s_a.s_a.s_a.c.c r3 = s_a.s_a.s_a.c.c.this     // Catch: java.lang.Throwable -> L36
                java.lang.Object r3 = r3.d     // Catch: java.lang.Throwable -> L36
                r3.notify()     // Catch: java.lang.Throwable -> L36
                monitor-exit(r2)     // Catch: java.lang.Throwable -> L36
                return
            L36:
                r3 = move-exception
                monitor-exit(r2)     // Catch: java.lang.Throwable -> L36
                throw r3
            */
            throw new UnsupportedOperationException("Method not decompiled: s_a.s_a.s_a.c.c.a.onServiceConnected(android.content.ComponentName, android.os.IBinder):void");
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            h.a("2016");
            c.this.f12787a = null;
        }
    }

    public static class b {

        /* renamed from: a, reason: collision with root package name */
        public static final c f12797a = new c();
    }

    public c() {
        this.e = new a();
    }

    @Override // s_a.s_a.s_a.a.c
    public Intent a() {
        Intent intent = new Intent();
        intent.setComponent(new ComponentName(s_a.s_a.s_a.c.a.a("Y29tLmhleXRhcC5vcGVuaWQ="), s_a.s_a.s_a.c.a.a("Y29tLmhleXRhcC5vcGVuaWQuSWRlbnRpZnlTZXJ2aWNl")));
        intent.setAction(s_a.s_a.s_a.c.a.a("YWN0aW9uLmNvbS5oZXl0YXAub3BlbmlkLk9QRU5fSURfU0VSVklDRQ=="));
        h.a("2012");
        return intent;
    }

    @Override // s_a.s_a.s_a.a.c
    public boolean b(String str) {
        return b.C1256b.f12795a.b(str);
    }

    @Override // s_a.s_a.s_a.a.c
    public boolean c(String str) {
        return b.C1256b.f12795a.a(str);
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
            s_a.s_a.s_a.a r0 = (s_a.s_a.s_a.a) r0     // Catch: java.lang.Exception -> L9 java.lang.NullPointerException -> Lb
            java.lang.String r1 = r3.b     // Catch: java.lang.Exception -> L9 java.lang.NullPointerException -> Lb
            java.lang.String r2 = r3.c     // Catch: java.lang.Exception -> L9 java.lang.NullPointerException -> Lb
            java.lang.String r4 = r0.a(r1, r2, r4)     // Catch: java.lang.Exception -> L9 java.lang.NullPointerException -> Lb
        L19:
            return r4
        L1a:
            java.lang.String r1 = "1070"
        L1c:
            s_a.s_a.s_a.c.h.a(r1, r0)
            goto L23
        L20:
            java.lang.String r1 = "1027"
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
        throw new UnsupportedOperationException("Method not decompiled: s_a.s_a.s_a.c.c.a(java.lang.String):java.lang.String");
    }

    @Override // s_a.s_a.s_a.a.c
    public void a(Context context, String str, String str2) {
        b.C1256b.f12795a.a(context, str, str2);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0052 A[Catch: Exception -> 0x0049, NameNotFoundException -> 0x004b, TRY_LEAVE, TryCatch #2 {NameNotFoundException -> 0x004b, Exception -> 0x0049, blocks: (B:3:0x001d, B:5:0x002c, B:7:0x0030, B:9:0x0038, B:14:0x0052, B:17:0x0058, B:20:0x005c, B:22:0x0060, B:26:0x006a, B:24:0x0072, B:27:0x007c, B:31:0x0086, B:33:0x008b, B:36:0x0075), top: B:2:0x001d }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean a(android.content.Context r9) {
        /*
            r8 = this;
            r8.h = r9
            java.lang.String r9 = "Y29tLmhleXRhcC5vcGVuaWQ="
            java.lang.String r9 = s_a.s_a.s_a.c.a.a(r9)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "2008:"
            r0.append(r1)
            r0.append(r9)
            java.lang.String r0 = r0.toString()
            s_a.s_a.s_a.c.h.a(r0)
            r0 = 0
            android.content.Context r1 = r8.h     // Catch: java.lang.Exception -> L49 android.content.pm.PackageManager.NameNotFoundException -> L4b
            android.content.pm.PackageManager r1 = r1.getPackageManager()     // Catch: java.lang.Exception -> L49 android.content.pm.PackageManager.NameNotFoundException -> L4b
            r2 = 8
            android.content.pm.PackageInfo r1 = r1.getPackageInfo(r9, r2)     // Catch: java.lang.Exception -> L49 android.content.pm.PackageManager.NameNotFoundException -> L4b
            r2 = 1
            if (r1 == 0) goto L4f
            int r3 = r1.versionCode     // Catch: java.lang.Exception -> L49 android.content.pm.PackageManager.NameNotFoundException -> L4b
            if (r3 < r2) goto L4f
            android.content.Context r3 = r8.h     // Catch: java.lang.Exception -> L49 android.content.pm.PackageManager.NameNotFoundException -> L4b
            int r4 = android.os.Build.VERSION.SDK_INT     // Catch: java.lang.Exception -> L49 android.content.pm.PackageManager.NameNotFoundException -> L4b
            r5 = 29
            if (r4 >= r5) goto L4d
            java.lang.String r4 = "android"
            java.lang.String r4 = s_a.s_a.s_a.c.a.b(r3, r4)     // Catch: java.lang.Exception -> L49 android.content.pm.PackageManager.NameNotFoundException -> L4b
            java.lang.String r9 = s_a.s_a.s_a.c.a.b(r3, r9)     // Catch: java.lang.Exception -> L49 android.content.pm.PackageManager.NameNotFoundException -> L4b
            boolean r9 = r4.equals(r9)     // Catch: java.lang.Exception -> L49 android.content.pm.PackageManager.NameNotFoundException -> L4b
            if (r9 == 0) goto L4f
            goto L4d
        L49:
            r9 = move-exception
            goto L8e
        L4b:
            r9 = move-exception
            goto L94
        L4d:
            r9 = r2
            goto L50
        L4f:
            r9 = r0
        L50:
            if (r9 == 0) goto L8d
            android.content.pm.ProviderInfo[] r3 = r1.providers     // Catch: java.lang.Exception -> L49 android.content.pm.PackageManager.NameNotFoundException -> L4b
            java.lang.String r4 = "com.oplus.omes.oaid_status_provider"
            if (r3 == 0) goto L75
            int r5 = r3.length     // Catch: java.lang.Exception -> L49 android.content.pm.PackageManager.NameNotFoundException -> L4b
            if (r5 != 0) goto L5c
            goto L75
        L5c:
            int r5 = r3.length     // Catch: java.lang.Exception -> L49 android.content.pm.PackageManager.NameNotFoundException -> L4b
            r6 = r0
        L5e:
            if (r6 >= r5) goto L7c
            r7 = r3[r6]     // Catch: java.lang.Exception -> L49 android.content.pm.PackageManager.NameNotFoundException -> L4b
            java.lang.String r7 = r7.authority     // Catch: java.lang.Exception -> L49 android.content.pm.PackageManager.NameNotFoundException -> L4b
            boolean r7 = r7.equals(r4)     // Catch: java.lang.Exception -> L49 android.content.pm.PackageManager.NameNotFoundException -> L4b
            if (r7 == 0) goto L72
            r8.k = r2     // Catch: java.lang.Exception -> L49 android.content.pm.PackageManager.NameNotFoundException -> L4b
            java.lang.String r3 = "2053"
            s_a.s_a.s_a.c.h.a(r3)     // Catch: java.lang.Exception -> L49 android.content.pm.PackageManager.NameNotFoundException -> L4b
            goto L7c
        L72:
            int r6 = r6 + 1
            goto L5e
        L75:
            java.lang.String r3 = "IDHelper"
            java.lang.String r4 = "1089"
            android.util.Log.e(r3, r4)     // Catch: java.lang.Exception -> L49 android.content.pm.PackageManager.NameNotFoundException -> L4b
        L7c:
            int r3 = android.os.Build.VERSION.SDK_INT     // Catch: java.lang.Exception -> L49 android.content.pm.PackageManager.NameNotFoundException -> L4b
            r4 = 27
            if (r3 == r4) goto L86
            r4 = 26
            if (r3 != r4) goto L8d
        L86:
            int r1 = r1.versionCode     // Catch: java.lang.Exception -> L49 android.content.pm.PackageManager.NameNotFoundException -> L4b
            r3 = 7
            if (r1 < r3) goto L8d
            r8.j = r2     // Catch: java.lang.Exception -> L49 android.content.pm.PackageManager.NameNotFoundException -> L4b
        L8d:
            return r9
        L8e:
            java.lang.String r1 = "1069"
        L90:
            s_a.s_a.s_a.c.h.a(r1, r9)
            goto L97
        L94:
            java.lang.String r1 = "1068"
            goto L90
        L97:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: s_a.s_a.s_a.c.c.a(android.content.Context):boolean");
    }
}
