package com.zx.a.I8b7;

import android.annotation.SuppressLint;
import android.content.ComponentName;
import android.content.ContentProviderClient;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.text.TextUtils;
import android.util.Base64;
import java.security.MessageDigest;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class h1 {

    /* renamed from: a, reason: collision with root package name */
    public static final a f12644a;
    public static volatile h1 b = null;
    public static Context c = null;
    public static boolean d = false;

    public interface a {
        boolean a(Context context);

        String b(Context context);

        boolean c(Context context);
    }

    public static class b implements a {
        public static String f = null;
        public static boolean g = false;
        public static boolean h = false;
        public static final CountDownLatch i = new CountDownLatch(1);

        /* renamed from: a, reason: collision with root package name */
        public final String f12645a;
        public final String b;
        public final String c;
        public final String d;
        public e e;

        public b(String str, String str2, String str3, String str4) {
            this.f12645a = str;
            this.b = str2;
            this.c = str3;
            this.d = str4;
        }

        public int a() {
            return 1;
        }

        public String b() {
            return null;
        }

        @Override // com.zx.a.I8b7.h1.a
        public boolean c(Context context) {
            long longVersionCode;
            if (h) {
                return g;
            }
            boolean z = false;
            if (context == null || TextUtils.isEmpty(this.f12645a)) {
                g = false;
            } else {
                try {
                    PackageInfo a2 = t3.a(this.f12645a, 0);
                    if (Build.VERSION.SDK_INT >= 28) {
                        if (a2 != null) {
                            longVersionCode = a2.getLongVersionCode();
                            if (longVersionCode >= 1) {
                                return true;
                            }
                        }
                        return false;
                    }
                    if (a2 != null && a2.versionCode >= 1) {
                        z = true;
                    }
                    g = z;
                } catch (Throwable unused) {
                    return false;
                }
            }
            h = true;
            return g;
        }

        public String d(Context context) {
            return null;
        }

        public String e(Context context) {
            return null;
        }

        @Override // com.zx.a.I8b7.h1.a
        public boolean a(Context context) {
            if (context == null || TextUtils.isEmpty(this.f12645a)) {
                return false;
            }
            if (this.e == null) {
                this.e = new e(this.d, i);
            }
            Intent intent = new Intent();
            if (TextUtils.isEmpty(this.b)) {
                intent.setPackage(this.f12645a);
            } else {
                intent.setComponent(new ComponentName(this.f12645a, this.b));
            }
            if (!TextUtils.isEmpty(this.c)) {
                intent.setAction(this.c);
            }
            return this.e.a(context, intent);
        }

        @Override // com.zx.a.I8b7.h1.a
        public String b(Context context) {
            e eVar;
            d dVar;
            e eVar2;
            if (!TextUtils.isEmpty(f) || (eVar = this.e) == null || (dVar = eVar.f12648a) == null) {
                return f;
            }
            try {
                String a2 = dVar.a(d(context), e(context), b(), a());
                f = a2;
                if (!TextUtils.isEmpty(a2) && (eVar2 = this.e) != null) {
                    context.unbindService(eVar2);
                }
            } catch (Throwable unused) {
            }
            return f;
        }
    }

    public static class c implements a {
        public static String e = null;
        public static boolean f = false;

        /* renamed from: a, reason: collision with root package name */
        public String f12646a;
        public String b;
        public String[] c;
        public boolean d = false;

        public c(String str, String str2) {
            this.f12646a = str;
            this.b = str2;
        }

        @Override // com.zx.a.I8b7.h1.a
        public boolean a(Context context) {
            return true;
        }

        /* JADX WARN: Code restructure failed: missing block: B:7:0x0044, code lost:
        
            if (r8 != null) goto L13;
         */
        @Override // com.zx.a.I8b7.h1.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public java.lang.String b(android.content.Context r8) {
            /*
                r7 = this;
                java.lang.String r0 = com.zx.a.I8b7.h1.c.e
                boolean r0 = android.text.TextUtils.isEmpty(r0)
                if (r0 == 0) goto L57
                java.lang.String r0 = "content://"
                java.lang.StringBuilder r0 = com.zx.a.I8b7.q3.a(r0)
                java.lang.String r1 = r7.f12646a
                r0.append(r1)
                java.lang.String r1 = "/"
                r0.append(r1)
                java.lang.String r1 = r7.b
                r0.append(r1)
                java.lang.String r0 = r0.toString()
                android.net.Uri r2 = android.net.Uri.parse(r0)
                r0 = 0
                android.content.ContentResolver r1 = r8.getContentResolver()     // Catch: java.lang.Throwable -> L47
                java.lang.String[] r5 = r7.c     // Catch: java.lang.Throwable -> L47
                r6 = 0
                r3 = 0
                r4 = 0
                android.database.Cursor r8 = r1.query(r2, r3, r4, r5, r6)     // Catch: java.lang.Throwable -> L47
                if (r8 == 0) goto L44
                r8.moveToFirst()     // Catch: java.lang.Throwable -> L48
                java.lang.String r1 = "value"
                int r1 = r8.getColumnIndex(r1)     // Catch: java.lang.Throwable -> L48
                java.lang.String r1 = r8.getString(r1)     // Catch: java.lang.Throwable -> L48
                com.zx.a.I8b7.h1.c.e = r1     // Catch: java.lang.Throwable -> L48
            L44:
                if (r8 == 0) goto L57
                goto L4c
            L47:
                r8 = r0
            L48:
                com.zx.a.I8b7.h1.c.e = r0     // Catch: java.lang.Throwable -> L50
                if (r8 == 0) goto L57
            L4c:
                r8.close()
                goto L57
            L50:
                r0 = move-exception
                if (r8 == 0) goto L56
                r8.close()
            L56:
                throw r0
            L57:
                java.lang.String r8 = com.zx.a.I8b7.h1.c.e
                return r8
            */
            throw new UnsupportedOperationException("Method not decompiled: com.zx.a.I8b7.h1.c.b(android.content.Context):java.lang.String");
        }

        @Override // com.zx.a.I8b7.h1.a
        public boolean c(Context context) {
            if (this.d) {
                return f;
            }
            if (context == null) {
                return false;
            }
            try {
                PackageManager d = j4.d(context);
                f = (d == null || d.resolveContentProvider(this.f12646a, 0) == null) ? false : true;
            } catch (Throwable unused) {
                f = false;
            }
            this.d = true;
            return f;
        }
    }

    public static class d implements IInterface {

        /* renamed from: a, reason: collision with root package name */
        public IBinder f12647a;
        public String b;

        public d(IBinder iBinder, String str) {
            this.f12647a = iBinder;
            this.b = str;
        }

        public String a(String str, String str2, String str3, int i) {
            Parcel obtain = Parcel.obtain();
            Parcel obtain2 = Parcel.obtain();
            try {
                try {
                    obtain.writeInterfaceToken(this.b);
                    if (!TextUtils.isEmpty(str)) {
                        obtain.writeString(str);
                    }
                    if (!TextUtils.isEmpty(str2)) {
                        obtain.writeString(str2);
                    }
                    if (!TextUtils.isEmpty(str3)) {
                        obtain.writeString(str3);
                    }
                    this.f12647a.transact(i, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readString();
                } catch (Exception unused) {
                    return "";
                }
            } catch (Throwable unused2) {
                obtain.recycle();
                obtain2.recycle();
                return "";
            }
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this.f12647a;
        }
    }

    public static class e implements ServiceConnection {

        /* renamed from: a, reason: collision with root package name */
        public d f12648a;
        public String b;
        public CountDownLatch c;
        public IBinder d;

        public e(String str, CountDownLatch countDownLatch) {
            this.b = str;
            this.c = countDownLatch;
        }

        public boolean a(Context context, Intent intent) {
            d dVar;
            if (this.f12648a != null) {
                return true;
            }
            try {
                boolean bindService = context.bindService(intent, this, 1);
                this.c.await(1L, TimeUnit.SECONDS);
                IBinder iBinder = this.d;
                String str = this.b;
                if (iBinder == null) {
                    dVar = null;
                } else {
                    IInterface queryLocalInterface = iBinder.queryLocalInterface(str);
                    dVar = queryLocalInterface instanceof d ? (d) queryLocalInterface : new d(iBinder, str);
                }
                this.f12648a = dVar;
                return bindService;
            } catch (Throwable unused) {
                return false;
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            try {
                this.d = iBinder;
                this.c.countDown();
            } catch (Throwable unused) {
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            this.f12648a = null;
            this.d = null;
        }
    }

    public static class f extends b {
        public f() {
            super(a("Y29tLmFzdXMubXNhLlN1cHBsZW1lbnRhcnlESUQ="), a("Y29tLmFzdXMubXNhLlN1cHBsZW1lbnRhcnlESUQuU3VwcGxlbWVudGFyeURJRFNlcnZpY2U="), a("Y29tLmFzdXMubXNhLmFjdGlvbi5BQ0NFU1NfRElE"), a("Y29tLmFzdXMubXNhLlN1cHBsZW1lbnRhcnlESUQuSURpZEFpZGxJbnRlcmZhY2U="));
        }

        @Override // com.zx.a.I8b7.h1.b
        public int a() {
            return 2;
        }

        public static String a(String str) {
            return new String(Base64.decode(str, 0));
        }
    }

    public static class g extends b {
        public g() {
            super("com.coolpad.deviceidsupport", "com.coolpad.deviceidsupport.DeviceIdService", null, "com.coolpad.deviceidsupport.IDeviceIdManager");
        }

        @Override // com.zx.a.I8b7.h1.b
        public int a() {
            return 2;
        }
    }

    public static class h extends b {
        public h() {
            super("com.huawei.hwid", null, "com.uodis.opendevice.OPENIDS_SERVICE", "com.uodis.opendevice.aidl.OpenDeviceIdentifierService");
        }
    }

    public static class i extends c {
        public i() {
            super("com.meizu.flyme.openidsdk", "");
        }

        @Override // com.zx.a.I8b7.h1.c, com.zx.a.I8b7.h1.a
        public String b(Context context) {
            this.c = new String[]{com.hihonor.adsdk.base.g.j.e.a.hnadsw};
            return super.b(context);
        }

        @Override // com.zx.a.I8b7.h1.c, com.zx.a.I8b7.h1.a
        public boolean c(Context context) {
            if (super.c(context)) {
                c.f = true;
            } else {
                try {
                    Cursor query = context.getContentResolver().query(Uri.parse("content://com.meizu.flyme.openidsdk/"), null, null, new String[]{"support"}, null);
                    if (query == null) {
                        return false;
                    }
                    query.moveToFirst();
                    int columnIndex = query.getColumnIndex("value");
                    if (columnIndex >= 0) {
                        String string = query.getString(columnIndex);
                        if (TextUtils.isEmpty(string)) {
                            return false;
                        }
                        c.f = "0".equals(string);
                    } else {
                        c.f = false;
                    }
                } catch (Throwable unused) {
                    c.f = false;
                    return false;
                }
            }
            this.d = true;
            return c.f;
        }
    }

    public static class j implements a {

        /* renamed from: a, reason: collision with root package name */
        public boolean f12649a = false;
        public boolean b = false;
        public String c = null;

        @Override // com.zx.a.I8b7.h1.a
        public boolean a(Context context) {
            return true;
        }

        @Override // com.zx.a.I8b7.h1.a
        public String b(Context context) {
            Bundle bundle;
            try {
                if (TextUtils.isEmpty(this.c)) {
                    ContentProviderClient acquireContentProviderClient = context.getContentResolver().acquireContentProviderClient(Uri.parse("content://cn.nubia.identity/identity"));
                    if (acquireContentProviderClient != null) {
                        bundle = acquireContentProviderClient.call("getOAID", null, null);
                        try {
                            Class.forName("android.content.ContentProviderClient").getMethod("close", null).invoke(acquireContentProviderClient, null);
                        } catch (Throwable unused) {
                        }
                    } else {
                        bundle = null;
                    }
                    if (bundle == null) {
                        return this.c;
                    }
                    if (bundle.getInt("code", -1) == 0) {
                        this.c = bundle.getString("id");
                    }
                }
            } catch (Throwable unused2) {
                this.c = null;
            }
            return this.c;
        }

        @Override // com.zx.a.I8b7.h1.a
        public boolean c(Context context) {
            if (this.b) {
                return this.f12649a;
            }
            if (context == null) {
                return false;
            }
            try {
                PackageManager d = j4.d(context);
                this.f12649a = (d == null || d.resolveContentProvider("cn.nubia.identity", 0) == null) ? false : true;
            } catch (Throwable unused) {
                this.f12649a = false;
            }
            this.b = true;
            return this.f12649a;
        }
    }

    public static class k extends b {
        public String j;
        public String k;

        public k() {
            super("com.heytap.openid", "com.heytap.openid.IdentifyService", "action.com.heytap.openid.OPEN_ID_SERVICE", "com.heytap.openid.IOpenID");
        }

        @Override // com.zx.a.I8b7.h1.b
        public String b() {
            return "OUID";
        }

        @Override // com.zx.a.I8b7.h1.b
        public String d(Context context) {
            if (TextUtils.isEmpty(this.k)) {
                this.k = context.getPackageName();
            }
            return this.k;
        }

        @Override // com.zx.a.I8b7.h1.b
        @SuppressLint({"PackageManagerGetSignatures"})
        public String e(Context context) {
            if (TextUtils.isEmpty(this.j)) {
                try {
                    if (TextUtils.isEmpty(this.k)) {
                        this.k = context.getPackageName();
                    }
                    String str = this.k;
                    this.k = str;
                    Signature[] signatureArr = t3.a(str, 64).signatures;
                    if (signatureArr != null && signatureArr.length > 0) {
                        byte[] digest = MessageDigest.getInstance("SHA1").digest(signatureArr[0].toByteArray());
                        StringBuilder sb = new StringBuilder();
                        for (byte b : digest) {
                            sb.append(Integer.toHexString((b & 255) | 256).substring(1, 3));
                        }
                        this.j = sb.toString();
                    }
                } catch (Throwable unused) {
                }
            }
            return this.j;
        }
    }

    public static class l extends b {
        public l() {
            super("com.samsung.android.deviceidservice", "com.samsung.android.deviceidservice.DeviceIdService", null, "com.samsung.android.deviceidservice.IDeviceIdService");
        }
    }

    public static class m extends c {
        public m() {
            super("com.vivo.vms.IdProvider", "IdentifierId/OAID");
        }
    }

    public static class n implements a {
        public static String b;

        /* renamed from: a, reason: collision with root package name */
        public Class<?> f12650a = null;

        @Override // com.zx.a.I8b7.h1.a
        public boolean a(Context context) {
            return true;
        }

        @Override // com.zx.a.I8b7.h1.a
        public String b(Context context) {
            if (TextUtils.isEmpty(b)) {
                try {
                    b = String.valueOf(this.f12650a.getMethod("getOAID", Context.class).invoke(this.f12650a.newInstance(), context));
                } catch (Throwable unused) {
                    b = null;
                }
            }
            return b;
        }

        @Override // com.zx.a.I8b7.h1.a
        @SuppressLint({"PrivateApi"})
        public boolean c(Context context) {
            try {
                this.f12650a = Class.forName("com.android.id.impl.IdProviderImpl");
                return true;
            } catch (Throwable unused) {
                return false;
            }
        }
    }

    public static class o extends b {
        public o() {
            super("com.zui.deviceidservice", "com.zui.deviceidservice.DeviceidService", null, "com.zui.deviceidservice.IDeviceidInterface");
        }
    }

    static {
        a oVar;
        String upperCase = Build.MANUFACTURER.toUpperCase();
        upperCase.getClass();
        switch (upperCase) {
            case "LENOVO":
            case "ZUI":
            case "ZUK":
            case "MOTOLORA":
                oVar = new o();
                break;
            case "REALME":
            case "ONEPLUS":
            case "OPPO":
                oVar = new k();
                break;
            case "SAMSUNG":
                oVar = new l();
                break;
            case "XIAOMI":
            case "BLACKSHARK":
            case "REDMI":
                oVar = new n();
                break;
            case "ASUS":
                oVar = new f();
                break;
            case "IQOO":
            case "VIVO":
                oVar = new m();
                break;
            case "HONOR":
            case "HUA_WEI":
            case "HUAWEI":
                oVar = new h();
                break;
            case "MEIZU":
                oVar = new i();
                break;
            case "NUBIA":
                oVar = new j();
                break;
            case "COOLPAD":
                oVar = new g();
                break;
            default:
                oVar = null;
                break;
        }
        f12644a = oVar;
    }

    public static h1 a() {
        if (b == null) {
            synchronized (h1.class) {
                try {
                    if (b == null) {
                        b = new h1();
                    }
                } finally {
                }
            }
        }
        return b;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String a(android.content.Context r4) {
        /*
            r3 = this;
            com.zx.a.I8b7.h1$a r0 = com.zx.a.I8b7.h1.f12644a
            if (r0 == 0) goto L22
            if (r4 != 0) goto L7
            goto L22
        L7:
            android.content.Context r4 = r4.getApplicationContext()
            com.zx.a.I8b7.h1.c = r4
            if (r4 != 0) goto L10
            goto L15
        L10:
            boolean r4 = r0.c(r4)     // Catch: java.lang.Throwable -> L15
            goto L16
        L15:
            r4 = 0
        L16:
            if (r4 == 0) goto L22
            com.zx.a.I8b7.h1$a r4 = com.zx.a.I8b7.h1.f12644a
            android.content.Context r0 = com.zx.a.I8b7.h1.c
            boolean r4 = r4.a(r0)
            com.zx.a.I8b7.h1.d = r4
        L22:
            boolean r4 = com.zx.a.I8b7.h1.d
            r0 = 0
            if (r4 == 0) goto L37
            android.content.Context r1 = com.zx.a.I8b7.h1.c     // Catch: java.lang.Throwable -> L37
            if (r1 != 0) goto L2c
            goto L37
        L2c:
            com.zx.a.I8b7.h1$a r2 = com.zx.a.I8b7.h1.f12644a     // Catch: java.lang.Throwable -> L37
            if (r2 == 0) goto L37
            if (r4 != 0) goto L33
            goto L37
        L33:
            java.lang.String r0 = r2.b(r1)     // Catch: java.lang.Throwable -> L37
        L37:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.zx.a.I8b7.h1.a(android.content.Context):java.lang.String");
    }
}
