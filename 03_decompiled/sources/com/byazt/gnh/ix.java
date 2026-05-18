package com.byazt.gnh;

import android.content.pm.PackageInfo;
import com.byazt.bgw.t;
import com.byazt.leu.BaseException;
import com.byazt.yon.DownloadInfo;
import com.byazt.yyx.sl;

@com.byazt.od.st(st = {0, 1, 1007, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class ix implements t {
    @Override // com.byazt.bgw.t
    public boolean ix(DownloadInfo downloadInfo) {
        return downloadInfo != null && com.byazt.cvx.eb.ix() && downloadInfo.getPackageInfo() == null;
    }

    @Override // com.byazt.bgw.t
    public void st(DownloadInfo downloadInfo) throws BaseException {
        PackageInfo st = com.byazt.hx.l.st(sl.getContext(), downloadInfo, downloadInfo.getSavePath(), downloadInfo.getName());
        if (st != null) {
            downloadInfo.setAppVersionCode(st.versionCode);
        }
    }
}
