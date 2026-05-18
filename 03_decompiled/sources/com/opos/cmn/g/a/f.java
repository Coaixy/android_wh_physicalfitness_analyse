package com.opos.cmn.g.a;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.Parcel;
import java.util.concurrent.LinkedBlockingQueue;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class f {

    public static final class b {

        /* renamed from: a, reason: collision with root package name */
        private final String f7486a;
        private final boolean b;

        public b(String str, boolean z) {
            this.f7486a = str;
            this.b = z;
        }

        public String a() {
            return this.f7486a;
        }

        public boolean b() {
            return this.b;
        }
    }

    public static final class c implements ServiceConnection {

        /* renamed from: a, reason: collision with root package name */
        boolean f7487a;
        private final LinkedBlockingQueue<IBinder> b;

        private c() {
            this.f7487a = false;
            this.b = new LinkedBlockingQueue<>(1);
        }

        public IBinder a() {
            if (this.f7487a) {
                throw new IllegalStateException();
            }
            this.f7487a = true;
            return this.b.take();
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            try {
                this.b.put(iBinder);
            } catch (InterruptedException unused) {
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
        }
    }

    public static final class d implements IInterface {

        /* renamed from: a, reason: collision with root package name */
        private IBinder f7488a;

        public d(IBinder iBinder) {
            this.f7488a = iBinder;
        }

        public String a() {
            Parcel obtain = Parcel.obtain();
            Parcel obtain2 = Parcel.obtain();
            try {
                obtain.writeInterfaceToken("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
                this.f7488a.transact(1, obtain, obtain2, 0);
                obtain2.readException();
                return obtain2.readString();
            } finally {
                obtain2.recycle();
                obtain.recycle();
            }
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this.f7488a;
        }

        public boolean a(boolean z) {
            Parcel obtain = Parcel.obtain();
            Parcel obtain2 = Parcel.obtain();
            try {
                obtain.writeInterfaceToken("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
                obtain.writeInt(z ? 1 : 0);
                this.f7488a.transact(2, obtain, obtain2, 0);
                obtain2.readException();
                return obtain2.readInt() != 0;
            } finally {
                obtain2.recycle();
                obtain.recycle();
            }
        }
    }

    public static synchronized b a(Context context) {
        synchronized (f.class) {
            if (Looper.getMainLooper() == Looper.myLooper()) {
                com.opos.cmn.an.f.a.c("GoogleAdIdUtils", "Cannot call in the main thread, You must call in the other thread");
                return null;
            }
            context.getPackageManager().getPackageInfo("com.android.vending", 0);
            c cVar = new c();
            Intent intent = new Intent("com.google.android.gms.ads.identifier.service.START");
            intent.setPackage("com.google.android.gms");
            if (!context.bindService(intent, cVar, 1)) {
                return null;
            }
            try {
                d dVar = new d(cVar.a());
                return new b(dVar.a(), dVar.a(true));
            } finally {
                context.unbindService(cVar);
            }
        }
    }
}
