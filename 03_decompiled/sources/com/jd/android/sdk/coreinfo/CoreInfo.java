package com.jd.android.sdk.coreinfo;

import android.annotation.TargetApi;
import android.app.Activity;
import android.app.ActivityManager;
import android.bluetooth.BluetoothAdapter;
import android.content.Context;
import android.content.IntentFilter;
import android.content.pm.PackageInfo;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.hardware.fingerprint.FingerprintManager;
import android.location.LocationManager;
import android.net.ConnectivityManager;
import android.net.DhcpInfo;
import android.net.NetworkInfo;
import android.net.wifi.ScanResult;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.nfc.NfcAdapter;
import android.nfc.NfcManager;
import android.os.Build;
import android.os.Environment;
import android.os.LocaleList;
import android.os.StatFs;
import android.os.SystemClock;
import android.os.storage.StorageManager;
import android.os.storage.StorageVolume;
import android.provider.Settings;
import android.telephony.CellLocation;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.Display;
import com.alibaba.idst.nui.FileUtil;
import com.amap.api.services.geocoder.GeocodeSearch;
import com.efs.sdk.base.core.util.NetworkUtil;
import com.huawei.hms.framework.common.BundleUtil;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.igexin.assist.control.xiaomi.XmSystemUtils;
import com.igexin.push.core.b;
import com.jd.ad.sdk.jad_an.jad_an;
import com.jd.ad.sdk.jad_an.jad_bo;
import com.jd.ad.sdk.jad_an.jad_cp;
import com.jd.ad.sdk.jad_dq.jad_bo;
import com.jd.ad.sdk.jad_lo.jad_dq;
import com.jd.ad.sdk.jad_lo.jad_er;
import com.jd.ad.sdk.jad_lo.jad_hu;
import com.jd.android.sdk.coreinfo.util.Logger;
import com.umeng.analytics.pro.bm;
import com.umeng.socialize.net.utils.SocializeProtocolConstants;
import com.zjwh.android_wh_physicalfitness.utils.DeviceInfo;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.LineNumberReader;
import java.lang.reflect.Array;
import java.net.Inet4Address;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TimeZone;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class CoreInfo {
    private static final String TAG = "BaseInfo.CoreInfo";
    public static jad_bo sensitiveApi;

    public static class App {
        public static String getAppName(Context context) {
            String str;
            String str2;
            if (TextUtils.isEmpty(jad_cp.jad_an)) {
                str = "";
                if (context == null) {
                    str2 = "context is null";
                } else {
                    PackageInfo jad_an = jad_cp.jad_an(context, 16384);
                    if (jad_an == null) {
                        str2 = "packageInfo is null";
                    } else {
                        jad_cp.jad_an = context.getPackageManager().getApplicationLabel(jad_an.applicationInfo).toString();
                    }
                }
                Logger.w("AppInfo", str2);
                jad_an.jad_an(str, "getAppName() --> ", CoreInfo.TAG);
                return str;
            }
            str = jad_cp.jad_an;
            jad_an.jad_an(str, "getAppName() --> ", CoreInfo.TAG);
            return str;
        }

        public static long getFirstInstallTime(Context context) {
            String str;
            long j = 0;
            if (jad_cp.jad_er <= 0) {
                if (context == null) {
                    str = "context is null";
                } else {
                    PackageInfo jad_an = jad_cp.jad_an(context, 16384);
                    if (jad_an == null) {
                        str = "packageInfo is null";
                    } else {
                        jad_cp.jad_er = jad_an.firstInstallTime;
                    }
                }
                Logger.w("AppInfo", str);
                Logger.debugWithStackTrace(CoreInfo.TAG, "getFirstInstallTime() --> ".concat(String.valueOf(j)));
                return j;
            }
            j = jad_cp.jad_er;
            Logger.debugWithStackTrace(CoreInfo.TAG, "getFirstInstallTime() --> ".concat(String.valueOf(j)));
            return j;
        }

        public static long getLastUpdateTime(Context context) {
            String str;
            long j = 0;
            if (jad_cp.jad_fs <= 0) {
                if (context == null) {
                    str = "context is null";
                } else {
                    PackageInfo jad_an = jad_cp.jad_an(context, 16384);
                    if (jad_an == null) {
                        str = "packageInfo is null";
                    } else {
                        jad_cp.jad_fs = jad_an.lastUpdateTime;
                    }
                }
                Logger.w("AppInfo", str);
                Logger.debugWithStackTrace(CoreInfo.TAG, "getLastUpdateTime() --> ".concat(String.valueOf(j)));
                return j;
            }
            j = jad_cp.jad_fs;
            Logger.debugWithStackTrace(CoreInfo.TAG, "getLastUpdateTime() --> ".concat(String.valueOf(j)));
            return j;
        }

        public static String getPackageName(Context context) {
            String jad_an = jad_cp.jad_an(context);
            jad_an.jad_an(jad_an, "getPackageName() --> ", CoreInfo.TAG);
            return jad_an;
        }

        public static List<ActivityManager.RunningAppProcessInfo> getRunningAppProcesses(Context context) {
            jad_bo jad_boVar = CoreInfo.sensitiveApi;
            List<ActivityManager.RunningAppProcessInfo> jad_dq = jad_boVar != null ? jad_boVar.jad_dq(context) : new ArrayList<>();
            Logger.debugWithStackTrace(CoreInfo.TAG, "getRunningAppProcesses() --> ".concat(String.valueOf(jad_dq)));
            return jad_dq;
        }

        public static List<ActivityManager.RunningServiceInfo> getRunningServices(Context context) {
            return getRunningServices(context, Integer.MAX_VALUE);
        }

        public static List<ActivityManager.RunningTaskInfo> getRunningTasks(Context context) {
            return getRunningTasks(context, Integer.MAX_VALUE);
        }

        public static long getSignatureHash(Context context) {
            long jad_bo = jad_cp.jad_bo(context);
            Logger.debugWithStackTrace(CoreInfo.TAG, "getSignatureHash() --> ".concat(String.valueOf(jad_bo)));
            return jad_bo;
        }

        public static int getStatusBarHeight(Context context) {
            int dimensionPixelSize;
            if (context == null) {
                Logger.w("AppInfo", "context is null");
                dimensionPixelSize = 0;
            } else {
                Resources resources = context.getResources();
                dimensionPixelSize = resources.getDimensionPixelSize(resources.getIdentifier("status_bar_height", "dimen", "android"));
            }
            Logger.debugWithStackTrace(CoreInfo.TAG, "getStatusBarHeight() --> ".concat(String.valueOf(dimensionPixelSize)));
            return dimensionPixelSize;
        }

        public static int getVersionCode(Context context) {
            int i;
            String str;
            if (jad_cp.jad_dq <= 0) {
                i = 0;
                if (context == null) {
                    str = "context is null";
                } else {
                    PackageInfo jad_an = jad_cp.jad_an(context, 16384);
                    if (jad_an == null) {
                        str = "packageInfo is null";
                    } else {
                        jad_cp.jad_dq = jad_an.versionCode;
                    }
                }
                Logger.w("AppInfo", str);
                Logger.debugWithStackTrace(CoreInfo.TAG, "getVersionCode() --> ".concat(String.valueOf(i)));
                return i;
            }
            i = jad_cp.jad_dq;
            Logger.debugWithStackTrace(CoreInfo.TAG, "getVersionCode() --> ".concat(String.valueOf(i)));
            return i;
        }

        public static String getVersionName(Context context) {
            String str;
            String str2;
            if (TextUtils.isEmpty(jad_cp.jad_cp)) {
                str = "";
                if (context == null) {
                    str2 = "context is null";
                } else {
                    PackageInfo jad_an = jad_cp.jad_an(context, 16384);
                    if (jad_an == null) {
                        str2 = "packageInfo is null";
                    } else {
                        jad_cp.jad_cp = jad_an.versionName;
                    }
                }
                Logger.w("AppInfo", str2);
                jad_an.jad_an(str, "getVersionName() --> ", CoreInfo.TAG);
                return str;
            }
            str = jad_cp.jad_cp;
            jad_an.jad_an(str, "getVersionName() --> ", CoreInfo.TAG);
            return str;
        }

        @TargetApi(17)
        public static boolean isNavigationBarVisible(Activity activity) {
            boolean z = false;
            if (activity == null) {
                Logger.w("AppInfo", "activity is null");
            } else {
                Display defaultDisplay = activity.getWindowManager().getDefaultDisplay();
                DisplayMetrics displayMetrics = new DisplayMetrics();
                defaultDisplay.getRealMetrics(displayMetrics);
                int i = displayMetrics.heightPixels;
                int i2 = displayMetrics.widthPixels;
                DisplayMetrics displayMetrics2 = new DisplayMetrics();
                defaultDisplay.getMetrics(displayMetrics2);
                int i3 = displayMetrics2.heightPixels;
                int i4 = displayMetrics2.widthPixels;
                if (i - i3 > 0 || i2 - i4 > 0) {
                    z = true;
                }
            }
            Logger.debugWithStackTrace(CoreInfo.TAG, "isNavigationBarVisible() --> ".concat(String.valueOf(z)));
            return z;
        }

        public static List<ActivityManager.RunningServiceInfo> getRunningServices(Context context, int i) {
            jad_bo jad_boVar = CoreInfo.sensitiveApi;
            List<ActivityManager.RunningServiceInfo> jad_an = jad_boVar != null ? jad_boVar.jad_an(context, i) : new ArrayList<>();
            Logger.debugWithStackTrace(CoreInfo.TAG, "getRunningServices() --> ".concat(String.valueOf(jad_an)));
            return jad_an;
        }

        public static List<ActivityManager.RunningTaskInfo> getRunningTasks(Context context, int i) {
            jad_bo jad_boVar = CoreInfo.sensitiveApi;
            List<ActivityManager.RunningTaskInfo> jad_bo = jad_boVar != null ? jad_boVar.jad_bo(context, i) : new ArrayList<>();
            Logger.debugWithStackTrace(CoreInfo.TAG, "getRunningTasks() --> ".concat(String.valueOf(jad_bo)));
            return jad_bo;
        }
    }

    public static class Device {
        public static jad_dq<ArrayList<NetworkInterface>> networkInterfacesSupplier;
        public static jad_dq<WifiInfo> wifiInfoSupplier;
        public static jad_dq<List<ScanResult>> wifiListSupplier;

        public static boolean checkPipes() {
            boolean b = a.b();
            Logger.debugWithStackTrace(CoreInfo.TAG, "checkPipes() --> ".concat(String.valueOf(b)));
            return b;
        }

        public static String getAndroidId(Context context) {
            String str;
            if (TextUtils.isEmpty(a.f6315a)) {
                if (context == null) {
                    Logger.w("Baseinfo.DeviceInfo", "context is null");
                    str = "";
                    jad_an.jad_an(str, "getAndroidId() --> ", CoreInfo.TAG);
                    return str;
                }
                a.f6315a = com.jd.ad.sdk.jad_lo.jad_bo.jad_an(Settings.Secure.getString(context.getContentResolver(), SocializeProtocolConstants.PROTOCOL_KEY_ANDROID_ID));
            }
            str = a.f6315a;
            jad_an.jad_an(str, "getAndroidId() --> ", CoreInfo.TAG);
            return str;
        }

        public static String getAndroidIdForDeviceFinger(Context context) {
            String str;
            if (TextUtils.isEmpty(a.b)) {
                String str2 = "";
                if (context != null) {
                    try {
                        if (Build.VERSION.SDK_INT < 28) {
                            str = com.jd.ad.sdk.jad_dq.jad_an.jad_an(context, SocializeProtocolConstants.PROTOCOL_KEY_ANDROID_ID);
                            try {
                                if (TextUtils.isEmpty(str)) {
                                    str = com.jd.ad.sdk.jad_dq.jad_an.jad_bo(context, SocializeProtocolConstants.PROTOCOL_KEY_ANDROID_ID);
                                }
                            } catch (Throwable unused) {
                            }
                        } else {
                            str = "";
                        }
                        str.equals("");
                        if (str.equals("")) {
                            str2 = Settings.Secure.getString(context.getContentResolver(), SocializeProtocolConstants.PROTOCOL_KEY_ANDROID_ID);
                        }
                        str2 = str;
                    } catch (Throwable unused2) {
                    }
                }
                a.b = com.jd.ad.sdk.jad_lo.jad_bo.jad_an(str2);
            }
            String str3 = a.b;
            jad_an.jad_an(str3, "getAndroidIdForDeviceFinger() --> ", CoreInfo.TAG);
            return str3;
        }

        public static long getAvailableInternalMemorySize(Context context) {
            long j;
            try {
                StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
                j = statFs.getAvailableBlocks() * statFs.getBlockSize();
            } catch (Exception unused) {
                j = 0;
            }
            Logger.debugWithStackTrace(CoreInfo.TAG, "getAvailableInternalMemorySize() --> ".concat(String.valueOf(j)));
            return j;
        }

        public static int getBatteryLevel(Context context) {
            int i = -1;
            if (context != null) {
                try {
                    i = context.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED")).getIntExtra("level", -1);
                } catch (Throwable unused) {
                }
            }
            Logger.debugWithStackTrace(CoreInfo.TAG, "getBatteryLevel() --> ".concat(String.valueOf(i)));
            return i;
        }

        public static int getBatteryPlugged(Context context) {
            int i = -1;
            if (context != null) {
                try {
                    i = context.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED")).getIntExtra("plugged", -1);
                } catch (Throwable unused) {
                }
            }
            Logger.debugWithStackTrace(CoreInfo.TAG, "getBatteryPlugged() --> ".concat(String.valueOf(i)));
            return i;
        }

        public static int getBatteryScale(Context context) {
            int i = -1;
            if (context != null) {
                try {
                    i = context.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED")).getIntExtra("scale", -1);
                } catch (Throwable unused) {
                }
            }
            Logger.debugWithStackTrace(CoreInfo.TAG, "getBatteryScale() --> ".concat(String.valueOf(i)));
            return i;
        }

        public static int getBatteryStatus(Context context) {
            int i = -1;
            if (context != null) {
                try {
                    i = context.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED")).getIntExtra("status", -1);
                } catch (Throwable unused) {
                }
            }
            Logger.debugWithStackTrace(CoreInfo.TAG, "getBatteryStatus() --> ".concat(String.valueOf(i)));
            return i;
        }

        public static String getBluetoothMac(Context context) {
            String str = "";
            try {
                BluetoothAdapter defaultAdapter = BluetoothAdapter.getDefaultAdapter();
                String address = defaultAdapter != null ? defaultAdapter.getAddress() : "";
                if (TextUtils.isEmpty(address) || TextUtils.equals(DeviceInfo.DEFAULT_MAC_ADDRESS, address)) {
                    address = Settings.Secure.getString(context.getContentResolver(), "bluetooth_address");
                }
                if (!TextUtils.isEmpty(address)) {
                    str = address;
                }
            } catch (Exception unused) {
            }
            jad_an.jad_an(str, "getBluetoothMac() --> ", CoreInfo.TAG);
            return str;
        }

        public static String getBluetoothName(Context context) {
            String str = "";
            try {
                BluetoothAdapter defaultAdapter = BluetoothAdapter.getDefaultAdapter();
                String name = defaultAdapter != null ? defaultAdapter.getName() : "";
                if (!TextUtils.isEmpty(name)) {
                    str = name;
                }
            } catch (Exception unused) {
            }
            jad_an.jad_an(str, "getBluetoothName() --> ", CoreInfo.TAG);
            return str;
        }

        public static String getBoard() {
            if (TextUtils.isEmpty(a.g)) {
                a.g = com.jd.ad.sdk.jad_lo.jad_bo.jad_an(Build.BOARD);
            }
            String str = a.g;
            jad_an.jad_an(str, "getBoard() --> ", CoreInfo.TAG);
            return str;
        }

        public static String getBoardPlatform() {
            if (TextUtils.isEmpty(a.h)) {
                a.h = com.jd.ad.sdk.jad_lo.jad_bo.jad_an(jad_hu.jad_an("ro.board.platform", ""));
            }
            String str = a.h;
            jad_an.jad_an(str, "getBoardPlatform() --> ", CoreInfo.TAG);
            return str;
        }

        public static String getBootloaderVersion() {
            if (TextUtils.isEmpty(a.l)) {
                a.l = com.jd.ad.sdk.jad_lo.jad_bo.jad_an(Build.BOOTLOADER);
            }
            String str = a.l;
            jad_an.jad_an(str, "getBootloaderVersion() --> ", CoreInfo.TAG);
            return str;
        }

        public static String getBrand() {
            if (TextUtils.isEmpty(a.e)) {
                a.e = com.jd.ad.sdk.jad_lo.jad_bo.jad_an(Build.BRAND);
            }
            String str = a.e;
            jad_an.jad_an(str, "getBrand() --> ", CoreInfo.TAG);
            return str;
        }

        public static String getCPUMaxFreq() {
            String str;
            if (TextUtils.isEmpty(a.r)) {
                String jad_an = com.jd.ad.sdk.jad_lo.jad_cp.jad_an("/sys/devices/system/cpu/cpu0/cpufreq/cpuinfo_max_freq", false);
                if (jad_an.length() == 0) {
                    str = "";
                    jad_an.jad_an(str, "getCPUMaxFreq() --> ", CoreInfo.TAG);
                    return str;
                }
                a.r = com.jd.ad.sdk.jad_lo.jad_bo.jad_an(jad_an);
            }
            str = a.r;
            jad_an.jad_an(str, "getCPUMaxFreq() --> ", CoreInfo.TAG);
            return str;
        }

        public static String getCPUNum() {
            String str;
            if (TextUtils.isEmpty(a.p)) {
                try {
                    a.p = String.valueOf(new File("/sys/devices/system/cpu/").listFiles(new com.jd.ad.sdk.jad_cp.jad_an()).length);
                } catch (Exception e) {
                    Logger.e("Baseinfo.DeviceInfo", "An exception happens when call getCPUNum()", e);
                    str = "1";
                }
            }
            str = a.p;
            jad_an.jad_an(str, "getCPUNum() --> ", CoreInfo.TAG);
            return str;
        }

        public static String getCPUSerialNo() {
            LineNumberReader lineNumberReader;
            Throwable th;
            InputStreamReader inputStreamReader;
            String str;
            if (TextUtils.isEmpty(a.o)) {
                try {
                    inputStreamReader = new InputStreamReader(Runtime.getRuntime().exec("cat /proc/cpuinfo | grep Serial").getInputStream());
                    try {
                        lineNumberReader = new LineNumberReader(inputStreamReader);
                        for (int i = 0; i < 100; i += 2) {
                            try {
                                String readLine = lineNumberReader.readLine();
                                if (readLine != null && readLine.indexOf("Serial") >= 0) {
                                    str = readLine.substring(readLine.indexOf(":") + 1).trim();
                                    break;
                                }
                            } catch (Throwable th2) {
                                try {
                                    th2.printStackTrace();
                                } catch (Throwable th3) {
                                    th = th3;
                                    try {
                                        th.printStackTrace();
                                        str = "";
                                        a.o = com.jd.ad.sdk.jad_lo.jad_bo.jad_an(str);
                                        String str2 = a.o;
                                        jad_an.jad_an(str2, "getCPUSerialNo() --> ", CoreInfo.TAG);
                                        return str2;
                                    } finally {
                                    }
                                }
                            }
                        }
                    } catch (Throwable th4) {
                        lineNumberReader = null;
                        th = th4;
                    }
                } catch (Throwable th5) {
                    lineNumberReader = null;
                    th = th5;
                    inputStreamReader = null;
                }
                str = "";
                a.o = com.jd.ad.sdk.jad_lo.jad_bo.jad_an(str);
            }
            String str22 = a.o;
            jad_an.jad_an(str22, "getCPUSerialNo() --> ", CoreInfo.TAG);
            return str22;
        }

        public static int getCellId(Context context) {
            Logger.debugWithStackTrace(CoreInfo.TAG, "getCellId() --> -1");
            return -1;
        }

        public static CellLocation getCellLocationForDeviceFinger(Context context) {
            Logger.debugWithStackTrace(CoreInfo.TAG, "getCellLocationForDeviceFinger() --> ".concat(b.m));
            return null;
        }

        /* JADX WARN: Code restructure failed: missing block: B:25:0x0040, code lost:
        
            if (r2 == null) goto L28;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public static java.lang.String getCpuCurFreq() {
            /*
                r0 = 0
                java.io.FileReader r1 = new java.io.FileReader     // Catch: java.lang.Throwable -> L2b java.lang.Exception -> L38
                java.lang.String r2 = "/sys/devices/system/cpu/cpu0/cpufreq/scaling_cur_freq"
                r1.<init>(r2)     // Catch: java.lang.Throwable -> L2b java.lang.Exception -> L38
                java.io.BufferedReader r2 = new java.io.BufferedReader     // Catch: java.lang.Throwable -> L23 java.lang.Exception -> L29
                r2.<init>(r1)     // Catch: java.lang.Throwable -> L23 java.lang.Exception -> L29
                java.lang.String r0 = r2.readLine()     // Catch: java.lang.Throwable -> L1c java.lang.Exception -> L21
                java.lang.String r0 = r0.trim()     // Catch: java.lang.Throwable -> L1c java.lang.Exception -> L21
                r1.close()     // Catch: java.io.IOException -> L18
            L18:
                r2.close()     // Catch: java.io.IOException -> L43
                goto L43
            L1c:
                r0 = move-exception
                r3 = r1
                r1 = r0
                r0 = r3
                goto L2d
            L21:
                r0 = r1
                goto L39
            L23:
                r2 = move-exception
                r3 = r2
                r2 = r0
                r0 = r1
                r1 = r3
                goto L2d
            L29:
                r2 = r0
                goto L21
            L2b:
                r1 = move-exception
                r2 = r0
            L2d:
                if (r0 == 0) goto L32
                r0.close()     // Catch: java.io.IOException -> L32
            L32:
                if (r2 == 0) goto L37
                r2.close()     // Catch: java.io.IOException -> L37
            L37:
                throw r1
            L38:
                r2 = r0
            L39:
                if (r0 == 0) goto L3e
                r0.close()     // Catch: java.io.IOException -> L3e
            L3e:
                java.lang.String r0 = ""
                if (r2 == 0) goto L43
                goto L18
            L43:
                java.lang.String r1 = "getCpuCurFreq() --> "
                java.lang.String r2 = "BaseInfo.CoreInfo"
                com.jd.ad.sdk.jad_an.jad_an.jad_an(r0, r1, r2)
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.jd.android.sdk.coreinfo.CoreInfo.Device.getCpuCurFreq():java.lang.String");
        }

        /* JADX WARN: Code restructure failed: missing block: B:22:0x004c, code lost:
        
            if (r2 == null) goto L29;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public static java.lang.String getCpuMinFreq() {
            /*
                java.lang.String r0 = com.jd.android.sdk.coreinfo.a.s
                boolean r0 = android.text.TextUtils.isEmpty(r0)
                if (r0 == 0) goto L4f
                r0 = 0
                java.io.FileReader r1 = new java.io.FileReader     // Catch: java.lang.Throwable -> L39 java.lang.Exception -> L46
                java.lang.String r2 = "/sys/devices/system/cpu/cpu0/cpufreq/cpuinfo_min_freq"
                r1.<init>(r2)     // Catch: java.lang.Throwable -> L39 java.lang.Exception -> L46
                java.io.BufferedReader r2 = new java.io.BufferedReader     // Catch: java.lang.Throwable -> L31 java.lang.Exception -> L37
                r2.<init>(r1)     // Catch: java.lang.Throwable -> L31 java.lang.Exception -> L37
                java.lang.String r0 = r2.readLine()     // Catch: java.lang.Throwable -> L2a java.lang.Exception -> L2f
                java.lang.String r0 = r0.trim()     // Catch: java.lang.Throwable -> L2a java.lang.Exception -> L2f
                java.lang.String r0 = com.jd.ad.sdk.jad_lo.jad_bo.jad_an(r0)     // Catch: java.lang.Throwable -> L2a java.lang.Exception -> L2f
                com.jd.android.sdk.coreinfo.a.s = r0     // Catch: java.lang.Throwable -> L2a java.lang.Exception -> L2f
                r1.close()     // Catch: java.io.IOException -> L26
            L26:
                r2.close()     // Catch: java.io.IOException -> L4f
                goto L4f
            L2a:
                r0 = move-exception
                r3 = r1
                r1 = r0
                r0 = r3
                goto L3b
            L2f:
                r0 = r1
                goto L47
            L31:
                r2 = move-exception
                r3 = r2
                r2 = r0
                r0 = r1
                r1 = r3
                goto L3b
            L37:
                r2 = r0
                goto L2f
            L39:
                r1 = move-exception
                r2 = r0
            L3b:
                if (r0 == 0) goto L40
                r0.close()     // Catch: java.io.IOException -> L40
            L40:
                if (r2 == 0) goto L45
                r2.close()     // Catch: java.io.IOException -> L45
            L45:
                throw r1
            L46:
                r2 = r0
            L47:
                if (r0 == 0) goto L4c
                r0.close()     // Catch: java.io.IOException -> L4c
            L4c:
                if (r2 == 0) goto L4f
                goto L26
            L4f:
                java.lang.String r0 = com.jd.android.sdk.coreinfo.a.s
                java.lang.String r1 = "getCpuMinFreq() --> "
                java.lang.String r2 = "BaseInfo.CoreInfo"
                com.jd.ad.sdk.jad_an.jad_an.jad_an(r0, r1, r2)
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.jd.android.sdk.coreinfo.CoreInfo.Device.getCpuMinFreq():java.lang.String");
        }

        /* JADX WARN: Code restructure failed: missing block: B:27:0x0046, code lost:
        
            if (r2 == null) goto L32;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public static java.lang.String getCpuName() {
            /*
                java.lang.String r0 = com.jd.android.sdk.coreinfo.a.q
                boolean r0 = android.text.TextUtils.isEmpty(r0)
                if (r0 == 0) goto L55
                r0 = 0
                java.io.FileReader r1 = new java.io.FileReader     // Catch: java.lang.Throwable -> L3c
                java.lang.String r2 = "/proc/cpuinfo"
                r1.<init>(r2)     // Catch: java.lang.Throwable -> L3c
                java.io.BufferedReader r2 = new java.io.BufferedReader     // Catch: java.lang.Throwable -> L36
                r2.<init>(r1)     // Catch: java.lang.Throwable -> L36
                java.lang.String r0 = r2.readLine()     // Catch: java.lang.Throwable -> L29
                java.lang.String r3 = ":\\s+"
                r4 = 2
                java.lang.String[] r0 = r0.split(r3, r4)     // Catch: java.lang.Throwable -> L29
                int r3 = r0.length     // Catch: java.lang.Throwable -> L29
                if (r3 < r4) goto L2b
                r3 = 1
                r0 = r0[r3]     // Catch: java.lang.Throwable -> L29
                com.jd.android.sdk.coreinfo.a.q = r0     // Catch: java.lang.Throwable -> L29
                goto L2b
            L29:
                r0 = move-exception
                goto L32
            L2b:
                r1.close()     // Catch: java.io.IOException -> L2e
            L2e:
                r2.close()     // Catch: java.io.IOException -> L55
                goto L55
            L32:
                r5 = r1
                r1 = r0
                r0 = r5
                goto L3e
            L36:
                r2 = move-exception
                r5 = r2
                r2 = r0
                r0 = r1
                r1 = r5
                goto L3e
            L3c:
                r1 = move-exception
                r2 = r0
            L3e:
                r1.printStackTrace()     // Catch: java.lang.Throwable -> L49
                if (r0 == 0) goto L46
                r0.close()     // Catch: java.io.IOException -> L46
            L46:
                if (r2 == 0) goto L55
                goto L2e
            L49:
                r1 = move-exception
                if (r0 == 0) goto L4f
                r0.close()     // Catch: java.io.IOException -> L4f
            L4f:
                if (r2 == 0) goto L54
                r2.close()     // Catch: java.io.IOException -> L54
            L54:
                throw r1
            L55:
                java.lang.String r0 = com.jd.android.sdk.coreinfo.a.q
                java.lang.String r1 = "getCpuName() --> "
                java.lang.String r2 = "BaseInfo.CoreInfo"
                com.jd.ad.sdk.jad_an.jad_an.jad_an(r0, r1, r2)
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.jd.android.sdk.coreinfo.CoreInfo.Device.getCpuName():java.lang.String");
        }

        public static float getDensity(Context context) {
            DisplayMetrics g = a.g(context);
            float f = g == null ? 1.0f : g.density;
            Logger.debugWithStackTrace(CoreInfo.TAG, "getDensity() --> ".concat(String.valueOf(f)));
            return f;
        }

        public static String getDensityDpi(Context context) {
            String valueOf = String.valueOf(getDensityDpiInt(context));
            Logger.d(CoreInfo.TAG, "getDensityDpi() --> ".concat(String.valueOf(valueOf)));
            return valueOf;
        }

        public static int getDensityDpiInt(Context context) {
            DisplayMetrics g = a.g(context);
            int i = g == null ? 160 : g.densityDpi;
            Logger.debugWithStackTrace(CoreInfo.TAG, "getDensityDpiInt() --> ".concat(String.valueOf(i)));
            return i;
        }

        public static String getDeviceId(Context context) {
            Logger.debugWithStackTrace(CoreInfo.TAG, "getDeviceId() --> ".concat(""));
            return "";
        }

        public static String getDeviceIdForDeviceFinger(Context context) {
            Logger.debugWithStackTrace(CoreInfo.TAG, "getDeviceIdForDeviceFinger() --> ".concat(""));
            return "";
        }

        public static String getDeviceName() {
            jad_bo jad_boVar = CoreInfo.sensitiveApi;
            String jad_an = jad_boVar != null ? jad_boVar.jad_an() : "";
            jad_an.jad_an(jad_an, "getDeviceName() --> ", CoreInfo.TAG);
            return jad_an;
        }

        public static String getDisplayMetrics(Context context) {
            String str;
            DisplayMetrics g = a.g(context);
            if (g == null) {
                str = "";
            } else {
                str = g.widthPixels + "*" + g.heightPixels;
            }
            jad_an.jad_an(str, "getDisplayMetrics() --> ", CoreInfo.TAG);
            return str;
        }

        public static DisplayMetrics getDisplayMetricsObject(Context context) {
            DisplayMetrics g = a.g(context);
            Logger.debugWithStackTrace(CoreInfo.TAG, "getDisplayMetricsObject() --> ".concat(String.valueOf(g)));
            return g;
        }

        public static String getDisplayMetricsWithNavigationBar(Context context) {
            String jad_anVar = com.jd.ad.sdk.jad_dq.jad_bo.jad_an(context).toString();
            jad_an.jad_an(jad_anVar, "getDisplayMetricsWithNavigationBar() --> ", CoreInfo.TAG);
            return jad_anVar;
        }

        public static long getExternalStorageSize() {
            long j = 0;
            if (a.v <= 0) {
                try {
                    a.v = a.a(Environment.getExternalStorageDirectory().getPath());
                } catch (Exception e) {
                    Logger.e("Baseinfo.DeviceInfo", "An exception happens when call getExternalStorageSize()", e);
                }
            }
            j = a.v;
            Logger.debugWithStackTrace(CoreInfo.TAG, "getExternalStorageSize() --> ".concat(String.valueOf(j)));
            return j;
        }

        public static int getGateway(Context context) {
            DhcpInfo dhcpInfo;
            int i = 0;
            try {
                WifiManager wifiManager = (WifiManager) context.getApplicationContext().getSystemService(NetworkUtil.NETWORK_TYPE_WIFI);
                if (wifiManager != null && (dhcpInfo = wifiManager.getDhcpInfo()) != null) {
                    i = dhcpInfo.gateway;
                }
            } catch (Throwable unused) {
            }
            Logger.debugWithStackTrace(CoreInfo.TAG, "getGateway() --> ".concat(String.valueOf(i)));
            return i;
        }

        public static String getHardwareName() {
            if (TextUtils.isEmpty(a.k)) {
                a.k = com.jd.ad.sdk.jad_lo.jad_bo.jad_an(Build.HARDWARE);
            }
            String str = a.k;
            jad_an.jad_an(str, "getHardwareName() --> ", CoreInfo.TAG);
            return str;
        }

        public static String getHardwareSerialNo() {
            jad_bo jad_boVar = CoreInfo.sensitiveApi;
            String jad_bo = jad_boVar != null ? jad_boVar.jad_bo() : "";
            jad_an.jad_an(jad_bo, "getHardwareSerialNo() --> ", CoreInfo.TAG);
            return jad_bo;
        }

        public static String getHostName() {
            if (TextUtils.isEmpty(a.m)) {
                a.m = com.jd.ad.sdk.jad_lo.jad_bo.jad_an(Build.HOST);
            }
            String str = a.m;
            jad_an.jad_an(str, "getHostName() --> ", CoreInfo.TAG);
            return str;
        }

        public static String getIpAddressFromWifiInfo(Context context) {
            WifiInfo f;
            String str = "";
            if (context == null) {
                Logger.e("Baseinfo.DeviceInfo", "getIpAddressFromWifiInfo context is null");
            } else {
                NetworkInfo networkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getNetworkInfo(1);
                if (networkInfo != null && networkInfo.isConnected() && (f = a.f(context)) != null) {
                    int ipAddress = f.getIpAddress();
                    str = (ipAddress & 255) + FileUtil.FILE_EXTENSION_SEPARATOR + ((ipAddress >> 8) & 255) + FileUtil.FILE_EXTENSION_SEPARATOR + ((ipAddress >> 16) & 255) + FileUtil.FILE_EXTENSION_SEPARATOR + ((ipAddress >> 24) & 255);
                }
            }
            jad_an.jad_an(str, "getIpAddressFromWifiInfo() --> ", CoreInfo.TAG);
            return str;
        }

        public static String getLinuxVersion() {
            String str;
            if (TextUtils.isEmpty(a.n)) {
                try {
                    str = com.jd.ad.sdk.jad_lo.jad_cp.jad_an("/proc/version", false);
                    try {
                        if (TextUtils.isEmpty(str)) {
                            str = com.jd.ad.sdk.jad_lo.jad_an.jad_an("uname -a");
                        }
                    } catch (Throwable unused) {
                    }
                } catch (Throwable unused2) {
                    str = "";
                }
                a.n = com.jd.ad.sdk.jad_lo.jad_bo.jad_an(str);
            }
            String str2 = a.n;
            jad_an.jad_an(str2, "getLinuxVersion() --> ", CoreInfo.TAG);
            return str2;
        }

        public static String getManufacture() {
            if (TextUtils.isEmpty(a.d)) {
                a.d = com.jd.ad.sdk.jad_lo.jad_bo.jad_an(Build.MANUFACTURER);
            }
            String str = a.d;
            jad_an.jad_an(str, "getManufacture() --> ", CoreInfo.TAG);
            return str;
        }

        public static long getMemAvailSize(Context context) {
            long j = 0;
            if (context == null) {
                Logger.w("Baseinfo.DeviceInfo", "context is null");
            } else {
                try {
                    ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
                    ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
                    activityManager.getMemoryInfo(memoryInfo);
                    j = memoryInfo.availMem >> 10;
                } catch (Exception e) {
                    Logger.e("Baseinfo.DeviceInfo", "An exception happens when call getMemAvailSize()", e);
                }
            }
            Logger.debugWithStackTrace(CoreInfo.TAG, "getMemAvailSize() --> ".concat(String.valueOf(j)));
            return j;
        }

        /* JADX WARN: Code restructure failed: missing block: B:10:0x003a, code lost:
        
            if (r3 == null) goto L21;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public static java.lang.String[] getMemInfo() {
            /*
                r0 = 3
                java.lang.String[] r1 = new java.lang.String[r0]
                r2 = 0
                java.lang.String r3 = ""
                r1[r2] = r3
                r4 = 1
                r1[r4] = r3
                r4 = 2
                r1[r4] = r3
                r3 = 0
                java.io.FileReader r4 = new java.io.FileReader     // Catch: java.lang.Throwable -> L34 java.io.IOException -> L37 java.io.FileNotFoundException -> L3a
                java.lang.String r5 = "/proc/meminfo"
                r4.<init>(r5)     // Catch: java.lang.Throwable -> L34 java.io.IOException -> L37 java.io.FileNotFoundException -> L3a
                java.io.BufferedReader r5 = new java.io.BufferedReader     // Catch: java.lang.Throwable -> L34 java.io.IOException -> L37 java.io.FileNotFoundException -> L3a
                r6 = 8192(0x2000, float:1.148E-41)
                r5.<init>(r4, r6)     // Catch: java.lang.Throwable -> L34 java.io.IOException -> L37 java.io.FileNotFoundException -> L3a
            L1d:
                if (r2 >= r0) goto L2e
                java.lang.String r3 = r5.readLine()     // Catch: java.lang.Throwable -> L28 java.io.IOException -> L2a java.io.FileNotFoundException -> L2c
                r1[r2] = r3     // Catch: java.lang.Throwable -> L28 java.io.IOException -> L2a java.io.FileNotFoundException -> L2c
                int r2 = r2 + 1
                goto L1d
            L28:
                r3 = r5
                goto L34
            L2a:
                r3 = r5
                goto L37
            L2c:
                r3 = r5
                goto L3a
            L2e:
                r5.close()     // Catch: java.io.IOException -> L32
                goto L43
            L32:
                r0 = move-exception
                goto L40
            L34:
                if (r3 == 0) goto L43
                goto L3c
            L37:
                if (r3 == 0) goto L43
                goto L3c
            L3a:
                if (r3 == 0) goto L43
            L3c:
                r3.close()     // Catch: java.io.IOException -> L32
                goto L43
            L40:
                r0.printStackTrace()
            L43:
                java.lang.String r0 = java.lang.String.valueOf(r1)
                java.lang.String r2 = "getMemInfo() --> "
                java.lang.String r0 = r2.concat(r0)
                java.lang.String r2 = "BaseInfo.CoreInfo"
                com.jd.android.sdk.coreinfo.util.Logger.debugWithStackTrace(r2, r0)
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.jd.android.sdk.coreinfo.CoreInfo.Device.getMemInfo():java.lang.String[]");
        }

        public static long getMemState(Context context) {
            long j;
            BufferedReader bufferedReader = null;
            String str = null;
            BufferedReader bufferedReader2 = null;
            try {
                BufferedReader bufferedReader3 = new BufferedReader(new InputStreamReader(new FileInputStream(new File("/proc/meminfo"))), 1024);
                String str2 = null;
                while (true) {
                    try {
                        String readLine = bufferedReader3.readLine();
                        if (readLine != null) {
                            if (readLine.startsWith("MemTotal")) {
                                str = readLine;
                            } else if (readLine.startsWith("MemFree")) {
                                str2 = readLine;
                            }
                            if (str != null && str2 != null) {
                                break;
                            }
                        } else {
                            break;
                        }
                    } catch (Exception unused) {
                        bufferedReader2 = bufferedReader3;
                        if (bufferedReader2 != null) {
                            try {
                                bufferedReader2.close();
                            } catch (IOException unused2) {
                            }
                        }
                        j = 0;
                        Logger.debugWithStackTrace(CoreInfo.TAG, "getMemState() --> ".concat(String.valueOf(j)));
                        return j;
                    } catch (Throwable th) {
                        th = th;
                        bufferedReader = bufferedReader3;
                        if (bufferedReader != null) {
                            try {
                                bufferedReader.close();
                            } catch (IOException unused3) {
                            }
                        }
                        throw th;
                    }
                }
                long b = a.b(str);
                long b2 = a.b(str2);
                ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
                ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
                activityManager.getMemoryInfo(memoryInfo);
                j = new long[]{b, b2, memoryInfo.availMem}[0];
                try {
                    bufferedReader3.close();
                } catch (IOException unused4) {
                }
            } catch (Exception unused5) {
            } catch (Throwable th2) {
                th = th2;
            }
            Logger.debugWithStackTrace(CoreInfo.TAG, "getMemState() --> ".concat(String.valueOf(j)));
            return j;
        }

        public static long getMemTotalSize(Context context) {
            long j = 0;
            if (a.t <= 0) {
                if (context == null) {
                    Logger.w("Baseinfo.DeviceInfo", "context is null");
                } else {
                    try {
                        ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
                        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
                        activityManager.getMemoryInfo(memoryInfo);
                        a.t = memoryInfo.totalMem >> 10;
                    } catch (Exception e) {
                        Logger.e("Baseinfo.DeviceInfo", "An exception happens when call getMemTotalSize()", e);
                    }
                }
                Logger.debugWithStackTrace(CoreInfo.TAG, "getMemTotalSize() --> ".concat(String.valueOf(j)));
                return j;
            }
            j = a.t;
            Logger.debugWithStackTrace(CoreInfo.TAG, "getMemTotalSize() --> ".concat(String.valueOf(j)));
            return j;
        }

        public static String getModel() {
            if (TextUtils.isEmpty(a.f)) {
                if (TextUtils.isEmpty(a.e)) {
                    a.e = com.jd.ad.sdk.jad_lo.jad_bo.jad_an(Build.BRAND);
                }
                if ("xiaomi".equalsIgnoreCase(a.e)) {
                    a.f = jad_hu.jad_an("ro.product.marketname", "");
                }
                if (TextUtils.isEmpty(a.f)) {
                    a.f = com.jd.ad.sdk.jad_lo.jad_bo.jad_an(Build.MODEL);
                }
            }
            String str = a.f;
            jad_an.jad_an(str, "getModel() --> ", CoreInfo.TAG);
            return str;
        }

        /* JADX WARN: Code restructure failed: missing block: B:30:0x0068, code lost:
        
            if (android.text.TextUtils.isEmpty(r0) == false) goto L25;
         */
        @java.lang.Deprecated
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public static java.lang.String getNetAddressInfo() {
            /*
                java.lang.StringBuffer r0 = new java.lang.StringBuffer     // Catch: java.lang.Throwable -> L6b
                r0.<init>()     // Catch: java.lang.Throwable -> L6b
                java.util.ArrayList r1 = com.jd.android.sdk.coreinfo.a.c()     // Catch: java.lang.Throwable -> L6b
                if (r1 == 0) goto L60
                java.util.Iterator r1 = r1.iterator()     // Catch: java.lang.Throwable -> L6b
            Lf:
                boolean r2 = r1.hasNext()     // Catch: java.lang.Throwable -> L6b
                if (r2 == 0) goto L60
                java.lang.Object r2 = r1.next()     // Catch: java.lang.Throwable -> L6b
                java.net.NetworkInterface r2 = (java.net.NetworkInterface) r2     // Catch: java.lang.Throwable -> L6b
                java.util.Enumeration r2 = r2.getInetAddresses()     // Catch: java.lang.Throwable -> L6b
            L1f:
                boolean r3 = r2.hasMoreElements()     // Catch: java.lang.Throwable -> L6b
                if (r3 == 0) goto Lf
                java.lang.Object r3 = r2.nextElement()     // Catch: java.lang.Throwable -> L6b
                java.net.InetAddress r3 = (java.net.InetAddress) r3     // Catch: java.lang.Throwable -> L6b
                boolean r4 = r3.isLoopbackAddress()     // Catch: java.lang.Throwable -> L6b
                if (r4 != 0) goto L1f
                java.lang.String r4 = r3.getHostAddress()     // Catch: java.lang.Throwable -> L6b
                boolean r5 = android.text.TextUtils.isEmpty(r4)     // Catch: java.lang.Throwable -> L6b
                if (r5 != 0) goto L1f
                boolean r3 = r3 instanceof java.net.Inet4Address     // Catch: java.lang.Throwable -> L6b
                if (r3 == 0) goto L50
                java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L6b
                r3.<init>()     // Catch: java.lang.Throwable -> L6b
                r3.append(r4)     // Catch: java.lang.Throwable -> L6b
                java.lang.String r4 = "%ipv4"
                r3.append(r4)     // Catch: java.lang.Throwable -> L6b
                java.lang.String r4 = r3.toString()     // Catch: java.lang.Throwable -> L6b
            L50:
                int r3 = r0.length()     // Catch: java.lang.Throwable -> L6b
                if (r3 != 0) goto L5a
            L56:
                r0.append(r4)     // Catch: java.lang.Throwable -> L6b
                goto L1f
            L5a:
                java.lang.String r3 = ", "
                r0.append(r3)     // Catch: java.lang.Throwable -> L6b
                goto L56
            L60:
                java.lang.String r0 = r0.toString()     // Catch: java.lang.Throwable -> L6b
                boolean r1 = android.text.TextUtils.isEmpty(r0)     // Catch: java.lang.Throwable -> L6b
                if (r1 != 0) goto L6b
                goto L6d
            L6b:
                java.lang.String r0 = ""
            L6d:
                java.lang.String r1 = "getNetAddressInfo() --> "
                java.lang.String r2 = "BaseInfo.CoreInfo"
                com.jd.ad.sdk.jad_an.jad_an.jad_an(r0, r1, r2)
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.jd.android.sdk.coreinfo.CoreInfo.Device.getNetAddressInfo():java.lang.String");
        }

        public static String[][] getNetAddresses() {
            String[][] strArr;
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            try {
                ArrayList<NetworkInterface> c = a.c();
                if (c != null) {
                    Iterator<NetworkInterface> it = c.iterator();
                    while (it.hasNext()) {
                        Enumeration<InetAddress> inetAddresses = it.next().getInetAddresses();
                        while (inetAddresses.hasMoreElements()) {
                            InetAddress nextElement = inetAddresses.nextElement();
                            if (!nextElement.isLoopbackAddress()) {
                                String hostAddress = nextElement.getHostAddress();
                                if (!TextUtils.isEmpty(hostAddress)) {
                                    if (nextElement instanceof Inet4Address) {
                                        arrayList.add(hostAddress);
                                    } else if (nextElement instanceof Inet6Address) {
                                        arrayList2.add(hostAddress);
                                    }
                                }
                            }
                        }
                    }
                }
                strArr = new String[][]{(String[]) arrayList.toArray(new String[arrayList.size()]), (String[]) arrayList2.toArray(new String[arrayList2.size()])};
            } catch (Throwable unused) {
                strArr = (String[][]) Array.newInstance((Class<?>) String.class, 0, 0);
            }
            Logger.debugWithStackTrace(CoreInfo.TAG, "getNetAddresses() --> ".concat(String.valueOf(strArr)));
            return strArr;
        }

        public static List<String> getNetAddressesForIPv4() {
            ArrayList arrayList = new ArrayList();
            try {
                ArrayList<NetworkInterface> c = a.c();
                if (c != null) {
                    Iterator<NetworkInterface> it = c.iterator();
                    while (it.hasNext()) {
                        Enumeration<InetAddress> inetAddresses = it.next().getInetAddresses();
                        while (inetAddresses.hasMoreElements()) {
                            InetAddress nextElement = inetAddresses.nextElement();
                            if (!nextElement.isLoopbackAddress()) {
                                String hostAddress = nextElement.getHostAddress();
                                if (!TextUtils.isEmpty(hostAddress) && (nextElement instanceof Inet4Address)) {
                                    arrayList.add(hostAddress);
                                }
                            }
                        }
                    }
                }
            } catch (Throwable unused) {
                arrayList = new ArrayList();
            }
            Logger.debugWithStackTrace(CoreInfo.TAG, "getNetAddressesForIPv4() --> ".concat(String.valueOf(arrayList)));
            return arrayList;
        }

        public static List<String> getNetAddressesForIPv6() {
            ArrayList arrayList = new ArrayList();
            try {
                ArrayList<NetworkInterface> c = a.c();
                if (c != null) {
                    Iterator<NetworkInterface> it = c.iterator();
                    while (it.hasNext()) {
                        Enumeration<InetAddress> inetAddresses = it.next().getInetAddresses();
                        while (inetAddresses.hasMoreElements()) {
                            InetAddress nextElement = inetAddresses.nextElement();
                            if (!nextElement.isLoopbackAddress()) {
                                String hostAddress = nextElement.getHostAddress();
                                if (!TextUtils.isEmpty(hostAddress) && (nextElement instanceof Inet6Address)) {
                                    arrayList.add(hostAddress);
                                }
                            }
                        }
                    }
                }
            } catch (Throwable unused) {
                arrayList = new ArrayList();
            }
            Logger.debugWithStackTrace(CoreInfo.TAG, "getNetAddressesForIPv6() --> ".concat(String.valueOf(arrayList)));
            return arrayList;
        }

        public static int getNetmask(Context context) {
            DhcpInfo dhcpInfo;
            int i = 0;
            try {
                WifiManager wifiManager = (WifiManager) context.getApplicationContext().getSystemService(NetworkUtil.NETWORK_TYPE_WIFI);
                if (wifiManager != null && (dhcpInfo = wifiManager.getDhcpInfo()) != null) {
                    i = dhcpInfo.netmask;
                }
            } catch (Throwable unused) {
            }
            Logger.debugWithStackTrace(CoreInfo.TAG, "getNetmask() --> ".concat(String.valueOf(i)));
            return i;
        }

        public static String getNetworkISO(Context context) {
            String str = "";
            try {
                String networkCountryIso = ((TelephonyManager) context.getSystemService("phone")).getNetworkCountryIso();
                if (!TextUtils.isEmpty(networkCountryIso)) {
                    str = networkCountryIso;
                }
            } catch (Exception unused) {
            }
            jad_an.jad_an(str, "getNetworkISO() --> ", CoreInfo.TAG);
            return str;
        }

        public static ArrayList<NetworkInterface> getNetworkInterfaces() {
            ArrayList<NetworkInterface> list = Collections.list(NetworkInterface.getNetworkInterfaces());
            Logger.debugWithStackTrace(CoreInfo.TAG, "getNetworkInterfaces() --> ".concat(String.valueOf(list)));
            return list;
        }

        public static String getNetworkOperator(Context context) {
            String str;
            try {
                str = com.jd.ad.sdk.jad_lo.jad_bo.jad_an(((TelephonyManager) context.getSystemService("phone")).getNetworkOperator());
            } catch (Exception unused) {
                str = "";
            }
            jad_an.jad_an(str, "getNetworkOperator() --> ", CoreInfo.TAG);
            return str;
        }

        public static String getNetworkOperatorName(Context context) {
            String str;
            try {
                str = com.jd.ad.sdk.jad_lo.jad_bo.jad_an(((TelephonyManager) context.getSystemService("phone")).getNetworkOperatorName());
            } catch (Exception unused) {
                str = "";
            }
            jad_an.jad_an(str, "getNetworkOperatorName() --> ", CoreInfo.TAG);
            return str;
        }

        public static String getNetworkType(Context context) {
            String j = a.j(context);
            Logger.debugWithStackTrace(CoreInfo.TAG, "getNetworkType() --> ".concat(j));
            return j;
        }

        public static String getNetworkTypeForDeviceFinger(Context context) {
            NetworkInfo activeNetworkInfo;
            String str = "";
            if (context != null) {
                try {
                    ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
                    if (connectivityManager != null && (activeNetworkInfo = connectivityManager.getActiveNetworkInfo()) != null && activeNetworkInfo.isConnected()) {
                        str = activeNetworkInfo.getSubtypeName();
                        String typeName = activeNetworkInfo.getTypeName();
                        if (activeNetworkInfo.getType() == 1) {
                            str = typeName;
                        }
                    }
                } catch (Throwable unused) {
                }
            }
            jad_an.jad_an(str, "getNetworkTypeForDeviceFinger() --> ", CoreInfo.TAG);
            return str;
        }

        public static int getNetworkTypeInt(Context context) {
            jad_bo jad_boVar = CoreInfo.sensitiveApi;
            int jad_an = jad_boVar != null ? jad_boVar.jad_an(context) : 0;
            Logger.debugWithStackTrace(CoreInfo.TAG, "getNetworkTypeInt() --> ".concat(String.valueOf(jad_an)));
            return jad_an;
        }

        public static String getProductName() {
            if (TextUtils.isEmpty(a.c)) {
                a.c = com.jd.ad.sdk.jad_lo.jad_bo.jad_an(Build.PRODUCT);
            }
            String str = a.c;
            jad_an.jad_an(str, "getProductName() --> ", CoreInfo.TAG);
            return str;
        }

        public static String getRadioVersion() {
            if (TextUtils.isEmpty(a.j)) {
                a.j = com.jd.ad.sdk.jad_lo.jad_bo.jad_an(Build.getRadioVersion());
            }
            String str = a.j;
            jad_an.jad_an(str, "getRadioVersion() --> ", CoreInfo.TAG);
            return str;
        }

        public static ScreenSize getRealScreenSize(Context context) {
            jad_bo.jad_an jad_an = com.jd.ad.sdk.jad_dq.jad_bo.jad_an(context);
            ScreenSize screenSize = new ScreenSize(jad_an.jad_an, jad_an.jad_bo);
            Logger.debugWithStackTrace(CoreInfo.TAG, "getRealScreenSize() --> ".concat(String.valueOf(screenSize)));
            return screenSize;
        }

        public static long getRomSize() {
            long j = 0;
            if (a.u <= 0) {
                try {
                    a.u = a.a(Environment.getDataDirectory().getPath());
                } catch (Exception e) {
                    Logger.e("Baseinfo.DeviceInfo", "An exception happens when call getRomSize()", e);
                }
            }
            j = a.u;
            Logger.debugWithStackTrace(CoreInfo.TAG, "getRomSize() --> ".concat(String.valueOf(j)));
            return j;
        }

        public static String getSDCardId() {
            String jad_an = com.jd.ad.sdk.jad_lo.jad_bo.jad_an(com.jd.ad.sdk.jad_lo.jad_cp.jad_an("/sys/block/mmcblk0/device/cid", false));
            jad_an.jad_an(jad_an, "getSDCardId() --> ", CoreInfo.TAG);
            return jad_an;
        }

        public static float getScaledDensity(Context context) {
            DisplayMetrics g = a.g(context);
            float f = g == null ? 1.0f : g.scaledDensity;
            Logger.debugWithStackTrace(CoreInfo.TAG, "getScaledDensity() --> ".concat(String.valueOf(f)));
            return f;
        }

        public static int getScreenHeight(Context context) {
            DisplayMetrics g = a.g(context);
            int i = g == null ? 320 : g.heightPixels;
            Logger.debugWithStackTrace(CoreInfo.TAG, "getScreenHeight() --> ".concat(String.valueOf(i)));
            return i;
        }

        public static int getScreenHeight2() {
            DisplayMetrics displayMetrics;
            try {
                displayMetrics = Resources.getSystem().getDisplayMetrics();
            } catch (Exception e) {
                Logger.e("Baseinfo.DeviceInfo", "An exception happends when call getSystemDisplayMetricsObject()", e);
                displayMetrics = null;
            }
            int i = displayMetrics == null ? 320 : displayMetrics.heightPixels;
            Logger.debugWithStackTrace(CoreInfo.TAG, "getScreenHeight2() --> ".concat(String.valueOf(i)));
            return i;
        }

        public static int getScreenWidth(Context context) {
            DisplayMetrics g = a.g(context);
            int i = g == null ? 240 : g.widthPixels;
            Logger.debugWithStackTrace(CoreInfo.TAG, "getScreenWidth() --> ".concat(String.valueOf(i)));
            return i;
        }

        public static int getScreenWidth2() {
            DisplayMetrics displayMetrics;
            try {
                displayMetrics = Resources.getSystem().getDisplayMetrics();
            } catch (Exception e) {
                Logger.e("Baseinfo.DeviceInfo", "An exception happends when call getSystemDisplayMetricsObject()", e);
                displayMetrics = null;
            }
            int i = displayMetrics == null ? 240 : displayMetrics.widthPixels;
            Logger.debugWithStackTrace(CoreInfo.TAG, "getScreenWidth2() --> ".concat(String.valueOf(i)));
            return i;
        }

        public static List<Sensor> getSensorList(Context context) {
            List<Sensor> sensorList = ((SensorManager) context.getSystemService(bm.ac)).getSensorList(-1);
            Logger.debugWithStackTrace(CoreInfo.TAG, "getSensorList() --> ".concat(String.valueOf(sensorList)));
            return sensorList;
        }

        public static String getSimCountryIso(Context context) {
            String str = "";
            if (context != null) {
                try {
                    TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
                    if (telephonyManager != null) {
                        str = com.jd.ad.sdk.jad_lo.jad_bo.jad_an(telephonyManager.getSimCountryIso());
                    }
                } catch (Throwable unused) {
                }
            }
            jad_an.jad_an(str, "getSimCountryIso() --> ", CoreInfo.TAG);
            return str;
        }

        public static String getSimOperator(Context context) {
            String str;
            String str2 = "";
            if (context != null) {
                try {
                    str2 = com.jd.ad.sdk.jad_lo.jad_bo.jad_an(((TelephonyManager) context.getSystemService("phone")).getSimOperator());
                } catch (Throwable th) {
                    str = "DeviceInfo.getSimOperator() exception: " + th.getMessage();
                }
                jad_an.jad_an(str2, "getSimOperator() --> ", CoreInfo.TAG);
                return str2;
            }
            str = "context is null";
            Logger.w("Baseinfo.DeviceInfo", str);
            jad_an.jad_an(str2, "getSimOperator() --> ", CoreInfo.TAG);
            return str2;
        }

        public static String getSimOperatorName(Context context) {
            String str = "";
            if (context != null) {
                try {
                    TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
                    if (telephonyManager != null) {
                        str = com.jd.ad.sdk.jad_lo.jad_bo.jad_an(telephonyManager.getSimOperatorName());
                    }
                } catch (Throwable unused) {
                }
            }
            jad_an.jad_an(str, "getSimOperatorName() --> ", CoreInfo.TAG);
            return str;
        }

        public static String getSimSerialNo(Context context) {
            com.jd.ad.sdk.jad_an.jad_bo jad_boVar = CoreInfo.sensitiveApi;
            String jad_cp = jad_boVar != null ? jad_boVar.jad_cp(context) : "";
            jad_an.jad_an(jad_cp, "getSimSerialNo() --> ", CoreInfo.TAG);
            return jad_cp;
        }

        public static String getSubscriberId(Context context) {
            Logger.debugWithStackTrace(CoreInfo.TAG, "getSubscriberId() --> ".concat(""));
            return "";
        }

        public static String getSubscriberIdForDeviceFinger(Context context) {
            Logger.debugWithStackTrace(CoreInfo.TAG, "getSubscriberIdForDeviceFinger() --> ".concat(""));
            return "";
        }

        public static String[] getSuppportedABIs() {
            String[] strArr = a.i;
            if (strArr == null || strArr.length == 0) {
                a.i = Build.SUPPORTED_ABIS;
            }
            String[] strArr2 = a.i;
            Logger.debugWithStackTrace(CoreInfo.TAG, "getSuppportedABIs() --> ".concat(String.valueOf(strArr2)));
            return strArr2;
        }

        public static String getUserAgent(Context context) {
            String jad_an = com.jd.ad.sdk.jad_dq.jad_dq.jad_an(context, 1000L);
            jad_an.jad_an(jad_an, "getUserAgent() --> ", CoreInfo.TAG);
            return jad_an;
        }

        /* JADX WARN: Code restructure failed: missing block: B:6:0x0016, code lost:
        
            if (com.zjwh.android_wh_physicalfitness.utils.DeviceInfo.DEFAULT_MAC_ADDRESS.equals(r2) == false) goto L9;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public static java.lang.String getWifiBSSID(android.content.Context r2) {
            /*
                android.net.wifi.WifiInfo r2 = com.jd.android.sdk.coreinfo.a.f(r2)
                if (r2 == 0) goto L18
                java.lang.String r2 = r2.getBSSID()
                boolean r0 = android.text.TextUtils.isEmpty(r2)
                if (r0 != 0) goto L18
                java.lang.String r0 = "02:00:00:00:00:00"
                boolean r0 = r0.equals(r2)
                if (r0 == 0) goto L1a
            L18:
                java.lang.String r2 = ""
            L1a:
                java.lang.String r0 = "getWifiBSSID() --> "
                java.lang.String r1 = "BaseInfo.CoreInfo"
                com.jd.ad.sdk.jad_an.jad_an.jad_an(r2, r0, r1)
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: com.jd.android.sdk.coreinfo.CoreInfo.Device.getWifiBSSID(android.content.Context):java.lang.String");
        }

        public static List<String> getWifiBSSIDList(Context context) {
            List<String> c = a.c(context);
            Logger.debugWithStackTrace(CoreInfo.TAG, "getWifiBSSIDList() --> ".concat(String.valueOf(c)));
            return c;
        }

        public static Map<String, String> getWifiBssidAndSsidMap(Context context) {
            HashMap hashMap = new HashMap();
            List<ScanResult> i = a.i(context);
            if (i != null && !i.isEmpty()) {
                for (ScanResult scanResult : i) {
                    hashMap.put(scanResult.BSSID, scanResult.SSID);
                }
            }
            Logger.debugWithStackTrace(CoreInfo.TAG, "getWifiBssidAndSsidMap() --> ".concat(String.valueOf(hashMap)));
            return hashMap;
        }

        public static WifiInfo getWifiInfo(Context context) {
            WifiInfo a2 = a.a(context);
            Logger.debugWithStackTrace(CoreInfo.TAG, "getWifiInfo() --> ".concat(String.valueOf(a2)));
            if (!Logger.printStack) {
                Logger.d(CoreInfo.TAG, Logger.getStackTrace());
            }
            return a2;
        }

        public static int getWifiLinkSpeed(Context context) {
            WifiInfo f = a.f(context);
            int linkSpeed = f != null ? f.getLinkSpeed() : -1;
            Logger.debugWithStackTrace(CoreInfo.TAG, "getWifiLinkSpeed() --> ".concat(String.valueOf(linkSpeed)));
            return linkSpeed;
        }

        public static List<String> getWifiList(Context context) {
            List<String> c = a.c(context);
            Logger.debugWithStackTrace(CoreInfo.TAG, "getWifiList() --> ".concat(String.valueOf(c)));
            return c;
        }

        @Deprecated
        public static String getWifiMacAddress(Context context) {
            com.jd.ad.sdk.jad_an.jad_bo jad_boVar = CoreInfo.sensitiveApi;
            return jad_boVar != null ? jad_boVar.jad_bo(context) : "";
        }

        @Deprecated
        public static String getWifiMacAddressForDeviceFinger(Context context) {
            return "";
        }

        @Deprecated
        public static String getWifiMacAddressOver23() {
            com.jd.ad.sdk.jad_an.jad_bo jad_boVar = CoreInfo.sensitiveApi;
            return jad_boVar != null ? jad_boVar.jad_cp() : "";
        }

        public static int getWifiRssi(Context context) {
            WifiInfo wifiInfo;
            int rssi = (!TextUtils.equals(a.j(context), NetworkUtil.NETWORK_TYPE_WIFI) || (wifiInfo = getWifiInfo(context)) == null) ? 0 : wifiInfo.getRssi();
            Logger.debugWithStackTrace(CoreInfo.TAG, "getWifiRssi() --> ".concat(String.valueOf(rssi)));
            return rssi;
        }

        /* JADX WARN: Code restructure failed: missing block: B:6:0x0016, code lost:
        
            if ("<unknown ssid>".equals(r2) == false) goto L9;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public static java.lang.String getWifiSSID(android.content.Context r2) {
            /*
                android.net.wifi.WifiInfo r2 = com.jd.android.sdk.coreinfo.a.f(r2)
                if (r2 == 0) goto L18
                java.lang.String r2 = r2.getSSID()
                boolean r0 = android.text.TextUtils.isEmpty(r2)
                if (r0 != 0) goto L18
                java.lang.String r0 = "<unknown ssid>"
                boolean r0 = r0.equals(r2)
                if (r0 == 0) goto L1a
            L18:
                java.lang.String r2 = ""
            L1a:
                java.lang.String r0 = "getWifiSSID() --> "
                java.lang.String r1 = "BaseInfo.CoreInfo"
                com.jd.ad.sdk.jad_an.jad_an.jad_an(r2, r0, r1)
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: com.jd.android.sdk.coreinfo.CoreInfo.Device.getWifiSSID(android.content.Context):java.lang.String");
        }

        public static List<String> getWifiSSIDList(Context context) {
            ArrayList arrayList = new ArrayList();
            List<ScanResult> i = a.i(context);
            if (i != null && !i.isEmpty()) {
                Iterator<ScanResult> it = i.iterator();
                while (it.hasNext()) {
                    arrayList.add(it.next().SSID);
                }
            }
            Logger.debugWithStackTrace(CoreInfo.TAG, "getWifiSSIDList() --> ".concat(String.valueOf(arrayList)));
            return arrayList;
        }

        public static List<ScanResult> getWifiScanResultList(Context context) {
            List<ScanResult> b = a.b(context);
            Logger.debugWithStackTrace(CoreInfo.TAG, "getWifiScanResultList() --> ".concat(String.valueOf(b)));
            if (!Logger.printStack) {
                Logger.d(CoreInfo.TAG, Logger.getStackTrace());
            }
            return b;
        }

        public static boolean isBluetoothAvailabel() {
            if (!a.D) {
                a.C = BluetoothAdapter.getDefaultAdapter() != null;
                a.D = true;
            }
            boolean z = a.C;
            Logger.debugWithStackTrace(CoreInfo.TAG, "isBluetoothAvailabel() --> ".concat(String.valueOf(z)));
            return z;
        }

        public static boolean isBluetoothEnabled() {
            BluetoothAdapter defaultAdapter = BluetoothAdapter.getDefaultAdapter();
            boolean z = defaultAdapter != null && defaultAdapter.isEnabled();
            Logger.debugWithStackTrace(CoreInfo.TAG, "isBluetoothEnabled() --> ".concat(String.valueOf(z)));
            return z;
        }

        @TargetApi(23)
        public static boolean isFingerprintAvailable(Context context) {
            boolean z;
            if (!a.z) {
                z = false;
                if (context == null) {
                    Logger.w("Baseinfo.DeviceInfo", "context is null");
                } else {
                    FingerprintManager fingerprintManager = (FingerprintManager) context.getSystemService(HiAnalyticsConstant.HaKey.BI_KEY_FINGERPRINT);
                    if (fingerprintManager != null) {
                        try {
                            a.y = fingerprintManager.isHardwareDetected();
                            a.z = true;
                        } catch (Throwable th) {
                            Logger.e("Baseinfo.DeviceInfo", "An error occors when call isFingerprintAvailable()", th);
                        }
                    }
                }
                Logger.debugWithStackTrace(CoreInfo.TAG, "isFingerprintAvailable() --> ".concat(String.valueOf(z)));
                return z;
            }
            z = a.y;
            Logger.debugWithStackTrace(CoreInfo.TAG, "isFingerprintAvailable() --> ".concat(String.valueOf(z)));
            return z;
        }

        public static boolean isGPSAvailable(Context context) {
            boolean z;
            if (!a.x) {
                z = false;
                if (context == null) {
                    Logger.w("Baseinfo.DeviceInfo", "context is null");
                } else {
                    LocationManager locationManager = (LocationManager) context.getSystemService("location");
                    if (locationManager != null) {
                        List<String> allProviders = locationManager.getAllProviders();
                        if (allProviders != null && allProviders.contains(GeocodeSearch.GPS)) {
                            z = true;
                        }
                        a.w = z;
                        a.x = true;
                    }
                }
                Logger.debugWithStackTrace(CoreInfo.TAG, "isGPSAvailable() --> ".concat(String.valueOf(z)));
                return z;
            }
            z = a.w;
            Logger.debugWithStackTrace(CoreInfo.TAG, "isGPSAvailable() --> ".concat(String.valueOf(z)));
            return z;
        }

        public static boolean isNFCAvailable(Context context) {
            boolean h = a.h(context);
            Logger.debugWithStackTrace(CoreInfo.TAG, "isNFCAvailable() --> ".concat(String.valueOf(h)));
            return h;
        }

        public static boolean isNFCEnabled(Context context) {
            NfcAdapter defaultAdapter;
            boolean z = a.h(context) && (defaultAdapter = ((NfcManager) context.getSystemService("nfc")).getDefaultAdapter()) != null && defaultAdapter.isEnabled();
            Logger.debugWithStackTrace(CoreInfo.TAG, "isNFCEnabled() --> ".concat(String.valueOf(z)));
            return z;
        }

        public static boolean isQEmuDriverFile() {
            boolean a2 = a.a();
            Logger.debugWithStackTrace(CoreInfo.TAG, "isQEmuDriverFile() --> ".concat(String.valueOf(a2)));
            return a2;
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0027, code lost:
        
            if (r2.contains("test-keys") == false) goto L17;
         */
        /* JADX WARN: Code restructure failed: missing block: B:15:0x002b, code lost:
        
            r0 = true;
         */
        /* JADX WARN: Code restructure failed: missing block: B:20:0x0029, code lost:
        
            if (r1 != false) goto L18;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public static boolean isRoot() {
            /*
                r0 = 0
                java.lang.String[] r1 = com.jd.android.sdk.coreinfo.a.E     // Catch: java.lang.Throwable -> L1a
                int r2 = r1.length     // Catch: java.lang.Throwable -> L1a
                r3 = r0
            L5:
                r4 = 1
                if (r3 >= r2) goto L1c
                r5 = r1[r3]     // Catch: java.lang.Throwable -> L1a
                java.io.File r6 = new java.io.File     // Catch: java.lang.Throwable -> L1a
                r6.<init>(r5)     // Catch: java.lang.Throwable -> L1a
                boolean r5 = r6.exists()     // Catch: java.lang.Throwable -> L1a
                if (r5 == 0) goto L17
                r1 = r4
                goto L1d
            L17:
                int r3 = r3 + 1
                goto L5
            L1a:
                r1 = move-exception
                goto L2d
            L1c:
                r1 = r0
            L1d:
                java.lang.String r2 = android.os.Build.TAGS     // Catch: java.lang.Throwable -> L1a
                if (r2 == 0) goto L29
                java.lang.String r3 = "test-keys"
                boolean r2 = r2.contains(r3)     // Catch: java.lang.Throwable -> L1a
                if (r2 != 0) goto L2b
            L29:
                if (r1 == 0) goto L30
            L2b:
                r0 = r4
                goto L30
            L2d:
                r1.printStackTrace()
            L30:
                java.lang.String r1 = java.lang.String.valueOf(r0)
                java.lang.String r2 = "isRoot() --> "
                java.lang.String r1 = r2.concat(r1)
                java.lang.String r2 = "BaseInfo.CoreInfo"
                com.jd.android.sdk.coreinfo.util.Logger.debugWithStackTrace(r2, r1)
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.jd.android.sdk.coreinfo.CoreInfo.Device.isRoot():boolean");
        }

        public static boolean isSensorAvailable(Context context, int i) {
            List<Sensor> sensorList;
            boolean z = false;
            if (context == null) {
                Logger.w("Baseinfo.DeviceInfo", "context is null");
            } else {
                SensorManager sensorManager = (SensorManager) context.getSystemService(bm.ac);
                if (sensorManager != null && (sensorList = sensorManager.getSensorList(i)) != null && sensorList.size() > 0) {
                    z = true;
                }
            }
            Logger.debugWithStackTrace(CoreInfo.TAG, "isSensorAvailable() --> ".concat(String.valueOf(z)));
            return z;
        }

        public static boolean isStorageRemovable(Context context) {
            boolean z = false;
            if (context == null) {
                Logger.w("Baseinfo.DeviceInfo", "context is null");
            } else {
                try {
                    List<StorageVolume> storageVolumes = ((StorageManager) context.getSystemService("storage")).getStorageVolumes();
                    if (storageVolumes != null) {
                        Iterator<StorageVolume> it = storageVolumes.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                break;
                            }
                            StorageVolume next = it.next();
                            if (next.isRemovable() && next.getState().equals("mounted")) {
                                z = true;
                                break;
                            }
                        }
                    }
                } catch (Exception e) {
                    Logger.e("Baseinfo.DeviceInfo", "An exception happends when call storageIsRemovable()", e);
                }
            }
            Logger.debugWithStackTrace(CoreInfo.TAG, "isStorageRemovable() --> ".concat(String.valueOf(z)));
            return z;
        }

        public static void setUserAgent(String str) {
            if (!TextUtils.isEmpty(str)) {
                com.jd.ad.sdk.jad_dq.jad_dq.jad_an = str;
            }
            jad_an.jad_an(str, "setUserAgent() --> ", CoreInfo.TAG);
        }

        public static String getUserAgent(Context context, long j) {
            String jad_an = com.jd.ad.sdk.jad_dq.jad_dq.jad_an(context, j);
            jad_an.jad_an(jad_an, "getUserAgent() --> ", CoreInfo.TAG);
            return jad_an;
        }
    }

    public static class System {
        public static int getAndroidSDKVersion() {
            if (com.jd.ad.sdk.jad_an.jad_dq.jad_jt == 0) {
                com.jd.ad.sdk.jad_an.jad_dq.jad_jt = Build.VERSION.SDK_INT;
            }
            int i = com.jd.ad.sdk.jad_an.jad_dq.jad_jt;
            Logger.debugWithStackTrace(CoreInfo.TAG, "getAndroidSDKVersion() --> ".concat(String.valueOf(i)));
            return i;
        }

        public static String getAndroidVersion() {
            if (TextUtils.isEmpty(com.jd.ad.sdk.jad_an.jad_dq.jad_fs)) {
                com.jd.ad.sdk.jad_an.jad_dq.jad_fs = com.jd.ad.sdk.jad_lo.jad_bo.jad_an(Build.VERSION.RELEASE);
            }
            String str = com.jd.ad.sdk.jad_an.jad_dq.jad_fs;
            jad_an.jad_an(str, "getAndroidVersion() --> ", CoreInfo.TAG);
            return str;
        }

        public static String getCountry(Context context) {
            Resources resources;
            Configuration configuration;
            LocaleList locales;
            try {
                if (TextUtils.isEmpty(com.jd.ad.sdk.jad_an.jad_dq.jad_iv) && context != null && (resources = context.getResources()) != null && (configuration = resources.getConfiguration()) != null && (locales = configuration.getLocales()) != null && locales.size() > 0) {
                    com.jd.ad.sdk.jad_an.jad_dq.jad_iv = locales.get(0).getCountry();
                }
            } catch (Exception unused) {
            }
            String str = com.jd.ad.sdk.jad_an.jad_dq.jad_iv;
            jad_an.jad_an(str, "getCountry() --> ", CoreInfo.TAG);
            return str;
        }

        public static long getElapsedRealtime() {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            Logger.debugWithStackTrace(CoreInfo.TAG, "getElapsedRealtime() --> ".concat(String.valueOf(elapsedRealtime)));
            return elapsedRealtime;
        }

        public static List<PackageInfo> getInstalledPkgs(Context context, int i) {
            jad_er.jad_an();
            com.jd.ad.sdk.jad_an.jad_bo jad_boVar = CoreInfo.sensitiveApi;
            List<PackageInfo> jad_cp = jad_boVar != null ? jad_boVar.jad_cp(context, i) : new ArrayList<>();
            Logger.debugWithStackTrace(CoreInfo.TAG, "getInstalledPkgs() --> ".concat(String.valueOf(jad_cp)));
            return jad_cp;
        }

        public static String getLanguage(Context context) {
            Resources resources;
            Configuration configuration;
            LocaleList locales;
            try {
                if (TextUtils.isEmpty(com.jd.ad.sdk.jad_an.jad_dq.jad_jw) && context != null && (resources = context.getResources()) != null && (configuration = resources.getConfiguration()) != null && (locales = configuration.getLocales()) != null && locales.size() > 0) {
                    com.jd.ad.sdk.jad_an.jad_dq.jad_jw = locales.get(0).getLanguage();
                }
            } catch (Exception unused) {
            }
            String str = com.jd.ad.sdk.jad_an.jad_dq.jad_jw;
            jad_an.jad_an(str, "getLanguage() --> ", CoreInfo.TAG);
            return str;
        }

        public static String getOSFingerprint() {
            if (TextUtils.isEmpty(com.jd.ad.sdk.jad_an.jad_dq.jad_dq)) {
                com.jd.ad.sdk.jad_an.jad_dq.jad_dq = com.jd.ad.sdk.jad_lo.jad_bo.jad_an(Build.FINGERPRINT);
            }
            String str = com.jd.ad.sdk.jad_an.jad_dq.jad_dq;
            jad_an.jad_an(str, "getOSFingerprint() --> ", CoreInfo.TAG);
            return str;
        }

        public static String getOSName() {
            if (TextUtils.isEmpty(com.jd.ad.sdk.jad_an.jad_dq.jad_an)) {
                com.jd.ad.sdk.jad_an.jad_dq.jad_an = com.jd.ad.sdk.jad_lo.jad_bo.jad_an(Build.DISPLAY);
            }
            String str = com.jd.ad.sdk.jad_an.jad_dq.jad_an;
            jad_an.jad_an(str, "getOSName() --> ", CoreInfo.TAG);
            return str;
        }

        public static String getOSVersionTags() {
            if (TextUtils.isEmpty(com.jd.ad.sdk.jad_an.jad_dq.jad_cp)) {
                com.jd.ad.sdk.jad_an.jad_dq.jad_cp = com.jd.ad.sdk.jad_lo.jad_bo.jad_an(Build.TAGS);
            }
            String str = com.jd.ad.sdk.jad_an.jad_dq.jad_cp;
            jad_an.jad_an(str, "getOSVersionTags() --> ", CoreInfo.TAG);
            return str;
        }

        public static String getOSVersionType() {
            if (TextUtils.isEmpty(com.jd.ad.sdk.jad_an.jad_dq.jad_bo)) {
                com.jd.ad.sdk.jad_an.jad_dq.jad_bo = com.jd.ad.sdk.jad_lo.jad_bo.jad_an(Build.TYPE);
            }
            String str = com.jd.ad.sdk.jad_an.jad_dq.jad_bo;
            jad_an.jad_an(str, "getOSVersionType() --> ", CoreInfo.TAG);
            return str;
        }

        public static String getRomName() {
            StringBuilder sb;
            String str;
            String valueOf;
            String str2;
            StringBuilder sb2;
            StringBuilder sb3;
            String str3;
            if (TextUtils.isEmpty(com.jd.ad.sdk.jad_an.jad_dq.jad_er)) {
                if (TextUtils.isEmpty(com.jd.ad.sdk.jad_dq.jad_cp.jad_bo)) {
                    String jad_an = com.jd.ad.sdk.jad_dq.jad_cp.jad_an(XmSystemUtils.KEY_VERSION_MIUI);
                    if (TextUtils.isEmpty(jad_an) || "".equals(jad_an)) {
                        String jad_an2 = com.jd.ad.sdk.jad_dq.jad_cp.jad_an("ro.build.version.emui");
                        if (TextUtils.isEmpty(jad_an2) || "".equals(jad_an2)) {
                            String jad_an3 = com.jd.ad.sdk.jad_dq.jad_cp.jad_an("ro.lenovo.series");
                            if (TextUtils.isEmpty(jad_an3) || "".equals(jad_an3)) {
                                String jad_an4 = com.jd.ad.sdk.jad_dq.jad_cp.jad_an("ro.build.nubia.rom.name");
                                if (TextUtils.isEmpty(jad_an4) || "".equals(jad_an4)) {
                                    String jad_an5 = com.jd.ad.sdk.jad_dq.jad_cp.jad_an("ro.meizu.product.model");
                                    if (TextUtils.isEmpty(jad_an5) || "".equals(jad_an5)) {
                                        String jad_an6 = com.jd.ad.sdk.jad_dq.jad_cp.jad_an("ro.build.version.opporom");
                                        if (TextUtils.isEmpty(jad_an6) || "".equals(jad_an6)) {
                                            String jad_an7 = com.jd.ad.sdk.jad_dq.jad_cp.jad_an("ro.vivo.os.build.display.id");
                                            if (TextUtils.isEmpty(jad_an7) || "".equals(jad_an7)) {
                                                String jad_an8 = com.jd.ad.sdk.jad_dq.jad_cp.jad_an("ro.aa.romver");
                                                if (TextUtils.isEmpty(jad_an8) || "".equals(jad_an8)) {
                                                    String jad_an9 = com.jd.ad.sdk.jad_dq.jad_cp.jad_an("ro.lewa.version");
                                                    if (TextUtils.isEmpty(jad_an9) || "".equals(jad_an9)) {
                                                        jad_an9 = com.jd.ad.sdk.jad_dq.jad_cp.jad_an("ro.gn.gnromvernumber");
                                                        if (TextUtils.isEmpty(jad_an9) || "".equals(jad_an9)) {
                                                            String jad_an10 = com.jd.ad.sdk.jad_dq.jad_cp.jad_an("ro.build.tyd.kbstyle_version");
                                                            if (TextUtils.isEmpty(jad_an10) || "".equals(jad_an10)) {
                                                                sb = new StringBuilder();
                                                                sb.append(com.jd.ad.sdk.jad_dq.jad_cp.jad_an("ro.build.fingerprint"));
                                                                sb.append("/");
                                                                str = "ro.build.rom.moduleID";
                                                            } else {
                                                                valueOf = String.valueOf(jad_an10);
                                                                str2 = "dido/";
                                                            }
                                                        } else {
                                                            sb2 = new StringBuilder("amigo/");
                                                        }
                                                    } else {
                                                        sb2 = new StringBuilder("tcl/");
                                                    }
                                                    sb2.append(jad_an9);
                                                    sb2.append("/");
                                                    sb = sb2;
                                                } else {
                                                    sb3 = new StringBuilder("htc/");
                                                    sb3.append(jad_an8);
                                                    sb3.append("/");
                                                    str3 = "ro.build.description";
                                                }
                                            } else {
                                                valueOf = String.valueOf(jad_an7);
                                                str2 = "vivo/FUNTOUCH/";
                                            }
                                        } else {
                                            valueOf = String.valueOf(jad_an6);
                                            str2 = "Oppo/COLOROS/";
                                        }
                                    } else {
                                        sb = new StringBuilder("Meizu/FLYME/");
                                    }
                                    str = "ro.build.display.id";
                                } else {
                                    sb3 = new StringBuilder("Zte/NUBIA/");
                                    sb3.append(jad_an4);
                                    sb3.append(BundleUtil.UNDERLINE_TAG);
                                    str3 = "ro.build.nubia.rom.code";
                                }
                                StringBuilder sb4 = sb3;
                                str = str3;
                                sb = sb4;
                            } else {
                                sb = new StringBuilder("Lenovo/VIBE/");
                                str = "ro.build.version.incremental";
                            }
                            sb.append(com.jd.ad.sdk.jad_dq.jad_cp.jad_an(str));
                            com.jd.ad.sdk.jad_dq.jad_cp.jad_bo = sb.toString();
                        } else {
                            valueOf = String.valueOf(jad_an2);
                            str2 = "HuaWei/EMOTION/";
                        }
                    } else {
                        valueOf = String.valueOf(jad_an);
                        str2 = "XiaoMi/MIUI/";
                    }
                    com.jd.ad.sdk.jad_dq.jad_cp.jad_bo = str2.concat(valueOf);
                }
                com.jd.ad.sdk.jad_an.jad_dq.jad_er = com.jd.ad.sdk.jad_lo.jad_bo.jad_an(com.jd.ad.sdk.jad_dq.jad_cp.jad_bo);
            }
            String str4 = com.jd.ad.sdk.jad_an.jad_dq.jad_er;
            jad_an.jad_an(str4, "getRomName() --> ", CoreInfo.TAG);
            return str4;
        }

        public static String getTimeZoneID() {
            TimeZone timeZone;
            try {
                if (TextUtils.isEmpty(com.jd.ad.sdk.jad_an.jad_dq.jad_hu) && (timeZone = TimeZone.getDefault()) != null) {
                    com.jd.ad.sdk.jad_an.jad_dq.jad_hu = timeZone.getID();
                }
            } catch (Throwable unused) {
            }
            String str = com.jd.ad.sdk.jad_an.jad_dq.jad_hu;
            jad_an.jad_an(str, "getTimeZoneID() --> ", CoreInfo.TAG);
            return str;
        }

        /* JADX WARN: Removed duplicated region for block: B:8:0x001d  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public static boolean isPkgInstalled(android.content.Context r2, java.lang.String r3) {
            /*
                com.jd.ad.sdk.jad_lo.jad_er.jad_an()
                r0 = 0
                if (r2 == 0) goto L1f
                boolean r1 = android.text.TextUtils.isEmpty(r3)
                if (r1 == 0) goto Ld
                goto L1f
            Ld:
                android.content.pm.PackageManager r2 = r2.getPackageManager()     // Catch: java.lang.Throwable -> L16 android.content.pm.PackageManager.NameNotFoundException -> L1a
                android.content.pm.PackageInfo r2 = r2.getPackageInfo(r3, r0)     // Catch: java.lang.Throwable -> L16 android.content.pm.PackageManager.NameNotFoundException -> L1a
                goto L1b
            L16:
                r2 = move-exception
                r2.printStackTrace()
            L1a:
                r2 = 0
            L1b:
                if (r2 == 0) goto L26
                r0 = 1
                goto L26
            L1f:
                java.lang.String r2 = "PackageInfoUtil"
                java.lang.String r3 = "isPackageInstalled parameter error!"
                com.jd.android.sdk.coreinfo.util.Logger.e(r2, r3)
            L26:
                java.lang.String r2 = java.lang.String.valueOf(r0)
                java.lang.String r3 = "isPkgInstalled() --> "
                java.lang.String r2 = r3.concat(r2)
                java.lang.String r3 = "BaseInfo.CoreInfo"
                com.jd.android.sdk.coreinfo.util.Logger.debugWithStackTrace(r3, r2)
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.jd.android.sdk.coreinfo.CoreInfo.System.isPkgInstalled(android.content.Context, java.lang.String):boolean");
        }
    }
}
