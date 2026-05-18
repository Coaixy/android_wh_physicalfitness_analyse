package com.geetest.gtc4;

import android.app.Application;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import android.os.IInterface;
import java.security.MessageDigest;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public class m6 implements x4 {

    /* renamed from: a, reason: collision with root package name */
    public final Context f4486a;
    public String b;

    public m6(Context context) {
        if (context instanceof Application) {
            this.f4486a = context;
        } else {
            this.f4486a = context.getApplicationContext();
        }
    }

    @Override // com.geetest.gtc4.x4
    public boolean a() {
        Context context = this.f4486a;
        if (context == null) {
            return false;
        }
        try {
            return context.getPackageManager().getPackageInfo("com.heytap.openid", 0) != null;
        } catch (Exception unused) {
            return false;
        }
    }

    @Override // com.geetest.gtc4.x4
    public void a(i3 i3Var) {
        if (this.f4486a != null) {
            Intent intent = new Intent("action.com.heytap.openid.OPEN_ID_SERVICE");
            intent.setComponent(new ComponentName("com.heytap.openid", "com.heytap.openid.IdentifyService"));
            i6.a(this.f4486a, intent, i3Var, new l6(this));
        }
    }

    public final String a(IBinder iBinder) {
        String packageName = this.f4486a.getPackageName();
        String str = this.b;
        if (str == null) {
            byte[] digest = MessageDigest.getInstance("SHA1").digest(this.f4486a.getPackageManager().getPackageInfo(packageName, 64).signatures[0].toByteArray());
            StringBuilder sb = new StringBuilder();
            for (byte b : digest) {
                sb.append(Integer.toHexString((b & 255) | 256).substring(1, 3));
            }
            String sb2 = sb.toString();
            this.b = sb2;
            return a(iBinder, packageName, sb2);
        }
        return a(iBinder, packageName, str);
    }

    public String a(IBinder iBinder, String str, String str2) {
        z4 y4Var;
        int i = e5.f4449a;
        if (iBinder == null) {
            y4Var = null;
        } else {
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.heytap.openid.IOpenID");
            if (queryLocalInterface != null && (queryLocalInterface instanceof z4)) {
                y4Var = (z4) queryLocalInterface;
            } else {
                y4Var = new y4(iBinder);
            }
        }
        if (y4Var != null) {
            return y4Var.a(str, str2);
        }
        throw new e6("IOpenID is null");
    }
}
