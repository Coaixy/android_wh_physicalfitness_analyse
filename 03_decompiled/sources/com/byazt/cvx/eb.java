package com.byazt.cvx;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.byazt.qjk.DownloadModel;
import com.tencent.smtt.sdk.TbsListener;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 294, TbsListener.ErrorCode.DOWNLOAD_REDIRECT_EMPTY})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class eb {
    public static boolean eb(int i) {
        return com.byazt.ytr.st.st(i).st("clean_space_before_download_switch", 0L) == 1;
    }

    @NonNull
    public static com.byazt.ytr.st ix(DownloadModel downloadModel) {
        return com.byazt.ytr.st.st(st(downloadModel));
    }

    public static boolean k(int i) {
        return com.byazt.ytr.st.st(i).st("clean_fetch_apk_switch", 0L) == 1;
    }

    public static int l(@NonNull DownloadModel downloadModel) {
        return st(ix(downloadModel));
    }

    public static boolean mi(int i) {
        return com.byazt.ytr.st.st(i).st("clean_app_cache_dir", 0) == 1;
    }

    public static boolean re(int i) {
        return com.byazt.ytr.st.st(i).st("clean_space_switch", 0) == 1;
    }

    @Nullable
    public static JSONObject st() {
        return com.byazt.yyx.sl.lg().optJSONObject("ad");
    }

    public static long eb() {
        long optLong = com.byazt.yyx.sl.lg().optLong("next_install_min_interval");
        if (optLong == 0) {
            return 10000L;
        }
        return optLong;
    }

    public static boolean ix(com.byazt.js.st stVar) {
        return st(stVar).st("pause_reserve_on_wifi", 0) == 1 && stVar.iy();
    }

    public static long k() {
        long optLong = com.byazt.yyx.sl.lg().optLong("start_install_interval");
        if (optLong == 0) {
            return 300000L;
        }
        return optLong;
    }

    public static long mi(com.byazt.js.ix ixVar) {
        return st((com.byazt.js.st) ixVar).st("ttdownloader_app_install_detect_sum_timestamp", 600000L);
    }

    public static int re(com.byazt.js.ix ixVar) {
        return st((com.byazt.js.st) ixVar).st("app_install_keep_receiver_time_s", 60);
    }

    public static JSONObject st(DownloadModel downloadModel) {
        if (downloadModel == null) {
            return null;
        }
        return downloadModel.isAd() ? t.st(com.byazt.yyx.sl.lg(), downloadModel.getDownloadSettings()) : downloadModel.getDownloadSettings();
    }

    public static boolean eb(com.byazt.js.ix ixVar) {
        return com.byazt.yyx.sl.lg().optInt("market_install_finish_opt_polling_thread", 0) == 1 || st((com.byazt.js.st) ixVar).st("market_install_finish_opt_polling_thread", 0) == 1;
    }

    public static boolean k(com.byazt.js.ix ixVar) {
        return com.byazt.yyx.sl.lg().optInt("market_install_finish_opt_broadcast", 0) == 1 || st((com.byazt.js.st) ixVar).st("market_install_finish_opt_broadcast", 0) == 1;
    }

    public static boolean l(com.byazt.js.st stVar) {
        return st(stVar).st("cancel_pause_optimise_wifi_retain_switch", 0) == 1 && stVar.iy();
    }

    public static long ix(int i) {
        return com.byazt.ytr.st.st(i).st("storage_min_size", 0L);
    }

    public static boolean ix(com.byazt.ytr.st stVar) {
        return stVar != null && stVar.st("kllk_need_rename_apk", 0) == 1;
    }

    public static long l(int i) {
        return com.byazt.ytr.st.st(i).st("clean_fetch_apk_head_time_out", 800L);
    }

    @NonNull
    public static com.byazt.ytr.st st(com.byazt.js.st stVar) {
        if (stVar == null) {
            return com.byazt.ytr.st.l();
        }
        if (stVar.q() != 0) {
            return com.byazt.ytr.st.st(stVar.q());
        }
        if (stVar.l()) {
            return com.byazt.ytr.st.st(st());
        }
        if (stVar.f() != null) {
            return com.byazt.ytr.st.st(stVar.f());
        }
        return com.byazt.ytr.st.l();
    }

    public static boolean ix() {
        return com.byazt.ytr.st.l().st("fix_notification_anr");
    }

    public static boolean l() {
        return com.byazt.yyx.sl.lg().optInt("is_enable_start_install_again") == 1;
    }

    public static int ix(com.byazt.js.ix ixVar) {
        return st((com.byazt.js.st) ixVar).st("ttdownloader_app_install_detect_interval_ms", 20000);
    }

    public static boolean l(com.byazt.js.ix ixVar) {
        return com.byazt.yyx.sl.lg().optInt("market_install_finish_opt_switch", 0) == 1 || st((com.byazt.js.st) ixVar).st("market_install_finish_opt_switch", 0) == 1;
    }

    public static int st(@NonNull com.byazt.ytr.st stVar) {
        return stVar.st("external_storage_permission_path_type", 0);
    }

    public static double st(int i) {
        return com.byazt.ytr.st.st(i).st("clean_min_install_size", 0.0d);
    }

    public static int st(com.byazt.js.ix ixVar) {
        return st((com.byazt.js.st) ixVar).st("ttdownloader_app_install_detect_count", 15);
    }
}
