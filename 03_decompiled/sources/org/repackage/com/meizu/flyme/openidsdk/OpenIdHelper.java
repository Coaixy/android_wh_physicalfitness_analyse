package org.repackage.com.meizu.flyme.openidsdk;

import android.content.Context;
import android.util.Log;
import com.yfanads.android.qapp.Val;
import java.lang.reflect.Method;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes9.dex */
public class OpenIdHelper {

    /* renamed from: a, reason: collision with root package name */
    private static final String f12767a = "OpenIdHelper";
    private static Method b;

    public static String a(Context context) {
        b a2 = b.a();
        return a2.a(context.getApplicationContext(), a2.f12770a);
    }

    public static String b(Context context) {
        b a2 = b.a();
        return a2.a(context.getApplicationContext(), a2.b);
    }

    public static String c(Context context) {
        b a2 = b.a();
        return a2.a(context.getApplicationContext(), a2.d);
    }

    public static String d(Context context) {
        b a2 = b.a();
        return a2.a(context.getApplicationContext(), a2.c);
    }

    public static void a(boolean z) {
        b.a();
        b.a(z);
    }

    public static final boolean a() {
        Context context = null;
        try {
            if (b == null) {
                Method method = Class.forName(Val.AT).getMethod("currentApplication", null);
                b = method;
                method.setAccessible(true);
            }
            context = (Context) b.invoke(null, null);
        } catch (Exception e) {
            Log.e(f12767a, "ActivityThread:currentApplication --> " + e.toString());
        }
        if (context == null) {
            return false;
        }
        return b.a().a(context, false);
    }
}
