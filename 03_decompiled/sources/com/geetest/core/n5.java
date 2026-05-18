package com.geetest.core;

import android.app.Application;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import com.geetest.core.g5;
import com.geetest.core.w5;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public class n5 implements b5 {

    /* renamed from: a, reason: collision with root package name */
    public final Context f4349a;

    public class a implements w5.a {
        public a() {
        }

        @Override // com.geetest.core.w5.a
        public String a(IBinder iBinder) throws c5, RemoteException {
            g5 c0380a;
            int i = g5.a.f4307a;
            if (iBinder == null) {
                c0380a = null;
            } else {
                IInterface queryLocalInterface = iBinder.queryLocalInterface("com.coolpad.deviceidsupport.IDeviceIdManager");
                c0380a = (queryLocalInterface == null || !(queryLocalInterface instanceof g5)) ? new g5.a.C0380a(iBinder) : (g5) queryLocalInterface;
            }
            if (c0380a != null) {
                return c0380a.a(n5.this.f4349a.getPackageName());
            }
            throw new c5("IDeviceIdManager is null");
        }
    }

    public n5(Context context) {
        if (context instanceof Application) {
            this.f4349a = context;
        } else {
            this.f4349a = context.getApplicationContext();
        }
    }

    @Override // com.geetest.core.b5
    public boolean a() {
        Context context = this.f4349a;
        if (context == null) {
            return false;
        }
        try {
            return context.getPackageManager().getPackageInfo("com.coolpad.deviceidsupport", 0) != null;
        } catch (Exception unused) {
            return false;
        }
    }

    @Override // com.geetest.core.b5
    public void a(a5 a5Var) {
        if (this.f4349a == null || a5Var == null) {
            return;
        }
        Intent intent = new Intent();
        intent.setComponent(new ComponentName("com.coolpad.deviceidsupport", "com.coolpad.deviceidsupport.DeviceIdService"));
        w5.a(this.f4349a, intent, a5Var, new a());
    }
}
