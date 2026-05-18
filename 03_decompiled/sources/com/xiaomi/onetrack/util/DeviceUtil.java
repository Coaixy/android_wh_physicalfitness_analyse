package com.xiaomi.onetrack.util;

import android.annotation.SuppressLint;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.provider.Settings;
import android.telephony.SubscriptionManager;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class DeviceUtil {

    /* renamed from: a, reason: collision with root package name */
    public static final int f11971a = 15;
    public static final int b = 6;
    private static final int e = 15;
    private static Method f = null;
    private static Method g = null;
    private static Object h = null;
    private static Method i = null;
    private static Method j = null;
    private static volatile String k = null;
    private static volatile String l = null;
    private static String m = null;
    private static String n = null;
    private static String o = null;
    private static String p = null;
    private static volatile boolean q = false;
    private static final String c = ijiami_1011.s.s.s.d(new byte[]{112, 81, 65, 93, 85, 86, 52, 17, 91, 92}, "447463");
    private static final String d = ijiami_1011.s.s.s.d(new byte[0], "2c4286");
    private static final String r = ijiami_1011.s.s.s.d(new byte[]{6, 7, 83, 0, 5, 8, 81, 85, 2, 0, 7, 86, 6, 7, 83, 0}, "67c058");

    public static class GAIDClient {

        /* renamed from: a, reason: collision with root package name */
        private static final String f11972a = ijiami_1011.s.s.s.d(new byte[]{35, 115, 125, 33, 37, 14, 8, 0, 92, 68}, "d24efb");

        public static final class AdvertisingConnection implements ServiceConnection {

            /* renamed from: a, reason: collision with root package name */
            private static final int f11973a = 30000;
            private boolean b;
            private IBinder c;

            private AdvertisingConnection() {
                this.b = false;
            }

            public IBinder a() {
                IBinder iBinder = this.c;
                if (iBinder != null) {
                    return iBinder;
                }
                if (iBinder == null && !this.b) {
                    synchronized (this) {
                        try {
                            wait(30000L);
                            if (this.c == null) {
                                throw new InterruptedException(ijiami_1011.s.s.s.d(new byte[]{47, 88, 66, 68, 85, 11, 15, 11, 87, 83, 67, 70, 14, 69, Ascii.SYN, 7, 89, 10, 15, 0, 81, 68, Ascii.ETB, Ascii.DC2, 8, 90, 83, 11, 67, 16, 65, 17, 93, 16, 80, 9, 14, 80, 90, 1, Ascii.SYN, Ascii.DC4, 13, 4, 75, 16, 68, 3, 19, 65, 95, 7, 83}, "a76d6d"));
                            }
                        } finally {
                        }
                    }
                }
                return this.c;
            }

            @Override // android.content.ServiceConnection
            public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
                synchronized (this) {
                    this.c = iBinder;
                    notifyAll();
                }
            }

            @Override // android.content.ServiceConnection
            public void onServiceDisconnected(ComponentName componentName) {
                this.b = true;
                this.c = null;
            }
        }

        public static final class a implements IInterface {

            /* renamed from: a, reason: collision with root package name */
            private IBinder f11974a;

            public a(IBinder iBinder) {
                this.f11974a = iBinder;
            }

            public String a() {
                if (this.f11974a == null) {
                    return "";
                }
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(ijiami_1011.s.s.s.d(new byte[]{5, 10, 90, Ascii.RS, 6, 94, 14, 2, 94, 85, Ascii.EM, 7, 8, 1, 69, 95, 8, 85, 79, 2, 95, 67, Ascii.EM, 7, 2, Ascii.SYN, Ascii.EM, 89, 5, 84, 15, 17, 91, 86, 94, 3, Ascii.DC4, 75, 94, 94, Ascii.NAK, 84, 19, 11, 83, 92, Ascii.EM, 47, 39, 1, 65, 85, 19, 69, 8, Ascii.SYN, 91, 94, 80, 47, 2, 54, 82, 66, Ascii.ETB, 88, 2, 0}, "fe70a1"));
                    this.f11974a.transact(1, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readString();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f11974a;
            }

            public boolean a(boolean z) {
                if (this.f11974a == null) {
                    return false;
                }
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(ijiami_1011.s.s.s.d(new byte[]{84, 94, 84, 77, 85, 95, 14, 2, 94, 85, Ascii.EM, 7, 89, 85, 75, 12, 91, 84, 79, 2, 95, 67, Ascii.EM, 7, 83, 66, Ascii.ETB, 10, 86, 85, 15, 17, 91, 86, 94, 3, 69, Ascii.US, 80, 13, 70, 85, 19, 11, 83, 92, Ascii.EM, 47, 118, 85, 79, 6, SignedBytes.MAX_POWER_OF_TWO, 68, 8, Ascii.SYN, 91, 94, 80, 47, 83, 98, 92, 17, 68, 89, 2, 0}, "719c20"));
                    obtain.writeInt(z ? 1 : 0);
                    this.f11974a.transact(2, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readInt() != 0;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }
        }

        private GAIDClient() {
        }

        public static String a(Context context) {
            if (!c(context)) {
                p.a(f11972a, ijiami_1011.s.s.s.d(new byte[]{117, 89, 87, 5, 15, 82, 65, Ascii.NAK, 94, 81, 78, 70, 65, 83, 74, Ascii.DC4, 10, 84, 4, 69, 91, 67, Ascii.ETB, 8, 93, 66, Ascii.CAN, 3, Ascii.NAK, 86, 8, 9, 83, 82, 91, 3}, "268bc7"));
                return "";
            }
            AdvertisingConnection advertisingConnection = new AdvertisingConnection();
            try {
                try {
                    Intent intent = new Intent(ijiami_1011.s.s.s.d(new byte[]{6, 14, 90, Ascii.SYN, 94, 89, 14, 2, 94, 85, Ascii.EM, 7, 11, 5, 69, 87, 80, 82, 79, 2, 95, 67, Ascii.EM, 7, 1, Ascii.DC2, Ascii.EM, 81, 93, 83, 15, 17, 91, 86, 94, 3, Ascii.ETB, 79, 68, 93, 75, SignedBytes.MAX_POWER_OF_TWO, 8, 6, 87, Ascii.RS, 100, 50, 36, 51, 99}, "ea7896"));
                    intent.setPackage(ijiami_1011.s.s.s.d(new byte[]{6, 92, 91, Ascii.EM, 6, 12, 14, 2, 94, 85, Ascii.EM, 7, 11, 87, 68, 88, 8, 7, 79, 2, 95, 67}, "e367ac"));
                    if (context.bindService(intent, advertisingConnection, 1)) {
                        return new a(advertisingConnection.a()).a();
                    }
                } catch (Exception e) {
                    p.a(f11972a, ijiami_1011.s.s.s.d(new byte[]{100, 77, 1, 70, SignedBytes.MAX_POWER_OF_TWO, Ascii.DC2, 38, 10, 93, 87, 91, 3, Ascii.NAK, 121, 32, 125, 125, Ascii.DC2, 7, 4, 91, 92, 82, 2, Ascii.NAK}, "58d492"), e);
                }
                return "";
            } finally {
                context.unbindService(advertisingConnection);
            }
        }

        public static boolean b(Context context) {
            if (!c(context)) {
                p.a(f11972a, ijiami_1011.s.s.s.d(new byte[]{37, 12, 14, 83, 85, 81, 65, Ascii.NAK, 94, 81, 78, 70, 17, 6, 19, 66, 80, 87, 4, 69, 91, 67, Ascii.ETB, 8, 13, Ascii.ETB, 65, 85, 79, 85, 8, 9, 83, 82, 91, 3}, "bca494"));
                return false;
            }
            AdvertisingConnection advertisingConnection = new AdvertisingConnection();
            try {
                try {
                    Intent intent = new Intent(ijiami_1011.s.s.s.d(new byte[]{87, 89, 94, 72, 87, 92, 14, 2, 94, 85, Ascii.EM, 7, 90, 82, 65, 9, 89, 87, 79, 2, 95, 67, Ascii.EM, 7, 80, 69, Ascii.GS, 15, 84, 86, 15, 17, 91, 86, 94, 3, 70, Ascii.CAN, SignedBytes.MAX_POWER_OF_TWO, 3, 66, 69, 8, 6, 87, Ascii.RS, 100, 50, 117, 100, 103}, "463f03"));
                    intent.setPackage(ijiami_1011.s.s.s.d(new byte[]{84, 93, 12, Ascii.EM, 94, 91, 14, 2, 94, 85, Ascii.EM, 7, 89, 86, 19, 88, 80, 80, 79, 2, 95, 67}, "72a794"));
                    if (context.bindService(intent, advertisingConnection, 1)) {
                        return new a(advertisingConnection.a()).a(true);
                    }
                } catch (Exception e) {
                    p.a(f11972a, ijiami_1011.s.s.s.d(new byte[]{55, 66, 81, 19, 78, 69, 38, 10, 93, 87, 91, 3, 70, 94, 71, 45, 94, 8, 8, 17, 115, 84, 99, Ascii.DC4, 7, 84, 95, 8, 89, 2, 36, 11, 83, 82, 91, 3, 2, Ascii.ETB, 82, 0, 94, 9, 4, 1, Ascii.DC2}, "f74a7e"), e);
                }
                return false;
            } finally {
                context.unbindService(advertisingConnection);
            }
        }

        private static boolean c(Context context) {
            try {
                context.getPackageManager().getPackageInfo(ijiami_1011.s.s.s.d(new byte[]{80, 91, 91, Ascii.ESC, 85, 15, 5, Ascii.ETB, 93, 89, 83, 72, 69, 81, 88, 81, 93, 15, 6}, "34654a"), 16384);
                return true;
            } catch (PackageManager.NameNotFoundException unused) {
                return false;
            }
        }
    }

    static {
        try {
            f = Class.forName(ijiami_1011.s.s.s.d(new byte[]{82, 91, 87, 65, 10, 92, 5, 75, 93, 67, Ascii.EM, 53, 74, 70, 71, 86, 8, 101, 19, 10, 66, 85, 69, Ascii.DC2, 90, 80, SignedBytes.MAX_POWER_OF_TWO}, "3533e5")).getMethod(ijiami_1011.s.s.s.d(new byte[]{82, 82, SignedBytes.MAX_POWER_OF_TWO}, "574cf4"), String.class);
        } catch (Throwable th) {
            p.b(ijiami_1011.s.s.s.d(new byte[]{114, 4, 69, 88, 82, 80, 52, 17, 91, 92}, "6a3115"), ijiami_1011.s.s.s.d(new byte[]{Ascii.SYN, Byte.MAX_VALUE, 3, 69, 96, 66, 14, Ascii.NAK, Ascii.DC2, 89, 89, 15, 17, Ascii.CAN, 0, 80, 89, 92, 4, 1, Ascii.DC2, 85, 79, 92, 69}, "e8f100") + th.getMessage());
        }
    }

    public static String a(Context context) {
        if (!TextUtils.isEmpty(k)) {
            return k;
        }
        g(context);
        return !TextUtils.isEmpty(k) ? k : "";
    }

    public static String b() {
        return Build.MODEL;
    }

    public static String c() {
        return a(ijiami_1011.s.s.s.d(new byte[]{74, 91, Ascii.FS, 65, Ascii.SYN, 90, 5, 16, 81, 68, Ascii.EM, 11, 89, 70, 89, 84, 16, 91, 0, 8, 87}, "8421d5"));
    }

    public static String d() {
        return Build.MANUFACTURER;
    }

    public static String e(Context context) {
        if (!TextUtils.isEmpty(m)) {
            return m;
        }
        if (GAIDClient.b(context)) {
            return "";
        }
        String a2 = GAIDClient.a(context);
        if (TextUtils.isEmpty(a2)) {
            return "";
        }
        m = a2;
        return a2;
    }

    public static List<String> f(Context context) {
        List<String> g2 = g(context);
        ArrayList arrayList = new ArrayList();
        if (g2 != null && !g2.isEmpty()) {
            for (int i2 = 0; i2 < g2.size(); i2++) {
                if (!TextUtils.isEmpty(g2.get(i2))) {
                    arrayList.add(i2, com.xiaomi.onetrack.d.d.c(g2.get(i2)));
                }
            }
        }
        return arrayList;
    }

    private static List<String> g() {
        return null;
    }

    @SuppressLint({"MissingPermission"})
    public static List<String> h(Context context) {
        return null;
    }

    public static String i(Context context) {
        try {
            List<String> h2 = h(context);
            if (h2 == null) {
                return "";
            }
            for (int i2 = 0; i2 < h2.size(); i2++) {
                h2.set(i2, com.xiaomi.onetrack.d.d.h(h2.get(i2)));
            }
            return h2.toString();
        } catch (Throwable th) {
            p.b(p.a(c), ijiami_1011.s.s.s.d(new byte[]{82, 4, 66, Byte.MAX_VALUE, 14, 93, 8, 41, 91, 67, 67, 43, 81, 84, Ascii.SYN, 80, 2, 81, 13, 0, 86, 17}, "5a66c8"), th);
            return "";
        }
    }

    public static String j(Context context) {
        return com.xiaomi.onetrack.util.oaid.a.a().a(context);
    }

    public static String k(Context context) {
        try {
            if (z.b(p)) {
                return p;
            }
            String string = Settings.System.getString(context.getContentResolver(), ijiami_1011.s.s.s.d(new byte[]{87, 95, 82, 75, 89, 94, 5, 58, 91, 84}, "616967"));
            if (!z.b(string) || r.equals(string)) {
                return "";
            }
            p = string;
            return string;
        } catch (Throwable th) {
            p.a(p.a(c), ijiami_1011.s.s.s.d(new byte[]{5, 7, 16, 89, 94, 5, 19, 10, 91, 84, Ascii.ETB, 2, 66, Ascii.SYN, 12, 74, 95, Ascii.SYN, 0, 7, 94, 85, 13}, "bbd80a") + th.getMessage());
            return "";
        }
    }

    private static List<String> l(Context context) {
        return null;
    }

    @SuppressLint({"MissingPermission"})
    private static List<String> m(Context context) {
        return null;
    }

    private static String a(String str) {
        try {
            Method method = f;
            if (method != null) {
                return String.valueOf(method.invoke(null, str));
            }
        } catch (Exception e2) {
            p.a(c, ijiami_1011.s.s.s.d(new byte[]{94, 87, 68, 100, 68, 93, 17, 69, 84, 81, 94, 10, 92, 86, 16, 81, 78, 8, 65}, "920462") + e2.getMessage());
        }
        return null;
    }

    public static String b(Context context) {
        if (!TextUtils.isEmpty(n)) {
            return n;
        }
        String a2 = a(context);
        if (TextUtils.isEmpty(a2)) {
            return "";
        }
        String c2 = com.xiaomi.onetrack.d.d.c(a2);
        n = c2;
        return c2;
    }

    public static String c(Context context) {
        if (!TextUtils.isEmpty(l)) {
            return l;
        }
        g(context);
        return !TextUtils.isEmpty(l) ? l : "";
    }

    public static String d(Context context) {
        if (!TextUtils.isEmpty(o)) {
            return o;
        }
        String c2 = c(context);
        if (TextUtils.isEmpty(c2)) {
            return "";
        }
        String c3 = com.xiaomi.onetrack.d.d.c(c2);
        o = c3;
        return c3;
    }

    public static void e() {
        com.xiaomi.onetrack.util.oaid.a.a().b();
    }

    public static boolean f() {
        return com.xiaomi.onetrack.util.oaid.a.a().c();
    }

    @SuppressLint({"MissingPermission"})
    public static List<String> g(Context context) {
        return null;
    }

    private static boolean h() {
        if (ijiami_1011.s.s.s.d(new byte[]{80, Ascii.DC2, 81, 69}, "4a56c0").equals(a(ijiami_1011.s.s.s.d(new byte[]{65, 1, 74, 69, 94, 74, Ascii.NAK, 75, SignedBytes.MAX_POWER_OF_TWO, 81, 83, 15, 94, 74, 85, 67, 91, 77, 8, Ascii.SYN, 91, 93, Ascii.EM, 5, 94, 10, 94, 95, 80}, "1d8679")))) {
            return true;
        }
        String str = Build.DEVICE;
        return ijiami_1011.s.s.s.d(new byte[]{95, 85, Ascii.NAK, 92, 13, 81, 62, Ascii.DC2, 87, 68, 104, 12, 81, 15}, "36f44c").equals(str) || ijiami_1011.s.s.s.d(new byte[]{94, 81, 65, 14, 11, 87, 62, Ascii.DC2, 87, 68, 104, Ascii.DC2, 86, 86}, "222f2e").equals(str) || ijiami_1011.s.s.s.d(new byte[]{123, 117, 0, 7, 1, 6, 81, 87, 0}, "382705").equals(str) || ijiami_1011.s.s.s.d(new byte[]{113, 122, 7, 84, 80, 85, 81, 87, 1}, "975daf").equals(str) || ijiami_1011.s.s.s.d(new byte[]{7, 75, 11, 80, 88, 13}, "f9f16d").equals(str) || ijiami_1011.s.s.s.d(new byte[]{125, 117, 7, 1, 83, 82, 81, 84, 3}, "5851bf").equals(str) || ijiami_1011.s.s.s.d(new byte[]{121, 47, 11, 5, 6, 82, 81, 84, 0}, "1b957f").equals(str);
    }

    private static boolean i() {
        return false;
    }

    public static void a() {
        m = null;
    }

    private static boolean b(String str) {
        return (str == null || str.length() != 15 || str.matches(ijiami_1011.s.s.s.d(new byte[]{106, 82, 72, 19}, "4bb7bb"))) ? false : true;
    }

    private static boolean c(String str) {
        return str != null && str.length() >= 6 && str.length() <= 15 && !str.matches(ijiami_1011.s.s.s.d(new byte[]{58, 4, Ascii.ESC, Ascii.SYN}, "d4122b"));
    }

    private static boolean a(List<String> list) {
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            if (!b(it.next())) {
                return true;
            }
        }
        return false;
    }

    private static String[] b(Class<?> cls, Class<?> cls2, TelephonyManager telephonyManager, SubscriptionManager subscriptionManager) {
        return new String[2];
    }

    private static String[] a(Class<?> cls, Class<?> cls2, TelephonyManager telephonyManager, SubscriptionManager subscriptionManager) {
        return new String[2];
    }
}
