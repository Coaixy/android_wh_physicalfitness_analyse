package com.zjwh.android_wh_physicalfitness.utils;

import android.annotation.TargetApi;
import android.content.ContentResolver;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.os.Process;
import android.provider.Settings;
import android.text.TextUtils;
import com.efs.sdk.base.core.util.NetworkUtil;
import com.huawei.openalliance.ad.views.PPSLabelView;
import com.igexin.push.g.s;
import com.kuaishou.weapon.p0.bg;
import com.kuaishou.weapon.p0.g;
import com.umeng.analytics.pro.bm;
import com.umeng.socialize.net.utils.SocializeProtocolConstants;
import com.zjwh.android_wh_physicalfitness.application.MyApplication;
import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.NetworkInterface;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.xutils.common.util.DensityUtil;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class DeviceInfo {
    public static final String DEFAULT_MAC_ADDRESS = "02:00:00:00:00:00";
    public static final String SP_CACHE_IMEI = "sp_cache_imei";
    private static Context context = null;
    private static Map<String, String> deviceInfoCache = new HashMap();
    private static PackageInfo packageInfo = null;
    private static final String tag = "DeviceInfo";

    private static String capitalize(String s) {
        if (s == null || s.length() == 0) {
            return "";
        }
        char charAt = s.charAt(0);
        if (Character.isUpperCase(charAt)) {
            return s;
        }
        return Character.toUpperCase(charAt) + s.substring(1);
    }

    private static synchronized boolean checkAccessRootData() {
        boolean equals;
        synchronized (DeviceInfo.class) {
            try {
                equals = "test_ok".equals(readFile());
            } catch (Exception e) {
                e.printStackTrace();
                return false;
            }
        }
        return equals;
    }

    private static synchronized boolean checkBusybox() {
        boolean z;
        synchronized (DeviceInfo.class) {
            try {
                z = executeCommand(new String[]{"busybox", "df"}) != null;
            } catch (Exception e) {
                e.printStackTrace();
                return false;
            }
        }
        return z;
    }

    private static boolean checkDeviceDebuggable() {
        String str = Build.TAGS;
        return str != null && str.contains("test-keys");
    }

    public static boolean checkPermission(Context context2, String permission) {
        if (context2 == null) {
            return false;
        }
        if (SdkVersionUtil.greaterOrEqualM()) {
            try {
                if (((Integer) Class.forName("android.content.Context").getMethod("checkSelfPermission", String.class).invoke(context2, permission)).intValue() != 0) {
                    return false;
                }
            } catch (Throwable unused) {
                return false;
            }
        } else if (context2.getPackageManager().checkPermission(permission, context2.getPackageName()) != 0) {
            return false;
        }
        return true;
    }

    private static boolean checkRootPathSU() {
        String[] strArr = {"/system/bin/", "/system/xbin/", "/system/sbin/", "/sbin/", "/vendor/bin/"};
        for (int i = 0; i < 5; i++) {
            try {
                if (new File(strArr[i] + bg.y).exists()) {
                    return true;
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return false;
    }

    private static boolean checkRootWhichSU() {
        return executeCommand(new String[]{"/system/xbin/which", bg.y}) != null;
    }

    private static boolean checkSuperuserApk() {
        try {
            return new File("/system/app/Superuser.apk").exists();
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    private static ArrayList<String> executeCommand(String[] shellCmd) {
        ArrayList<String> arrayList = new ArrayList<>();
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(Runtime.getRuntime().exec(shellCmd).getInputStream()));
            while (true) {
                String readLine = bufferedReader.readLine();
                if (readLine == null) {
                    return arrayList;
                }
                arrayList.add(readLine);
            }
        } catch (Exception unused) {
            return null;
        }
    }

    public static String getAndroidId() {
        String str;
        str = "";
        try {
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (deviceInfoCache.containsValue("device_androidId")) {
            return deviceInfoCache.get("device_androidId");
        }
        ContentResolver contentResolver = context.getContentResolver();
        str = contentResolver != null ? Settings.Secure.getString(contentResolver, SocializeProtocolConstants.PROTOCOL_KEY_ANDROID_ID) : "";
        deviceInfoCache.put("device_androidId", str);
        return str;
    }

    public static long getApkInstallTime() {
        try {
            if (getPackageInfo() == null) {
                return 0L;
            }
            return getPackageInfo().firstInstallTime;
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
            return 0L;
        }
    }

    public static long getApkUpdateTime() {
        try {
            if (getPackageInfo() == null) {
                return 0L;
            }
            return getPackageInfo().lastUpdateTime;
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
            return 0L;
        }
    }

    public static String getBtAddressViaReflection() {
        return "";
    }

    public static String getCpuName() {
        String str = Build.CPU_ABI;
        String[] strArr = Build.SUPPORTED_ABIS;
        if (strArr != null && strArr.length > 0) {
            str = strArr[0];
        }
        return TextUtils.isEmpty(str) ? "" : str;
    }

    public static String getDeviceName() {
        String trim;
        try {
            if (deviceInfoCache.containsValue(bm.J)) {
                return deviceInfoCache.get(bm.J);
            }
            String str = Build.MANUFACTURER;
            if (str == null) {
                str = "";
            }
            String str2 = Build.MODEL;
            if (str2 == null) {
                str2 = "";
            }
            if (str2.startsWith(str)) {
                trim = capitalize(str2).trim();
            } else {
                trim = (capitalize(str) + PPSLabelView.Code + str2).trim();
            }
            deviceInfoCache.put(bm.J, trim);
            return trim;
        } catch (Exception unused) {
            return "";
        }
    }

    public static String getDeviceProduct() {
        String str = Build.PRODUCT;
        return str == null ? "" : str;
    }

    public static String getDeviceTime() {
        try {
            return new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.US).format(new Date());
        } catch (Exception unused) {
            return "";
        }
    }

    public static String getLogicPixel() {
        return getPixel((int) (DensityUtil.getScreenWidth() / DensityUtil.getDensity()), (int) (DensityUtil.getScreenHeight() / DensityUtil.getDensity()));
    }

    public static String getMac() {
        return "";
    }

    @TargetApi(9)
    private static String getMacByJavaAPI() {
        try {
            Enumeration<NetworkInterface> networkInterfaces = NetworkInterface.getNetworkInterfaces();
            while (networkInterfaces.hasMoreElements()) {
                NetworkInterface nextElement = networkInterfaces.nextElement();
                if (!"wlan0".equals(nextElement.getName()) && !"eth0".equals(nextElement.getName())) {
                }
                byte[] hardwareAddress = nextElement.getHardwareAddress();
                if (hardwareAddress == null || hardwareAddress.length == 0) {
                    break;
                }
                StringBuilder sb = new StringBuilder();
                for (byte b : hardwareAddress) {
                    sb.append(String.format("%02X:", Byte.valueOf(b)));
                }
                if (sb.length() > 0) {
                    sb.deleteCharAt(sb.length() - 1);
                }
                String lowerCase = sb.toString().toLowerCase(Locale.getDefault());
                if (!lowerCase.equals(DEFAULT_MAC_ADDRESS)) {
                    return lowerCase;
                }
            }
            return DEFAULT_MAC_ADDRESS;
        } catch (Throwable th) {
            th.printStackTrace();
            return DEFAULT_MAC_ADDRESS;
        }
    }

    private static String getMacBySystemInterface(Context context2) {
        if (context2 == null) {
            return DEFAULT_MAC_ADDRESS;
        }
        try {
            WifiManager wifiManager = (WifiManager) context2.getApplicationContext().getSystemService(NetworkUtil.NETWORK_TYPE_WIFI);
            if (checkPermission(context2, g.d)) {
                return wifiManager.getConnectionInfo().getMacAddress();
            }
        } catch (Throwable unused) {
        }
        return DEFAULT_MAC_ADDRESS;
    }

    public static String getNetworkTypeWIFI2G3G() {
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            String lowerCase = connectivityManager.getActiveNetworkInfo().getTypeName().toLowerCase(Locale.US);
            return !lowerCase.equals(NetworkUtil.NETWORK_TYPE_WIFI) ? connectivityManager.getNetworkInfo(0).getExtraInfo() : lowerCase;
        } catch (Exception unused) {
            return "";
        }
    }

    public static String getOsVersion() {
        String str = Build.VERSION.RELEASE;
        return str == null ? "" : str;
    }

    public static PackageInfo getPackageInfo() throws PackageManager.NameNotFoundException {
        if (packageInfo == null) {
            synchronized (DeviceInfo.class) {
                try {
                    PackageManager packageManager = MyApplication.getMInstance().getApplicationContext().getPackageManager();
                    if (packageManager != null) {
                        packageInfo = packageManager.getPackageInfo(MyApplication.getMInstance().getApplicationContext().getPackageName(), 16384);
                    }
                } finally {
                }
            }
        }
        return packageInfo;
    }

    public static String getPhysicPixel() {
        return getPixel(DensityUtil.getScreenWidth(), DensityUtil.getScreenHeight());
    }

    private static String getPixel(int width, int height) {
        return width + "x" + height;
    }

    public static List<String> getPkgList() {
        ArrayList arrayList = new ArrayList();
        try {
            Process exec = Runtime.getRuntime().exec("pm list packages");
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(exec.getInputStream(), s.b));
            for (String readLine = bufferedReader.readLine(); readLine != null; readLine = bufferedReader.readLine()) {
                String trim = readLine.trim();
                if (trim.length() > 8 && trim.substring(0, 8).equalsIgnoreCase("package:")) {
                    String trim2 = trim.substring(8).trim();
                    if (!TextUtils.isEmpty(trim2)) {
                        arrayList.add(trim2);
                    }
                }
            }
            bufferedReader.close();
            exec.destroy();
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return arrayList;
    }

    private static String getProcessName(int pid) {
        BufferedReader bufferedReader;
        try {
            bufferedReader = new BufferedReader(new FileReader("/proc/" + pid + "/cmdline"));
            try {
                String readLine = bufferedReader.readLine();
                if (!TextUtils.isEmpty(readLine)) {
                    readLine = readLine.trim();
                }
                try {
                    bufferedReader.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
                return readLine;
            } catch (Throwable th) {
                th = th;
                try {
                    th.printStackTrace();
                    return null;
                } finally {
                    if (bufferedReader != null) {
                        try {
                            bufferedReader.close();
                        } catch (IOException e2) {
                            e2.printStackTrace();
                        }
                    }
                }
            }
        } catch (Throwable th2) {
            th = th2;
            bufferedReader = null;
        }
    }

    public static String getVersionName() {
        try {
            return getPackageInfo() == null ? "1.0" : getPackageInfo().versionName;
        } catch (Exception e) {
            e.printStackTrace();
            return "1.0";
        }
    }

    public static boolean getWiFiAvailable() {
        ConnectivityManager connectivityManager;
        NetworkInfo[] allNetworkInfo;
        try {
            if (checkPermission(context, g.d) && (connectivityManager = (ConnectivityManager) context.getSystemService("connectivity")) != null && (allNetworkInfo = connectivityManager.getAllNetworkInfo()) != null) {
                for (int i = 0; i < allNetworkInfo.length; i++) {
                    if (allNetworkInfo[i].getTypeName().equals("WIFI") && allNetworkInfo[i].isConnected()) {
                        return true;
                    }
                }
            }
        } catch (Exception unused) {
        }
        return false;
    }

    public static void init(Context context2) {
        context = context2;
    }

    public static boolean isMainProcess() {
        return "com.zjwh.android_wh_physicalfitness".equals(getProcessName(Process.myPid()));
    }

    public static int isRoot() {
        return (checkDeviceDebuggable() || checkSuperuserApk() || checkRootPathSU() || checkRootWhichSU() || checkBusybox() || checkAccessRootData()) ? 1 : 0;
    }

    private static String readFile() {
        try {
            FileInputStream fileInputStream = new FileInputStream(new File("/data/su_test"));
            byte[] bArr = new byte[1024];
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            while (true) {
                int read = fileInputStream.read(bArr);
                if (read <= 0) {
                    return new String(byteArrayOutputStream.toByteArray());
                }
                byteArrayOutputStream.write(bArr, 0, read);
            }
        } catch (Exception unused) {
            return null;
        }
    }
}
