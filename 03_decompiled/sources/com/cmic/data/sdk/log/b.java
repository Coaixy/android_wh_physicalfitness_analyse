package com.cmic.data.sdk.log;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.text.TextUtils;
import com.cmic.data.sdk.log.TYRZDataAgent;
import java.util.HashMap;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
final class b {

    /* renamed from: a, reason: collision with root package name */
    private static Map<String, Long> f3985a = new HashMap();

    public static boolean a(Context context, boolean z, String str, HashMap<String, String> hashMap, TYRZDataAgent.OnCallback onCallback) {
        if (context == null) {
            o.b("TYRZDataAgent", "Exception occurent in listenCrash ,context can't be null");
            if (onCallback != null) {
                onCallback.onEventComplete(g.a("102203", "Exception occurent in listenCrash ,context can't be null"));
            }
            return false;
        }
        if (!z) {
            o.b("TYRZDataAgent", "Please call init");
            if (onCallback != null) {
                onCallback.onEventComplete(g.a("102203", "Please call init"));
            }
            return false;
        }
        if (!TYRZDataAgent.b) {
            o.b("TYRZDataAgent", "功能已关闭");
            if (onCallback != null) {
                onCallback.onEventComplete(g.a("200090", "功能已关闭"));
            }
            return false;
        }
        if (TextUtils.isEmpty(str) || l.a(str, 100)) {
            o.b("TYRZDataAgent", "Exception occurent in onEvent ,eventId can't be empty or length more than 100");
            if (onCallback != null) {
                onCallback.onEventComplete(g.a("102203", "Exception occurent in onEvent ,eventId cann't be empty or length more than 100"));
            }
            return false;
        }
        if (!str.contains("#")) {
            return true;
        }
        o.a("TYRZDataAgent", "the eventId contain illegal char");
        if (onCallback != null) {
            onCallback.onEventComplete(g.a("102203", "the eventId contain illegal char"));
        }
        return false;
    }

    public static boolean a(Context context, boolean z, String str, String str2) {
        if (context != null) {
            if (!TextUtils.isEmpty(str)) {
                return true;
            }
            o.b("TYRZDataAgent", "AppId cannot be empty");
            throw new RuntimeException("AppId cannot be empty");
        }
        o.b("TYRZDataAgent", "Context cannot be null");
        throw new RuntimeException("Context cannot be null");
    }

    public static boolean a(Context context) {
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            if (connectivityManager == null) {
                o.a("TYRZDataAgent", "Please check the network status");
                return false;
            }
            NetworkInfo[] allNetworkInfo = connectivityManager.getAllNetworkInfo();
            if (allNetworkInfo == null) {
                return true;
            }
            for (NetworkInfo networkInfo : allNetworkInfo) {
                if (networkInfo.getState() == NetworkInfo.State.CONNECTED) {
                    return true;
                }
            }
            o.a("TYRZDataAgent", "Please check the network status");
            return false;
        } catch (Exception e) {
            k.f3994a.add(e);
            return true;
        }
    }
}
