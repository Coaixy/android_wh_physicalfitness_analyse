package com.tianmu.c.m.a.g;

import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import com.tianmu.c.m.a.g.m;
import tianmu.com.samsung.android.deviceidservice.IDeviceIdService;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
class q implements com.tianmu.c.m.a.c {

    /* renamed from: a, reason: collision with root package name */
    private final Context f10725a;

    public class a implements m.a {
        public a(q qVar) {
        }

        @Override // com.tianmu.c.m.a.g.m.a
        public String a(IBinder iBinder) {
            IDeviceIdService asInterface = IDeviceIdService.Stub.asInterface(iBinder);
            if (asInterface != null) {
                return asInterface.getOAID();
            }
            throw new com.tianmu.c.m.a.d("IDeviceIdService is null");
        }
    }

    public q(Context context) {
        this.f10725a = context;
    }

    @Override // com.tianmu.c.m.a.c
    public void a(com.tianmu.c.m.a.b bVar) {
        if (this.f10725a == null || bVar == null) {
            return;
        }
        Intent intent = new Intent();
        intent.setClassName("com.samsung.android.deviceidservice", "com.samsung.android.deviceidservice.DeviceIdService");
        m.a(this.f10725a, intent, bVar, new a(this));
    }

    @Override // com.tianmu.c.m.a.c
    public boolean a() {
        Context context = this.f10725a;
        if (context == null) {
            return false;
        }
        try {
            return context.getPackageManager().getPackageInfo("com.samsung.android.deviceidservice", 0) != null;
        } catch (Exception e) {
            com.tianmu.c.m.a.e.a(e);
            return false;
        }
    }
}
