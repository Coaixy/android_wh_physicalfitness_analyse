package com.netease.NetSecKit.poly;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class d implements b {

    /* renamed from: a, reason: collision with root package name */
    private IBinder f7098a;

    public d(IBinder iBinder) {
        this.f7098a = iBinder;
    }

    @Override // com.netease.NetSecKit.poly.b
    public String a() throws RemoteException {
        String str;
        Parcel obtain = Parcel.obtain();
        Parcel obtain2 = Parcel.obtain();
        try {
            str = c.j;
            obtain.writeInterfaceToken(str);
            this.f7098a.transact(1, obtain, obtain2, 0);
            obtain2.readException();
            return obtain2.readString();
        } finally {
            obtain2.recycle();
            obtain.recycle();
        }
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        return this.f7098a;
    }

    @Override // com.netease.NetSecKit.poly.b
    public String b() throws RemoteException {
        String str;
        Parcel obtain = Parcel.obtain();
        Parcel obtain2 = Parcel.obtain();
        try {
            str = c.j;
            obtain.writeInterfaceToken(str);
            this.f7098a.transact(7, obtain, obtain2, 0);
            obtain2.readException();
            return obtain2.readString();
        } finally {
            obtain2.recycle();
            obtain.recycle();
        }
    }

    @Override // com.netease.NetSecKit.poly.b
    public String c() throws RemoteException {
        String str;
        Parcel obtain = Parcel.obtain();
        Parcel obtain2 = Parcel.obtain();
        try {
            str = c.j;
            obtain.writeInterfaceToken(str);
            this.f7098a.transact(9, obtain, obtain2, 0);
            obtain2.readException();
            return obtain2.readString();
        } finally {
            obtain2.recycle();
            obtain.recycle();
        }
    }

    @Override // com.netease.NetSecKit.poly.b
    public String d() throws RemoteException {
        String str;
        Parcel obtain = Parcel.obtain();
        Parcel obtain2 = Parcel.obtain();
        try {
            str = c.j;
            obtain.writeInterfaceToken(str);
            this.f7098a.transact(11, obtain, obtain2, 0);
            obtain2.readException();
            return obtain2.readString();
        } finally {
            obtain2.recycle();
            obtain.recycle();
        }
    }

    @Override // com.netease.NetSecKit.poly.b
    public String e() throws RemoteException {
        String str;
        Parcel obtain = Parcel.obtain();
        Parcel obtain2 = Parcel.obtain();
        try {
            str = c.j;
            obtain.writeInterfaceToken(str);
            this.f7098a.transact(13, obtain, obtain2, 0);
            obtain2.readException();
            return obtain2.readString();
        } finally {
            obtain2.recycle();
            obtain.recycle();
        }
    }

    public String f() {
        String str;
        str = c.j;
        return str;
    }

    @Override // com.netease.NetSecKit.poly.b
    public String a(int i) throws RemoteException {
        String str;
        Parcel obtain = Parcel.obtain();
        Parcel obtain2 = Parcel.obtain();
        try {
            str = c.j;
            obtain.writeInterfaceToken(str);
            obtain.writeInt(i);
            this.f7098a.transact(2, obtain, obtain2, 0);
            obtain2.readException();
            return obtain2.readString();
        } finally {
            obtain2.recycle();
            obtain.recycle();
        }
    }

    @Override // com.netease.NetSecKit.poly.b
    public String b(int i) throws RemoteException {
        String str;
        Parcel obtain = Parcel.obtain();
        Parcel obtain2 = Parcel.obtain();
        try {
            str = c.j;
            obtain.writeInterfaceToken(str);
            obtain.writeInt(i);
            this.f7098a.transact(3, obtain, obtain2, 0);
            obtain2.readException();
            return obtain2.readString();
        } finally {
            obtain2.recycle();
            obtain.recycle();
        }
    }

    @Override // com.netease.NetSecKit.poly.b
    public String c(int i) throws RemoteException {
        String str;
        Parcel obtain = Parcel.obtain();
        Parcel obtain2 = Parcel.obtain();
        try {
            str = c.j;
            obtain.writeInterfaceToken(str);
            obtain.writeInt(i);
            this.f7098a.transact(4, obtain, obtain2, 0);
            obtain2.readException();
            return obtain2.readString();
        } finally {
            obtain2.recycle();
            obtain.recycle();
        }
    }
}
