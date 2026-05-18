package com.yfanads.android.qapp;

import android.app.Activity;
import android.app.Instrumentation;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.IBinder;
import android.text.TextUtils;
import android.util.Log;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.Set;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class Pr extends Instrumentation {
    private static String TAG = "YFAds";
    private final Instrumentation base;
    private String[] ucf;
    private String url = "";

    public Pr(Instrumentation instrumentation, String str, String[] strArr) {
        this.base = instrumentation;
        TAG = str;
        try {
            this.ucf = strArr;
            StringBuilder sb = new StringBuilder("hook quick-app uris: ");
            String[] strArr2 = this.ucf;
            sb.append(strArr2 != null ? strArr2.length : 0);
        } catch (Exception unused) {
            Log.e(TAG, "hook parse quick-app uris failed");
        }
    }

    private boolean ce(Intent intent) {
        Set<String> keySet;
        Bundle extras = intent.getExtras();
        if (extras != null && (keySet = extras.keySet()) != null && !keySet.isEmpty()) {
            Iterator<String> it = keySet.iterator();
            while (it.hasNext()) {
                Object obj = extras.get(it.next());
                new StringBuilder("hook checkExtras ").append(obj);
                if (obj instanceof String) {
                    String str = (String) obj;
                    if (mr(str)) {
                        this.url = str;
                        return true;
                    }
                }
            }
        }
        return false;
    }

    private boolean cu(Intent intent) {
        Uri data = intent.getData();
        if (data == null) {
            return false;
        }
        return mr(data.toString());
    }

    private Instrumentation.ActivityResult iol(Context context, IBinder iBinder, IBinder iBinder2, Activity activity, Intent intent, int i, Bundle bundle) {
        Method declaredMethod;
        try {
            declaredMethod = Instrumentation.class.getDeclaredMethod(Val.EXEC, Context.class, IBinder.class, IBinder.class, Activity.class, Intent.class, Integer.TYPE, Bundle.class);
            declaredMethod.setAccessible(true);
        } catch (Exception e) {
            e = e;
        }
        try {
            return (Instrumentation.ActivityResult) declaredMethod.invoke(this.base, context, iBinder, iBinder2, activity, intent, Integer.valueOf(i), bundle);
        } catch (Exception e2) {
            e = e2;
            throw new RuntimeException(e);
        }
    }

    private boolean mr(String str) {
        for (String str2 : this.ucf) {
            if (mr(str, str2)) {
                new StringBuilder("hook blocked quick-app uri: ").append(str2);
                return true;
            }
        }
        return false;
    }

    private boolean sb(Intent intent) {
        String[] strArr;
        if (intent == null || (strArr = this.ucf) == null || strArr.length == 0) {
            return false;
        }
        if (cu(intent)) {
            return true;
        }
        return ce(intent);
    }

    public Instrumentation.ActivityResult execStartActivity(Context context, IBinder iBinder, IBinder iBinder2, Activity activity, Intent intent, int i, Bundle bundle) {
        if (!sb(intent)) {
            return iol(context, iBinder, iBinder2, activity, intent, i, bundle);
        }
        StringBuilder sb = new StringBuilder("hook blocked quick-app intent: ");
        sb.append(intent);
        sb.append(HiAnalyticsConstant.REPORT_VAL_SEPARATOR);
        sb.append(this.url);
        Intent intent2 = new Intent(context, (Class<?>) DummyActivity.class);
        intent2.putExtra("blocked_original", intent.toUri(0));
        return iol(context, iBinder, iBinder2, activity, intent2, i, bundle);
    }

    private boolean mr(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return false;
        }
        return str.startsWith(str2);
    }
}
