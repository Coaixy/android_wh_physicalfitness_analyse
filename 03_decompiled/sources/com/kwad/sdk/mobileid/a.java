package com.kwad.sdk.mobileid;

import android.content.Context;
import android.os.Build;
import androidx.core.content.ContextCompat;
import com.kuaishou.weapon.p0.g;
import com.kwad.sdk.core.config.e;
import com.kwad.sdk.mobileid.a.a.a;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.utils.ai;
import com.kwad.sdk.utils.aq;
import com.kwad.sdk.utils.be;
import com.kwad.sdk.utils.bf;
import com.kwad.sdk.utils.bi;
import com.kwad.sdk.utils.i;
import java.util.concurrent.TimeUnit;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class a {
    private static String TAG = "MobileIdManager";
    public static com.kwad.sdk.mobileid.a.a.a bhU;
    private static Context mContext;

    private static d RU() {
        d dVar;
        Context context = mContext;
        int e = aq.e(context, bf.dS(context), be.useNetworkStateDisable());
        try {
            if (aq.isWifiConnected(mContext)) {
                boolean z = e == 1;
                boolean z2 = !RV();
                if (z && z2) {
                    dVar = new d(true, "uaidTokenCanRequestByWifi");
                    i.schedule(new bi() { // from class: com.kwad.sdk.mobileid.a.1
                        @Override // com.kwad.sdk.utils.bi
                        public final void doTask() {
                            a.cB(a.mContext);
                            com.kwad.sdk.core.d.c.w(a.TAG, "requestMobileIdChangeToyMobileData");
                            i.schedule(new bi() { // from class: com.kwad.sdk.mobileid.a.1.1
                                @Override // com.kwad.sdk.utils.bi
                                public final void doTask() {
                                    a.RW();
                                    com.kwad.sdk.core.d.c.w(a.TAG, "schedule unbindNetwork");
                                }
                            }, 2L, TimeUnit.SECONDS);
                        }
                    }, e.KC(), TimeUnit.SECONDS);
                } else {
                    dVar = z ? new d(false, "noRequestByBrand") : z2 ? new d(false, "noRequestByNoCMCC") : new d(false, "noRequestByBrandAndCMCC");
                }
            } else {
                dVar = new d(true, "uaidTokenCanRequest");
                new com.kwad.sdk.mobileid.a.a().cC(mContext);
                com.kwad.sdk.core.d.c.w(TAG, "requestMobileIdByMobileData");
            }
            return dVar;
        } catch (Exception e2) {
            d dVar2 = new d(false, "noRequestByException");
            dVar2.gZ(e2.getMessage());
            ServiceProvider.reportSdkCaughtException(e2);
            return dVar2;
        }
    }

    private static boolean RV() {
        String str = Build.MANUFACTURER;
        com.kwad.sdk.core.d.c.w(TAG, "isHuaweiOrHonorDevice manufacturer: " + str);
        return "HUAWEI".equalsIgnoreCase(str) || "HONOR".equalsIgnoreCase(str);
    }

    public static void RW() {
        synchronized (a.class) {
            try {
                if (bhU != null) {
                    com.kwad.sdk.core.d.c.w(TAG, "unbindNetwork");
                    bhU.RW();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private static d RX() {
        boolean UX = ai.UX();
        return new d(UX && !ai.Vj() && RY(), !UX ? "noRequestByUaidEnable" : ai.Vj() ? "noRequestByUaidExist" : !RY() ? "noNetworkPermission" : "uaidTokenCanRequest");
    }

    private static boolean RY() {
        String[] strArr = {g.b, g.d, "android.permission.CHANGE_NETWORK_STATE", g.f6411a};
        for (int i = 0; i < 4; i++) {
            if (ContextCompat.checkSelfPermission(ServiceProvider.getContext(), strArr[i]) != 0) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void cB(final Context context) {
        if (bhU == null) {
            bhU = new com.kwad.sdk.mobileid.a.a.a();
        }
        c.b(context, new d(true, "uaidTokenCanRequestByWifiPre"));
        bhU.a(context, new a.InterfaceC0810a() { // from class: com.kwad.sdk.mobileid.a.2
            @Override // com.kwad.sdk.mobileid.a.a.a.InterfaceC0810a
            public final void Sb() {
                new com.kwad.sdk.mobileid.a.a().d(context, true);
            }
        });
    }

    public static void init(Context context) {
        mContext = context;
        d RX = RX();
        if (RX.isSuccess()) {
            RX = RU();
            com.kwad.sdk.core.d.c.d(TAG, "init success :" + RX);
        } else {
            com.kwad.sdk.core.d.c.d(TAG, "init error: " + RX.Sc());
        }
        c.a(context, RX);
    }
}
