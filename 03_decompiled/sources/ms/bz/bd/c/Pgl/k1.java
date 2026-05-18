package ms.bz.bd.c.Pgl;

import android.annotation.SuppressLint;
import android.content.Context;
import android.telephony.TelephonyManager;
import java.lang.reflect.Method;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes9.dex */
public final class k1 {
    static String ix;
    static String st;

    @SuppressLint({"MissingPermission"})
    public static synchronized String ix(Context context) {
        TelephonyManager telephonyManager;
        synchronized (k1.class) {
            String str = st;
            if (str != null) {
                return v1.st(str);
            }
            try {
                telephonyManager = (TelephonyManager) context.getSystemService("phone");
            } catch (Throwable unused) {
            }
            if (telephonyManager == null) {
                throw new NullPointerException("null TM");
            }
            Method declaredMethod = telephonyManager.getClass().getDeclaredMethod(new String(pblr.st("676574537562736372696265724964")), null);
            declaredMethod.setAccessible(true);
            ix = (String) declaredMethod.invoke(telephonyManager, null);
            return v1.st(ix);
        }
    }

    @SuppressLint({"MissingPermission"})
    public static synchronized String st(Context context) {
        TelephonyManager telephonyManager;
        synchronized (k1.class) {
            String str = st;
            if (str != null) {
                return v1.st(str);
            }
            try {
                telephonyManager = (TelephonyManager) context.getSystemService("phone");
            } catch (Throwable unused) {
            }
            if (telephonyManager == null) {
                throw new NullPointerException("null TM");
            }
            Method declaredMethod = telephonyManager.getClass().getDeclaredMethod(new String(pblr.st("6765744465766963654964")), null);
            declaredMethod.setAccessible(true);
            st = (String) declaredMethod.invoke(telephonyManager, null);
            return v1.st(st);
        }
    }
}
