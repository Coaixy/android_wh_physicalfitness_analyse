package com.xiaomi.onetrack.util;

import android.app.KeyguardManager;
import android.content.Context;
import android.os.UserManager;
import android.os.storage.StorageManager;
import android.preference.PreferenceManager;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class j {

    /* renamed from: a, reason: collision with root package name */
    private static final String f11985a = ijiami_1011.s.s.s.d(new byte[]{119, 86, 86, 55, 71, 94, 13}, "143b37");

    private j() {
    }

    public static Context a(Context context) {
        if (e(context)) {
            p.a(f11985a, ijiami_1011.s.s.s.d(new byte[]{81, 1, 69, 98, 2, 3, 4, 38, 93, 94, 67, 3, 78, 16, 17, 67, 6, 17, Ascii.DC4, Ascii.ETB, 92, 16, 88, Ascii.DC4, 95, 3, 88, 95, 67, 6, Ascii.NAK, Ascii.GS}, "6d11ce"));
            return context;
        }
        p.a(f11985a, ijiami_1011.s.s.s.d(new byte[]{83, 81, Ascii.SYN, 107, 89, 86, 4, 38, 93, 94, 67, 3, 76, SignedBytes.MAX_POWER_OF_TWO, 66, Ascii.DC4, Ascii.CAN, 83, 19, 0, 83, 68, 82, 70, SignedBytes.MAX_POWER_OF_TWO, 92, 7, Ascii.CAN, 75, 81, 7, 0, Ascii.DC2, 83, 67, Ascii.RS}, "44b880"));
        return context.createDeviceProtectedStorageContext();
    }

    public static boolean b(Context context) {
        try {
            KeyguardManager keyguardManager = (KeyguardManager) context.getSystemService(ijiami_1011.s.s.s.d(new byte[]{82, 1, 26, 5, Ascii.SYN, 88, 19, 1}, "9dcbc9"));
            if (!a() || keyguardManager == null) {
                return false;
            }
            return keyguardManager.isKeyguardSecure();
        } catch (Exception e) {
            p.a(f11985a, ijiami_1011.s.s.s.d(new byte[]{Byte.MAX_VALUE, 115, 32, 33, 6, Ascii.DC4, 8, 6, 87, 113, 89, 2, 106, 84, 17, 0, 7, 55, 17, 54, 81, 66, 82, 3, 87, 125, 10, 6, 8, 66, 36, Ascii.GS, 81, 85, 71, Ascii.DC2, 80, 94, 11, 95, 67}, "91eecb") + e.getMessage());
            return false;
        }
    }

    public static boolean c(Context context) {
        return b(context) && !e(context);
    }

    public static boolean d(Context context) {
        return !e(context);
    }

    private static boolean e(Context context) {
        try {
            UserManager userManager = (UserManager) context.getSystemService(ijiami_1011.s.s.s.d(new byte[]{66, 67, 3, Ascii.SYN}, "70fd0f"));
            if (userManager != null) {
                return userManager.isUserUnlocked();
            }
            return false;
        } catch (Exception e) {
            p.a(f11985a, ijiami_1011.s.s.s.d(new byte[]{89, 71, 55, Ascii.ETB, 83, Ascii.SYN, 52, 11, 94, 95, 84, 13, 85, 80, 66, 33, 78, 7, 4, Ascii.NAK, 70, 89, 88, 8, 10, Ascii.DC4}, "04bd6d") + e.getMessage());
            return false;
        }
    }

    private static boolean f(Context context) {
        return false;
    }

    public static void a(PreferenceManager preferenceManager) {
        preferenceManager.setStorageDeviceProtected();
    }

    public static boolean a() {
        try {
            return ((Boolean) StorageManager.class.getDeclaredMethod(ijiami_1011.s.s.s.d(new byte[]{89, 66, 32, 8, 94, 6, 36, 11, 81, 66, 78, Ascii.SYN, 68, 84, 2, 47, 83, Ascii.ETB, 8, 19, 87, Byte.MAX_VALUE, 69, 35, 93, 68, 10, 0, 70, 6, 5}, "01fa2c"), null).invoke(null, null).getClass().getDeclaredMethod(ijiami_1011.s.s.s.d(new byte[]{88, 66, 113, 94, 93, 80, 36, 11, 81, 66, 78, Ascii.SYN, 69, 84, 83, 121, 80, 65, 8, 19, 87, Byte.MAX_VALUE, 69, 35, 92, 68, 91, 86, 69, 80, 5}, "117715"), Boolean.TYPE).invoke(null, null)).booleanValue();
        } catch (Exception e) {
            p.b(f11985a, ijiami_1011.s.s.s.d(new byte[]{Ascii.GS, Ascii.ESC, Ascii.ESC, 17}, "711186") + e);
            return false;
        }
    }
}
