package com.getui.gtc.dim.c;

import android.annotation.SuppressLint;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.location.Location;
import android.location.LocationManager;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.wifi.ScanResult;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.Parcel;
import android.os.RemoteException;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.Base64;
import com.alibaba.idst.nui.FileUtil;
import com.efs.sdk.base.core.util.NetworkUtil;
import com.getui.gtc.base.annotation.MutableMethod;
import com.getui.gtc.base.util.CommonUtil;
import com.getui.gtc.dim.c.d;
import com.hjq.permissions.Permission;
import com.igexin.assist.util.AssistUtils;
import com.kuaishou.weapon.p0.g;
import com.umeng.socialize.net.utils.SocializeProtocolConstants;
import java.io.BufferedReader;
import java.io.File;
import java.io.FilenameFilter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.lang.reflect.Field;
import java.net.NetworkInterface;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public final class a {
    private static final Map<String, String> c = new HashMap<String, String>() { // from class: com.getui.gtc.dim.c.a.1
        {
            put(AssistUtils.BRAND_HW, "ro.build.version.emui");
            put(AssistUtils.BRAND_HON, "ro.build.version.magic#ro.build.version.emui");
            put("xiaomi", "ro.build.version.incremental");
            put("redmi", "ro.build.version.incremental");
            put("blackshark", "ro.build.version.incremental");
            put("samsang", "ro.build.version.incremental");
            put(AssistUtils.BRAND_VIVO, "ro.vivo.os.version");
            put(AssistUtils.BRAND_OPPO, "ro.build.version.opporom#ro.build.version.oplusrom");
            put(AssistUtils.BRAND_MZ, "ro.build.display.id");
            put("lenovo", "ro.build.version.incremental");
            put("smartisan", "ro.modversion");
            put("htc", "ro.build.sense.version");
            put("oneplus", "ro.rom.version");
            put("yunos", "ro.cta.yunos.version");
            put("360", "ro.build.uiversion");
            put("nubia", "ro.build.rom.internal.id");
        }
    };

    /* renamed from: a, reason: collision with root package name */
    public static final Map<String, String> f4699a = new HashMap();
    private static final Map<String, String> d = new HashMap<String, String>() { // from class: com.getui.gtc.dim.c.a.2
        {
            put(AssistUtils.BRAND_HW, "com.android.permission.GET_INSTALLED_APP");
            put(AssistUtils.BRAND_HON, Permission.GET_INSTALLED_APPS);
        }
    };
    public static final Map<String, String> b = new HashMap();

    /* renamed from: com.getui.gtc.dim.c.a$a, reason: collision with other inner class name */
    public class ServiceConnectionC0401a implements ServiceConnection {

        /* renamed from: a, reason: collision with root package name */
        boolean f4700a = false;
        final LinkedBlockingQueue<IBinder> b = new LinkedBlockingQueue<>(1);

        @Override // android.content.ServiceConnection
        public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            try {
                this.b.put(iBinder);
            } catch (Throwable th) {
                com.getui.gtc.dim.e.b.a(th);
            }
        }

        @Override // android.content.ServiceConnection
        public final void onServiceDisconnected(ComponentName componentName) {
        }
    }

    public class b implements IInterface {

        /* renamed from: a, reason: collision with root package name */
        private final IBinder f4701a;

        public b(IBinder iBinder) {
            this.f4701a = iBinder;
        }

        public final String a() throws RemoteException {
            String str;
            Parcel obtain = Parcel.obtain();
            Parcel obtain2 = Parcel.obtain();
            try {
                try {
                    obtain.writeInterfaceToken("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
                    this.f4701a.transact(1, obtain, obtain2, 0);
                    obtain2.readException();
                    str = obtain2.readString();
                } catch (Exception e) {
                    com.getui.gtc.dim.e.b.a(e);
                    obtain2.recycle();
                    obtain.recycle();
                    str = null;
                }
                return str;
            } finally {
                obtain2.recycle();
                obtain.recycle();
            }
        }

        @Override // android.os.IInterface
        public final IBinder asBinder() {
            return this.f4701a;
        }
    }

    @MutableMethod
    @SuppressLint({"MissingPermission"})
    public static Location a(Context context, String str) {
        try {
            com.getui.gtc.dim.e.c.a(context, "network".equals(str) ? "android.permission.ACCESS_COARSE_LOCATION" : "android.permission.ACCESS_FINE_LOCATION", true);
            return ((LocationManager) context.getSystemService("location")).getLastKnownLocation(str);
        } catch (Throwable th) {
            com.getui.gtc.dim.e.b.a(th);
            return null;
        }
    }

    @MutableMethod
    public static String b() {
        try {
            return Build.BRAND;
        } catch (Throwable th) {
            com.getui.gtc.dim.e.b.a(th);
            return "";
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0059  */
    @com.getui.gtc.base.annotation.MutableMethod
    @android.annotation.SuppressLint({"MissingPermission"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int c(int r9, android.content.Context r10) {
        /*
            java.lang.String r0 = "_id"
            r1 = 0
            r2 = -1
            java.lang.String r3 = "android.permission.READ_PHONE_STATE"
            r4 = 1
            com.getui.gtc.dim.e.c.a(r10, r3, r4)     // Catch: java.lang.Throwable -> L54
            android.telephony.SubscriptionManager r3 = android.telephony.SubscriptionManager.from(r10)     // Catch: java.lang.Throwable -> L22
            android.telephony.SubscriptionInfo r3 = r3.getActiveSubscriptionInfoForSimSlotIndex(r9)     // Catch: java.lang.Throwable -> L22
            int r3 = r3.getSubscriptionId()     // Catch: java.lang.Throwable -> L22
            if (r3 == r2) goto L19
            goto L57
        L19:
            java.lang.RuntimeException r2 = new java.lang.RuntimeException     // Catch: java.lang.Throwable -> L21
            java.lang.String r4 = "invalid subId"
            r2.<init>(r4)     // Catch: java.lang.Throwable -> L21
            throw r2     // Catch: java.lang.Throwable -> L21
        L21:
            r2 = r3
        L22:
            android.content.ContentResolver r3 = r10.getContentResolver()     // Catch: java.lang.Throwable -> L54
            java.lang.String r10 = "content://telephony/siminfo"
            android.net.Uri r4 = android.net.Uri.parse(r10)     // Catch: java.lang.Throwable -> L54
            java.lang.String r10 = "sim_id"
            java.lang.String[] r5 = new java.lang.String[]{r0, r10}     // Catch: java.lang.Throwable -> L54
            java.lang.String r6 = "sim_id = ?"
            java.lang.String r9 = java.lang.String.valueOf(r9)     // Catch: java.lang.Throwable -> L54
            java.lang.String[] r7 = new java.lang.String[]{r9}     // Catch: java.lang.Throwable -> L54
            r8 = 0
            android.database.Cursor r1 = r3.query(r4, r5, r6, r7, r8)     // Catch: java.lang.Throwable -> L54
            if (r1 == 0) goto L56
            boolean r9 = r1.moveToFirst()     // Catch: java.lang.Throwable -> L54
            if (r9 == 0) goto L56
            int r9 = r1.getColumnIndex(r0)     // Catch: java.lang.Throwable -> L54
            int r3 = r1.getInt(r9)     // Catch: java.lang.Throwable -> L54
            goto L57
        L54:
            r9 = move-exception
            goto L5d
        L56:
            r3 = r2
        L57:
            if (r1 == 0) goto L66
            r1.close()
            goto L66
        L5d:
            com.getui.gtc.dim.e.b.a(r9)     // Catch: java.lang.Throwable -> L67
            if (r1 == 0) goto L65
            r1.close()
        L65:
            r3 = r2
        L66:
            return r3
        L67:
            r9 = move-exception
            if (r1 == 0) goto L6d
            r1.close()
        L6d:
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.getui.gtc.dim.c.a.c(int, android.content.Context):int");
    }

    @MutableMethod
    public static String d() {
        try {
            String b2 = b();
            if (!TextUtils.isEmpty(b2)) {
                String lowerCase = b2.toLowerCase();
                Map<String, String> map = f4699a;
                if (map.containsKey(lowerCase)) {
                    return com.getui.gtc.dim.e.c.a(map.get(lowerCase), "");
                }
                Map<String, String> map2 = c;
                if (map2.containsKey(lowerCase)) {
                    return com.getui.gtc.dim.e.c.a(map2.get(lowerCase), "");
                }
            }
            String e = e();
            if (!TextUtils.isEmpty(e)) {
                String lowerCase2 = e.toLowerCase();
                Map<String, String> map3 = f4699a;
                if (map3.containsKey(lowerCase2)) {
                    return com.getui.gtc.dim.e.c.a(map3.get(lowerCase2), "");
                }
                Map<String, String> map4 = c;
                if (map4.containsKey(lowerCase2)) {
                    return com.getui.gtc.dim.e.c.a(map4.get(lowerCase2), "");
                }
            }
        } catch (Throwable th) {
            com.getui.gtc.dim.e.b.a(th);
        }
        return "";
    }

    @MutableMethod
    public static String e() {
        try {
            return Build.MANUFACTURER;
        } catch (Throwable th) {
            com.getui.gtc.dim.e.b.a(th);
            return "";
        }
    }

    @MutableMethod
    public static String f() {
        try {
            return Build.VERSION.RELEASE;
        } catch (Throwable th) {
            com.getui.gtc.dim.e.b.a(th);
            return "";
        }
    }

    @MutableMethod
    @SuppressLint({"MissingPermission"})
    public static String g(Context context) {
        byte[] hardwareAddress;
        String str = "";
        try {
            Enumeration<NetworkInterface> networkInterfaces = NetworkInterface.getNetworkInterfaces();
            while (networkInterfaces.hasMoreElements()) {
                NetworkInterface nextElement = networkInterfaces.nextElement();
                if ("wlan0".equalsIgnoreCase(nextElement.getName()) && (hardwareAddress = nextElement.getHardwareAddress()) != null && hardwareAddress.length != 0) {
                    StringBuilder sb = new StringBuilder();
                    for (byte b2 : hardwareAddress) {
                        sb.append(String.format("%02X:", Byte.valueOf(b2)));
                    }
                    if (sb.length() > 0) {
                        sb.deleteCharAt(sb.length() - 1);
                    }
                    str = sb.toString();
                }
            }
        } catch (Throwable th) {
            com.getui.gtc.dim.e.b.a(th);
        }
        return str;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0092 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0093 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0097 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x009b A[RETURN] */
    @com.getui.gtc.base.annotation.MutableMethod
    @android.annotation.SuppressLint({"MissingPermission"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String h(android.content.Context r2) {
        /*
            java.lang.String r0 = "phone"
            java.lang.Object r2 = r2.getSystemService(r0)     // Catch: java.lang.Throwable -> L2f
            android.telephony.TelephonyManager r2 = (android.telephony.TelephonyManager) r2     // Catch: java.lang.Throwable -> L2f
            java.lang.String r2 = r2.getSimOperator()     // Catch: java.lang.Throwable -> L2f
            boolean r0 = android.text.TextUtils.isEmpty(r2)     // Catch: java.lang.Throwable -> L2f
            if (r0 != 0) goto La2
            int r0 = r2.hashCode()     // Catch: java.lang.Throwable -> L2f
            r1 = 49679479(0x2f60c77, float:3.6153606E-37)
            if (r0 == r1) goto L84
            r1 = 49679502(0x2f60c8e, float:3.6153657E-37)
            if (r0 == r1) goto L79
            switch(r0) {
                case 49679470: goto L6f;
                case 49679471: goto L65;
                case 49679472: goto L5b;
                case 49679473: goto L51;
                case 49679474: goto L47;
                case 49679475: goto L3c;
                case 49679476: goto L32;
                case 49679477: goto L25;
                default: goto L23;
            }     // Catch: java.lang.Throwable -> L2f
        L23:
            goto L8e
        L25:
            java.lang.String r0 = "46007"
            boolean r0 = r2.equals(r0)     // Catch: java.lang.Throwable -> L2f
            if (r0 == 0) goto L8e
            r0 = 3
            goto L8f
        L2f:
            r2 = move-exception
            goto L9f
        L32:
            java.lang.String r0 = "46006"
            boolean r0 = r2.equals(r0)     // Catch: java.lang.Throwable -> L2f
            if (r0 == 0) goto L8e
            r0 = 5
            goto L8f
        L3c:
            java.lang.String r0 = "46005"
            boolean r0 = r2.equals(r0)     // Catch: java.lang.Throwable -> L2f
            if (r0 == 0) goto L8e
            r0 = 8
            goto L8f
        L47:
            java.lang.String r0 = "46004"
            boolean r0 = r2.equals(r0)     // Catch: java.lang.Throwable -> L2f
            if (r0 == 0) goto L8e
            r0 = 2
            goto L8f
        L51:
            java.lang.String r0 = "46003"
            boolean r0 = r2.equals(r0)     // Catch: java.lang.Throwable -> L2f
            if (r0 == 0) goto L8e
            r0 = 7
            goto L8f
        L5b:
            java.lang.String r0 = "46002"
            boolean r0 = r2.equals(r0)     // Catch: java.lang.Throwable -> L2f
            if (r0 == 0) goto L8e
            r0 = 1
            goto L8f
        L65:
            java.lang.String r0 = "46001"
            boolean r0 = r2.equals(r0)     // Catch: java.lang.Throwable -> L2f
            if (r0 == 0) goto L8e
            r0 = 4
            goto L8f
        L6f:
            java.lang.String r0 = "46000"
            boolean r0 = r2.equals(r0)     // Catch: java.lang.Throwable -> L2f
            if (r0 == 0) goto L8e
            r0 = 0
            goto L8f
        L79:
            java.lang.String r0 = "46011"
            boolean r0 = r2.equals(r0)     // Catch: java.lang.Throwable -> L2f
            if (r0 == 0) goto L8e
            r0 = 9
            goto L8f
        L84:
            java.lang.String r0 = "46009"
            boolean r0 = r2.equals(r0)     // Catch: java.lang.Throwable -> L2f
            if (r0 == 0) goto L8e
            r0 = 6
            goto L8f
        L8e:
            r0 = -1
        L8f:
            switch(r0) {
                case 0: goto L9b;
                case 1: goto L9b;
                case 2: goto L9b;
                case 3: goto L9b;
                case 4: goto L97;
                case 5: goto L97;
                case 6: goto L97;
                case 7: goto L93;
                case 8: goto L93;
                case 9: goto L93;
                default: goto L92;
            }
        L92:
            return r2
        L93:
            java.lang.String r2 = "中国电信"
            return r2
        L97:
            java.lang.String r2 = "中国联通"
            return r2
        L9b:
            java.lang.String r2 = "中国移动"
            return r2
        L9f:
            com.getui.gtc.dim.e.b.a(r2)
        La2:
            java.lang.String r2 = ""
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.getui.gtc.dim.c.a.h(android.content.Context):java.lang.String");
    }

    @Deprecated
    public static String i() {
        return "";
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x0050, code lost:
    
        if (r6.getName().toLowerCase().contains("wlan0") == false) goto L64;
     */
    @com.getui.gtc.base.annotation.MutableMethod
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String j(android.content.Context r10) {
        /*
            boolean r0 = com.getui.gtc.dim.e.c.a(r10)     // Catch: java.lang.Throwable -> L3f
            if (r0 == 0) goto Lf6
            boolean r0 = com.getui.gtc.dim.e.c.b(r10)     // Catch: java.lang.Throwable -> L3f
            boolean r10 = com.getui.gtc.dim.e.c.c(r10)     // Catch: java.lang.Throwable -> L3f
            java.lang.String r1 = "rmnet"
            java.lang.String r2 = "wlan0"
            java.util.ArrayList r3 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L3f
            r3.<init>()     // Catch: java.lang.Throwable -> L3f
            java.util.ArrayList r4 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L3f
            r4.<init>()     // Catch: java.lang.Throwable -> L3f
            java.util.Enumeration r5 = java.net.NetworkInterface.getNetworkInterfaces()     // Catch: java.lang.Throwable -> L3f
        L22:
            boolean r6 = r5.hasMoreElements()     // Catch: java.lang.Throwable -> L3f
            if (r6 == 0) goto L88
            java.lang.Object r6 = r5.nextElement()     // Catch: java.lang.Throwable -> L3f
            java.net.NetworkInterface r6 = (java.net.NetworkInterface) r6     // Catch: java.lang.Throwable -> L3f
            if (r0 == 0) goto L42
            java.lang.String r7 = r6.getName()     // Catch: java.lang.Throwable -> L3f
            java.lang.String r7 = r7.toLowerCase()     // Catch: java.lang.Throwable -> L3f
            boolean r7 = r7.contains(r1)     // Catch: java.lang.Throwable -> L3f
            if (r7 != 0) goto L52
            goto L42
        L3f:
            r10 = move-exception
            goto Lfe
        L42:
            if (r10 == 0) goto L22
            java.lang.String r7 = r6.getName()     // Catch: java.lang.Throwable -> L3f
            java.lang.String r7 = r7.toLowerCase()     // Catch: java.lang.Throwable -> L3f
            boolean r7 = r7.contains(r2)     // Catch: java.lang.Throwable -> L3f
            if (r7 == 0) goto L22
        L52:
            java.util.List r6 = r6.getInterfaceAddresses()     // Catch: java.lang.Throwable -> L3f
            java.util.ArrayList r7 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L3f
            r7.<init>()     // Catch: java.lang.Throwable -> L3f
            java.util.Iterator r6 = r6.iterator()     // Catch: java.lang.Throwable -> L3f
        L5f:
            boolean r8 = r6.hasNext()     // Catch: java.lang.Throwable -> L3f
            if (r8 == 0) goto L7d
            java.lang.Object r8 = r6.next()     // Catch: java.lang.Throwable -> L3f
            java.net.InterfaceAddress r8 = (java.net.InterfaceAddress) r8     // Catch: java.lang.Throwable -> L3f
            java.net.InetAddress r8 = r8.getAddress()     // Catch: java.lang.Throwable -> L3f
            boolean r9 = r8.isLoopbackAddress()     // Catch: java.lang.Throwable -> L3f
            if (r9 != 0) goto L5f
            java.lang.String r8 = r8.getHostAddress()     // Catch: java.lang.Throwable -> L3f
            r7.add(r8)     // Catch: java.lang.Throwable -> L3f
            goto L5f
        L7d:
            if (r0 == 0) goto L82
            r3.addAll(r7)     // Catch: java.lang.Throwable -> L3f
        L82:
            if (r10 == 0) goto L22
            r4.addAll(r7)     // Catch: java.lang.Throwable -> L3f
            goto L22
        L88:
            java.lang.String r1 = ","
            if (r0 == 0) goto Lc0
            java.lang.StringBuilder r10 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L3f
            r10.<init>()     // Catch: java.lang.Throwable -> L3f
            java.util.Iterator r0 = r3.iterator()     // Catch: java.lang.Throwable -> L3f
        L95:
            boolean r2 = r0.hasNext()     // Catch: java.lang.Throwable -> L3f
            if (r2 == 0) goto La8
            java.lang.Object r2 = r0.next()     // Catch: java.lang.Throwable -> L3f
            java.lang.String r2 = (java.lang.String) r2     // Catch: java.lang.Throwable -> L3f
            r10.append(r2)     // Catch: java.lang.Throwable -> L3f
            r10.append(r1)     // Catch: java.lang.Throwable -> L3f
            goto L95
        La8:
            java.lang.String r0 = r10.toString()     // Catch: java.lang.Throwable -> L3f
            boolean r0 = r0.endsWith(r1)     // Catch: java.lang.Throwable -> L3f
            if (r0 == 0) goto Lbb
            int r0 = r10.length()     // Catch: java.lang.Throwable -> L3f
            int r0 = r0 + (-1)
            r10.deleteCharAt(r0)     // Catch: java.lang.Throwable -> L3f
        Lbb:
            java.lang.String r10 = r10.toString()     // Catch: java.lang.Throwable -> L3f
            return r10
        Lc0:
            if (r10 == 0) goto L101
            java.lang.StringBuilder r10 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L3f
            r10.<init>()     // Catch: java.lang.Throwable -> L3f
            java.util.Iterator r0 = r4.iterator()     // Catch: java.lang.Throwable -> L3f
        Lcb:
            boolean r2 = r0.hasNext()     // Catch: java.lang.Throwable -> L3f
            if (r2 == 0) goto Lde
            java.lang.Object r2 = r0.next()     // Catch: java.lang.Throwable -> L3f
            java.lang.String r2 = (java.lang.String) r2     // Catch: java.lang.Throwable -> L3f
            r10.append(r2)     // Catch: java.lang.Throwable -> L3f
            r10.append(r1)     // Catch: java.lang.Throwable -> L3f
            goto Lcb
        Lde:
            java.lang.String r0 = r10.toString()     // Catch: java.lang.Throwable -> L3f
            boolean r0 = r0.endsWith(r1)     // Catch: java.lang.Throwable -> L3f
            if (r0 == 0) goto Lf1
            int r0 = r10.length()     // Catch: java.lang.Throwable -> L3f
            int r0 = r0 + (-1)
            r10.deleteCharAt(r0)     // Catch: java.lang.Throwable -> L3f
        Lf1:
            java.lang.String r10 = r10.toString()     // Catch: java.lang.Throwable -> L3f
            return r10
        Lf6:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L3f
            java.lang.String r0 = "network not connected"
            r10.<init>(r0)     // Catch: java.lang.Throwable -> L3f
            throw r10     // Catch: java.lang.Throwable -> L3f
        Lfe:
            com.getui.gtc.dim.e.b.a(r10)
        L101:
            java.lang.String r10 = ""
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.getui.gtc.dim.c.a.j(android.content.Context):java.lang.String");
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0067 A[Catch: all -> 0x0048, TryCatch #0 {all -> 0x0048, blocks: (B:2:0x0000, B:4:0x0006, B:5:0x0024, B:7:0x002b, B:9:0x003b, B:11:0x0041, B:15:0x0053, B:16:0x0061, B:18:0x0067, B:21:0x0077, B:32:0x007b, B:24:0x0083, B:39:0x008d, B:42:0x0092, B:50:0x004d, B:58:0x009a, B:59:0x00a3, B:61:0x00a9, B:63:0x00b6, B:65:0x00c0, B:66:0x00c8, B:70:0x00cf, B:71:0x00d8, B:73:0x00de, B:75:0x00eb, B:77:0x00f5, B:78:0x00fd, B:81:0x0102, B:82:0x0109), top: B:1:0x0000 }] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x008b A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0024 A[SYNTHETIC] */
    @com.getui.gtc.base.annotation.MutableMethod
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String k(android.content.Context r13) {
        /*
            Method dump skipped, instructions count: 272
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.getui.gtc.dim.c.a.k(android.content.Context):java.lang.String");
    }

    @MutableMethod
    @SuppressLint({"MissingPermission"})
    public static WifiInfo l(Context context) {
        try {
            com.getui.gtc.dim.e.c.a(context, g.d, true);
            WifiInfo connectionInfo = ((WifiManager) context.getApplicationContext().getSystemService(NetworkUtil.NETWORK_TYPE_WIFI)).getConnectionInfo();
            if (connectionInfo != null) {
                try {
                    Field declaredField = WifiInfo.class.getDeclaredField("mIpAddress");
                    declaredField.setAccessible(true);
                    declaredField.set(connectionInfo, null);
                } catch (Throwable th) {
                    com.getui.gtc.dim.e.b.a(th);
                }
            }
            return connectionInfo;
        } catch (Throwable th2) {
            com.getui.gtc.dim.e.b.a(th2);
            return null;
        }
    }

    @MutableMethod
    @SuppressLint({"MissingPermission"})
    public static List<ScanResult> m(Context context) {
        try {
            if (CommonUtil.isMainThread()) {
                throw new IllegalStateException("cannot get wifi list from the main thread");
            }
            com.getui.gtc.dim.e.c.a(context, "android.permission.ACCESS_FINE_LOCATION", true);
            List<ScanResult> scanResults = ((WifiManager) context.getApplicationContext().getSystemService(NetworkUtil.NETWORK_TYPE_WIFI)).getScanResults();
            if (scanResults == null || scanResults.size() <= 0) {
                return null;
            }
            return scanResults;
        } catch (Throwable th) {
            com.getui.gtc.dim.e.b.a(th);
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:22:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00ec A[Catch: all -> 0x0010, TryCatch #0 {all -> 0x0010, blocks: (B:3:0x0003, B:6:0x000c, B:7:0x002a, B:9:0x003b, B:11:0x0041, B:13:0x0048, B:20:0x0098, B:23:0x00b3, B:25:0x00d2, B:27:0x00d8, B:29:0x00ec, B:31:0x00f1, B:34:0x00f4, B:38:0x009d, B:47:0x0094, B:52:0x0013, B:54:0x001b, B:57:0x0022, B:58:0x0029), top: B:2:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00f1 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x009d A[Catch: all -> 0x0010, TryCatch #0 {all -> 0x0010, blocks: (B:3:0x0003, B:6:0x000c, B:7:0x002a, B:9:0x003b, B:11:0x0041, B:13:0x0048, B:20:0x0098, B:23:0x00b3, B:25:0x00d2, B:27:0x00d8, B:29:0x00ec, B:31:0x00f1, B:34:0x00f4, B:38:0x009d, B:47:0x0094, B:52:0x0013, B:54:0x001b, B:57:0x0022, B:58:0x0029), top: B:2:0x0003 }] */
    /* JADX WARN: Type inference failed for: r8v3 */
    @com.getui.gtc.base.annotation.MutableMethod
    @android.annotation.SuppressLint({"MissingPermission"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String n(android.content.Context r10) {
        /*
            Method dump skipped, instructions count: 255
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.getui.gtc.dim.c.a.n(android.content.Context):java.lang.String");
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x016e A[Catch: all -> 0x001f, TryCatch #5 {all -> 0x001f, blocks: (B:3:0x0009, B:7:0x001a, B:9:0x0027, B:11:0x0035, B:14:0x003d, B:15:0x004e, B:17:0x0054, B:24:0x0060, B:26:0x0064, B:27:0x0168, B:29:0x016e, B:30:0x0173, B:32:0x0083, B:34:0x0087, B:36:0x00a3, B:38:0x00a7, B:39:0x00c0, B:41:0x00c4, B:42:0x00dd, B:62:0x015e, B:76:0x0199, B:78:0x019f, B:83:0x01a5, B:84:0x01ac), top: B:2:0x0009 }] */
    @com.getui.gtc.base.annotation.MutableMethod
    @android.annotation.SuppressLint({"MissingPermission"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String o(android.content.Context r18) {
        /*
            Method dump skipped, instructions count: 433
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.getui.gtc.dim.c.a.o(android.content.Context):java.lang.String");
    }

    @MutableMethod
    public static List<PackageInfo> p(Context context) {
        try {
            ArrayList arrayList = new ArrayList();
            Intent intent = new Intent();
            intent.setAction("android.intent.action.MAIN");
            intent.addCategory("android.intent.category.LAUNCHER");
            List<ResolveInfo> queryIntentActivities = context.getPackageManager().queryIntentActivities(intent, 0);
            if (queryIntentActivities.size() > 0) {
                Iterator<ResolveInfo> it = queryIntentActivities.iterator();
                while (it.hasNext()) {
                    try {
                        arrayList.add(com.getui.gtc.dim.e.d.a(it.next().activityInfo.packageName, 0));
                    } catch (Throwable unused) {
                    }
                }
            }
            return arrayList;
        } catch (Throwable th) {
            com.getui.gtc.dim.e.b.a(th);
            return Collections.emptyList();
        }
    }

    @MutableMethod
    public static List<PackageInfo> q(Context context) {
        String str;
        try {
            String lowerCase = b().toLowerCase();
            Map<String, String> map = b;
            if (map.containsKey(lowerCase)) {
                str = map.get(lowerCase);
            } else {
                Map<String, String> map2 = d;
                if (!map2.containsKey(lowerCase)) {
                    throw new RuntimeException("not support brand: ".concat(String.valueOf(lowerCase)));
                }
                str = map2.get(lowerCase);
            }
            com.getui.gtc.dim.e.c.a(context, str, false);
            PackageManager packageManager = context.getPackageManager();
            return (List) packageManager.getClass().getDeclaredMethod(new String(Base64.decode("Z2V0SW5zdGFsbGVkUGFja2FnZXM=", 0)), Integer.TYPE).invoke(packageManager, 5);
        } catch (Throwable th) {
            com.getui.gtc.dim.e.b.a(th);
            return Collections.emptyList();
        }
    }

    @MutableMethod
    public static List<PackageInfo> r(Context context) {
        String[] list;
        File parentFile;
        try {
        } catch (Throwable th) {
            com.getui.gtc.dim.e.b.a(th);
        }
        if (Build.VERSION.SDK_INT >= 29) {
            throw new RuntimeException("can not get localDirs above 29");
        }
        File externalCacheDir = context.getExternalCacheDir();
        File parentFile2 = (externalCacheDir == null || (parentFile = externalCacheDir.getParentFile()) == null) ? null : parentFile.getParentFile();
        if (parentFile2 != null && parentFile2.isDirectory() && (list = parentFile2.list(new FilenameFilter() { // from class: com.getui.gtc.dim.c.a.3
            @Override // java.io.FilenameFilter
            public final boolean accept(File file, String str) {
                try {
                    if (file.isDirectory()) {
                        if (str.contains(FileUtil.FILE_EXTENSION_SEPARATOR)) {
                            return true;
                        }
                    }
                } catch (Throwable unused) {
                }
                return false;
            }
        })) != null) {
            ArrayList arrayList = new ArrayList();
            for (String str : list) {
                try {
                    arrayList.add(com.getui.gtc.dim.e.d.a(str, 0));
                } catch (Throwable unused) {
                }
            }
            return arrayList;
        }
        return Collections.emptyList();
    }

    @MutableMethod
    @SuppressLint({"MissingPermission"})
    public static String a() {
        Process process;
        BufferedReader bufferedReader = null;
        try {
            StringBuilder sb = new StringBuilder();
            process = com.getui.gtc.dim.e.c.a(new String(Base64.decode("aXAgYWRkcg==", 0)));
            try {
                BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(process.getInputStream()));
                while (true) {
                    try {
                        String readLine = bufferedReader2.readLine();
                        if (readLine == null) {
                            break;
                        }
                        if (Pattern.matches("^\\d+: ((wlan\\d+)|(eth\\d+)): .*", readLine)) {
                            String substring = readLine.substring(readLine.indexOf(": ") + 2);
                            sb.append(sb.length() == 0 ? "" : ",");
                            sb.append(substring.substring(0, substring.indexOf(": ")));
                            sb.append("#");
                            String readLine2 = bufferedReader2.readLine();
                            if (readLine2 != null) {
                                sb.append(readLine2.substring(readLine2.indexOf("link/ether ") + 11, readLine2.indexOf(" brd")));
                            }
                        }
                    } catch (Throwable th) {
                        th = th;
                        bufferedReader = bufferedReader2;
                        try {
                            com.getui.gtc.dim.e.b.a(th);
                            if (bufferedReader != null) {
                                try {
                                    bufferedReader.close();
                                } catch (Throwable unused) {
                                }
                            }
                            if (process != null) {
                                try {
                                    process.destroy();
                                } catch (Throwable unused2) {
                                }
                            }
                            return "";
                        } finally {
                        }
                    }
                }
                String sb2 = sb.toString();
                try {
                    bufferedReader2.close();
                } catch (Throwable unused3) {
                }
                try {
                    process.destroy();
                } catch (Throwable unused4) {
                }
                return sb2;
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Throwable th3) {
            th = th3;
            process = null;
        }
    }

    @MutableMethod
    public static String b(int i, Context context) {
        try {
            if (Build.VERSION.SDK_INT >= 29) {
                throw new RuntimeException("can not get imsi above 29");
            }
            com.getui.gtc.dim.e.c.a(context, "android.permission.READ_PHONE_STATE", true);
            Object a2 = com.getui.gtc.dim.e.c.a(i, "getSubscriberId", context);
            return a2 != null ? (String) a2 : "";
        } catch (Throwable th) {
            com.getui.gtc.dim.e.b.a(th);
            return "";
        }
    }

    @MutableMethod
    public static String c() {
        try {
            return Build.MODEL;
        } catch (Throwable th) {
            com.getui.gtc.dim.e.b.a(th);
            return "";
        }
    }

    @MutableMethod
    public static String d(int i, Context context) {
        String str;
        String str2 = "";
        try {
            com.getui.gtc.dim.e.c.a(context, "android.permission.READ_PHONE_STATE", true);
            Object a2 = com.getui.gtc.dim.e.c.a(i, "getSimSerialNumber", context);
            str = a2 != null ? (String) a2 : "";
        } catch (Throwable th) {
            th = th;
        }
        try {
            if (!TextUtils.isEmpty(str)) {
                if (str.length() < 20) {
                    return "";
                }
            }
            return str;
        } catch (Throwable th2) {
            str2 = str;
            th = th2;
            com.getui.gtc.dim.e.b.a(th);
            return str2;
        }
    }

    @MutableMethod
    public static String e(Context context) {
        try {
            if (CommonUtil.isMainThread()) {
                throw new RuntimeException("cannot get advertisingId from main thread");
            }
            Intent intent = new Intent("com.google.android.gms.ads.identifier.service.START");
            intent.setPackage("com.google.android.gms");
            ServiceConnectionC0401a serviceConnectionC0401a = new ServiceConnectionC0401a();
            if (!context.bindService(intent, serviceConnectionC0401a, 1)) {
                throw new IOException("Google Play connection failed");
            }
            try {
                if (serviceConnectionC0401a.f4700a) {
                    throw new IllegalStateException();
                }
                serviceConnectionC0401a.f4700a = true;
                return new b(serviceConnectionC0401a.b.poll(3000L, TimeUnit.MILLISECONDS)).a();
            } finally {
                context.unbindService(serviceConnectionC0401a);
            }
        } catch (Throwable th) {
            com.getui.gtc.dim.e.b.a(th);
            return "";
        }
    }

    @MutableMethod
    public static String f(Context context) {
        try {
            com.getui.gtc.dim.e.c.a(context, "android.permission.READ_PHONE_STATE", true);
            if (Build.VERSION.SDK_INT >= 29) {
                throw new RuntimeException("can not get serialnumber above 29");
            }
            Class<?> cls = Class.forName("android.os.Build");
            return (String) cls.getMethod("getSerial", null).invoke(cls, null);
        } catch (Throwable th) {
            com.getui.gtc.dim.e.b.a(th);
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0064 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x005f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @com.getui.gtc.base.annotation.MutableMethod
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.List<android.content.pm.PackageInfo> g() {
        /*
            r0 = 0
            int r1 = android.os.Build.VERSION.SDK_INT     // Catch: java.lang.Throwable -> L4e
            r2 = 33
            if (r1 >= r2) goto L52
            java.util.ArrayList r1 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L4e
            r1.<init>()     // Catch: java.lang.Throwable -> L4e
            java.lang.String r2 = new java.lang.String     // Catch: java.lang.Throwable -> L4e
            java.lang.String r3 = "cG0gbGlzdCBwYWNrYWdlcw=="
            r4 = 0
            byte[] r3 = android.util.Base64.decode(r3, r4)     // Catch: java.lang.Throwable -> L4e
            r2.<init>(r3)     // Catch: java.lang.Throwable -> L4e
            java.lang.Process r2 = com.getui.gtc.dim.e.c.a(r2)     // Catch: java.lang.Throwable -> L4e
            java.io.BufferedReader r3 = new java.io.BufferedReader     // Catch: java.lang.Throwable -> L4a
            java.io.InputStreamReader r5 = new java.io.InputStreamReader     // Catch: java.lang.Throwable -> L4a
            java.io.InputStream r6 = r2.getInputStream()     // Catch: java.lang.Throwable -> L4a
            r5.<init>(r6)     // Catch: java.lang.Throwable -> L4a
            r3.<init>(r5)     // Catch: java.lang.Throwable -> L4a
        L2a:
            java.lang.String r0 = r3.readLine()     // Catch: java.lang.Throwable -> L48
            if (r0 == 0) goto L41
            java.lang.String r5 = ":"
            java.lang.String[] r0 = r0.split(r5)     // Catch: java.lang.Throwable -> L2a
            r5 = 1
            r0 = r0[r5]     // Catch: java.lang.Throwable -> L2a
            android.content.pm.PackageInfo r0 = com.getui.gtc.dim.e.d.a(r0, r4)     // Catch: java.lang.Throwable -> L2a
            r1.add(r0)     // Catch: java.lang.Throwable -> L2a
            goto L2a
        L41:
            r3.close()     // Catch: java.lang.Throwable -> L44
        L44:
            r2.destroy()     // Catch: java.lang.Throwable -> L47
        L47:
            return r1
        L48:
            r0 = move-exception
            goto L5a
        L4a:
            r1 = move-exception
            r3 = r0
        L4c:
            r0 = r1
            goto L5a
        L4e:
            r1 = move-exception
            r2 = r0
            r3 = r2
            goto L4c
        L52:
            java.lang.RuntimeException r1 = new java.lang.RuntimeException     // Catch: java.lang.Throwable -> L4e
            java.lang.String r2 = "can not get al by pm above 33"
            r1.<init>(r2)     // Catch: java.lang.Throwable -> L4e
            throw r1     // Catch: java.lang.Throwable -> L4e
        L5a:
            com.getui.gtc.dim.e.b.a(r0)     // Catch: java.lang.Throwable -> L6c
            if (r3 == 0) goto L62
            r3.close()     // Catch: java.lang.Throwable -> L62
        L62:
            if (r2 == 0) goto L67
            r2.destroy()     // Catch: java.lang.Throwable -> L67
        L67:
            java.util.List r0 = java.util.Collections.emptyList()
            return r0
        L6c:
            r0 = move-exception
            if (r3 == 0) goto L72
            r3.close()     // Catch: java.lang.Throwable -> L72
        L72:
            if (r2 == 0) goto L77
            r2.destroy()     // Catch: java.lang.Throwable -> L77
        L77:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.getui.gtc.dim.c.a.g():java.util.List");
    }

    @MutableMethod
    public static List<PackageInfo> h() {
        try {
            if (Looper.myLooper() == Looper.getMainLooper()) {
                throw new RuntimeException("can not get al by us at main thread");
            }
            ArrayList arrayList = new ArrayList();
            for (int i = 10000; i <= 19999; i++) {
                PackageInfo a2 = com.getui.gtc.dim.e.d.a(i);
                if (a2 != null) {
                    arrayList.add(a2);
                }
            }
            return arrayList;
        } catch (Throwable th) {
            com.getui.gtc.dim.e.b.a(th);
            return Collections.emptyList();
        }
    }

    @MutableMethod
    @SuppressLint({"MissingPermission"})
    public static String i(Context context) {
        try {
            com.getui.gtc.dim.e.c.a(context, g.b, true);
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            if (connectivityManager == null) {
                throw new IllegalStateException("getSystemService: CONNECTIVITY_SERVICE failed");
            }
            NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
            if (activeNetworkInfo == null) {
                throw new IllegalStateException("getActiveNetworkInfo failed");
            }
            if (!activeNetworkInfo.isAvailable()) {
                throw new IllegalStateException("no available activeNetwork");
            }
            NetworkInfo networkInfo = connectivityManager.getNetworkInfo(1);
            if (networkInfo != null && networkInfo.isConnectedOrConnecting()) {
                return "WIFI";
            }
            int subtype = activeNetworkInfo.getSubtype();
            TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
            if (telephonyManager != null) {
                subtype = telephonyManager.getNetworkType();
            }
            if (subtype == 20) {
                return "5G";
            }
            switch (subtype) {
                case 1:
                case 2:
                case 4:
                case 7:
                case 11:
                    return "2G";
                case 3:
                case 5:
                case 6:
                case 8:
                case 9:
                case 10:
                case 12:
                case 14:
                case 15:
                    return "3G";
                case 13:
                    return "4G";
                default:
                    return "NULL";
            }
        } catch (Throwable th) {
            com.getui.gtc.dim.e.b.a(th);
            return "NULL";
        }
    }

    @MutableMethod
    @SuppressLint({"MissingPermission"})
    public static String a(int i, Context context) {
        String deviceId;
        try {
            if (Build.VERSION.SDK_INT >= 29) {
                throw new RuntimeException("can not get imei above 29");
            }
            AssistUtils.BRAND_VIVO.equalsIgnoreCase(b());
            com.getui.gtc.dim.e.c.a(context, "android.permission.READ_PHONE_STATE", true);
            TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
            return (telephonyManager == null || i < 0 || (deviceId = telephonyManager.getDeviceId(i)) == null) ? "" : deviceId;
        } catch (Throwable th) {
            com.getui.gtc.dim.e.b.a(th);
            return "";
        }
    }

    @MutableMethod
    @SuppressLint({"MissingPermission"})
    public static String b(Context context) {
        try {
            if (Build.VERSION.SDK_INT >= 29) {
                throw new RuntimeException("can not get imsi above 29");
            }
            com.getui.gtc.dim.e.c.a(context, "android.permission.READ_PHONE_STATE", true);
            String subscriberId = ((TelephonyManager) context.getSystemService("phone")).getSubscriberId();
            return !TextUtils.isEmpty(subscriberId) ? subscriberId : "";
        } catch (Throwable th) {
            com.getui.gtc.dim.e.b.a(th);
            return "";
        }
    }

    @MutableMethod
    @SuppressLint({"MissingPermission"})
    public static String c(Context context) {
        Throwable th;
        String str;
        try {
            com.getui.gtc.dim.e.c.a(context, "android.permission.READ_PHONE_STATE", true);
            str = ((TelephonyManager) context.getSystemService("phone")).getSimSerialNumber();
            if (TextUtils.isEmpty(str)) {
                str = "";
            }
            try {
                if (!TextUtils.isEmpty(str)) {
                    if (str.length() < 20) {
                        return "";
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                com.getui.gtc.dim.e.b.a(th);
                return str;
            }
        } catch (Throwable th3) {
            th = th3;
            str = "";
        }
        return str;
    }

    @MutableMethod
    public static String d(Context context) {
        try {
            return Settings.Secure.getString(context.getContentResolver(), SocializeProtocolConstants.PROTOCOL_KEY_ANDROID_ID);
        } catch (Throwable th) {
            com.getui.gtc.dim.e.b.a(th);
            return "";
        }
    }

    @MutableMethod
    @SuppressLint({"MissingPermission"})
    public static String a(Context context) {
        try {
            if (Build.VERSION.SDK_INT >= 29) {
                throw new RuntimeException("can not get imei above 29");
            }
            com.getui.gtc.dim.e.c.a(context, "android.permission.READ_PHONE_STATE", true);
            String deviceId = ((TelephonyManager) context.getSystemService("phone")).getDeviceId();
            return !TextUtils.isEmpty(deviceId) ? deviceId : "";
        } catch (Throwable th) {
            com.getui.gtc.dim.e.b.a(th);
            return "";
        }
    }

    @MutableMethod
    @SuppressLint({"MissingPermission"})
    public static String b(Context context, String str) {
        try {
            com.getui.gtc.dim.e.c.a(context, g.d, true);
            if (!com.getui.gtc.dim.e.c.c(context)) {
                return "2##";
            }
            int i = ((WifiManager) context.getApplicationContext().getSystemService(NetworkUtil.NETWORK_TYPE_WIFI)).getDhcpInfo().gateway;
            String b2 = com.getui.gtc.dim.e.c.b((i & 255) + FileUtil.FILE_EXTENSION_SEPARATOR + ((i >> 8) & 255) + FileUtil.FILE_EXTENSION_SEPARATOR + ((i >> 16) & 255) + FileUtil.FILE_EXTENSION_SEPARATOR + ((i >> 24) & 255));
            return "1#" + str.replace("\"", "") + "#" + b2;
        } catch (Throwable th) {
            com.getui.gtc.dim.e.b.a(th);
            return "";
        }
    }

    @MutableMethod
    public static String a(Context context, boolean z) {
        try {
            if (Looper.myLooper() == Looper.getMainLooper()) {
                throw new RuntimeException("can not get oaid at main thread");
            }
            d.a();
            d.a aVar = d.f4703a;
            if (aVar != null && context != null) {
                d.b = context.getApplicationContext();
                if (d.b()) {
                    d.c = aVar.c(d.b);
                }
            }
            String c2 = d.c ? d.c() : null;
            if (!"HONOR".equals(d.d)) {
                return c2;
            }
            String b2 = b(context, z);
            if (b2 == null) {
                b2 = "";
            }
            return b2 + '#' + c2;
        } catch (Throwable th) {
            com.getui.gtc.dim.e.b.a(th);
            return "";
        }
    }

    @MutableMethod
    private static String b(Context context, boolean z) {
        if (!z) {
            try {
                if (d.i.c()) {
                    com.getui.gtc.dim.e.b.a("support honor oaid");
                    return "";
                }
            } catch (Throwable th) {
                com.getui.gtc.dim.e.b.a(th);
            }
        }
        if (Looper.myLooper() == Looper.getMainLooper()) {
            throw new RuntimeException("can not get oaid at main thread");
        }
        d.h hVar = new d.h();
        if (hVar.a(context)) {
            hVar.c(context);
            return hVar.b(context);
        }
        return "";
    }
}
