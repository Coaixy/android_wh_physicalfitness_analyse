package com.heytap.mspsdk;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import com.heytap.mspsdk.core.crash.a;
import com.heytap.mspsdk.core.crash.c;
import com.heytap.mspsdk.core.e;
import com.heytap.mspsdk.exception.MspSdkException;
import com.heytap.mspsdk.guide.b;
import com.heytap.mspsdk.log.MspLog;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class MspSdk {
    private static final String TAG = "MspSdk";
    private static AtomicBoolean sInitialized = new AtomicBoolean(false);

    public static void addMspProcessCrashListener(Context context, String str, c cVar) {
        try {
            MspLog.d(TAG, "addMspProcessCrashListener:" + str);
            if (context != null && context.getApplicationContext() != null) {
                String a2 = a.a(context, str);
                a.a().a(context);
                a.a().a(context, a2, cVar);
            }
        } catch (Exception e) {
            MspLog.e(TAG, e);
        }
    }

    public static <T> T apiProxy(Class<T> cls, Bundle bundle) throws MspSdkException {
        return (T) com.heytap.mspsdk.proxy.a.a().a(cls, null, null, bundle);
    }

    public static synchronized void init(Context context) {
        synchronized (MspSdk.class) {
            if (sInitialized.get()) {
                MspLog.iIgnore(TAG, "Sdk has initialized! version:2.0.1.7");
                return;
            }
            MspLog.iIgnore(TAG, "Sdk init start");
            e.a().a(context);
            sInitialized.set(true);
            MspLog.iIgnore(TAG, "Sdk init finish, version:2.0.1.7");
        }
    }

    public static boolean preConnectToMspCore() {
        return e.a().a((ArrayList<String>) null);
    }

    public static void removeOnDownloadInstallListener() {
        e.a().d();
    }

    public static void setOnDownloadInstallListener(b bVar) {
        e.a().a(bVar);
    }

    public static <T> T apiProxy(Class<T> cls, Parcelable parcelable, Bundle bundle) throws MspSdkException {
        return (T) com.heytap.mspsdk.proxy.a.a().a(cls, null, parcelable, bundle);
    }

    public static <T, R extends T> T apiProxy(R r) throws MspSdkException {
        return (T) apiProxy(r, (com.heytap.mspsdk.event.b) null);
    }

    public static <T, R extends T> T apiProxy(R r, com.heytap.mspsdk.event.b bVar) throws MspSdkException {
        return (T) com.heytap.mspsdk.proxy.a.a().a(r, bVar);
    }
}
