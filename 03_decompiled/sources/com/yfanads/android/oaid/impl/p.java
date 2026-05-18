package com.yfanads.android.oaid.impl;

import android.annotation.SuppressLint;
import android.app.Application;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.IBinder;
import android.os.RemoteException;
import com.yfanads.android.oaid.impl.n;
import com.yfanads.android.oaid.impl.p;
import com.yfanads.android.oaid.repackage.com.heytap.openid.IOpenID;
import com.yfanads.android.utils.YFLog;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class p implements com.yfanads.android.oaid.ifs.b {

    /* renamed from: a, reason: collision with root package name */
    public final Context f12558a;
    public String b;

    public p(Context context) {
        if (context instanceof Application) {
            this.f12558a = context;
        } else {
            this.f12558a = context.getApplicationContext();
        }
    }

    @Override // com.yfanads.android.oaid.ifs.b
    public boolean a() {
        Context context = this.f12558a;
        if (context == null) {
            return false;
        }
        try {
            return context.getPackageManager().getPackageInfo("com.heytap.openid", 0) != null;
        } catch (Exception e) {
            YFLog.debug(e);
            return false;
        }
    }

    @SuppressLint({"PackageManagerGetSignatures"})
    public final String b(IBinder iBinder) throws PackageManager.NameNotFoundException, NoSuchAlgorithmException, RemoteException, com.yfanads.android.oaid.a {
        String packageName = this.f12558a.getPackageName();
        String str = this.b;
        if (str != null) {
            return a(iBinder, packageName, str);
        }
        byte[] digest = MessageDigest.getInstance("SHA1").digest(this.f12558a.getPackageManager().getPackageInfo(packageName, 64).signatures[0].toByteArray());
        StringBuilder sb = new StringBuilder();
        for (byte b : digest) {
            sb.append(Integer.toHexString((b & 255) | 256).substring(1, 3));
        }
        String sb2 = sb.toString();
        this.b = sb2;
        return a(iBinder, packageName, sb2);
    }

    @Override // com.yfanads.android.oaid.ifs.b
    public void a(com.yfanads.android.oaid.ifs.a aVar) {
        if (this.f12558a != null) {
            Intent intent = new Intent("action.com.heytap.openid.OPEN_ID_SERVICE");
            intent.setComponent(new ComponentName("com.heytap.openid", "com.heytap.openid.IdentifyService"));
            n.a(this.f12558a, intent, aVar, new n.a() { // from class: vs1
                @Override // com.yfanads.android.oaid.impl.n.a
                public final String a(IBinder iBinder) {
                    String a2;
                    a2 = p.this.a(iBinder);
                    return a2;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ String a(IBinder iBinder) throws com.yfanads.android.oaid.a, RemoteException {
        try {
            return b(iBinder);
        } catch (RemoteException e) {
            throw e;
        } catch (com.yfanads.android.oaid.a e2) {
            throw e2;
        } catch (Exception e3) {
            throw new com.yfanads.android.oaid.a(e3);
        }
    }

    public String a(IBinder iBinder, String str, String str2) throws RemoteException, com.yfanads.android.oaid.a {
        IOpenID asInterface = IOpenID.Stub.asInterface(iBinder);
        if (asInterface != null) {
            return asInterface.getSerID(str, str2, "OUID");
        }
        throw new com.yfanads.android.oaid.a("IOpenID is null");
    }
}
