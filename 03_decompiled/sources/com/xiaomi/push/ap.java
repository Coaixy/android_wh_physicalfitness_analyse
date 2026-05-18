package com.xiaomi.push;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.PackageInfo;
import android.content.pm.Signature;
import android.os.Build;
import android.os.IBinder;
import android.os.Looper;
import android.os.Parcel;
import java.security.MessageDigest;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
class ap implements aj {

    /* renamed from: a, reason: collision with root package name */
    private static boolean f12051a;

    /* renamed from: a, reason: collision with other field name */
    private Context f160a;

    /* renamed from: a, reason: collision with other field name */
    private ServiceConnection f161a;

    /* renamed from: a, reason: collision with other field name */
    private volatile int f159a = 0;

    /* renamed from: a, reason: collision with other field name */
    private volatile a f162a = null;

    /* renamed from: a, reason: collision with other field name */
    private final Object f163a = new Object();

    public class a {

        /* renamed from: a, reason: collision with other field name */
        String f164a;
        String b;
        String c;
        String d;

        private a() {
            this.f164a = null;
            this.b = null;
            this.c = null;
            this.d = null;
        }
    }

    public class b implements ServiceConnection {
        private b() {
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, final IBinder iBinder) {
            if (ap.this.f162a != null) {
                return;
            }
            new Thread(new Runnable() { // from class: com.xiaomi.push.ap.b.1
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        String packageName = ap.this.f160a.getPackageName();
                        String b = ap.this.b();
                        a aVar = new a();
                        aVar.b = c.a(iBinder, packageName, b, "OUID");
                        ap.this.f162a = aVar;
                        ap.this.m226b();
                        ap.this.f159a = 2;
                        synchronized (ap.this.f163a) {
                            try {
                                ap.this.f163a.notifyAll();
                            } catch (Exception unused) {
                            }
                        }
                    } catch (Exception unused2) {
                        ap.this.m226b();
                        ap.this.f159a = 2;
                        synchronized (ap.this.f163a) {
                            try {
                                ap.this.f163a.notifyAll();
                            } catch (Exception unused3) {
                            }
                        }
                    } catch (Throwable th) {
                        ap.this.m226b();
                        ap.this.f159a = 2;
                        synchronized (ap.this.f163a) {
                            try {
                                ap.this.f163a.notifyAll();
                            } catch (Exception unused4) {
                            }
                            throw th;
                        }
                    }
                }
            }).start();
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
        }
    }

    public static class c {
        public static String a(IBinder iBinder, String str, String str2, String str3) {
            Parcel obtain = Parcel.obtain();
            Parcel obtain2 = Parcel.obtain();
            try {
                obtain.writeInterfaceToken("com.heytap.openid.IOpenID");
                obtain.writeString(str);
                obtain.writeString(str2);
                obtain.writeString(str3);
                iBinder.transact(1, obtain, obtain2, 0);
                obtain2.readException();
                return obtain2.readString();
            } finally {
                obtain2.recycle();
                obtain.recycle();
            }
        }
    }

    public ap(Context context) {
        this.f160a = context;
        a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String b() {
        try {
            Signature[] signatureArr = this.f160a.getPackageManager().getPackageInfo(this.f160a.getPackageName(), 64).signatures;
            MessageDigest messageDigest = MessageDigest.getInstance("SHA1");
            StringBuilder sb = new StringBuilder();
            for (byte b2 : messageDigest.digest(signatureArr[0].toByteArray())) {
                sb.append(Integer.toHexString((b2 & 255) | 256).substring(1, 3));
            }
            return sb.toString();
        } catch (Exception unused) {
            return "";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b, reason: collision with other method in class */
    public void m226b() {
        ServiceConnection serviceConnection = this.f161a;
        if (serviceConnection != null) {
            try {
                this.f160a.unbindService(serviceConnection);
            } catch (Exception unused) {
            }
        }
    }

    @Override // com.xiaomi.push.aj
    /* renamed from: a */
    public String mo219a() {
        a("getOAID");
        if (this.f162a == null) {
            return null;
        }
        return this.f162a.b;
    }

    private void a() {
        boolean z;
        this.f161a = new b();
        Intent intent = new Intent();
        intent.setClassName("com.heytap.openid", "com.heytap.openid.IdentifyService");
        intent.setAction("action.com.heytap.openid.OPEN_ID_SERVICE");
        try {
            z = this.f160a.bindService(intent, this.f161a, 1);
        } catch (Exception unused) {
            z = false;
        }
        this.f159a = z ? 1 : 2;
    }

    private void a(String str) {
        if (this.f159a != 1 || Looper.myLooper() == Looper.getMainLooper()) {
            return;
        }
        synchronized (this.f163a) {
            try {
                com.xiaomi.channel.commonutils.logger.b.m131a("oppo's " + str + " wait...");
                this.f163a.wait(3000L);
            } catch (Exception unused) {
            }
        }
    }

    @Override // com.xiaomi.push.aj
    /* renamed from: a */
    public boolean mo220a() {
        return f12051a;
    }

    public static boolean a(Context context) {
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo("com.heytap.openid", 128);
            if (packageInfo != null) {
                long longVersionCode = Build.VERSION.SDK_INT >= 28 ? packageInfo.getLongVersionCode() : packageInfo.versionCode;
                boolean z = (packageInfo.applicationInfo.flags & 1) != 0;
                f12051a = longVersionCode >= 1;
                if (z) {
                    return true;
                }
            }
        } catch (Exception unused) {
        }
        return false;
    }
}
