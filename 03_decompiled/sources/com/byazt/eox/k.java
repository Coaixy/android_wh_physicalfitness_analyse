package com.byazt.eox;

import com.byazt.yon.DownloadInfo;

@com.byazt.od.st(st = {0, 1, 295, 44})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class k {
    public static boolean ix(DownloadInfo downloadInfo) {
        return downloadInfo != null && com.byazt.ytr.st.st(downloadInfo.getId()).ix("optimize_save_path") == 1;
    }

    public static boolean st(DownloadInfo downloadInfo) {
        return downloadInfo != null && com.byazt.ytr.st.st(downloadInfo.getId()).ix("optimize_head_request") == 1;
    }
}
