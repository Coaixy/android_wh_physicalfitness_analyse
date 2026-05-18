package com.geetest.core;

import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import com.geetest.core.f5;
import com.geetest.core.w5;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public class u5 implements b5 {

    /* renamed from: a, reason: collision with root package name */
    public final Context f4380a;

    public class a implements w5.a {
        public a(u5 u5Var) {
        }

        @Override // com.geetest.core.w5.a
        public String a(IBinder iBinder) throws c5, RemoteException {
            f5 c0379a;
            int i = f5.a.f4299a;
            if (iBinder == null) {
                c0379a = null;
            } else {
                IInterface queryLocalInterface = iBinder.queryLocalInterface("com.bun.lib.MsaIdInterface");
                c0379a = (queryLocalInterface == null || !(queryLocalInterface instanceof f5)) ? new f5.a.C0379a(iBinder) : (f5) queryLocalInterface;
            }
            if (c0379a == null) {
                throw new c5("MsaIdInterface is null");
            }
            if (c0379a.d()) {
                return c0379a.a();
            }
            throw new c5("MsaIdInterface#isSupported return false");
        }
    }

    public u5(Context context) {
        this.f4380a = context;
    }

    @Override // com.geetest.core.b5
    public boolean a() {
        Context context = this.f4380a;
        if (context == null) {
            return false;
        }
        try {
            return context.getPackageManager().getPackageInfo("com.mdid.msa", 0) != null;
        } catch (Exception unused) {
            return false;
        }
    }

    @Override // com.geetest.core.b5
    public void a(a5 a5Var) {
        if (this.f4380a == null || a5Var == null) {
            return;
        }
        try {
            Intent intent = new Intent("com.bun.msa.action.start.service");
            intent.setClassName("com.mdid.msa", "com.mdid.msa.service.MsaKlService");
            intent.putExtra("com.bun.msa.param.pkgname", this.f4380a.getPackageName());
            this.f4380a.startForegroundService(intent);
        } catch (Exception unused) {
        }
        Intent intent2 = new Intent("com.bun.msa.action.bindto.service");
        intent2.setClassName("com.mdid.msa", "com.mdid.msa.service.MsaIdService");
        intent2.putExtra("com.bun.msa.param.pkgname", this.f4380a.getPackageName());
        w5.a(this.f4380a, intent2, a5Var, new a(this));
    }
}
