package cn.fly.tools;

import android.content.pm.ApplicationInfo;
import android.content.pm.Signature;
import android.text.TextUtils;
import cn.fly.FlySDK;
import cn.fly.commons.m;
import cn.fly.tools.utils.DH;
import cn.fly.tools.utils.ReflectHelper;
import com.kuaishou.weapon.p0.t;
import com.yfanads.android.model.YFAdError;
import java.io.File;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public class c {
    public static int a(ApplicationInfo applicationInfo, String str) {
        if (applicationInfo == null || !a(YFAdError.ERROR_NET_ERROR, str)) {
            return -1;
        }
        return applicationInfo.uid;
    }

    public static String b(ApplicationInfo applicationInfo, String str) {
        if (applicationInfo == null || !a(YFAdError.ERROR_NET_TIMEOUT, str)) {
            return null;
        }
        return applicationInfo.name;
    }

    public static int c(ApplicationInfo applicationInfo, String str) {
        if (applicationInfo == null || !a(YFAdError.ERROR_TOTAL_TIMEOUT, str)) {
            return -1;
        }
        return applicationInfo.labelRes;
    }

    public static CharSequence d(ApplicationInfo applicationInfo, String str) {
        if (applicationInfo == null || !a(YFAdError.ERROR_EMPTY, str)) {
            return null;
        }
        return applicationInfo.nonLocalizedLabel;
    }

    public static boolean e(ApplicationInfo applicationInfo, String str) {
        return applicationInfo != null && a(YFAdError.ERROR_OVER_HOUR, str) && applicationInfo.enabled;
    }

    public static String f(ApplicationInfo applicationInfo, String str) {
        if (applicationInfo == null || !a(YFAdError.ERROR_OVER_DAY, str)) {
            return null;
        }
        return applicationInfo.processName;
    }

    public static CharSequence g(ApplicationInfo applicationInfo, String str) {
        if (applicationInfo == null || !a("1101", str)) {
            return null;
        }
        return a(applicationInfo);
    }

    private static CharSequence a(ApplicationInfo applicationInfo) {
        CharSequence charSequence = null;
        try {
            synchronized ("1101") {
                try {
                    File file = new File(FlySDK.getContext().getFilesDir(), ".llnps");
                    if (!file.exists()) {
                        file.createNewFile();
                        charSequence = applicationInfo.loadLabel(FlySDK.getContext().getPackageManager());
                        file.delete();
                    }
                } finally {
                }
            }
        } catch (Throwable unused) {
        }
        return charSequence;
    }

    public static Signature[] b(Object obj, String str) {
        if (obj == null || !a("2002", str)) {
            return null;
        }
        return (Signature[]) ReflectHelper.getInstanceField(obj, m.a("010=hkfkglWgfkGfifl:h^hk"), null);
    }

    public static String c(Object obj, String str) {
        return (obj == null || !a("2004", str)) ? "1.0" : (String) ReflectHelper.getInstanceField(obj, m.a("0114ff*h=flhkfkfmQg giBf@fh,h"), "1.0");
    }

    public static long d(Object obj, String str) {
        if (obj == null || !a("2005", str)) {
            return 0L;
        }
        return ((Long) ReflectHelper.getInstanceField(obj, m.a("016BghfkflhkSk<ggMgShk0kfiiXhefkfhXh"), 0L)).longValue();
    }

    public static long e(Object obj, String str) {
        if (obj == null || !a("2006", str)) {
            return 0L;
        }
        return ((Long) ReflectHelper.getInstanceField(obj, m.a("014if8hk)k?gm l(fe8fkh:hefkfh:h"), 0L)).longValue();
    }

    public static int f(Object obj, String str) {
        if (obj == null || !a("2007", str)) {
            return 0;
        }
        return ((Integer) ReflectHelper.getInstanceField(obj, m.a("011:ffAh^flhkfkfm;gZgffmfeUh"), 0)).intValue();
    }

    public static long g(Object obj, String str) {
        if (obj == null || !a("2101", str)) {
            return 0L;
        }
        return ((Long) ReflectHelper.invokeInstanceMethodNoThrow(obj, m.a("018$gl>hkIhgfm5g4glim<h5flhkfkfm^g4gffmfe5h"), 0L, new Object[0])).longValue();
    }

    public static ApplicationInfo a(Object obj, String str) {
        if (obj == null || !a("2001", str)) {
            return null;
        }
        return (ApplicationInfo) ReflectHelper.getInstanceField(obj, m.a("015flli+fkVefkFfkfmCgEggWgIghfm"), null);
    }

    public static boolean a(String str, String str2) {
        String str3 = (String) cn.fly.commons.c.a(t.p, (Object) null);
        if (str3 == null) {
            return true;
        }
        String[] split = str3.split(";");
        if (TextUtils.equals(str2, DH.SyncMtd.getPackageName())) {
            if (split.length > 1) {
                return !split[1].contains(str);
            }
            return true;
        }
        if (split.length > 0) {
            return !split[0].contains(str);
        }
        return true;
    }
}
