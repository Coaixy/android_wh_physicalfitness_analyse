package org.repackage.com.heytap.openid.sdk;

import android.content.Context;
import org.repackage.a.a.a.a.a;
import org.repackage.a.a.a.a.c;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes9.dex */
public class OpenIDSDK {
    public static void a(Context context) {
        a.b = c.a.f12765a.a(context.getApplicationContext());
        a.f12761a = true;
    }

    public static String b(Context context) {
        if (a.f12761a) {
            return c.a.f12765a.a(context.getApplicationContext(), "GUID");
        }
        throw new RuntimeException("SDK Need Init First!");
    }

    public static String c(Context context) {
        if (a.f12761a) {
            return c.a.f12765a.a(context.getApplicationContext(), "OUID");
        }
        throw new RuntimeException("SDK Need Init First!");
    }

    public static String d(Context context) {
        if (a.f12761a) {
            return c.a.f12765a.a(context.getApplicationContext(), "DUID");
        }
        throw new RuntimeException("SDK Need Init First!");
    }

    public static String e(Context context) {
        if (a.f12761a) {
            return c.a.f12765a.a(context.getApplicationContext(), "AUID");
        }
        throw new RuntimeException("SDK Need Init First!");
    }

    public static boolean a() {
        if (a.f12761a) {
            return a.b;
        }
        throw new RuntimeException("SDK Need Init First!");
    }
}
