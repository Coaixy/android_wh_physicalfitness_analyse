package com.tianmu.c.m.a.g;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import android.os.RemoteException;
import com.tianmu.c.m.a.g.m;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class n extends o {
    private final Context c;

    public class a implements m.a {

        /* renamed from: a, reason: collision with root package name */
        final n f10721a;

        public a(n nVar) {
            this.f10721a = nVar;
        }

        @Override // com.tianmu.c.m.a.g.m.a
        public String a(IBinder iBinder) {
            try {
                return this.f10721a.a(iBinder);
            } catch (RemoteException e) {
                throw e;
            } catch (com.tianmu.c.m.a.d e2) {
                throw e2;
            } catch (Exception e3) {
                throw new com.tianmu.c.m.a.d(e3);
            }
        }
    }

    public n(Context context) {
        super(context);
        this.c = context;
    }

    @Override // com.tianmu.c.m.a.g.o, com.tianmu.c.m.a.c
    public void a(com.tianmu.c.m.a.b bVar) {
        if (this.c == null || bVar == null) {
            return;
        }
        Intent intent = new Intent("action.com.oplus.stdid.ID_SERVICE");
        intent.setComponent(new ComponentName("com.coloros.mcs", "com.oplus.stdid.IdentifyService"));
        m.a(this.c, intent, bVar, new a(this));
    }

    @Override // com.tianmu.c.m.a.g.o, com.tianmu.c.m.a.c
    public boolean a() {
        Context context = this.c;
        if (context == null) {
            return false;
        }
        try {
            return context.getPackageManager().getPackageInfo("com.coloros.mcs", 0) != null;
        } catch (Exception e) {
            com.tianmu.c.m.a.e.a(e);
            return false;
        }
    }
}
