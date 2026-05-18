package com.hihonor.adsdk.common.e.c.a;

import android.graphics.Rect;
import android.os.Build;
import java.lang.reflect.InvocationTargetException;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class d {
    private static final String hnadsa = "HwDisplaySizeUtil";
    private static final String hnadsb = "getDisplaySafeInsets";
    private static String hnadsc = "com.hihonor.android.view.ExtDisplaySizeUtilEx";

    static {
        if (Build.VERSION.SDK_INT < 31) {
            Object hnadsa2 = com.hihonor.adsdk.common.e.d.c.b.hnadsa((Object) null, "CLASS_NAME_EXTDISPLAYSIZEUTILEX", com.hihonor.adsdk.common.e.d.c.b.hnadsb);
            if (hnadsa2 instanceof String) {
                hnadsc = (String) hnadsa2;
            }
        }
    }

    private d() {
    }

    public static Rect hnadsa() {
        Object invoke;
        try {
            invoke = Class.forName(hnadsc).getMethod(hnadsb, null).invoke(null, null);
        } catch (ClassNotFoundException unused) {
            com.hihonor.adsdk.common.b.b.hnadsb(hnadsa, "getDisplaySafeInsets: ExtDisplaySizeUtilEx class not found : " + hnadsc, new Object[0]);
        } catch (IllegalAccessException unused2) {
            com.hihonor.adsdk.common.b.b.hnadsb(hnadsa, "getDisplaySafeInsets: illegal access exception : " + hnadsc, new Object[0]);
        } catch (NoSuchMethodException unused3) {
            com.hihonor.adsdk.common.b.b.hnadsb(hnadsa, "getDisplaySafeInsets: method not found : " + hnadsc, new Object[0]);
        } catch (InvocationTargetException unused4) {
            com.hihonor.adsdk.common.b.b.hnadsb(hnadsa, "getDisplaySafeInsets: invocation target exception : " + hnadsc, new Object[0]);
        }
        if (invoke instanceof Rect) {
            return (Rect) invoke;
        }
        com.hihonor.adsdk.common.b.b.hnadsb(hnadsa, "getDisplaySafeInsets: object is not Rect", new Object[0]);
        return new Rect();
    }
}
