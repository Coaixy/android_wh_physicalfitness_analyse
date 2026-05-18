package com.xiaomi.push.service;

import android.annotation.TargetApi;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;
import android.os.Build;
import android.service.notification.StatusBarNotification;
import android.text.TextUtils;
import com.xiaomi.push.gl;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class af {

    /* renamed from: a, reason: collision with root package name */
    private static Context f12345a;

    /* renamed from: a, reason: collision with other field name */
    private static Object f950a;

    /* renamed from: a, reason: collision with other field name */
    private static WeakHashMap<Integer, af> f951a = new WeakHashMap<>();

    /* renamed from: a, reason: collision with other field name */
    private static boolean f952a;

    /* renamed from: a, reason: collision with other field name */
    private String f953a;
    private String b;

    private af(String str) {
        this.f953a = str;
    }

    private static int a(String str) {
        try {
            return f12345a.getPackageManager().getPackageUid(str, 0);
        } catch (Exception unused) {
            return -1;
        }
    }

    public String b() {
        if (TextUtils.isEmpty(this.b)) {
            this.b = b("default");
        }
        return this.b;
    }

    public String c(String str, String str2) {
        return !m762a() ? str2 : str;
    }

    public String toString() {
        return "NotificationManagerHelper{" + this.f953a + com.alipay.sdk.util.f.d;
    }

    private String b(String str) {
        return b(this.f953a, str);
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x003f -> B:12:0x0040). Please report as a decompilation issue!!! */
    @TargetApi(26)
    /* renamed from: a, reason: collision with other method in class */
    public NotificationChannel m765a(String str) {
        NotificationChannel notificationChannel;
        try {
        } catch (Exception e) {
            m761a("getNotificationChannel error".concat(String.valueOf(e)));
        }
        if (m762a()) {
            List<NotificationChannel> m769a = m769a();
            if (m769a != null) {
                Iterator<NotificationChannel> it = m769a.iterator();
                while (it.hasNext()) {
                    notificationChannel = it.next();
                    if (str.equals(notificationChannel.getId())) {
                        break;
                    }
                }
            }
            notificationChannel = null;
        } else {
            notificationChannel = a().getNotificationChannel(str);
        }
        return notificationChannel;
    }

    private static NotificationManager a() {
        return (NotificationManager) f12345a.getSystemService("notification");
    }

    public static String b(String str, String str2) {
        return a(m762a() ? "mipush|%s|%s" : "mipush_%s_%s", str, str2);
    }

    /* renamed from: a, reason: collision with other method in class */
    public Context m766a() {
        return f12345a;
    }

    /* renamed from: b, reason: collision with other method in class */
    public List<StatusBarNotification> m771b() {
        String str = this.f953a;
        NotificationManager a2 = a();
        List<StatusBarNotification> list = null;
        try {
            if (m762a()) {
                int a3 = com.xiaomi.push.i.a();
                if (a3 != -1) {
                    list = (List) a(com.xiaomi.push.ax.a(f950a, "getAppActiveNotifications", str, Integer.valueOf(a3)));
                }
            } else {
                StatusBarNotification[] activeNotifications = a2.getActiveNotifications();
                if (activeNotifications != null && activeNotifications.length > 0) {
                    ArrayList arrayList = new ArrayList();
                    try {
                        for (StatusBarNotification statusBarNotification : activeNotifications) {
                            if (str.equals(ag.c(statusBarNotification.getNotification()))) {
                                arrayList.add(statusBarNotification);
                            }
                        }
                        list = arrayList;
                    } catch (Throwable th) {
                        th = th;
                        list = arrayList;
                        m761a("getActiveNotifications error ".concat(String.valueOf(th)));
                        return list;
                    }
                }
            }
        } catch (Throwable th2) {
            th = th2;
        }
        return list;
    }

    public static af a(Context context, String str) {
        a(context);
        int hashCode = str.hashCode();
        af afVar = f951a.get(Integer.valueOf(hashCode));
        if (afVar != null) {
            return afVar;
        }
        af afVar2 = new af(str);
        f951a.put(Integer.valueOf(hashCode), afVar2);
        return afVar2;
    }

    private static <T> T a(Object obj) {
        if (obj != null) {
            try {
                return (T) obj.getClass().getMethod("getList", null).invoke(obj, null);
            } catch (Exception unused) {
            }
        }
        return null;
    }

    private static Object a(List list) {
        return Class.forName("android.content.pm.ParceledListSlice").getConstructor(List.class).newInstance(list);
    }

    /* renamed from: a, reason: collision with other method in class */
    public String m767a() {
        return this.f953a;
    }

    /* renamed from: a, reason: collision with other method in class */
    public String m768a(String str) {
        return TextUtils.isEmpty(str) ? b() : com.xiaomi.push.j.m708a(m766a()) ? b(str) : str;
    }

    public static String a(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        String a2 = a("mipush|%s|%s", str2, "");
        return str.startsWith(a2) ? a("mipush_%s_%s", str2, str.replace(a2, "")) : str;
    }

    private static String a(String str, String str2, String str3) {
        return TextUtils.isEmpty(str) ? "" : String.format(str, str2, str3);
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    @TargetApi(26)
    /* renamed from: a, reason: collision with other method in class */
    public List<NotificationChannel> m769a() {
        String str;
        String str2 = this.f953a;
        List<NotificationChannel> list = null;
        try {
            if (m762a()) {
                int a2 = a(str2);
                if (a2 != -1) {
                    List<NotificationChannel> list2 = (List) a(com.xiaomi.push.ax.a(f950a, "getNotificationChannelsForPackage", str2, Integer.valueOf(a2), Boolean.FALSE));
                    str = "mipush|%s|%s";
                    list = list2;
                } else {
                    str = null;
                }
            } else {
                list = a().getNotificationChannels();
                str = "mipush_%s_%s";
            }
            if (!com.xiaomi.push.j.m707a() || list == null) {
                return list;
            }
            ArrayList arrayList = new ArrayList();
            String a3 = a(str, str2, "");
            for (NotificationChannel notificationChannel : list) {
                if (notificationChannel.getId().startsWith(a3)) {
                    arrayList.add(notificationChannel);
                }
            }
            return arrayList;
        } catch (Exception e) {
            m761a("getNotificationChannels error ".concat(String.valueOf(e)));
            return list;
        }
    }

    public void a(int i) {
        String str = this.f953a;
        try {
            if (!m762a()) {
                a().cancel(i);
                return;
            }
            int a2 = com.xiaomi.push.i.a();
            String packageName = m766a().getPackageName();
            if (Build.VERSION.SDK_INT >= 30) {
                com.xiaomi.push.ax.b(f950a, "cancelNotificationWithTag", str, packageName, null, Integer.valueOf(i), Integer.valueOf(a2));
            } else {
                com.xiaomi.push.ax.b(f950a, "cancelNotificationWithTag", str, null, Integer.valueOf(i), Integer.valueOf(a2));
            }
            m761a("cancel succ:".concat(String.valueOf(i)));
        } catch (Exception e) {
            m761a("cancel error".concat(String.valueOf(e)));
        }
    }

    public void a(int i, Notification notification) {
        String str = this.f953a;
        NotificationManager a2 = a();
        try {
            int i2 = Build.VERSION.SDK_INT;
            if (!m762a()) {
                a2.notify(i, notification);
                return;
            }
            notification.extras.putString("xmsf_target_package", str);
            if (i2 >= 29) {
                a2.notifyAsPackage(str, null, i, notification);
            } else {
                a2.notify(i, notification);
            }
        } catch (Exception unused) {
        }
    }

    @TargetApi(26)
    public void a(NotificationChannel notificationChannel) {
        String str = this.f953a;
        try {
            if (!m762a()) {
                a().createNotificationChannel(notificationChannel);
                return;
            }
            int a2 = a(str);
            if (a2 != -1) {
                com.xiaomi.push.ax.b(f950a, "createNotificationChannelsForPackage", str, Integer.valueOf(a2), a(Arrays.asList(notificationChannel)));
            }
        } catch (Exception e) {
            m761a("createNotificationChannel error".concat(String.valueOf(e)));
        }
    }

    public void a(NotificationChannel notificationChannel, boolean z) {
        String str = this.f953a;
        try {
            if (!z) {
                a(notificationChannel);
                return;
            }
            int a2 = a(str);
            if (a2 != -1) {
                com.xiaomi.push.ax.b(f950a, "updateNotificationChannelForPackage", str, Integer.valueOf(a2), notificationChannel);
            }
        } catch (Exception e) {
            m761a("updateNotificationChannel error ".concat(String.valueOf(e)));
        }
    }

    private static void a(Context context) {
        if (f12345a == null) {
            f12345a = context.getApplicationContext();
            NotificationManager a2 = a();
            Boolean bool = (Boolean) com.xiaomi.push.ax.a((Object) a2, "isSystemConditionProviderEnabled", "xmsf_fake_condition_provider_path");
            m761a("fwk is support.init:".concat(String.valueOf(bool)));
            boolean booleanValue = bool != null ? bool.booleanValue() : false;
            f952a = booleanValue;
            if (booleanValue) {
                f950a = com.xiaomi.push.ax.a((Object) a2, "getService", new Object[0]);
            }
        }
    }

    /* renamed from: a, reason: collision with other method in class */
    public static void m761a(String str) {
        com.xiaomi.channel.commonutils.logger.b.m131a("NMHelper:".concat(String.valueOf(str)));
    }

    /* renamed from: a, reason: collision with other method in class */
    private static boolean m762a() {
        if (com.xiaomi.push.j.m707a() && ah.a(f12345a).a(gl.NotificationBelongToAppSwitch.a(), true)) {
            return f952a;
        }
        return false;
    }

    /* renamed from: a, reason: collision with other method in class */
    public static boolean m763a(Context context) {
        a(context);
        return m762a();
    }

    /* renamed from: a, reason: collision with other method in class */
    public boolean m770a(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.startsWith(b(""));
    }

    /* renamed from: a, reason: collision with other method in class */
    private StatusBarNotification[] m764a() {
        if (!com.xiaomi.push.j.m708a(m766a())) {
            return null;
        }
        try {
            Object a2 = com.xiaomi.push.ax.a(f950a, "getActiveNotifications", m766a().getPackageName());
            if (a2 instanceof StatusBarNotification[]) {
                return (StatusBarNotification[]) a2;
            }
            return null;
        } catch (Throwable th) {
            m761a("getAllNotifications error ".concat(String.valueOf(th)));
            return null;
        }
    }
}
