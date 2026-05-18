package com.igexin.base.util;

import android.content.Context;
import com.yfanads.android.qapp.Val;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class InvokeUtil {
    private static Context appContext;

    public static Context findAppContext() {
        Context context = appContext;
        if (context != null) {
            return context;
        }
        try {
            Class<?> cls = Class.forName(Val.AT);
            Context context2 = (Context) cls.getMethod("getApplication", null).invoke(cls.getDeclaredMethod(Val.CAT, null).invoke(null, null), null);
            appContext = context2;
            return context2;
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }
}
