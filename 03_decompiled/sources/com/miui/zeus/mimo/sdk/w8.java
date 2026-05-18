package com.miui.zeus.mimo.sdk;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.os.Build;
import android.os.Looper;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.webkit.WebSettings;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import java.lang.reflect.InvocationTargetException;
import java.net.NetworkInterface;
import java.text.SimpleDateFormat;
import java.util.Enumeration;
import java.util.Locale;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class w8 {

    /* renamed from: a, reason: collision with root package name */
    public static volatile int f6983a;
    public static volatile int b;
    public static volatile int c;
    public static volatile int d;
    public static volatile u8 e;
    public static volatile String f;
    public static volatile String g;
    public static String h = ijiami_1011.s.s.s.d(new byte[0], "e8c4a8");

    static {
        new SimpleDateFormat(ijiami_1011.s.s.s.d(new byte[]{74, 78, Ascii.GS, Ascii.ESC, 47, 125, 5, 1}, "37dbb0"));
    }

    public static int a() {
        try {
            return ((Integer) Class.forName(ijiami_1011.s.s.s.d(new byte[]{89, 8, 86, 66, 92, 80, 5, 75, 93, 67, Ascii.EM, 53, 65, Ascii.NAK, 70, 85, 94, 105, 19, 10, 66, 85, 69, Ascii.DC2, 81, 3, 65}, "8f2039")).getMethod(ijiami_1011.s.s.s.d(new byte[]{82, 82, 67, 43, 95, Ascii.DC2}, "577b1f"), String.class, Integer.TYPE).invoke(null, ijiami_1011.s.s.s.d(new byte[]{Ascii.NAK, 0, 69, 71, 93, 16, Ascii.NAK, 75, 65, 73, 68, 72, 8, 16, 94, 88, SignedBytes.MAX_POWER_OF_TWO, 7, 8, Ascii.SYN, 66, 92, 86, Ascii.US, 58, 17, 78, 68, 81}, "ee744c"), 0)).intValue();
        } catch (ClassNotFoundException | IllegalAccessException | NoSuchMethodException | InvocationTargetException e2) {
            e2.printStackTrace();
            return 0;
        }
    }

    public static float b(Context context, float f2) {
        return f2 / context.getResources().getDisplayMetrics().density;
    }

    public static int c(Context context) {
        if (b == 0 || a() == 2) {
            DisplayMetrics displayMetrics = new DisplayMetrics();
            ((WindowManager) context.getSystemService(ijiami_1011.s.s.s.d(new byte[]{65, 90, 94, 92, 11, 78}, "6308d9"))).getDefaultDisplay().getRealMetrics(displayMetrics);
            b = Math.max(displayMetrics.heightPixels, displayMetrics.widthPixels);
        }
        return b;
    }

    public static int d(Context context) {
        if (f6983a == 0 || a() == 2) {
            DisplayMetrics displayMetrics = new DisplayMetrics();
            ((WindowManager) context.getSystemService(ijiami_1011.s.s.s.d(new byte[]{SignedBytes.MAX_POWER_OF_TWO, 94, 11, 81, 93, 66}, "77e525"))).getDefaultDisplay().getRealMetrics(displayMetrics);
            f6983a = Math.min(displayMetrics.heightPixels, displayMetrics.widthPixels);
        }
        return f6983a;
    }

    public static u8 e() {
        if (e == null) {
            synchronized (w8.class) {
                try {
                    if (e == null) {
                        e = new u8(ijiami_1011.s.s.s.d(new byte[]{104, 15, 58, 69, 83, 0}, "7be76c"));
                    }
                } finally {
                }
            }
        }
        return e;
    }

    public static String f() {
        if (b.h(h)) {
            return h;
        }
        if (Looper.myLooper() == null) {
            Looper.prepare();
        }
        try {
            h = WebSettings.getDefaultUserAgent(p8.f6839a);
        } catch (Exception unused) {
        }
        return h;
    }

    public static int a(Context context, float f2) {
        return Math.round(f2 * context.getResources().getDisplayMetrics().density);
    }

    public static int b(Context context) {
        synchronized (w8.class) {
            try {
                int identifier = context.getResources().getIdentifier(ijiami_1011.s.s.s.d(new byte[]{13, 81, 78, 88, 83, 0, Ascii.NAK, 12, 93, 94, 104, 4, 2, 66, 103, 89, 81, 8, 6, 13, 70}, "c0814a"), ijiami_1011.s.s.s.d(new byte[]{84, 80, 14, 7, 86}, "09cb87"), ijiami_1011.s.s.s.d(new byte[]{85, 88, 80, 17, 94, 90, 5}, "464c13"));
                if (identifier > 0) {
                    d = context.getResources().getDimensionPixelSize(identifier);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return d;
    }

    public static boolean c(Context context, String str) {
        try {
            Intent launchIntentForPackage = context.getPackageManager().getLaunchIntentForPackage(str);
            if (launchIntentForPackage == null) {
                return false;
            }
            context.startActivity(launchIntentForPackage);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    public static String d() {
        String b2 = b.b(ijiami_1011.s.s.s.d(new byte[]{71, 13, Ascii.EM, 14, 12, 71, 8, 75, SignedBytes.MAX_POWER_OF_TWO, 85, 80, 15, 90, 12}, "5b7ce2"), "");
        try {
            if (!TextUtils.isEmpty(b2)) {
                return b2;
            }
            Object invoke = Class.forName(ijiami_1011.s.s.s.d(new byte[]{84, 10, 84, 19, 89, 8, 5, 75, 93, 67, Ascii.EM, 42, 90, 7, 81, 13, 83, 45, 8, Ascii.SYN, 70}, "5d0a6a")).getMethod(ijiami_1011.s.s.s.d(new byte[]{86, 85, Ascii.DC2, 119, 92, 87, 0, 16, 94, 68}, "10f391"), null).invoke(null, null);
            Object invoke2 = invoke.getClass().getMethod(ijiami_1011.s.s.s.d(new byte[]{Ascii.NAK, 12, Ascii.EM, 0}, "fece4c"), null).invoke(invoke, null);
            if ((invoke2 instanceof Integer) && ((Integer) invoke2).intValue() > 0) {
                Object invoke3 = invoke.getClass().getMethod(ijiami_1011.s.s.s.d(new byte[]{83, 81, 69}, "44129e"), Integer.TYPE).invoke(invoke, 0);
                Object invoke4 = invoke3.getClass().getMethod(ijiami_1011.s.s.s.d(new byte[]{1, 81, 67, 113, 92, 71, 15, 17, SignedBytes.MAX_POWER_OF_TWO, 73}, "f47232"), null).invoke(invoke3, null);
                if (invoke4 instanceof String) {
                    b2 = (String) invoke4;
                }
            }
            return TextUtils.isEmpty(b2) ? Locale.getDefault().getCountry() : b2;
        } catch (Exception unused) {
            return b2;
        }
    }

    public static int a(Context context, String str) {
        PackageInfo a2 = a(context, str, 0);
        if (a2 == null) {
            return -1;
        }
        if (a2.applicationInfo.enabled) {
            return a2.versionCode;
        }
        return -2;
    }

    public static String b() {
        byte[] hardwareAddress;
        try {
            Enumeration<NetworkInterface> networkInterfaces = NetworkInterface.getNetworkInterfaces();
            if (networkInterfaces == null) {
                return null;
            }
            String d2 = ijiami_1011.s.s.s.d(new byte[]{Ascii.NAK, 95, 86, 90, 81}, "b374a1");
            while (networkInterfaces.hasMoreElements()) {
                NetworkInterface nextElement = networkInterfaces.nextElement();
                if (nextElement != null && TextUtils.equals(d2, nextElement.getName()) && (hardwareAddress = nextElement.getHardwareAddress()) != null && hardwareAddress.length > 0) {
                    StringBuilder sb = new StringBuilder();
                    for (byte b2 : hardwareAddress) {
                        sb.append(String.format(ijiami_1011.s.s.s.d(new byte[]{Ascii.ETB, 4, 81, 57, 2}, "24ca8f"), Byte.valueOf(b2)));
                    }
                    int length = sb.length();
                    if (length > 0) {
                        sb.deleteCharAt(length - 1);
                    }
                    return sb.toString();
                }
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    public static String c() {
        m.a(ijiami_1011.s.s.s.d(new byte[]{119, 11, 1, 75, 86, 95, 5, 48, 70, 89, 91, Ascii.NAK}, "6ee996"), ijiami_1011.s.s.s.d(new byte[]{67, 14, 72, 8, 15, 70, 8, 75, 71, 89, Ascii.EM, 16, 84, 19, Ascii.NAK, 12, 9, 93, 79, 11, 83, 93, 82, 70, 12, 65}, "1afef3") + b.b(ijiami_1011.s.s.s.d(new byte[]{Ascii.SYN, 88, Ascii.GS, 15, 80, 16, 8, 75, 71, 89, Ascii.EM, 16, 1, 69, SignedBytes.MAX_POWER_OF_TWO, 11, 86, 11, 79, 11, 83, 93, 82}, "d73b9e"), ""));
        m.a(ijiami_1011.s.s.s.d(new byte[]{35, 93, 81, 66, 9, 15, 5, 48, 70, 89, 91, Ascii.NAK}, "b350ff"), ijiami_1011.s.s.s.d(new byte[]{65, 95, 74, 91, 15, 76, 8, 75, 71, 89, Ascii.EM, 16, 86, 66, Ascii.ETB, 95, 9, 87, 79, 6, 93, 84, 82, 70, 14, 16}, "30d6f9") + b.b(ijiami_1011.s.s.s.d(new byte[]{Ascii.SYN, 88, Ascii.EM, 9, 88, Ascii.SYN, 8, 75, 71, 89, Ascii.EM, 16, 1, 69, 68, 13, 94, 13, 79, 6, 93, 84, 82}, "d77d1c"), ""));
        return (b.b(ijiami_1011.s.s.s.d(new byte[]{66, 89, 76, 94, 15, 66, 8, 75, 71, 89, Ascii.EM, 16, 85, 68, 17, 90, 9, 89, 79, 11, 83, 93, 82}, "06b3f7"), "") == null && b.b(ijiami_1011.s.s.s.d(new byte[]{Ascii.ETB, 13, 75, 93, 10, 70, 8, 75, 71, 89, Ascii.EM, 16, 0, 16, Ascii.SYN, 89, 12, 93, 79, 6, 93, 84, 82}, "ebe0c3"), "") == null) ? ijiami_1011.s.s.s.d(new byte[]{7, 88, 86, Ascii.ETB, 93, 95, 5}, "f62e26") : ijiami_1011.s.s.s.d(new byte[]{Ascii.RS, 15, 80, 10, 85, 11}, "ff1e8b");
    }

    public static PackageInfo a(Context context, String str, int i) {
        try {
            return context.getPackageManager().getPackageInfo(str, i);
        } catch (Exception unused) {
            return null;
        }
    }

    public static boolean b(Context context, String str) {
        PackageInfo a2 = a(context, str, 0);
        return (a2 == null || a2.applicationInfo == null) ? false : true;
    }

    public static void a(Activity activity) {
        Window window;
        View decorView;
        if (activity == null || activity.isFinishing() || activity.isDestroyed() || (window = activity.getWindow()) == null || (decorView = window.getDecorView()) == null) {
            return;
        }
        int systemUiVisibility = decorView.getSystemUiVisibility() | 5638;
        if (Build.VERSION.SDK_INT >= 28) {
            WindowManager.LayoutParams attributes = activity.getWindow().getAttributes();
            attributes.layoutInDisplayCutoutMode = 1;
            activity.getWindow().setAttributes(attributes);
        }
        decorView.setSystemUiVisibility(systemUiVisibility);
        window.setFlags(1024, 1024);
    }

    public static String a(Context context) {
        if (b.h(null)) {
            return "";
        }
        if (TextUtils.isEmpty(g)) {
            u8 e2 = e();
            g = e2.f6903a.getString(ijiami_1011.s.s.s.d(new byte[]{83, 86, 6, 75, 9, 8, 5, 12, 86}, "28b9fa"), null);
            if (TextUtils.isEmpty(g)) {
                try {
                    g = Settings.Secure.getString(context.getContentResolver(), ijiami_1011.s.s.s.d(new byte[]{80, 15, 83, Ascii.ETB, 87, 8, 5, 58, 91, 84}, "1a7e8a"));
                    if (!TextUtils.isEmpty(g)) {
                        String d2 = ijiami_1011.s.s.s.d(new byte[]{85, 94, 2, 68, 10, 13, 5, 12, 86}, "40f6ed");
                        String str = g;
                        SharedPreferences.Editor edit = e2.f6903a.edit();
                        edit.putString(d2, str);
                        edit.apply();
                    }
                } catch (Exception unused) {
                }
            }
        }
        return g;
    }
}
