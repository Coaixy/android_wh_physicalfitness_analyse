package com.igexin.push.g;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.location.Location;
import android.media.MediaDrm;
import android.net.wifi.ScanResult;
import android.net.wifi.WifiInfo;
import android.os.Build;
import android.os.RemoteException;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.Pair;
import com.getui.gtc.api.GtcManager;
import com.getui.gtc.api.OnDycEnableChangedListener;
import com.getui.gtc.base.util.CommonUtil;
import com.getui.gtc.dim.Caller;
import com.getui.gtc.dim.DimManager;
import com.getui.gtc.dim.DimRequest;
import com.getui.gtc.dim.bean.GtWifiInfo;
import com.huawei.openalliance.ad.views.PPSLabelView;
import com.igexin.assist.util.AssistUtils;
import com.igexin.push.g.f;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class o {

    /* renamed from: a, reason: collision with root package name */
    public static final String f6301a = "PhoneInfoUtils";
    public static final String b = "";
    static boolean c = false;
    private static volatile PackageInfo d;
    private static String e;

    private static Location A() {
        try {
            return (Location) DimManager.getInstance().get(new DimRequest.Builder().key(f.a.C).caller(Caller.PUSH).build());
        } catch (Throwable unused) {
            return null;
        }
    }

    public static int a(Context context) {
        try {
            return c(context).applicationInfo.targetSdkVersion;
        } catch (Exception e2) {
            com.igexin.c.a.c.a.a(e2);
            return 0;
        }
    }

    public static ApplicationInfo b(Context context) {
        try {
            return c(context).applicationInfo;
        } catch (PackageManager.NameNotFoundException e2) {
            com.igexin.c.a.c.a.a(e2);
            return null;
        }
    }

    private static PackageInfo c(Context context) throws PackageManager.NameNotFoundException {
        if (d != null) {
            com.igexin.c.a.c.a.b(f6301a, "getSelfPackageInfo cache");
            return d;
        }
        synchronized (o.class) {
            try {
                if (d == null) {
                    d = context.getPackageManager().getPackageInfo(context.getPackageName(), 128);
                    com.igexin.c.a.c.a.b(f6301a, "getSelfPackageInfo");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return d;
    }

    public static String d() {
        return Build.BRAND;
    }

    public static String e() {
        return Build.MODEL;
    }

    public static String f() {
        try {
            return (String) DimManager.getInstance().get(new DimRequest.Builder().key(f.a.f).caller(Caller.PUSH).build());
        } catch (Exception e2) {
            com.igexin.c.a.c.a.a(e2);
            return "";
        }
    }

    public static String g() {
        try {
            return (String) DimManager.getInstance().get(new DimRequest.Builder().key(f.a.b).caller(Caller.PUSH).build());
        } catch (Exception e2) {
            com.igexin.c.a.c.a.a(e2);
            return "";
        }
    }

    public static String h() {
        try {
            return (String) DimManager.getInstance().get(new DimRequest.Builder().key(f.a.q).caller(Caller.PUSH).build());
        } catch (Exception e2) {
            com.igexin.c.a.c.a.a(e2);
            return "";
        }
    }

    public static String i() {
        try {
            return (String) DimManager.getInstance().get(new DimRequest.Builder().key(f.a.r).caller(Caller.PUSH).build());
        } catch (Exception e2) {
            com.igexin.c.a.c.a.a(e2);
            return "";
        }
    }

    public static List<ScanResult> j() {
        try {
            return (List) DimManager.getInstance().get(new DimRequest.Builder().key(f.a.G).caller(Caller.PUSH).build());
        } catch (Exception e2) {
            com.igexin.c.a.c.a.a(e2);
            return null;
        }
    }

    public static String k() {
        try {
            return Build.SUPPORTED_ABIS[0];
        } catch (Throwable th) {
            com.igexin.c.a.c.a.a(th);
            return "";
        }
    }

    public static boolean l() {
        try {
            if (!com.igexin.push.config.d.G.contains("*")) {
                return Arrays.asList(com.igexin.push.config.d.G.toUpperCase().split(",")).contains(Build.BRAND.toUpperCase());
            }
            com.igexin.c.a.c.a.a("PhoneInfoUtils|delAlarm all", new Object[0]);
            return true;
        } catch (Exception e2) {
            com.igexin.c.a.c.a.a(e2);
            com.igexin.c.a.c.a.a("PhoneInfoUtils|delAlarm " + com.igexin.push.config.d.G + " err " + e2.toString(), new Object[0]);
            return false;
        }
    }

    public static String m() {
        String str;
        try {
            str = (String) DimManager.getInstance().get(new DimRequest.Builder().key(f.a.l).caller(Caller.PUSH).build());
        } catch (Exception e2) {
            com.igexin.c.a.c.a.a(e2);
            str = null;
        }
        if (!TextUtils.isEmpty(str) && !str.equals(com.igexin.push.core.e.h)) {
            com.igexin.push.core.e.h = str;
        }
        return str;
    }

    public static String n() {
        try {
            return c(com.igexin.push.core.e.l).versionName;
        } catch (PackageManager.NameNotFoundException e2) {
            com.igexin.c.a.c.a.a(e2);
            return "";
        }
    }

    public static long o() {
        try {
            return c(com.igexin.push.core.e.l).versionCode;
        } catch (PackageManager.NameNotFoundException e2) {
            com.igexin.c.a.c.a.a(e2);
            return 0L;
        }
    }

    public static String p() {
        try {
            return (String) DimManager.getInstance().get(new DimRequest.Builder().key(f.a.H).caller(Caller.PUSH).build());
        } catch (Throwable th) {
            com.igexin.c.a.c.a.a("PhoneInfoUtils|".concat(String.valueOf(th)), new Object[0]);
            return "";
        }
    }

    public static String q() {
        try {
            byte[] propertyByteArray = new MediaDrm(new UUID(-1301668207276963122L, -6645017420763422227L)).getPropertyByteArray("deviceUniqueId");
            if (propertyByteArray == null) {
                return "";
            }
            StringBuilder sb = new StringBuilder();
            for (byte b2 : propertyByteArray) {
                sb.append(String.format("%02x", Byte.valueOf(b2)));
            }
            return sb.toString();
        } catch (Error | Exception unused) {
            return "";
        }
    }

    public static String r() {
        try {
            Context context = com.igexin.push.core.e.l;
            if (!CommonUtil.hasPermission(context, "android.permission.READ_PHONE_STATE", false)) {
                return "";
            }
            TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
            switch (telephonyManager != null ? telephonyManager.getDataNetworkType() : 0) {
            }
            return "";
        } catch (Throwable th) {
            com.igexin.c.a.c.a.a(th);
            return "";
        }
    }

    public static void s() {
        if (d.b("3.2.16.0")) {
            return;
        }
        GtcManager.getInstance().addOnDycEnableChangedListener(com.igexin.push.core.e.l, new OnDycEnableChangedListener.Stub() { // from class: com.igexin.push.g.o.1
            @Override // com.getui.gtc.api.OnDycEnableChangedListener
            public final void onDycEnableChanged(final Map map) throws RemoteException {
                if (map == null || o.c) {
                    return;
                }
                o.c = true;
                com.igexin.c.a.b.e.a().a((com.igexin.c.a.d.f) new com.igexin.push.f.d() { // from class: com.igexin.push.g.o.1.1
                    @Override // com.igexin.push.f.d
                    public final void b() {
                        try {
                            Object obj = map.get(f.a.l);
                            Boolean bool = Boolean.TRUE;
                            if (Objects.equals(obj, bool)) {
                                if (com.igexin.push.core.e.u) {
                                    com.igexin.push.core.a.b.d().i();
                                } else {
                                    com.igexin.push.core.e.aM = true;
                                }
                            }
                            if (Objects.equals(map.get(f.a.O), bool)) {
                                com.igexin.push.core.c.a.a().a(false);
                            }
                        } catch (Throwable th) {
                            com.igexin.c.a.c.a.a(th);
                        }
                    }
                }, false, true);
            }
        });
    }

    public static String t() {
        try {
            Class<?> a2 = p.a("com.getui.oneid.OneIDManager");
            Object invoke = p.a(a2, "getInstance", new Class[0]).invoke(null, null);
            Class<?> a3 = p.a("com.getui.oneid.OneResponse");
            Method a4 = p.a(a2, "getOneResponse", new Class[0]);
            a4.setAccessible(true);
            Object invoke2 = a4.invoke(invoke, null);
            if (invoke2 == null) {
                return "";
            }
            Method a5 = p.a(a3, "getOneAID", new Class[0]);
            a5.setAccessible(true);
            Object invoke3 = a5.invoke(invoke2, null);
            return invoke3 instanceof String ? (String) invoke3 : "";
        } catch (Throwable th) {
            com.igexin.c.a.c.a.b("getOneId error", th.toString());
            return "";
        }
    }

    private static String u() {
        try {
            return (String) DimManager.getInstance().get(new DimRequest.Builder().key(f.a.e).caller(Caller.PUSH).build());
        } catch (Exception e2) {
            com.igexin.c.a.c.a.a(e2);
            return "";
        }
    }

    private static String v() {
        String str;
        if (!TextUtils.isEmpty(e)) {
            return e;
        }
        try {
            str = Build.BRAND;
        } catch (Throwable th) {
            com.igexin.c.a.c.a.a(th);
        }
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        String lowerCase = str.toLowerCase();
        HashMap hashMap = new HashMap();
        hashMap.put(AssistUtils.BRAND_HW, "ro.build.version.emui");
        hashMap.put("blackshark", "ro.build.version.incremental");
        hashMap.put("redmi", "ro.build.version.incremental");
        hashMap.put("xiaomi", "ro.build.version.incremental");
        hashMap.put("samsang", "ro.build.version.incremental");
        hashMap.put(AssistUtils.BRAND_VIVO, "ro.vivo.os.version");
        hashMap.put(AssistUtils.BRAND_OPPO, "ro.build.version.opporom");
        hashMap.put(AssistUtils.BRAND_MZ, "ro.build.display.id");
        hashMap.put("lenovo", "ro.build.version.incremental");
        hashMap.put("smartisan", "ro.modversion");
        hashMap.put("htc", "ro.build.sense.version");
        hashMap.put("oneplus", "ro.rom.version");
        hashMap.put("yunos", "ro.cta.yunos.version");
        hashMap.put("360", "ro.build.uiversion");
        hashMap.put("nubia", "ro.build.rom.internal.id");
        if (hashMap.containsKey(lowerCase)) {
            String a2 = a((String) hashMap.get(lowerCase), "");
            e = a2;
            return a2;
        }
        return "";
    }

    private static boolean w() {
        return Build.VERSION.SDK_INT > 28;
    }

    private static String x() {
        return (String) DimManager.getInstance().get(new DimRequest.Builder().key(f.a.u).caller(Caller.PUSH).build());
    }

    private static String y() {
        try {
            return (String) DimManager.getInstance().get(new DimRequest.Builder().key(f.a.J).caller(Caller.PUSH).build());
        } catch (Exception e2) {
            com.igexin.c.a.c.a.a(e2);
            return "";
        }
    }

    private static Location z() {
        try {
            return (Location) DimManager.getInstance().get(new DimRequest.Builder().key(f.a.B).caller(Caller.PUSH).build());
        } catch (Throwable unused) {
            return null;
        }
    }

    private static String a(String str, String str2) {
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(Runtime.getRuntime().exec("getprop" + PPSLabelView.Code + str).getInputStream()));
            String str3 = "";
            while (true) {
                String readLine = bufferedReader.readLine();
                if (readLine == null) {
                    return str3;
                }
                str3 = str3 + readLine;
            }
        } catch (Exception unused) {
            return str2;
        }
    }

    public static Pair<String, String> b() {
        try {
            if (!com.igexin.push.config.d.X || d.b("3.1.12.0")) {
                com.igexin.c.a.c.a.b(f6301a, "use wf");
                WifiInfo wifiInfo = (WifiInfo) DimManager.getInstance().get(new DimRequest.Builder().key(f.a.F).caller(Caller.PUSH).build());
                if (wifiInfo == null) {
                    return null;
                }
                return Pair.create(wifiInfo.getSSID(), wifiInfo.getBSSID());
            }
            com.igexin.c.a.c.a.b(f6301a, "use gt wf");
            GtWifiInfo parseJson = GtWifiInfo.parseJson((String) DimManager.getInstance().get(new DimRequest.Builder().key(f.a.I).caller(Caller.PUSH).build()));
            if (parseJson == null) {
                return null;
            }
            return Pair.create(parseJson.getSSID(), parseJson.getBSSID());
        } catch (Exception e2) {
            com.igexin.c.a.c.a.a(e2);
            return null;
        }
    }

    public static String c() {
        try {
            return (String) DimManager.getInstance().get(new DimRequest.Builder().key(f.a.j).caller(Caller.PUSH).build());
        } catch (Exception e2) {
            com.igexin.c.a.c.a.a(e2);
            return "";
        }
    }

    public static List<PackageInfo> a() {
        List<PackageInfo> list;
        try {
            list = (List) DimManager.getInstance().get(new DimRequest.Builder().key(f.a.O).caller(Caller.PUSH).build());
        } catch (Throwable th) {
            com.igexin.c.a.c.a.a(th);
            list = null;
        }
        return list == null ? Collections.emptyList() : list;
    }
}
