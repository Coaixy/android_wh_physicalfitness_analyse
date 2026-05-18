package com.hihonor.updater.installsdk;

import android.text.TextUtils;
import com.hihonor.updater.installsdk.api.AppStatusInfo;
import com.huawei.openalliance.ad.views.PPSLabelView;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    private static final ConcurrentHashMap<String, Integer> f5224a = new ConcurrentHashMap<>();

    public static List<String> a() {
        return new ArrayList(f5224a.keySet());
    }

    public static void b(AppStatusInfo appStatusInfo) {
        if (appStatusInfo == null || TextUtils.isEmpty(appStatusInfo.getPackageName())) {
            return;
        }
        String packageName = appStatusInfo.getPackageName();
        int status = appStatusInfo.getStatus();
        synchronized (a.class) {
            f5224a.put(packageName, Integer.valueOf(status));
        }
    }

    private static boolean a(int i) {
        return -1 == i || 2008 == i || 2012 == i;
    }

    public static boolean b() {
        int intValue;
        synchronized (a.class) {
            try {
                ConcurrentHashMap<String, Integer> concurrentHashMap = f5224a;
                if (concurrentHashMap.isEmpty()) {
                    return false;
                }
                com.hihonor.updater.installsdk.c.a.c(a.class.getSimpleName(), "record size=" + concurrentHashMap.size());
                for (String str : concurrentHashMap.keySet()) {
                    Integer num = f5224a.get(str);
                    if (num != null && (intValue = num.intValue()) != -1 && intValue != 2012 && intValue != 2008) {
                        com.hihonor.updater.installsdk.c.a.c(a.class.getSimpleName(), "incomplete task " + str + PPSLabelView.Code + intValue);
                        return true;
                    }
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static boolean a(AppStatusInfo appStatusInfo) {
        if (appStatusInfo == null) {
            return true;
        }
        return a(appStatusInfo.getStatus());
    }
}
