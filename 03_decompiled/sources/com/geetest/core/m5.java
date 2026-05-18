package com.geetest.core;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import com.asus.msa.SupplementaryDID.IDidAidlInterface;
import com.geetest.core.e5;
import com.geetest.core.w5;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public class m5 implements b5 {

    /* renamed from: a, reason: collision with root package name */
    public final Context f4345a;

    public class a implements w5.a {
        public a(m5 m5Var) {
        }

        @Override // com.geetest.core.w5.a
        public String a(IBinder iBinder) throws c5, RemoteException {
            e5 c0378a;
            int i = e5.a.f4294a;
            if (iBinder == null) {
                c0378a = null;
            } else {
                IInterface queryLocalInterface = iBinder.queryLocalInterface(IDidAidlInterface.Stub.DESCRIPTOR);
                c0378a = (queryLocalInterface == null || !(queryLocalInterface instanceof e5)) ? new e5.a.C0378a(iBinder) : (e5) queryLocalInterface;
            }
            if (c0378a == null) {
                throw new c5("IDidAidlInterface is null");
            }
            if (c0378a.b()) {
                return c0378a.a();
            }
            throw new c5("IDidAidlInterface#isSupport return false");
        }
    }

    public m5(Context context) {
        this.f4345a = context;
    }

    @Override // com.geetest.core.b5
    public boolean a() {
        Context context = this.f4345a;
        if (context == null) {
            return false;
        }
        try {
            return context.getPackageManager().getPackageInfo("com.asus.msa.SupplementaryDID", 0) != null;
        } catch (Exception unused) {
            return false;
        }
    }

    @Override // com.geetest.core.b5
    public void a(a5 a5Var) {
        if (this.f4345a == null || a5Var == null) {
            return;
        }
        Intent intent = new Intent("com.asus.msa.action.ACCESS_DID");
        intent.setComponent(new ComponentName("com.asus.msa.SupplementaryDID", "com.asus.msa.SupplementaryDID.SupplementaryDIDService"));
        w5.a(this.f4345a, intent, a5Var, new a(this));
    }
}
