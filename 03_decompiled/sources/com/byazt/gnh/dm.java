package com.byazt.gnh;

import androidx.annotation.NonNull;
import com.byazt.cvx.t;
import com.byazt.juy.Downloader;
import com.byazt.leu.BaseException;
import com.byazt.yon.DownloadInfo;
import com.byazt.yyx.sl;
import com.tencent.smtt.sdk.TbsListener;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 1007, TbsListener.ErrorCode.INCR_UPDATE_EXCEPTION})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class dm {

    @com.byazt.od.st(st = {0, 1, 1007, 109})
    public static class st {
        public static dm st = new dm();
    }

    public void eb(@NonNull com.byazt.js.ix ixVar) {
        st(ixVar, 5L);
    }

    public void ix(com.byazt.js.ix ixVar) {
        if (ixVar == null) {
            return;
        }
        ix(ixVar, com.byazt.ytr.st.st(ixVar.q()).st("noti_continue_delay_secs", 5));
    }

    public void k(@NonNull com.byazt.js.ix ixVar) {
        l(ixVar, com.byazt.ytr.st.st(ixVar.q()).st("noti_install_delay_secs", 5));
    }

    public void l(@NonNull com.byazt.js.ix ixVar) {
        l(ixVar, 5L);
    }

    public void re(@NonNull com.byazt.js.ix ixVar) {
        st(ixVar, com.byazt.ytr.st.st(ixVar.q()).st("noti_open_delay_secs", 5));
    }

    private dm() {
    }

    private void ix(@NonNull final com.byazt.js.ix ixVar, long j) {
        final int q = ixVar.q();
        if (com.byazt.ytr.st.st(q).ix("notification_opt_2") != 1) {
            return;
        }
        st(q);
        com.byazt.mk.eb.st().st(new Runnable() { // from class: com.byazt.gnh.dm.1
            @Override // java.lang.Runnable
            public void run() {
                DownloadInfo downloadInfo = Downloader.getInstance(sl.getContext()).getDownloadInfo(q);
                JSONObject jSONObject = new JSONObject();
                t.st(jSONObject, "ttdownloader_type", (Object) 1);
                com.byazt.cvx.re.l(downloadInfo, jSONObject);
                if (downloadInfo == null || -2 != downloadInfo.getRealStatus() || downloadInfo.isPauseReserveOnWifi()) {
                    t.st(jSONObject, "error_code", (Object) 1001);
                } else {
                    dm.this.st(q, ixVar, jSONObject);
                }
                com.byazt.lt.st.st().ix("download_notification_try_show", jSONObject, ixVar);
            }
        }, j * 1000);
    }

    private void l(@NonNull final com.byazt.js.ix ixVar, long j) {
        final int q = ixVar.q();
        if (com.byazt.ytr.st.st(q).ix("notification_opt_2") != 1) {
            return;
        }
        st(q);
        com.byazt.mk.eb.st().st(new Runnable() { // from class: com.byazt.gnh.dm.2
            @Override // java.lang.Runnable
            public void run() {
                DownloadInfo downloadInfo = Downloader.getInstance(sl.getContext()).getDownloadInfo(q);
                JSONObject jSONObject = new JSONObject();
                t.st(jSONObject, "ttdownloader_type", (Object) 2);
                com.byazt.cvx.re.l(downloadInfo, jSONObject);
                if (t.ix(ixVar)) {
                    t.st(jSONObject, "error_code", (Object) 1002);
                } else {
                    dm.this.st(q, ixVar, jSONObject);
                }
                com.byazt.lt.st.st().ix("download_notification_try_show", jSONObject, ixVar);
            }
        }, j * 1000);
    }

    public static dm st() {
        return st.st;
    }

    public void st(com.byazt.js.ix ixVar) {
        ix(ixVar, 5L);
    }

    public void st(@NonNull final com.byazt.js.ix ixVar, long j) {
        final int q = ixVar.q();
        if (com.byazt.ytr.st.st(q).ix("notification_opt_2") != 1) {
            return;
        }
        st(q);
        com.byazt.mk.eb.st().st(new Runnable() { // from class: com.byazt.gnh.dm.3
            @Override // java.lang.Runnable
            public void run() {
                DownloadInfo downloadInfo = Downloader.getInstance(sl.getContext()).getDownloadInfo(q);
                JSONObject jSONObject = new JSONObject();
                t.st(jSONObject, "ttdownloader_type", (Object) 3);
                com.byazt.cvx.re.l(downloadInfo, jSONObject);
                if (t.l(ixVar.eb())) {
                    t.st(jSONObject, "error_code", (Object) 1003);
                } else {
                    dm.this.st(q, ixVar, jSONObject);
                }
                com.byazt.lt.st.st().ix("download_notification_try_show", jSONObject, ixVar);
            }
        }, j * 1000);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void st(int i, com.byazt.js.ix ixVar, JSONObject jSONObject) {
        if (!com.byazt.jl.k.st()) {
            t.st(jSONObject, "error_code", (Object) 1004);
            return;
        }
        DownloadInfo downloadInfo = Downloader.getInstance(sl.getContext()).getDownloadInfo(i);
        if (downloadInfo == null) {
            t.st(jSONObject, "error_code", (Object) 1005);
            return;
        }
        if (com.byazt.nmb.ix.st().eb(i) != null) {
            com.byazt.nmb.ix.st().re(i);
        }
        com.byazt.jl.st stVar = new com.byazt.jl.st(sl.getContext(), i, downloadInfo.getTitle(), downloadInfo.getSavePath(), downloadInfo.getName(), downloadInfo.getExtra());
        stVar.st(downloadInfo.getCurBytes());
        stVar.ix(downloadInfo.getTotalBytes());
        stVar.st(downloadInfo.getStatus(), null, false, false);
        com.byazt.nmb.ix.st().st(stVar);
        stVar.st((BaseException) null, false);
        com.byazt.lt.st.st().ix("download_notification_show", jSONObject, ixVar);
    }

    public void st(int i) {
        DownloadInfo downloadInfo;
        if (com.byazt.jl.l.st().st(i) != null || (downloadInfo = Downloader.getInstance(sl.getContext()).getDownloadInfo(i)) == null) {
            return;
        }
        com.byazt.jl.l.st().st(i, downloadInfo.getIconUrl());
    }
}
