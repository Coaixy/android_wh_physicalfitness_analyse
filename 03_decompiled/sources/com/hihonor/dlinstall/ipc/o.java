package com.hihonor.dlinstall.ipc;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.hihonor.dlinstall.ipc.n;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public interface o extends IInterface {

    public static abstract class a extends Binder implements o {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int f5048a = 0;

        /* renamed from: com.hihonor.dlinstall.ipc.o$a$a, reason: collision with other inner class name */
        public static class C0500a implements o {

            /* renamed from: a, reason: collision with root package name */
            public IBinder f5049a;

            public C0500a(IBinder iBinder) {
                this.f5049a = iBinder;
            }

            @Override // com.hihonor.dlinstall.ipc.o
            public void a(int i, Bundle bundle) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.hihonor.dlinstall.ipc.IDownloadInstallService");
                    obtain.writeInt(i);
                    obtain.writeInt(1);
                    bundle.writeToParcel(obtain, 0);
                    if (!this.f5049a.transact(2, obtain, obtain2, 0)) {
                        int i2 = a.f5048a;
                    }
                    obtain2.readException();
                    if (obtain2.readInt() != 0) {
                        bundle.readFromParcel(obtain2);
                    }
                    obtain2.recycle();
                    obtain.recycle();
                } catch (Throwable th) {
                    obtain2.recycle();
                    obtain.recycle();
                    throw th;
                }
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f5049a;
            }

            @Override // com.hihonor.dlinstall.ipc.o
            public void a(String str, n nVar) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.hihonor.dlinstall.ipc.IDownloadInstallService");
                    obtain.writeString(str);
                    obtain.writeStrongBinder((n.a) nVar);
                    if (!this.f5049a.transact(1, obtain, obtain2, 0)) {
                        int i = a.f5048a;
                    }
                    obtain2.readException();
                    obtain2.recycle();
                    obtain.recycle();
                } catch (Throwable th) {
                    obtain2.recycle();
                    obtain.recycle();
                    throw th;
                }
            }
        }
    }

    void a(int i, Bundle bundle) throws RemoteException;

    void a(String str, n nVar) throws RemoteException;
}
