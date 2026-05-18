package com.geetest.core;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public interface f5 extends IInterface {

    public static abstract class a extends Binder implements f5 {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int f4299a = 0;

        /* renamed from: com.geetest.core.f5$a$a, reason: collision with other inner class name */
        public static class C0379a implements f5 {

            /* renamed from: a, reason: collision with root package name */
            public IBinder f4300a;

            public C0379a(IBinder iBinder) {
                this.f4300a = iBinder;
            }

            @Override // com.geetest.core.f5
            public String a() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.bun.lib.MsaIdInterface");
                    if (!this.f4300a.transact(3, obtain, obtain2, 0)) {
                        int i = a.f4299a;
                    }
                    obtain2.readException();
                    String readString = obtain2.readString();
                    obtain2.recycle();
                    obtain.recycle();
                    return readString;
                } catch (Throwable th) {
                    obtain2.recycle();
                    obtain.recycle();
                    throw th;
                }
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f4300a;
            }

            @Override // com.geetest.core.f5
            public boolean d() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.bun.lib.MsaIdInterface");
                    if (!this.f4300a.transact(1, obtain, obtain2, 0)) {
                        int i = a.f4299a;
                    }
                    obtain2.readException();
                    boolean z = obtain2.readInt() != 0;
                    obtain2.recycle();
                    obtain.recycle();
                    return z;
                } catch (Throwable th) {
                    obtain2.recycle();
                    obtain.recycle();
                    throw th;
                }
            }
        }
    }

    String a() throws RemoteException;

    boolean d() throws RemoteException;
}
