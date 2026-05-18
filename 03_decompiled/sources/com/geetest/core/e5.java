package com.geetest.core;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.asus.msa.SupplementaryDID.IDidAidlInterface;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public interface e5 extends IInterface {

    public static abstract class a extends Binder implements e5 {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int f4294a = 0;

        /* renamed from: com.geetest.core.e5$a$a, reason: collision with other inner class name */
        public static class C0378a implements e5 {

            /* renamed from: a, reason: collision with root package name */
            public IBinder f4295a;

            public C0378a(IBinder iBinder) {
                this.f4295a = iBinder;
            }

            @Override // com.geetest.core.e5
            public String a() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IDidAidlInterface.Stub.DESCRIPTOR);
                    if (!this.f4295a.transact(3, obtain, obtain2, 0)) {
                        int i = a.f4294a;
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
                return this.f4295a;
            }

            @Override // com.geetest.core.e5
            public boolean b() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IDidAidlInterface.Stub.DESCRIPTOR);
                    if (!this.f4295a.transact(1, obtain, obtain2, 0)) {
                        int i = a.f4294a;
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

    boolean b() throws RemoteException;
}
