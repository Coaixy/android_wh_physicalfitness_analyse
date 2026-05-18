package cn.fly.verify.util;

import android.text.TextUtils;
import cn.fly.tools.utils.SharePrefrenceHelper;
import com.huawei.hms.framework.common.BundleUtil;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public class f {

    /* renamed from: a, reason: collision with root package name */
    private static SharePrefrenceHelper f1649a;
    private static SharePrefrenceHelper b;

    static {
        try {
            SharePrefrenceHelper sharePrefrenceHelper = new SharePrefrenceHelper(a.c());
            f1649a = sharePrefrenceHelper;
            sharePrefrenceHelper.open("FlyVerify_SPDB_V2", 1);
        } catch (Throwable unused) {
        }
    }

    public static String A() {
        return f1649a.getString("jsAgreement", "https://dashboard.ccidcall.cn/docs/privacy.html");
    }

    public static String B() {
        return f1649a.getString("cmPreReqUrl", "http://crbt.i139.cn:8181/may/pretoken/V2");
    }

    public static String C() {
        return f1649a.getString("cuAgreementUrl", "https://msv6.wosms.cn/html/oauth/protocol2.html");
    }

    private static SharePrefrenceHelper D() {
        if (b == null) {
            SharePrefrenceHelper sharePrefrenceHelper = new SharePrefrenceHelper(a.c());
            b = sharePrefrenceHelper;
            sharePrefrenceHelper.open("FlyVerify_LOG", 1);
        }
        return b;
    }

    public static HashMap a() {
        Object obj = f1649a.get("key_config");
        if (obj != null) {
            return (HashMap) obj;
        }
        return null;
    }

    public static void b(int i) {
        f1649a.putInt("auto_refresh", Integer.valueOf(i));
    }

    public static int c() {
        return f1649a.getInt("logSwitch", 1);
    }

    public static String d() {
        String string = D().getString("cache_log");
        return TextUtils.isEmpty(string) ? "" : string;
    }

    public static void e(int i) {
        f1649a.putInt("subIdEnable", Integer.valueOf(i));
    }

    public static long f() {
        return f1649a.getLong("key_config_expire_time", 0L);
    }

    public static void g(int i) {
        f1649a.putInt("slotsEnable", Integer.valueOf(i));
    }

    public static int h() {
        return f1649a.getInt("auto_refresh", 1);
    }

    public static int i() {
        return f1649a.getInt("cmSwitchData", 1);
    }

    public static int j() {
        return f1649a.getInt("cuSwitchData", 1);
    }

    public static int k() {
        return f1649a.getInt("subIdEnable", 1);
    }

    public static int l() {
        return f1649a.getInt("subIdsEnable", 1);
    }

    public static int m() {
        return f1649a.getInt("slotsEnable", 1);
    }

    public static String n() {
        return f1649a.getString("factoryBlst", null);
    }

    public static int o() {
        return f1649a.getInt("operatorCode", 0);
    }

    public static int p() {
        return f1649a.getInt("ignoreSwitchError", 1);
    }

    public static int q() {
        return f1649a.getInt("key_preverify_way", 0);
    }

    public static int r() {
        return f1649a.getInt("key_verify_way", 0);
    }

    public static int s() {
        return f1649a.getInt("key_pre_timeout", 5000);
    }

    public static int t() {
        return f1649a.getInt("key_verify_timeout", 5000);
    }

    public static int u() {
        return f1649a.getInt("key_cm_expire", 0);
    }

    public static Integer v() {
        return Integer.valueOf(f1649a.getInt("check_app_id", 0));
    }

    public static Integer w() {
        return Integer.valueOf(f1649a.getInt("switchType", 0));
    }

    public static String x() {
        return f1649a.getString("cm_ip");
    }

    public static int y() {
        return f1649a.getInt("cmVerifyCacheExpire", 2);
    }

    public static int z() {
        return f1649a.getInt("jsUseBackup", 0);
    }

    public static void a(int i) {
        f1649a.putInt("logSwitch", Integer.valueOf(i));
    }

    public static void b(String str) {
        f1649a.putString("factoryBlst", str);
    }

    public static void c(int i) {
        f1649a.putInt("cmSwitchData", Integer.valueOf(i));
    }

    public static void d(int i) {
        f1649a.putInt("cuSwitchData", Integer.valueOf(i));
    }

    public static void e(String str) {
        f1649a.putString("cmPreReqUrl", str);
    }

    public static void f(int i) {
        f1649a.putInt("subIdsEnable", Integer.valueOf(i));
    }

    public static boolean g() {
        return f1649a.getBoolean("key_preverify_success", false);
    }

    public static void h(int i) {
        f1649a.putInt("operatorCode", Integer.valueOf(i));
    }

    public static void i(int i) {
        f1649a.putInt("switchTimeout", Integer.valueOf(i));
    }

    public static void j(int i) {
        f1649a.putInt("ignoreSwitchError", Integer.valueOf(i));
    }

    public static void k(int i) {
        f1649a.putInt("key_preverify_way", Integer.valueOf(i));
    }

    public static void l(int i) {
        f1649a.putInt("key_verify_way", Integer.valueOf(i));
    }

    public static void m(int i) {
        f1649a.putInt("key_pre_timeout", Integer.valueOf(i));
    }

    public static void n(int i) {
        f1649a.putInt("key_verify_timeout", Integer.valueOf(i));
    }

    public static void o(int i) {
        f1649a.putInt("key_cm_expire", Integer.valueOf(i));
    }

    public static void p(int i) {
        f1649a.putInt("check_app_id", Integer.valueOf(i));
    }

    public static void q(int i) {
        f1649a.putInt("switchType", Integer.valueOf(i));
    }

    public static void r(int i) {
        f1649a.putInt("cmVerifyCacheExpire", Integer.valueOf(i));
    }

    public static void s(int i) {
        f1649a.putInt("jsUseBackup", Integer.valueOf(i));
    }

    public static void a(long j) {
        f1649a.putLong("key_config_expire_time", Long.valueOf(j));
    }

    public static boolean b() {
        return f1649a.getBoolean("unknown_try", false);
    }

    public static void c(String str) {
        f1649a.putString("cm_ip", str);
    }

    public static void d(String str) {
        f1649a.putString("jsAgreement", str);
    }

    public static boolean e() {
        try {
            File file = new File(a.c().getFilesDir() + "/Pers/FlyVerify_LOG" + BundleUtil.UNDERLINE_TAG + 1);
            if (!file.exists() || file.length() <= 209715200) {
                return false;
            }
            return file.delete();
        } catch (Throwable unused) {
            return false;
        }
    }

    public static void f(String str) {
        f1649a.putString("cuAgreementUrl", str);
    }

    public static void a(String str) {
        if (TextUtils.isEmpty(str)) {
            D().remove("cache_log");
        } else {
            D().putString("cache_log", str);
        }
    }

    public static void a(ArrayList<String> arrayList) {
        if (arrayList == null) {
            f1649a.remove("key_noup");
        } else {
            f1649a.put("key_noup", arrayList);
        }
    }

    public static void a(HashMap hashMap) {
        if (hashMap == null) {
            f1649a.remove("key_config");
        } else {
            f1649a.put("key_config", hashMap);
        }
    }

    public static void a(boolean z) {
        f1649a.putBoolean("unknown_try", Boolean.valueOf(z));
    }
}
