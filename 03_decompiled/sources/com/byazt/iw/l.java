package com.byazt.iw;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.drawable.Icon;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Pair;
import android.util.SparseArray;
import android.widget.RemoteViews;
import androidx.core.app.NotificationCompat;
import androidx.core.content.FileProvider;
import com.byazt.ip.re;
import com.bykv.vk.openvk.api.proto.ValueSet;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import java.io.File;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

@com.byazt.od.st(st = {0, 1, 796, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public final class l implements Function<SparseArray<Object>, Object> {
    public static volatile l st;
    public final Context ix;
    public Function<SparseArray<Object>, Object> l;

    private l(Context context) {
        this.ix = context;
    }

    private Map<String, Object> ix(Map<String, Object> map) {
        String concat;
        String str;
        String str2;
        String str3;
        if (map == null) {
            return null;
        }
        HashMap hashMap = new HashMap();
        String str4 = (String) map.get("install_app_name");
        Bitmap bitmap = (Bitmap) map.get("install_icon_bitmap");
        String str5 = (String) map.get("install_action_type");
        Object obj = map.get("install_click_type");
        String str6 = (String) map.get("install_package_name");
        String str7 = (String) map.get("install_tag");
        String str8 = (String) map.get("install_value");
        String str9 = (String) map.get("install_log_extra");
        int intValue = obj != null ? ((Integer) obj).intValue() : -1;
        Object obj2 = map.get("install_download_id");
        int intValue2 = obj2 != null ? ((Integer) obj2).intValue() : -1;
        Object obj3 = map.get("install_enable_target_34");
        boolean booleanValue = obj3 != null ? ((Boolean) obj3).booleanValue() : false;
        RemoteViews remoteViews = new RemoteViews(this.ix.getPackageName(), this.ix.getResources().getIdentifier("tt_install_notification_layout", TtmlNode.TAG_LAYOUT, this.ix.getPackageName()));
        int t = st.t();
        int sl = st.sl();
        int ax = st.ax();
        int ek = st.ek();
        int e = st.e();
        if (intValue == 1) {
            concat = "打开".concat(String.valueOf(str4));
            str = "应用已安装完成";
            str2 = "去打开";
        } else {
            concat = "安装".concat(String.valueOf(str4));
            str = "应用已下载完成";
            str2 = "去安装";
        }
        String str10 = str;
        String str11 = concat;
        String str12 = str2;
        remoteViews.setTextViewText(sl, str10);
        remoteViews.setTextViewText(ax, str11);
        remoteViews.setTextViewText(ek, str12);
        int c = st.c();
        if (c == 0 && (c = st.x()) == 0) {
            c = st.i();
        }
        int i = c;
        remoteViews.setImageViewIcon(t, Icon.createWithBitmap(bitmap));
        PendingIntent st2 = st(str5, intValue, intValue2, booleanValue, str6, str7, str8, str9);
        remoteViews.setOnClickPendingIntent(e, st2);
        remoteViews.setOnClickPendingIntent(ek, st2);
        String str13 = "csj_" + this.ix.getPackageName();
        try {
            NotificationChannel notificationChannel = new NotificationChannel(str13, "csj_install", 4);
            notificationChannel.setShowBadge(true);
            notificationChannel.setBypassDnd(true);
            str3 = "notification";
            try {
                ((NotificationManager) this.ix.getSystemService(str3)).createNotificationChannel(notificationChannel);
            } catch (Throwable th) {
                th = th;
                re.st(th);
                NotificationCompat.Builder st3 = st(str13);
                st3.setStyle(new NotificationCompat.DecoratedCustomViewStyle()).setContentIntent(st2).setSmallIcon(i).setContentTitle(str10).setContentText(str11).setPriority(1).setDefaults(-1).setVisibility(1).setAutoCancel(true);
                Notification build = st3.build();
                build.contentView = remoteViews;
                hashMap.put(str3, build);
                return hashMap;
            }
        } catch (Throwable th2) {
            th = th2;
            str3 = "notification";
        }
        NotificationCompat.Builder st32 = st(str13);
        st32.setStyle(new NotificationCompat.DecoratedCustomViewStyle()).setContentIntent(st2).setSmallIcon(i).setContentTitle(str10).setContentText(str11).setPriority(1).setDefaults(-1).setVisibility(1).setAutoCancel(true);
        Notification build2 = st32.build();
        build2.contentView = remoteViews;
        hashMap.put(str3, build2);
        return hashMap;
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x0282  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x04e3  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x04ef  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x04e5  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0264  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private java.util.Map<java.lang.String, java.lang.Object> l(java.util.Map<java.lang.String, java.lang.Object> r28) {
        /*
            Method dump skipped, instructions count: 1348
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.iw.l.l(java.util.Map):java.util.Map");
    }

    public static l st() {
        return st;
    }

    public static l st(Context context) {
        if (st == null) {
            synchronized (l.class) {
                try {
                    if (st == null) {
                        st = new l(context);
                    }
                } finally {
                }
            }
        }
        return st;
    }

    public <T> T st(Class<T> cls, int i, Map<String, Object> map) {
        re.ix("xgc_dl", "api:".concat(String.valueOf(i)));
        if (i == 0) {
            if (this.l != null) {
                SparseArray<Object> sparseArray = new SparseArray<>();
                sparseArray.put(-99999987, 0);
                sparseArray.put(0, map);
                return (T) this.l.apply(sparseArray);
            }
            return (T) Boolean.FALSE;
        }
        if (i == 159) {
            if (map != null) {
                Object obj = map.get("n");
                if (obj instanceof Function) {
                    this.l = (Function) obj;
                }
            }
            return null;
        }
        if (i == 161) {
            return (T) ix(map);
        }
        if (i == 155) {
            return (T) st((String) map.get("custom_authority"), (String) map.get("custom_file_path"));
        }
        if (i != 156) {
            return null;
        }
        return (T) st(map);
    }

    public void st(Map<String, Object> map, int i) {
        SparseArray<Object> sparseArray = new SparseArray<>();
        sparseArray.put(-99999987, Integer.valueOf(i));
        sparseArray.put(0, map);
        Function<SparseArray<Object>, Object> function = this.l;
        if (function != null) {
            function.apply(sparseArray);
        }
    }

    private NotificationCompat.Builder st(String str) {
        try {
            return new NotificationCompat.Builder(this.ix, str);
        } catch (NoSuchMethodError unused) {
            return new NotificationCompat.Builder(this.ix);
        }
    }

    private Map<String, Object> st(Map<String, Object> map) {
        Map<String, Object> map2;
        if (map == null || (map2 = (Map) map.get("params")) == null) {
            return null;
        }
        Map<String, Object> l = l(map2);
        Object obj = l.get("remote_views");
        Object obj2 = l.get("builder_content_type");
        int intValue = ((Integer) map2.get("notification_type")).intValue();
        String str = (String) map2.get("channel_id");
        int intValue2 = ((Integer) map2.get("download_status")).intValue();
        NotificationCompat.Builder st2 = st(str);
        st2.setWhen(((Long) map2.get("first_time")).longValue());
        Object obj3 = map2.get("notification_group");
        if (obj3 != null && (obj3 instanceof String)) {
            st2.setGroup((String) obj3);
            st2.setGroupSummary(false);
        }
        st2.setStyle(new NotificationCompat.DecoratedCustomViewStyle());
        if (intValue == 1 || intValue == 4 || intValue == 2) {
            st2.setContentIntent((PendingIntent) l.get("apa_click_content_intent"));
            st2.setAutoCancel(false);
        } else if (intValue == 3) {
            st2.setAutoCancel(true);
            if (intValue2 == -3) {
                Object obj4 = map2.get("auto_cancel");
                if ((obj4 instanceof Boolean) && ((Boolean) obj4).booleanValue()) {
                    st2.setAutoCancel(false);
                }
            }
            st2.setContentIntent((PendingIntent) l.get("complete_click_content_intent"));
            st2.setDeleteIntent((PendingIntent) l.get("hide_click_content_intent"));
        }
        if (intValue == 3 && intValue2 == -3 && (obj2 instanceof String)) {
            st2.setContentText((String) obj2);
        }
        Object obj5 = l.get("builder_small_icon");
        if (obj5 instanceof Integer) {
            st2.setSmallIcon(((Integer) obj5).intValue());
        }
        Notification build = st2.build();
        build.contentView = (RemoteViews) obj;
        l.put("notification", build);
        return l;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x002e, code lost:
    
        if (r4 == null) goto L16;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean ix(android.content.Context r4) {
        /*
            r0 = 0
            if (r4 != 0) goto L4
            return r0
        L4:
            java.lang.String r1 = "#7f0b0198"
            int r1 = android.graphics.Color.parseColor(r1)     // Catch: java.lang.Throwable -> L2d
            int r2 = com.byazt.iw.st.st()     // Catch: java.lang.Throwable -> L2d
            int r3 = com.byazt.iw.st.ix()     // Catch: java.lang.Throwable -> L2d
            int[] r2 = new int[]{r2, r3}     // Catch: java.lang.Throwable -> L2d
            int r3 = com.byazt.iw.st.l()     // Catch: java.lang.Throwable -> L2d
            android.content.res.TypedArray r4 = r4.obtainStyledAttributes(r3, r2)     // Catch: java.lang.Throwable -> L2d
            int r2 = r4.getColor(r0, r0)     // Catch: java.lang.Throwable -> L2e
            if (r1 != r2) goto L29
            r4.recycle()     // Catch: java.lang.Throwable -> L27
        L27:
            r4 = 1
            return r4
        L29:
            r4.recycle()     // Catch: java.lang.Throwable -> L31
            goto L31
        L2d:
            r4 = 0
        L2e:
            if (r4 == 0) goto L31
            goto L29
        L31:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.iw.l.ix(android.content.Context):boolean");
    }

    private boolean ix(Object obj) {
        return (obj instanceof Integer) && ((Integer) obj).intValue() >= 2;
    }

    private Pair<Intent, Boolean> st(Context context, long j, boolean z) {
        if (z) {
            return new Pair<>(new Intent(context, (Class<?>) ApiDownloadHandleNotificationActivity.class), Boolean.TRUE);
        }
        return new Pair<>(new Intent(context, (Class<?>) ApiDownloadHandlerService.class), Boolean.FALSE);
    }

    private PendingIntent st(String str, int i, int i2, boolean z, String str2) {
        Pair<Intent, Boolean> st2 = st(this.ix, i2, z);
        Intent intent = (Intent) st2.first;
        intent.setAction(str);
        intent.putExtra("extra_click_download_ids", i2);
        intent.putExtra("extra_click_download_type", i);
        intent.putExtra("extra_from_notification", true);
        intent.putExtra("extra_package_name", str2);
        return st(this.ix, st2, i2);
    }

    private PendingIntent st(String str, int i, int i2, boolean z, String str2, String str3, String str4, String str5) {
        Pair<Intent, Boolean> st2 = st(this.ix, i2, z);
        Intent intent = (Intent) st2.first;
        intent.setAction(str);
        intent.putExtra("extra_click_download_ids", i2);
        intent.putExtra("extra_click_download_type", i);
        intent.putExtra("extra_from_notification", true);
        intent.putExtra("extra_package_name", str2);
        intent.putExtra("extra_tag", str3);
        intent.putExtra("extra_value", str4);
        intent.putExtra("extra_log_extra", str5);
        return st(this.ix, st2, i2);
    }

    private PendingIntent st(Context context, Pair<Intent, Boolean> pair, int i) {
        if (((Boolean) pair.second).booleanValue()) {
            return PendingIntent.getActivity(context, i, (Intent) pair.first, 201326592);
        }
        return PendingIntent.getService(context, i, (Intent) pair.first, 201326592);
    }

    private boolean st(Object obj) {
        return (obj instanceof Integer) && ((Integer) obj).intValue() > 0;
    }

    private int st(int i, boolean z) {
        if (z) {
            return st.x();
        }
        if (i == 1 || i == 4) {
            return st.i();
        }
        if (i == 2) {
            return st.p();
        }
        if (i == 3) {
            return st.x();
        }
        return 0;
    }

    public Uri st(String str, String str2) {
        if (!TextUtils.isEmpty(str)) {
            return FileProvider.getUriForFile(this.ix, str, new File(str2));
        }
        return Uri.fromFile(new File(str2));
    }

    @Override // java.util.function.Function
    /* renamed from: st, reason: merged with bridge method [inline-methods] */
    public Object apply(SparseArray<Object> sparseArray) {
        Map<String, Object> hashMap;
        if (sparseArray == null) {
            return null;
        }
        ValueSet ix = com.byazt.n.l.st(sparseArray).ix();
        int intValue = ix.intValue(-99999987);
        Class cls = (Class) ix.objectValue(-99999985, Class.class);
        if (intValue == -99999986) {
            return com.byazt.n.l.st().st(10000, 3).ix().sparseArray();
        }
        if (ix.objectValue(0, Map.class) != null) {
            hashMap = (Map) ix.objectValue(0, Map.class);
        } else {
            hashMap = new HashMap<>();
        }
        return st(cls, intValue, hashMap);
    }
}
