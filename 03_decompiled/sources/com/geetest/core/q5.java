package com.geetest.core;

import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import com.geetest.core.d5;
import com.geetest.core.w5;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public class q5 implements b5 {

    /* renamed from: a, reason: collision with root package name */
    public final Context f4362a;

    public class a implements w5.a {
        public a(q5 q5Var) {
        }

        @Override // com.geetest.core.w5.a
        public String a(IBinder iBinder) throws c5, RemoteException {
            d5 c0377a;
            int i = d5.a.f4287a;
            if (iBinder == null) {
                c0377a = null;
            } else {
                IInterface queryLocalInterface = iBinder.queryLocalInterface("com.android.creator.IdsSupplier");
                c0377a = (queryLocalInterface == null || !(queryLocalInterface instanceof d5)) ? new d5.a.C0377a(iBinder) : (d5) queryLocalInterface;
            }
            if (c0377a != null) {
                return c0377a.a();
            }
            throw new c5("IdsSupplier is null");
        }
    }

    public q5(Context context) {
        this.f4362a = context;
    }

    @Override // com.geetest.core.b5
    public boolean a() {
        Context context = this.f4362a;
        if (context == null) {
            return false;
        }
        try {
            return context.getPackageManager().getPackageInfo("com.android.creator", 0) != null;
        } catch (Exception unused) {
            return false;
        }
    }

    @Override // com.geetest.core.b5
    public void a(a5 a5Var) {
        if (this.f4362a == null || a5Var == null) {
            return;
        }
        Intent intent = new Intent("android.service.action.msa");
        intent.setPackage("com.android.creator");
        w5.a(this.f4362a, intent, a5Var, new a(this));
    }
}
