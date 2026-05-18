package com.igexin.push.f;

import android.content.ContentValues;
import android.text.TextUtils;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.igexin.push.config.SDKUrlConfig;
import com.igexin.push.core.ServiceManager;
import com.igexin.push.core.d;
import com.igexin.push.core.e.f.AnonymousClass31;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class g implements com.igexin.push.f.b.c {

    /* renamed from: a, reason: collision with root package name */
    private static volatile g f6281a = null;
    private static String b = "Type10Task";
    private SimpleDateFormat c = new SimpleDateFormat("yyyy-MM-dd", Locale.CHINA);

    public static g a() {
        if (f6281a == null) {
            synchronized (g.class) {
                try {
                    if (f6281a == null) {
                        f6281a = new g();
                    }
                } finally {
                }
            }
        }
        return f6281a;
    }

    private static String b(String str) {
        return new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault()).format(new Date()) + HiAnalyticsConstant.REPORT_VAL_SEPARATOR + com.igexin.push.core.e.A + HiAnalyticsConstant.REPORT_VAL_SEPARATOR + com.igexin.push.core.e.f6143a + HiAnalyticsConstant.REPORT_VAL_SEPARATOR + 3 + HiAnalyticsConstant.REPORT_VAL_SEPARATOR + str + HiAnalyticsConstant.REPORT_VAL_SEPARATOR + com.igexin.push.core.e.C + HiAnalyticsConstant.REPORT_VAL_SEPARATOR + ServiceManager.getInstance().initType.first;
    }

    private void f() {
        if (com.igexin.push.core.e.ax == 0) {
            return;
        }
        try {
            String format = this.c.format(new Date(com.igexin.push.core.e.ax));
            String format2 = this.c.format(new Date());
            Date parse = this.c.parse(format);
            Date parse2 = this.c.parse(format2);
            com.igexin.c.a.c.a.b(b, " lastDateString = " + format + " ; nowDateString = " + format2);
            if (parse2.after(parse)) {
                c();
            }
        } catch (ParseException e) {
            com.igexin.c.a.c.a.a(e);
        }
    }

    public final void c() {
        final long currentTimeMillis = System.currentTimeMillis();
        final String format = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault()).format(new Date(currentTimeMillis));
        if (!com.igexin.push.config.d.q) {
            com.igexin.c.a.c.a.b(b, "upload type10 enable false");
            return;
        }
        int i = TextUtils.isEmpty(com.igexin.push.core.e.A) ? com.igexin.push.config.d.Y * 1000 : 0;
        com.igexin.c.a.c.a.b(b, "upload type10 delay time = ".concat(String.valueOf(i)));
        com.igexin.push.core.d unused = d.a.f6125a;
        com.igexin.push.core.d.a(new com.igexin.push.f.b.f(i) { // from class: com.igexin.push.f.g.1
            @Override // com.igexin.c.a.d.a.e
            public final int c() {
                return 0;
            }

            @Override // com.igexin.push.f.b.f
            public final void h() {
                try {
                    if (currentTimeMillis - com.igexin.push.core.e.ax <= 60000) {
                        com.igexin.c.a.c.a.b(g.b, "upload type10 in 1m");
                        return;
                    }
                    com.igexin.push.core.e.ax = currentTimeMillis;
                    com.igexin.c.a.b.e.a().a((com.igexin.c.a.d.f) com.igexin.push.core.e.f.a().new AnonymousClass31(), false, true);
                    com.igexin.push.core.c.a.a();
                    String a2 = g.a(format);
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("type", (Integer) 10);
                    contentValues.put("data", a2);
                    contentValues.put(CrashHianalyticsData.TIME, Long.valueOf(System.currentTimeMillis()));
                    d.a.f6125a.i.a(com.igexin.push.core.b.ae, contentValues);
                    StringBuilder sb = new StringBuilder();
                    com.igexin.push.core.c.a.a();
                    List<com.igexin.push.core.b.c> c = com.igexin.push.core.c.a.c();
                    final ArrayList arrayList = new ArrayList();
                    for (com.igexin.push.core.b.c cVar : c) {
                        arrayList.add(String.valueOf(cVar.f6094a));
                        sb.append(cVar.b);
                        sb.append("\n");
                    }
                    if (sb.length() > 0) {
                        sb.deleteCharAt(sb.length() - 1);
                    }
                    com.igexin.c.a.c.a.b(g.b, "upload type10 data = ".concat(String.valueOf(sb)));
                    com.igexin.c.a.b.e.a().a((com.igexin.c.a.d.f) new com.igexin.push.f.a.a(new com.igexin.push.core.h.e(SDKUrlConfig.getBiUploadServiceUrl(), sb.toString().getBytes()) { // from class: com.igexin.push.f.g.1.1
                        @Override // com.igexin.push.core.h.e, com.igexin.push.f.a.d
                        public final void a(byte[] bArr) throws Exception {
                            super.a(bArr);
                            com.igexin.push.core.c.a.a();
                            ArrayList arrayList2 = arrayList;
                            d.a.f6125a.i.a(com.igexin.push.core.b.ae, new String[]{"id"}, (String[]) arrayList2.toArray(new String[arrayList2.size()]));
                        }
                    }), false, true);
                } catch (Throwable th) {
                    com.igexin.c.a.c.a.a(th);
                }
            }
        });
    }

    @Override // com.igexin.push.f.b.c
    public final boolean d() {
        return com.igexin.push.config.d.q;
    }

    public static /* synthetic */ String a(String str) {
        return new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault()).format(new Date()) + HiAnalyticsConstant.REPORT_VAL_SEPARATOR + com.igexin.push.core.e.A + HiAnalyticsConstant.REPORT_VAL_SEPARATOR + com.igexin.push.core.e.f6143a + HiAnalyticsConstant.REPORT_VAL_SEPARATOR + 3 + HiAnalyticsConstant.REPORT_VAL_SEPARATOR + str + HiAnalyticsConstant.REPORT_VAL_SEPARATOR + com.igexin.push.core.e.C + HiAnalyticsConstant.REPORT_VAL_SEPARATOR + ServiceManager.getInstance().initType.first;
    }

    @Override // com.igexin.push.f.b.c
    public final void b() {
        if (com.igexin.push.core.e.ax != 0) {
            try {
                String format = this.c.format(new Date(com.igexin.push.core.e.ax));
                String format2 = this.c.format(new Date());
                Date parse = this.c.parse(format);
                Date parse2 = this.c.parse(format2);
                com.igexin.c.a.c.a.b(b, " lastDateString = " + format + " ; nowDateString = " + format2);
                if (parse2.after(parse)) {
                    c();
                }
            } catch (ParseException e) {
                com.igexin.c.a.c.a.a(e);
            }
        }
    }

    @Override // com.igexin.push.f.b.c
    public final void a(long j) {
    }
}
