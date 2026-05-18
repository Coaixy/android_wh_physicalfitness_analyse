package com.gtups.sdk.aidl;

import android.content.Intent;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import com.gtups.sdk.a.b;
import com.gtups.sdk.core.CoreConsts;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public interface IAIDLCallback extends IInterface {

    public static abstract class Stub extends Binder implements IAIDLCallback {

        /* renamed from: a, reason: collision with root package name */
        private static final String f4786a = getDesc();

        public static class a implements IAIDLCallback {

            /* renamed from: a, reason: collision with root package name */
            private IBinder f4787a;

            public a(IBinder iBinder) {
                this.f4787a = iBinder;
            }

            @Override // android.os.IInterface
            public final IBinder asBinder() {
                return this.f4787a;
            }

            @Override // com.gtups.sdk.aidl.IAIDLCallback
            public final void call(Intent intent) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.f4786a);
                    if (intent != null) {
                        obtain.writeInt(1);
                        intent.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    this.f4787a.transact(1, obtain, obtain2, 0);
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

        public Stub() {
            attachInterface(this, f4786a);
        }

        public static IAIDLCallback asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface(f4786a);
            return (queryLocalInterface == null || !(queryLocalInterface instanceof IAIDLCallback)) ? new a(iBinder) : (IAIDLCallback) queryLocalInterface;
        }

        public static String getDesc() {
            int a2 = b.a();
            if (a2 == CoreConsts.Device.SMARTISAN.code) {
                return "com.smartisan.sdk.core.IAIDLCallback";
            }
            if (a2 == CoreConsts.Device.HISENSE.code) {
                return "com.hisense.sdk.core.IAIDLCallback";
            }
            if (a2 == CoreConsts.Device.SONY.code) {
                return "com.sony.sdk.core.IAIDLCallback";
            }
            Log.e("IAIDLCallback", "getDesc = NULL");
            return null;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            String str = f4786a;
            if (TextUtils.isEmpty(str)) {
                return false;
            }
            if (i != 1) {
                if (i != 1598968902) {
                    return super.onTransact(i, parcel, parcel2, i2);
                }
                parcel2.writeString(str);
                return true;
            }
            parcel.enforceInterface(str);
            call(parcel.readInt() != 0 ? (Intent) Intent.CREATOR.createFromParcel(parcel) : null);
            parcel2.writeNoException();
            return true;
        }
    }

    void call(Intent intent) throws RemoteException;
}
