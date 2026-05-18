package com.jd.ad.sdk.jad_qd;

import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ResolveInfo;
import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;
import android.os.Environment;
import android.os.StatFs;
import android.provider.Settings;
import android.text.TextUtils;
import com.baidu.mobads.sdk.internal.cn;
import com.huawei.hms.support.api.entity.common.CommonConstant;
import com.jd.ad.sdk.jad_ob.jad_dq;
import com.jd.ad.sdk.jad_qd.jad_fs;
import com.jd.ad.sdk.jad_uh.jad_an;
import com.jd.android.sdk.coreinfo.CoreInfo;
import com.jd.android.sdk.coreinfo.util.Logger;
import com.yfanads.android.utils.YFAdsConst;
import java.net.NetworkInterface;
import java.text.DecimalFormat;
import java.util.Enumeration;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class jad_an {
    public static String jad_an(Context context) {
        long j;
        try {
            if (!jad_an("freeDiskSpace", true) || context == null) {
                return "";
            }
            try {
                StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
                j = statFs.getBlockSizeLong() * statFs.getAvailableBlocksLong();
            } catch (Exception e) {
                e.printStackTrace();
                j = 0;
            }
            return String.valueOf(j);
        } catch (Exception unused) {
            return "";
        }
    }

    public static int jad_bo(Context context) {
        if (context == null) {
            return -1;
        }
        try {
            if (jad_an("remainingBatteryLevel", true)) {
                return CoreInfo.Device.getBatteryLevel(com.jd.ad.sdk.jad_il.jad_an.jad_an);
            }
            return -1;
        } catch (Exception unused) {
            return -1;
        }
    }

    public static String jad_cn() {
        ConnectivityManager connectivityManager;
        NetworkCapabilities networkCapabilities;
        String str = "NA";
        if (!jad_an("vpnConnect", true)) {
            return "NA";
        }
        com.jd.ad.sdk.jad_uh.jad_an jad_anVar = jad_an.jad_bo.jad_an;
        if (jad_anVar.jad_an("vpnConnect", true)) {
            return jad_anVar.jad_dq("vpnConnect");
        }
        try {
            connectivityManager = (ConnectivityManager) com.jd.ad.sdk.jad_il.jad_an.jad_an.getSystemService("connectivity");
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (connectivityManager != null && (networkCapabilities = connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork())) != null) {
            if (networkCapabilities.hasTransport(4)) {
                str = "1";
                jad_an.jad_bo.jad_an.jad_bo("vpnConnect", str);
                return str;
            }
        }
        str = "0";
        jad_an.jad_bo.jad_an.jad_bo("vpnConnect", str);
        return str;
    }

    public static int jad_cp(Context context) {
        if (context == null) {
            return -1;
        }
        try {
            if (jad_an("sl", true)) {
                return com.jd.ad.sdk.jad_il.jad_an.jad_fs() ? 1 : 0;
            }
            return -1;
        } catch (Exception unused) {
            return -1;
        }
    }

    public static String jad_dq() {
        String str = "";
        if (!jad_an("cpuType", true)) {
            return "";
        }
        com.jd.ad.sdk.jad_uh.jad_an jad_anVar = jad_an.jad_bo.jad_an;
        if (jad_anVar.jad_an("cpuType", true)) {
            return jad_anVar.jad_dq("cpuType");
        }
        str = CoreInfo.Device.getCpuName();
        jad_anVar.jad_bo("cpuType", str);
        return str;
    }

    public static String jad_er() {
        if (!jad_an("cpuFrequency", true)) {
            return "";
        }
        String cpuCurFreq = CoreInfo.Device.getCpuCurFreq();
        if (!TextUtils.isEmpty(cpuCurFreq)) {
            return Double.parseDouble(new DecimalFormat(cn.d).format(Double.parseDouble(cpuCurFreq) / 1000000.0d)) + "GHz";
        }
        return "";
    }

    public static String jad_fs() {
        String str = "NA";
        if (!jad_an("brand", true)) {
            return "NA";
        }
        com.jd.ad.sdk.jad_uh.jad_an jad_anVar = jad_an.jad_bo.jad_an;
        if (jad_anVar.jad_an("brand", true)) {
            return jad_anVar.jad_dq("brand");
        }
        str = CoreInfo.Device.getBrand();
        jad_anVar.jad_bo("brand", str);
        return str;
    }

    public static String jad_hu() {
        String str = "";
        if (!jad_an(CommonConstant.ReqAccessTokenParam.DISPLAY_LABEL, true)) {
            return "";
        }
        com.jd.ad.sdk.jad_uh.jad_an jad_anVar = jad_an.jad_bo.jad_an;
        if (jad_anVar.jad_an(CommonConstant.ReqAccessTokenParam.DISPLAY_LABEL, true)) {
            return (String) jad_anVar.jad_bo(CommonConstant.ReqAccessTokenParam.DISPLAY_LABEL);
        }
        str = CoreInfo.System.getOSName();
        jad_anVar.jad_bo(CommonConstant.ReqAccessTokenParam.DISPLAY_LABEL, str);
        return str;
    }

    public static String jad_iv() {
        String str = "";
        if (!jad_an("hardware", true)) {
            return "";
        }
        com.jd.ad.sdk.jad_uh.jad_an jad_anVar = jad_an.jad_bo.jad_an;
        if (jad_anVar.jad_an("hardware", true)) {
            return jad_anVar.jad_dq("hardware");
        }
        str = CoreInfo.Device.getHardwareName();
        jad_anVar.jad_bo("hardware", str);
        return str;
    }

    public static String jad_jt() {
        String str = "NA";
        if (!jad_an("devicename", true)) {
            return "NA";
        }
        com.jd.ad.sdk.jad_uh.jad_an jad_anVar = jad_an.jad_bo.jad_an;
        if (jad_anVar.jad_an("devicename", true)) {
            return jad_anVar.jad_dq("devicename");
        }
        str = CoreInfo.Device.getDeviceName();
        jad_anVar.jad_bo("devicename", str);
        return str;
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0032, code lost:
    
        if (r2.jad_an() != false) goto L16;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String jad_jw() {
        /*
            java.lang.String r0 = "0"
            java.lang.String r1 = "ifp"
            java.lang.String r2 = "NA"
            r3 = 1
            boolean r4 = jad_an(r1, r3)     // Catch: java.lang.Exception -> L3d
            if (r4 != 0) goto Le
            return r2
        Le:
            com.jd.ad.sdk.jad_uh.jad_an r4 = com.jd.ad.sdk.jad_uh.jad_an.jad_bo.jad_an     // Catch: java.lang.Exception -> L3d
            boolean r3 = r4.jad_an(r1, r3)     // Catch: java.lang.Exception -> L3d
            if (r3 == 0) goto L1b
            java.lang.String r0 = r4.jad_dq(r1)     // Catch: java.lang.Exception -> L3d
            goto L3e
        L1b:
            com.jd.ad.sdk.jad_kn.jad_dq r2 = new com.jd.ad.sdk.jad_kn.jad_dq     // Catch: java.lang.Exception -> L36
            android.content.Context r3 = com.jd.ad.sdk.jad_il.jad_an.jad_an     // Catch: java.lang.Exception -> L36
            r2.<init>(r3)     // Catch: java.lang.Exception -> L36
            boolean r3 = r2.jad_cp()     // Catch: java.lang.Exception -> L36
            if (r3 != 0) goto L34
            boolean r3 = r2.jad_bo()     // Catch: java.lang.Exception -> L36
            if (r3 != 0) goto L34
            boolean r2 = r2.jad_an()     // Catch: java.lang.Exception -> L36
            if (r2 == 0) goto L36
        L34:
            java.lang.String r0 = "1"
        L36:
            com.jd.ad.sdk.jad_uh.jad_an r2 = com.jd.ad.sdk.jad_uh.jad_an.jad_bo.jad_an     // Catch: java.lang.Exception -> L3c
            r2.jad_bo(r1, r0)     // Catch: java.lang.Exception -> L3e
            goto L3e
        L3c:
            r2 = r0
        L3d:
            r0 = r2
        L3e:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.jd.ad.sdk.jad_qd.jad_an.jad_jw():java.lang.String");
    }

    public static String jad_kx() {
        String str = "NA";
        if (!jad_an("launcher", true)) {
            return "NA";
        }
        com.jd.ad.sdk.jad_uh.jad_an jad_anVar = jad_an.jad_bo.jad_an;
        if (jad_anVar.jad_an("launcher", true)) {
            return jad_anVar.jad_dq("launcher");
        }
        Intent intent = new Intent("android.intent.action.MAIN");
        intent.addCategory("android.intent.category.HOME");
        ResolveInfo resolveActivity = com.jd.ad.sdk.jad_il.jad_an.jad_an.getPackageManager().resolveActivity(intent, 0);
        String str2 = "";
        if (resolveActivity != null) {
            String str3 = resolveActivity.activityInfo.packageName;
            int i = com.jd.ad.sdk.jad_jm.jad_cp.jad_an;
            if (str3 != null) {
                str2 = str3;
            }
        }
        str = str2;
        jad_anVar.jad_bo("launcher", str);
        return str;
    }

    public static String jad_ly() {
        String str = "NA";
        if (!jad_an(YFAdsConst.LP, false)) {
            return "NA";
        }
        com.jd.ad.sdk.jad_uh.jad_an jad_anVar = jad_an.jad_bo.jad_an;
        if (jad_anVar.jad_an(YFAdsConst.LP, true)) {
            return (String) jad_anVar.jad_bo(YFAdsConst.LP);
        }
        List<String> list = jad_cp.jad_an;
        String str2 = null;
        try {
            Enumeration<NetworkInterface> networkInterfaces = NetworkInterface.getNetworkInterfaces();
            if (networkInterfaces != null) {
                while (networkInterfaces.hasMoreElements()) {
                    NetworkInterface nextElement = networkInterfaces.nextElement();
                    if (nextElement.isUp()) {
                        str2 = nextElement.getDisplayName();
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        str = str2 == null ? "" : str2;
        jad_an.jad_bo.jad_an.jad_bo(YFAdsConst.LP, str);
        return str;
    }

    public static String jad_mz() {
        String str = "";
        if (!jad_an("make", true)) {
            return "";
        }
        com.jd.ad.sdk.jad_uh.jad_an jad_anVar = jad_an.jad_bo.jad_an;
        if (jad_anVar.jad_an("make", true)) {
            return jad_anVar.jad_dq("make");
        }
        str = CoreInfo.Device.getManufacture();
        jad_anVar.jad_bo("make", str);
        return str;
    }

    public static String jad_na() {
        String str = "";
        if (!jad_an("model", true)) {
            return "";
        }
        com.jd.ad.sdk.jad_uh.jad_an jad_anVar = jad_an.jad_bo.jad_an;
        if (jad_anVar.jad_an("model", true)) {
            return jad_anVar.jad_dq("model");
        }
        str = CoreInfo.Device.getModel();
        jad_anVar.jad_bo("model", str);
        return str;
    }

    public static int jad_ob() {
        int i = -1;
        if (!jad_an("physicalCpu", true)) {
            return -1;
        }
        com.jd.ad.sdk.jad_uh.jad_an jad_anVar = jad_an.jad_bo.jad_an;
        if (jad_anVar.jad_an("physicalCpu", true)) {
            return jad_anVar.jad_cp("physicalCpu");
        }
        i = Integer.parseInt(CoreInfo.Device.getCPUNum());
        jad_anVar.jad_bo("physicalCpu", Integer.valueOf(i));
        return i;
    }

    public static String jad_pc() {
        String str = "NA";
        if (!jad_an("processcount", true)) {
            return "NA";
        }
        com.jd.ad.sdk.jad_uh.jad_an jad_anVar = jad_an.jad_bo.jad_an;
        if (jad_anVar.jad_an("processcount", true)) {
            return jad_anVar.jad_dq("processcount");
        }
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = CoreInfo.App.getRunningAppProcesses(com.jd.ad.sdk.jad_il.jad_an.jad_an);
        str = String.valueOf(runningAppProcesses != null ? runningAppProcesses.size() : 0);
        jad_anVar.jad_bo("processcount", str);
        return str;
    }

    public static String jad_qd() {
        try {
            return !jad_an("soaid", false) ? "NA" : com.jd.ad.sdk.jad_jw.jad_an.jad_an;
        } catch (Exception unused) {
            return "NA";
        }
    }

    public static String jad_re() {
        int i;
        String str = "NA";
        if (!jad_an("brightness", true)) {
            return "NA";
        }
        com.jd.ad.sdk.jad_uh.jad_an jad_anVar = jad_an.jad_bo.jad_an;
        if (jad_anVar.jad_an("brightness", true)) {
            return jad_anVar.jad_dq("brightness");
        }
        try {
            i = Settings.System.getInt(com.jd.ad.sdk.jad_il.jad_an.jad_an.getContentResolver(), "screen_brightness");
        } catch (Exception e) {
            Logger.e("AntiSDK", e.getMessage());
            i = 0;
        }
        str = String.valueOf(i);
        jad_an.jad_bo.jad_an.jad_bo("brightness", str);
        return str;
    }

    public static String jad_sf() {
        String str = "NA";
        if (!jad_an("isDebug", true)) {
            return "NA";
        }
        com.jd.ad.sdk.jad_uh.jad_an jad_anVar = jad_an.jad_bo.jad_an;
        if (jad_anVar.jad_an("isDebug", true)) {
            return jad_anVar.jad_dq("isDebug");
        }
        str = com.jd.ad.sdk.jad_il.jad_an.jad_bo();
        jad_anVar.jad_bo("isDebug", str);
        return str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v2, types: [boolean, int] */
    public static int jad_tg() {
        int i = -1;
        if (!jad_an("jailbreak", true)) {
            return -1;
        }
        com.jd.ad.sdk.jad_uh.jad_an jad_anVar = jad_an.jad_bo.jad_an;
        if (jad_anVar.jad_an("jailbreak", true)) {
            return jad_anVar.jad_cp("jailbreak");
        }
        i = CoreInfo.Device.isRoot();
        jad_anVar.jad_bo("jailbreak", Integer.valueOf((int) i));
        return i;
    }

    public static int jad_uh() {
        int i = -1;
        if (!jad_an("em", true)) {
            return -1;
        }
        com.jd.ad.sdk.jad_uh.jad_an jad_anVar = jad_an.jad_bo.jad_an;
        if (jad_anVar.jad_an("em", true)) {
            return jad_anVar.jad_cp("em");
        }
        i = com.jd.ad.sdk.jad_il.jad_an.jad_cp();
        jad_anVar.jad_bo("em", Integer.valueOf(i));
        return i;
    }

    public static String jad_vi() {
        String str = "NA";
        if (!jad_an("isHooked", true)) {
            return "NA";
        }
        com.jd.ad.sdk.jad_uh.jad_an jad_anVar = jad_an.jad_bo.jad_an;
        if (jad_anVar.jad_an("isHooked", true)) {
            return jad_anVar.jad_dq("isHooked");
        }
        str = com.jd.ad.sdk.jad_il.jad_an.jad_dq();
        jad_anVar.jad_bo("isHooked", str);
        return str;
    }

    public static String jad_wj() {
        String str = "NA";
        if (!jad_an("isMoreOpen", true)) {
            return "NA";
        }
        com.jd.ad.sdk.jad_uh.jad_an jad_anVar = jad_an.jad_bo.jad_an;
        if (jad_anVar.jad_an("isMoreOpen", true)) {
            return jad_anVar.jad_dq("isMoreOpen");
        }
        str = com.jd.ad.sdk.jad_il.jad_an.jad_er();
        jad_anVar.jad_bo("isMoreOpen", str);
        return str;
    }

    public static String jad_xk() {
        String str = "NA";
        if (!jad_an("isQEmuDriverExist", true)) {
            return "NA";
        }
        com.jd.ad.sdk.jad_uh.jad_an jad_anVar = jad_an.jad_bo.jad_an;
        if (jad_anVar.jad_an("isQEmuDriverExist", true)) {
            return jad_anVar.jad_dq("isQEmuDriverExist");
        }
        str = CoreInfo.Device.isQEmuDriverFile() ? "1" : "0";
        jad_anVar.jad_bo("isQEmuDriverExist", str);
        return str;
    }

    public static String jad_yl() {
        String str = "NA";
        if (!jad_an("isPipeExist", true)) {
            return "NA";
        }
        com.jd.ad.sdk.jad_uh.jad_an jad_anVar = jad_an.jad_bo.jad_an;
        if (jad_anVar.jad_an("isPipeExist", true)) {
            return jad_anVar.jad_dq("isPipeExist");
        }
        str = CoreInfo.Device.checkPipes() ? "1" : "0";
        jad_anVar.jad_bo("isPipeExist", str);
        return str;
    }

    public static int jad_zm() {
        try {
            if (jad_an("sof", true)) {
                return com.jd.ad.sdk.jad_il.jad_an.jad_jt() ^ true ? 1 : 0;
            }
            return -1;
        } catch (Exception unused) {
            return -1;
        }
    }

    public static String jad_bo() {
        String str = "NA";
        if (!jad_an("lock_awake_receiver", true)) {
            return "NA";
        }
        com.jd.ad.sdk.jad_uh.jad_an jad_anVar = jad_an.jad_bo.jad_an;
        if (jad_anVar.jad_an("lock_awake_receiver", true)) {
            return jad_anVar.jad_dq("lock_awake_receiver");
        }
        List<String> jad_an = com.jd.ad.sdk.jad_jm.jad_an.jad_an(com.jd.ad.sdk.jad_il.jad_an.jad_an);
        str = jad_an == null ? "" : TextUtils.join(", ", jad_an);
        jad_anVar.jad_bo("lock_awake_receiver", str);
        return str;
    }

    public static String jad_cp() {
        String str = "NA";
        if (!jad_an("batteryVoltage", true)) {
            return "NA";
        }
        com.jd.ad.sdk.jad_uh.jad_an jad_anVar = jad_an.jad_bo.jad_an;
        if (jad_anVar.jad_an("batteryVoltage", true)) {
            return jad_anVar.jad_dq("batteryVoltage");
        }
        int i = -1;
        try {
            if (com.jd.ad.sdk.jad_il.jad_an.jad_an != null) {
                i = com.jd.ad.sdk.jad_il.jad_an.jad_an.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED")).getIntExtra("voltage", -1);
            }
        } catch (Throwable unused) {
        }
        str = String.valueOf(i);
        jad_an.jad_bo.jad_an.jad_bo("batteryVoltage", str);
        return str;
    }

    public static String jad_an() {
        String str = "NA";
        if (!jad_an("packagename", true)) {
            return "NA";
        }
        com.jd.ad.sdk.jad_uh.jad_an jad_anVar = jad_an.jad_bo.jad_an;
        if (jad_anVar.jad_an("packagename", true)) {
            return jad_anVar.jad_dq("packagename");
        }
        str = CoreInfo.App.getPackageName(com.jd.ad.sdk.jad_il.jad_an.jad_an);
        jad_anVar.jad_bo("packagename", str);
        return str;
    }

    public static boolean jad_an(String str, boolean z) {
        if (z && jad_dq.jad_an.jad_an.jad_an(11, (String) null)) {
            return false;
        }
        return jad_fs.jad_an.jad_an.jad_an(str);
    }
}
