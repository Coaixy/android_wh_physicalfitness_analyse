package com.byazt.gnh;

import com.byazt.cvx.t;
import com.byazt.juy.Downloader;
import com.byazt.yon.DownloadInfo;
import com.byazt.yyx.sl;
import com.tencent.smtt.sdk.TbsListener;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 1007, TbsListener.ErrorCode.DOWNLOAD_REDIRECT_EMPTY})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class eb implements com.byazt.eid.l {
    @Override // com.byazt.eid.l
    public void ix(int i, String str, JSONObject jSONObject) {
        com.byazt.js.ix st;
        DownloadInfo downloadInfo = Downloader.getInstance(sl.getContext()).getDownloadInfo(i);
        if (downloadInfo == null || (st = com.byazt.bgu.re.st().st(downloadInfo)) == null) {
            return;
        }
        com.byazt.lt.st.st().st(str, jSONObject, st);
    }

    @Override // com.byazt.eid.l
    public void st(int i, String str, JSONObject jSONObject) {
        com.byazt.js.ix st;
        DownloadInfo downloadInfo = Downloader.getInstance(sl.getContext()).getDownloadInfo(i);
        if (downloadInfo == null || (st = com.byazt.bgu.re.st().st(downloadInfo)) == null) {
            return;
        }
        if ("install_view_result".equals(str)) {
            jSONObject = t.st(jSONObject);
            com.byazt.mk.st.st(jSONObject, downloadInfo);
            t.st(jSONObject, "model_id", Long.valueOf(st.ix()));
        }
        com.byazt.lt.st.st().ix(str, jSONObject, st);
    }
}
