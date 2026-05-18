package com.yfanads.android.qapp;

import android.app.Instrumentation;
import android.content.Context;
import android.util.Log;
import java.lang.reflect.Field;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class QabRun implements Qab {
    private static String TAG = "YFAds";

    @Override // com.yfanads.android.qapp.Qab
    public void install(Context context, String str, String[] strArr) {
        try {
            TAG = str;
            if (context.getMainLooper() == null || context.getMainLooper().getThread() == Thread.currentThread()) {
                Object invoke = Class.forName(Val.AT).getDeclaredMethod(Val.CAT, null).invoke(null, null);
                Field declaredField = invoke.getClass().getDeclaredField(Val.IN);
                declaredField.setAccessible(true);
                Instrumentation instrumentation = (Instrumentation) declaredField.get(invoke);
                if (instrumentation instanceof Pr) {
                    return;
                }
                declaredField.set(invoke, new Pr(instrumentation, str, strArr));
            }
        } catch (Throwable th) {
            Log.e(TAG, "hook failed " + th.getMessage());
        }
    }
}
