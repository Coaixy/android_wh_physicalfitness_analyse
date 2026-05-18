package com.kwad.sdk.utils;

import android.content.Context;
import android.net.wifi.ScanResult;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import com.efs.sdk.base.core.util.NetworkUtil;
import com.kwad.sdk.service.ServiceProvider;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class cf {
    private static boolean bqF = false;
    private static final List<a> bqG = new CopyOnWriteArrayList();

    public static class a implements com.kwad.sdk.core.b {
        public String bqH;
        public String bqI;
        public int level;

        @Override // com.kwad.sdk.core.b
        public final void parseJson(@Nullable JSONObject jSONObject) {
        }

        @Override // com.kwad.sdk.core.b
        public final JSONObject toJson() {
            JSONObject jSONObject = new JSONObject();
            ac.putValue(jSONObject, "level", this.level);
            ac.putValue(jSONObject, "ssid", this.bqH);
            ac.putValue(jSONObject, "bssid", this.bqI);
            return jSONObject;
        }
    }

    public static boolean eF(Context context) {
        return (context.getApplicationInfo().targetSdkVersion < 29 || Build.VERSION.SDK_INT < 29) ? ContextCompat.checkSelfPermission(context, "android.permission.ACCESS_FINE_LOCATION") == -1 && ContextCompat.checkSelfPermission(context, "android.permission.ACCESS_COARSE_LOCATION") == -1 : ContextCompat.checkSelfPermission(context, "android.permission.ACCESS_FINE_LOCATION") == -1;
    }

    public static List<a> o(Context context, int i) {
        WifiManager wifiManager;
        if (be.useNetworkStateDisable()) {
            return new ArrayList();
        }
        if (!bqF && ServiceProvider.getSDKConfig().canReadNearbyWifiList()) {
            List<a> list = bqG;
            if (list.isEmpty() && context != null) {
                if (((com.kwad.sdk.service.a.h) ServiceProvider.get(com.kwad.sdk.service.a.h.class)).al(32L)) {
                    return list;
                }
                try {
                } catch (Exception e) {
                    bqF = true;
                    com.kwad.sdk.core.d.c.printStackTraceOnly(e);
                }
                if (eF(context) || (wifiManager = (WifiManager) context.getApplicationContext().getSystemService(NetworkUtil.NETWORK_TYPE_WIFI)) == null) {
                    return list;
                }
                WifiInfo connectionInfo = wifiManager.getConnectionInfo();
                List<ScanResult> scanResults = wifiManager.getScanResults();
                if (scanResults != null) {
                    for (ScanResult scanResult : scanResults) {
                        a aVar = new a();
                        aVar.bqH = scanResult.SSID;
                        aVar.bqI = scanResult.BSSID;
                        aVar.level = scanResult.level;
                        if (connectionInfo.getBSSID() == null || scanResult.BSSID == null || !TextUtils.equals(connectionInfo.getBSSID().replace("\"", ""), scanResult.BSSID.replace("\"", "")) || connectionInfo.getSSID() == null || scanResult.SSID == null || !TextUtils.equals(connectionInfo.getSSID().replace("\"", ""), scanResult.SSID.replace("\"", ""))) {
                            bqG.add(aVar);
                        } else {
                            bqG.add(0, aVar);
                        }
                        List<a> list2 = bqG;
                        if (list2.size() >= i) {
                            return list2;
                        }
                    }
                }
                return bqG;
            }
        }
        return bqG;
    }
}
