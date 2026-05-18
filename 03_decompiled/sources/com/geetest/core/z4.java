package com.geetest.core;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.text.TextUtils;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public class z4 {

    /* renamed from: a, reason: collision with root package name */
    public static final c f4401a;
    public static Context b = null;
    public static boolean c = false;
    public static PackageManager d;

    public static class a extends e {
        public a() {
            super("com.huawei.hwid", null, "com.uodis.opendevice.OPENIDS_SERVICE", "com.uodis.opendevice.aidl.OpenDeviceIdentifierService");
        }
    }

    public static class b implements IInterface {

        /* renamed from: a, reason: collision with root package name */
        public final IBinder f4402a;
        public final String b;

        public b(IBinder iBinder, String str) {
            this.f4402a = iBinder;
            this.b = str;
        }

        public final String a(String str, String str2, String str3, int i) {
            Parcel obtain = Parcel.obtain();
            Parcel obtain2 = Parcel.obtain();
            try {
                try {
                    obtain.writeInterfaceToken(this.b);
                    if (!TextUtils.isEmpty(null)) {
                        obtain.writeString(null);
                    }
                    if (!TextUtils.isEmpty(null)) {
                        obtain.writeString(null);
                    }
                    if (!TextUtils.isEmpty(null)) {
                        obtain.writeString(null);
                    }
                    this.f4402a.transact(i, obtain, obtain2, 0);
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
        public final IBinder asBinder() {
            return this.f4402a;
        }
    }

    public interface c {
    }

    public static class d implements ServiceConnection {

        /* renamed from: a, reason: collision with root package name */
        public b f4403a;
        public final String b;
        public final CountDownLatch c;
        public IBinder d;

        public d(String str, CountDownLatch countDownLatch) {
            this.b = str;
            this.c = countDownLatch;
        }

        public final boolean a(Context context, Intent intent) {
            b bVar;
            if (this.f4403a != null) {
                return true;
            }
            try {
                boolean bindService = context.bindService(intent, this, 1);
                this.c.await(1L, TimeUnit.SECONDS);
                IBinder iBinder = this.d;
                String str = this.b;
                if (iBinder == null) {
                    bVar = null;
                } else {
                    IInterface queryLocalInterface = iBinder.queryLocalInterface(str);
                    bVar = queryLocalInterface instanceof b ? (b) queryLocalInterface : new b(iBinder, str);
                }
                this.f4403a = bVar;
                return bindService;
            } catch (Throwable unused) {
                return false;
            }
        }

        @Override // android.content.ServiceConnection
        public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            try {
                this.d = iBinder;
                this.c.countDown();
            } catch (Throwable unused) {
            }
        }

        @Override // android.content.ServiceConnection
        public final void onServiceDisconnected(ComponentName componentName) {
            this.f4403a = null;
            this.d = null;
        }
    }

    public static class e implements c {
        public static String f = null;
        public static boolean g = false;
        public static boolean h = false;
        public static final CountDownLatch i = new CountDownLatch(1);

        /* renamed from: a, reason: collision with root package name */
        public final String f4404a;
        public final String b = null;
        public final String c;
        public final String d;
        public d e;

        public e(String str, String str2, String str3, String str4) {
            this.f4404a = str;
            this.c = str3;
            this.d = str4;
        }

        public boolean a(Context context) {
            long longVersionCode;
            if (h) {
                return g;
            }
            boolean z = false;
            if (context == null || TextUtils.isEmpty(this.f4404a)) {
                g = false;
            } else {
                try {
                    if (z4.d == null) {
                        z4.d = context.getPackageManager();
                    }
                    PackageInfo packageInfo = z4.d.getPackageInfo(this.f4404a, 0);
                    if (Build.VERSION.SDK_INT >= 28) {
                        if (packageInfo != null) {
                            longVersionCode = packageInfo.getLongVersionCode();
                            if (longVersionCode >= 1) {
                                return true;
                            }
                        }
                        return false;
                    }
                    if (packageInfo != null && packageInfo.versionCode > 0) {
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
    }

    static {
        Build.MANUFACTURER.toUpperCase();
        f4401a = new a();
    }

    public static String a(Context context) {
        c cVar;
        d dVar;
        b bVar;
        d dVar2;
        boolean z;
        c cVar2 = f4401a;
        if (cVar2 != null && context != null) {
            Context applicationContext = context.getApplicationContext();
            b = applicationContext;
            if (applicationContext != null) {
                try {
                    if (((e) cVar2).a(applicationContext)) {
                        Context context2 = b;
                        e eVar = (e) cVar2;
                        eVar.getClass();
                        if (context2 == null || TextUtils.isEmpty(eVar.f4404a)) {
                            z = false;
                        } else {
                            if (eVar.e == null) {
                                eVar.e = new d(eVar.d, e.i);
                            }
                            Intent intent = new Intent();
                            if (TextUtils.isEmpty(eVar.b)) {
                                intent.setPackage(eVar.f4404a);
                            } else {
                                intent.setComponent(new ComponentName(eVar.f4404a, eVar.b));
                            }
                            if (!TextUtils.isEmpty(eVar.c)) {
                                intent.setAction(eVar.c);
                            }
                            z = eVar.e.a(context2, intent);
                        }
                        c = z;
                    }
                } catch (Throwable unused) {
                }
            }
        }
        boolean z2 = c;
        if (!z2) {
            return null;
        }
        try {
            Context context3 = b;
            if (context3 == null || (cVar = f4401a) == null || !z2) {
                return null;
            }
            e eVar2 = (e) cVar;
            if (TextUtils.isEmpty(e.f) && (dVar = eVar2.e) != null && (bVar = dVar.f4403a) != null) {
                try {
                    String a2 = bVar.a(null, null, null, 1);
                    e.f = a2;
                    if (!TextUtils.isEmpty(a2) && (dVar2 = eVar2.e) != null) {
                        context3.unbindService(dVar2);
                    }
                } catch (Throwable unused2) {
                }
            }
            return e.f;
        } catch (Throwable unused3) {
            return null;
        }
    }
}
