package com.geetest.core;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import com.geetest.core.j5;
import com.geetest.core.w5;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public class x5 extends y5 {
    public final Context c;

    public class a implements w5.a {
        public a() {
        }

        @Override // com.geetest.core.w5.a
        public String a(IBinder iBinder) throws c5, RemoteException {
            try {
                return x5.this.a(iBinder);
            } catch (RemoteException e) {
                throw e;
            } catch (c5 e2) {
                throw e2;
            } catch (Exception e3) {
                throw new c5(e3);
            }
        }
    }

    public x5(Context context) {
        super(context);
        this.c = context;
    }

    @Override // com.geetest.core.y5
    public String a(IBinder iBinder, String str, String str2) throws RemoteException, c5 {
        j5 c0383a;
        int i = j5.a.b;
        if (iBinder == null) {
            c0383a = null;
        } else {
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.oplus.stdid.IStdID");
            c0383a = (queryLocalInterface == null || !(queryLocalInterface instanceof j5)) ? new j5.a.C0383a(iBinder) : (j5) queryLocalInterface;
        }
        if (c0383a != null) {
            return c0383a.a(str, str2, "OUID");
        }
        throw new c5("IStdID is null");
    }

    @Override // com.geetest.core.y5, com.geetest.core.b5
    public boolean a() {
        Context context = this.c;
        if (context == null) {
            return false;
        }
        try {
            return context.getPackageManager().getPackageInfo("com.coloros.mcs", 0) != null;
        } catch (Exception unused) {
            return false;
        }
    }

    @Override // com.geetest.core.y5, com.geetest.core.b5
    public void a(a5 a5Var) {
        if (this.c == null || a5Var == null) {
            return;
        }
        Intent intent = new Intent("action.com.oplus.stdid.ID_SERVICE");
        intent.setComponent(new ComponentName("com.coloros.mcs", "com.oplus.stdid.IdentifyService"));
        w5.a(this.c, intent, a5Var, new a());
    }
}
