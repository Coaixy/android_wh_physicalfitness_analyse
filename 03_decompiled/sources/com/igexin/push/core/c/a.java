package com.igexin.push.core.c;

import android.app.AppOpsManager;
import android.content.ContentValues;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Build;
import android.text.TextUtils;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.igexin.assist.util.AssistUtils;
import com.igexin.push.config.SDKUrlConfig;
import com.igexin.push.config.d;
import com.igexin.push.core.b;
import com.igexin.push.core.b.v;
import com.igexin.push.core.d;
import com.igexin.push.core.e;
import com.igexin.push.core.e.f;
import com.igexin.push.core.e.f.AnonymousClass39;
import com.igexin.push.g.c;
import com.igexin.push.g.l;
import com.igexin.push.g.o;
import com.zjwh.android_wh_physicalfitness.utils.CacheDataUtils;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public final class a implements com.igexin.push.core.e.a {

    /* renamed from: a, reason: collision with root package name */
    private static final String f6119a = "BIDataManager";
    private static a b;

    /* renamed from: com.igexin.push.core.c.a$2, reason: invalid class name */
    public class AnonymousClass2 implements Comparator<v> {
        public AnonymousClass2() {
        }

        private static int a(v vVar, v vVar2) {
            if (vVar.c.equals(vVar2.c)) {
                return 0;
            }
            return vVar.c.compareTo(vVar2.c);
        }

        @Override // java.util.Comparator
        public final /* synthetic */ int compare(v vVar, v vVar2) {
            v vVar3 = vVar;
            v vVar4 = vVar2;
            if (vVar3.c.equals(vVar4.c)) {
                return 0;
            }
            return vVar3.c.compareTo(vVar4.c);
        }
    }

    private static int a(ApplicationInfo applicationInfo, AppOpsManager appOpsManager, PackageManager packageManager) {
        try {
            if (applicationInfo.packageName.equals(e.g)) {
                return c.b(e.l) ? 1 : 0;
            }
            int i = Build.VERSION.SDK_INT;
            if (i < 31 || !d.aa) {
                return -1;
            }
            if (i >= 33 && applicationInfo.targetSdkVersion >= 33) {
                try {
                    return packageManager.checkPermission("android.permission.POST_NOTIFICATIONS", applicationInfo.packageName) == 0 ? 1 : 0;
                } catch (Throwable unused) {
                    String[] strArr = l.a(applicationInfo.packageName, 4096).requestedPermissions;
                    if (strArr == null || !new HashSet(Arrays.asList(strArr)).contains("android.permission.POST_NOTIFICATIONS")) {
                        return 0;
                    }
                }
            }
            Class<?> cls = Class.forName(AppOpsManager.class.getName());
            Integer num = (Integer) cls.getDeclaredField("OP_POST_NOTIFICATION").get(Integer.class);
            num.intValue();
            Class cls2 = Integer.TYPE;
            return ((Integer) cls.getMethod("checkOpNoThrow", cls2, cls2, String.class).invoke(appOpsManager, num, Integer.valueOf(applicationInfo.uid), applicationInfo.packageName)).intValue() == 0 ? 1 : 0;
        } catch (Throwable th) {
            com.igexin.c.a.c.a.a(th);
            return -1;
        }
    }

    public static void b() {
        String str;
        if (!c.e()) {
            str = " upload type144 network false";
        } else if (d.V) {
            long currentTimeMillis = System.currentTimeMillis();
            if ((currentTimeMillis - e.ay) - (d.W * 1000) >= 0) {
                try {
                    String[] b2 = com.igexin.assist.sdk.a.a().b();
                    StringBuilder sb = new StringBuilder();
                    sb.append(new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault()).format(new Date()));
                    sb.append(HiAnalyticsConstant.REPORT_VAL_SEPARATOR);
                    sb.append(e.A);
                    sb.append(HiAnalyticsConstant.REPORT_VAL_SEPARATOR);
                    sb.append(e.f6143a);
                    sb.append(HiAnalyticsConstant.REPORT_VAL_SEPARATOR);
                    sb.append(e.C);
                    sb.append(HiAnalyticsConstant.REPORT_VAL_SEPARATOR);
                    sb.append(d.T ? o.q() : "");
                    sb.append(HiAnalyticsConstant.REPORT_VAL_SEPARATOR);
                    sb.append(o.d());
                    sb.append(HiAnalyticsConstant.REPORT_VAL_SEPARATOR);
                    sb.append(AssistUtils.getDeviceBrand().toLowerCase());
                    sb.append(HiAnalyticsConstant.REPORT_VAL_SEPARATOR);
                    sb.append(b2[0]);
                    sb.append(HiAnalyticsConstant.REPORT_VAL_SEPARATOR);
                    sb.append(b2[1]);
                    sb.append(HiAnalyticsConstant.REPORT_VAL_SEPARATOR);
                    sb.append(o.n());
                    sb.append(HiAnalyticsConstant.REPORT_VAL_SEPARATOR);
                    sb.append(o.o());
                    f.a().e(currentTimeMillis);
                    com.igexin.c.a.c.a.b("UploadBITask", "upload type144 data = " + sb.toString());
                    com.igexin.c.a.b.e.a().a((com.igexin.c.a.d.f) new com.igexin.push.f.a.a(new com.igexin.push.core.h.e(SDKUrlConfig.getBiUploadServiceUrl(), sb.toString().getBytes(), 144)), false, true);
                    return;
                } catch (Throwable th) {
                    com.igexin.c.a.c.a.a(th);
                    return;
                }
            }
            str = "type144 in Interval = " + d.W;
        } else {
            str = " isUpload type144 Enable false";
        }
        com.igexin.c.a.c.a.b(f6119a, str);
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0055, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0052, code lost:
    
        if (r1 == null) goto L16;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.List<com.igexin.push.core.b.c> c() {
        /*
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1 = 0
            com.igexin.push.core.d r2 = com.igexin.push.core.d.a.a()     // Catch: java.lang.Throwable -> L47
            com.igexin.push.b.b r3 = r2.i     // Catch: java.lang.Throwable -> L47
            java.lang.String r4 = "bidata"
            java.lang.String r2 = "type"
            java.lang.String[] r5 = new java.lang.String[]{r2}     // Catch: java.lang.Throwable -> L47
            java.lang.String r2 = "10"
            java.lang.String[] r6 = new java.lang.String[]{r2}     // Catch: java.lang.Throwable -> L47
            java.lang.String r8 = ""
            r7 = 0
            android.database.Cursor r1 = r3.a(r4, r5, r6, r7, r8)     // Catch: java.lang.Throwable -> L47
            if (r1 == 0) goto L49
        L23:
            boolean r2 = r1.moveToNext()     // Catch: java.lang.Throwable -> L47
            if (r2 == 0) goto L49
            r2 = 0
            int r4 = r1.getInt(r2)     // Catch: java.lang.Throwable -> L47
            r2 = 1
            java.lang.String r5 = r1.getString(r2)     // Catch: java.lang.Throwable -> L47
            r2 = 2
            int r6 = r1.getInt(r2)     // Catch: java.lang.Throwable -> L47
            r2 = 3
            long r7 = r1.getLong(r2)     // Catch: java.lang.Throwable -> L47
            com.igexin.push.core.b.c r2 = new com.igexin.push.core.b.c     // Catch: java.lang.Throwable -> L47
            r3 = r2
            r3.<init>(r4, r5, r6, r7)     // Catch: java.lang.Throwable -> L47
            r0.add(r2)     // Catch: java.lang.Throwable -> L47
            goto L23
        L47:
            r2 = move-exception
            goto L4f
        L49:
            if (r1 == 0) goto L55
        L4b:
            r1.close()
            goto L55
        L4f:
            com.igexin.c.a.c.a.a(r2)     // Catch: java.lang.Throwable -> L56
            if (r1 == 0) goto L55
            goto L4b
        L55:
            return r0
        L56:
            r0 = move-exception
            if (r1 == 0) goto L5c
            r1.close()
        L5c:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.igexin.push.core.c.a.c():java.util.List");
    }

    private static void d() {
        Cursor cursor = null;
        try {
            Cursor a2 = d.a.f6125a.i.a(b.ae, null, null, new String[]{"COUNT(*)"}, null);
            if (a2 == null) {
                if (a2 != null) {
                    a2.close();
                    return;
                }
                return;
            }
            a2.moveToNext();
            long j = a2.getLong(0);
            a2.close();
            long j2 = j - 200;
            if (j2 > 0) {
                d.a.f6125a.i.a(b.ae, "id IN(SELECT id FROM bidata ORDER BY time ASC LIMIT " + j2 + ")");
                com.igexin.c.a.c.a.b(f6119a, "delete bidata " + j2 + " old expired data");
            }
            a2.close();
        } catch (Throwable th) {
            try {
                com.igexin.c.a.c.a.a(th);
            } finally {
                if (0 != 0) {
                    cursor.close();
                }
            }
        }
    }

    private static long a(String str) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("type", (Integer) 10);
        contentValues.put("data", str);
        contentValues.put(CrashHianalyticsData.TIME, Long.valueOf(System.currentTimeMillis()));
        return d.a.f6125a.i.a(b.ae, contentValues);
    }

    @Override // com.igexin.push.core.e.a
    public final void b(SQLiteDatabase sQLiteDatabase) {
    }

    @Override // com.igexin.push.core.e.a
    public final void c(SQLiteDatabase sQLiteDatabase) {
        Cursor cursor = null;
        try {
            Cursor a2 = d.a.f6125a.i.a(b.ae, null, null, new String[]{"COUNT(*)"}, null);
            if (a2 == null) {
                if (a2 != null) {
                    a2.close();
                    return;
                }
                return;
            }
            a2.moveToNext();
            long j = a2.getLong(0);
            a2.close();
            long j2 = j - 200;
            if (j2 > 0) {
                d.a.f6125a.i.a(b.ae, "id IN(SELECT id FROM bidata ORDER BY time ASC LIMIT " + j2 + ")");
                com.igexin.c.a.c.a.b(f6119a, "delete bidata " + j2 + " old expired data");
            }
            a2.close();
        } catch (Throwable th) {
            try {
                com.igexin.c.a.c.a.a(th);
            } finally {
                if (0 != 0) {
                    cursor.close();
                }
            }
        }
    }

    public static a a() {
        if (b == null) {
            b = new a();
        }
        return b;
    }

    private static void b(ArrayList<String> arrayList) {
        d.a.f6125a.i.a(b.ae, new String[]{"rowid"}, (String[]) arrayList.toArray(new String[arrayList.size()]));
    }

    @Override // com.igexin.push.core.e.a
    public final void a(SQLiteDatabase sQLiteDatabase) {
    }

    public static /* synthetic */ void a(a aVar, List list) {
        AnonymousClass2 anonymousClass2 = aVar.new AnonymousClass2();
        AppOpsManager appOpsManager = (AppOpsManager) e.l.getSystemService("appops");
        PackageManager packageManager = e.l.getPackageManager();
        List<PackageInfo> a2 = o.a();
        for (int i = 0; i < a2.size(); i++) {
            try {
                PackageInfo packageInfo = a2.get(i);
                ApplicationInfo applicationInfo = packageInfo.applicationInfo;
                if ((applicationInfo.flags & 1) <= 0) {
                    v vVar = new v();
                    vVar.f6115a = applicationInfo.loadLabel(packageManager).toString();
                    vVar.c = applicationInfo.packageName;
                    vVar.b = String.valueOf(packageInfo.versionCode);
                    vVar.d = packageInfo.versionName;
                    vVar.e = a(applicationInfo, appOpsManager, packageManager);
                    list.add(vVar);
                }
            } catch (Exception e) {
                com.igexin.c.a.c.a.a(e);
            }
        }
        Collections.sort(list, anonymousClass2);
    }

    public static void a(String str, String str2) {
        try {
            if (TextUtils.isEmpty(str) || b.m.equals(str) || !com.igexin.push.config.d.R.booleanValue()) {
                return;
            }
            if ((System.currentTimeMillis() - e.aw) - (com.igexin.push.config.d.S * 1000) < 0) {
                com.igexin.c.a.c.a.b(f6119a, "type253 in Interval = " + com.igexin.push.config.d.S);
                return;
            }
            Boolean bool = com.igexin.push.config.d.R;
            long j = com.igexin.push.config.d.S;
            com.igexin.c.a.c.a.a(f6119a, "start up id type253Enable = " + com.igexin.push.config.d.R + " ，type253Interval = " + com.igexin.push.config.d.S);
            String m = o.m();
            String h = o.h();
            String format = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault()).format(Long.valueOf(System.currentTimeMillis()));
            StringBuilder sb = new StringBuilder();
            sb.append(format);
            sb.append(HiAnalyticsConstant.REPORT_VAL_SEPARATOR);
            sb.append(e.C);
            sb.append(HiAnalyticsConstant.REPORT_VAL_SEPARATOR);
            sb.append(e.f6143a);
            sb.append(HiAnalyticsConstant.REPORT_VAL_SEPARATOR);
            sb.append(str);
            sb.append(HiAnalyticsConstant.REPORT_VAL_SEPARATOR);
            if (h == null || b.m.equals(h)) {
                h = "";
            }
            sb.append(h);
            sb.append(HiAnalyticsConstant.REPORT_VAL_SEPARATOR);
            if (m == null || b.m.equals(m)) {
                m = "";
            }
            sb.append(m);
            sb.append(HiAnalyticsConstant.REPORT_VAL_SEPARATOR);
            sb.append(str2);
            sb.append("||ANDROID");
            String sb2 = sb.toString();
            SDKUrlConfig.getBiUploadServiceUrl();
            com.igexin.c.a.c.a.a("BIDataManager| upload253 = ".concat(String.valueOf(sb2)), new Object[0]);
            byte[] bytes = sb2.getBytes();
            f.a().d(System.currentTimeMillis());
            com.igexin.c.a.b.e.a().a((com.igexin.c.a.d.f) new com.igexin.push.f.a.a(new com.igexin.push.core.h.e(SDKUrlConfig.getBiUploadServiceUrl(), bytes, 253)), false, true);
        } catch (Throwable th) {
            com.igexin.c.a.c.a.a(th);
        }
    }

    private static void a(ArrayList<String> arrayList) {
        d.a.f6125a.i.a(b.ae, new String[]{"id"}, (String[]) arrayList.toArray(new String[arrayList.size()]));
    }

    private void a(List<v> list) {
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        AppOpsManager appOpsManager = (AppOpsManager) e.l.getSystemService("appops");
        PackageManager packageManager = e.l.getPackageManager();
        List<PackageInfo> a2 = o.a();
        for (int i = 0; i < a2.size(); i++) {
            try {
                PackageInfo packageInfo = a2.get(i);
                ApplicationInfo applicationInfo = packageInfo.applicationInfo;
                if ((applicationInfo.flags & 1) <= 0) {
                    v vVar = new v();
                    vVar.f6115a = applicationInfo.loadLabel(packageManager).toString();
                    vVar.c = applicationInfo.packageName;
                    vVar.b = String.valueOf(packageInfo.versionCode);
                    vVar.d = packageInfo.versionName;
                    vVar.e = a(applicationInfo, appOpsManager, packageManager);
                    list.add(vVar);
                }
            } catch (Exception e) {
                com.igexin.c.a.c.a.a(e);
            }
        }
        Collections.sort(list, anonymousClass2);
    }

    public final void a(boolean z) {
        long currentTimeMillis = System.currentTimeMillis() - e.R;
        if (!z || currentTimeMillis - 86400000 >= 0) {
            StringBuilder sb = new StringBuilder(f6119a);
            sb.append(z ? ", over 24h, start upload AL" : "data change start upload AL");
            com.igexin.c.a.c.a.a(sb.toString(), new Object[0]);
            com.igexin.c.a.b.e.a().a((com.igexin.c.a.d.f) new com.igexin.push.f.d() { // from class: com.igexin.push.core.c.a.1
                @Override // com.igexin.push.f.d
                public final void b() {
                    try {
                        f a2 = f.a();
                        long currentTimeMillis2 = System.currentTimeMillis();
                        if (currentTimeMillis2 != e.R) {
                            e.R = currentTimeMillis2;
                            com.igexin.c.a.b.e.a().a((com.igexin.c.a.d.f) a2.new AnonymousClass39(), false, true);
                        }
                        ArrayList arrayList = new ArrayList();
                        a.a(a.this, arrayList);
                        if (arrayList.isEmpty()) {
                            return;
                        }
                        JSONObject jSONObject = new JSONObject();
                        try {
                            jSONObject.put("action", "reportapplist");
                            jSONObject.put("session_last", e.z);
                            JSONArray jSONArray = new JSONArray();
                            int size = arrayList.size();
                            for (int i = 0; i < size; i++) {
                                JSONObject jSONObject2 = new JSONObject();
                                jSONObject2.put("appid", ((v) arrayList.get(i)).c);
                                jSONObject2.put("name", ((v) arrayList.get(i)).f6115a);
                                jSONObject2.put("version", ((v) arrayList.get(i)).b);
                                jSONObject2.put(CacheDataUtils.DEVICE_KEY_VERSION_NAME, ((v) arrayList.get(i)).d);
                                jSONObject2.put("notificationEnabled", ((v) arrayList.get(i)).e);
                                jSONArray.put(jSONObject2);
                            }
                            jSONObject.put("applist", jSONArray);
                        } catch (Exception e) {
                            com.igexin.c.a.c.a.a(e);
                        }
                        com.igexin.c.a.b.e.a().a((com.igexin.c.a.d.f) new com.igexin.push.f.a.a(new com.igexin.push.core.h.a(SDKUrlConfig.getBiUploadServiceUrl(), jSONObject.toString().getBytes())), false, true);
                        com.igexin.c.a.c.a.a("reportAL", new Object[0]);
                        if (com.igexin.push.config.d.ac) {
                            com.igexin.c.a.c.a.a("reportAL = " + jSONObject.toString(), new Object[0]);
                        }
                    } catch (Throwable th) {
                        com.igexin.c.a.c.a.a(th);
                    }
                }
            }, false, true);
        }
    }
}
