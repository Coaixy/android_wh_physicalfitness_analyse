package com.byakv.z;

import android.accessibilityservice.AccessibilityServiceInfo;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.hardware.usb.UsbAccessory;
import android.hardware.usb.UsbManager;
import android.media.MediaDrm;
import android.net.ConnectivityManager;
import android.os.Build;
import android.provider.Settings;
import android.text.TextUtils;
import android.view.accessibility.AccessibilityManager;
import com.byazt.eg.dm;
import com.byazt.eg.lg;
import com.byazt.eg.re;
import com.byazt.hd.ax;
import com.byazt.id.mi;
import com.byazt.nt.ix;
import com.bytedance.component.sdk.annotation.DungeonFlag;
import com.bytedance.component.sdk.annotation.HungeonFlag;
import com.google.android.exoplayer2.audio.SilenceSkippingAudioProcessor;
import com.hihonor.adsdk.base.g.j.e.a;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.tencent.open.SocialConstants;
import com.umeng.analytics.pro.bm;
import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TimeZone;
import java.util.TreeSet;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class SoftDecTool {
    public static final String SP_NAME = "softdec";

    /* renamed from: a, reason: collision with root package name */
    public static volatile boolean f3784a = false;
    public static volatile double acs = -1.0d;
    public static volatile long act = 0;
    public static volatile boolean f = false;
    public static volatile boolean h = false;
    public static boolean ix = false;
    public static volatile String k;
    public static SharedPreferences st;
    public static final AtomicBoolean l = new AtomicBoolean(false);
    public static volatile int eb = 0;
    public static long LastReportTooltypeTime = System.currentTimeMillis();
    public static Map<Integer, Integer> codeIdCountMap = new HashMap();

    /* JADX WARN: Code restructure failed: missing block: B:34:0x00b1, code lost:
    
        if (r3 == null) goto L41;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @com.bytedance.component.sdk.annotation.DungeonFlag
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int b() {
        /*
            java.lang.String r0 = com.byazt.eg.re.eb()
            boolean r1 = r0.isEmpty()
            if (r1 == 0) goto Lc
            r0 = 1
            return r0
        Lc:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r0)
            java.lang.String r0 = "/apk/base-1.apk"
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            r1 = 11
            r2 = 0
            java.util.zip.ZipFile r3 = new java.util.zip.ZipFile     // Catch: java.lang.Throwable -> L92 java.lang.Exception -> La5
            r3.<init>(r0)     // Catch: java.lang.Throwable -> L92 java.lang.Exception -> La5
            java.lang.String r0 = "classes.dex"
            java.util.zip.ZipEntry r0 = r3.getEntry(r0)     // Catch: java.lang.Throwable -> L8d java.lang.Exception -> L90
            java.io.InputStream r0 = r3.getInputStream(r0)     // Catch: java.lang.Throwable -> L8d java.lang.Exception -> L90
            java.lang.String r4 = st(r0)     // Catch: java.lang.Throwable -> L76 java.lang.Exception -> L7b
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L76 java.lang.Exception -> L7b
            r5.<init>()     // Catch: java.lang.Throwable -> L76 java.lang.Exception -> L7b
            int r6 = r4.length()     // Catch: java.lang.Throwable -> L76 java.lang.Exception -> L7b
            int r6 = r6 / 2
            java.lang.String r6 = r4.substring(r6)     // Catch: java.lang.Throwable -> L76 java.lang.Exception -> L7b
            r5.append(r6)     // Catch: java.lang.Throwable -> L76 java.lang.Exception -> L7b
            int r6 = r4.length()     // Catch: java.lang.Throwable -> L76 java.lang.Exception -> L7b
            int r6 = r6 / 2
            r7 = 0
            java.lang.String r4 = r4.substring(r7, r6)     // Catch: java.lang.Throwable -> L76 java.lang.Exception -> L7b
            r5.append(r4)     // Catch: java.lang.Throwable -> L76 java.lang.Exception -> L7b
            java.lang.String r4 = r5.toString()     // Catch: java.lang.Throwable -> L76 java.lang.Exception -> L7b
            java.lang.String r5 = "assets/pangle_vp_config.db"
            java.util.zip.ZipEntry r5 = r3.getEntry(r5)     // Catch: java.lang.Throwable -> L76 java.lang.Exception -> L7b
            if (r5 == 0) goto L7f
            java.io.InputStream r2 = r3.getInputStream(r5)     // Catch: java.lang.Throwable -> L76 java.lang.Exception -> L7b
            int r5 = r2.available()     // Catch: java.lang.Throwable -> L76 java.lang.Exception -> L7b
            byte[] r5 = new byte[r5]     // Catch: java.lang.Throwable -> L76 java.lang.Exception -> L7b
            r2.read(r5)     // Catch: java.lang.Throwable -> L76 java.lang.Exception -> L7b
            java.lang.String r6 = new java.lang.String     // Catch: java.lang.Throwable -> L76 java.lang.Exception -> L7b
            r6.<init>(r5)     // Catch: java.lang.Throwable -> L76 java.lang.Exception -> L7b
            boolean r1 = r6.equals(r4)     // Catch: java.lang.Throwable -> L76 java.lang.Exception -> L7b
            goto L7f
        L76:
            r1 = move-exception
            r8 = r2
            r2 = r0
            r0 = r8
            goto L95
        L7b:
            r8 = r2
            r2 = r0
            r0 = r8
            goto La7
        L7f:
            if (r0 == 0) goto L84
            r0.close()     // Catch: java.io.IOException -> L84
        L84:
            if (r2 == 0) goto L89
            r2.close()     // Catch: java.io.IOException -> L89
        L89:
            r3.close()     // Catch: java.io.IOException -> Lb4
            goto Lb4
        L8d:
            r1 = move-exception
            r0 = r2
            goto L95
        L90:
            r0 = r2
            goto La7
        L92:
            r1 = move-exception
            r0 = r2
            r3 = r0
        L95:
            if (r2 == 0) goto L9a
            r2.close()     // Catch: java.io.IOException -> L9a
        L9a:
            if (r0 == 0) goto L9f
            r0.close()     // Catch: java.io.IOException -> L9f
        L9f:
            if (r3 == 0) goto La4
            r3.close()     // Catch: java.io.IOException -> La4
        La4:
            throw r1
        La5:
            r0 = r2
            r3 = r0
        La7:
            if (r2 == 0) goto Lac
            r2.close()     // Catch: java.io.IOException -> Lac
        Lac:
            if (r0 == 0) goto Lb1
            r0.close()     // Catch: java.io.IOException -> Lb1
        Lb1:
            if (r3 == 0) goto Lb4
            goto L89
        Lb4:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byakv.z.SoftDecTool.b():int");
    }

    @HungeonFlag
    public static native Object b(int i, Object[] objArr);

    public static native byte[] bc(int i, byte[] bArr);

    @DungeonFlag
    public static synchronized Object cn(int i, Object[] objArr) {
        synchronized (SoftDecTool.class) {
            if (!lg.ix()) {
                return null;
            }
            return b(i, objArr);
        }
    }

    @DungeonFlag
    public static void cs(String str) {
        SharedPreferences sharedPreferences = getSharedPreferences(SP_NAME);
        if (sharedPreferences != null) {
            sharedPreferences.edit().putString("sofchara", str).putLong("t", System.currentTimeMillis()).apply();
        }
    }

    @DungeonFlag
    public static String dgb() {
        StringBuilder sb = new StringBuilder();
        sb.append(st(Build.BOARD, "ro.product.board"));
        sb.append(st(Build.MODEL, "ro.product.model"));
        sb.append(st(Build.VERSION.RELEASE, "ro.build.version.release"));
        sb.append(st(Build.MANUFACTURER, "ro.product.manufacturer"));
        sb.append(st(Build.DISPLAY, "ro.build.display.id"));
        long j = Build.TIME;
        long parseLong = Long.parseLong(re.st("ro.build.date.utc", "-1"));
        if (j == -1000 || parseLong == -1) {
            sb.append("00");
        } else {
            if (String.valueOf(j).length() >= 10) {
                sb.append(Long.parseLong(String.valueOf(j).substring(0, 10)) == parseLong ? 0 : 1);
            } else {
                sb.append(1);
            }
            sb.append(j == parseLong * 1000 ? 0 : 1);
        }
        return sb.toString();
    }

    @DungeonFlag
    public static String dn() {
        try {
            return Settings.Secure.getString(re.l().getContentResolver(), "bluetooth_name");
        } catch (Throwable unused) {
            return "-1";
        }
    }

    @DungeonFlag
    public static long fi() {
        try {
            return re.l().getPackageManager().getPackageInfo(re.l().getPackageName(), 0).firstInstallTime / 1000;
        } catch (PackageManager.NameNotFoundException e) {
            ax.st(e);
            return 0L;
        }
    }

    @DungeonFlag
    public static long fr() {
        SharedPreferences sharedPreferences = getSharedPreferences(SP_NAME);
        if (sharedPreferences == null) {
            return 0L;
        }
        long j = sharedPreferences.getLong("frt", 0L);
        if (j != 0) {
            return j;
        }
        long currentTimeMillis = System.currentTimeMillis() / 1000;
        sharedPreferences.edit().putLong("frt", currentTimeMillis).apply();
        return currentTimeMillis;
    }

    @DungeonFlag
    public static String gc() {
        SharedPreferences sharedPreferences = getSharedPreferences(SP_NAME);
        if (sharedPreferences != null) {
            String string = sharedPreferences.getString("sofchara", "");
            long j = sharedPreferences.getLong("t", 0L);
            if (j != 0 && !TextUtils.isEmpty(string) && System.currentTimeMillis() - j <= 300000) {
                return string;
            }
        }
        return "";
    }

    @DungeonFlag
    public static JSONObject gdh() {
        try {
            SharedPreferences sharedPreferences = getSharedPreferences(SP_NAME);
            if (sharedPreferences == null || sharedPreferences.getBoolean("reported_devicehardware_2", false) || re.l() == null || st(re.l().getPackageManager().getPackageInfo(re.l().getPackageName(), 0).firstInstallTime, System.currentTimeMillis())) {
                return null;
            }
            String st2 = re.st("gsm.version.baseband", "");
            String st3 = re.st("ro.build.fingerprint", "");
            String property = System.getProperty("os.version");
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("radio", st2);
            jSONObject.put("fp", st3);
            jSONObject.put("kernel", property);
            jSONObject.put(a.k, re.st("ro.build.display.id", ""));
            jSONObject.put("build_id", re.st("ro.build.id", ""));
            jSONObject.put("incremental", re.st("ro.build.version.incremental", ""));
            jSONObject.put("compiling_time", re.st("ro.build.date.utc", ""));
            sharedPreferences.edit().putBoolean("reported_devicehardware_2", true).apply();
            return jSONObject;
        } catch (Throwable unused) {
            return null;
        }
    }

    public static SharedPreferences getSharedPreferences(String str) {
        if (st == null) {
            try {
                Context l2 = re.l();
                if (l2 != null && str != null) {
                    Context createDeviceProtectedStorageContext = l2.createDeviceProtectedStorageContext();
                    if (!createDeviceProtectedStorageContext.moveSharedPreferencesFrom(l2, str)) {
                        ax.ix("HARLOG", "Failed to move shared preferences.");
                    }
                    st = ix.ix(createDeviceProtectedStorageContext, str, 0);
                }
                return null;
            } catch (Exception unused) {
            }
        }
        return st;
    }

    public static String getss() {
        boolean z;
        SensorManager sensorManager;
        List<Sensor> sensorList;
        SharedPreferences sharedPreferences = getSharedPreferences(SP_NAME);
        String string = sharedPreferences.getString("sensor_fingerprint", null);
        int i = 0;
        if (string == null || string.isEmpty()) {
            string = null;
            z = false;
        } else {
            z = true;
        }
        boolean st2 = st(System.currentTimeMillis(), sharedPreferences.getLong("last_sensor_hash_time", 0L));
        if (!st2) {
            ix = false;
        }
        if (!ix && (!z || !st2)) {
            ix = true;
            try {
                dm re = re.re();
                JSONObject jSONObject = new JSONObject();
                if (re != null && (sensorManager = (SensorManager) re.l().getSystemService(bm.ac)) != null && (sensorList = sensorManager.getSensorList(-1)) != null && !sensorList.isEmpty()) {
                    ArrayList arrayList = new ArrayList();
                    JSONArray jSONArray = new JSONArray();
                    for (Sensor sensor : sensorList) {
                        if (sensor != null) {
                            i++;
                            if (i > 100) {
                                break;
                            }
                            arrayList.add(l(sensor.getName() + HiAnalyticsConstant.REPORT_VAL_SEPARATOR + sensor.getVendor() + HiAnalyticsConstant.REPORT_VAL_SEPARATOR + sensor.getVersion()));
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put("name", sensor.getName());
                            jSONObject2.put("vendor", sensor.getVendor());
                            jSONObject2.put("version", sensor.getVersion());
                            jSONArray.put(jSONObject2);
                        }
                    }
                    if (arrayList.isEmpty()) {
                        return null;
                    }
                    Collections.sort(arrayList);
                    StringBuilder sb = new StringBuilder();
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        sb.append((String) it.next());
                        sb.append(HiAnalyticsConstant.REPORT_VAL_SEPARATOR);
                    }
                    String k2 = k(sb.toString());
                    sharedPreferences.edit().putString("sensor_fingerprint", k2).putLong("last_sensor_hash_time", System.currentTimeMillis()).apply();
                    jSONObject.put("sensors", jSONArray);
                    jSONObject.put("sensor_fingerprint", k2);
                    re.st("device_hardware_sensor", jSONObject);
                }
            } catch (Throwable th) {
                ax.st(th);
            }
        }
        return string;
    }

    @DungeonFlag
    public static String getwvid() {
        if (k != null) {
            return k;
        }
        if (!l.compareAndSet(false, true)) {
            return null;
        }
        mi.ix(new com.byazt.id.lg("wvid") { // from class: com.byakv.z.SoftDecTool.2
            @Override // java.lang.Runnable
            public void run() {
                try {
                    MediaDrm mediaDrm = new MediaDrm(UUID.fromString("edef8ba9-79d6-4ace-a3c8-27dcd51d21ed"));
                    byte[] propertyByteArray = mediaDrm.getPropertyByteArray("deviceUniqueId");
                    mediaDrm.release();
                    if (propertyByteArray == null || propertyByteArray.length <= 0) {
                        return;
                    }
                    String unused = SoftDecTool.k = SoftDecTool.k(SoftDecTool.ix(propertyByteArray));
                } catch (Throwable unused2) {
                    SoftDecTool.l.set(false);
                }
            }
        });
        return null;
    }

    @DungeonFlag
    public static synchronized int h(String str, boolean z) {
        synchronized (SoftDecTool.class) {
            try {
                SharedPreferences sharedPreferences = getSharedPreferences(SP_NAME);
                int i = sharedPreferences.getInt(str, 0);
                if (!z) {
                    return i;
                }
                int i2 = i + 1;
                sharedPreferences.edit().putInt(str, i2).apply();
                return i2;
            } catch (Throwable th) {
                ax.st(th);
                return -1;
            }
        }
    }

    @DungeonFlag
    public static int hv() {
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) re.l().getSystemService("connectivity");
            return connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork()).hasCapability(15) ? 0 : 1;
        } catch (Throwable unused) {
            return -1;
        }
    }

    @DungeonFlag
    public static String i() {
        int i = eb + 1;
        eb = i;
        if (i != 2) {
            return "2";
        }
        try {
            AccessibilityManager accessibilityManager = (AccessibilityManager) re.l().getSystemService("accessibility");
            TreeSet treeSet = new TreeSet();
            for (AccessibilityServiceInfo accessibilityServiceInfo : accessibilityManager.getInstalledAccessibilityServiceList()) {
                treeSet.add(String.format("%s#%s", accessibilityServiceInfo.getResolveInfo().serviceInfo.packageName, accessibilityServiceInfo.getResolveInfo().serviceInfo.name));
            }
            JSONArray jSONArray = new JSONArray((Collection) treeSet);
            SharedPreferences sharedPreferences = getSharedPreferences(SP_NAME);
            String jSONArray2 = jSONArray.toString();
            String format = new SimpleDateFormat("yyyy-MM-dd").format(new Date());
            String string = sharedPreferences.getString("iacba", "");
            String string2 = sharedPreferences.getString("date", "1970-01-01");
            if (string.equals(jSONArray.toString()) && format.equals(string2)) {
                return "2";
            }
            sharedPreferences.edit().putString("iacba", jSONArray2).apply();
            sharedPreferences.edit().putString("date", format).apply();
            return jSONArray2;
        } catch (Throwable th) {
            ax.st(th);
            return "-1";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String k(String str) throws Exception {
        return ix(Arrays.copyOf(MessageDigest.getInstance("SHA-256").digest(str.getBytes(StandardCharsets.UTF_8)), 16));
    }

    @DungeonFlag
    public static String kv() {
        return System.getProperty("os.version");
    }

    private static String l(String str) throws Exception {
        return ix(MessageDigest.getInstance("SHA-256").digest(str.getBytes(StandardCharsets.UTF_8)));
    }

    @DungeonFlag
    public static String p() {
        return ix.st(re.l()).getPath();
    }

    @DungeonFlag
    public static String prx() {
        String property = System.getProperty("http.proxyHost");
        String property2 = System.getProperty("http.proxyPort");
        return (TextUtils.isEmpty(property) && TextUtils.isEmpty(property2)) ? "" : String.format("%s:%s", property, property2);
    }

    @DungeonFlag
    public static void rsd(final String str) {
        com.byazt.hd.lg.st().postDelayed(new Runnable() { // from class: com.byakv.z.SoftDecTool.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    dm re = re.re();
                    if (re != null) {
                        JSONObject gdh = SoftDecTool.gdh();
                        if (gdh == null && !TextUtils.isEmpty(str)) {
                            gdh = new JSONObject();
                        }
                        if (gdh != null) {
                            if (!TextUtils.isEmpty(str)) {
                                gdh.put("rd2", str);
                            }
                            re.st("device_hardware", gdh);
                        }
                    }
                } catch (Throwable th) {
                    ax.st(th);
                }
            }
        }, SilenceSkippingAudioProcessor.DEFAULT_PADDING_SILENCE_US);
    }

    public static JSONObject t() {
        try {
            if (System.currentTimeMillis() - LastReportTooltypeTime <= 3000 || codeIdCountMap.isEmpty()) {
                return null;
            }
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            for (Map.Entry<Integer, Integer> entry : codeIdCountMap.entrySet()) {
                jSONObject2.put(String.valueOf(entry.getKey()), entry.getValue());
            }
            jSONObject.put("ctt", jSONObject2);
            LastReportTooltypeTime = System.currentTimeMillis();
            codeIdCountMap.clear();
            return jSONObject;
        } catch (Throwable unused) {
            return null;
        }
    }

    @DungeonFlag
    public static long tft() {
        return re.mi();
    }

    @DungeonFlag
    public static int trc() {
        return re.dm();
    }

    @DungeonFlag
    public static int u() {
        UsbAccessory[] accessoryList = ((UsbManager) re.l().getSystemService("usb")).getAccessoryList();
        return (accessoryList == null || accessoryList.length == 0) ? 0 : 1;
    }

    public static void ua() {
        SharedPreferences sharedPreferences = getSharedPreferences(SP_NAME);
        if (sharedPreferences != null) {
            acs = sharedPreferences.getFloat("acs", -1.0f);
            act = sharedPreferences.getLong(SocialConstants.PARAM_ACT, 0L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String ix(byte[] bArr) {
        StringBuilder sb = new StringBuilder();
        for (byte b : bArr) {
            sb.append(String.format("%02x", Byte.valueOf(b)));
        }
        return sb.toString();
    }

    @DungeonFlag
    private static String st(InputStream inputStream) {
        int i;
        try {
            byte[] bArr = new byte[8192];
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            while (true) {
                int read = inputStream.read(bArr);
                if (read == -1) {
                    break;
                }
                messageDigest.update(bArr, 0, read);
            }
            byte[] digest = messageDigest.digest();
            StringBuilder sb = new StringBuilder(digest.length * 2);
            for (byte b : digest) {
                int i2 = b & 255;
                if (i2 < 16) {
                    sb.append("0");
                }
                sb.append(Integer.toHexString(i2));
            }
            return sb.toString();
        } catch (UnsupportedEncodingException e) {
            throw new RuntimeException("UnsupportedEncodingException", e);
        } catch (IOException e2) {
            ax.st(e2);
            return "";
        } catch (NoSuchAlgorithmException e3) {
            throw new RuntimeException("NoSuchAlgorithmException", e3);
        }
    }

    public static void ua(double d, long j) {
        acs = d;
        act = j;
        SharedPreferences sharedPreferences = getSharedPreferences(SP_NAME);
        if (sharedPreferences != null) {
            sharedPreferences.edit().putFloat("acs", (float) d).putLong(SocialConstants.PARAM_ACT, j).apply();
        }
    }

    private static boolean st(long j, long j2) {
        long j3 = j2 - j;
        return j3 < 86400000 && j3 > -86400000 && st(j) == st(j2);
    }

    private static long st(long j) {
        return (j + TimeZone.getDefault().getOffset(j)) / 86400000;
    }

    @DungeonFlag
    private static int st(String str, String str2) {
        String st2 = re.st(str2, "unknown");
        return (str.equals("unknown") || st2.equals("unknown") || str.equals(st2)) ? 0 : 1;
    }
}
