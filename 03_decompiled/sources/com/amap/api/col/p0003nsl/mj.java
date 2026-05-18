package com.amap.api.col.p0003nsl;

import android.annotation.SuppressLint;
import android.app.ActivityManager;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkInfo;
import android.net.NetworkRequest;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.os.IBinder;
import android.os.Looper;
import android.os.Parcel;
import android.os.StatFs;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.Xml;
import android.view.WindowManager;
import com.huawei.hms.framework.common.BundleUtil;
import com.igexin.assist.util.AssistUtils;
import com.igexin.push.g.s;
import com.kuaishou.weapon.p0.t;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.RandomAccessFile;
import java.security.MessageDigest;
import java.util.Map;
import java.util.UUID;
import org.xmlpull.v1.XmlPullParser;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class mj {
    private static boolean A = false;
    private static String B = "";
    private static boolean C = false;
    private static String D = "";
    private static String E = "";
    private static String F = "";
    private static boolean G = false;
    private static boolean H = false;
    private static String I = "";
    private static boolean J = false;
    private static boolean K = false;
    private static long L = 0;
    private static int M = 0;
    private static String N = null;
    private static String O = "";
    private static boolean P = true;
    private static boolean Q = false;
    private static String R = "";
    private static boolean S = false;
    private static int T = -1;
    private static boolean U = false;
    private static int V = -1;
    private static boolean W = false;
    private static volatile b X = null;

    /* renamed from: a, reason: collision with root package name */
    static String f2968a = "";
    static String b = "";
    static volatile boolean c = true;
    public static boolean d = false;
    static String e = "";
    static boolean f = false;
    public static a g = null;
    static int h = -1;
    static String i = "";
    static String j = "";
    private static String k = null;
    private static boolean l = false;
    private static String m = "";
    private static volatile boolean n = false;
    private static String o = "";
    private static boolean p = false;
    private static boolean q = true;
    private static String r = null;
    private static IBinder s = null;
    private static boolean t = false;
    private static boolean u = false;
    private static String v = "";
    private static String w = "";
    private static boolean x = false;
    private static boolean y = false;
    private static String z = "";

    public interface a {
        pa a(byte[] bArr, Map<String, String> map);

        String a();

        String a(Context context, String str);

        String a(String str, String str2, String str3, String str4);

        Map<String, String> b();
    }

    public static class b {

        /* renamed from: a, reason: collision with root package name */
        private static Context f2971a;
        private static BroadcastReceiver b;
        private static ConnectivityManager c;
        private static NetworkRequest d;
        private static ConnectivityManager.NetworkCallback e;

        /* renamed from: com.amap.api.col.3nsl.mj$b$1, reason: invalid class name */
        public class AnonymousClass1 extends BroadcastReceiver {
            public AnonymousClass1() {
            }

            @Override // android.content.BroadcastReceiver
            public final void onReceive(Context context, Intent intent) {
                if (ms.c("WYW5kcm9pZC5uZXQuY29ubi5DT05ORUNUSVZJVFlfQ0hBTkdF").equals(intent.getAction())) {
                    mj.q();
                }
            }
        }

        @SuppressLint({"WrongConstant"})
        public final void a(Context context) {
            if (mj.b(context, ms.c("AYW5kcm9pZC5wZXJtaXNzaW9uLkFDQ0VTU19ORVRXT1JLX1NUQVRF")) && context != null && c == null) {
                ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
                c = connectivityManager;
                if (connectivityManager != null) {
                    d = new NetworkRequest.Builder().addCapability(12).addTransportType(1).addTransportType(0).build();
                    ConnectivityManager.NetworkCallback networkCallback = new ConnectivityManager.NetworkCallback() { // from class: com.amap.api.col.3nsl.mj.b.2
                        @Override // android.net.ConnectivityManager.NetworkCallback
                        public final void onAvailable(Network network) {
                            super.onAvailable(network);
                            mj.q();
                        }

                        @Override // android.net.ConnectivityManager.NetworkCallback
                        public final void onLost(Network network) {
                            super.onLost(network);
                            mj.q();
                        }
                    };
                    e = networkCallback;
                    c.registerNetworkCallback(d, networkCallback);
                    f2971a = context;
                }
            }
        }
    }

    public static class c implements ServiceConnection {
        @Override // android.content.ServiceConnection
        public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            IBinder unused = mj.s = iBinder;
        }

        @Override // android.content.ServiceConnection
        public final void onServiceDisconnected(ComponentName componentName) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String A(Context context) {
        String c2 = ms.c("IeGlhb21p");
        String str = Build.MANUFACTURER;
        if (!c2.equalsIgnoreCase(str)) {
            String c3 = ms.c("IeGlhb21p");
            String str2 = Build.BRAND;
            if (!c3.equalsIgnoreCase(str2) && !ms.c("IUkVETUk=").equalsIgnoreCase(str) && !ms.c("IUkVETUk=").equalsIgnoreCase(str2)) {
                if (ms.c("Idml2bw").equalsIgnoreCase(str) || ms.c("Idml2bw").equalsIgnoreCase(str2)) {
                    return z(context);
                }
                if (ms.c("IaHVhd2Vp").equalsIgnoreCase(str) || ms.c("IaHVhd2Vp").equalsIgnoreCase(str2) || ms.c("ISE9OT1I=").equalsIgnoreCase(str)) {
                    return a(context, 2);
                }
                if (ms.c("Mc2Ftc3VuZw").equalsIgnoreCase(str) || ms.c("Mc2Ftc3VuZw").equalsIgnoreCase(str2)) {
                    return a(context, 4);
                }
                if (ms.c("IT1BQTw").equalsIgnoreCase(str) || ms.c("IT1BQTw").equalsIgnoreCase(str2) || ms.c("MT25lUGx1cw").equalsIgnoreCase(str) || ms.c("MT25lUGx1cw").equalsIgnoreCase(str2) || ms.c("IUkVBTE1F").equalsIgnoreCase(str2)) {
                    return a(context, 5);
                }
                p = true;
                return o;
            }
        }
        return y(context);
    }

    private static String B(Context context) {
        if (!TextUtils.isEmpty(I)) {
            return I;
        }
        try {
            String b2 = oi.b(context, "open_common", "a1", "");
            if (TextUtils.isEmpty(b2)) {
                I = "amap" + UUID.randomUUID().toString().replace(BundleUtil.UNDERLINE_TAG, "").toLowerCase();
                SharedPreferences.Editor a2 = oi.a(context, "open_common");
                oi.a(a2, "a1", ms.b(I));
                oi.a(a2);
            } else {
                I = ms.c(b2);
            }
            return I;
        } catch (Throwable unused) {
            return I;
        }
    }

    private static String C(Context context) {
        if (S) {
            return R;
        }
        L(context);
        TelephonyManager G2 = G(context);
        if (G2 == null) {
            return R;
        }
        String simOperatorName = G2.getSimOperatorName();
        R = simOperatorName;
        if (TextUtils.isEmpty(simOperatorName)) {
            R = G2.getNetworkOperatorName();
        }
        S = true;
        return R;
    }

    private static int D(Context context) {
        if (U) {
            return T;
        }
        L(context);
        if (context == null || !b(context, ms.c("AYW5kcm9pZC5wZXJtaXNzaW9uLkFDQ0VTU19ORVRXT1JLX1NUQVRF"))) {
            return T;
        }
        ConnectivityManager E2 = E(context);
        if (E2 == null) {
            return T;
        }
        NetworkInfo activeNetworkInfo = E2.getActiveNetworkInfo();
        if (activeNetworkInfo == null) {
            U = true;
            return T;
        }
        int type = activeNetworkInfo.getType();
        T = type;
        U = true;
        return type;
    }

    private static ConnectivityManager E(Context context) {
        return (ConnectivityManager) context.getSystemService("connectivity");
    }

    private static int F(Context context) {
        ConnectivityManager E2;
        if (W) {
            return V;
        }
        L(context);
        if (b(context, ms.c("AYW5kcm9pZC5wZXJtaXNzaW9uLkFDQ0VTU19ORVRXT1JLX1NUQVRF")) && (E2 = E(context)) != null) {
            NetworkInfo activeNetworkInfo = E2.getActiveNetworkInfo();
            if (activeNetworkInfo != null && activeNetworkInfo.isAvailable()) {
                V = activeNetworkInfo.getSubtype();
                W = true;
            }
            return V;
        }
        return V;
    }

    private static TelephonyManager G(Context context) {
        return (TelephonyManager) context.getSystemService("phone");
    }

    private static String H(Context context) {
        String str;
        if (!c) {
            return "";
        }
        try {
            str = I(context);
        } catch (Throwable unused) {
            str = null;
        }
        if (TextUtils.isEmpty(str)) {
            c = false;
            return "";
        }
        try {
            byte[] bytes = ms.c("MAAAAAAAAAAAAAAAAAAAAAA").getBytes("UTF-8");
            return new String(mk.a(ms.c("HYW1hcGFkaXVhbWFwYWRpdWFtYXBhZGl1YW1hcGFkaXU").getBytes("UTF-8"), mk.b(str), bytes), "UTF-8");
        } catch (Throwable unused2) {
            c = false;
            return "";
        }
    }

    private static String I(Context context) {
        String str;
        try {
            str = J(context);
        } catch (Throwable unused) {
            str = "";
        }
        return !TextUtils.isEmpty(str) ? str : context == null ? "" : context.getSharedPreferences(ms.c("SU2hhcmVkUHJlZmVyZW5jZUFkaXU"), 0).getString(mn.b(ms.c("RYW1hcF9kZXZpY2VfYWRpdQ")), "");
    }

    private static String J(Context context) {
        RandomAccessFile randomAccessFile;
        ByteArrayOutputStream byteArrayOutputStream;
        String str;
        String[] split;
        String b2 = mn.b(ms.c("LYW1hcF9kZXZpY2VfYWRpdQ"));
        String K2 = K(context);
        if (TextUtils.isEmpty(K2)) {
            return "";
        }
        File file = new File(K2 + File.separator + ms.c("KYmFja3Vwcw"), ms.c("MLmFkaXU"));
        if (file.exists() && file.canRead()) {
            if (file.length() == 0) {
                file.delete();
                return "";
            }
            ByteArrayOutputStream byteArrayOutputStream2 = null;
            try {
                randomAccessFile = new RandomAccessFile(file, t.k);
                try {
                    byte[] bArr = new byte[1024];
                    byteArrayOutputStream = new ByteArrayOutputStream();
                    while (true) {
                        try {
                            int read = randomAccessFile.read(bArr);
                            if (read == -1) {
                                break;
                            }
                            byteArrayOutputStream.write(bArr, 0, read);
                        } catch (Throwable unused) {
                            byteArrayOutputStream2 = byteArrayOutputStream;
                            a(byteArrayOutputStream2);
                            a(randomAccessFile);
                            return "";
                        }
                    }
                    str = new String(byteArrayOutputStream.toByteArray(), "UTF-8");
                } catch (Throwable unused2) {
                }
            } catch (Throwable unused3) {
                randomAccessFile = null;
            }
            if (!TextUtils.isEmpty(str) && str.contains(ms.c("SIw")) && (split = str.split(ms.c("SIw"))) != null && split.length == 2 && TextUtils.equals(b2, split[0])) {
                String str2 = split[1];
                a(byteArrayOutputStream);
                a(randomAccessFile);
                return str2;
            }
            a(byteArrayOutputStream);
            a(randomAccessFile);
        }
        return "";
    }

    private static String K(Context context) {
        try {
            File externalCacheDir = context.getExternalCacheDir();
            if (externalCacheDir == null) {
                externalCacheDir = context.getCacheDir();
            }
            if (externalCacheDir != null) {
                return externalCacheDir.getAbsolutePath();
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    private static synchronized b L(Context context) {
        synchronized (mj.class) {
            try {
                if (X == null) {
                    if (context == null) {
                        return null;
                    }
                    b bVar = new b();
                    X = bVar;
                    bVar.a(context.getApplicationContext());
                }
                return X;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static String b() {
        try {
            if (!TextUtils.isEmpty(e)) {
                return e;
            }
            a aVar = g;
            return aVar == null ? "" : aVar.a();
        } catch (Throwable unused) {
            return "";
        }
    }

    public static a c() {
        return g;
    }

    public static String d() {
        if (Build.VERSION.SDK_INT >= 29) {
            return "";
        }
        try {
            String n2 = n();
            return n2.length() < 5 ? "" : n2.substring(3, 5);
        } catch (Throwable th) {
            th.printStackTrace();
            return "";
        }
    }

    public static String e(final Context context) {
        if (!q || p) {
            return "";
        }
        if (!TextUtils.isEmpty(o)) {
            return o;
        }
        if (t) {
            return o;
        }
        if (Looper.getMainLooper() == Looper.myLooper()) {
            qc.a().b(new qd() { // from class: com.amap.api.col.3nsl.mj.2
                @Override // com.amap.api.col.p0003nsl.qd
                public final void runTask() {
                    mj.A(context);
                    mj.r();
                }
            });
            return o;
        }
        t = true;
        return A(context);
    }

    public static String f(Context context) {
        String str;
        if (u) {
            String str2 = f2968a;
            return str2 == null ? "" : str2;
        }
        try {
            str = f2968a;
        } catch (Throwable unused) {
        }
        if (str != null && !"".equals(str)) {
            return f2968a;
        }
        if (b(context, ms.c("WYW5kcm9pZC5wZXJtaXNzaW9uLldSSVRFX1NFVFRJTkdT"))) {
            f2968a = Settings.System.getString(context.getContentResolver(), "mqBRboGZkQPcAkyk");
        }
        if (!TextUtils.isEmpty(f2968a)) {
            u = true;
            return f2968a;
        }
        try {
            String v2 = v(context);
            f2968a = v2;
            if (!TextUtils.isEmpty(v2)) {
                u = true;
                return f2968a;
            }
        } catch (Throwable unused2) {
        }
        try {
            f2968a = w(context);
            u = true;
        } catch (Throwable unused3) {
        }
        String str3 = f2968a;
        return str3 == null ? "" : str3;
    }

    public static String g() {
        return "";
    }

    public static String h() {
        return z;
    }

    public static String[] i() {
        return new String[]{"", ""};
    }

    public static int j(Context context) {
        try {
            return D(context);
        } catch (Throwable unused) {
            return -1;
        }
    }

    public static NetworkInfo k(Context context) {
        ConnectivityManager E2;
        if (b(context, ms.c("AYW5kcm9pZC5wZXJtaXNzaW9uLkFDQ0VTU19ORVRXT1JLX1NUQVRF")) && (E2 = E(context)) != null) {
            return E2.getActiveNetworkInfo();
        }
        return null;
    }

    public static String l(Context context) {
        try {
            NetworkInfo k2 = k(context);
            if (k2 == null) {
                return null;
            }
            return k2.getExtraInfo();
        } catch (Throwable unused) {
            return null;
        }
    }

    public static String m(Context context) {
        String str;
        String str2;
        try {
            str = D;
        } catch (Throwable unused) {
        }
        if (str != null && !"".equals(str)) {
            return D;
        }
        DisplayMetrics displayMetrics = new DisplayMetrics();
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        if (windowManager == null) {
            return "";
        }
        windowManager.getDefaultDisplay().getMetrics(displayMetrics);
        int i2 = displayMetrics.widthPixels;
        int i3 = displayMetrics.heightPixels;
        if (i3 > i2) {
            str2 = i2 + "*" + i3;
        } else {
            str2 = i3 + "*" + i2;
        }
        D = str2;
        return D;
    }

    public static String n(Context context) {
        try {
            if (!b(context, ms.c("WYW5kcm9pZC5wZXJtaXNzaW9uLlJFQURfUEhPTkVfU1RBVEU="))) {
                return O;
            }
            TelephonyManager G2 = G(context);
            return G2 == null ? "" : G2.getNetworkOperatorName();
        } catch (Throwable unused) {
            return "";
        }
    }

    public static String o(Context context) {
        ConnectivityManager E2;
        NetworkInfo activeNetworkInfo;
        try {
            return (!b(context, ms.c("AYW5kcm9pZC5wZXJtaXNzaW9uLkFDQ0VTU19ORVRXT1JLX1NUQVRF")) || (E2 = E(context)) == null || (activeNetworkInfo = E2.getActiveNetworkInfo()) == null) ? "" : activeNetworkInfo.getTypeName();
        } catch (Throwable unused) {
            return "";
        }
    }

    public static String p(Context context) {
        try {
            String k2 = k();
            try {
                if (TextUtils.isEmpty(k2)) {
                    k2 = a(context);
                }
                if (TextUtils.isEmpty(k2)) {
                    k2 = f(context);
                }
                if (TextUtils.isEmpty(k2)) {
                    k2 = e(context);
                }
                if (TextUtils.isEmpty(k2)) {
                    k2 = g();
                }
                return TextUtils.isEmpty(k2) ? B(context) : k2;
            } catch (Throwable unused) {
                return k2;
            }
        } catch (Throwable unused2) {
            return "";
        }
    }

    public static String q(Context context) {
        return k() + "#" + a(context) + "#" + p(context);
    }

    public static /* synthetic */ boolean r() {
        t = true;
        return true;
    }

    public static String s(Context context) {
        try {
            return C(context);
        } catch (Throwable unused) {
            return "";
        }
    }

    public static String t(Context context) {
        try {
            if (TextUtils.isEmpty(m)) {
                m = mz.a(context);
            }
        } catch (Throwable unused) {
        }
        return m;
    }

    private static String v(Context context) {
        try {
            String b2 = oi.b(context, "Alvin2", "UTDID2", "");
            return TextUtils.isEmpty(b2) ? oi.b(context, "Alvin2", "UTDID", "") : b2;
        } catch (Throwable unused) {
            return "";
        }
    }

    private static String w(Context context) {
        FileInputStream fileInputStream;
        XmlPullParser newPullParser;
        int eventType;
        try {
            File file = new File(context.getExternalCacheDir().getAbsolutePath() + "/.UTSystemConfig/Global/Alvin2.xml");
            newPullParser = Xml.newPullParser();
            fileInputStream = new FileInputStream(file);
        } catch (Throwable unused) {
            fileInputStream = null;
        }
        try {
            newPullParser.setInput(fileInputStream, s.b);
            boolean z2 = false;
            for (eventType = newPullParser.getEventType(); 1 != eventType; eventType = newPullParser.next()) {
                if (eventType != 2) {
                    if (eventType == 3) {
                        z2 = false;
                    } else if (eventType == 4 && z2) {
                        String text = newPullParser.getText();
                        try {
                            fileInputStream.close();
                        } catch (Throwable unused2) {
                        }
                        return text;
                    }
                } else if (newPullParser.getAttributeCount() > 0) {
                    int attributeCount = newPullParser.getAttributeCount();
                    for (int i2 = 0; i2 < attributeCount; i2++) {
                        String attributeValue = newPullParser.getAttributeValue(i2);
                        if ("UTDID2".equals(attributeValue) || "UTDID".equals(attributeValue)) {
                            z2 = true;
                        }
                    }
                }
            }
        } catch (Throwable unused3) {
            if (fileInputStream == null) {
                return "";
            }
            fileInputStream.close();
            return "";
        }
        try {
            fileInputStream.close();
            return "";
        } catch (Throwable unused4) {
            return "";
        }
    }

    private static String x(Context context) {
        try {
            if (!TextUtils.isEmpty(r)) {
                return r;
            }
            byte[] digest = MessageDigest.getInstance(ms.c("IU0hBMQ")).digest(context.getPackageManager().getPackageInfo(context.getPackageName(), 64).signatures[0].toByteArray());
            StringBuffer stringBuffer = new StringBuffer();
            for (byte b2 : digest) {
                stringBuffer.append(Integer.toHexString((b2 & 255) | 256).substring(1, 3));
            }
            String stringBuffer2 = stringBuffer.toString();
            if (!TextUtils.isEmpty(stringBuffer2)) {
                r = stringBuffer2;
            }
            return stringBuffer2;
        } catch (Throwable unused) {
            return "";
        }
    }

    private static String y(Context context) {
        try {
            Class<?> cls = Class.forName(ms.c("WY29tLmFuZHJvaWQuaWQuaW1wbC5JZFByb3ZpZGVySW1wbA"));
            Object invoke = cls.getMethod(ms.c("MZ2V0T0FJRA"), Context.class).invoke(cls.newInstance(), context);
            if (invoke != null) {
                String str = (String) invoke;
                o = str;
                return str;
            }
        } catch (Throwable th) {
            ns.a(th, "oa", "xm");
            p = true;
        }
        return o;
    }

    private static String z(Context context) {
        try {
            Cursor query = context.getContentResolver().query(Uri.parse(ms.c("QY29udGVudDovL2NvbS52aXZvLnZtcy5JZFByb3ZpZGVyL0lkZW50aWZpZXJJZC9PQUlE")), null, null, null, null);
            if (query != null) {
                while (query.moveToNext()) {
                    int columnCount = query.getColumnCount();
                    int i2 = 0;
                    while (true) {
                        if (i2 >= columnCount) {
                            break;
                        }
                        if (ms.c("IdmFsdWU").equals(query.getColumnName(i2))) {
                            o = query.getString(i2);
                            break;
                        }
                        i2++;
                    }
                }
                query.close();
            }
        } catch (Throwable th) {
            p = true;
            ns.a(th, "oa", AssistUtils.BRAND_VIVO);
        }
        return o;
    }

    public static int c(Context context) {
        try {
            return F(context);
        } catch (Throwable th) {
            th.printStackTrace();
            return -1;
        }
    }

    public static String g(Context context) {
        try {
            TelephonyManager G2 = G(context);
            if (G2 == null) {
                return "";
            }
            String networkOperator = G2.getNetworkOperator();
            if (!TextUtils.isEmpty(networkOperator) && networkOperator.length() >= 3) {
                return networkOperator.substring(0, 3);
            }
            return "";
        } catch (Throwable unused) {
            return "";
        }
    }

    public static String h(Context context) {
        TelephonyManager G2;
        if (C) {
            return B;
        }
        try {
            L(context);
            G2 = G(context);
        } catch (Throwable unused) {
        }
        if (G2 == null) {
            return B;
        }
        String networkOperator = G2.getNetworkOperator();
        if (!TextUtils.isEmpty(networkOperator) && networkOperator.length() >= 3) {
            B = networkOperator.substring(3);
            C = true;
            return B;
        }
        C = true;
        return B;
    }

    public static int i(Context context) {
        try {
            return F(context);
        } catch (Throwable unused) {
            return -1;
        }
    }

    public static String j() {
        return i;
    }

    public static void q() {
        T = -1;
        U = false;
        V = -1;
        W = false;
        R = "";
        S = false;
        B = "";
        C = false;
    }

    public static int r(Context context) {
        int i2 = M;
        if (i2 != 0) {
            return i2;
        }
        ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
        if (activityManager == null) {
            return 0;
        }
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        activityManager.getMemoryInfo(memoryInfo);
        int i3 = ((int) (memoryInfo.totalMem / 1024)) / 1024;
        M = i3;
        return i3;
    }

    public static void a(String str) {
        k = str;
    }

    public static void l() {
        try {
            nr.a();
        } catch (Throwable unused) {
        }
    }

    public static String a() {
        return k;
    }

    public static String k() {
        return E;
    }

    public static void a(a aVar) {
        if (g == null) {
            g = aVar;
        }
    }

    public static String b(Context context) {
        try {
            return C(context);
        } catch (Throwable th) {
            th.printStackTrace();
            return "";
        }
    }

    public static String n() {
        return "";
    }

    public static int d(Context context) {
        try {
            return D(context);
        } catch (Throwable th) {
            th.printStackTrace();
            return -1;
        }
    }

    public static String a(final Context context) {
        if (!TextUtils.isEmpty(b)) {
            return b;
        }
        if (context == null) {
            return "";
        }
        String H2 = H(context);
        b = H2;
        if (!TextUtils.isEmpty(H2)) {
            return b;
        }
        if (c() == null || n) {
            return "";
        }
        n = true;
        qc.a().b(new qd() { // from class: com.amap.api.col.3nsl.mj.1
            @Override // com.amap.api.col.p0003nsl.qd
            public final void runTask() {
                try {
                    Map<String, String> b2 = mj.g.b();
                    String a2 = mj.g.a(mj.f(context), "", "", mj.n());
                    if (TextUtils.isEmpty(a2)) {
                        return;
                    }
                    ot.a();
                    String a3 = mj.g.a(context, new String(ot.a(mj.g.a(a2.getBytes(), b2)).f3083a));
                    if (TextUtils.isEmpty(a3)) {
                        return;
                    }
                    mj.b = a3;
                } catch (Throwable unused) {
                }
            }
        });
        return "";
    }

    public static long o() {
        long j2 = L;
        if (j2 != 0) {
            return j2;
        }
        try {
            StatFs statFs = new StatFs(Environment.getRootDirectory().getAbsolutePath());
            StatFs statFs2 = new StatFs(Environment.getExternalStorageDirectory().getAbsolutePath());
            L = ((statFs.getBlockCountLong() * statFs.getBlockSizeLong()) / 1048576) + ((statFs2.getBlockCountLong() * statFs2.getBlockSizeLong()) / 1048576);
        } catch (Throwable unused) {
        }
        return L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean b(Context context, String str) {
        return context != null && context.checkCallingOrSelfPermission(str) == 0;
    }

    public static String e() {
        return "";
    }

    public static String m() {
        return "";
    }

    public static String p() {
        if (!TextUtils.isEmpty(N)) {
            return N;
        }
        String property = System.getProperty("os.arch");
        N = property;
        return property;
    }

    /* JADX WARN: Finally extract failed */
    private static String a(Context context, int i2) {
        try {
            Intent intent = new Intent();
            if (i2 == 2) {
                intent.setAction(ms.c("WY29tLnVvZGlzLm9wZW5kZXZpY2UuT1BFTklEU19TRVJWSUNF"));
                intent.setPackage(ms.c("UY29tLmh1YXdlaS5od2lk"));
            } else if (i2 == 4) {
                intent.setClassName(ms.c("WY29tLnNhbXN1bmcuYW5kcm9pZC5kZXZpY2VpZHNlcnZpY2U"), ms.c("QY29tLnNhbXN1bmcuYW5kcm9pZC5kZXZpY2VpZHNlcnZpY2UuRGV2aWNlSWRTZXJ2aWNl"));
            } else {
                if (i2 != 5) {
                    p = true;
                    return o;
                }
                intent.setClassName(ms.c("YY29tLmhleXRhcC5vcGVuaWQ"), ms.c("SY29tLmhleXRhcC5vcGVuaWQuSWRlbnRpZnlTZXJ2aWNl"));
                intent.setAction(ms.c("EYWN0aW9uLmNvbS5oZXl0YXAub3BlbmlkLk9QRU5fSURfU0VSVklDRQ"));
            }
            c cVar = new c();
            if (context.bindService(intent, cVar, 1)) {
                int i3 = 0;
                while (i3 < 100 && TextUtils.isEmpty(o)) {
                    i3++;
                    if (s != null) {
                        Parcel obtain = Parcel.obtain();
                        Parcel obtain2 = Parcel.obtain();
                        if (i2 == 2) {
                            obtain.writeInterfaceToken(ms.c("UY29tLnVvZGlzLm9wZW5kZXZpY2UuYWlkbC5PcGVuRGV2aWNlSWRlbnRpZmllclNlcnZpY2U"));
                        } else if (i2 == 4) {
                            obtain.writeInterfaceToken(ms.c("UY29tLnNhbXN1bmcuYW5kcm9pZC5kZXZpY2VpZHNlcnZpY2UuSURldmljZUlkU2VydmljZQ"));
                        } else {
                            if (i2 == 5) {
                                try {
                                    obtain.writeInterfaceToken(ms.c("KY29tLmhleXRhcC5vcGVuaWQuSU9wZW5JRA"));
                                    obtain.writeString(context.getPackageName());
                                    obtain.writeString(x(context));
                                    obtain.writeString(ms.c("IT1VJRA"));
                                } catch (Throwable th) {
                                    try {
                                        ns.a(th, "oac", String.valueOf(i2));
                                        obtain2.recycle();
                                    } catch (Throwable th2) {
                                        obtain2.recycle();
                                        obtain.recycle();
                                        throw th2;
                                    }
                                }
                            }
                            obtain2.recycle();
                            obtain.recycle();
                        }
                        s.transact(1, obtain, obtain2, 0);
                        obtain2.readException();
                        o = obtain2.readString();
                        obtain2.recycle();
                        obtain.recycle();
                    }
                    Thread.sleep(15L);
                }
                context.unbindService(cVar);
                s = null;
            }
            return o;
        } catch (Throwable th3) {
            ns.a(th3, "oa", String.valueOf(i2));
            p = true;
            return o;
        }
    }

    public static String f() {
        return "";
    }

    public static void a(boolean z2) {
        q = z2;
    }

    private static void a(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Throwable unused) {
            }
        }
    }
}
