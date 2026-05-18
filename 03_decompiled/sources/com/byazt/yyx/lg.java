package com.byazt.yyx;

import android.content.Intent;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.byazt.gf.AdDownloadModel;
import com.byazt.qjk.DownloadModel;
import com.byazt.suh.IDownloadButtonClickListener;
import com.byazt.wmm.AdBaseConstants;
import com.byazt.yon.DownloadInfo;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import java.io.File;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_CMAF_MPD_SOCKET_CONNECT_TIME, 57})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class lg {
    public static boolean ix(int i) {
        return i == 2 || i == 1;
    }

    public static String k(DownloadModel downloadModel) {
        try {
            if (TextUtils.isEmpty(downloadModel.getLogExtra())) {
                return null;
            }
            return new JSONObject(downloadModel.getLogExtra()).optString(AdBaseConstants.MARKET_OPEN_INTENT_EXTRA);
        } catch (JSONException e) {
            com.byazt.hd.ax.st(e);
            return null;
        }
    }

    public static String l(DownloadModel downloadModel) {
        try {
            if (TextUtils.isEmpty(downloadModel.getLogExtra())) {
                return null;
            }
            return new JSONObject(downloadModel.getLogExtra()).optString("clickid");
        } catch (JSONException e) {
            com.byazt.hd.ax.st(e);
            return null;
        }
    }

    public static boolean st(int i) {
        return i == 0 || i == 1;
    }

    public static boolean ix(DownloadModel downloadModel) {
        return downloadModel != null && downloadModel.getModelType() == 2;
    }

    public static boolean st(DownloadModel downloadModel) {
        return downloadModel.isAd() && (downloadModel instanceof AdDownloadModel) && downloadModel.getModelType() == 1;
    }

    public static boolean st(DownloadModel downloadModel, IDownloadButtonClickListener iDownloadButtonClickListener) {
        return downloadModel.isAd() && iDownloadButtonClickListener != null;
    }

    public static int st(@NonNull com.byazt.bgu.eb ebVar, boolean z, com.byazt.hx.re reVar) {
        int i;
        if (reVar == null || TextUtils.isEmpty(reVar.st()) || reVar.getContext() == null) {
            return 0;
        }
        try {
            i = st(reVar, reVar.st());
        } catch (Throwable th) {
            sl.g().st(th, "redirectSavePathIfPossible");
            i = 4;
        }
        reVar.st(i);
        if (i == 0) {
            reVar.st(new com.byazt.gnh.st());
        }
        if (!reVar.px()) {
            reVar.st(new com.byazt.gnh.ix());
        }
        int st = com.byazt.hx.k.v().st(reVar);
        com.byazt.js.ix st2 = st(ebVar, st);
        com.byazt.bgu.re.st().st(st2);
        st2.mi(st);
        st2.dm(System.currentTimeMillis());
        st2.lg(0L);
        com.byazt.ytr.st st3 = com.byazt.ytr.st.st(reVar.o());
        if (!st(reVar, st3, st) && ebVar.ix.isShowToast()) {
            String startToast = ebVar.ix.getStartToast();
            if (TextUtils.isEmpty(startToast)) {
                startToast = st3.l("download_start_toast_text");
            }
            if (TextUtils.isEmpty(startToast)) {
                startToast = z ? "已开始下载，可在\"我的\"里查看管理" : "已开始下载";
            }
            sl.l().st(2, reVar.getContext(), ebVar.ix, startToast, null, 0);
        }
        return st;
    }

    private static com.byazt.js.ix st(com.byazt.bgu.eb ebVar, int i) {
        com.byazt.js.ix ixVar = new com.byazt.js.ix(ebVar.ix, ebVar.l, ebVar.k, i);
        boolean z = true;
        if (com.byazt.ytr.st.st(i).st("download_event_opt", 1) > 1) {
            try {
                String packageName = ebVar.ix.getPackageName();
                if (!TextUtils.isEmpty(packageName)) {
                    if (sl.getContext().getPackageManager().getPackageInfo(packageName, 0) == null) {
                        z = false;
                    }
                    ixVar.dm(z);
                }
            } catch (Throwable unused) {
            }
        }
        return ixVar;
    }

    private static boolean st(com.byazt.hx.re reVar, @NonNull com.byazt.ytr.st stVar, int i) {
        String optString;
        JSONArray eb = stVar.eb("ah_plans");
        if (eb != null && eb.length() != 0) {
            int length = eb.length();
            JSONObject jSONObject = null;
            for (int i2 = 0; i2 < length; i2++) {
                JSONObject optJSONObject = eb.optJSONObject(i2);
                if (optJSONObject != null && ((optString = optJSONObject.optString("type")) == "plan_c" || com.byazt.ho.st.st(optJSONObject))) {
                    optString.hashCode();
                    switch (optString) {
                        case "plan_a":
                        case "plan_b":
                        case "plan_e":
                        case "plan_f":
                            if (com.byazt.hx.ix.st(optJSONObject, stVar).ix == 0) {
                                break;
                            } else {
                                break;
                            }
                        case "plan_c":
                            jSONObject = optJSONObject;
                            break;
                        case "plan_g":
                            if (com.byazt.hx.ix.ix(optJSONObject, stVar).ix == 0) {
                                break;
                            } else {
                                break;
                            }
                    }
                }
            }
            if (jSONObject != null && jSONObject.optInt("show_unknown_source_on_startup") == 1) {
                return com.byazt.hx.ix.st(com.byazt.juy.l.zw(), (Intent) null, jSONObject, i, new com.byazt.hx.st());
            }
        }
        return false;
    }

    public static String st(DownloadInfo downloadInfo) {
        if (downloadInfo == null) {
            return null;
        }
        try {
            String extra = downloadInfo.getExtra();
            if (!TextUtils.isEmpty(extra)) {
                return new JSONObject(extra).optString("notification_jump_url", null);
            }
        } catch (Exception e) {
            com.byazt.hd.ax.st(e);
        }
        return null;
    }

    private static int st(com.byazt.hx.re reVar, String str) {
        com.byazt.ytr.st st = com.byazt.ytr.st.st(reVar.o());
        JSONObject k = st.k("download_dir");
        if (k == null || TextUtils.isEmpty(k.optString("dir_name"))) {
            return -1;
        }
        String ix = reVar.ix();
        String yq = reVar.yq();
        if (TextUtils.isEmpty(yq)) {
            yq = com.byazt.hx.l.st(str, ix, reVar.sl(), true);
        }
        if (yq.length() > 255) {
            yq = yq.substring(yq.length() - 255);
        }
        if (TextUtils.isEmpty(ix)) {
            ix = yq;
        }
        String l = reVar.l();
        if (TextUtils.isEmpty(l)) {
            l = com.byazt.hx.l.ix();
        }
        String str2 = l + File.separator + com.byazt.hx.l.st(ix, st);
        DownloadInfo st2 = com.byazt.hx.k.v().st(reVar.getContext(), str);
        if (st2 != null && st2.isSavePathRedirected()) {
            reVar.l(st2.getSavePath());
            try {
                reVar.st(new JSONObject(st2.getDownloadSettingString()));
            } catch (Throwable unused) {
            }
            return 0;
        }
        if (st2 != null || !AdBaseConstants.MIME_APK.equalsIgnoreCase(com.byazt.hx.k.v().st(yq, reVar.sl()))) {
            return st2 != null ? 8 : 9;
        }
        int st3 = com.byazt.hx.ix.st(st);
        if (st3 == 0) {
            reVar.l(str2);
        }
        return st3;
    }
}
