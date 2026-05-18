package com.geetest.core;

import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import com.geetest.core.k5;
import com.geetest.core.w5;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public class z5 implements b5 {

    /* renamed from: a, reason: collision with root package name */
    public final Context f4405a;

    public class a implements w5.a {
        public a(z5 z5Var) {
        }

        @Override // com.geetest.core.w5.a
        public String a(IBinder iBinder) throws c5, RemoteException {
            k5 c0384a;
            int i = k5.a.f4333a;
            if (iBinder == null) {
                c0384a = null;
            } else {
                IInterface queryLocalInterface = iBinder.queryLocalInterface("com.samsung.android.deviceidservice.IDeviceIdService");
                c0384a = (queryLocalInterface == null || !(queryLocalInterface instanceof k5)) ? new k5.a.C0384a(iBinder) : (k5) queryLocalInterface;
            }
            if (c0384a != null) {
                return c0384a.a();
            }
            throw new c5("IDeviceIdService is null");
        }
    }

    public z5(Context context) {
        this.f4405a = context;
    }

    @Override // com.geetest.core.b5
    public boolean a() {
        Context context = this.f4405a;
        if (context == null) {
            return false;
        }
        try {
            return context.getPackageManager().getPackageInfo("com.samsung.android.deviceidservice", 0) != null;
        } catch (Exception unused) {
            return false;
        }
    }

    @Override // com.geetest.core.b5
    public void a(a5 a5Var) {
        if (this.f4405a == null || a5Var == null) {
            return;
        }
        Intent intent = new Intent();
        intent.setClassName("com.samsung.android.deviceidservice", "com.samsung.android.deviceidservice.DeviceIdService");
        w5.a(this.f4405a, intent, a5Var, new a(this));
    }
}
