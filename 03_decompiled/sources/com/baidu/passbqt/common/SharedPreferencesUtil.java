package com.baidu.passbqt.common;

import android.content.Context;
import android.content.SharedPreferences;
import com.baidu.passbqt.NoProguard;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class SharedPreferencesUtil implements NoProguard {

    /* renamed from: a, reason: collision with root package name */
    private static SharedPreferencesUtil f3720a = null;
    private static SharedPreferences b = null;
    private static final String c = "sapi_system";
    private static String d;
    private static Context e;

    private SharedPreferencesUtil(Context context, String str) {
        b = context.getSharedPreferences(str, 0);
        e = context.getApplicationContext();
    }

    public static synchronized void a(Context context) {
        synchronized (SharedPreferencesUtil.class) {
            if (f3720a == null) {
                f3720a = new SharedPreferencesUtil(context, c);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <T> T b(String str, T t) {
        char c2;
        String simpleName = t.getClass().getSimpleName();
        try {
            switch (simpleName.hashCode()) {
                case -672261858:
                    if (simpleName.equals("Integer")) {
                        c2 = 3;
                        break;
                    }
                    c2 = 65535;
                    break;
                case 2374300:
                    if (simpleName.equals("Long")) {
                        c2 = 1;
                        break;
                    }
                    c2 = 65535;
                    break;
                case 67973692:
                    if (simpleName.equals("Float")) {
                        c2 = 2;
                        break;
                    }
                    c2 = 65535;
                    break;
                case 1729365000:
                    if (simpleName.equals("Boolean")) {
                        c2 = 0;
                        break;
                    }
                    c2 = 65535;
                    break;
                default:
                    c2 = 65535;
                    break;
            }
            return c2 != 0 ? c2 != 1 ? c2 != 2 ? c2 != 3 ? (T) b.getString(str, (String) t) : (T) Integer.valueOf(b.getInt(str, ((Integer) t).intValue())) : (T) Float.valueOf(b.getFloat(str, ((Float) t).floatValue())) : (T) Long.valueOf(b.getLong(str, ((Long) t).longValue())) : (T) Boolean.valueOf(b.getBoolean(str, ((Boolean) t).booleanValue()));
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }

    public static boolean a(String str, Object obj) {
        char c2;
        SharedPreferences.Editor edit = b.edit();
        String simpleName = obj.getClass().getSimpleName();
        boolean z = false;
        try {
            switch (simpleName.hashCode()) {
                case -672261858:
                    if (simpleName.equals("Integer")) {
                        c2 = 3;
                        break;
                    }
                    c2 = 65535;
                    break;
                case 2374300:
                    if (simpleName.equals("Long")) {
                        c2 = 1;
                        break;
                    }
                    c2 = 65535;
                    break;
                case 67973692:
                    if (simpleName.equals("Float")) {
                        c2 = 2;
                        break;
                    }
                    c2 = 65535;
                    break;
                case 1729365000:
                    if (simpleName.equals("Boolean")) {
                        c2 = 0;
                        break;
                    }
                    c2 = 65535;
                    break;
                default:
                    c2 = 65535;
                    break;
            }
            if (c2 == 0) {
                edit.putBoolean(str, ((Boolean) obj).booleanValue());
            } else if (c2 == 1) {
                edit.putLong(str, ((Long) obj).longValue());
            } else if (c2 == 2) {
                edit.putFloat(str, ((Float) obj).floatValue());
            } else if (c2 != 3) {
                edit.putString(str, (String) obj);
            } else {
                edit.putInt(str, ((Integer) obj).intValue());
            }
            z = true;
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        edit.apply();
        return z;
    }
}
