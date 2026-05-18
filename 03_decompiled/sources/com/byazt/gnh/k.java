package com.byazt.gnh;

import androidx.annotation.WorkerThread;
import com.byazt.bgu.lg;
import com.byazt.bgw.v;
import com.byazt.cvx.t;
import com.byazt.hd.ax;
import com.byazt.juy.Downloader;
import com.byazt.yon.DownloadInfo;
import com.byazt.yyx.sl;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 1007, 44})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class k implements com.byazt.gxl.dm, v {
    @Override // com.byazt.gxl.dm
    public void st(DownloadInfo downloadInfo, boolean z) {
        if (downloadInfo == null) {
            return;
        }
        st(downloadInfo, downloadInfo.getRealStatus(), z);
    }

    @WorkerThread
    public void st(DownloadInfo downloadInfo, int i, boolean z) {
        com.byazt.bgu.re.st().ix();
        com.byazt.js.ix st = com.byazt.bgu.re.st().st(downloadInfo);
        if (st == null) {
            return;
        }
        try {
            if (z) {
                st.l(downloadInfo.getFailedResumeCount());
            } else if (st.ab() == -1) {
                return;
            } else {
                st.l(-1);
            }
            lg.st().st(st);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("download_id", downloadInfo.getId());
            jSONObject.put("name", downloadInfo.getName());
            jSONObject.put("url", downloadInfo.getUrl());
            jSONObject.put("download_time", downloadInfo.getDownloadTime());
            jSONObject.put("download_status", i);
            jSONObject.put("cur_bytes", downloadInfo.getCurBytes());
            jSONObject.put("total_bytes", downloadInfo.getTotalBytes());
            int i2 = 1;
            jSONObject.put("only_wifi", downloadInfo.isOnlyWifi() ? 1 : 0);
            jSONObject.put("chunk_count", downloadInfo.getChunkCount());
            if (!z) {
                i2 = 2;
            }
            jSONObject.put("launch_resumed", i2);
            jSONObject.put("failed_resume_count", downloadInfo.getFailedResumeCount());
            com.byazt.lt.st.st().st("embeded_ad", "download_uncompleted", jSONObject, st);
        } catch (Throwable th) {
            ax.st(th);
        }
    }

    @Override // com.byazt.bgw.v
    public void st() {
        com.byazt.mk.eb.st().st(new Runnable() { // from class: com.byazt.gnh.k.1
            @Override // java.lang.Runnable
            public void run() {
                DownloadInfo downloadInfo;
                int spIntVal;
                com.byazt.bgu.re.st().ix();
                for (com.byazt.js.ix ixVar : com.byazt.bgu.re.st().l().values()) {
                    int q = ixVar.q();
                    if (q != 0) {
                        com.byazt.ytr.st st = com.byazt.ytr.st.st(q);
                        if (st.ix("notification_opt_2") == 1 && (downloadInfo = Downloader.getInstance(sl.getContext()).getDownloadInfo(q)) != null) {
                            if (t.ix(ixVar) && !t.l(ixVar.eb())) {
                                int spIntVal2 = downloadInfo.getSpIntVal("restart_notify_open_app_count");
                                if (spIntVal2 < st.st("noti_open_restart_times", 1)) {
                                    dm.st().eb(ixVar);
                                    downloadInfo.setSpValue("restart_notify_open_app_count", String.valueOf(spIntVal2 + 1));
                                }
                            } else if (downloadInfo.getRealStatus() == -2) {
                                int spIntVal3 = downloadInfo.getSpIntVal("restart_notify_continue_count");
                                if (spIntVal3 < st.st("noti_continue_restart_times", 1)) {
                                    dm.st().st(ixVar);
                                    downloadInfo.setSpValue("restart_notify_continue_count", String.valueOf(spIntVal3 + 1));
                                }
                            } else if (downloadInfo.getRealStatus() == -3 && com.byazt.eox.re.l(downloadInfo) && !t.ix(ixVar) && (spIntVal = downloadInfo.getSpIntVal("restart_notify_install_count")) < st.st("noti_install_restart_times", 1)) {
                                dm.st().l(ixVar);
                                downloadInfo.setSpValue("restart_notify_install_count", String.valueOf(spIntVal + 1));
                            }
                        }
                    }
                }
            }
        }, 5000L);
    }
}
