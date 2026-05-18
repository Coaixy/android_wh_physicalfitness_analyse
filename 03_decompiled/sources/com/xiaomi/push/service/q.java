package com.xiaomi.push.service;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.huawei.hms.ads.jsb.constant.Constant;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class q {

    /* renamed from: a, reason: collision with root package name */
    private static p f12403a;

    /* renamed from: a, reason: collision with other field name */
    private static a f1040a;

    public interface a {
        void a();
    }

    private static int a(Context context) {
        return context.getSharedPreferences("mipush_account", 0).getInt("enc_req_fail_count", 0);
    }

    /* renamed from: a, reason: collision with other method in class */
    public static synchronized p m825a(Context context) {
        synchronized (q.class) {
            p pVar = f12403a;
            if (pVar != null) {
                return pVar;
            }
            SharedPreferences sharedPreferences = context.getSharedPreferences("mipush_account", 0);
            String string = sharedPreferences.getString(Constant.MAP_KEY_UUID, null);
            String string2 = sharedPreferences.getString("token", null);
            String string3 = sharedPreferences.getString("security", null);
            String string4 = sharedPreferences.getString("app_id", null);
            String string5 = sharedPreferences.getString("app_token", null);
            String string6 = sharedPreferences.getString("package_name", null);
            int i = sharedPreferences.getInt("env_type", 1);
            if (TextUtils.isEmpty(string) || TextUtils.isEmpty(string2) || TextUtils.isEmpty(string3)) {
                return null;
            }
            p pVar2 = new p(string, string2, string3, string4, string5, string6, i);
            f12403a = pVar2;
            return pVar2;
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(27:3|4|(2:8|(24:10|11|(1:13)(1:119)|14|(1:16)(1:118)|17|(1:19)(1:117)|20|21|22|23|(1:25)(1:113)|26|(6:28|(1:30)|31|(1:35)|36|(1:38))|39|(1:41)|42|(6:45|46|47|49|50|43)|54|55|(3:60|61|(2:63|64)(9:(1:67)|68|69|(2:73|(4:75|76|77|(7:79|(1:81)|82|83|84|85|86)(6:88|89|(1:93)|94|95|96)))|107|(2:91|93)|94|95|96))|112|61|(0)(0)))|120|11|(0)(0)|14|(0)(0)|17|(0)(0)|20|21|22|23|(0)(0)|26|(0)|39|(0)|42|(1:43)|54|55|(4:57|60|61|(0)(0))|112|61|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:115:0x0088, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:116:0x0089, code lost:
    
        com.xiaomi.channel.commonutils.logger.b.a(r0);
        r0 = null;
     */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0091 A[Catch: all -> 0x0044, TryCatch #1 {all -> 0x0044, blocks: (B:4:0x0005, B:6:0x001a, B:8:0x0022, B:10:0x0039, B:11:0x0048, B:14:0x005b, B:17:0x0067, B:20:0x0073, B:22:0x007d, B:25:0x0091, B:26:0x009a, B:28:0x00c4, B:30:0x00d0, B:31:0x00e3, B:33:0x00ed, B:35:0x00f3, B:36:0x0107, B:38:0x010d, B:39:0x0112, B:41:0x0137, B:42:0x0140, B:43:0x0172, B:45:0x0178, B:47:0x017f, B:52:0x018e, B:55:0x01bc, B:57:0x01dc, B:60:0x01e3, B:61:0x01f3, B:69:0x0202, B:71:0x0219, B:73:0x021f, B:102:0x02cc, B:100:0x02d7, B:91:0x02ea, B:93:0x02f0, B:94:0x02f8, B:99:0x02db, B:111:0x0209, B:116:0x0089), top: B:3:0x0005, inners: #0, #2, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00c4 A[Catch: all -> 0x0044, TryCatch #1 {all -> 0x0044, blocks: (B:4:0x0005, B:6:0x001a, B:8:0x0022, B:10:0x0039, B:11:0x0048, B:14:0x005b, B:17:0x0067, B:20:0x0073, B:22:0x007d, B:25:0x0091, B:26:0x009a, B:28:0x00c4, B:30:0x00d0, B:31:0x00e3, B:33:0x00ed, B:35:0x00f3, B:36:0x0107, B:38:0x010d, B:39:0x0112, B:41:0x0137, B:42:0x0140, B:43:0x0172, B:45:0x0178, B:47:0x017f, B:52:0x018e, B:55:0x01bc, B:57:0x01dc, B:60:0x01e3, B:61:0x01f3, B:69:0x0202, B:71:0x0219, B:73:0x021f, B:102:0x02cc, B:100:0x02d7, B:91:0x02ea, B:93:0x02f0, B:94:0x02f8, B:99:0x02db, B:111:0x0209, B:116:0x0089), top: B:3:0x0005, inners: #0, #2, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0137 A[Catch: all -> 0x0044, TryCatch #1 {all -> 0x0044, blocks: (B:4:0x0005, B:6:0x001a, B:8:0x0022, B:10:0x0039, B:11:0x0048, B:14:0x005b, B:17:0x0067, B:20:0x0073, B:22:0x007d, B:25:0x0091, B:26:0x009a, B:28:0x00c4, B:30:0x00d0, B:31:0x00e3, B:33:0x00ed, B:35:0x00f3, B:36:0x0107, B:38:0x010d, B:39:0x0112, B:41:0x0137, B:42:0x0140, B:43:0x0172, B:45:0x0178, B:47:0x017f, B:52:0x018e, B:55:0x01bc, B:57:0x01dc, B:60:0x01e3, B:61:0x01f3, B:69:0x0202, B:71:0x0219, B:73:0x021f, B:102:0x02cc, B:100:0x02d7, B:91:0x02ea, B:93:0x02f0, B:94:0x02f8, B:99:0x02db, B:111:0x0209, B:116:0x0089), top: B:3:0x0005, inners: #0, #2, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0178 A[Catch: all -> 0x0044, TRY_LEAVE, TryCatch #1 {all -> 0x0044, blocks: (B:4:0x0005, B:6:0x001a, B:8:0x0022, B:10:0x0039, B:11:0x0048, B:14:0x005b, B:17:0x0067, B:20:0x0073, B:22:0x007d, B:25:0x0091, B:26:0x009a, B:28:0x00c4, B:30:0x00d0, B:31:0x00e3, B:33:0x00ed, B:35:0x00f3, B:36:0x0107, B:38:0x010d, B:39:0x0112, B:41:0x0137, B:42:0x0140, B:43:0x0172, B:45:0x0178, B:47:0x017f, B:52:0x018e, B:55:0x01bc, B:57:0x01dc, B:60:0x01e3, B:61:0x01f3, B:69:0x0202, B:71:0x0219, B:73:0x021f, B:102:0x02cc, B:100:0x02d7, B:91:0x02ea, B:93:0x02f0, B:94:0x02f8, B:99:0x02db, B:111:0x0209, B:116:0x0089), top: B:3:0x0005, inners: #0, #2, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01fd A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x01ff  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x02ea A[Catch: all -> 0x0044, TryCatch #1 {all -> 0x0044, blocks: (B:4:0x0005, B:6:0x001a, B:8:0x0022, B:10:0x0039, B:11:0x0048, B:14:0x005b, B:17:0x0067, B:20:0x0073, B:22:0x007d, B:25:0x0091, B:26:0x009a, B:28:0x00c4, B:30:0x00d0, B:31:0x00e3, B:33:0x00ed, B:35:0x00f3, B:36:0x0107, B:38:0x010d, B:39:0x0112, B:41:0x0137, B:42:0x0140, B:43:0x0172, B:45:0x0178, B:47:0x017f, B:52:0x018e, B:55:0x01bc, B:57:0x01dc, B:60:0x01e3, B:61:0x01f3, B:69:0x0202, B:71:0x0219, B:73:0x021f, B:102:0x02cc, B:100:0x02d7, B:91:0x02ea, B:93:0x02f0, B:94:0x02f8, B:99:0x02db, B:111:0x0209, B:116:0x0089), top: B:3:0x0005, inners: #0, #2, #7 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static synchronized com.xiaomi.push.service.p a(android.content.Context r17, java.lang.String r18, java.lang.String r19, java.lang.String r20) {
        /*
            Method dump skipped, instructions count: 769
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xiaomi.push.service.q.a(android.content.Context, java.lang.String, java.lang.String, java.lang.String):com.xiaomi.push.service.p");
    }

    /* renamed from: a, reason: collision with other method in class */
    public static String m826a(Context context) {
        p m825a = m825a(context);
        if (m825a != null && !TextUtils.isEmpty(m825a.f1039a)) {
            String[] split = m825a.f1039a.split("@");
            if (split.length > 0) {
                return split[0];
            }
        }
        return null;
    }

    private static String a(Context context, boolean z) {
        String str;
        String a2 = b.a(context).a();
        String str2 = z ? "/pass/v2/register/encrypt" : "/pass/v2/register";
        if (com.xiaomi.push.y.b()) {
            str = "http://10.38.162.35:9085";
        } else {
            if (!com.xiaomi.push.n.China.name().equals(a2)) {
                return null;
            }
            str = "https://cn.register.xmpush.xiaomi.com";
        }
        return str.concat(str2);
    }

    public static void a() {
        a aVar = f1040a;
        if (aVar != null) {
            aVar.a();
        }
    }

    /* renamed from: a, reason: collision with other method in class */
    public static void m827a(Context context) {
        context.getSharedPreferences("mipush_account", 0).edit().clear().commit();
        f12403a = null;
        a();
    }

    private static void a(Context context, int i) {
        SharedPreferences.Editor edit = context.getSharedPreferences("mipush_account", 0).edit();
        edit.putInt("enc_req_fail_count", i);
        edit.commit();
    }

    public static void a(Context context, p pVar) {
        SharedPreferences.Editor edit = context.getSharedPreferences("mipush_account", 0).edit();
        edit.putString(Constant.MAP_KEY_UUID, pVar.f1039a);
        edit.putString("security", pVar.c);
        edit.putString("token", pVar.b);
        edit.putString("app_id", pVar.d);
        edit.putString("package_name", pVar.f);
        edit.putString("app_token", pVar.e);
        edit.putInt("env_type", pVar.f12402a);
        edit.commit();
        a();
    }

    public static void a(a aVar) {
        f1040a = aVar;
    }

    /* renamed from: a, reason: collision with other method in class */
    private static boolean m828a(Context context) {
        return context.getPackageName().equals("com.xiaomi.xmsf");
    }
}
