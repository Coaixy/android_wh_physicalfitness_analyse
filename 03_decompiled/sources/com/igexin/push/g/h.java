package com.igexin.push.g;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Build;
import android.text.TextUtils;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.huawei.openalliance.ad.constant.ba;
import com.igexin.push.config.SDKUrlConfig;
import com.tencent.connect.common.Constants;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    private static final int f6292a = 10000;
    private static final String b = "ErrorReport";

    /* renamed from: com.igexin.push.g.h$1, reason: invalid class name */
    public static class AnonymousClass1 implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f6293a;
        final /* synthetic */ a b;

        public AnonymousClass1(Context context, a aVar) {
            this.f6293a = context;
            this.b = aVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            boolean z = false;
            try {
                if (h.a()) {
                    com.igexin.push.core.d.d.a().a("s", Long.valueOf(System.currentTimeMillis()));
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("action", "upload_BI");
                    jSONObject.put("BIType", Constants.VIA_REPORT_TYPE_CHAT_AUDIO);
                    jSONObject.put(ba.D, "0");
                    jSONObject.put("BIData", new String(com.igexin.c.a.b.g.c(h.a(this.f6293a).getBytes()), "UTF-8"));
                    byte[] a2 = s.a(SDKUrlConfig.getBiUploadServiceUrl(), com.igexin.c.b.a.b(jSONObject.toString().getBytes()));
                    if (a2 != null) {
                        new String(a2);
                    }
                    z = true;
                }
            } catch (Throwable th) {
                com.igexin.c.a.c.a.a(th);
                com.igexin.c.a.c.a.a("ErrorReport|report 25 ex = " + th.toString(), new Object[0]);
            }
            a aVar = this.b;
            if (aVar != null) {
                aVar.a(z);
            }
        }
    }

    public interface a {
        void a(boolean z);
    }

    public static String a(Context context) {
        String packageName = context.getPackageName();
        String str = null;
        try {
            ApplicationInfo b2 = o.b(context);
            if (b2 != null && b2.metaData != null) {
                str = d.a(b2);
                if (TextUtils.isEmpty(str)) {
                    str = b2.metaData.getString(com.igexin.push.core.b.b);
                }
                if (TextUtils.isEmpty(str)) {
                    str = b2.metaData.getString("GETUI_APPID");
                }
            }
        } catch (Exception e) {
            com.igexin.c.a.c.a.a(e);
        }
        String str2 = Build.VERSION.SDK;
        String str3 = Build.VERSION.RELEASE;
        StringBuilder sb = new StringBuilder();
        sb.append(new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault()).format(new Date()));
        sb.append(HiAnalyticsConstant.REPORT_VAL_SEPARATOR);
        sb.append(str);
        sb.append(HiAnalyticsConstant.REPORT_VAL_SEPARATOR);
        sb.append("3.3.12.0");
        sb.append(HiAnalyticsConstant.REPORT_VAL_SEPARATOR);
        sb.append(true);
        sb.append(HiAnalyticsConstant.REPORT_VAL_SEPARATOR);
        sb.append(o.g() == null ? "" : o.g());
        sb.append(HiAnalyticsConstant.REPORT_VAL_SEPARATOR);
        sb.append(o.e());
        sb.append(HiAnalyticsConstant.REPORT_VAL_SEPARATOR);
        sb.append(str2);
        sb.append(HiAnalyticsConstant.REPORT_VAL_SEPARATOR);
        sb.append(str3);
        sb.append(HiAnalyticsConstant.REPORT_VAL_SEPARATOR);
        sb.append(o.a(context));
        sb.append(HiAnalyticsConstant.REPORT_VAL_SEPARATOR);
        sb.append(o.k());
        sb.append(HiAnalyticsConstant.REPORT_VAL_SEPARATOR);
        sb.append(packageName);
        if (g.d != null) {
            sb.append(HiAnalyticsConstant.REPORT_VAL_SEPARATOR);
            sb.append(g.d);
        }
        com.igexin.c.a.c.a.a("ErrorReport|" + sb.toString(), new Object[0]);
        return sb.toString();
    }

    private static void a(a aVar, Context context) {
        com.igexin.b.a.a().f5931a.execute(new AnonymousClass1(context, aVar));
    }

    public static boolean a() {
        try {
            return System.currentTimeMillis() - com.igexin.push.core.d.d.a().a("s", new long[0]) > 86400000;
        } catch (Exception e) {
            com.igexin.c.a.c.a.a(e);
            return false;
        }
    }
}
