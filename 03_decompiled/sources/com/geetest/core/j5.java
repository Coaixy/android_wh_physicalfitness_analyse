package com.geetest.core;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.geetest.core.i5;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public interface j5 extends i5 {

    public static abstract class a extends i5.a {
        public static final /* synthetic */ int b = 0;

        /* renamed from: com.geetest.core.j5$a$a, reason: collision with other inner class name */
        public static class C0383a implements j5 {

            /* renamed from: a, reason: collision with root package name */
            public IBinder f4330a;

            public C0383a(IBinder iBinder) {
                this.f4330a = iBinder;
            }

            @Override // com.geetest.core.i5
            public String a(String str, String str2, String str3) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.oplus.stdid.IStdID");
                    obtain.writeString(str);
                    obtain.writeString(str2);
                    obtain.writeString(str3);
                    if (!this.f4330a.transact(1, obtain, obtain2, 0)) {
                        int i = a.b;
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
                return this.f4330a;
            }
        }
    }
}
