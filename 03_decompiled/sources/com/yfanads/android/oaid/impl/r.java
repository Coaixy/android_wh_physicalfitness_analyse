package com.yfanads.android.oaid.impl;

import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.yfanads.android.oaid.impl.n;
import com.yfanads.android.oaid.repackage.com.qiku.id.IOAIDInterface;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class r implements com.yfanads.android.oaid.ifs.b {

    /* renamed from: a, reason: collision with root package name */
    public final Context f12560a;
    public boolean b = true;

    public class a implements n.a {
        @Override // com.yfanads.android.oaid.impl.n.a
        public final String a(IBinder iBinder) throws com.yfanads.android.oaid.a, RemoteException {
            IOAIDInterface asInterface = IOAIDInterface.Stub.asInterface(iBinder);
            if (asInterface != null) {
                return asInterface.getOAID();
            }
            throw new com.yfanads.android.oaid.a("IdsSupplier is null");
        }
    }

    public r(Context context) {
        this.f12560a = context;
    }

    @Override // com.yfanads.android.oaid.ifs.b
    public final boolean a() {
        Context context = this.f12560a;
        if (context == null) {
            return false;
        }
        try {
            if (context.getPackageManager().getPackageInfo("com.qiku.id", 0) != null) {
                return true;
            }
            this.b = false;
            q qVar = new q();
            if (qVar.f12559a == null) {
                return false;
            }
            Parcel obtain = Parcel.obtain();
            Parcel obtain2 = Parcel.obtain();
            try {
                try {
                    qVar.f12559a.transact(2, obtain, obtain2, 0);
                    return obtain2.readInt() == 1;
                } catch (RemoteException e) {
                    e.printStackTrace();
                    obtain.recycle();
                    obtain2.recycle();
                    return false;
                }
            } finally {
                obtain.recycle();
                obtain2.recycle();
            }
        } catch (Exception unused) {
            return false;
        }
    }

    @Override // com.yfanads.android.oaid.ifs.b
    public final void a(com.yfanads.android.oaid.ifs.a aVar) {
        String str;
        if (this.f12560a != null) {
            if (this.b) {
                Intent intent = new Intent("qiku.service.action.id");
                intent.setPackage("com.qiku.id");
                n.a(this.f12560a, intent, aVar, new a());
                return;
            }
            try {
                q qVar = new q();
                if (qVar.f12559a != null) {
                    Parcel obtain = Parcel.obtain();
                    Parcel obtain2 = Parcel.obtain();
                    try {
                        try {
                            qVar.f12559a.transact(4, obtain, obtain2, 0);
                            str = obtain2.readString();
                        } finally {
                            obtain.recycle();
                            obtain2.recycle();
                        }
                    } catch (RemoteException e) {
                        e.printStackTrace();
                        obtain.recycle();
                        obtain2.recycle();
                    }
                    if (str == null && str.length() != 0) {
                        aVar.onOAIDGetSuccess(str);
                        return;
                    }
                    throw new com.yfanads.android.oaid.a("OAID/AAID acquire failed");
                }
                str = null;
                if (str == null) {
                }
                throw new com.yfanads.android.oaid.a("OAID/AAID acquire failed");
            } catch (Exception e2) {
                aVar.onOAIDGetFail(e2);
            }
        }
    }
}
