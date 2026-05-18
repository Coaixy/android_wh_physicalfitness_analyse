package com.heytap.nearx.tapplugin.pluginapi;

import android.app.Activity;
import android.app.Service;
import android.content.Context;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class PluginApi {
    public static long sHostApiCode = 0;
    public static Context sHostContext = null;
    public static Context sPluginContext = null;
    public static boolean sPluginMode = false;
    public static String sPluginName;
    public static int sPluginVersionCode;

    public static Activity getProxyActivity(Activity activity) {
        return (Activity) RefInvoker.invokeMethod(activity, "getProxyActivity", new Class[0], new Object[0]);
    }

    public static Service getProxyService(Service service) {
        return (Service) RefInvoker.invokeMethod(service, "getProxyService", new Class[0], new Object[0]);
    }
}
