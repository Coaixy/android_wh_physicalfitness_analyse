package com.xiaomi.push.service;

import android.annotation.TargetApi;
import android.app.Notification;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import android.os.Build;
import android.os.Bundle;
import android.service.notification.StatusBarNotification;
import android.text.TextUtils;
import android.util.Pair;
import android.widget.RemoteViews;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.huawei.hms.framework.common.BundleUtil;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.xiaomi.push.af;
import com.xiaomi.push.du;
import com.xiaomi.push.dv;
import com.xiaomi.push.dw;
import com.xiaomi.push.dx;
import com.xiaomi.push.g;
import com.xiaomi.push.gg;
import com.xiaomi.push.gt;
import com.xiaomi.push.hc;
import com.xiaomi.push.service.ae;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class x {

    /* renamed from: a, reason: collision with root package name */
    public static long f12419a;

    /* renamed from: a, reason: collision with other field name */
    private static volatile ab f1059a;

    /* renamed from: a, reason: collision with other field name */
    private static final LinkedList<Pair<Integer, hc>> f1060a = new LinkedList<>();

    /* renamed from: a, reason: collision with other field name */
    private static ExecutorService f1061a = Executors.newCachedThreadPool();

    /* renamed from: com.xiaomi.push.service.x$1, reason: invalid class name */
    public static class AnonymousClass1 extends af.a {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f12420a;

        /* renamed from: a, reason: collision with other field name */
        final /* synthetic */ af f1062a;

        /* renamed from: a, reason: collision with other field name */
        final /* synthetic */ String f1063a;

        public AnonymousClass1(String str, af afVar, int i) {
            this.f1063a = str;
            this.f1062a = afVar;
            this.f12420a = i;
        }

        @Override // com.xiaomi.push.af.a
        /* renamed from: a */
        public final String mo266a() {
            return this.f1063a;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.f1062a.a(this.f12420a);
        }
    }

    public static class a implements Callable<Bitmap> {

        /* renamed from: a, reason: collision with root package name */
        private Context f12421a;

        /* renamed from: a, reason: collision with other field name */
        private String f1064a;

        /* renamed from: a, reason: collision with other field name */
        private boolean f1065a;

        public a(String str, Context context, boolean z) {
            this.f12421a = context;
            this.f1064a = str;
            this.f1065a = z;
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Bitmap call() {
            if (TextUtils.isEmpty(this.f1064a)) {
                com.xiaomi.channel.commonutils.logger.b.m131a("Failed get online picture/icon resource cause picUrl is empty");
            } else {
                if (!this.f1064a.startsWith("http")) {
                    Bitmap a2 = ae.a(this.f12421a, this.f1064a);
                    if (a2 != null) {
                        return a2;
                    }
                    com.xiaomi.channel.commonutils.logger.b.m131a("Failed get online picture/icon resource");
                    return a2;
                }
                ae.b a3 = ae.a(this.f12421a, this.f1064a, this.f1065a);
                if (a3 != null) {
                    return a3.f949a;
                }
                com.xiaomi.channel.commonutils.logger.b.m131a("Failed get online picture/icon resource");
            }
            return null;
        }
    }

    public static class b {

        /* renamed from: a, reason: collision with root package name */
        long f12422a = 0;

        /* renamed from: a, reason: collision with other field name */
        Notification f1066a;
    }

    public static class c {

        /* renamed from: a, reason: collision with other field name */
        public String f1067a;

        /* renamed from: a, reason: collision with root package name */
        public long f12423a = 0;

        /* renamed from: a, reason: collision with other field name */
        public boolean f1068a = false;
    }

    public static int a(Context context, String str) {
        return context.getSharedPreferences("pref_notify_type", 0).getInt(str, Integer.MAX_VALUE);
    }

    private static int b(Context context, String str) {
        int a2 = a(context, str, "mipush_notification");
        int a3 = a(context, str, "mipush_small_notification");
        if (a2 <= 0) {
            a2 = a3 <= 0 ? context.getApplicationInfo().icon : a3;
        }
        return a2 == 0 ? context.getApplicationInfo().logo : a2;
    }

    private static int c(Map<String, String> map) {
        if (map == null) {
            return 0;
        }
        String str = map.get("notification_priority");
        if (TextUtils.isEmpty(str)) {
            return 0;
        }
        try {
            com.xiaomi.channel.commonutils.logger.b.c("priority=".concat(String.valueOf(str)));
            return Integer.parseInt(str);
        } catch (Exception e) {
            com.xiaomi.channel.commonutils.logger.b.d("parsing notification priority error: ".concat(String.valueOf(e)));
            return 0;
        }
    }

    public static boolean d(hc hcVar) {
        return hcVar.a() == gg.Registration;
    }

    public static boolean e(hc hcVar) {
        return m841a(hcVar) || c(hcVar) || m845b(hcVar);
    }

    private static int a(Context context, String str, String str2) {
        if (str.equals(context.getPackageName())) {
            return context.getResources().getIdentifier(str2, "drawable", str);
        }
        return 0;
    }

    private static int b(Map<String, String> map) {
        if (map == null) {
            return 3;
        }
        String str = map.get("channel_importance");
        if (TextUtils.isEmpty(str)) {
            return 3;
        }
        try {
            com.xiaomi.channel.commonutils.logger.b.c("importance=".concat(String.valueOf(str)));
            return Integer.parseInt(str);
        } catch (Exception e) {
            com.xiaomi.channel.commonutils.logger.b.d("parsing channel importance error: ".concat(String.valueOf(e)));
            return 3;
        }
    }

    public static void c(Context context, String str) {
        context.getSharedPreferences("pref_notify_type", 0).edit().remove(str).commit();
    }

    private static int a(Context context, String str, Map<String, String> map, int i, Bundle bundle) {
        ComponentName a2;
        Intent b2 = b(context, str, map, i, bundle);
        if (b2 == null || (a2 = j.a(context, b2)) == null) {
            return 0;
        }
        if (com.xiaomi.push.j.m708a(context) && bundle != null) {
            bundle.putString(a("xmsf.stat.tgtCompo", i), a2.flattenToString());
        }
        return a2.hashCode();
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0183 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x01ba  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.content.Intent b(android.content.Context r8, java.lang.String r9, java.util.Map<java.lang.String, java.lang.String> r10, int r11, android.os.Bundle r12) {
        /*
            Method dump skipped, instructions count: 525
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xiaomi.push.service.x.b(android.content.Context, java.lang.String, java.util.Map, int, android.os.Bundle):android.content.Intent");
    }

    public static boolean c(hc hcVar) {
        gt m611a = hcVar.m611a();
        return a(m611a) && m611a.f606b == 0 && !m841a(hcVar);
    }

    private static int a(Map<String, String> map) {
        String str = map == null ? null : map.get("timeout");
        if (TextUtils.isEmpty(str)) {
            return 0;
        }
        try {
            return Integer.parseInt(str);
        } catch (Exception unused) {
            return 0;
        }
    }

    public static String b(hc hcVar) {
        return m841a(hcVar) ? "E100002" : c(hcVar) ? "E100000" : m845b(hcVar) ? "E100001" : d(hcVar) ? "E100003" : "";
    }

    private static Notification a(Notification notification) {
        Object a2 = com.xiaomi.push.ax.a(notification, "extraNotification");
        if (a2 != null) {
            com.xiaomi.push.ax.a(a2, "setCustomizedIcon", Boolean.TRUE);
        }
        return notification;
    }

    /* renamed from: b, reason: collision with other method in class */
    public static void m843b(Context context, String str) {
        if (!com.xiaomi.push.j.m708a(context) || f1059a == null || TextUtils.isEmpty(str)) {
            return;
        }
        f1059a.a(str);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x009d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static android.app.PendingIntent a(android.content.Context r16, com.xiaomi.push.hc r17, java.lang.String r18, byte[] r19, int r20, int r21, boolean r22, android.os.Bundle r23) {
        /*
            Method dump skipped, instructions count: 355
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xiaomi.push.service.x.a(android.content.Context, com.xiaomi.push.hc, java.lang.String, byte[], int, int, boolean, android.os.Bundle):android.app.PendingIntent");
    }

    public static void b(Context context, String str, int i) {
        context.getSharedPreferences("pref_notify_type", 0).edit().putInt(str, i).commit();
    }

    private static PendingIntent a(Context context, hc hcVar, String str, byte[] bArr, int i, Bundle bundle) {
        return a(context, hcVar, str, bArr, i, 0, a(context, hcVar, str), bundle);
    }

    private static void b(Context context, String str, dw dwVar, Map<String, String> map) {
        int a2;
        if (!com.xiaomi.push.j.m708a(context)) {
            String a3 = a(map, "fcm_icon_uri");
            String a4 = a(map, "fcm_icon_color");
            if (!TextUtils.isEmpty(a3) && !TextUtils.isEmpty(a4) && (a2 = a(context, str, a3)) > 0) {
                dwVar.setSmallIcon(a2);
                dwVar.mo445a(a4);
                return;
            }
        }
        dwVar.setSmallIcon(Icon.createWithResource(str, ag.a(context, str)));
    }

    private static PendingIntent a(Context context, String str, hc hcVar, byte[] bArr, int i, int i2, Bundle bundle) {
        Map<String, String> m578a = hcVar.m611a().m578a();
        if (m578a == null) {
            return null;
        }
        boolean a2 = a(context, hcVar, str);
        if (a2) {
            return a(context, hcVar, str, bArr, i, i2, a2, bundle);
        }
        Intent m836a = m836a(context, str, m578a, i2, bundle);
        if (m836a != null) {
            return PendingIntent.getActivity(context, 0, m836a, Build.VERSION.SDK_INT >= 31 ? 167772160 : 134217728);
        }
        return null;
    }

    /* renamed from: b, reason: collision with other method in class */
    public static boolean m844b(Context context, String str) {
        return context.getSharedPreferences("pref_notify_type", 0).contains(str);
    }

    public static ComponentName a(String str) {
        return new ComponentName(str, "com.xiaomi.mipush.sdk.NotificationClickedActivity");
    }

    /* renamed from: b, reason: collision with other method in class */
    public static boolean m845b(hc hcVar) {
        gt m611a = hcVar.m611a();
        return a(m611a) && m611a.f606b == 1 && !m841a(hcVar);
    }

    public static Intent a(Context context, String str, Map<String, String> map, int i) {
        return b(context, str, map, i, null);
    }

    /* renamed from: b, reason: collision with other method in class */
    private static boolean m846b(Map<String, String> map) {
        if (map != null) {
            return "6".equals(map.get("notification_style_type"));
        }
        com.xiaomi.channel.commonutils.logger.b.m131a("meta extra is null");
        return false;
    }

    /* renamed from: a, reason: collision with other method in class */
    public static Intent m836a(Context context, String str, Map<String, String> map, int i, Bundle bundle) {
        if (m846b(map)) {
            return a(context, str, map, String.format("cust_btn_%s_ne", Integer.valueOf(i)), String.format("cust_btn_%s_iu", Integer.valueOf(i)), String.format("cust_btn_%s_ic", Integer.valueOf(i)), String.format("cust_btn_%s_wu", Integer.valueOf(i)), i, bundle);
        }
        if (i == 1) {
            return a(context, str, map, "notification_style_button_left_notify_effect", "notification_style_button_left_intent_uri", "notification_style_button_left_intent_class", "notification_style_button_left_web_uri", i, bundle);
        }
        if (i == 2) {
            return a(context, str, map, "notification_style_button_mid_notify_effect", "notification_style_button_mid_intent_uri", "notification_style_button_mid_intent_class", "notification_style_button_mid_web_uri", i, bundle);
        }
        if (i == 3) {
            return a(context, str, map, "notification_style_button_right_notify_effect", "notification_style_button_right_intent_uri", "notification_style_button_right_intent_class", "notification_style_button_right_web_uri", i, bundle);
        }
        if (i != 4) {
            return null;
        }
        return a(context, str, map, "notification_colorful_button_notify_effect", "notification_colorful_button_intent_uri", "notification_colorful_button_intent_class", "notification_colorful_button_web_uri", i, bundle);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(8:79|(1:99)(1:83)|84|85|(7:87|(1:89)|74|22|(0)|(0)|52)|90|92|93) */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x0120, code lost:
    
        r5 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x0121, code lost:
    
        com.xiaomi.channel.commonutils.logger.b.d("Cause: " + r5.getMessage());
        r8 = "11";
     */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0145 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x017c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static android.content.Intent a(android.content.Context r4, java.lang.String r5, java.util.Map<java.lang.String, java.lang.String> r6, java.lang.String r7, java.lang.String r8, java.lang.String r9, java.lang.String r10, int r11, android.os.Bundle r12) {
        /*
            Method dump skipped, instructions count: 464
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xiaomi.push.service.x.a(android.content.Context, java.lang.String, java.util.Map, java.lang.String, java.lang.String, java.lang.String, java.lang.String, int, android.os.Bundle):android.content.Intent");
    }

    private static Bitmap a(Context context, int i) {
        return a(context.getResources().getDrawable(i));
    }

    private static Bitmap a(Context context, String str, boolean z) {
        Bitmap bitmap;
        Future submit = f1061a.submit(new a(str, context, z));
        try {
            try {
                bitmap = (Bitmap) submit.get(180L, TimeUnit.SECONDS);
                if (bitmap == null) {
                }
            } finally {
                submit.cancel(true);
            }
        } catch (InterruptedException | ExecutionException | TimeoutException e) {
            com.xiaomi.channel.commonutils.logger.b.a(e);
            submit.cancel(true);
            bitmap = null;
        }
        return bitmap;
    }

    public static Bitmap a(Drawable drawable) {
        if (drawable instanceof BitmapDrawable) {
            return ((BitmapDrawable) drawable).getBitmap();
        }
        int intrinsicWidth = drawable.getIntrinsicWidth();
        if (intrinsicWidth <= 0) {
            intrinsicWidth = 1;
        }
        int intrinsicHeight = drawable.getIntrinsicHeight();
        Bitmap createBitmap = Bitmap.createBitmap(intrinsicWidth, intrinsicHeight > 0 ? intrinsicHeight : 1, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        drawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
        drawable.draw(canvas);
        return createBitmap;
    }

    private static RemoteViews a(Context context, hc hcVar, byte[] bArr) {
        gt m611a = hcVar.m611a();
        String a2 = a(hcVar);
        if (m611a != null && m611a.m578a() != null) {
            Map<String, String> m578a = m611a.m578a();
            String str = m578a.get("layout_name");
            String str2 = m578a.get("layout_value");
            if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
                try {
                    Resources resourcesForApplication = context.getPackageManager().getResourcesForApplication(a2);
                    int identifier = resourcesForApplication.getIdentifier(str, TtmlNode.TAG_LAYOUT, a2);
                    if (identifier == 0) {
                        return null;
                    }
                    RemoteViews remoteViews = new RemoteViews(a2, identifier);
                    try {
                        JSONObject jSONObject = new JSONObject(str2);
                        if (jSONObject.has("text")) {
                            JSONObject jSONObject2 = jSONObject.getJSONObject("text");
                            Iterator<String> keys = jSONObject2.keys();
                            while (keys.hasNext()) {
                                String next = keys.next();
                                String string = jSONObject2.getString(next);
                                int identifier2 = resourcesForApplication.getIdentifier(next, "id", a2);
                                if (identifier2 > 0) {
                                    remoteViews.setTextViewText(identifier2, string);
                                }
                            }
                        }
                        if (jSONObject.has("image")) {
                            JSONObject jSONObject3 = jSONObject.getJSONObject("image");
                            Iterator<String> keys2 = jSONObject3.keys();
                            while (keys2.hasNext()) {
                                String next2 = keys2.next();
                                String string2 = jSONObject3.getString(next2);
                                int identifier3 = resourcesForApplication.getIdentifier(next2, "id", a2);
                                int identifier4 = resourcesForApplication.getIdentifier(string2, "drawable", a2);
                                if (identifier3 > 0) {
                                    remoteViews.setImageViewResource(identifier3, identifier4);
                                }
                            }
                        }
                        if (jSONObject.has(CrashHianalyticsData.TIME)) {
                            JSONObject jSONObject4 = jSONObject.getJSONObject(CrashHianalyticsData.TIME);
                            Iterator<String> keys3 = jSONObject4.keys();
                            while (keys3.hasNext()) {
                                String next3 = keys3.next();
                                String string3 = jSONObject4.getString(next3);
                                if (string3.length() == 0) {
                                    string3 = "yy-MM-dd hh:mm";
                                }
                                int identifier5 = resourcesForApplication.getIdentifier(next3, "id", a2);
                                if (identifier5 > 0) {
                                    remoteViews.setTextViewText(identifier5, new SimpleDateFormat(string3).format(new Date(System.currentTimeMillis())));
                                }
                            }
                        }
                        return remoteViews;
                    } catch (JSONException e) {
                        com.xiaomi.channel.commonutils.logger.b.a(e);
                        return null;
                    }
                } catch (PackageManager.NameNotFoundException e2) {
                    com.xiaomi.channel.commonutils.logger.b.a(e2);
                }
            }
        }
        return null;
    }

    @TargetApi(16)
    private static dw a(Context context, hc hcVar, byte[] bArr, String str, int i) {
        String a2 = a(hcVar);
        Map<String, String> m578a = hcVar.m611a().m578a();
        String str2 = m578a.get("notification_style_type");
        dw a3 = (!com.xiaomi.push.j.m708a(context) || f1059a == null) ? null : f1059a.a(context, i, a2, m578a);
        if (a3 != null) {
            a3.a(m578a);
            return a3;
        }
        if ("2".equals(str2)) {
            dw dwVar = new dw(context);
            Bitmap a4 = TextUtils.isEmpty(m578a.get("notification_bigPic_uri")) ? null : a(context, m578a.get("notification_bigPic_uri"), false);
            if (a4 == null) {
                com.xiaomi.channel.commonutils.logger.b.m131a("can not get big picture.");
                return dwVar;
            }
            Notification.BigPictureStyle bigPictureStyle = new Notification.BigPictureStyle(dwVar);
            bigPictureStyle.bigPicture(a4);
            bigPictureStyle.setSummaryText(str);
            bigPictureStyle.bigLargeIcon((Bitmap) null);
            dwVar.setStyle(bigPictureStyle);
            return dwVar;
        }
        if ("1".equals(str2)) {
            dw dwVar2 = new dw(context);
            dwVar2.setStyle(new Notification.BigTextStyle().bigText(str));
            return dwVar2;
        }
        if ("4".equals(str2) && com.xiaomi.push.j.m707a()) {
            dv dvVar = new dv(context, a2);
            if (!TextUtils.isEmpty(m578a.get("notification_banner_image_uri"))) {
                dvVar.setLargeIcon(a(context, m578a.get("notification_banner_image_uri"), false));
            }
            if (!TextUtils.isEmpty(m578a.get("notification_banner_icon_uri"))) {
                dvVar.b(a(context, m578a.get("notification_banner_icon_uri"), false));
            }
            dvVar.a(m578a);
            return dvVar;
        }
        if (!"3".equals(str2) || !com.xiaomi.push.j.m707a()) {
            return new dw(context);
        }
        dx dxVar = new dx(context, i, a2);
        if (!TextUtils.isEmpty(m578a.get("notification_colorful_button_text"))) {
            Bundle bundle = new Bundle();
            PendingIntent a5 = a(context, a2, hcVar, bArr, i, 4, bundle);
            if (a5 != null) {
                dxVar.a(m578a.get("notification_colorful_button_text"), a5).mo445a(m578a.get("notification_colorful_button_bg_color"));
            }
            dxVar.addExtras(bundle);
        }
        if (!TextUtils.isEmpty(m578a.get("notification_colorful_bg_color"))) {
            dxVar.b(m578a.get("notification_colorful_bg_color"));
        } else if (!TextUtils.isEmpty(m578a.get("notification_colorful_bg_image_uri"))) {
            dxVar.setLargeIcon(a(context, m578a.get("notification_colorful_bg_image_uri"), false));
        }
        dxVar.a(m578a);
        return dxVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:109:0x0364  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x037d  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x039e  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x03ba A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0406  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0411  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x027b  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0253  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x01de  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x01eb  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0208  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x025f  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0282  */
    @android.annotation.SuppressLint({"NewApi"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static com.xiaomi.push.service.x.b a(android.content.Context r26, com.xiaomi.push.hc r27, byte[] r28, android.widget.RemoteViews r29, android.app.PendingIntent r30, int r31) {
        /*
            Method dump skipped, instructions count: 1177
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xiaomi.push.service.x.a(android.content.Context, com.xiaomi.push.hc, byte[], android.widget.RemoteViews, android.app.PendingIntent, int):com.xiaomi.push.service.x$b");
    }

    /* renamed from: a, reason: collision with other method in class */
    public static c m837a(Context context, hc hcVar, byte[] bArr) {
        int i;
        Map<String, String> map;
        Bundle bundle;
        String str;
        c cVar = new c();
        g.b a2 = com.xiaomi.push.g.a(context, a(hcVar), true);
        gt m611a = hcVar.m611a();
        if (m611a != null) {
            i = m611a.c();
            map = m611a.m578a();
        } else {
            i = 0;
            map = null;
        }
        int b2 = com.xiaomi.push.t.b(a(hcVar), i);
        if (com.xiaomi.push.j.m708a(context) && a2 == g.b.NOT_ALLOWED) {
            if (m611a != null) {
                du.a(context.getApplicationContext()).a(hcVar.b(), b(hcVar), m611a.m577a(), "10:" + a(hcVar));
            }
            str = "Do not notify because user block " + a(hcVar) + "‘s notification";
        } else if (com.xiaomi.push.j.m708a(context) && f1059a != null && f1059a.m754a(context, b2, a(hcVar), map)) {
            if (m611a != null) {
                du.a(context.getApplicationContext()).a(hcVar.b(), b(hcVar), m611a.m577a(), "14:" + a(hcVar));
            }
            str = "Do not notify because card notification is canceled or sequence incorrect";
        } else {
            RemoteViews a3 = a(context, hcVar, bArr);
            Bundle bundle2 = new Bundle();
            PendingIntent a4 = a(context, hcVar, hcVar.b(), bArr, b2, bundle2);
            if (a4 != null) {
                b a5 = a(context, hcVar, bArr, a3, a4, b2);
                cVar.f12423a = a5.f12422a;
                cVar.f1067a = a(hcVar);
                Notification notification = a5.f1066a;
                if (com.xiaomi.push.j.m708a(context) && notification != null && (bundle = notification.extras) != null && map != null) {
                    bundle.putAll(bundle2);
                    ag.a(map, notification.extras, "use_clicked_activity", "xmsf.stat.useNCA", false);
                }
                if (com.xiaomi.push.j.m707a()) {
                    if (!TextUtils.isEmpty(m611a.m577a())) {
                        notification.extras.putString("message_id", m611a.m577a());
                    }
                    notification.extras.putString("local_paid", hcVar.m612a());
                    ag.a(map, notification.extras, "msg_busi_type");
                    ag.a(map, notification.extras, "disable_notification_flags");
                    String str2 = m611a.m583b() == null ? null : m611a.m583b().get("score_info");
                    if (!TextUtils.isEmpty(str2)) {
                        notification.extras.putString("score_info", str2);
                    }
                    notification.extras.putString("pushUid", a(m611a.f604a, "n_stats_expose"));
                    notification.extras.putString("eventMessageType", String.valueOf(c(hcVar) ? 1000 : m841a(hcVar) ? 3000 : -1));
                    notification.extras.putString(HiAnalyticsConstant.BI_KEY_TARGET_PACKAGE, a(hcVar));
                }
                String str3 = m611a.m578a() != null ? m611a.m578a().get("message_count") : null;
                if (com.xiaomi.push.j.m707a() && str3 != null) {
                    try {
                        ag.a(notification, Integer.parseInt(str3));
                    } catch (NumberFormatException e) {
                        du.a(context.getApplicationContext()).b(hcVar.b(), b(hcVar), m611a.m577a(), "8");
                        com.xiaomi.channel.commonutils.logger.b.d("fail to set message count. ".concat(String.valueOf(e)));
                    }
                }
                String a6 = a(hcVar);
                ag.m772a(notification, a6);
                af a7 = af.a(context, a6);
                if (com.xiaomi.push.j.m708a(context) && f1059a != null) {
                    f1059a.a(hcVar, m611a.m578a(), b2, notification);
                }
                if (com.xiaomi.push.j.m708a(context) && f1059a != null && f1059a.a(m611a.m578a(), b2, notification)) {
                    com.xiaomi.channel.commonutils.logger.b.b("consume this notificaiton by agent");
                } else {
                    a7.a(b2, notification);
                    cVar.f1068a = true;
                    com.xiaomi.channel.commonutils.logger.b.m131a("notification: " + m611a.m577a() + " is notifyied");
                }
                if (com.xiaomi.push.j.m707a() && com.xiaomi.push.j.m708a(context)) {
                    ad.a().a(context, b2, notification);
                    bb.m797a(context, a6, b2, m611a.m577a(), notification);
                }
                if (m841a(hcVar)) {
                    du.a(context.getApplicationContext()).a(hcVar.b(), b(hcVar), m611a.m577a(), 3002, null);
                }
                if (c(hcVar)) {
                    du.a(context.getApplicationContext()).a(hcVar.b(), b(hcVar), m611a.m577a(), 1002, null);
                }
                Pair<Integer, hc> pair = new Pair<>(Integer.valueOf(b2), hcVar);
                LinkedList<Pair<Integer, hc>> linkedList = f1060a;
                synchronized (linkedList) {
                    try {
                        linkedList.add(pair);
                        if (linkedList.size() > 100) {
                            linkedList.remove();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return cVar;
            }
            if (m611a != null) {
                du.a(context.getApplicationContext()).a(hcVar.b(), b(hcVar), m611a.m577a(), "11");
            }
            str = "The click PendingIntent is null. ";
        }
        com.xiaomi.channel.commonutils.logger.b.m131a(str);
        return cVar;
    }

    private static String a(Context context, String str, Map<String, String> map) {
        return (map == null || TextUtils.isEmpty(map.get("channel_name"))) ? com.xiaomi.push.g.m532b(context, str) : map.get("channel_name");
    }

    public static String a(hc hcVar) {
        gt m611a;
        if ("com.xiaomi.xmsf".equals(hcVar.f696b) && (m611a = hcVar.m611a()) != null && m611a.m578a() != null) {
            String str = m611a.m578a().get("miui_package_name");
            if (!TextUtils.isEmpty(str)) {
                return str;
            }
        }
        return hcVar.f696b;
    }

    public static String a(String str, int i) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        return str + BundleUtil.UNDERLINE_TAG + i;
    }

    public static String a(Map<String, String> map, int i) {
        String str;
        if (i == 0) {
            str = "notify_effect";
        } else if (m846b(map)) {
            str = String.format("cust_btn_%s_ne", Integer.valueOf(i));
        } else if (i == 1) {
            str = "notification_style_button_left_notify_effect";
        } else if (i == 2) {
            str = "notification_style_button_mid_notify_effect";
        } else if (i == 3) {
            str = "notification_style_button_right_notify_effect";
        } else {
            str = i == 4 ? "notification_colorful_button_notify_effect" : null;
        }
        if (map == null || str == null) {
            return null;
        }
        return map.get(str);
    }

    private static String a(Map<String, String> map, String str) {
        if (map != null) {
            return map.get(str);
        }
        return null;
    }

    private static void a(Context context, Intent intent, hc hcVar, gt gtVar, String str, int i, Bundle bundle) {
        ComponentName component;
        if (hcVar == null || gtVar == null || TextUtils.isEmpty(str)) {
            return;
        }
        String a2 = a(gtVar.m578a(), i);
        if (TextUtils.isEmpty(a2)) {
            return;
        }
        if (an.f12361a.equals(a2) || an.b.equals(a2) || an.c.equals(a2)) {
            intent.putExtra("messageId", str);
            intent.putExtra("local_paid", hcVar.f692a);
            if (!TextUtils.isEmpty(hcVar.f696b)) {
                intent.putExtra(HiAnalyticsConstant.BI_KEY_TARGET_PACKAGE, hcVar.f696b);
            }
            intent.putExtra("job_key", a(gtVar.m578a(), "jobkey"));
            intent.putExtra(i + "_target_component", a(context, hcVar.f696b, gtVar.m578a(), i, bundle));
            if (!com.xiaomi.push.j.m708a(context) || bundle == null || (component = intent.getComponent()) == null) {
                return;
            }
            bundle.putString(a("xmsf.stat.transfCompo", i), component.flattenToString());
        }
    }

    /* renamed from: a, reason: collision with other method in class */
    public static void m838a(Context context, String str) {
        a(context, str, -1);
    }

    public static void a(Context context, String str, int i) {
        a(context, str, i, -1);
    }

    public static void a(Context context, String str, int i, int i2) {
        boolean z;
        if (context == null || TextUtils.isEmpty(str) || i < -1) {
            return;
        }
        af a2 = af.a(context, str);
        List<StatusBarNotification> m771b = a2.m771b();
        if (com.xiaomi.push.t.a(m771b)) {
            return;
        }
        LinkedList linkedList = new LinkedList();
        int i3 = 0;
        if (i == -1) {
            z = true;
        } else {
            i3 = ((str.hashCode() / 10) * 10) + i;
            z = false;
        }
        Iterator<StatusBarNotification> it = m771b.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            StatusBarNotification next = it.next();
            if (!TextUtils.isEmpty(String.valueOf(next.getId()))) {
                int id = next.getId();
                if (z) {
                    linkedList.add(next);
                    a2.a(id);
                } else if (i3 == id) {
                    d.a(context, next, i2);
                    linkedList.add(next);
                    a2.a(id);
                    break;
                }
            }
        }
        a(context, (LinkedList<? extends Object>) linkedList);
    }

    private static void a(Context context, String str, dw dwVar, Map<String, String> map) {
        int a2 = a(context, str, "mipush_small_notification");
        int a3 = a(context, str, "mipush_notification");
        if (com.xiaomi.push.j.m708a(context)) {
            if (a2 <= 0 || a3 <= 0) {
                b(context, str, dwVar, map);
                return;
            } else {
                dwVar.setSmallIcon(a2);
                dwVar.setLargeIcon(a(context, a3));
                return;
            }
        }
        if (a2 > 0) {
            dwVar.setSmallIcon(a2);
        } else {
            b(context, str, dwVar, map);
        }
        if (a3 > 0) {
            dwVar.setLargeIcon(a(context, a3));
        }
    }

    public static void a(Context context, String str, String str2, String str3) {
        if (context == null || TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3)) {
            return;
        }
        af a2 = af.a(context, str);
        List<StatusBarNotification> m771b = a2.m771b();
        if (com.xiaomi.push.t.a(m771b)) {
            return;
        }
        LinkedList linkedList = new LinkedList();
        for (StatusBarNotification statusBarNotification : m771b) {
            Notification notification = statusBarNotification.getNotification();
            if (notification != null && !TextUtils.isEmpty(String.valueOf(statusBarNotification.getId()))) {
                int id = statusBarNotification.getId();
                String a3 = ag.a(notification);
                String b2 = ag.b(notification);
                if (!TextUtils.isEmpty(a3) && !TextUtils.isEmpty(b2) && a(a3, str2) && a(b2, str3)) {
                    linkedList.add(statusBarNotification);
                    a2.a(id);
                }
            }
        }
        a(context, (LinkedList<? extends Object>) linkedList);
    }

    public static void a(Context context, LinkedList<? extends Object> linkedList) {
        if (linkedList == null || linkedList.size() <= 0) {
            return;
        }
        az.a(context, "category_clear_notification", "clear_notification", linkedList.size(), "");
    }

    private static void a(Intent intent) {
        if (intent == null) {
            return;
        }
        intent.setFlags(intent.getFlags() & (-196));
    }

    @TargetApi(16)
    private static void a(dw dwVar, Context context, String str, hc hcVar, byte[] bArr, int i) {
        PendingIntent a2;
        PendingIntent a3;
        PendingIntent a4;
        PendingIntent a5;
        Map<String, String> m578a = hcVar.m611a().m578a();
        if (TextUtils.equals("3", m578a.get("notification_style_type")) || TextUtils.equals("4", m578a.get("notification_style_type"))) {
            return;
        }
        Bundle bundle = new Bundle();
        if (m846b(m578a)) {
            for (int i2 = 1; i2 <= 3; i2++) {
                String str2 = m578a.get(String.format("cust_btn_%s_n", Integer.valueOf(i2)));
                if (!TextUtils.isEmpty(str2) && (a5 = a(context, str, hcVar, bArr, i, i2, bundle)) != null) {
                    dwVar.addAction(0, str2, a5);
                }
            }
            dwVar.addExtras(bundle);
            return;
        }
        if (!TextUtils.isEmpty(m578a.get("notification_style_button_left_name")) && (a4 = a(context, str, hcVar, bArr, i, 1, bundle)) != null) {
            dwVar.addAction(0, m578a.get("notification_style_button_left_name"), a4);
        }
        if (!TextUtils.isEmpty(m578a.get("notification_style_button_mid_name")) && (a3 = a(context, str, hcVar, bArr, i, 2, bundle)) != null) {
            dwVar.addAction(0, m578a.get("notification_style_button_mid_name"), a3);
        }
        if (!TextUtils.isEmpty(m578a.get("notification_style_button_right_name")) && (a2 = a(context, str, hcVar, bArr, i, 3, bundle)) != null) {
            dwVar.addAction(0, m578a.get("notification_style_button_right_name"), a2);
        }
        dwVar.addExtras(bundle);
    }

    private static boolean a(Context context, hc hcVar, String str) {
        if (hcVar != null && hcVar.m611a() != null && hcVar.m611a().m578a() != null && !TextUtils.isEmpty(str)) {
            return Boolean.parseBoolean(hcVar.m611a().m578a().get("use_clicked_activity")) && j.a(context, a(str));
        }
        com.xiaomi.channel.commonutils.logger.b.m131a("should clicked activity params are null.");
        return false;
    }

    /* renamed from: a, reason: collision with other method in class */
    public static boolean m839a(Context context, String str) {
        return com.xiaomi.push.g.m533b(context, str);
    }

    /* renamed from: a, reason: collision with other method in class */
    public static boolean m840a(Context context, String str, boolean z) {
        return com.xiaomi.push.j.m707a() && !z && m839a(context, str);
    }

    private static boolean a(gt gtVar) {
        if (gtVar == null) {
            return false;
        }
        String m577a = gtVar.m577a();
        return !TextUtils.isEmpty(m577a) && m577a.length() == 22 && "satuigmo".indexOf(m577a.charAt(0)) >= 0;
    }

    /* renamed from: a, reason: collision with other method in class */
    public static boolean m841a(hc hcVar) {
        gt m611a = hcVar.m611a();
        return a(m611a) && m611a.l();
    }

    private static boolean a(String str, String str2) {
        return TextUtils.isEmpty(str) || str2.contains(str);
    }

    /* renamed from: a, reason: collision with other method in class */
    public static boolean m842a(Map<String, String> map) {
        if (map == null || !map.containsKey("notify_foreground")) {
            return true;
        }
        return "1".equals(map.get("notify_foreground"));
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0072, code lost:
    
        r1 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0070, code lost:
    
        if (android.text.TextUtils.isEmpty(r3) == false) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x004e, code lost:
    
        if (android.text.TextUtils.isEmpty(r3) == false) goto L19;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static java.lang.String[] a(android.content.Context r3, com.xiaomi.push.gt r4) {
        /*
            java.lang.String r0 = r4.m585c()
            java.lang.String r1 = r4.d()
            java.util.Map r4 = r4.m578a()
            if (r4 == 0) goto L73
            android.content.res.Resources r2 = r3.getResources()
            android.util.DisplayMetrics r2 = r2.getDisplayMetrics()
            int r2 = r2.widthPixels
            android.content.res.Resources r3 = r3.getResources()
            android.util.DisplayMetrics r3 = r3.getDisplayMetrics()
            float r3 = r3.density
            float r2 = (float) r2
            float r2 = r2 / r3
            r3 = 1056964608(0x3f000000, float:0.5)
            float r2 = r2 + r3
            java.lang.Float r3 = java.lang.Float.valueOf(r2)
            int r3 = r3.intValue()
            r2 = 320(0x140, float:4.48E-43)
            if (r3 > r2) goto L51
            java.lang.String r3 = "title_short"
            java.lang.Object r3 = r4.get(r3)
            java.lang.String r3 = (java.lang.String) r3
            boolean r2 = android.text.TextUtils.isEmpty(r3)
            if (r2 != 0) goto L42
            r0 = r3
        L42:
            java.lang.String r3 = "description_short"
            java.lang.Object r3 = r4.get(r3)
            java.lang.String r3 = (java.lang.String) r3
            boolean r4 = android.text.TextUtils.isEmpty(r3)
            if (r4 != 0) goto L73
            goto L72
        L51:
            r2 = 360(0x168, float:5.04E-43)
            if (r3 <= r2) goto L73
            java.lang.String r3 = "title_long"
            java.lang.Object r3 = r4.get(r3)
            java.lang.String r3 = (java.lang.String) r3
            boolean r2 = android.text.TextUtils.isEmpty(r3)
            if (r2 != 0) goto L64
            r0 = r3
        L64:
            java.lang.String r3 = "description_long"
            java.lang.Object r3 = r4.get(r3)
            java.lang.String r3 = (java.lang.String) r3
            boolean r4 = android.text.TextUtils.isEmpty(r3)
            if (r4 != 0) goto L73
        L72:
            r1 = r3
        L73:
            java.lang.String[] r3 = new java.lang.String[]{r0, r1}
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xiaomi.push.service.x.a(android.content.Context, com.xiaomi.push.gt):java.lang.String[]");
    }
}
