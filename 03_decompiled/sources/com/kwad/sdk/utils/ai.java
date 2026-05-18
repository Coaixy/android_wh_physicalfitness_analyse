package com.kwad.sdk.utils;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import com.kwad.sdk.service.ServiceProvider;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class ai {
    private static boolean bou = false;
    private static boolean bov = false;
    private static String sAppTag = "";

    public static boolean UV() {
        return bou;
    }

    public static boolean UW() {
        return bov;
    }

    public static boolean UX() {
        return c(getContext(), "ksadsdk_uaid_enable", "KEY_SDK_UAID_ENABLE", false);
    }

    public static long UY() {
        return b(getContext(), "ksadsdk_uaid_expire_sec", "KEY_SDK_UAID_EXPIRE_SEC", 0L);
    }

    private static long UZ() {
        return b(getContext(), "ksadsdk_uaid_create_time", "KEY_SDK_UAID_CREATE_TIME", 0L);
    }

    public static String Va() {
        Context context = getContext();
        return context == null ? "" : b(context, "ksadsdk_interstitial_daily_show_count", "KEY_INTERSTITIAL_DAILY_SHOW_COUNT", "");
    }

    public static String Vb() {
        Context context = getContext();
        return context == null ? "" : b(context, "ksadsdk_reward_full_ad_jump_direct", "KEY_REWARD_FULL_AD_JUMP_DIRECT", "");
    }

    public static String Vc() {
        Context context = getContext();
        return context == null ? "" : bp.Ws() ? b(context, "ksadsdk_splash_local_ad_force_active", "KEY_SPLASH_DAILY_SHOW_COUNT", "") : b(context, "ksadsdk_splash_daily_show_count", "KEY_SPLASH_DAILY_SHOW_COUNT", "");
    }

    public static String Vd() {
        Context context = getContext();
        return context == null ? "" : bp.Wu() ? i("ksadsdk_reward_full_ad_jump_direct", "KEY_REWARD_AUTO_CALL_APP_CARD_SHOW_COUNT", "") : b(context, "ksadsdk_reward_auto_call_app_card_show_count", "KEY_REWARD_AUTO_CALL_APP_CARD_SHOW_COUNT", "");
    }

    public static String Ve() {
        return i("ksadsdk_interstitial_daily_show_count", "KEY_INTERSTITIAL_AUTO_CALL_APP_CARD_SHOW_COUNT", "");
    }

    public static String Vf() {
        if (!TextUtils.isEmpty(sAppTag)) {
            return sAppTag;
        }
        Context context = getContext();
        return context == null ? "" : b(context, "ksadsdk_pref", "appTag", "");
    }

    public static String Vg() {
        Context context = getContext();
        return context == null ? "" : dm(context);
    }

    public static String Vh() {
        Context context = getContext();
        return context == null ? "" : dn(context);
    }

    public static boolean Vi() {
        return !TextUtils.isEmpty(Vh());
    }

    public static boolean Vj() {
        return (TextUtils.isEmpty(Vg()) || Vk()) ? false : true;
    }

    private static boolean Vk() {
        long currentTimeMillis = (System.currentTimeMillis() - UZ()) / 1000;
        long UY = UY();
        return UY != 0 && currentTimeMillis >= UY;
    }

    public static long Vl() {
        return b("ksadsdk_push_ad_common", "key_push_last_show_time", -1L);
    }

    public static String Vm() {
        return getContext() == null ? "" : i("ksadsdk_install_tips_show_count", "init_install_tips_show_count", "");
    }

    public static void Vn() {
        a("ksadsdk_perf", "image_load_total", b("ksadsdk_perf", "image_load_total", 0) + 1);
    }

    public static void Vo() {
        a("ksadsdk_perf", "image_load_suc", b("ksadsdk_perf", "image_load_suc", 0) + 1);
    }

    public static void Vp() {
        a("ksadsdk_perf", "image_load_failed", b("ksadsdk_perf", "image_load_failed", 0) + 1);
    }

    public static double Vq() {
        int b = b("ksadsdk_perf", "image_load_complete_count", 0);
        long b2 = b("ksadsdk_perf", "image_load_complete_total", 0L);
        a("ksadsdk_perf", "image_load_complete_count", 0);
        a("ksadsdk_perf", "image_load_complete_total", 0L);
        if (b == 0) {
            return 0.0d;
        }
        return b2 / b;
    }

    public static int Vr() {
        Context context = ServiceProvider.getContext();
        if (context == null) {
            return 0;
        }
        return b(context, "ksadsdk_perf", "ksadsdk_soft_height", 0);
    }

    public static int Vs() {
        int b = b("ksadsdk_perf", "image_load_total", 0);
        com.kwad.sdk.core.d.c.d("Ks_UnionUtils", "imageLoadTotal:" + b);
        a("ksadsdk_perf", "image_load_total", 0);
        return b;
    }

    public static int Vt() {
        int b = b("ksadsdk_perf", "image_load_suc", 0);
        com.kwad.sdk.core.d.c.d("Ks_UnionUtils", "imageLoadSuccess:" + b);
        a("ksadsdk_perf", "image_load_suc", 0);
        return b;
    }

    public static int Vu() {
        int b = b("ksadsdk_perf", "image_load_failed", 0);
        com.kwad.sdk.core.d.c.d("Ks_UnionUtils", "imageLoadFailed:" + b);
        a("ksadsdk_perf", "image_load_failed", 0);
        return b;
    }

    public static void a(String str, String str2, String str3, boolean z) {
        Context context = getContext();
        if (context == null) {
            return;
        }
        a(context, str, str2, str3, true);
    }

    public static long ab(Context context, String str) {
        if (context == null) {
            return 0L;
        }
        return b(context, "ksadsdk_pref", str, 0L);
    }

    public static long ac(Context context, String str) {
        if (context == null) {
            return 0L;
        }
        return b(context, "ksadsdk_download_package_length", str, 0L);
    }

    public static String ad(Context context, String str) {
        return context == null ? "" : b(context, "ksadsdk_download_package_md5", str, "");
    }

    public static void ae(@NonNull Context context, String str) {
        if (context == null) {
            return;
        }
        a(context, "ksadsdk_egid", "KEY_SDK_EGID", str);
    }

    public static void af(@NonNull Context context, String str) {
        if (context == null) {
            return;
        }
        a(context, "ksadsdk_uaid", "KEY_SDK_UAID", str);
    }

    public static void ag(@NonNull Context context, String str) {
        if (context == null) {
            return;
        }
        a(context, "ksadsdk_uaid_token", "KEY_SDK_UAID_TOKEN", str);
    }

    public static void ah(@NonNull Context context, String str) {
        if (context == null) {
            return;
        }
        a("ksadsdk_model", "KEY_SDK_MODEL", str, true);
    }

    public static void ai(Context context, String str) {
        if (context == null) {
            return;
        }
        a(context, "ksadsdk_interstitial_daily_show_count", "KEY_INTERSTITIAL_DAILY_SHOW_COUNT", str);
    }

    public static void aj(@NonNull Context context, String str) {
        if (context == null) {
            return;
        }
        a(context, "ksadsdk_reward_full_ad_jump_direct", "KEY_REWARD_INTERACT_AD_SHOW_INFO", str);
    }

    public static void ak(Context context, String str) {
        if (context == null) {
            return;
        }
        a(context, "ksadsdk_reward_full_ad_jump_direct", "KEY_REWARD_FULL_AD_JUMP_DIRECT", str);
    }

    public static void al(@NonNull Context context, String str) {
        if (context == null) {
            return;
        }
        a(context, "ksadsdk_splash_local_ad_force_active", "KEY_SPLASH_DAILY_SHOW_COUNT", str);
        bp.Wr();
    }

    public static void am(Context context, String str) {
        if (context == null) {
            return;
        }
        a(context, "ksadsdk_reward_full_ad_jump_direct", "KEY_REWARD_AUTO_CALL_APP_CARD_SHOW_COUNT", str);
        bp.Wt();
    }

    public static void an(Context context, String str) {
        if (context == null) {
            return;
        }
        a(context, "ksadsdk_interstitial_daily_show_count", "KEY_INTERSTITIAL_AUTO_CALL_APP_CARD_SHOW_COUNT", str);
    }

    public static void ao(@NonNull Context context, String str) {
        if (context == null) {
            return;
        }
        a(context, "ksadsdk_device_sig", "KEY_SDK_DEVICE_SIG", str);
    }

    public static void ap(Context context, final String str) {
        if (context == null || TextUtils.isEmpty(str)) {
            return;
        }
        i.execute(new bi() { // from class: com.kwad.sdk.utils.ai.1
            @Override // com.kwad.sdk.utils.bi
            public final void doTask() {
                ai.aq(ServiceProvider.getContext(), str);
            }
        });
    }

    public static void aq(Context context, String str) {
        if (context == null) {
            return;
        }
        a(context, "ksadsdk_pref", "appTag", str);
    }

    public static void ar(Context context, String str) {
        if (context == null) {
            return;
        }
        a("ksadsdk_pref", "webview_ua", str, true);
    }

    @WorkerThread
    public static void as(Context context, String str) {
        if (context == null || TextUtils.isEmpty(str)) {
            return;
        }
        bp.j(context.getApplicationContext(), "ksadsdk_sdk_config_data", str);
    }

    public static void at(Context context, String str) {
        if (context == null) {
            return;
        }
        h("ksadsdk_install_tips_show_count", "init_install_tips_show_count", str);
    }

    private static Map<String, ?> au(Context context, String str) {
        if (context == null) {
            return null;
        }
        if (!ah.hM(str)) {
            return com.kwad.sdk.utils.a.e.aF(context, str).getAll();
        }
        SharedPreferences ie = bq.ie(str);
        if (ie != null) {
            return ie.getAll();
        }
        return null;
    }

    public static void ax(String str, String str2) {
        if (str == null || str2 == null) {
            return;
        }
        a("ksadsdk_reward_task_cache", str, str2, true);
    }

    public static void ay(String str, String str2) {
        Context context = getContext();
        if (context == null) {
            return;
        }
        h(context, str, str2);
    }

    public static long b(String str, String str2, long j) {
        Context context = getContext();
        return context == null ? j : b(context, str, str2, j);
    }

    public static void bb(long j) {
        a("ksadsdk_push_ad_common", "key_push_last_show_time", j);
    }

    public static void bc(long j) {
        a("ksadsdk_perf", "image_load_complete_count", b("ksadsdk_perf", "image_load_complete_count", 0) + 1);
        a("ksadsdk_perf", "image_load_complete_total", b("ksadsdk_perf", "image_load_complete_total", 0L) + j);
    }

    public static void c(Context context, String str, boolean z) {
        if (context == null || TextUtils.isEmpty(str)) {
            return;
        }
        bou = z;
        bov = false;
        a("ksadsdk_inner_ec_user_login_bind_info", "inner_ec_login_bind_info", str, true);
    }

    public static void d(@NonNull Context context, long j) {
        if (context == null) {
            return;
        }
        a(context, "ksadsdk_gidExpireTimeMs", "KEY_SDK_EGID", j);
    }

    public static String dl(@NonNull Context context) {
        return context == null ? "" : b(context, "ksadsdk_egid", "KEY_SDK_EGID", "");
    }

    private static String dm(@NonNull Context context) {
        return context == null ? "" : b(context, "ksadsdk_uaid", "KEY_SDK_UAID", "");
    }

    public static String dn(@NonNull Context context) {
        return context == null ? "" : b(context, "ksadsdk_uaid_token", "KEY_SDK_UAID_TOKEN", "");
    }

    /* renamed from: do, reason: not valid java name */
    public static long m107do(@NonNull Context context) {
        if (context == null) {
            return 0L;
        }
        return b(context, "ksadsdk_gidExpireTimeMs", "KEY_SDK_EGID", 0L);
    }

    public static int dp(@NonNull Context context) {
        if (context == null) {
            return 0;
        }
        return b(context, "ksadsdk_config_request", "KEY_CONFIG_REQUEST_FAIL", 0);
    }

    public static String dq(@NonNull Context context) {
        if (context == null) {
            return "";
        }
        String b = b(context, "ksadsdk_model", "KEY_SDK_MODEL", "");
        bq.j(b, "ksadsdk_model", "KEY_SDK_MODEL");
        return b;
    }

    public static int dr(@NonNull Context context) {
        if (context == null) {
            return 0;
        }
        return b(context, "ksadsdk_reward_full_ad_jump_direct", "KEY_REWARD_AD_SHOW_INTERACT_INTERVAL_SHOW_COUNT", 0);
    }

    public static String ds(@NonNull Context context) {
        return context == null ? "" : b(context, "ksadsdk_reward_full_ad_jump_direct", "KEY_REWARD_INTERACT_AD_SHOW_INFO", "");
    }

    public static String dt(@NonNull Context context) {
        return context == null ? "" : b(context, "ksadsdk_device_sig", "KEY_SDK_DEVICE_SIG", "");
    }

    public static String du(Context context) {
        if (context == null) {
            return "";
        }
        String i = i("ksadsdk_pref", "webview_ua", "");
        bq.j(i, "ksadsdk_pref", "webview_ua");
        return i;
    }

    @WorkerThread
    public static String dv(Context context) {
        if (bp.Wp()) {
            return bp.aE(context.getApplicationContext(), "ksadsdk_sdk_config_data");
        }
        String i = bq.i("ksadsdk_sdk_config_data", "config_str", "");
        bp.i(context.getApplicationContext(), "ksadsdk_sdk_config_data", i);
        return i;
    }

    public static void e(Context context, String str, long j) {
        if (context == null) {
            return;
        }
        a(context, "ksadsdk_pref", str, j);
    }

    public static void f(Context context, String str, long j) {
        if (context == null) {
            return;
        }
        a(context, "ksadsdk_download_package_length", str, j);
    }

    public static void fM(int i) {
        Context context = ServiceProvider.getContext();
        if (context == null) {
            return;
        }
        a(context, "ksadsdk_perf", "ksadsdk_soft_height", i);
    }

    public static void g(Context context, String str, String str2) {
        if (context == null) {
            return;
        }
        a(context, "ksadsdk_download_package_md5", str, str2);
    }

    @Nullable
    public static Context getContext() {
        return ServiceProvider.TU();
    }

    public static String getEGid() {
        Context context = getContext();
        return context == null ? "" : dl(context);
    }

    public static void h(String str, String str2, String str3) {
        Context context = getContext();
        if (context == null) {
            return;
        }
        a(context, str, str2, str3);
    }

    @Nullable
    public static Map<String, ?> hN(String str) {
        Context context = getContext();
        if (context == null) {
            return null;
        }
        return au(context, str);
    }

    public static String i(String str, String str2, String str3) {
        Context context = getContext();
        return context == null ? str3 : b(context, str, str2, str3);
    }

    public static void j(String str, String str2, String str3) {
        if (ah.hM(str2)) {
            bq.j(str, str2, str3);
        }
    }

    public static void l(@NonNull Context context, int i) {
        if (context == null) {
            return;
        }
        a(context, "ksadsdk_config_request", "KEY_CONFIG_REQUEST_FAIL", i);
    }

    public static void m(@NonNull Context context, int i) {
        if (context == null) {
            return;
        }
        a(context, "ksadsdk_reward_full_ad_jump_direct", "KEY_REWARD_AD_SHOW_INTERACT_INTERVAL_SHOW_COUNT", i);
    }

    public static void e(@NonNull Context context, long j) {
        if (context == null) {
            return;
        }
        a(context, "ksadsdk_uaid_create_time", "KEY_SDK_UAID_CREATE_TIME", j);
    }

    public static void f(@NonNull Context context, long j) {
        if (context == null) {
            return;
        }
        a(context, "ksadsdk_uaid_expire_sec", "KEY_SDK_UAID_EXPIRE_SEC", j);
    }

    public static void g(Context context, boolean z) {
        if (context == null) {
            return;
        }
        bov = true;
        ay("ksadsdk_inner_ec_user_login_bind_info", "inner_ec_login_bind_info");
    }

    public static void l(String str, String str2, boolean z) {
        Context context = getContext();
        if (context == null) {
            return;
        }
        b(context, str, str2, z);
    }

    public static boolean m(String str, String str2, boolean z) {
        Context context = getContext();
        return context == null ? z : c(context, str, str2, z);
    }

    public static void a(String str, String str2, long j) {
        Context context = getContext();
        if (context == null) {
            return;
        }
        a(context, str, str2, j);
    }

    public static int b(String str, String str2, int i) {
        Context context = getContext();
        return context == null ? i : b(context, str, str2, i);
    }

    public static void e(@NonNull Context context, boolean z) {
        if (context == null) {
            return;
        }
        b(context, "ksadsdk_uaid_enable", "KEY_SDK_UAID_ENABLE", z);
    }

    public static String f(Context context, boolean z) {
        if (context == null || bov) {
            return "";
        }
        if (z) {
            bou = false;
        }
        return i("ksadsdk_inner_ec_user_login_bind_info", "inner_ec_login_bind_info", "");
    }

    public static void h(Context context, String str, String str2) {
        if (context == null) {
            return;
        }
        if (ah.hM(str)) {
            bq.ay(str, str2);
        } else {
            com.kwad.sdk.utils.a.e.aF(context, str).remove(str2);
            ah.av(str2, "");
        }
    }

    public static void a(String str, String str2, int i) {
        Context context = getContext();
        if (context == null) {
            return;
        }
        a(context, str, str2, i);
    }

    public static String b(Context context, String str, String str2, String str3) {
        String string;
        if (context == null) {
            return str3;
        }
        if (ah.hM(str)) {
            string = bq.i(str, str2, str3);
            if (com.kwad.framework.a.a.oF.booleanValue()) {
                com.kwad.sdk.core.d.c.d("Ks_UnionUtils", "getString From Sp key:" + str2 + " value:" + string);
            }
        } else {
            string = com.kwad.sdk.utils.a.e.aF(context, str).getString(str2, str3);
            ah.aw(str2, string);
            if (com.kwad.framework.a.a.oF.booleanValue()) {
                com.kwad.sdk.core.d.c.d("Ks_UnionUtils", "getString key:" + str2 + " value:" + string);
            }
        }
        return com.kwad.sdk.core.a.c.isEncodeKsSdk(string) ? com.kwad.sdk.core.a.c.decodeKsSdk(string) : string;
    }

    private static boolean c(Context context, String str, String str2, boolean z) {
        if (context == null) {
            return z;
        }
        if (ah.hM(str)) {
            return bq.m(str, str2, z);
        }
        return com.kwad.sdk.utils.a.e.aF(context, str).getBoolean(str2, z);
    }

    public static void a(Context context, @NonNull String str, @NonNull String str2, String str3) {
        if (context == null) {
            return;
        }
        if (ah.hM(str)) {
            bq.h(str, str2, str3);
            if (com.kwad.framework.a.a.oF.booleanValue()) {
                com.kwad.sdk.core.d.c.d("Ks_UnionUtils", "putString Sp key:" + str2 + " value:" + str3);
                return;
            }
            return;
        }
        com.kwad.sdk.utils.a.e.aF(context, str).putString(str2, str3);
        if (com.kwad.framework.a.a.oF.booleanValue()) {
            com.kwad.sdk.core.d.c.d("Ks_UnionUtils", "putString key:" + str2 + " value:" + str3);
        }
        ah.av(str2, str3);
    }

    private static void a(Context context, @NonNull String str, @NonNull String str2, String str3, boolean z) {
        if (context == null) {
            return;
        }
        if (ah.hM(str)) {
            bq.a(str, str2, str3, z);
            if (com.kwad.framework.a.a.oF.booleanValue()) {
                com.kwad.sdk.core.d.c.d("Ks_UnionUtils", "putString Sp key:" + str2 + " value:" + str3);
                return;
            }
            return;
        }
        com.kwad.sdk.utils.a.e.aF(context, str).putString(str2, str3);
        if (com.kwad.framework.a.a.oF.booleanValue()) {
            com.kwad.sdk.core.d.c.d("Ks_UnionUtils", "putString key:" + str2 + " value:" + str3);
        }
        ah.av(str2, str3);
    }

    private static long b(Context context, String str, String str2, long j) {
        if (context == null) {
            return j;
        }
        if (ah.hM(str)) {
            return bq.b(str, str2, j);
        }
        return com.kwad.sdk.utils.a.e.aF(context, str).getLong(str2, j);
    }

    private static int b(Context context, String str, String str2, int i) {
        if (context == null) {
            return i;
        }
        if (ah.hM(str)) {
            return bq.b(str, str2, i);
        }
        return com.kwad.sdk.utils.a.e.aF(context, str).getInt(str2, i);
    }

    private static void b(Context context, String str, String str2, boolean z) {
        if (context == null) {
            return;
        }
        if (ah.hM(str)) {
            bq.l(str, str2, z);
        } else {
            com.kwad.sdk.utils.a.e.aF(context, str).putBoolean(str2, z);
        }
    }

    private static void a(Context context, String str, String str2, long j) {
        if (context == null) {
            return;
        }
        if (ah.hM(str)) {
            bq.a(str, str2, j);
        } else {
            com.kwad.sdk.utils.a.e.aF(context, str).putLong(str2, j);
        }
    }

    private static void a(Context context, String str, String str2, int i) {
        if (context == null) {
            return;
        }
        if (ah.hM(str)) {
            bq.a(str, str2, i);
        } else {
            com.kwad.sdk.utils.a.e.aF(context, str).putInt(str2, i);
        }
    }
}
