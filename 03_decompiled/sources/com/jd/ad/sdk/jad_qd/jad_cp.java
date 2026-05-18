package com.jd.ad.sdk.jad_qd;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.hardware.usb.UsbDevice;
import android.hardware.usb.UsbManager;
import android.net.ConnectivityManager;
import android.net.Network;
import android.text.TextUtils;
import androidx.core.content.ContextCompat;
import com.acse.ottn.p3;
import com.kuaishou.weapon.p0.g;
import java.io.File;
import java.lang.reflect.Method;
import java.math.BigInteger;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class jad_cp {
    public static final List<String> jad_an = Arrays.asList("com.kingroot.kinguser", "MobileSubstrate", "libhooker", "Cephei.framework", "frida-agent-32.so", "liblhooker64.so", "libnathook.so", "io.virtualapp.sandvxposed64", "me.weishu.exp", "zygisk", "libsandhook", "frida", "zorro.dylib", "AXJ.dylib", "com.yztc.studio");
    public static final List<String> jad_bo = Arrays.asList("com_yztc_studio_plugin", "com.miui.miuibbs", "com_wtkj_app_clicker", "com_github_uiautomator", "com_uwish_app");

    /* JADX WARN: Can't wrap try/catch for region: R(51:0|1|2|(1:4)(1:141)|5|(1:7)(1:140)|8|(1:10)(1:139)|(1:12)(1:138)|13|(1:137)(1:17)|(1:19)(1:136)|20|(1:135)(1:24)|25|26|(1:133)(1:30)|(2:32|(32:34|(29:37|(1:39)(1:129)|40|(1:42)(1:128)|43|(1:45)(1:127)|46|(3:105|106|(3:110|(2:112|(1:121)(1:119))|125))|48|(1:50)(1:104)|51|52|53|(3:56|(1:58)(1:99)|54)|100|101|(1:60)(1:98)|61|(5:64|65|(1:69)(0)|72|62)|97|96|73|(1:75)(1:90)|76|(1:78)(1:89)|79|(1:88)(1:83)|84|85)|130|(0)(0)|40|(0)(0)|43|(0)(0)|46|(0)|48|(0)(0)|51|52|53|(1:54)|100|101|(0)(0)|61|(1:62)|97|96|73|(0)(0)|76|(0)(0)|79|(1:81)|88|84|85))|132|(30:37|(0)(0)|40|(0)(0)|43|(0)(0)|46|(0)|48|(0)(0)|51|52|53|(1:54)|100|101|(0)(0)|61|(1:62)|97|96|73|(0)(0)|76|(0)(0)|79|(0)|88|84|85)|130|(0)(0)|40|(0)(0)|43|(0)(0)|46|(0)|48|(0)(0)|51|52|53|(1:54)|100|101|(0)(0)|61|(1:62)|97|96|73|(0)(0)|76|(0)(0)|79|(0)|88|84|85|(1:(0))) */
    /* JADX WARN: Removed duplicated region for block: B:104:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x00c5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:127:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x00ad A[Catch: Exception -> 0x0199, TryCatch #1 {Exception -> 0x0199, blocks: (B:2:0x0000, B:8:0x001d, B:13:0x002f, B:15:0x003d, B:20:0x004b, B:22:0x0058, B:24:0x005e, B:40:0x0095, B:42:0x00a6, B:43:0x00b5, B:46:0x00bc, B:51:0x00fc, B:61:0x012e, B:73:0x0160, B:76:0x0169, B:79:0x0179, B:81:0x0182, B:84:0x018e, B:96:0x015e, B:95:0x015b, B:128:0x00ad, B:135:0x0062, B:139:0x0024, B:141:0x000e, B:65:0x013c, B:67:0x014a, B:69:0x0153, B:72:0x0158), top: B:1:0x0000, inners: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00a6 A[Catch: Exception -> 0x0199, TryCatch #1 {Exception -> 0x0199, blocks: (B:2:0x0000, B:8:0x001d, B:13:0x002f, B:15:0x003d, B:20:0x004b, B:22:0x0058, B:24:0x005e, B:40:0x0095, B:42:0x00a6, B:43:0x00b5, B:46:0x00bc, B:51:0x00fc, B:61:0x012e, B:73:0x0160, B:76:0x0169, B:79:0x0179, B:81:0x0182, B:84:0x018e, B:96:0x015e, B:95:0x015b, B:128:0x00ad, B:135:0x0062, B:139:0x0024, B:141:0x000e, B:65:0x013c, B:67:0x014a, B:69:0x0153, B:72:0x0158), top: B:1:0x0000, inners: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0115 A[Catch: Exception -> 0x0128, TRY_LEAVE, TryCatch #2 {Exception -> 0x0128, blocks: (B:53:0x00ff, B:54:0x010f, B:56:0x0115), top: B:52:0x00ff }] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x013c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0182 A[Catch: Exception -> 0x0199, TryCatch #1 {Exception -> 0x0199, blocks: (B:2:0x0000, B:8:0x001d, B:13:0x002f, B:15:0x003d, B:20:0x004b, B:22:0x0058, B:24:0x005e, B:40:0x0095, B:42:0x00a6, B:43:0x00b5, B:46:0x00bc, B:51:0x00fc, B:61:0x012e, B:73:0x0160, B:76:0x0169, B:79:0x0179, B:81:0x0182, B:84:0x018e, B:96:0x015e, B:95:0x015b, B:128:0x00ad, B:135:0x0062, B:139:0x0024, B:141:0x000e, B:65:0x013c, B:67:0x014a, B:69:0x0153, B:72:0x0158), top: B:1:0x0000, inners: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x012d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String jad_an(android.content.Context r10, java.lang.String r11) {
        /*
            Method dump skipped, instructions count: 410
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.jd.ad.sdk.jad_qd.jad_cp.jad_an(android.content.Context, java.lang.String):java.lang.String");
    }

    public static Boolean jad_bo() {
        String str;
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            str = (String) cls.getDeclaredMethod(p3.f, String.class).invoke(cls, "sys.usb.config");
        } catch (Exception e) {
            e.printStackTrace();
            str = null;
        }
        return (str == null || !str.contains("adb")) ? Boolean.FALSE : Boolean.TRUE;
    }

    public static String jad_cp(Context context) {
        String str;
        ApplicationInfo applicationInfo;
        try {
            StringBuilder sb = new StringBuilder();
            PackageManager packageManager = context.getPackageManager();
            if (packageManager != null) {
                int i = 0;
                while (true) {
                    List<String> list = jad_bo;
                    if (i >= list.size()) {
                        break;
                    }
                    String str2 = list.get(i);
                    if (!TextUtils.isEmpty(str2) && (applicationInfo = packageManager.getApplicationInfo(str2, 0)) != null && (applicationInfo.flags & 2097152) == 0) {
                        str = "1";
                        sb.append(str);
                        i++;
                    }
                    str = "0";
                    sb.append(str);
                    i++;
                }
            }
            if (!TextUtils.isEmpty(sb)) {
                return jad_an(sb.toString());
            }
        } catch (Exception unused) {
        }
        return "NA";
    }

    public static String jad_dq() {
        try {
            String jad_an2 = com.jd.ad.sdk.jad_il.jad_an.jad_an();
            if (TextUtils.isEmpty(jad_an2)) {
                return "NA";
            }
            StringBuilder sb = new StringBuilder();
            int i = 0;
            while (true) {
                List<String> list = jad_an;
                if (i >= list.size()) {
                    return jad_an(sb.toString());
                }
                String str = list.get(i);
                sb.append((TextUtils.isEmpty(str) || !jad_an2.contains(str)) ? "0" : "1");
                i++;
            }
        } catch (Exception unused) {
            return "NA";
        }
    }

    public static boolean jad_er() {
        try {
            Socket socket = new Socket();
            socket.connect(new InetSocketAddress("localhost", 5073), 500);
            socket.close();
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    public static boolean jad_bo(Context context) {
        Network activeNetwork;
        if (ContextCompat.checkSelfPermission(context, g.b) == -1) {
            return false;
        }
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            if (connectivityManager != null && (activeNetwork = connectivityManager.getActiveNetwork()) != null && connectivityManager.getNetworkInfo(activeNetwork) != null) {
                return (System.getProperty("http.proxyHost") == null || System.getProperty("http.proxyPort") == null) ? false : true;
            }
            return false;
        } catch (SecurityException e) {
            e.printStackTrace();
        }
        return false;
    }

    public static String jad_cp() {
        try {
            StringBuilder sb = new StringBuilder();
            String str = "1";
            sb.append(jad_hu.jad_jt() == 1 ? "1" : "0");
            sb.append("0");
            if (jad_hu.jad_fs() != 1) {
                str = "0";
            }
            sb.append(str);
            return jad_an(sb.toString());
        } catch (Exception unused) {
            return "NA";
        }
    }

    public static String jad_bo(String str) {
        String str2;
        try {
            Class<?> loadClass = ClassLoader.getSystemClassLoader().loadClass("android.os.SystemProperties");
            Method method = loadClass.getMethod(p3.f, String.class);
            method.setAccessible(true);
            str2 = (String) method.invoke(loadClass, str);
        } catch (Exception unused) {
            str2 = "";
        }
        if (TextUtils.isEmpty(str2)) {
            return null;
        }
        return str2;
    }

    public static Boolean jad_an() {
        try {
            String[] strArr = {"/system/xbin/su", "/system/bin/su", "/sbin/su", "/su/bin/su"};
            for (int i = 0; i < 4; i++) {
                if (new File(strArr[i]).exists()) {
                    return Boolean.TRUE;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return Boolean.FALSE;
    }

    public static boolean jad_an(Context context) {
        try {
            if (!context.getPackageManager().hasSystemFeature("android.hardware.usb.host")) {
                return false;
            }
            UsbManager usbManager = (UsbManager) context.getSystemService("usb");
            Iterator<Map.Entry<String, UsbDevice>> it = usbManager.getDeviceList().entrySet().iterator();
            while (it.hasNext()) {
                UsbDevice value = it.next().getValue();
                if (usbManager.hasPermission(value) && value.getDeviceClass() == 8) {
                    return true;
                }
            }
            return false;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public static String jad_an(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return "NA";
            }
            return new BigInteger(str, 2).toString(16);
        } catch (Exception unused) {
            return "NA";
        }
    }
}
