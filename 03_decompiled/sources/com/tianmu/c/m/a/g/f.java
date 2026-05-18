package com.tianmu.c.m.a.g;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.provider.Settings;
import android.text.TextUtils;
import com.tianmu.c.m.a.g.m;
import com.umeng.analytics.pro.bb;
import tianmu.com.hihonor.cloudservice.oaid.a;
import tianmu.com.hihonor.cloudservice.oaid.b;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
class f implements com.tianmu.c.m.a.c {

    /* renamed from: a, reason: collision with root package name */
    private final Context f10711a;
    private String b = "";

    public class a implements m.a {

        /* renamed from: a, reason: collision with root package name */
        final f f10712a;

        /* renamed from: com.tianmu.c.m.a.g.f$a$a, reason: collision with other inner class name */
        public class BinderC1094a extends a.Stub {

            /* renamed from: a, reason: collision with root package name */
            final a f10713a;

            public BinderC1094a(a aVar) {
                this.f10713a = aVar;
            }

            @Override // tianmu.com.hihonor.cloudservice.oaid.a
            public void a(int i, long j, boolean z, float f, double d, String str) {
            }

            @Override // tianmu.com.hihonor.cloudservice.oaid.a
            public void a(int i, Bundle bundle) {
                String str;
                if (i != 0 || bundle == null) {
                    str = "OAIDCallBack handleResult error retCode=$ " + i;
                } else {
                    this.f10713a.f10712a.b = bundle.getString(bb.c.b);
                    str = "OAIDCallBack handleResult success";
                }
                com.tianmu.c.m.a.e.a(str);
            }
        }

        public a(f fVar) {
            this.f10712a = fVar;
        }

        @Override // com.tianmu.c.m.a.g.m.a
        public String a(IBinder iBinder) {
            tianmu.com.hihonor.cloudservice.oaid.b internalStub;
            if (iBinder == null) {
                internalStub = null;
            } else {
                try {
                    IInterface queryLocalInterface = iBinder.queryLocalInterface("com.hihonor.cloudservice.oaid.IOAIDService");
                    if (queryLocalInterface != null && (queryLocalInterface instanceof tianmu.com.hihonor.cloudservice.oaid.b)) {
                        internalStub = (tianmu.com.hihonor.cloudservice.oaid.b) queryLocalInterface;
                    }
                    internalStub = new b.Stub.InternalStub(iBinder);
                } catch (Exception e) {
                    com.tianmu.c.m.a.e.a("onServiceConnected error:" + e.getMessage());
                }
            }
            internalStub.b(new BinderC1094a(this));
            return this.f10712a.b;
        }
    }

    public f(Context context) {
        this.f10711a = context;
    }

    @Override // com.tianmu.c.m.a.c
    public void a(com.tianmu.c.m.a.b bVar) {
        Context context = this.f10711a;
        if (context == null || bVar == null) {
            return;
        }
        try {
            String string = Settings.Global.getString(context.getContentResolver(), "oaid_limit_state");
            String string2 = Settings.Global.getString(this.f10711a.getContentResolver(), com.hihonor.adsdk.base.g.j.e.a.hnadsw);
            if (!TextUtils.isEmpty(string) && !TextUtils.isEmpty(string2)) {
                com.tianmu.c.m.a.e.a("Get oaid from global settings: " + string2);
                bVar.a(string2);
                return;
            }
        } catch (Throwable th) {
            com.tianmu.c.m.a.e.a(th);
        }
        Intent intent = new Intent();
        intent.setAction("com.hihonor.id.HnOaIdService");
        intent.setPackage("com.hihonor.id");
        m.a(this.f10711a, intent, bVar, new a(this));
    }

    @Override // com.tianmu.c.m.a.c
    public boolean a() {
        Context context = this.f10711a;
        if (context == null) {
            return false;
        }
        try {
            context.getPackageManager().getPackageInfo("com.hihonor.id", 0);
            new Intent("com.hihonor.id.HnOaIdService").setPackage("com.hihonor.id");
            return !r1.queryIntentServices(r3, 0).isEmpty();
        } catch (Exception unused) {
            return false;
        }
    }
}
