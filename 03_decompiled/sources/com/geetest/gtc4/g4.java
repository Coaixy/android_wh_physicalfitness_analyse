package com.geetest.gtc4;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.os.Build;
import android.os.IBinder;
import android.os.IInterface;
import android.text.TextUtils;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public abstract class g4 {
    public static String b = null;
    public static boolean c = false;
    public static boolean d = false;
    public static final CountDownLatch e = new CountDownLatch(1);

    /* renamed from: a, reason: collision with root package name */
    public f4 f4460a;

    public final boolean a(Context context) {
        long longVersionCode;
        if (d) {
            return c;
        }
        boolean z = false;
        if (context == null || TextUtils.isEmpty("com.huawei.hwid")) {
            c = false;
        } else {
            try {
                if (h4.d == null) {
                    h4.d = context.getPackageManager();
                }
                PackageInfo packageInfo = h4.d.getPackageInfo("com.huawei.hwid", 0);
                if (Build.VERSION.SDK_INT >= 28) {
                    if (packageInfo != null) {
                        longVersionCode = packageInfo.getLongVersionCode();
                        if (longVersionCode >= 1) {
                            return true;
                        }
                    }
                    return false;
                }
                if (packageInfo != null && packageInfo.versionCode > 0) {
                    z = true;
                }
                c = z;
            } catch (Throwable unused) {
                return false;
            }
        }
        d = true;
        return c;
    }

    public final boolean b(Context context) {
        if (context == null || TextUtils.isEmpty("com.huawei.hwid")) {
            return false;
        }
        if (this.f4460a == null) {
            this.f4460a = new f4(e);
        }
        Intent intent = new Intent();
        e4 e4Var = null;
        if (TextUtils.isEmpty(null)) {
            intent.setPackage("com.huawei.hwid");
        } else {
            intent.setComponent(new ComponentName("com.huawei.hwid", (String) null));
        }
        if (!TextUtils.isEmpty("com.uodis.opendevice.OPENIDS_SERVICE")) {
            intent.setAction("com.uodis.opendevice.OPENIDS_SERVICE");
        }
        f4 f4Var = this.f4460a;
        if (f4Var.f4455a != null) {
            return true;
        }
        try {
            boolean bindService = context.bindService(intent, f4Var, 1);
            f4Var.b.await(1L, TimeUnit.SECONDS);
            IBinder iBinder = f4Var.c;
            if (iBinder != null) {
                IInterface queryLocalInterface = iBinder.queryLocalInterface("com.uodis.opendevice.aidl.OpenDeviceIdentifierService");
                e4Var = queryLocalInterface instanceof e4 ? (e4) queryLocalInterface : new e4(iBinder);
            }
            f4Var.f4455a = e4Var;
            return bindService;
        } catch (Throwable unused) {
            return false;
        }
    }
}
