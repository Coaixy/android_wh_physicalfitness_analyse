package com.xiaomi.push;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.PackageInfo;
import android.os.IBinder;
import android.os.Looper;
import android.os.Parcel;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
class ai implements aj {

    /* renamed from: a, reason: collision with root package name */
    private static boolean f12042a;

    /* renamed from: a, reason: collision with other field name */
    private Context f137a;

    /* renamed from: a, reason: collision with other field name */
    private ServiceConnection f138a;

    /* renamed from: a, reason: collision with other field name */
    private volatile int f136a = 0;

    /* renamed from: a, reason: collision with other field name */
    private volatile String f140a = null;

    /* renamed from: b, reason: collision with other field name */
    private volatile boolean f141b = false;
    private volatile String b = null;

    /* renamed from: a, reason: collision with other field name */
    private final Object f139a = new Object();

    public class a implements ServiceConnection {
        private a() {
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, final IBinder iBinder) {
            new Thread(new Runnable() { // from class: com.xiaomi.push.ai.a.1
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        ai.this.f140a = b.a(iBinder);
                        ai.this.f141b = b.m221a(iBinder);
                        ai.this.b();
                        ai.this.f136a = 2;
                        synchronized (ai.this.f139a) {
                            try {
                                ai.this.f139a.notifyAll();
                            } catch (Exception unused) {
                            }
                        }
                    } catch (Exception unused2) {
                        ai.this.b();
                        ai.this.f136a = 2;
                        synchronized (ai.this.f139a) {
                            try {
                                ai.this.f139a.notifyAll();
                            } catch (Exception unused3) {
                            }
                        }
                    } catch (Throwable th) {
                        ai.this.b();
                        ai.this.f136a = 2;
                        synchronized (ai.this.f139a) {
                            try {
                                ai.this.f139a.notifyAll();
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

    public static class b {
        public static String a(IBinder iBinder) {
            Parcel obtain = Parcel.obtain();
            Parcel obtain2 = Parcel.obtain();
            try {
                obtain.writeInterfaceToken("com.uodis.opendevice.aidl.OpenDeviceIdentifierService");
                iBinder.transact(1, obtain, obtain2, 0);
                obtain2.readException();
                return obtain2.readString();
            } finally {
                obtain2.recycle();
                obtain.recycle();
            }
        }

        /* renamed from: a, reason: collision with other method in class */
        public static boolean m221a(IBinder iBinder) {
            Parcel obtain = Parcel.obtain();
            Parcel obtain2 = Parcel.obtain();
            try {
                obtain.writeInterfaceToken("com.uodis.opendevice.aidl.OpenDeviceIdentifierService");
                iBinder.transact(2, obtain, obtain2, 0);
                obtain2.readException();
                return obtain2.readInt() != 0;
            } finally {
                obtain2.recycle();
                obtain.recycle();
            }
        }
    }

    public ai(Context context) {
        this.f137a = context;
        a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b() {
        ServiceConnection serviceConnection = this.f138a;
        if (serviceConnection != null) {
            try {
                this.f137a.unbindService(serviceConnection);
            } catch (Exception unused) {
            }
        }
    }

    @Override // com.xiaomi.push.aj
    /* renamed from: a, reason: collision with other method in class */
    public String mo219a() {
        a("getOAID");
        return this.f140a;
    }

    private void a() {
        boolean z;
        this.f138a = new a();
        Intent intent = new Intent("com.uodis.opendevice.OPENIDS_SERVICE");
        intent.setPackage("com.huawei.hwid");
        try {
            z = this.f137a.bindService(intent, this.f138a, 1);
        } catch (Exception unused) {
            z = false;
        }
        this.f136a = z ? 1 : 2;
    }

    private void a(String str) {
        if (this.f136a != 1 || Looper.myLooper() == Looper.getMainLooper()) {
            return;
        }
        synchronized (this.f139a) {
            try {
                com.xiaomi.channel.commonutils.logger.b.m131a("huawei's " + str + " wait...");
                this.f139a.wait(3000L);
            } catch (Exception unused) {
            }
        }
    }

    @Override // com.xiaomi.push.aj
    /* renamed from: a, reason: collision with other method in class */
    public boolean mo220a() {
        return f12042a;
    }

    public static boolean a(Context context) {
        boolean z;
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo("com.huawei.hwid", 128);
            z = (packageInfo.applicationInfo.flags & 1) != 0;
            f12042a = packageInfo.versionCode >= 20602000;
        } catch (Exception unused) {
        }
        return z;
    }
}
