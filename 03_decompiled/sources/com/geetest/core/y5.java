package com.geetest.core;

import android.annotation.SuppressLint;
import android.app.Application;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import com.geetest.core.i5;
import com.geetest.core.w5;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public class y5 implements b5 {

    /* renamed from: a, reason: collision with root package name */
    public final Context f4397a;
    public String b;

    public class a implements w5.a {
        public a() {
        }

        @Override // com.geetest.core.w5.a
        public String a(IBinder iBinder) throws c5, RemoteException {
            try {
                return y5.this.a(iBinder);
            } catch (RemoteException e) {
                throw e;
            } catch (c5 e2) {
                throw e2;
            } catch (Exception e3) {
                throw new c5(e3);
            }
        }
    }

    public y5(Context context) {
        if (context instanceof Application) {
            this.f4397a = context;
        } else {
            this.f4397a = context.getApplicationContext();
        }
    }

    public String a(IBinder iBinder, String str, String str2) throws RemoteException, c5 {
        i5 c0382a;
        int i = i5.a.f4320a;
        if (iBinder == null) {
            c0382a = null;
        } else {
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.heytap.openid.IOpenID");
            c0382a = (queryLocalInterface == null || !(queryLocalInterface instanceof i5)) ? new i5.a.C0382a(iBinder) : (i5) queryLocalInterface;
        }
        if (c0382a != null) {
            return c0382a.a(str, str2, "OUID");
        }
        throw new c5("IOpenID is null");
    }

    @Override // com.geetest.core.b5
    public boolean a() {
        Context context = this.f4397a;
        if (context == null) {
            return false;
        }
        try {
            return context.getPackageManager().getPackageInfo("com.heytap.openid", 0) != null;
        } catch (Exception unused) {
            return false;
        }
    }

    @Override // com.geetest.core.b5
    public void a(a5 a5Var) {
        if (this.f4397a == null || a5Var == null) {
            return;
        }
        Intent intent = new Intent("action.com.heytap.openid.OPEN_ID_SERVICE");
        intent.setComponent(new ComponentName("com.heytap.openid", "com.heytap.openid.IdentifyService"));
        w5.a(this.f4397a, intent, a5Var, new a());
    }

    @SuppressLint({"PackageManagerGetSignatures"})
    public String a(IBinder iBinder) throws PackageManager.NameNotFoundException, NoSuchAlgorithmException, RemoteException, c5 {
        String packageName = this.f4397a.getPackageName();
        String str = this.b;
        if (str == null) {
            byte[] digest = MessageDigest.getInstance("SHA1").digest(this.f4397a.getPackageManager().getPackageInfo(packageName, 64).signatures[0].toByteArray());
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
}
