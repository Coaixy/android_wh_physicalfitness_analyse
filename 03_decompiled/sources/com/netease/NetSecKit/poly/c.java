package com.netease.NetSecKit.poly;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public abstract class c extends Binder implements b {

    /* renamed from: a, reason: collision with root package name */
    public static final int f7097a = 1;
    public static final int b = 2;
    public static final int c = 3;
    public static final int d = 4;
    public static final int e = 7;
    public static final int f = 9;
    public static final int g = 11;
    public static final int h = 13;
    private static String i = "'rC\u000b%sJW+tJ\u000b-sZ@6sOIjiKI!mFJ*d\u0000l\u0014uAK!N[G\rsHJ";
    private static String j = a.d("'rC\u000b%sJW+tJ\u000b-sZ@6sOIjiKI!mFJ*d\u0000l\u0014uAK!N[G\rsHJ", "D\u001d.%");

    public c() {
        attachInterface(this, j);
    }

    public static b a(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface(j);
        return (queryLocalInterface == null || !(queryLocalInterface instanceof b)) ? new d(iBinder) : (b) queryLocalInterface;
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        return this;
    }

    @Override // android.os.Binder
    public boolean onTransact(int i2, Parcel parcel, Parcel parcel2, int i3) throws RemoteException {
        String a2;
        if (i2 == 1) {
            parcel.enforceInterface(j);
            a2 = a();
        } else if (i2 == 2) {
            parcel.enforceInterface(j);
            a2 = a(parcel.readInt());
        } else if (i2 == 3) {
            parcel.enforceInterface(j);
            a2 = b(parcel.readInt());
        } else if (i2 == 4) {
            parcel.enforceInterface(j);
            a2 = c(parcel.readInt());
        } else if (i2 == 7) {
            parcel.enforceInterface(j);
            a2 = b();
        } else if (i2 == 9) {
            parcel.enforceInterface(j);
            a2 = c();
        } else if (i2 == 11) {
            parcel.enforceInterface(j);
            a2 = d();
        } else {
            if (i2 != 13) {
                if (i2 != 1598968902) {
                    return super.onTransact(i2, parcel, parcel2, i3);
                }
                a2 = j;
                parcel2.writeString(a2);
                return true;
            }
            parcel.enforceInterface(j);
            a2 = e();
        }
        parcel2.writeNoException();
        parcel2.writeString(a2);
        return true;
    }
}
