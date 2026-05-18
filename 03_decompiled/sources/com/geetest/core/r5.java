package com.geetest.core;

import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import com.geetest.core.h5;
import com.geetest.core.w5;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public class r5 implements b5 {

    /* renamed from: a, reason: collision with root package name */
    public final Context f4371a;

    public class a implements w5.a {
        public a(r5 r5Var) {
        }

        @Override // com.geetest.core.w5.a
        public String a(IBinder iBinder) throws c5, RemoteException {
            h5 c0381a;
            int i = h5.a.f4314a;
            if (iBinder == null) {
                c0381a = null;
            } else {
                IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
                c0381a = (queryLocalInterface == null || !(queryLocalInterface instanceof h5)) ? new h5.a.C0381a(iBinder) : (h5) queryLocalInterface;
            }
            c0381a.a(true);
            return c0381a.c();
        }
    }

    public r5(Context context) {
        this.f4371a = context;
    }

    @Override // com.geetest.core.b5
    public boolean a() {
        Context context = this.f4371a;
        if (context == null) {
            return false;
        }
        try {
            return context.getPackageManager().getPackageInfo("com.android.vending", 0) != null;
        } catch (Exception unused) {
            return false;
        }
    }

    @Override // com.geetest.core.b5
    public void a(a5 a5Var) {
        if (this.f4371a == null || a5Var == null) {
            return;
        }
        Intent intent = new Intent("com.google.android.gms.ads.identifier.service.START");
        intent.setPackage("com.google.android.gms");
        w5.a(this.f4371a, intent, a5Var, new a(this));
    }
}
