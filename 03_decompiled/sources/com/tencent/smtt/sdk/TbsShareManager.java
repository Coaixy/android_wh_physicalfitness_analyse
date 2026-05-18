package com.tencent.smtt.sdk;

import android.content.Context;
import android.os.Build;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import com.huawei.hms.framework.common.BundleUtil;
import com.huawei.openalliance.ad.views.PPSLabelView;
import com.tencent.connect.common.Constants;
import com.tencent.smtt.utils.FileUtil;
import com.tencent.smtt.utils.TbsLog;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileFilter;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Properties;
import okhttp3.internal.connection.RealConnection;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class TbsShareManager {

    /* renamed from: a, reason: collision with root package name */
    private static Context f10155a = null;
    private static boolean b = false;
    private static String c = null;
    private static String d = "";
    private static String e = null;
    private static int f = 0;
    private static String g = null;
    private static boolean h = false;
    private static boolean i = false;
    private static boolean j = false;
    private static String k = null;
    private static boolean l = false;
    private static boolean m = false;
    public static boolean mHasQueryed = false;

    private static int a(Context context, String str, int i2) {
        File file;
        try {
            file = new File(new File(FileUtil.a(getPackageContext(context, str, false), i2)), TbsDownloader.getBackupFileName(false));
        } catch (Throwable unused) {
            TbsLog.i("TbsShareManager", "getSDCoreVersion exception,pkg=" + str + ", SDCardStatus: " + com.tencent.smtt.utils.b.l(context));
        }
        if (file.exists() && file.canRead()) {
            return com.tencent.smtt.utils.a.b(file);
        }
        TbsLog.i("TbsShareManager", "getSDCoreVersion,file not exist" + file);
        return 0;
    }

    public static void b(Context context) {
        try {
            a(context, new TbsLinuxToolsJni(context), p.a().q(context));
        } catch (Throwable th) {
            TbsLog.i(th);
        }
    }

    public static String c(Context context) {
        j(context);
        return e;
    }

    public static int d(Context context) {
        return a(context, true);
    }

    public static Context e(Context context) {
        j(context);
        String str = g;
        Context context2 = null;
        if (str != null) {
            Context packageContext = getPackageContext(context, str, true);
            if (p.a().g(packageContext)) {
                context2 = packageContext;
            }
        }
        return c != null ? f10155a : context2;
    }

    public static synchronized String f(Context context) {
        BufferedInputStream bufferedInputStream;
        synchronized (TbsShareManager.class) {
            try {
                File tbsShareFile = getTbsShareFile(context, "core_info");
                if (tbsShareFile == null) {
                    return null;
                }
                bufferedInputStream = new BufferedInputStream(new FileInputStream(tbsShareFile));
                try {
                    Properties properties = new Properties();
                    properties.load(bufferedInputStream);
                    String property = properties.getProperty("core_packagename", "");
                    if ("".equals(property)) {
                        try {
                            bufferedInputStream.close();
                        } catch (Exception unused) {
                        }
                        return null;
                    }
                    try {
                        bufferedInputStream.close();
                    } catch (Exception unused2) {
                    }
                    return property;
                } catch (Throwable th) {
                    th = th;
                    try {
                        th.printStackTrace();
                        if (bufferedInputStream != null) {
                            try {
                                bufferedInputStream.close();
                            } catch (Exception unused3) {
                            }
                        }
                        return null;
                    } catch (Throwable th2) {
                        if (bufferedInputStream != null) {
                            try {
                                bufferedInputStream.close();
                            } catch (Exception unused4) {
                            }
                        }
                        throw th2;
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                bufferedInputStream = null;
            }
        }
    }

    public static int findCoreForThirdPartyApp(Context context) {
        String str;
        m(context);
        TbsLog.i("TbsShareManager", "findCoreForThirdPartyApp", "core_info mAvailableCoreVersion is " + f + " mAvailableCorePath is " + e + " mSrcPackageName is " + g);
        String str2 = g;
        if (str2 == null || !str2.equals("AppDefined")) {
            if (!k(context)) {
                f = 0;
                e = null;
                g = null;
                str = "checkCoreInfo is false and checkCoreInOthers is false ";
                TbsLog.w("TbsShareManager", "findCoreForThirdPartyApp", str);
            }
        } else if (f != p.a().a(c)) {
            f = 0;
            e = null;
            g = null;
            str = "check AppDefined core is error src is " + f + " dest is " + p.a().a(c);
            TbsLog.w("TbsShareManager", "findCoreForThirdPartyApp", str);
        }
        int i2 = f;
        if (i2 > 0 && (h || !QbSdk.isCoreVerEnabled(context, i2))) {
            f = 0;
            e = null;
            g = null;
            TbsLog.i("TbsShareManager", "findCoreForThirdPartyApp", "mCoreDisabled");
        }
        return f;
    }

    public static boolean forceLoadX5FromTBSDemo(Context context) {
        int sharedTbsCoreVersion;
        if (context == null || p.a().a(context, (File[]) null) || (sharedTbsCoreVersion = getSharedTbsCoreVersion(context, TbsConfig.APP_DEMO)) <= 0) {
            return false;
        }
        writeProperties(context, Integer.toString(sharedTbsCoreVersion), TbsConfig.APP_DEMO, p.a().r(getPackageContext(context, TbsConfig.APP_DEMO, true)).getAbsolutePath(), "1");
        return true;
    }

    public static void forceToLoadX5ForThirdApp(Context context, boolean z) {
        File s;
        int a2;
        try {
            if (QbSdk.isNeedInitX5FirstTime() && isThirdPartyApp(context) && !QbSdk.getOnlyDownload() && (s = p.a().s(context)) != null) {
                if (z && new File(s, "core_info").exists()) {
                    return;
                }
                if (c != null && (a2 = p.a().a(c)) > 0) {
                    e = c;
                    g = "AppDefined";
                    f = a2;
                    TbsLog.i("TbsShareManager", "forceToLoadX5ForThirdApp #1 -- mAvailableCoreVersion: " + f + PPSLabelView.Code + Log.getStackTraceString(new Throwable("#")));
                    writeProperties(context, Integer.toString(f), g, e, Integer.toString(1));
                    return;
                }
                TbsLog.i("TbsShareManager", "forceToLoadX5ForThirdApp #1");
                int h2 = h(context);
                int j2 = p.a().j(context);
                TbsLog.i("TbsShareManager", "forceToLoadX5ForThirdApp coreVersionFromConfig is " + h2);
                TbsLog.i("TbsShareManager", "forceToLoadX5ForThirdApp coreVersionFromCoreShare is " + j2);
                String[] coreProviderAppList = getCoreProviderAppList();
                for (String str : coreProviderAppList) {
                    int coreShareDecoupleCoreVersion = getCoreShareDecoupleCoreVersion(context, str);
                    if (coreShareDecoupleCoreVersion >= h2 && coreShareDecoupleCoreVersion >= j2 && coreShareDecoupleCoreVersion > 0) {
                        e = p.a().c(context, getPackageContext(context, str, true)).getAbsolutePath();
                        g = str;
                        f = coreShareDecoupleCoreVersion;
                        TbsLog.i("TbsShareManager", "forceToLoadX5ForThirdApp #2 -- mAvailableCoreVersion: " + f + PPSLabelView.Code + Log.getStackTraceString(new Throwable("#")));
                        if (QbSdk.canLoadX5FirstTimeThirdApp(context)) {
                            int e2 = com.tencent.smtt.utils.b.e(context);
                            TbsLog.i("TbsShareManager", "forceToLoadX5ForThirdApp #2");
                            writeProperties(context, Integer.toString(f), g, e, Integer.toString(e2));
                            return;
                        } else {
                            f = 0;
                            e = null;
                            g = null;
                        }
                    }
                }
                for (String str2 : coreProviderAppList) {
                    int sharedTbsCoreVersion = getSharedTbsCoreVersion(context, str2);
                    if (sharedTbsCoreVersion >= h2 && sharedTbsCoreVersion >= j2 && sharedTbsCoreVersion > 0) {
                        e = p.a().b(context, getPackageContext(context, str2, true)).getAbsolutePath();
                        g = str2;
                        f = sharedTbsCoreVersion;
                        TbsLog.i("TbsShareManager", "forceToLoadX5ForThirdApp #3 -- mAvailableCoreVersion: " + f + PPSLabelView.Code + Log.getStackTraceString(new Throwable("#")));
                        if (QbSdk.canLoadX5FirstTimeThirdApp(context)) {
                            writeProperties(context, Integer.toString(f), g, e, Integer.toString(com.tencent.smtt.utils.b.e(context)));
                            return;
                        } else {
                            f = 0;
                            e = null;
                            g = null;
                        }
                    }
                }
                if (TbsPVConfig.getInstance(f10155a).isDisableHostBackupCore()) {
                    return;
                }
                if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
                    TbsLog.i("TbsShareManager", "in mainthread so do not find host backup core to install ");
                    return;
                }
                for (String str3 : coreProviderAppList) {
                    int backupCoreVersion = getBackupCoreVersion(context, str3);
                    if (backupCoreVersion >= h2 && backupCoreVersion >= j2 && backupCoreVersion > 0) {
                        TbsLog.i("TbsShareManager", "find host backup core to unzip forceload coreVersion is " + backupCoreVersion + " packageName is " + str3);
                        p.a().a(context, getBackupCoreFile(context, str3), backupCoreVersion);
                        TbsLog.i("TbsShareManager", "find host backup core to unzip forceload after unzip ");
                        return;
                    }
                    int backupDecoupleCoreVersion = getBackupDecoupleCoreVersion(context, str3);
                    if (backupDecoupleCoreVersion >= h2 && backupDecoupleCoreVersion >= j2 && backupDecoupleCoreVersion > 0) {
                        TbsLog.i("TbsShareManager", "find host backup core to unzip forceload decouple coreVersion is " + backupDecoupleCoreVersion + " packageName is " + str3);
                        p.a().a(context, getBackupCoreFile(context, str3), backupDecoupleCoreVersion);
                        TbsLog.i("TbsShareManager", "find host backup decouple core to unzip forceload after unzip ");
                        return;
                    }
                    int stableCoreVersion = getStableCoreVersion(context, str3);
                    if (stableCoreVersion >= h2 && stableCoreVersion >= j2 && stableCoreVersion > 0) {
                        TbsLog.i("TbsShareManager", "find host stable core to unzip forceload coreVersion is " + stableCoreVersion + " packageName is " + str3);
                        p.a().a(context, getStableCoreFile(context, str3), stableCoreVersion);
                        TbsLog.i("TbsShareManager", "find host stable core to unzip forceload after unzip ");
                        return;
                    }
                }
            }
        } catch (Exception unused) {
        }
    }

    public static String g(Context context) {
        try {
            m(context);
            String str = e;
            if (str != null && !TextUtils.isEmpty(str)) {
                return e + File.separator + "res.apk";
            }
            return null;
        } catch (Throwable th) {
            Log.e("", "getTbsResourcesPath exception: " + Log.getStackTraceString(th));
            return null;
        }
    }

    public static File getBackupCoreFile(Context context, String str) {
        return getSDCoreFile(context, str, 3);
    }

    public static int getBackupCoreVersion(Context context, String str) {
        return a(context, str, 3);
    }

    public static File getBackupDecoupleCoreFile(Context context, String str) {
        try {
            File file = new File(new File(FileUtil.a(getPackageContext(context, str, false), 4)), TbsDownloader.getBackupFileName(true));
            if (file.exists()) {
                return file;
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    public static int getBackupDecoupleCoreVersion(Context context, String str) {
        try {
            File file = new File(new File(FileUtil.a(getPackageContext(context, str, false), 4)), TbsDownloader.getBackupFileName(true));
            if (file.exists() && file.canRead()) {
                return com.tencent.smtt.utils.a.b(file);
            }
        } catch (Throwable unused) {
            TbsLog.i("TbsShareManager", "getBackupDecoupleCoreVersion exception,pkg=" + str + ",package not found.");
        }
        return 0;
    }

    public static boolean getCoreDisabled() {
        return h;
    }

    public static boolean getCoreFormOwn() {
        return l;
    }

    public static String[] getCoreProviderAppList() {
        return new String[]{TbsConfig.APP_DEMO, "com.tencent.mm", "com.tencent.mobileqq", "com.qzone", Constants.PACKAGE_QQ_SPEED};
    }

    public static int getCoreShareDecoupleCoreVersion(Context context, String str) {
        Context packageContext = getPackageContext(context, str, true);
        if (packageContext != null) {
            return p.a().i(packageContext);
        }
        return 0;
    }

    public static String getHostCorePathAppDefined() {
        return c;
    }

    public static long getHostCoreVersions(Context context) {
        long sharedTbsCoreVersion;
        long sharedTbsCoreVersion2;
        long j2;
        long j3 = 0;
        for (String str : getCoreProviderAppList()) {
            if (str.equalsIgnoreCase("com.tencent.mm")) {
                sharedTbsCoreVersion2 = getSharedTbsCoreVersion(context, str);
                j2 = RealConnection.IDLE_CONNECTION_HEALTHY_NS;
            } else if (str.equalsIgnoreCase("com.tencent.mobileqq")) {
                sharedTbsCoreVersion2 = getSharedTbsCoreVersion(context, str);
                j2 = 100000;
            } else if (str.equalsIgnoreCase("com.qzone")) {
                sharedTbsCoreVersion = getSharedTbsCoreVersion(context, str);
                j3 += sharedTbsCoreVersion;
            }
            sharedTbsCoreVersion = sharedTbsCoreVersion2 * j2;
            j3 += sharedTbsCoreVersion;
        }
        return j3;
    }

    public static Context getPackageContext(Context context, String str, boolean z) {
        if (z) {
            try {
                if (!context.getPackageName().equals(str) && (TbsPVConfig.getInstance(context).isEnableNoCoreGray() || Build.VERSION.SDK_INT >= 29)) {
                    return null;
                }
            } catch (Throwable unused) {
                return null;
            }
        }
        return (context == null || !context.getPackageName().equals(str)) ? context.createPackageContext(str, 2) : context;
    }

    public static File getSDCoreFile(Context context, String str, int i2) {
        try {
            File file = new File(new File(FileUtil.a(getPackageContext(context, str, false), i2)), TbsDownloader.getBackupFileName(false));
            if (!file.exists()) {
                return null;
            }
            if (file.canRead()) {
                return file;
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    public static int getSharedTbsCoreVersion(Context context, String str) {
        Context packageContext = getPackageContext(context, str, true);
        if (packageContext != null) {
            return p.a().j(packageContext);
        }
        return 0;
    }

    public static File getStableCoreFile(Context context, String str) {
        return getSDCoreFile(context, str, 4);
    }

    public static int getStableCoreVersion(Context context, String str) {
        return a(context, str, 4);
    }

    public static String getStableCoreZeroReason() {
        return d;
    }

    public static File getTbsShareFile(Context context, String str) {
        File s = p.a().s(context);
        if (s == null) {
            return null;
        }
        File file = new File(s, str);
        if (file.exists()) {
            return file;
        }
        try {
            file.createNewFile();
            return file;
        } catch (IOException e2) {
            e2.printStackTrace();
            return null;
        }
    }

    public static int getTbsStableCoreVersion(Context context, int i2) {
        try {
        } catch (Throwable th) {
            TbsLog.i(TbsDownloader.LOGTAG, "getTbsStableCoreVersion stack is " + Log.getStackTraceString(th));
            d = Log.getStackTraceString(th);
        }
        if (!context.getApplicationInfo().packageName.contains("com.tencent.mm")) {
            return 0;
        }
        Context packageContext = getPackageContext(context, "com.tencent.mm", false);
        File file = new File(packageContext == null ? new File(FileUtil.a(context, "com.tencent.mm", 4, true)) : new File(FileUtil.a(packageContext, 4)), TbsDownloader.getBackupFileName(false, i2));
        TbsLog.i(TbsDownloader.LOGTAG, "getTbsStableCoreVersion, coreStable is " + file.getAbsolutePath());
        d = "none";
        if (file.exists() && file.canRead()) {
            int b2 = com.tencent.smtt.utils.a.b(file);
            return b2 <= 0 ? com.tencent.smtt.utils.a.a(context, file, i2) : b2;
        }
        TbsLog.i(TbsDownloader.LOGTAG, "getTbsStableCoreVersion,core stable not exist" + file);
        d = file.getAbsolutePath() + " exist is " + file.exists() + " canRead is " + file.canRead();
        return 0;
    }

    public static synchronized int h(Context context) {
        synchronized (TbsShareManager.class) {
            TbsLog.i("TbsShareManager", "readCoreVersionFromConfig #1");
            BufferedInputStream bufferedInputStream = null;
            try {
                File tbsShareFile = getTbsShareFile(context, "core_info");
                if (tbsShareFile == null) {
                    TbsLog.i("TbsShareManager", "readCoreVersionFromConfig #2");
                    return 0;
                }
                BufferedInputStream bufferedInputStream2 = new BufferedInputStream(new FileInputStream(tbsShareFile));
                try {
                    Properties properties = new Properties();
                    properties.load(bufferedInputStream2);
                    String property = properties.getProperty("core_version", "");
                    if ("".equals(property)) {
                        TbsLog.i("TbsShareManager", "readCoreVersionFromConfig #4");
                        try {
                            bufferedInputStream2.close();
                        } catch (Exception e2) {
                            e2.printStackTrace();
                        }
                        return 0;
                    }
                    TbsLog.i("TbsShareManager", "readCoreVersionFromConfig #3");
                    int max = Math.max(Integer.parseInt(property), 0);
                    try {
                        bufferedInputStream2.close();
                    } catch (Exception e3) {
                        e3.printStackTrace();
                    }
                    return max;
                } catch (Throwable th) {
                    bufferedInputStream = bufferedInputStream2;
                    th = th;
                    try {
                        th.printStackTrace();
                        if (bufferedInputStream != null) {
                            try {
                                bufferedInputStream.close();
                            } catch (Exception e4) {
                                e4.printStackTrace();
                            }
                        }
                        TbsLog.i("TbsShareManager", "readCoreVersionFromConfig #5");
                        return -2;
                    } finally {
                    }
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }
    }

    public static boolean i(Context context) {
        TbsLog.i("TbsShareManager", "isShareTbsCoreAvailableInner", "#1# mAvailableCoreVersion: " + f);
        try {
            if (f == 0) {
                findCoreForThirdPartyApp(context);
            }
            int i2 = f;
            if (i2 == 0) {
                TbsLog.w("TbsShareManager", "isShareTbsCoreAvailableInner", "can not findCoreForThirdPartyApp");
                return false;
            }
            if (c == null) {
                TbsLog.i("TbsShareManager", "isShareTbsCoreAvailableInner", "#2# check if the installed version is online version");
                if (f != 0 && getSharedTbsCoreVersion(context, g) == f) {
                    return true;
                }
            } else if (i2 != 0 && p.a().a(c) == f) {
                return true;
            }
            TbsLog.i("TbsShareManager", "isShareTbsCoreAvailableInner", "#3# Core Resource path has been changed!");
            TbsLog.i("TbsShareManager", "isShareTbsCoreAvailableInner", "#4# Can not find core in others, mAvailableCoreVersion is " + f);
            TbsCoreLoadStat.getInstance().a(context, 418, new Throwable("mAvailableCoreVersion=" + f + "; mSrcPackageName=" + g + "; getSharedTbsCoreVersion(ctx, mSrcPackageName) is " + getSharedTbsCoreVersion(context, g) + "; getHostCoreVersions is " + getHostCoreVersions(context)));
            e = null;
            f = 0;
            TbsLog.w("TbsShareManager", "isShareTbsCoreAvailableInner", "[share] conflict x5core cannot share");
            QbSdk.a(context, "TbsShareManager::isShareTbsCoreAvailableInner forceSysWebViewInner!");
            return false;
        } catch (Throwable th) {
            th.printStackTrace();
            TbsLog.w("TbsShareManager", "isShareTbsCoreAvailableInner", "final available core inner false.");
            return false;
        }
    }

    public static boolean isThirdPartyApp(Context context) {
        Context context2;
        try {
            context2 = f10155a;
        } catch (Throwable th) {
            TbsLog.i(th);
        }
        if (context2 != null && context2.equals(context.getApplicationContext())) {
            return b;
        }
        Context applicationContext = context.getApplicationContext();
        f10155a = applicationContext;
        String packageName = applicationContext.getPackageName();
        for (String str : getCoreProviderAppList()) {
            if (packageName.equals(str)) {
                b = false;
                return false;
            }
        }
        b = true;
        return true;
    }

    public static boolean j(Context context) {
        return b(context, true);
    }

    private static boolean k(Context context) {
        String str;
        StringBuilder sb;
        String str2;
        String str3 = g;
        if (str3 != null) {
            if (f == getSharedTbsCoreVersion(context, str3)) {
                sb = new StringBuilder();
                sb.append("checkCoreInfo mAvailableCoreVersion is ");
                sb.append(f);
                sb.append(" mSrcPackageName is ");
                sb.append(g);
                str2 = " and return true #01";
            } else {
                TbsLog.i("TbsShareManager", "checkCoreInfo mAvailableCoreVersion is " + f + " mSrcPackageName is " + g + " getSharedTbsCoreVersion(ctx, mSrcPackageName) is " + getSharedTbsCoreVersion(context, g) + " and return false #01");
                if (f == getCoreShareDecoupleCoreVersion(context, g)) {
                    sb = new StringBuilder();
                    sb.append("checkCoreInfo mAvailableCoreVersion is ");
                    sb.append(f);
                    sb.append(" mSrcPackageName is ");
                    sb.append(g);
                    str2 = " and return true #02";
                } else {
                    str = "checkCoreInfo return false end";
                }
            }
            sb.append(str2);
            TbsLog.i("TbsShareManager", sb.toString());
            return true;
        }
        str = "checkCoreInfo mSrcPackageName is null";
        TbsLog.i("TbsShareManager", str);
        return false;
    }

    private static boolean l(Context context) {
        if (context == null) {
            return false;
        }
        writeProperties(context, Integer.toString(0), "", "", Integer.toString(0));
        return true;
    }

    private static void m(Context context) {
        Throwable th;
        BufferedInputStream bufferedInputStream;
        File tbsShareFile;
        Context context2;
        TbsLog.i("TbsShareManager", "loadProperties -- core_info_already_read " + m);
        if (m) {
            return;
        }
        synchronized (TbsShareManager.class) {
            if (m) {
                return;
            }
            try {
                tbsShareFile = getTbsShareFile(context, "core_info");
                TbsLog.i("TbsShareManager", "loadProperties -- propFile: " + tbsShareFile);
            } catch (Throwable th2) {
                th = th2;
                bufferedInputStream = null;
            }
            if (tbsShareFile == null) {
                return;
            }
            bufferedInputStream = new BufferedInputStream(new FileInputStream(tbsShareFile));
            try {
                Properties properties = new Properties();
                properties.load(bufferedInputStream);
                String property = properties.getProperty("core_version", "");
                TbsLog.i("TbsShareManager", "loadProperties -- tmp core version : " + property);
                if (!"".equals(property)) {
                    f = Math.max(Integer.parseInt(property), 0);
                    TbsLog.i("TbsShareManager", "loadProperties -- mAvailableCoreVersion: " + f);
                }
                String property2 = properties.getProperty("core_packagename", "");
                if (!"".equals(property2)) {
                    g = property2;
                }
                String str = g;
                if (str != null && (context2 = f10155a) != null) {
                    if (str.equals(context2.getPackageName())) {
                        l = true;
                    } else {
                        l = false;
                    }
                }
                String property3 = properties.getProperty("core_path", "");
                if (!"".equals(property3)) {
                    e = property3;
                }
                String property4 = properties.getProperty("app_version", "");
                if (!"".equals(property4)) {
                    k = property4;
                }
                h = Boolean.parseBoolean(properties.getProperty("core_disabled", "false"));
                m = true;
                try {
                    bufferedInputStream.close();
                } catch (Exception e2) {
                    e = e2;
                    e.printStackTrace();
                }
            } catch (Throwable th3) {
                th = th3;
                try {
                    th.printStackTrace();
                    if (bufferedInputStream != null) {
                        try {
                            bufferedInputStream.close();
                        } catch (Exception e3) {
                            e = e3;
                            e.printStackTrace();
                        }
                    }
                } finally {
                }
            }
        }
    }

    public static void setHostCorePathAppDefined(String str) {
        c = str;
    }

    public static synchronized void writeCoreInfoForThirdPartyApp(Context context, int i2, boolean z) {
        int sharedTbsCoreVersion;
        synchronized (TbsShareManager.class) {
            TbsLog.i("TbsShareManager", "writeCoreInfoForThirdPartyApp coreVersion is " + i2);
            if (i2 == 0) {
                l(context);
                TbsDownloadConfig.getInstance(f10155a).setDownloadInterruptCode(-401);
                return;
            }
            int h2 = h(context);
            TbsLog.i("TbsShareManager", "writeCoreInfoForThirdPartyApp coreVersionFromConfig is " + h2);
            if (h2 < 0) {
                com.tencent.smtt.utils.r.a(f10155a, "error_coreinfo_core", "coreVersionFromConfigIs" + h2);
                TbsDownloadConfig.getInstance(f10155a).setDownloadInterruptCode(-402);
                return;
            }
            int i3 = 0;
            if (i2 == h2) {
                boolean z2 = d(context) == 0;
                com.tencent.smtt.utils.r.a(f10155a, "core_same_write", (("coreVersionIs" + i2) + BundleUtil.UNDERLINE_TAG + "shareCoreCanNotUse=is=" + z2) + BundleUtil.UNDERLINE_TAG + "isInstallCore=is=" + z);
                if (z2 && !z) {
                    com.tencent.smtt.utils.r.a(f10155a, "copy_host_core", "coreVersionIs" + i2);
                    a(context, i2);
                }
                c(context, z);
                TbsDownloadConfig.getInstance(f10155a).setDownloadInterruptCode(-403);
                return;
            }
            if (i2 < h2) {
                l(context);
                TbsDownloadConfig.getInstance(f10155a).setDownloadInterruptCode(-404);
                com.tencent.smtt.utils.r.a(f10155a, "error_coreinfo_core", ("coreVersionFromConfigIs" + h2) + BundleUtil.UNDERLINE_TAG + "coreVersion=is=" + i2);
                return;
            }
            int j2 = p.a().j(context);
            TbsLog.i("TbsShareManager", "writeCoreInfoForThirdPartyApp coreVersionFromCoreShare is " + j2);
            if (i2 < j2) {
                l(context);
                TbsDownloadConfig.getInstance(f10155a).setDownloadInterruptCode(-404);
                com.tencent.smtt.utils.r.a(f10155a, "error_coreinfo_core", ("coreVersionFromCoreShareIs" + j2) + BundleUtil.UNDERLINE_TAG + "coreVersion=is=" + i2);
                return;
            }
            String[] d2 = d(context, z);
            if (c != null) {
                if (i2 == p.a().a(c)) {
                    writeProperties(context, Integer.toString(i2), "AppDefined", c, Integer.toString(1));
                    try {
                        File tbsShareFile = getTbsShareFile(context, "core_info");
                        if (!j && tbsShareFile != null) {
                            TbsLinuxToolsJni tbsLinuxToolsJni = new TbsLinuxToolsJni(f10155a);
                            tbsLinuxToolsJni.a(tbsShareFile.getAbsolutePath(), "644");
                            tbsLinuxToolsJni.a(p.a().s(context).getAbsolutePath(), "755");
                            j = true;
                        }
                    } catch (Throwable th) {
                        th.printStackTrace();
                    }
                    return;
                }
                if (i2 > p.a().a(c)) {
                    for (String str : d2) {
                        if (i2 == getSharedTbsCoreVersion(context, str)) {
                            Context packageContext = getPackageContext(context, str, true);
                            String absolutePath = p.a().r(packageContext).getAbsolutePath();
                            com.tencent.smtt.utils.b.e(context);
                            if (p.a().g(packageContext)) {
                                try {
                                    FileUtil.a(new File(absolutePath), new File(c), new FileFilter() { // from class: com.tencent.smtt.sdk.TbsShareManager.1
                                        @Override // java.io.FileFilter
                                        public boolean accept(File file) {
                                            return !file.getName().endsWith(".dex");
                                        }
                                    });
                                    writeProperties(context, Integer.toString(i2), "AppDefined", c, Integer.toString(1));
                                    File tbsShareFile2 = getTbsShareFile(context, "core_info");
                                    if (!j && tbsShareFile2 != null) {
                                        TbsLinuxToolsJni tbsLinuxToolsJni2 = new TbsLinuxToolsJni(f10155a);
                                        tbsLinuxToolsJni2.a(tbsShareFile2.getAbsolutePath(), "644");
                                        tbsLinuxToolsJni2.a(p.a().s(context).getAbsolutePath(), "755");
                                        j = true;
                                    }
                                } catch (Throwable th2) {
                                    th2.printStackTrace();
                                }
                                return;
                            }
                        }
                    }
                }
            }
            int length = d2.length;
            while (true) {
                if (i3 < length) {
                    String str2 = d2[i3];
                    try {
                        sharedTbsCoreVersion = getSharedTbsCoreVersion(context, str2);
                    } catch (Exception e2) {
                        TbsLog.i(e2);
                    }
                    if (i2 == sharedTbsCoreVersion) {
                        TbsLog.i("TbsShareManager", "writeCoreInfoForThirdPartyApp getSharedTbsCoreVersion ok,  packageName is " + str2 + " result version is " + i2);
                        Context packageContext2 = getPackageContext(context, str2, true);
                        if (packageContext2 != null) {
                            String absolutePath2 = p.a().r(packageContext2).getAbsolutePath();
                            int e3 = com.tencent.smtt.utils.b.e(context);
                            if (p.a().g(packageContext2)) {
                                if (!str2.equals(context.getApplicationContext().getPackageName())) {
                                    TbsLog.i("TbsShareManager", "thirdAPP pre--> delete old core_share Directory:" + i2);
                                    n.a(f10155a).a("remove_old_core", 1);
                                }
                                com.tencent.smtt.utils.r.a(f10155a, "write_core_info", ("packageName=is=" + str2) + BundleUtil.UNDERLINE_TAG + "coreVersion=is=" + i2);
                                writeProperties(context, Integer.toString(i2), str2, absolutePath2, Integer.toString(e3));
                                String str3 = "";
                                try {
                                    str3 = str2.substring(str2.length() - 2);
                                } catch (Throwable th3) {
                                    TbsLog.i(TbsDownloader.LOGTAG, "throwable is " + Log.getStackTraceString(th3));
                                }
                                com.tencent.smtt.utils.r.a("9is" + i2 + str3);
                                try {
                                    File tbsShareFile3 = getTbsShareFile(context, "core_info");
                                    if (!j && tbsShareFile3 != null) {
                                        TbsLinuxToolsJni tbsLinuxToolsJni3 = new TbsLinuxToolsJni(f10155a);
                                        tbsLinuxToolsJni3.a(tbsShareFile3.getAbsolutePath(), "644");
                                        tbsLinuxToolsJni3.a(p.a().s(context).getAbsolutePath(), "755");
                                        j = true;
                                        break;
                                    }
                                    break;
                                } catch (Throwable th4) {
                                    th = th4;
                                    th.printStackTrace();
                                }
                            }
                        }
                        i3++;
                    } else {
                        TbsLog.i("TbsShareManager", "writeCoreInfoForThirdPartyApp getSharedTbsCoreVersion fail,  packageName is " + str2 + " result version is " + sharedTbsCoreVersion);
                        int coreShareDecoupleCoreVersion = getCoreShareDecoupleCoreVersion(context, str2);
                        if (i2 == coreShareDecoupleCoreVersion) {
                            TbsLog.i("TbsShareManager", "writeCoreInfoForThirdPartyApp getCoreShareDecoupleCoreVersion ok,  packageName is " + str2 + " result version is " + coreShareDecoupleCoreVersion);
                            Context packageContext3 = getPackageContext(context, str2, true);
                            String absolutePath3 = p.a().q(packageContext3).getAbsolutePath();
                            int e4 = com.tencent.smtt.utils.b.e(context);
                            if (p.a().g(packageContext3)) {
                                if (!str2.equals(context.getApplicationContext().getPackageName())) {
                                    TbsLog.i("TbsShareManager", "thirdAPP pre--> delete old core_share Directory:" + i2);
                                    try {
                                        FileUtil.b(p.a().r(context));
                                        TbsLog.i("TbsShareManager", "thirdAPP success--> delete old core_share Directory");
                                    } catch (Throwable th5) {
                                        th5.printStackTrace();
                                    }
                                }
                                com.tencent.smtt.utils.r.a(f10155a, "write_core_info", ("packageName=is=" + str2) + BundleUtil.UNDERLINE_TAG + "coreVersion=is=" + i2);
                                writeProperties(context, Integer.toString(i2), str2, absolutePath3, Integer.toString(e4));
                                String str4 = "";
                                try {
                                    str4 = str2.substring(str2.length() - 2);
                                } catch (Throwable th6) {
                                    TbsLog.i(TbsDownloader.LOGTAG, "throwable is " + Log.getStackTraceString(th6));
                                }
                                com.tencent.smtt.utils.r.a("9is" + i2 + str4);
                                try {
                                    File tbsShareFile4 = getTbsShareFile(context, "core_info");
                                    if (!j && tbsShareFile4 != null) {
                                        TbsLinuxToolsJni tbsLinuxToolsJni4 = new TbsLinuxToolsJni(f10155a);
                                        tbsLinuxToolsJni4.a(tbsShareFile4.getAbsolutePath(), "644");
                                        tbsLinuxToolsJni4.a(p.a().s(context).getAbsolutePath(), "755");
                                        j = true;
                                        break;
                                    }
                                    break;
                                } catch (Throwable th7) {
                                    th = th7;
                                    th.printStackTrace();
                                }
                            }
                        } else {
                            TbsLog.i("TbsShareManager", "writeCoreInfoForThirdPartyApp getCoreShareDecoupleCoreVersion fail,  packageName is " + str2 + " result version is " + coreShareDecoupleCoreVersion);
                        }
                        i3++;
                    }
                } else if (!z) {
                    TbsLog.i("TbsShareManager", "writeCoreInfoForThirdPartyApp ready to installCoreWithUnzip ");
                    com.tencent.smtt.utils.r.a(f10155a, "copy_host_core", "coreVersionIs" + i2);
                    a(context, i2);
                }
            }
        }
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:64:0x00cc -> B:24:0x00e7). Please report as a decompilation issue!!! */
    public static void writeProperties(Context context, String str, String str2, String str3, String str4) {
        BufferedOutputStream bufferedOutputStream;
        File tbsShareFile;
        int i2;
        TbsLog.i("TbsShareManager", "writeProperties coreVersion is " + str + " corePackageName is " + str2 + " corePath is " + str3);
        StringBuilder sb = new StringBuilder();
        sb.append("writeProperties -- stack: ");
        sb.append(Log.getStackTraceString(new Throwable("#")));
        TbsLog.i("TbsShareManager", sb.toString());
        BufferedInputStream bufferedInputStream = null;
        try {
            try {
                tbsShareFile = getTbsShareFile(context, "core_info");
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        } catch (Throwable th) {
            th = th;
            bufferedOutputStream = null;
        }
        if (tbsShareFile == null) {
            TbsDownloadConfig.getInstance(f10155a).setDownloadInterruptCode(-405);
            return;
        }
        BufferedInputStream bufferedInputStream2 = new BufferedInputStream(new FileInputStream(tbsShareFile));
        try {
            Properties properties = new Properties();
            properties.load(bufferedInputStream2);
            try {
                i2 = Integer.parseInt(str);
            } catch (Exception unused) {
                i2 = 0;
            }
            if (i2 != 0) {
                properties.setProperty("core_version", str);
                properties.setProperty("core_disabled", String.valueOf(false));
                properties.setProperty("core_packagename", str2);
                properties.setProperty("core_path", str3);
                properties.setProperty("app_version", str4);
            } else {
                properties.setProperty("core_disabled", String.valueOf(true));
            }
            BufferedOutputStream bufferedOutputStream2 = new BufferedOutputStream(new FileOutputStream(tbsShareFile));
            try {
                properties.store(bufferedOutputStream2, (String) null);
                m = false;
                TbsDownloadConfig.getInstance(f10155a).setDownloadInterruptCode(-406);
                try {
                    bufferedInputStream2.close();
                } catch (Exception e3) {
                    e3.printStackTrace();
                }
                bufferedOutputStream2.close();
            } catch (Throwable th2) {
                bufferedInputStream = bufferedInputStream2;
                bufferedOutputStream = bufferedOutputStream2;
                th = th2;
                try {
                    th.printStackTrace();
                    if (bufferedInputStream != null) {
                        try {
                            bufferedInputStream.close();
                        } catch (Exception e4) {
                            e4.printStackTrace();
                        }
                    }
                    if (bufferedOutputStream != null) {
                        bufferedOutputStream.close();
                    }
                } finally {
                }
            }
        } catch (Throwable th3) {
            th = th3;
            bufferedOutputStream = null;
            bufferedInputStream = bufferedInputStream2;
        }
    }

    public static int a(Context context, boolean z) {
        b(context, z);
        return f;
    }

    public static boolean b(Context context, boolean z) {
        if (i(context)) {
            return true;
        }
        if (!z) {
            return false;
        }
        QbSdk.a(context, "TbsShareManager::isShareTbsCoreAvailable forceSysWebViewInner!");
        return false;
    }

    private static void c(Context context, boolean z) {
        BufferedOutputStream bufferedOutputStream;
        File tbsShareFile;
        Properties properties;
        BufferedInputStream bufferedInputStream = null;
        try {
            tbsShareFile = getTbsShareFile(context, "core_info");
        } catch (Throwable th) {
            th = th;
            bufferedOutputStream = null;
        }
        if (tbsShareFile == null) {
            return;
        }
        BufferedInputStream bufferedInputStream2 = new BufferedInputStream(new FileInputStream(tbsShareFile));
        try {
            properties = new Properties();
            properties.load(bufferedInputStream2);
            properties.setProperty("core_disabled", String.valueOf(false));
            if (z) {
                String absolutePath = p.a().r(context).getAbsolutePath();
                String packageName = context.getApplicationContext().getPackageName();
                int e2 = com.tencent.smtt.utils.b.e(context);
                properties.setProperty("core_packagename", packageName);
                properties.setProperty("core_path", absolutePath);
                properties.setProperty("app_version", String.valueOf(e2));
            }
            bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(tbsShareFile));
        } catch (Throwable th2) {
            th = th2;
            bufferedOutputStream = null;
        }
        try {
            try {
                properties.store(bufferedOutputStream, (String) null);
                try {
                    bufferedInputStream2.close();
                } catch (Exception unused) {
                }
            } catch (Throwable th3) {
                th = th3;
                bufferedInputStream = bufferedInputStream2;
                try {
                    th.printStackTrace();
                    if (bufferedInputStream != null) {
                        try {
                            bufferedInputStream.close();
                        } catch (Exception unused2) {
                        }
                    }
                    if (bufferedOutputStream == null) {
                        return;
                    }
                    bufferedOutputStream.close();
                } finally {
                }
            }
            bufferedOutputStream.close();
        } catch (Exception unused3) {
        }
    }

    private static String[] d(Context context, boolean z) {
        if (QbSdk.getOnlyDownload()) {
            return new String[]{context.getApplicationContext().getPackageName()};
        }
        return z ? new String[]{context.getApplicationContext().getPackageName()} : getCoreProviderAppList();
    }

    public static String a() {
        return e;
    }

    public static void a(Context context) {
        TbsLog.i("TbsShareManager", "shareTbsCore #1");
        try {
            TbsLinuxToolsJni tbsLinuxToolsJni = new TbsLinuxToolsJni(context);
            a(context, tbsLinuxToolsJni, p.a().r(context));
            File s = p.a().s(context);
            TbsLog.i("TbsShareManager", "shareTbsCore tbsShareDir is " + s.getAbsolutePath());
            tbsLinuxToolsJni.a(s.getAbsolutePath(), "755");
        } catch (Throwable th) {
            TbsLog.i("TbsShareManager", "shareTbsCore tbsShareDir error is " + th.getMessage() + " ## " + th.getCause());
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:44:0x0203, code lost:
    
        r0.append("coreVersionIs");
        r0.append(r23);
        com.tencent.smtt.utils.r.a(com.tencent.smtt.sdk.TbsShareManager.f10155a, "copy_host_core_v2", r0.toString());
        com.tencent.smtt.sdk.p.a().b(r22, r7, r23);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static void a(android.content.Context r22, int r23) {
        /*
            Method dump skipped, instructions count: 805
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.TbsShareManager.a(android.content.Context, int):void");
    }

    private static void a(Context context, TbsLinuxToolsJni tbsLinuxToolsJni, File file) {
        TbsLog.i("TbsShareManager", "shareAllDirsAndFiles #1");
        if (file != null && file.exists() && file.isDirectory()) {
            TbsLog.i("TbsShareManager", "shareAllDirsAndFiles dir is " + file.getAbsolutePath());
            tbsLinuxToolsJni.a(file.getAbsolutePath(), "755");
            for (File file2 : file.listFiles()) {
                if (file2.isFile()) {
                    int indexOf = file2.getAbsolutePath().indexOf(".so");
                    String absolutePath = file2.getAbsolutePath();
                    if (indexOf > 0) {
                        tbsLinuxToolsJni.a(absolutePath, "755");
                    } else {
                        tbsLinuxToolsJni.a(absolutePath, "644");
                    }
                } else if (file2.isDirectory()) {
                    a(context, tbsLinuxToolsJni, file2);
                } else {
                    TbsLog.e("TbsShareManager", "unknown file type.", true);
                }
            }
        }
    }
}
