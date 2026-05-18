package com.getui.gtc.a;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import com.acse.ottn.n4;
import com.acse.ottn.p3;
import com.getui.gs.sdk.GsManager;
import com.getui.gtc.BuildConfig;
import com.getui.gtc.base.GtcProvider;
import com.getui.gtc.base.util.CommonUtil;
import com.igexin.sdk.PushManager;
import java.lang.reflect.Method;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public final class e implements b {

    /* renamed from: a, reason: collision with root package name */
    private String f4646a;
    private boolean b = true;
    private long c = com.heytap.mcssdk.constant.a.g;

    private static String a() {
        StringBuilder sb = new StringBuilder();
        sb.append(BuildConfig.VERSION_NAME);
        sb.append(",");
        try {
            Method declaredMethod = PushManager.class.getDeclaredMethod("getInstance", null);
            declaredMethod.setAccessible(true);
            Object invoke = declaredMethod.invoke(null, null);
            Method declaredMethod2 = PushManager.class.getDeclaredMethod("getVersion", Context.class);
            declaredMethod2.setAccessible(true);
            sb.append("GT-".concat(String.valueOf((String) declaredMethod2.invoke(invoke, GtcProvider.context()))));
            sb.append(",");
        } catch (Throwable unused) {
        }
        try {
            Class<?> cls = Class.forName("com.getui.gis.sdk.GInsightManager");
            Method declaredMethod3 = cls.getDeclaredMethod("getInstance", null);
            declaredMethod3.setAccessible(true);
            Object invoke2 = declaredMethod3.invoke(null, null);
            Method declaredMethod4 = cls.getDeclaredMethod("version", null);
            declaredMethod4.setAccessible(true);
            sb.append((String) declaredMethod4.invoke(invoke2, null));
            sb.append(",");
        } catch (Throwable unused2) {
        }
        try {
            Method declaredMethod5 = GsManager.class.getDeclaredMethod("getInstance", null);
            declaredMethod5.setAccessible(true);
            Object invoke3 = declaredMethod5.invoke(null, null);
            Method declaredMethod6 = GsManager.class.getDeclaredMethod("getVersion", null);
            declaredMethod6.setAccessible(true);
            sb.append((String) declaredMethod6.invoke(invoke3, null));
            sb.append(",");
        } catch (Throwable unused3) {
        }
        try {
            Class<?> cls2 = Class.forName("com.g.gysdk.GYManager");
            Method declaredMethod7 = cls2.getDeclaredMethod("getInstance", null);
            declaredMethod7.setAccessible(true);
            Object invoke4 = declaredMethod7.invoke(null, null);
            Method declaredMethod8 = cls2.getDeclaredMethod("getVersion", null);
            declaredMethod8.setAccessible(true);
            sb.append((String) declaredMethod8.invoke(invoke4, null));
            sb.append(",");
        } catch (Throwable unused4) {
        }
        try {
            Class<?> cls3 = Class.forName("com.getui.ctid.CTIDManager");
            Method declaredMethod9 = cls3.getDeclaredMethod("getInstance", null);
            declaredMethod9.setAccessible(true);
            Object invoke5 = declaredMethod9.invoke(null, null);
            Method declaredMethod10 = cls3.getDeclaredMethod("getVersion", null);
            declaredMethod10.setAccessible(true);
            sb.append((String) declaredMethod10.invoke(invoke5, null));
            sb.append(",");
        } catch (Throwable unused5) {
        }
        try {
            Method declaredMethod11 = Class.forName("com.getui.iop.IopManager").getDeclaredMethod("getVersion", null);
            declaredMethod11.setAccessible(true);
            sb.append((String) declaredMethod11.invoke(null, null));
            sb.append(",");
        } catch (Throwable unused6) {
        }
        try {
            Class<?> cls4 = Class.forName("com.sdk.plus.WusManager");
            Method declaredMethod12 = cls4.getDeclaredMethod("getInstance", null);
            declaredMethod12.setAccessible(true);
            Object invoke6 = declaredMethod12.invoke(null, null);
            Method declaredMethod13 = cls4.getDeclaredMethod("getVersion", null);
            declaredMethod13.setAccessible(true);
            sb.append((String) declaredMethod13.invoke(invoke6, null));
            sb.append(",");
        } catch (Throwable unused7) {
        }
        try {
            Class<?> cls5 = Class.forName("com.getui.oneid.OneIDManager");
            Method declaredMethod14 = cls5.getDeclaredMethod("getInstance", null);
            declaredMethod14.setAccessible(true);
            Object invoke7 = declaredMethod14.invoke(null, null);
            Method declaredMethod15 = cls5.getDeclaredMethod("getVersion", null);
            declaredMethod15.setAccessible(true);
            sb.append((String) declaredMethod15.invoke(invoke7, null));
            sb.append(",");
        } catch (Throwable unused8) {
        }
        String sb2 = sb.toString();
        return sb2.endsWith(",") ? sb2.substring(0, sb2.length() - 1) : sb2;
    }

    private static String b() {
        try {
            StringBuilder sb = new StringBuilder();
            Bundle bundle = CommonUtil.getAppInfoForSelf(GtcProvider.context()).metaData;
            if (bundle == null) {
                return "";
            }
            a(bundle, sb, "GETUI_APPID");
            a(bundle, sb, "GETUI_APP_ID");
            a(bundle, sb, com.igexin.push.core.b.b);
            a(bundle, sb, "GI_APPID");
            a(bundle, sb, "GI_APP_ID");
            a(bundle, sb, "GS_APPID");
            a(bundle, sb, "GS_APP_ID");
            a(bundle, sb, "GY_APPID");
            a(bundle, sb, "GY_APP_ID");
            a(bundle, sb, "com.sdk.plus.appid");
            String sb2 = sb.toString();
            return sb2.endsWith(",") ? sb2.substring(0, sb2.length() - 1) : sb2;
        } catch (Throwable th) {
            com.getui.gtc.i.c.a.c(th);
            return "";
        }
    }

    private static String c() {
        try {
            if (!d()) {
                return "0,-1";
            }
            return "1," + e();
        } catch (Throwable th) {
            com.getui.gtc.i.c.a.c(th);
            return "0,-1";
        }
    }

    private static boolean d() {
        String str;
        try {
            Class<?> cls = Class.forName("com.huawei.system.BuildEx");
            return n4.f2076a.equals(cls.getMethod("getOsBrand", null).invoke(cls, null));
        } catch (ClassNotFoundException unused) {
            str = "occured ClassNotFoundException";
            com.getui.gtc.i.c.a.c(str);
            return false;
        } catch (NoSuchMethodException unused2) {
            str = "occured NoSuchMethodException";
            com.getui.gtc.i.c.a.c(str);
            return false;
        } catch (Exception unused3) {
            str = "occur other problem";
            com.getui.gtc.i.c.a.c(str);
            return false;
        }
    }

    private static String e() {
        try {
            Method method = null;
            for (Method method2 : Class.forName("android.os.SystemProperties").getMethods()) {
                if (method2.getName().equals(p3.f)) {
                    method = method2;
                }
            }
            return method != null ? (String) method.invoke(null, "hw_sc.build.platform.version", "error") : "error";
        } catch (Throwable th) {
            com.getui.gtc.i.c.a.c(th);
            return "error";
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0119 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x011a A[Catch: Exception -> 0x0132, TryCatch #4 {Exception -> 0x0132, blocks: (B:35:0x0105, B:38:0x011a, B:40:0x012f), top: B:34:0x0105 }] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void run() {
        /*
            Method dump skipped, instructions count: 332
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.getui.gtc.a.e.run():void");
    }

    private static void a(Bundle bundle, StringBuilder sb, String str) {
        String string = bundle.getString(str);
        if (TextUtils.isEmpty(string)) {
            return;
        }
        sb.append(str);
        sb.append(":");
        sb.append(string);
        sb.append(",");
    }
}
