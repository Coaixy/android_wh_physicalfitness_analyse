package com.byazt.cvx;

import androidx.annotation.NonNull;
import com.byazt.hx.mi;
import com.byazt.wmm.AdBaseConstants;
import com.byazt.yon.DownloadInfo;
import com.huawei.hms.framework.common.BundleUtil;
import org.json.JSONArray;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 294, 14})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class re {
    public static void ix(DownloadInfo downloadInfo, JSONObject jSONObject) {
        com.byazt.js.ix st;
        if (jSONObject == null || (st = com.byazt.bgu.re.st().st(downloadInfo)) == null) {
            return;
        }
        try {
            l(downloadInfo, jSONObject);
            jSONObject.putOpt("time_after_click", Long.valueOf(System.currentTimeMillis() - st.b()));
            jSONObject.putOpt("click_download_size", Long.valueOf(st.a()));
            jSONObject.putOpt("download_length", Long.valueOf(downloadInfo.getCurBytes()));
            jSONObject.putOpt("download_apk_size", Long.valueOf(downloadInfo.getTotalBytes()));
            st.gi();
            com.byazt.bgu.lg.st().st(st);
            jSONObject.put("click_pause_times", st.dw());
            long totalBytes = downloadInfo.getTotalBytes();
            long curBytes = downloadInfo.getCurBytes();
            jSONObject.put("download_percent", (curBytes < 0 || totalBytes <= 0) ? 0.0d : curBytes / totalBytes);
            jSONObject.put("download_status", downloadInfo.getRealStatus());
            long currentTimeMillis = System.currentTimeMillis();
            long vr = st.vr();
            if (vr > 0) {
                jSONObject.put("time_from_start_download", currentTimeMillis - vr);
            }
            long qj = st.qj();
            if (qj > 0) {
                jSONObject.put("time_from_download_resume", currentTimeMillis - qj);
            }
            jSONObject.putOpt("fail_status", Integer.valueOf(st.wy()));
            jSONObject.putOpt("fail_msg", st.mp());
            jSONObject.put("download_failed_times", st.x());
            jSONObject.put("can_show_notification", com.byazt.jl.k.st() ? 1 : 2);
            jSONObject.put("first_speed_time", downloadInfo.getFirstSpeedTime());
            jSONObject.put("all_connect_time", downloadInfo.getAllConnectTime());
            jSONObject.put("download_prepare_time", downloadInfo.getDownloadPrepareTime());
            jSONObject.put("download_time", downloadInfo.getRealDownloadTime() + downloadInfo.getAllConnectTime() + downloadInfo.getDownloadPrepareTime());
        } catch (Throwable th) {
            com.byazt.hd.ax.st(th);
        }
    }

    public static void l(DownloadInfo downloadInfo, JSONObject jSONObject) {
        if (downloadInfo != null) {
            try {
                jSONObject.putOpt("total_bytes", Long.valueOf(downloadInfo.getTotalBytes()));
                jSONObject.putOpt("cur_bytes", Long.valueOf(downloadInfo.getCurBytes()));
                jSONObject.putOpt("chunk_count", Integer.valueOf(downloadInfo.getChunkCount()));
                jSONObject.putOpt("app_name", downloadInfo.getTitle());
                jSONObject.putOpt("network_quality", downloadInfo.getNetworkQuality());
                jSONObject.putOpt("save_path", downloadInfo.getSavePath());
                jSONObject.putOpt("file_name", downloadInfo.getName());
                jSONObject.putOpt("download_status", Integer.valueOf(downloadInfo.getRealStatus()));
                com.byazt.js.ix st = com.byazt.bgu.re.st().st(downloadInfo.getId());
                if (st != null) {
                    jSONObject.putOpt("click_download_time", Long.valueOf(st.b()));
                    jSONObject.putOpt("click_download_size", Long.valueOf(st.a()));
                }
            } catch (Exception e) {
                com.byazt.hd.ax.st(e);
                return;
            }
        }
        jSONObject.putOpt("permission_notification", Integer.valueOf(com.byazt.jl.k.st() ? 1 : 2));
        jSONObject.putOpt("network_available", Integer.valueOf(com.byazt.eox.re.l(com.byazt.yyx.sl.getContext()) ? 1 : 2));
        jSONObject.putOpt("network_is_wifi", Integer.valueOf(com.byazt.eox.re.ix(com.byazt.yyx.sl.getContext()) ? 1 : 2));
    }

    public static void st(DownloadInfo downloadInfo, JSONObject jSONObject) {
        try {
            l(downloadInfo, jSONObject);
            com.byazt.js.ix st = com.byazt.bgu.re.st().st(downloadInfo);
            if (st == null) {
                return;
            }
            jSONObject.put("is_update_download", st.ja() ? 1 : 2);
            st(st, jSONObject);
        } catch (Throwable th) {
            com.byazt.hd.ax.st(th);
        }
    }

    public static void st(com.byazt.js.ix ixVar, JSONObject jSONObject) {
        if (jSONObject == null || ixVar == null) {
            return;
        }
        try {
            jSONObject.put("is_patch_apply_handled", ixVar.nh() ? 1 : 0);
            jSONObject.put("origin_mime_type", ixVar.an());
        } catch (Throwable th) {
            com.byazt.hd.ax.st(th);
        }
    }

    public static void st(JSONObject jSONObject, int i) {
        if (jSONObject == null) {
            return;
        }
        JSONArray eb = com.byazt.ytr.st.st(i).eb("ah_report_config");
        if (eb != null) {
            for (int i2 = 0; i2 < eb.length(); i2++) {
                try {
                    String string = eb.getString(i2);
                    mi.st st = com.byazt.ho.st.st(string);
                    if (st != null) {
                        jSONObject.put(string.replaceAll("\\.", BundleUtil.UNDERLINE_TAG), st.re() + BundleUtil.UNDERLINE_TAG + st.mi());
                    }
                } catch (Throwable th) {
                    com.byazt.hd.ax.st(th);
                }
            }
        }
        try {
            jSONObject.put("is_unknown_source_enabled", com.byazt.hx.ix.st(com.byazt.juy.l.zw()) ? 1 : 2);
        } catch (Throwable unused) {
        }
    }

    public static JSONObject st(@NonNull JSONObject jSONObject, com.byazt.js.st stVar) {
        t.st(jSONObject, AdBaseConstants.MARKET_OPEN_INTENT_OPEN_URL, t.st(stVar.re(), "open_url_not_exist"));
        return jSONObject;
    }

    public static void st(@NonNull JSONObject jSONObject) {
        try {
            jSONObject.putOpt("harmony_api_version", com.byazt.ho.k.st());
            jSONObject.putOpt("harmony_release_type", com.byazt.ho.k.l());
            jSONObject.putOpt("harmony_build_version", com.byazt.ho.k.k());
            jSONObject.putOpt("pure_mode", Integer.valueOf(com.byazt.ho.k.st(com.byazt.yyx.sl.getContext()) ? 1 : 2));
            jSONObject.putOpt("pure_mode_enable", Integer.valueOf(com.byazt.ho.k.eb() ? 1 : 2));
            jSONObject.putOpt("harmony_version", com.byazt.ho.k.ix());
            jSONObject.putOpt("pure_enhanced_mode", Integer.valueOf(com.byazt.ho.k.ix(com.byazt.yyx.sl.getContext()) ? 1 : 2));
            jSONObject.putOpt("pure_enhanced_mode_enable", Integer.valueOf(com.byazt.ho.k.re() ? 1 : 2));
        } catch (Exception e) {
            com.byazt.hd.ax.st(e);
        }
    }

    public static JSONObject ix(@NonNull JSONObject jSONObject, com.byazt.js.st stVar) {
        t.st(jSONObject, com.byazt.ho.eb.m().replaceAll("\\.", BundleUtil.UNDERLINE_TAG) + " versionCode", Integer.valueOf(t.ix(com.byazt.yyx.sl.getContext(), com.byazt.ho.eb.m())));
        t.st(jSONObject, com.byazt.ho.eb.m().replaceAll("\\.", BundleUtil.UNDERLINE_TAG) + " versionName", t.l(com.byazt.yyx.sl.getContext(), com.byazt.ho.eb.m()));
        return jSONObject;
    }
}
