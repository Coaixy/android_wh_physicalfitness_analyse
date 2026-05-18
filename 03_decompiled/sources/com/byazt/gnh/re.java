package com.byazt.gnh;

import android.content.Context;
import com.byazt.juy.Downloader;
import com.byazt.leu.BaseException;
import com.byazt.wmm.AdBaseConstants;
import com.byazt.yon.DownloadInfo;
import com.byazt.yyx.sl;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 1007, 14})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class re implements com.byazt.gxl.eb {
    public Context st;

    public re(Context context) {
        this.st = context.getApplicationContext();
    }

    @Override // com.byazt.gxl.eb
    public void st(Context context, String str) {
        com.byazt.mk.st.st().st(str);
    }

    @Override // com.byazt.gxl.eb
    public void st(int i, int i2, String str, int i3, long j) {
        DownloadInfo downloadInfo;
        com.byazt.js.ix st;
        Context context = this.st;
        if (context == null || (downloadInfo = Downloader.getInstance(context).getDownloadInfo(i)) == null || downloadInfo.getStatus() == 0 || (st = com.byazt.bgu.re.st().st(downloadInfo)) == null) {
            return;
        }
        if (i2 == 1) {
            com.byazt.mk.st.st(downloadInfo, st);
            if (AdBaseConstants.MIME_APK.equals(downloadInfo.getMimeType())) {
                com.byazt.yyx.st.st().st(downloadInfo, st.ix(), st.sl(), st.eb(), downloadInfo.getTitle(), st.k(), downloadInfo.getTargetFilePath());
                return;
            }
            return;
        }
        if (i2 == 3) {
            com.byazt.lt.st.st().st("download_notification", "download_notification_install", com.byazt.mk.st.ix(new JSONObject(), downloadInfo), st);
            return;
        }
        if (i2 == 5) {
            com.byazt.lt.st.st().st("download_notification", "download_notification_pause", st);
        } else if (i2 == 6) {
            com.byazt.lt.st.st().st("download_notification", "download_notification_continue", st);
        } else {
            if (i2 != 7) {
                return;
            }
            com.byazt.lt.st.st().st("download_notification", "download_notification_click", st);
        }
    }

    @Override // com.byazt.gxl.eb
    public boolean st(int i, boolean z) {
        if (sl.ek() != null) {
            return sl.ek().st(z);
        }
        return false;
    }

    @Override // com.byazt.gxl.eb
    public void st(DownloadInfo downloadInfo) {
        if (downloadInfo == null) {
            return;
        }
        com.byazt.mk.dm.st().st(downloadInfo);
        if (com.byazt.ytr.st.st(downloadInfo.getId()).st("report_download_cancel", 1) == 1) {
            com.byazt.lt.st.st().st(downloadInfo, new BaseException(1012, ""));
        } else {
            com.byazt.lt.st.st().ix(downloadInfo, new BaseException(1012, ""));
        }
    }

    @Override // com.byazt.gxl.eb
    public void st(int i, int i2, String str, String str2, String str3) {
        DownloadInfo downloadInfo;
        Context context = this.st;
        if (context == null || (downloadInfo = Downloader.getInstance(context).getDownloadInfo(i)) == null || downloadInfo.getStatus() != -3) {
            return;
        }
        downloadInfo.setPackageName(str2);
        com.byazt.yyx.ix.st().st(this.st, downloadInfo);
    }

    @Override // com.byazt.gxl.eb
    public boolean st() {
        return com.byazt.yyx.ix.st().ix();
    }
}
