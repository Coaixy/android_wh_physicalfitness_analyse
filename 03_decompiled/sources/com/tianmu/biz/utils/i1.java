package com.tianmu.biz.utils;

import android.annotation.SuppressLint;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import androidx.core.content.ContextCompat;
import com.efs.sdk.base.core.util.NetworkUtil;
import com.tianmu.TianmuSDK;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class i1 {

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        public String f10386a = "";
        public String b = "";
    }

    @SuppressLint({"HardwareIds"})
    public static a a(boolean z) {
        WifiManager wifiManager;
        WifiInfo connectionInfo;
        a aVar = new a();
        try {
            int checkSelfPermission = ContextCompat.checkSelfPermission(TianmuSDK.getInstance().getContext(), com.kuaishou.weapon.p0.g.d);
            int checkSelfPermission2 = ContextCompat.checkSelfPermission(TianmuSDK.getInstance().getContext(), "android.permission.ACCESS_COARSE_LOCATION");
            if (z && checkSelfPermission == 0 && checkSelfPermission2 == 0 && (wifiManager = (WifiManager) TianmuSDK.getInstance().getContext().getApplicationContext().getApplicationContext().getSystemService(NetworkUtil.NETWORK_TYPE_WIFI)) != null && (connectionInfo = wifiManager.getConnectionInfo()) != null) {
                aVar.f10386a = connectionInfo.getSSID();
                aVar.b = connectionInfo.getMacAddress();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return aVar;
    }

    @SuppressLint({"MissingPermission"})
    public static boolean a() {
        NetworkInfo networkInfo = null;
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) TianmuSDK.getInstance().getContext().getSystemService("connectivity");
            if (connectivityManager != null) {
                networkInfo = connectivityManager.getActiveNetworkInfo();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return networkInfo != null && 1 == networkInfo.getType();
    }
}
