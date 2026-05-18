package com.tianmu.c.m.a.g;

import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import com.tianmu.c.m.a.g.m;
import tianmu.com.bun.lib.MsaIdInterface;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
class j implements com.tianmu.c.m.a.c {

    /* renamed from: a, reason: collision with root package name */
    private final Context f10717a;

    public class a implements m.a {
        public a(j jVar) {
        }

        @Override // com.tianmu.c.m.a.g.m.a
        public String a(IBinder iBinder) {
            MsaIdInterface asInterface = MsaIdInterface.Stub.asInterface(iBinder);
            if (asInterface == null) {
                throw new com.tianmu.c.m.a.d("MsaIdInterface is null");
            }
            if (asInterface.isSupported()) {
                return asInterface.getOAID();
            }
            throw new com.tianmu.c.m.a.d("MsaIdInterface#isSupported return false");
        }
    }

    public j(Context context) {
        this.f10717a = context;
    }

    private void b() {
        try {
            Intent intent = new Intent("com.bun.msa.action.start.service");
            intent.setClassName("com.mdid.msa", "com.mdid.msa.service.MsaKlService");
            intent.putExtra("com.bun.msa.param.pkgname", this.f10717a.getPackageName());
            this.f10717a.startForegroundService(intent);
        } catch (Exception e) {
            com.tianmu.c.m.a.e.a(e);
        }
    }

    @Override // com.tianmu.c.m.a.c
    public void a(com.tianmu.c.m.a.b bVar) {
        if (this.f10717a == null || bVar == null) {
            return;
        }
        b();
        Intent intent = new Intent("com.bun.msa.action.bindto.service");
        intent.setClassName("com.mdid.msa", "com.mdid.msa.service.MsaIdService");
        intent.putExtra("com.bun.msa.param.pkgname", this.f10717a.getPackageName());
        m.a(this.f10717a, intent, bVar, new a(this));
    }

    @Override // com.tianmu.c.m.a.c
    public boolean a() {
        Context context = this.f10717a;
        if (context == null) {
            return false;
        }
        try {
            return context.getPackageManager().getPackageInfo("com.mdid.msa", 0) != null;
        } catch (Exception e) {
            com.tianmu.c.m.a.e.a(e);
            return false;
        }
    }
}
