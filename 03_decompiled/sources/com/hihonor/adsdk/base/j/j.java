package com.hihonor.adsdk.base.j;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.os.Build;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;
import com.acse.ottn.p3;
import com.hihonor.adsdk.base.HnAds;
import com.hihonor.adsdk.common.f.q;
import com.hihonor.android.app.PackageManagerEx;
import com.hihonor.android.content.ContextEx;
import com.huawei.hms.framework.common.BundleUtil;
import java.io.File;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class j {
    private static final String hnadsa = "PhoneUtil";
    private static final int hnadsb = 2;
    private static final double hnadsc = 7.0d;
    private static final String hnadsd = "ro.build.version.magic";
    private static final String hnadse = "UnKnow";
    private static Class<?> hnadsf = null;
    private static Method hnadsg = null;
    private static final String hnadsh = "http.agent";
    private static String hnadsj;
    private static final String hnadsi = "com." + m.hnadsa() + ".android.app.PackageManagerEx";
    private static final Map<String, String> hnadsk = new com.hihonor.adsdk.common.safe.a();

    private j() {
    }

    public static String hnadsa() {
        return Build.VERSION.RELEASE;
    }

    public static String hnadsb(Context context) {
        return context.getResources().getConfiguration().locale.getCountry();
    }

    private static String hnadsc(Context context) {
        if (hnadsj == null) {
            Locale locale = Locale.ROOT;
            String str = Build.VERSION.RELEASE;
            String str2 = Build.MODEL;
            hnadsj = String.format(locale, "(Linux; Android %s; %s Build/%s%s)  %s/%s", str, str2, Build.BRAND, str2, b.hnadsb(context), b.hnadsg(context));
        }
        return hnadsj;
    }

    public static String hnadsd() {
        return Build.MODEL;
    }

    public static String hnadse() {
        String languageTag = Locale.getDefault().toLanguageTag();
        com.hihonor.adsdk.common.b.b.hnadsc(hnadsa, "getLanguageTag = " + languageTag, new Object[0]);
        return languageTag;
    }

    public static boolean hnadsf(Context context) {
        if (context == null) {
            com.hihonor.adsdk.common.b.b.hnadsc(hnadsa, "isPad#context is null", new Object[0]);
            return false;
        }
        try {
            if (context.getSystemService("window") instanceof WindowManager) {
                Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
                DisplayMetrics displayMetrics = new DisplayMetrics();
                defaultDisplay.getMetrics(displayMetrics);
                return Math.sqrt(Math.pow((double) (((float) displayMetrics.widthPixels) / displayMetrics.xdpi), 2.0d) + Math.pow((double) (((float) displayMetrics.heightPixels) / displayMetrics.ydpi), 2.0d)) >= 7.0d;
            }
        } catch (Exception e) {
            com.hihonor.adsdk.common.b.b.hnadsb(hnadsa, "isPad#error=" + e.getMessage(), new Object[0]);
        }
        return false;
    }

    public static String hnadsg() {
        String hnadsf2 = hnadsf();
        com.hihonor.adsdk.common.b.b.hnadsa(hnadsa, (Object) ("getMagicVersionCompat,by magicVersion :" + hnadsf2));
        if (hnadsf2 == null || !hnadsf2.contains(BundleUtil.UNDERLINE_TAG)) {
            return hnadsf2;
        }
        String[] split = hnadsf2.split(BundleUtil.UNDERLINE_TAG);
        return split.length > 1 ? split[1] : hnadsf2;
    }

    public static String hnadsh() {
        return Build.MANUFACTURER;
    }

    public static String hnadsi() {
        return Build.DISPLAY;
    }

    public static boolean hnadsj() {
        try {
            Class<?> cls = Class.forName("com.hihonor.android.fsm.HwFoldScreenManagerEx");
            return ((Boolean) cls.getDeclaredMethod("isVerticalInwardFoldDevice", null).invoke(cls.newInstance(), null)).booleanValue();
        } catch (Exception e) {
            com.hihonor.adsdk.common.b.b.hnadsb(hnadsa, "isFoldable: HwFoldScreenManagerEx to Exception: " + e.getMessage(), new Object[0]);
            return false;
        }
    }

    public static boolean hnadsk() {
        try {
            Class<?> cls = Class.forName("com.hihonor.android.fsm.HwFoldScreenManagerEx");
            return ((Boolean) cls.getDeclaredMethod("isFoldable", null).invoke(cls.newInstance(), null)).booleanValue();
        } catch (Exception e) {
            com.hihonor.adsdk.common.b.b.hnadsb(hnadsa, "isFoldable: HwFoldScreenManagerEx to Exception: " + e.getMessage(), new Object[0]);
            return false;
        }
    }

    public static boolean hnadsl() {
        if (!hnadsk()) {
            return false;
        }
        try {
            Class<?> cls = Class.forName("com.hihonor.android.fsm.HwFoldScreenManagerEx");
            return ((Integer) cls.getDeclaredMethod("getDisplayMode", null).invoke(cls.newInstance(), null)).intValue() == 1;
        } catch (Exception e) {
            com.hihonor.adsdk.common.b.b.hnadsb(hnadsa, "isFoldingScreenFull, HwFoldScreenManagerEx to Exception: " + e.getMessage(), new Object[0]);
            return false;
        }
    }

    private static boolean hnadsm() {
        return "HONOR".equalsIgnoreCase(Build.MANUFACTURER);
    }

    public static boolean hnadsn() {
        return hnadsm() && 1 == hnadsc();
    }

    public static boolean hnadso() {
        boolean hnadsl = hnadsl();
        boolean z = !hnadsj();
        com.hihonor.adsdk.common.b.b.hnadsc(hnadsa, "isLargeFoldingScreenFull,isFoldingScreenFull: " + hnadsl + ",nonFlipFoldable:" + z, new Object[0]);
        return hnadsl && z;
    }

    public static boolean hnadsp() {
        int i;
        String hnadsg2 = hnadsg();
        if (TextUtils.isEmpty(hnadsg2)) {
            return false;
        }
        try {
            i = q.hnadsd(hnadsg2.substring(0, 1), true);
        } catch (Exception e) {
            com.hihonor.adsdk.common.b.b.hnadsb(hnadsa, "isMagicVersion7 error: " + e.getMessage(), new Object[0]);
            i = 0;
        }
        return i >= 7;
    }

    public static boolean hnadsq() {
        String hnadsg2 = hnadsg();
        com.hihonor.adsdk.common.b.b.hnadsa(hnadsa, (Object) ("magicVersion :" + hnadsg2));
        return !TextUtils.isEmpty(hnadsg2) && hnadsg2.startsWith("4");
    }

    public static boolean hnadsr() {
        String hnadsg2 = hnadsg();
        com.hihonor.adsdk.common.b.b.hnadsa(hnadsa, (Object) ("magicVersion :" + hnadsg2));
        if (TextUtils.isEmpty(hnadsg2)) {
            return false;
        }
        return hnadsq() || hnadsg2.startsWith("5");
    }

    public static File hnadsa(String str, String str2) {
        File file = new File(str);
        if (!file.exists() || !file.isDirectory()) {
            com.hihonor.adsdk.common.b.b.hnadsa(hnadsa, (Object) ("filterFileBySuffix() dir is not exists dirFilePath=" + str));
            return null;
        }
        File[] listFiles = file.listFiles();
        if (listFiles == null || listFiles.length <= 0) {
            com.hihonor.adsdk.common.b.b.hnadse(hnadsa, "filterFileBySuffix() dir array is null dirFilePath=" + str, new Object[0]);
            return null;
        }
        for (File file2 : listFiles) {
            if (file2 != null && file2.exists() && file2.isFile()) {
                String name = file2.getName();
                if (name.endsWith(str2)) {
                    com.hihonor.adsdk.common.b.b.hnadsc(hnadsa, "filterFileBySuffix() fileName=" + name, new Object[0]);
                    return file2;
                }
            }
        }
        return null;
    }

    public static String hnadsd(Context context) {
        return context.getResources().getConfiguration().locale.getLanguage();
    }

    public static PackageInfo hnadsb(String str) {
        try {
            if (hnadsq()) {
                str = hnadsb(str, com.huawei.hms.ads.dynamicloader.b.b);
            }
            return HnAds.get().getContext().getPackageManager().getPackageArchiveInfo(str, 1);
        } catch (Throwable th) {
            com.hihonor.adsdk.common.b.b.hnadsb(hnadsa, "getPackageArchiveInfo :" + th.getMessage(), new Object[0]);
            return null;
        }
    }

    public static String hnadse(Context context) {
        try {
            String str = System.getProperty(hnadsh) + "  " + b.hnadsb(context) + "/" + b.hnadsg(context);
            StringBuffer stringBuffer = new StringBuffer();
            int length = str.length();
            for (int i = 0; i < length; i++) {
                char charAt = str.charAt(i);
                if (charAt > 31 && charAt < 127) {
                    stringBuffer.append(charAt);
                } else {
                    stringBuffer.append(String.format("\\u%04x", Integer.valueOf(charAt)));
                }
            }
            return stringBuffer.toString();
        } catch (Exception e) {
            com.hihonor.adsdk.common.b.b.hnadsb(hnadsa, "getUserAgent, get system ua error,msg is " + e.getMessage(), new Object[0]);
            return hnadsc(context);
        }
    }

    public static String hnadsb(String str, String str2) {
        File hnadsa2 = hnadsa(str, str2);
        if (hnadsa2 == null) {
            return str;
        }
        String str3 = File.separator;
        if (!str.endsWith(str3)) {
            str = str + str3;
        }
        return str + hnadsa2.getName();
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x005e, code lost:
    
        if (r2.contains("EmotionUI") != false) goto L25;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int hnadsc() {
        /*
            java.lang.String r0 = "PhoneUtil"
            java.lang.String r1 = ""
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "ro.build.version."
            r2.append(r3)
            java.lang.String r3 = com.hihonor.adsdk.base.j.m.hnadsb()
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            r3 = 0
            r4 = -1
            java.lang.String r5 = "android.os.SystemProperties"
            java.lang.Class r5 = java.lang.Class.forName(r5)     // Catch: java.lang.Exception -> L63
            java.lang.String r6 = "get"
            java.lang.Class<java.lang.String> r7 = java.lang.String.class
            java.lang.Class[] r7 = new java.lang.Class[]{r7}     // Catch: java.lang.Exception -> L63
            java.lang.reflect.Method r6 = r5.getDeclaredMethod(r6, r7)     // Catch: java.lang.Exception -> L63
            java.lang.Object[] r2 = new java.lang.Object[]{r2}     // Catch: java.lang.Exception -> L63
            java.lang.Object r2 = r6.invoke(r5, r2)     // Catch: java.lang.Exception -> L63
            java.lang.String r2 = (java.lang.String) r2     // Catch: java.lang.Exception -> L63
            boolean r1 = android.text.TextUtils.isEmpty(r2)     // Catch: java.lang.Exception -> L4e
            if (r1 != 0) goto L52
            java.lang.String r1 = "MagicUI"
            boolean r1 = r2.contains(r1)     // Catch: java.lang.Exception -> L4e
            if (r1 != 0) goto L50
            java.lang.String r1 = "MagicOS"
            boolean r1 = r2.contains(r1)     // Catch: java.lang.Exception -> L4e
            if (r1 == 0) goto L52
            goto L50
        L4e:
            r1 = move-exception
            goto L67
        L50:
            r4 = 2
            goto L81
        L52:
            boolean r1 = android.text.TextUtils.isEmpty(r2)     // Catch: java.lang.Exception -> L4e
            if (r1 != 0) goto L61
            java.lang.String r1 = "EmotionUI"
            boolean r1 = r2.contains(r1)     // Catch: java.lang.Exception -> L4e
            if (r1 == 0) goto L61
            goto L81
        L61:
            r4 = 1
            goto L81
        L63:
            r2 = move-exception
            r8 = r2
            r2 = r1
            r1 = r8
        L67:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r6 = "getDeviceMode Exception"
            r5.append(r6)
            java.lang.String r1 = r1.getMessage()
            r5.append(r1)
            java.lang.String r1 = r5.toString()
            java.lang.Object[] r5 = new java.lang.Object[r3]
            com.hihonor.adsdk.common.b.b.hnadsb(r0, r1, r5)
        L81:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r5 = "getDeviceMode: "
            r1.append(r5)
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            java.lang.Object[] r2 = new java.lang.Object[r3]
            com.hihonor.adsdk.common.b.b.hnadsc(r0, r1, r2)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.hihonor.adsdk.base.j.j.hnadsc():int");
    }

    public static List<String> hnadsb() {
        if (hnadsr()) {
            com.hihonor.adsdk.common.b.b.hnadsa(hnadsa, (Object) "getAppPathList by ww ");
            try {
                Class<?> cls = Class.forName(hnadsi);
                List<String> list = (List) cls.getDeclaredMethod("getScanInstallList", null).invoke(cls.newInstance(), null);
                if (list != null) {
                    return list;
                }
            } catch (Throwable th) {
                com.hihonor.adsdk.common.b.b.hnadse(hnadsa, "error= " + th.getMessage(), new Object[0]);
            }
            return new ArrayList();
        }
        com.hihonor.adsdk.common.b.b.hnadsa(hnadsa, (Object) "getAppPathList by Hn ");
        return PackageManagerEx.getScanInstallList();
    }

    public static String hnadsf() {
        return hnadsa(hnadsd);
    }

    private static String hnadsa(String str) {
        Map<String, String> map = hnadsk;
        if (map.containsKey(str)) {
            return map.get(str);
        }
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            String str2 = (String) cls.getDeclaredMethod(p3.f, String.class).invoke(cls, str);
            map.put(str, str2);
            return str2;
        } catch (ClassNotFoundException | IllegalAccessException | IllegalArgumentException | LinkageError | NoSuchMethodException | InvocationTargetException e) {
            com.hihonor.adsdk.common.b.b.hnadsb(hnadsa, "get, reflexion error, Exception: " + e.getMessage(), new Object[0]);
            return hnadse;
        }
    }

    public static Context hnadsa(Context context) {
        try {
            return (Context) Context.class.getDeclaredMethod("createCredentialProtectedStorageContext", null).invoke(context, null);
        } catch (Exception e) {
            com.hihonor.adsdk.common.b.b.hnadsb(hnadsa, "getCeContext, createCredentialProtectedStorageContext Exception " + e.getMessage(), new Object[0]);
            try {
                return ContextEx.createCredentialProtectedStorageContext(context);
            } catch (Exception e2) {
                com.hihonor.adsdk.common.b.b.hnadsb(hnadsa, "getCeContext, ContextEx getCeContext() Exception " + e2.getMessage(), new Object[0]);
                return context;
            }
        }
    }
}
