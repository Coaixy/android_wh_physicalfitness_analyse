package com.geetest.core;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public interface i5 extends IInterface {

    public static abstract class a extends Binder implements i5 {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int f4320a = 0;

        /* renamed from: com.geetest.core.i5$a$a, reason: collision with other inner class name */
        public static class C0382a implements i5 {

            /* renamed from: a, reason: collision with root package name */
            public IBinder f4321a;

            public C0382a(IBinder iBinder) {
                this.f4321a = iBinder;
            }

            @Override // com.geetest.core.i5
            public String a(String str, String str2, String str3) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.heytap.openid.IOpenID");
                    obtain.writeString(str);
                    obtain.writeString(str2);
                    obtain.writeString(str3);
                    if (!this.f4321a.transact(1, obtain, obtain2, 0)) {
                        int i = a.f4320a;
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
                return this.f4321a;
            }
        }
    }

    String a(String str, String str2, String str3) throws RemoteException;
}
