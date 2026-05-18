package com.byazt.lt;

import android.os.Build;
import androidx.annotation.NonNull;
import com.byazt.bgu.eb;
import com.byazt.bgu.lg;
import com.byazt.bgu.re;
import com.byazt.cvx.t;
import com.byazt.gf.AdDownloadModel;
import com.byazt.hd.ax;
import com.byazt.jl.k;
import com.byazt.leu.BaseException;
import com.byazt.lkz.l;
import com.byazt.qjk.DownloadController;
import com.byazt.qjk.DownloadEventConfig;
import com.byazt.qjk.DownloadModel;
import com.byazt.yon.DownloadInfo;
import com.byazt.yyx.sl;
import com.hihonor.adsdk.base.g.j.e.a;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 74, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st {

    @com.byazt.od.st(st = {0, 1, 74, 230})
    /* renamed from: com.byazt.lt.st$st, reason: collision with other inner class name */
    public static class C0211st {
        public static st st = new st();
    }

    public static st st() {
        return C0211st.st;
    }

    public void ix(long j, int i) {
        st(j, i, (DownloadInfo) null);
    }

    private st() {
    }

    public void ix(DownloadInfo downloadInfo, BaseException baseException) {
        if (downloadInfo == null) {
            return;
        }
        com.byazt.js.ix st = re.st().st(downloadInfo);
        if (st == null) {
            com.byazt.uzz.l.st().st("sendDownloadFailedEvent nativeModel null");
            return;
        }
        if (st.l.get()) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            com.byazt.cvx.re.l(downloadInfo, jSONObject);
            com.byazt.mk.st.st(jSONObject, downloadInfo);
            if (baseException != null) {
                jSONObject.putOpt("fail_status", Integer.valueOf(baseException.getErrorCode()));
                jSONObject.putOpt("fail_msg", baseException.getErrorMessage());
                st.k(baseException.getErrorCode());
                st.st(baseException.getErrorMessage());
            }
            st.c();
            jSONObject.put("download_failed_times", st.x());
            if (downloadInfo.getTotalBytes() > 0) {
                jSONObject.put("download_percent", downloadInfo.getCurBytes() / downloadInfo.getTotalBytes());
            }
            jSONObject.put("has_send_download_failed_finally", st.k.get() ? 1 : 2);
            com.byazt.cvx.re.st(st, jSONObject);
            jSONObject.put("is_update_download", st.ja() ? 1 : 2);
        } catch (JSONException e) {
            ax.st(e);
        }
        st(st.m(), "download_failed", jSONObject, st);
        lg.st().st(st);
    }

    public void st(long j, int i) {
        eb eb = re.st().eb(j);
        if (eb.x()) {
            com.byazt.uzz.l.st().st("sendClickEvent ModelBox notValid");
            return;
        }
        if (eb.l.isEnableClickEvent()) {
            int i2 = 1;
            DownloadEventConfig downloadEventConfig = eb.l;
            String clickItemTag = i == 1 ? downloadEventConfig.getClickItemTag() : downloadEventConfig.getClickButtonTag();
            String st = t.st(eb.l.getClickLabel(), "click");
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.putOpt("download_click_type", Integer.valueOf(i));
                jSONObject.putOpt("permission_notification", Integer.valueOf(k.st() ? 1 : 2));
                if (!com.byazt.eox.re.l(sl.getContext())) {
                    i2 = 2;
                }
                jSONObject.putOpt("network_available", Integer.valueOf(i2));
            } catch (JSONException e) {
                ax.st(e);
            }
            st(clickItemTag, st, jSONObject, eb);
            if (!"click".equals(st) || eb.ix == null) {
                return;
            }
            l.st().st(j, eb.ix.getLogExtra());
        }
    }

    public void st(long j, int i, DownloadInfo downloadInfo) {
        String st;
        eb eb = re.st().eb(j);
        if (eb.x()) {
            com.byazt.uzz.l.st().st("sendEvent ModelBox notValid");
            return;
        }
        JSONObject jSONObject = new JSONObject();
        t.st(jSONObject, "download_scene", Integer.valueOf(eb.g()));
        if (i == 1) {
            st = t.st(eb.l.getStorageDenyLabel(), "storage_deny");
        } else if (i == 2) {
            st = t.st(eb.l.getClickStartLabel(), "click_start");
            com.byazt.cvx.re.st(downloadInfo, jSONObject);
        } else if (i == 3) {
            st = t.st(eb.l.getClickPauseLabel(), "click_pause");
            com.byazt.cvx.re.ix(downloadInfo, jSONObject);
        } else if (i == 4) {
            st = t.st(eb.l.getClickContinueLabel(), "click_continue");
            com.byazt.cvx.re.l(downloadInfo, jSONObject);
        } else if (i != 5) {
            st = null;
        } else {
            if (downloadInfo != null) {
                try {
                    com.byazt.cvx.re.st(jSONObject, downloadInfo.getId());
                    com.byazt.mk.st.ix(jSONObject, downloadInfo);
                } catch (Throwable unused) {
                }
            }
            st = t.st(eb.l.getClickInstallLabel(), "click_install");
        }
        st(null, st, jSONObject, 0L, 1, eb);
    }

    public void ix(String str, long j) {
        com.byazt.js.ix k = re.st().k(j);
        if (k != null) {
            ix(str, k);
        } else {
            ix(str, re.st().eb(j));
        }
    }

    public void ix(String str, com.byazt.js.st stVar) {
        st((String) null, str, stVar);
    }

    public void ix(String str, JSONObject jSONObject, com.byazt.js.st stVar) {
        st((String) null, str, jSONObject, stVar);
    }

    public void st(String str, int i, eb ebVar) {
        st(null, str, null, i, 0, ebVar);
    }

    public void st(long j, boolean z, int i) {
        eb eb = re.st().eb(j);
        if (eb.x()) {
            com.byazt.uzz.l.st().st("sendQuickAppEvent ModelBox notValid");
            return;
        }
        if (eb.ix.getQuickAppModel() == null) {
            return;
        }
        DownloadModel downloadModel = eb.ix;
        if (downloadModel instanceof AdDownloadModel) {
            ((AdDownloadModel) downloadModel).setFunnelType(3);
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("download_click_type", Integer.valueOf(i));
        } catch (JSONException e) {
            ax.st(e);
        }
        ix(z ? "deeplink_quickapp_success" : "deeplink_quickapp_failed", jSONObject, eb);
    }

    public void st(long j, BaseException baseException) {
        eb eb = re.st().eb(j);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("download_time", 0);
            if (baseException != null) {
                jSONObject.putOpt("fail_status", Integer.valueOf(baseException.getErrorCode()));
                jSONObject.putOpt("fail_msg", baseException.getErrorMessage());
            }
        } catch (JSONException e) {
            ax.st(e);
        }
        ix("download_failed", jSONObject, eb);
    }

    public void st(DownloadInfo downloadInfo) {
        com.byazt.js.ix st = re.st().st(downloadInfo);
        if (st == null) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            com.byazt.cvx.re.l(downloadInfo, jSONObject);
            st.st(System.currentTimeMillis());
            st(st.m(), "download_resume", jSONObject, st);
            lg.st().st(st);
        } catch (Throwable th) {
            ax.st(th);
        }
    }

    public void st(JSONObject jSONObject, @NonNull com.byazt.js.ix ixVar) {
        st(ixVar.m(), "install_finish", jSONObject, ixVar);
    }

    public void st(DownloadInfo downloadInfo, BaseException baseException) {
        com.byazt.js.ix st;
        if (downloadInfo == null || (st = re.st().st(downloadInfo)) == null || st.l.get()) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            com.byazt.mk.st.st(jSONObject, downloadInfo);
            jSONObject.putOpt("fail_status", Integer.valueOf(st.wy()));
            jSONObject.putOpt("fail_msg", st.mp());
            jSONObject.put("download_failed_times", st.x());
            if (downloadInfo.getTotalBytes() > 0) {
                jSONObject.put("download_percent", downloadInfo.getCurBytes() / downloadInfo.getTotalBytes());
            }
            jSONObject.put("download_status", downloadInfo.getRealStatus());
            long currentTimeMillis = System.currentTimeMillis();
            if (st.vr() > 0) {
                jSONObject.put("time_from_start_download", currentTimeMillis - st.vr());
            }
            if (st.qj() > 0) {
                jSONObject.put("time_from_download_resume", currentTimeMillis - st.qj());
            }
            jSONObject.put("is_update_download", st.ja() ? 1 : 2);
            jSONObject.put("can_show_notification", k.st() ? 1 : 2);
            jSONObject.put("has_send_download_failed_finally", st.k.get() ? 1 : 2);
        } catch (JSONException e) {
            ax.st(e);
        }
        st(st.m(), "download_cancel", jSONObject, st);
    }

    public void st(String str, long j) {
        st(str, (JSONObject) null, j);
    }

    public void st(String str, com.byazt.js.st stVar) {
        st(str, (JSONObject) null, stVar);
    }

    public void st(String str, JSONObject jSONObject, long j) {
        com.byazt.js.st k = re.st().k(j);
        if (k != null) {
            st(str, jSONObject, k);
            return;
        }
        eb eb = re.st().eb(j);
        if (eb.x()) {
            com.byazt.uzz.l.st().st("sendUnityEvent ModelBox notValid");
        } else {
            st(str, jSONObject, eb);
        }
    }

    public void st(String str, JSONObject jSONObject, com.byazt.js.st stVar) {
        JSONObject jSONObject2 = new JSONObject();
        t.st(jSONObject2, "unity_label", str);
        st("embeded_ad", "ttdownloader_unity", t.st(jSONObject, jSONObject2), stVar);
    }

    public void st(String str, @NonNull DownloadModel downloadModel, @NonNull DownloadEventConfig downloadEventConfig, @NonNull DownloadController downloadController) {
        ix(str, new eb(downloadModel.getId(), downloadModel, downloadEventConfig, downloadController));
    }

    public void st(String str, String str2, com.byazt.js.st stVar) {
        st(str, str2, (JSONObject) null, stVar);
    }

    public void st(String str, String str2, JSONObject jSONObject, com.byazt.js.st stVar) {
        st(str, str2, jSONObject, 0L, 0, stVar);
    }

    private void st(String str, String str2, JSONObject jSONObject, long j, int i, com.byazt.js.st stVar) {
        if (stVar == null) {
            com.byazt.uzz.l.st().st("onEvent data null");
            return;
        }
        if ((stVar instanceof eb) && ((eb) stVar).x()) {
            com.byazt.uzz.l.st().st("onEvent ModelBox notValid");
            return;
        }
        try {
            l.st l = new l.st().st(t.st(str, stVar.m(), "embeded_ad")).ix(str2).ix(stVar.l()).st(stVar.ix()).l(stVar.k());
            if (j <= 0) {
                j = stVar.sl();
            }
            l.st st = l.ix(j).k(stVar.lg()).st(stVar.ax()).st(t.st(st(stVar), jSONObject)).ix(stVar.v()).st(stVar.ek());
            if (i <= 0) {
                i = 2;
            }
            st(st.st(i).st(stVar.t()).st());
        } catch (Exception e) {
            com.byazt.uzz.l.st().st(e, "onEvent");
        }
    }

    private JSONObject st(com.byazt.js.st stVar) {
        JSONObject jSONObject = new JSONObject();
        try {
            t.st(stVar.mi(), jSONObject);
            t.st(stVar.e(), jSONObject);
            jSONObject.putOpt("download_url", stVar.st());
            jSONObject.putOpt("package_name", stVar.eb());
            jSONObject.putOpt("android_int", Integer.valueOf(Build.VERSION.SDK_INT));
            jSONObject.putOpt("rom_name", com.byazt.ho.eb.dm());
            jSONObject.putOpt(a.k, com.byazt.ho.eb.lg());
            jSONObject.putOpt("ttdownloader", 1);
            jSONObject.putOpt("funnel_type", Integer.valueOf(stVar.dm()));
            if (stVar.dm() == 2) {
                com.byazt.cvx.re.ix(jSONObject, stVar);
            }
            if (com.byazt.ho.eb.e()) {
                com.byazt.cvx.re.st(jSONObject);
            }
        } catch (Exception e) {
            sl.g().st(e, "getBaseJson");
        }
        return jSONObject;
    }

    private void st(com.byazt.lkz.l lVar) {
        if (sl.st() == null) {
            return;
        }
        if (lVar.t()) {
            sl.st().st(lVar);
        } else {
            sl.st().ix(lVar);
        }
    }
}
