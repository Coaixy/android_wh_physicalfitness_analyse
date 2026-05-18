package com.geetest.core;

import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import com.geetest.core.l5;
import com.geetest.core.w5;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public class s5 implements b5 {

    /* renamed from: a, reason: collision with root package name */
    public final Context f4372a;

    public class a implements w5.a {
        public a(s5 s5Var) {
        }

        @Override // com.geetest.core.w5.a
        public String a(IBinder iBinder) throws c5, RemoteException {
            l5 c0385a;
            int i = l5.a.f4339a;
            if (iBinder == null) {
                c0385a = null;
            } else {
                IInterface queryLocalInterface = iBinder.queryLocalInterface("com.zui.deviceidservice.IDeviceidInterface");
                c0385a = (queryLocalInterface == null || !(queryLocalInterface instanceof l5)) ? new l5.a.C0385a(iBinder) : (l5) queryLocalInterface;
            }
            if (c0385a == null) {
                throw new c5("IDeviceidInterface is null");
            }
            if (c0385a.b()) {
                return c0385a.a();
            }
            throw new c5("IDeviceidInterface#isSupport return false");
        }
    }

    public s5(Context context) {
        this.f4372a = context;
    }

    @Override // com.geetest.core.b5
    public boolean a() {
        Context context = this.f4372a;
        if (context == null) {
            return false;
        }
        try {
            return context.getPackageManager().getPackageInfo("com.zui.deviceidservice", 0) != null;
        } catch (Exception unused) {
            return false;
        }
    }

    @Override // com.geetest.core.b5
    public void a(a5 a5Var) {
        if (this.f4372a == null || a5Var == null) {
            return;
        }
        Intent intent = new Intent();
        intent.setClassName("com.zui.deviceidservice", "com.zui.deviceidservice.DeviceidService");
        w5.a(this.f4372a, intent, a5Var, new a(this));
    }
}
