package com.byazt.mk;

import android.os.Environment;
import android.os.Handler;
import android.os.Looper;
import androidx.annotation.NonNull;
import com.byazt.cvx.t;
import com.byazt.cvx.v;
import com.byazt.leu.BaseException;
import com.byazt.qjk.DownloadModel;
import com.byazt.yah.st;
import com.byazt.yon.DownloadInfo;
import com.byazt.yyx.sl;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 58, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class l implements com.byazt.gxl.lg {
    public static String st = "l";
    public Handler ix = new Handler(Looper.getMainLooper());

    @Override // com.byazt.gxl.lg
    public void st(DownloadInfo downloadInfo, BaseException baseException, int i) {
        BaseException baseException2;
        final DownloadModel st2;
        if (downloadInfo == null) {
            return;
        }
        if (i == -1 && baseException != null) {
            JSONObject jSONObject = new JSONObject();
            com.byazt.cvx.re.l(downloadInfo, jSONObject);
            st.st(jSONObject, downloadInfo);
            v.st("download_failed", jSONObject.toString());
        }
        com.byazt.js.ix st3 = com.byazt.bgu.re.st().st(downloadInfo);
        if (st3 == null) {
            return;
        }
        try {
            if (i != -1) {
                if (i == -3) {
                    st.st(downloadInfo, st3);
                    return;
                }
                if (i == 2001) {
                    st.st().st(downloadInfo, st3, 2001);
                    return;
                } else {
                    if (i == 11) {
                        st.st().st(downloadInfo, st3, 2000);
                        if (st3.jz()) {
                            return;
                        }
                        st(downloadInfo, st3);
                        return;
                    }
                    return;
                }
            }
            if (baseException != null) {
                if (com.byazt.ytr.st.st(downloadInfo.getId()).st("toast_without_network", 0) == 1 && baseException.getErrorCode() == 1049) {
                    this.ix.post(new Runnable() { // from class: com.byazt.mk.l.1
                        @Override // java.lang.Runnable
                        public void run() {
                            sl.l().st(5, sl.getContext(), null, "无网络，请检查网络设置", null, 0);
                        }
                    });
                }
                if (com.byazt.eox.re.dm(baseException)) {
                    if (sl.t() != null) {
                        sl.t();
                        st3.ix();
                    }
                    com.byazt.lt.st.st().st("download_failed_for_space", st3);
                    if (!st3.rt()) {
                        com.byazt.lt.st.st().st("download_can_restart", st3);
                        st(downloadInfo);
                    }
                    if ((sl.t() == null || !sl.t().l()) && (st2 = com.byazt.bgu.re.st().st(st3.ix())) != null && st2.isShowToast()) {
                        final com.byazt.ytr.st st4 = com.byazt.ytr.st.st(downloadInfo.getId());
                        if (st4.st("show_no_enough_space_toast", 0) == 1) {
                            this.ix.post(new Runnable() { // from class: com.byazt.mk.l.2
                                @Override // java.lang.Runnable
                                public void run() {
                                    sl.l().st(2, sl.getContext(), st2, st4.st("no_enough_space_toast_text", "您的存储空间不足，请清理后再试"), null, 0);
                                }
                            });
                        }
                    }
                }
                baseException2 = new BaseException(baseException.getErrorCode(), t.st(baseException.getMessage(), sl.lg().optInt("exception_msg_length", 500)));
            } else {
                baseException2 = null;
            }
            com.byazt.lt.st.st().ix(downloadInfo, baseException2);
            dm.st().st(downloadInfo, baseException, "");
        } catch (Exception e) {
            sl.g().st(e, "onAppDownloadMonitorSend");
        }
    }

    private void st(final DownloadInfo downloadInfo, final com.byazt.js.ix ixVar) {
        final long st2 = t.st(Environment.getDataDirectory(), -1L);
        long min = Math.min(524288000L, t.st(Environment.getDataDirectory()) / 10);
        final long totalBytes = downloadInfo.getTotalBytes();
        final double d = (totalBytes * 2.5d) + min;
        if (st2 > -1 && totalBytes > -1) {
            double d2 = st2;
            if (d2 < d && d - d2 > com.byazt.yyx.k.ix()) {
                com.byazt.yyx.k.st(downloadInfo.getId());
            }
        }
        com.byazt.yah.st.st().st(new st.InterfaceC0315st() { // from class: com.byazt.mk.l.3
            @Override // com.byazt.yah.st.InterfaceC0315st
            public void ix() {
                if (t.ix(ixVar)) {
                    com.byazt.yah.st.st().ix(this);
                    return;
                }
                long j = st2;
                if (j <= -1 || totalBytes <= -1 || j >= d) {
                    return;
                }
                com.byazt.lt.st.st().st("clean_space_install", com.byazt.yyx.k.st("install_no_enough_space"), ixVar);
                if (com.byazt.yyx.k.st(downloadInfo, ((long) d) - st2)) {
                    com.byazt.yah.st.st().ix(this);
                    ixVar.mi(true);
                }
            }

            @Override // com.byazt.yah.st.InterfaceC0315st
            public void l() {
            }
        });
    }

    private void st(@NonNull DownloadInfo downloadInfo) {
        if (com.byazt.cvx.eb.re(downloadInfo.getId())) {
            eb.st().ix(new com.byazt.nwc.ix(downloadInfo));
        }
    }
}
