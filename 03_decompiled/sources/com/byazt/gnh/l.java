package com.byazt.gnh;

import com.byazt.bgw.t;
import com.byazt.leu.BaseException;
import com.byazt.suh.ax;
import com.byazt.wmm.AdBaseConstants;
import com.byazt.yon.DownloadInfo;
import com.byazt.yyx.sl;
import com.huawei.hms.ads.dynamicloader.b;
import java.io.File;

@com.byazt.od.st(st = {0, 1, 1007, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class l implements t {
    @Override // com.byazt.bgw.t
    public boolean ix(DownloadInfo downloadInfo) {
        if (downloadInfo != null) {
            return com.byazt.lfu.ix.st(com.byazt.ytr.st.st(downloadInfo.getId()), downloadInfo.getMimeType());
        }
        return false;
    }

    @Override // com.byazt.bgw.t
    public void st(DownloadInfo downloadInfo) throws BaseException {
        ax v = sl.v();
        if (downloadInfo == null || v == null) {
            return;
        }
        File st = st(downloadInfo.getPackageName(), downloadInfo.getTargetFilePath());
        com.byazt.js.ix st2 = com.byazt.bgu.re.st().st(downloadInfo);
        if (st2 != null) {
            com.byazt.cvx.t.st(st2.mi());
        }
        downloadInfo.setMimeType(AdBaseConstants.MIME_APK);
        downloadInfo.setName(st.getName());
        downloadInfo.setMd5(null);
    }

    private File st(String str, String str2) {
        File file = new File(str2);
        String name = file.getName();
        int lastIndexOf = name.lastIndexOf(46);
        if (lastIndexOf > 0) {
            str = name.substring(0, lastIndexOf);
        }
        return new File(file.getParent(), str + b.b);
    }
}
