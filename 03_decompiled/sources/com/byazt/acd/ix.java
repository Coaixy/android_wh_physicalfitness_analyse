package com.byazt.acd;

import com.byazt.bgu.re;
import com.byazt.gxl.m;
import com.byazt.gxl.v;
import com.byazt.yon.DownloadInfo;

@com.byazt.od.st(st = {0, 1, 1214, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class ix implements v {
    @Override // com.byazt.gxl.v
    public void st(DownloadInfo downloadInfo, m mVar) {
        com.byazt.js.ix st;
        if (downloadInfo != null && (st = re.st().st(downloadInfo)) != null) {
            downloadInfo.setLinkMode(st.zw());
        }
        if (mVar != null) {
            mVar.st();
        }
    }
}
