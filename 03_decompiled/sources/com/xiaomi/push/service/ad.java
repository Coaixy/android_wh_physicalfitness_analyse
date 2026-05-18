package com.xiaomi.push.service;

import android.annotation.TargetApi;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.drawable.Icon;
import android.os.Build;
import android.os.Bundle;
import android.service.notification.StatusBarNotification;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.util.DisplayMetrics;
import com.xiaomi.push.gl;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@TargetApi(24)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
class ad {

    /* renamed from: a, reason: collision with root package name */
    private static ad f12339a = new ad();

    /* renamed from: a, reason: collision with other field name */
    private SpannableString f943a;

    public class a {

        /* renamed from: a, reason: collision with other field name */
        List<b> f944a;
        List<b> b;

        private a() {
            this.f944a = new ArrayList();
            this.b = new ArrayList();
        }
    }

    public class b {

        /* renamed from: a, reason: collision with root package name */
        int f12341a;

        /* renamed from: a, reason: collision with other field name */
        Notification f945a;

        public b(int i, Notification notification) {
            this.f12341a = i;
            this.f945a = notification;
        }

        public String toString() {
            return "id:" + this.f12341a;
        }
    }

    private ad() {
    }

    private int a(String str, String str2) {
        return ("GroupSummary" + str + str2).hashCode();
    }

    private String b(Notification notification) {
        if (notification == null) {
            return null;
        }
        return m759b(notification) ? a(notification) : notification.getGroup();
    }

    private PendingIntent a(Context context, String str) {
        if (context == null && TextUtils.isEmpty(str)) {
            com.xiaomi.channel.commonutils.logger.b.m131a("ctx or pkg must not be null in getting launch intent");
            return null;
        }
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null) {
                com.xiaomi.channel.commonutils.logger.b.m131a("pm must not be null in getting launch intent");
                return null;
            }
            Intent launchIntentForPackage = packageManager.getLaunchIntentForPackage(str);
            if (launchIntentForPackage == null) {
                com.xiaomi.channel.commonutils.logger.b.m131a("targetIntent must not be null in getting launch intent");
                return null;
            }
            launchIntentForPackage.addFlags(268435456);
            return Build.VERSION.SDK_INT >= 31 ? PendingIntent.getActivity(context, 0, launchIntentForPackage, 33554432) : PendingIntent.getActivity(context, 0, launchIntentForPackage, 0);
        } catch (Throwable th) {
            com.xiaomi.channel.commonutils.logger.b.d("error occurred during getting launch pendingIntent. exception:".concat(String.valueOf(th)));
            return null;
        }
    }

    private void b(Context context, int i, Notification notification) {
        String str;
        String c = ag.c(notification);
        if (TextUtils.isEmpty(c)) {
            str = "group restore not extract pkg from notification:".concat(String.valueOf(i));
        } else {
            af a2 = af.a(context, c);
            List<StatusBarNotification> a3 = a(a2);
            if (a3 != null) {
                for (StatusBarNotification statusBarNotification : a3) {
                    Notification notification2 = statusBarNotification.getNotification();
                    if (notification2 != null && m759b(notification2) && statusBarNotification.getId() != i) {
                        Notification.Builder recoverBuilder = Notification.Builder.recoverBuilder(context, statusBarNotification.getNotification());
                        recoverBuilder.setGroup(a(notification2));
                        ag.a(recoverBuilder, m758a(notification2));
                        a2.a(statusBarNotification.getId(), recoverBuilder.build());
                        com.xiaomi.channel.commonutils.logger.b.b("group restore notification:" + statusBarNotification.getId());
                    }
                }
                return;
            }
            str = "group restore not get notifications";
        }
        com.xiaomi.channel.commonutils.logger.b.m131a(str);
    }

    /* renamed from: a, reason: collision with other method in class */
    private SpannableString m756a(Context context, String str) {
        Resources resources;
        DisplayMetrics displayMetrics;
        int max;
        if (this.f943a == null) {
            int i = (context == null || (resources = context.getResources()) == null || (displayMetrics = resources.getDisplayMetrics()) == null || (max = Math.max(displayMetrics.heightPixels, displayMetrics.widthPixels)) <= 0) ? 200 : max / 16;
            if (TextUtils.isEmpty(str)) {
                str = "新消息";
            }
            StringBuilder sb = new StringBuilder(str.length() + i + 12);
            sb.append(str);
            for (int i2 = 0; i2 < i; i2++) {
                sb.append(' ');
            }
            sb.append("GroupSummary");
            SpannableString spannableString = new SpannableString(sb.toString());
            spannableString.setSpan(new ForegroundColorSpan(0), str.length(), sb.length(), 33);
            this.f943a = spannableString;
        }
        return this.f943a;
    }

    /* renamed from: b, reason: collision with other method in class */
    private boolean m759b(Notification notification) {
        Bundle bundle;
        if (notification == null || notification.getGroup() == null || (bundle = notification.extras) == null) {
            return false;
        }
        return notification.getGroup().equals(String.format("pushmask_%s_%s", Long.valueOf(bundle.getLong("push_src_group_time")), a(notification)));
    }

    public static ad a() {
        return f12339a;
    }

    private boolean b(Context context) {
        return ah.a(context).a(gl.NotificationAutoGroupSwitch.a(), true);
    }

    private String a(Notification notification) {
        Bundle bundle;
        if (notification == null || (bundle = notification.extras) == null) {
            return null;
        }
        return bundle.getString("push_src_group_name");
    }

    public String a(Context context, Notification.Builder builder, String str) {
        if (!m757a() || !a(context)) {
            return str;
        }
        long currentTimeMillis = System.currentTimeMillis();
        Bundle extras = builder.getExtras();
        extras.putString("push_src_group_name", str);
        extras.putLong("push_src_group_time", currentTimeMillis);
        return String.format("pushmask_%s_%s", Long.valueOf(currentTimeMillis), str);
    }

    private List<StatusBarNotification> a(af afVar) {
        List<StatusBarNotification> m771b = afVar != null ? afVar.m771b() : null;
        if (m771b == null || m771b.size() == 0) {
            return null;
        }
        return m771b;
    }

    public void a(Context context, int i, Notification notification) {
        if (m757a()) {
            if (a(context)) {
                try {
                    b(context, i, notification);
                } catch (Exception e) {
                    com.xiaomi.channel.commonutils.logger.b.m131a("group notify handle restore error ".concat(String.valueOf(e)));
                }
            }
            if (b(context)) {
                try {
                    a(context, i, notification, true);
                } catch (Exception e2) {
                    com.xiaomi.channel.commonutils.logger.b.m131a("group notify handle auto error ".concat(String.valueOf(e2)));
                }
            }
        }
    }

    private void a(Context context, int i, Notification notification, boolean z) {
        Notification notification2;
        String str;
        String c = ag.c(notification);
        if (TextUtils.isEmpty(c)) {
            str = "group auto not extract pkg from notification:".concat(String.valueOf(i));
        } else {
            List<StatusBarNotification> a2 = a(af.a(context, c));
            if (a2 != null) {
                String b2 = b(notification);
                HashMap hashMap = new HashMap();
                for (StatusBarNotification statusBarNotification : a2) {
                    if (statusBarNotification.getNotification() != null && statusBarNotification.getId() != i) {
                        a(hashMap, statusBarNotification);
                    }
                }
                for (Map.Entry<String, a> entry : hashMap.entrySet()) {
                    String key = entry.getKey();
                    if (!TextUtils.isEmpty(key)) {
                        a value = entry.getValue();
                        if (z && key.equals(b2) && !m759b(notification)) {
                            (m758a(notification) ? value.b : value.f944a).add(new b(i, notification));
                        }
                        int size = value.f944a.size();
                        if (value.b.size() <= 0) {
                            if (z && size >= 2) {
                                notification2 = value.f944a.get(0).f945a;
                                a(context, c, key, notification2);
                            }
                        } else if (size <= 0) {
                            a(context, c, key);
                        } else if (ah.a(context).a(gl.NotificationGroupUpdateTimeSwitch.a(), false) && (notification2 = value.b.get(0).f945a) != null) {
                            notification2.when = System.currentTimeMillis();
                            a(context, c, key, notification2);
                        }
                    }
                }
                return;
            }
            str = "group auto not get notifications";
        }
        com.xiaomi.channel.commonutils.logger.b.m131a(str);
    }

    private void a(Context context, String str, String str2) {
        com.xiaomi.channel.commonutils.logger.b.b("group cancel summary:".concat(String.valueOf(str2)));
        af.a(context, str).a(a(str, str2));
    }

    private void a(Context context, String str, String str2, Notification notification) {
        try {
            if (TextUtils.isEmpty(str2)) {
                com.xiaomi.channel.commonutils.logger.b.m131a("group show summary group is null");
                return;
            }
            int a2 = ag.a(context, str);
            if (a2 == 0) {
                com.xiaomi.channel.commonutils.logger.b.m131a("group show summary not get icon from ".concat(String.valueOf(str)));
                return;
            }
            af a3 = af.a(context, str);
            int i = Build.VERSION.SDK_INT;
            String c = a3.c(notification.getChannelId(), "groupSummary");
            NotificationChannel m765a = a3.m765a(c);
            if ("groupSummary".equals(c) && m765a == null) {
                a3.a(new NotificationChannel(c, "group_summary", 3));
            }
            Notification.Builder builder = new Notification.Builder(context, c);
            ag.a(builder, true);
            Notification build = builder.setContentTitle(m756a(context, "新消息")).setContentText("你有一条新消息").setSmallIcon(Icon.createWithResource(str, a2)).setAutoCancel(true).setGroup(str2).setGroupSummary(true).build();
            if (i >= 31) {
                build.contentIntent = a(context, str);
            }
            if (!com.xiaomi.push.j.m713c() && "com.xiaomi.xmsf".equals(context.getPackageName())) {
                ag.m772a(build, str);
            }
            int a4 = a(str, str2);
            a3.a(a4, build);
            com.xiaomi.channel.commonutils.logger.b.b("group show summary notify:".concat(String.valueOf(a4)));
        } catch (Exception e) {
            com.xiaomi.channel.commonutils.logger.b.m131a("group show summary error ".concat(String.valueOf(e)));
        }
    }

    private void a(Map<String, a> map, StatusBarNotification statusBarNotification) {
        String b2 = b(statusBarNotification.getNotification());
        a aVar = map.get(b2);
        if (aVar == null) {
            aVar = new a();
            map.put(b2, aVar);
        }
        (m758a(statusBarNotification.getNotification()) ? aVar.b : aVar.f944a).add(new b(statusBarNotification.getId(), statusBarNotification.getNotification()));
    }

    /* renamed from: a, reason: collision with other method in class */
    private boolean m757a() {
        return true;
    }

    /* renamed from: a, reason: collision with other method in class */
    private boolean m758a(Notification notification) {
        if (notification == null) {
            return false;
        }
        Object a2 = com.xiaomi.push.ax.a((Object) notification, "isGroupSummary", (Object[]) null);
        if (a2 instanceof Boolean) {
            return ((Boolean) a2).booleanValue();
        }
        return false;
    }

    private boolean a(Context context) {
        if (b(context) && af.m763a(context)) {
            return ah.a(context).a(gl.LatestNotificationNotIntoGroupSwitch.a(), false);
        }
        return false;
    }
}
