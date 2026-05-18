package com.byazt.jl;

import android.content.Context;
import com.byazt.leu.BaseException;
import com.byazt.yon.DownloadInfo;
import com.tencent.smtt.sdk.TbsListener;

@com.byazt.od.st(st = {0, 1, TbsListener.ErrorCode.HOST_CONTEXT_IS_NULL, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ix extends com.byazt.bgw.k {
    public String eb;
    public int ix;
    public String k;
    public String l;
    public com.byazt.nmb.st mi;
    public String re;
    public Context st;

    public ix(Context context, int i, String str, String str2, String str3, String str4) {
        if (context != null) {
            this.st = context.getApplicationContext();
        } else {
            this.st = com.byazt.juy.l.zw();
        }
        this.ix = i;
        this.l = str;
        this.k = str2;
        this.eb = str3;
        this.re = str4;
    }

    @Override // com.byazt.bgw.k, com.byazt.bgw.AbsDownloadListener, com.byazt.bgw.IDownloadListener
    public void onFailed(DownloadInfo downloadInfo, BaseException baseException) {
        if (downloadInfo == null || this.st == null || !downloadInfo.canShowNotification() || downloadInfo.isAutoInstallWithoutNotification()) {
            return;
        }
        super.onFailed(downloadInfo, baseException);
    }

    @Override // com.byazt.bgw.k, com.byazt.bgw.AbsDownloadListener, com.byazt.bgw.IDownloadListener
    public void onPause(DownloadInfo downloadInfo) {
        if (downloadInfo == null || downloadInfo.isAutoInstallWithoutNotification()) {
            return;
        }
        super.onPause(downloadInfo);
    }

    @Override // com.byazt.bgw.k, com.byazt.bgw.AbsDownloadListener, com.byazt.bgw.IDownloadListener
    public void onPrepare(DownloadInfo downloadInfo) {
        if (downloadInfo == null || downloadInfo.isAutoInstallWithoutNotification()) {
            return;
        }
        super.onPrepare(downloadInfo);
    }

    @Override // com.byazt.bgw.k, com.byazt.bgw.AbsDownloadListener, com.byazt.bgw.IDownloadListener
    public void onProgress(DownloadInfo downloadInfo) {
        if (downloadInfo == null || downloadInfo.isAutoInstallWithoutNotification()) {
            return;
        }
        super.onProgress(downloadInfo);
    }

    @Override // com.byazt.bgw.k, com.byazt.bgw.AbsDownloadListener, com.byazt.bgw.IDownloadListener
    public void onStart(DownloadInfo downloadInfo) {
        if (downloadInfo == null || downloadInfo.isAutoInstallWithoutNotification()) {
            return;
        }
        super.onStart(downloadInfo);
    }

    @Override // com.byazt.bgw.k, com.byazt.bgw.AbsDownloadListener, com.byazt.bgw.IDownloadListener
    public void onSuccessed(DownloadInfo downloadInfo) {
        if (downloadInfo == null || this.st == null) {
            return;
        }
        if (downloadInfo.canShowNotification() && (!downloadInfo.isAutoInstallWithoutNotification() || !downloadInfo.isAutoInstall())) {
            super.onSuccessed(downloadInfo);
        }
        if (downloadInfo.isAutoInstall()) {
            com.byazt.ho.ix.st(downloadInfo);
        }
    }

    @Override // com.byazt.bgw.k
    public com.byazt.nmb.st st() {
        Context context;
        com.byazt.nmb.st stVar = this.mi;
        return (stVar != null || (context = this.st) == null) ? stVar : new st(context, this.ix, this.l, this.k, this.eb, this.re);
    }

    public ix(com.byazt.nmb.st stVar) {
        this.st = com.byazt.juy.l.zw();
        this.mi = stVar;
    }
}
