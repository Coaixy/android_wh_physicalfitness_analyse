package com.xiaomi.push;

import android.annotation.TargetApi;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.os.Build;
import android.os.Environment;
import android.os.Handler;
import android.os.PowerManager;
import android.os.StatFs;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import com.huawei.hms.framework.common.BundleUtil;
import com.kwad.sdk.collector.AppStatusRules;
import com.umeng.socialize.net.utils.SocializeProtocolConstants;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.HashSet;
import java.util.Set;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class i {

    /* renamed from: a, reason: collision with root package name */
    private static String f12277a = null;

    /* renamed from: a, reason: collision with other field name */
    private static final Set<String> f872a;

    /* renamed from: a, reason: collision with other field name */
    private static final String[] f873a = {"--", "a-", "u-", "v-", "o-", "g-", "d-"};
    private static String b = null;
    private static String c = "";
    private static String d = null;
    private static String e = null;
    private static final String f = "\u0002";

    static {
        HashSet hashSet = new HashSet();
        f872a = hashSet;
        hashSet.add("com.xiaomi.xmsf");
        hashSet.add("com.xiaomi.finddevice");
        hashSet.add("com.miui.securitycenter");
    }

    private static double a(double d2) {
        int i = 1;
        while (true) {
            double d3 = i;
            if (d3 >= d2) {
                return d3;
            }
            i <<= 1;
        }
    }

    public static int b() {
        BufferedReader bufferedReader;
        Throwable th;
        String[] split;
        int i = 0;
        if (new File("/proc/meminfo").exists()) {
            BufferedReader bufferedReader2 = null;
            try {
                try {
                    bufferedReader = new BufferedReader(new FileReader("/proc/meminfo"), 8192);
                } catch (IOException unused) {
                }
                try {
                    String readLine = bufferedReader.readLine();
                    if (!TextUtils.isEmpty(readLine) && (split = readLine.split("\\s+")) != null && split.length >= 2 && TextUtils.isDigitsOnly(split[1])) {
                        i = Integer.parseInt(split[1]);
                    }
                    bufferedReader.close();
                } catch (Exception unused2) {
                    bufferedReader2 = bufferedReader;
                    if (bufferedReader2 != null) {
                        bufferedReader2.close();
                    }
                    return i;
                } catch (Throwable th2) {
                    th = th2;
                    if (bufferedReader != null) {
                        try {
                            bufferedReader.close();
                        } catch (IOException unused3) {
                        }
                    }
                    throw th;
                }
            } catch (Exception unused4) {
            } catch (Throwable th3) {
                bufferedReader = null;
                th = th3;
            }
        }
        return i;
    }

    public static String c() {
        return b() + "KB";
    }

    public static String d() {
        return (a(Environment.getDataDirectory()) / 1024) + "KB";
    }

    @Deprecated
    public static String e(Context context) {
        return "";
    }

    public static String f(Context context) {
        return ((TelephonyManager) context.getSystemService("phone")).getSimOperatorName();
    }

    private static String g(Context context) {
        String string = context.getSharedPreferences("device_info", 0).getString("default_id", null);
        if (!TextUtils.isEmpty(string)) {
            return string;
        }
        String h = h(context);
        a(context, h);
        return h;
    }

    private static String h(Context context) {
        return az.a(Build.BRAND + BundleUtil.UNDERLINE_TAG + k.a() + BundleUtil.UNDERLINE_TAG + Build.VERSION.SDK_INT + BundleUtil.UNDERLINE_TAG + Build.VERSION.RELEASE + BundleUtil.UNDERLINE_TAG + j.e() + BundleUtil.UNDERLINE_TAG + a() + BundleUtil.UNDERLINE_TAG + context.getPackageName() + BundleUtil.UNDERLINE_TAG + System.currentTimeMillis() + BundleUtil.UNDERLINE_TAG + bc.a(16));
    }

    private static float a(int i) {
        float f2 = (((((i + AppStatusRules.UploadConfig.DEFAULT_FILE_MAX_SIZE) / 524288) + 1) * 524288) / 1024.0f) / 1024.0f;
        double d2 = f2;
        return d2 > 0.5d ? (float) Math.ceil(d2) : f2;
    }

    /* renamed from: b, reason: collision with other method in class */
    public static String m701b() {
        return a(((a(Environment.getDataDirectory()) / 1024.0d) / 1024.0d) / 1024.0d) + "GB";
    }

    @Deprecated
    public static String c(Context context) {
        return null;
    }

    @Deprecated
    public static String d(Context context) {
        return null;
    }

    @TargetApi(17)
    public static int a() {
        Object a2 = ax.a("android.os.UserHandle", "myUserId", new Object[0]);
        if (a2 == null) {
            return -1;
        }
        return ((Integer) Integer.class.cast(a2)).intValue();
    }

    @Deprecated
    public static String b(Context context) {
        return null;
    }

    private static long a(File file) {
        StatFs statFs = new StatFs(file.getPath());
        return statFs.getBlockSizeLong() * statFs.getBlockCountLong();
    }

    /* renamed from: b, reason: collision with other method in class */
    public static boolean m702b(Context context) {
        PowerManager powerManager = (PowerManager) context.getSystemService("power");
        return powerManager == null || powerManager.isScreenOn();
    }

    /* renamed from: a, reason: collision with other method in class */
    public static String m696a() {
        return a(b()) + "GB";
    }

    /* renamed from: a, reason: collision with other method in class */
    private static String m697a(int i) {
        if (i > 0) {
            String[] strArr = f873a;
            if (i < strArr.length) {
                return strArr[i];
            }
        }
        return f873a[0];
    }

    public static String a(Context context) {
        if (!j.m708a(context)) {
            return null;
        }
        String str = b;
        if (str != null) {
            return str;
        }
        try {
            b = Settings.Secure.getString(context.getContentResolver(), SocializeProtocolConstants.PROTOCOL_KEY_ANDROID_ID);
        } catch (Throwable th) {
            com.xiaomi.channel.commonutils.logger.b.m131a("failure to get androidId: ".concat(String.valueOf(th)));
        }
        return b;
    }

    public static synchronized String a(Context context, boolean z) {
        String str;
        int i;
        synchronized (i.class) {
            try {
                if (d == null) {
                    String mo219a = ao.a(context).mo219a();
                    if (TextUtils.isEmpty(mo219a) || mo219a.startsWith("00000000-0000-0000-0000-000000000000")) {
                        mo219a = a(context);
                        if (TextUtils.isEmpty(mo219a)) {
                            mo219a = g(context);
                            i = 6;
                        } else {
                            i = 5;
                        }
                    } else {
                        i = 4;
                    }
                    com.xiaomi.channel.commonutils.logger.b.b("devid rule select:".concat(String.valueOf(i)));
                    d = m697a(i) + bc.b(mo219a);
                }
                str = d;
            } catch (Throwable th) {
                throw th;
            }
        }
        return str;
    }

    private static void a(Context context, String str) {
        SharedPreferences sharedPreferences = context.getSharedPreferences("device_info", 0);
        if (TextUtils.isEmpty(sharedPreferences.getString("default_id", null))) {
            sharedPreferences.edit().putString("default_id", str).apply();
        } else {
            com.xiaomi.channel.commonutils.logger.b.m131a("default_id exist,do not change it.");
        }
    }

    /* renamed from: a, reason: collision with other method in class */
    public static boolean m698a() {
        return a() <= 0;
    }

    /* renamed from: a, reason: collision with other method in class */
    public static boolean m699a(Context context) {
        Intent a2 = m.a(context, (BroadcastReceiver) null, new IntentFilter("android.intent.action.BATTERY_CHANGED"), (String) null, (Handler) null);
        if (a2 == null) {
            return false;
        }
        int intExtra = a2.getIntExtra("status", -1);
        return intExtra == 2 || intExtra == 5;
    }

    /* renamed from: a, reason: collision with other method in class */
    public static boolean m700a(Context context, String str) {
        ApplicationInfo applicationInfo;
        PackageInfo packageInfo = (PackageInfo) ax.a((Object) context.getPackageManager(), "getPackageInfoAsUser", str, 0, 999);
        return packageInfo == null || (applicationInfo = packageInfo.applicationInfo) == null || (applicationInfo.flags & 8388608) != 8388608;
    }
}
