package com.tianmu.biz.utils;

import android.annotation.SuppressLint;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.LinkProperties;
import android.net.Network;
import android.net.NetworkInfo;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import com.efs.sdk.base.core.util.NetworkUtil;
import com.tianmu.TianmuSDK;
import com.tianmu.config.TianmuInitConfig;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class j0 {
    @SuppressLint({"MissingPermission"})
    public static String a(Context context) {
        ConnectivityManager connectivityManager;
        NetworkInfo activeNetworkInfo;
        NetworkInfo.State state;
        TianmuInitConfig config = TianmuSDK.getInstance().getConfig();
        if (config != null && !config.isCanUseWifiState()) {
            return "unknown";
        }
        try {
            connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        } catch (Throwable th) {
            th.printStackTrace();
            return "unknown";
        }
        if (connectivityManager != null && (activeNetworkInfo = connectivityManager.getActiveNetworkInfo()) != null && activeNetworkInfo.isAvailable()) {
            NetworkInfo networkInfo = connectivityManager.getNetworkInfo(1);
            if (networkInfo != null && (state = networkInfo.getState()) != null && (state == NetworkInfo.State.CONNECTED || state == NetworkInfo.State.CONNECTING)) {
                return NetworkUtil.NETWORK_TYPE_WIFI;
            }
            TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
            if (telephonyManager == null) {
                return "unknown";
            }
            int networkType = telephonyManager.getNetworkType();
            if (networkType != 19) {
                if (networkType == 20) {
                    return NetworkUtil.NETWORK_CLASS_5G;
                }
                switch (networkType) {
                }
                return "unknown";
            }
            return NetworkUtil.NETWORK_CLASS_4G;
        }
        return "unknown";
    }

    private static String b(Context context) {
        ConnectivityManager connectivityManager;
        Network activeNetwork;
        LinkProperties linkProperties;
        Context context2 = TianmuSDK.getInstance().getContext();
        if (context2.getPackageManager().checkPermission(com.kuaishou.weapon.p0.g.b, context2.getPackageName()) != 0 || (connectivityManager = (ConnectivityManager) context.getSystemService("connectivity")) == null || (activeNetwork = connectivityManager.getActiveNetwork()) == null || (linkProperties = connectivityManager.getLinkProperties(activeNetwork)) == null || linkProperties.getLinkAddresses() == null || linkProperties.getLinkAddresses().size() == 0) {
            return null;
        }
        InetAddress address = linkProperties.getLinkAddresses().get(linkProperties.getLinkAddresses().size() - 1).getAddress();
        if (!(address instanceof Inet6Address)) {
            return null;
        }
        Inet6Address inet6Address = (Inet6Address) address;
        if (a(inet6Address)) {
            return inet6Address.getHostAddress().split("%")[0];
        }
        return null;
    }

    public static List<String> a() {
        ArrayList arrayList = new ArrayList();
        try {
            String b = b(TianmuSDK.getInstance().getContext());
            if (!TextUtils.isEmpty(b)) {
                arrayList.add(b);
            }
        } catch (Exception unused) {
        }
        return arrayList;
    }

    private static boolean a(Inet6Address inet6Address) {
        return (inet6Address.getAddress()[0] & 224) == 32;
    }
}
