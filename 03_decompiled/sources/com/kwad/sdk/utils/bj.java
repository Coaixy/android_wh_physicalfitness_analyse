package com.kwad.sdk.utils;

import android.annotation.SuppressLint;
import android.content.Context;
import android.telephony.CellInfo;
import android.telephony.CellLocation;
import android.telephony.CellSignalStrength;
import android.telephony.TelephonyManager;
import android.telephony.cdma.CdmaCellLocation;
import android.telephony.gsm.GsmCellLocation;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.core.content.ContextCompat;
import com.kwad.sdk.service.ServiceProvider;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class bj {
    private static Context bpg;
    private static Map<String, m> bph = new HashMap();

    public static class a extends m<com.kwad.sdk.k.a.b> {
        private static com.kwad.sdk.k.a.b bpi;

        public a(boolean z) {
            super(z);
        }

        @RequiresApi(api = 17)
        @SuppressLint({"BlockedPrivateApi"})
        private static int a(CellInfo cellInfo) {
            if (cellInfo == null) {
                return -1;
            }
            try {
                return ((CellSignalStrength) ab.callMethod(cellInfo, "getCellSignalStrength", new Object[0])).getLevel();
            } catch (Throwable unused) {
                return -1;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        @Override // com.kwad.sdk.utils.m
        /* renamed from: ej, reason: merged with bridge method [inline-methods] */
        public com.kwad.sdk.k.a.b cX(Context context) {
            int i;
            int i2;
            if (be.readLocationDisable() || ((com.kwad.sdk.service.a.h) ServiceProvider.get(com.kwad.sdk.service.a.h.class)).al(64L)) {
                return bpi;
            }
            com.kwad.sdk.k.a.b bVar = bpi;
            if (bVar != null) {
                return bVar;
            }
            CellInfo cellInfo = null;
            if (context == null || be.readLocationDisable()) {
                return null;
            }
            if (ContextCompat.checkSelfPermission(context, "android.permission.ACCESS_FINE_LOCATION") == -1) {
                return null;
            }
            if (bt.checkSelfPermission(context, "android.permission.ACCESS_FINE_LOCATION") == 0) {
                TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
                CellLocation cellLocation = telephonyManager.getCellLocation();
                if (cellLocation instanceof CdmaCellLocation) {
                    CdmaCellLocation cdmaCellLocation = (CdmaCellLocation) cellLocation;
                    i2 = cdmaCellLocation.getBaseStationId();
                    i = cdmaCellLocation.getNetworkId();
                } else if (cellLocation instanceof GsmCellLocation) {
                    GsmCellLocation gsmCellLocation = (GsmCellLocation) cellLocation;
                    i2 = gsmCellLocation.getCid();
                    i = gsmCellLocation.getLac();
                } else {
                    i = -1;
                    i2 = -1;
                }
                Iterator<CellInfo> it = telephonyManager.getAllCellInfo().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    CellInfo next = it.next();
                    if (next != null && next.isRegistered()) {
                        cellInfo = next;
                        break;
                    }
                }
                bpi = new com.kwad.sdk.k.a.b(i2, i, cellInfo != null ? a(cellInfo) : -1);
            }
            return bpi;
        }
    }

    public static class b extends m<com.kwad.sdk.k.a.f> {
        public b(boolean z) {
            super(z);
        }

        @Nullable
        private static com.kwad.sdk.k.a.f ek(Context context) {
            com.kwad.sdk.k.a.f fVar = new com.kwad.sdk.k.a.f();
            fVar.blH = bf.dW(context);
            fVar.blG = bf.dU(context);
            return fVar;
        }

        @Override // com.kwad.sdk.utils.m
        @Nullable
        public final /* synthetic */ com.kwad.sdk.k.a.f cX(Context context) {
            return ek(context);
        }
    }

    @Nullable
    public static com.kwad.sdk.k.a.b Ts() {
        if (We()) {
            return (com.kwad.sdk.k.a.b) ib("baseStationEnable");
        }
        return null;
    }

    @Nullable
    public static com.kwad.sdk.k.a.f Tt() {
        if (We()) {
            return (com.kwad.sdk.k.a.f) ib("simCardInfoEnable");
        }
        return null;
    }

    private static boolean We() {
        return bpg != null;
    }

    @Nullable
    private static <T> m<T> ia(String str) {
        try {
            return bph.get(str);
        } catch (Exception unused) {
            return null;
        }
    }

    @Nullable
    private static <T> T ib(String str) {
        m ia = ia(str);
        if (ia != null) {
            return (T) ia.cW(bpg);
        }
        return null;
    }

    public static void init(Context context) {
        if (context == null) {
            return;
        }
        com.kwad.sdk.service.a.h hVar = (com.kwad.sdk.service.a.h) ServiceProvider.get(com.kwad.sdk.service.a.h.class);
        if (hVar == null) {
            com.kwad.sdk.core.d.c.d("SensitiveInfoCollectors", "init sdkConfigProvider is null");
            return;
        }
        if (!We()) {
            bpg = context.getApplicationContext();
            bph.put("baseStationEnable", new a(hVar.FG()));
            bph.put("simCardInfoEnable", new b(hVar.FE()));
            return;
        }
        if (bph.containsKey("baseStationEnable")) {
            boolean FG = hVar.FG();
            m ia = ia("baseStationEnable");
            if (ia != null) {
                ia.cr(FG);
            }
        }
        if (bph.containsKey("simCardInfoEnable")) {
            boolean FE = hVar.FE();
            m ia2 = ia("simCardInfoEnable");
            if (ia2 != null) {
                ia2.cr(FE);
            }
        }
    }
}
