package com.geetest.gtc4;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.text.TextUtils;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public final class e4 implements IInterface {

    /* renamed from: a, reason: collision with root package name */
    public final IBinder f4448a;

    public e4(IBinder iBinder) {
        this.f4448a = iBinder;
    }

    public final String a() {
        Parcel obtain = Parcel.obtain();
        Parcel obtain2 = Parcel.obtain();
        try {
            try {
                obtain.writeInterfaceToken("com.uodis.opendevice.aidl.OpenDeviceIdentifierService");
                if (!TextUtils.isEmpty(null)) {
                    obtain.writeString(null);
                }
                if (!TextUtils.isEmpty(null)) {
                    obtain.writeString(null);
                }
                if (!TextUtils.isEmpty(null)) {
                    obtain.writeString(null);
                }
                this.f4448a.transact(1, obtain, obtain2, 0);
                obtain2.readException();
                return obtain2.readString();
            } catch (Exception unused) {
                return "";
            }
        } catch (Throwable unused2) {
            obtain.recycle();
            obtain2.recycle();
            return "";
        }
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f4448a;
    }
}
