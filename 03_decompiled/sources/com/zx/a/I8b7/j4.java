package com.zx.a.I8b7;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.text.TextUtils;
import android.util.Base64;
import com.yfanads.android.qapp.Val;
import com.zx.a.I8b7.c3;
import com.zx.module.annotation.Java2C;
import java.io.File;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Iterator;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class j4 {

    /* renamed from: a, reason: collision with root package name */
    public static PackageManager f12671a;
    public static i2 b;
    public static HashMap<String, String> c = new HashMap<>();
    public static final HashMap<String, Boolean> d;

    static {
        HashMap<String, Boolean> hashMap = new HashMap<>();
        Boolean bool = Boolean.TRUE;
        hashMap.put("00000000-0000-0000-0000-000000000000", bool);
        hashMap.put("00000000000000000000000000000000", bool);
        hashMap.put(com.igexin.push.core.b.m, bool);
        hashMap.put("0000000000000000000000000000000000000000000000000000000000000000", bool);
        hashMap.put("", bool);
        hashMap.put(null, bool);
        d = hashMap;
    }

    @TargetApi(26)
    @Java2C.Method2C
    public static native String a();

    @Java2C.Method2C
    public static native String a(Context context);

    @Java2C.Method2C
    public static native String a(String str);

    public static boolean a(Context context, String str, boolean z) {
        try {
            return d(context).checkPermission(str, context.getPackageName()) == 0;
        } catch (Throwable th) {
            try {
                c3.a.f12621a.f12620a.f12734a.a(4, null, null, th);
                return z;
            } catch (Throwable unused) {
                return z;
            }
        }
    }

    public static String b() {
        try {
            String str = Build.BRAND;
            if (!TextUtils.isEmpty(str) && !str.equals("unknown")) {
                return str;
            }
            return Build.MANUFACTURER;
        } catch (Throwable th) {
            c3.a(th);
            return "";
        }
    }

    @Java2C.Method2C
    public static native String b(Context context);

    @Java2C.Method2C
    public static native boolean b(String str);

    @Java2C.Method2C
    public static native int c(Context context);

    public static String c() {
        String[] strArr = Build.SUPPORTED_ABIS;
        String str = "";
        if (strArr != null && strArr.length > 0) {
            for (String str2 : strArr) {
                str = str + str2 + ",";
            }
        }
        return str;
    }

    public static PackageManager d(Context context) {
        if (f12671a == null) {
            f12671a = context.getPackageManager();
        }
        return f12671a;
    }

    @Java2C.Method2C
    public static native String d();

    @Java2C.Method2C
    public static native i2 e(Context context);

    @Java2C.Method2C
    public static native String e();

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:26:0x007f A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:27:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String f() {
        /*
            r0 = 0
            int r1 = android.os.Build.VERSION.SDK_INT     // Catch: java.lang.Throwable -> Ld
            r2 = 28
            if (r1 < r2) goto Lf
            java.lang.String r0 = defpackage.lf1.OooO00o()     // Catch: java.lang.Throwable -> Ld
            goto L81
        Ld:
            r1 = move-exception
            goto L27
        Lf:
            java.lang.String r1 = "android.app.ActivityThread"
            java.lang.Class r1 = java.lang.Class.forName(r1)     // Catch: java.lang.Throwable -> Ld
            java.lang.String r2 = "currentProcessName"
            java.lang.reflect.Method r1 = r1.getDeclaredMethod(r2, r0)     // Catch: java.lang.Throwable -> Ld
            r2 = 1
            r1.setAccessible(r2)     // Catch: java.lang.Throwable -> Ld
            java.lang.Object r1 = r1.invoke(r0, r0)     // Catch: java.lang.Throwable -> Ld
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Throwable -> Ld
            r0 = r1
            goto L81
        L27:
            r1.printStackTrace()
            int r1 = android.os.Process.myPid()
            java.io.BufferedReader r2 = new java.io.BufferedReader     // Catch: java.lang.Throwable -> L69
            java.io.FileReader r3 = new java.io.FileReader     // Catch: java.lang.Throwable -> L69
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L69
            r4.<init>()     // Catch: java.lang.Throwable -> L69
            java.lang.String r5 = "/proc/"
            r4.append(r5)     // Catch: java.lang.Throwable -> L69
            r4.append(r1)     // Catch: java.lang.Throwable -> L69
            java.lang.String r1 = "/cmdline"
            r4.append(r1)     // Catch: java.lang.Throwable -> L69
            java.lang.String r1 = r4.toString()     // Catch: java.lang.Throwable -> L69
            r3.<init>(r1)     // Catch: java.lang.Throwable -> L69
            r2.<init>(r3)     // Catch: java.lang.Throwable -> L69
            java.lang.String r1 = r2.readLine()     // Catch: java.lang.Throwable -> L5d
            boolean r3 = android.text.TextUtils.isEmpty(r1)     // Catch: java.lang.Throwable -> L5d
            if (r3 != 0) goto L5f
            java.lang.String r0 = r1.trim()     // Catch: java.lang.Throwable -> L5d
            goto L60
        L5d:
            r1 = move-exception
            goto L6b
        L5f:
            r0 = r1
        L60:
            r2.close()     // Catch: java.io.IOException -> L64
            goto L78
        L64:
            r1 = move-exception
            r1.printStackTrace()
            goto L78
        L69:
            r1 = move-exception
            r2 = r0
        L6b:
            r1.printStackTrace()     // Catch: java.lang.Throwable -> L82
            if (r2 == 0) goto L78
            r2.close()     // Catch: java.io.IOException -> L74
            goto L78
        L74:
            r1 = move-exception
            r1.printStackTrace()
        L78:
            boolean r1 = android.text.TextUtils.isEmpty(r0)
            if (r1 != 0) goto L7f
            goto L81
        L7f:
            java.lang.String r0 = "unknown.process"
        L81:
            return r0
        L82:
            r0 = move-exception
            if (r2 == 0) goto L8d
            r2.close()     // Catch: java.io.IOException -> L89
            goto L8d
        L89:
            r1 = move-exception
            r1.printStackTrace()
        L8d:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.zx.a.I8b7.j4.f():java.lang.String");
    }

    @Java2C.Method2C
    private static native boolean f(Context context);

    @Java2C.Method2C
    public static native String g();

    public static boolean g(Context context) {
        try {
            if (context == null) {
                context = null;
                try {
                    Method declaredMethod = Class.forName(Val.AT).getDeclaredMethod("currentApplication", null);
                    declaredMethod.setAccessible(true);
                    context = (Context) declaredMethod.invoke(null, null);
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }
            if (context != null) {
                String str = context.getApplicationInfo().processName;
                String f = f();
                if (str != null) {
                    return str.equals(f);
                }
                return false;
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
        return false;
    }

    @Java2C.Method2C
    public static native String h();

    @Java2C.Method2C
    public static native String i();

    public static boolean j() throws Throwable {
        try {
            return new JSONObject(x3.m).has("zxc4");
        } catch (Throwable unused) {
            return false;
        }
    }

    public static boolean k() {
        try {
            return (x3.f12732a.getApplicationInfo().flags & 2) != 0;
        } catch (Throwable th) {
            c3.a("j4", th);
            return true;
        }
    }

    @Java2C.Method2C
    public static native int l();

    @SuppressLint({"MissingPermission"})
    public static boolean a(Context context, boolean z) {
        try {
            NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
            if (activeNetworkInfo != null) {
                if (activeNetworkInfo.isAvailable()) {
                    return true;
                }
            }
            return false;
        } catch (Throwable unused) {
            return z;
        }
    }

    public static PackageInfo c(String str) {
        try {
            return t3.a(str, 0);
        } catch (Throwable unused) {
            return null;
        }
    }

    public static JSONObject a(JSONObject jSONObject) {
        long j;
        JSONObject jSONObject2 = new JSONObject();
        try {
            String absolutePath = x3.f12732a.getExternalFilesDir(null).getParentFile().getParentFile().getAbsolutePath();
            Iterator<String> keys = jSONObject.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                JSONArray jSONArray = new JSONArray();
                JSONArray jSONArray2 = jSONObject.getJSONArray(next);
                for (int i = 0; i < jSONArray2.length(); i++) {
                    try {
                        j = new File(absolutePath + "/" + next + "/" + jSONArray2.getString(i)).lastModified() / 1000;
                    } catch (Throwable unused) {
                        j = 0;
                    }
                    jSONArray.put(j);
                }
                jSONObject2.put(next, jSONArray);
            }
        } catch (Throwable unused2) {
        }
        return jSONObject2;
    }

    public static String a(HashMap<String, String> hashMap, String str) {
        return hashMap.containsKey(str) ? hashMap.get(str) : "";
    }

    public static Cipher a(int i) throws Exception {
        Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
        cipher.init(i, new SecretKeySpec(Base64.decode("5B2l1AZMmqOanvxq+udGBw==", 2), "AES"), new IvParameterSpec(Base64.decode("PwxJxtddgqbC+tq14Vrmxx==", 2)));
        return cipher;
    }
}
