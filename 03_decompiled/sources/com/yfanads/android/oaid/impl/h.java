package com.yfanads.android.oaid.impl;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.IBinder;
import android.os.RemoteException;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.Log;
import com.yfanads.android.oaid.impl.h;
import com.yfanads.android.oaid.impl.n;
import com.yfanads.android.oaid.repackage.com.uodis.opendevice.aidl.OpenDeviceIdentifierService;
import java.util.concurrent.Executors;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class h implements com.yfanads.android.oaid.ifs.b {

    /* renamed from: a, reason: collision with root package name */
    public final Context f12551a;
    public String b;

    public h(Context context) {
        this.f12551a = context;
    }

    @Override // com.yfanads.android.oaid.ifs.b
    public final boolean a() {
        Context context = this.f12551a;
        if (context == null) {
            return false;
        }
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager.getPackageInfo("com.huawei.hwid", 0) != null) {
                this.b = "com.huawei.hwid";
                return true;
            }
            if (packageManager.getPackageInfo("com.huawei.hwid.tv", 0) != null) {
                this.b = "com.huawei.hwid.tv";
                return true;
            }
            this.b = "com.huawei.hms";
            return packageManager.getPackageInfo("com.huawei.hms", 0) != null;
        } catch (Exception e) {
            Log.e("OAID", "supported " + e.getMessage());
            return false;
        }
    }

    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public final void b(com.yfanads.android.oaid.ifs.a aVar) {
        Intent intent = new Intent("com.uodis.opendevice.OPENIDS_SERVICE");
        intent.setPackage(this.b);
        n.a(this.f12551a, intent, aVar, new n.a() { // from class: mp1
            @Override // com.yfanads.android.oaid.impl.n.a
            public final String a(IBinder iBinder) {
                return h.a(iBinder);
            }
        });
    }

    @Override // com.yfanads.android.oaid.ifs.b
    public final void a(final com.yfanads.android.oaid.ifs.a aVar) {
        Context context = this.f12551a;
        if (context != null) {
            try {
                String string = Settings.Global.getString(context.getContentResolver(), "pps_oaid");
                String string2 = Settings.Global.getString(this.f12551a.getContentResolver(), "pps_track_limit");
                StringBuilder sb = new StringBuilder("doGet oaid:");
                sb.append(string);
                sb.append(",limit:");
                sb.append(string2);
                if ("true".equalsIgnoreCase(string2)) {
                    aVar.onOAIDGetFail(new com.yfanads.android.oaid.a("User has disabled advertising identifier"));
                } else if (!TextUtils.isEmpty(string)) {
                    new StringBuilder("Get oaid from global settings: ").append(string);
                    aVar.onOAIDGetSuccess(string);
                } else {
                    Executors.newSingleThreadExecutor().execute(new Runnable() { // from class: ip1
                        @Override // java.lang.Runnable
                        public final void run() {
                            h.this.b(aVar);
                        }
                    });
                }
            } catch (Exception e) {
                Log.e("OAID", "supported " + e.getMessage());
                aVar.onOAIDGetFail(e);
            }
        }
    }

    public static /* synthetic */ String a(IBinder iBinder) throws com.yfanads.android.oaid.a, RemoteException {
        OpenDeviceIdentifierService asInterface = OpenDeviceIdentifierService.Stub.asInterface(iBinder);
        if (!asInterface.isOaidTrackLimited()) {
            return asInterface.getOaid();
        }
        throw new com.yfanads.android.oaid.a("User has disabled advertising identifier");
    }
}
