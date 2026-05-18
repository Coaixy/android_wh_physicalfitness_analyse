package cn.fly.commons;

import android.os.Process;
import android.text.TextUtils;
import cn.fly.FlySDK;
import cn.fly.tools.FlyLog;
import cn.fly.tools.utils.FileLocker;
import cn.fly.tools.utils.ResHelper;
import java.io.File;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public class v {

    /* renamed from: a, reason: collision with root package name */
    public static final String f1289a;
    public static final String b;
    public static final String c;
    public static final String d;
    public static final String e;
    public static final String f;
    public static final String g;
    public static final String h;
    public static final String i;
    public static final Object j;
    public static final Object k;
    public static final Object l;
    public static final String m;
    private static final Map<String, FileLocker> n = new ConcurrentHashMap();
    private static final String o;

    static {
        String a2 = o.a("011cFdkdfdf1lg8dk3c6ehfi:l");
        o = a2;
        f1289a = a2 + ".mrlock";
        b = a2 + o.a("007%dldcOhgEdkSc3eh");
        c = a2 + o.a("0112dlej;gLdkff;dgVfedk>c2eh");
        d = a2 + o.a("008Edldcecdh(g<dk%c;eh");
        e = a2 + o.a("008]dldcfidhRgKdk,c6eh");
        f = a2 + ".cl_lock";
        g = a2 + ".gcf_lock";
        h = a2 + ".mp_lock";
        i = a2 + ".dmf_lock";
        j = new Object();
        k = new Object();
        l = new Object();
        m = a2 + ".pv_lock";
    }

    public static synchronized File a(String str) {
        File dataCacheFile;
        synchronized (v.class) {
            dataCacheFile = ResHelper.getDataCacheFile(FlySDK.getContext(), str, true);
        }
        return dataCacheFile;
    }

    private static String b(String str) {
        if (!TextUtils.isEmpty(str)) {
            String str2 = c;
            if (str.endsWith(str2)) {
                return str2;
            }
            String str3 = b;
            if (str.endsWith(str3)) {
                return str3;
            }
            String str4 = d;
            if (str.endsWith(str4)) {
                return str4;
            }
            String str5 = e;
            if (str.endsWith(str5)) {
                return str5;
            }
            String str6 = f;
            if (str.endsWith(str6)) {
                return str6;
            }
            String str7 = g;
            if (str.endsWith(str7)) {
                return str7;
            }
            String str8 = i;
            if (str.endsWith(str8)) {
                return str8;
            }
        }
        return str;
    }

    public static boolean a(File file, u uVar) {
        return a(file, true, uVar);
    }

    public static boolean a(File file, boolean z, u uVar) {
        try {
            if (!file.getParentFile().exists()) {
                file.getParentFile().mkdirs();
            }
            if (!file.exists()) {
                file.createNewFile();
            }
            String absolutePath = file.getAbsolutePath();
            synchronized (b(absolutePath)) {
                try {
                    FileLocker fileLocker = new FileLocker();
                    fileLocker.setLockFile(absolutePath);
                    if (!fileLocker.lock(z)) {
                        return false;
                    }
                    try {
                        if (!uVar.a(fileLocker)) {
                            fileLocker.release();
                        } else {
                            FlyLog.getInstance().d("lked & hold: " + Process.myPid(), new Object[0]);
                            n.put(absolutePath, fileLocker);
                        }
                    } catch (Throwable unused) {
                        fileLocker.release();
                    }
                    return true;
                } finally {
                }
            }
        } catch (Throwable th) {
            FlyLog.getInstance().w(th);
            return true;
        }
    }

    public static boolean a(String str, boolean z, long j2, long j3, u uVar) {
        FileLocker fileLocker = new FileLocker();
        try {
            fileLocker.setLockFile(str);
            if (!fileLocker.lock(z, j2, j3)) {
                return false;
            }
            try {
                if (!uVar.a(fileLocker)) {
                    fileLocker.release();
                } else {
                    FlyLog.getInstance().d("lked & hold: " + Process.myPid(), new Object[0]);
                    n.put(str, fileLocker);
                }
                return true;
            } catch (Throwable unused) {
                fileLocker.release();
                return true;
            }
        } catch (Throwable th) {
            FlyLog.getInstance().w(th);
            fileLocker.release();
            return true;
        }
    }
}
