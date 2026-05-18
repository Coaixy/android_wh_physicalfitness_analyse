package com.byazt.ho;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.text.TextUtils;
import com.byazt.bgw.dw;
import com.byazt.hd.ax;
import com.byazt.juy.Downloader;
import com.byazt.wmm.AdBaseConstants;
import com.byazt.yon.DownloadInfo;
import java.io.File;

@com.byazt.od.st(st = {0, 1, 296, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class ix {
    private static void ix(final DownloadInfo downloadInfo) {
        final Context zw = com.byazt.juy.l.zw();
        final int st = (((!downloadInfo.isAutoResumed() || downloadInfo.isShowNotificationForNetworkResumed()) && !com.byazt.hx.l.ix(downloadInfo.getExtra()) && !TextUtils.isEmpty(downloadInfo.getMimeType()) && downloadInfo.getMimeType().equals(AdBaseConstants.MIME_APK)) || com.byazt.ytr.st.st(downloadInfo.getId()).st("auto_install_when_resume", 0) == 1) ? com.byazt.hx.l.st(zw, downloadInfo.getId(), false) : 2;
        com.byazt.juy.l.sl().execute(new Runnable() { // from class: com.byazt.ho.ix.1
            @Override // java.lang.Runnable
            public void run() {
                com.byazt.gxl.eb l = com.byazt.hx.k.v().l();
                dw downloadNotificationEventListener = Downloader.getInstance(zw).getDownloadNotificationEventListener(downloadInfo.getId());
                if (l == null && downloadNotificationEventListener == null) {
                    return;
                }
                File file = new File(downloadInfo.getSavePath(), downloadInfo.getName());
                if (file.exists()) {
                    try {
                        PackageInfo st2 = com.byazt.hx.l.st(downloadInfo, file);
                        if (st2 != null) {
                            String packageName = (st == 1 || TextUtils.isEmpty(downloadInfo.getPackageName())) ? st2.packageName : downloadInfo.getPackageName();
                            if (l != null) {
                                l.st(downloadInfo.getId(), 1, packageName, -3, downloadInfo.getDownloadTime());
                            }
                            if (downloadNotificationEventListener != null) {
                                downloadNotificationEventListener.st(1, downloadInfo, packageName, "");
                            }
                        }
                    } catch (Exception e) {
                        ax.st(e);
                    }
                }
            }
        });
    }

    public static void st(DownloadInfo downloadInfo) {
        ix(downloadInfo);
    }
}
