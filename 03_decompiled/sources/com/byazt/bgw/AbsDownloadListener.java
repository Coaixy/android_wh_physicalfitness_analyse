package com.byazt.bgw;

import com.byazt.leu.BaseException;
import com.byazt.yon.DownloadInfo;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.huawei.openalliance.ad.views.PPSLabelView;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_SET_FORCE_RENDER_MS_GAPS, 1937})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public abstract class AbsDownloadListener implements IDownloadListener {
    public static final String TAG = "AbsDownloadListener";

    @Override // com.byazt.bgw.IDownloadListener
    public void onCanceled(DownloadInfo downloadInfo) {
        if (!com.byazt.vej.st.st() || downloadInfo == null) {
            return;
        }
        com.byazt.vej.st.ix(TAG, " onCanceled -- " + downloadInfo.getName());
    }

    @Override // com.byazt.bgw.IDownloadListener
    public void onFailed(DownloadInfo downloadInfo, BaseException baseException) {
        if (!com.byazt.vej.st.st() || downloadInfo == null) {
            return;
        }
        com.byazt.vej.st.ix(TAG, String.format("onFailed on %s because of : %s", downloadInfo.getName(), baseException != null ? baseException.getErrorMessage() : "unkown"));
    }

    @Override // com.byazt.bgw.IDownloadListener
    public void onFirstStart(DownloadInfo downloadInfo) {
        if (!com.byazt.vej.st.st() || downloadInfo == null) {
            return;
        }
        com.byazt.vej.st.ix(TAG, " onFirstStart -- " + downloadInfo.getName());
    }

    @Override // com.byazt.bgw.IDownloadListener
    public void onFirstSuccess(DownloadInfo downloadInfo) {
        if (!com.byazt.vej.st.st() || downloadInfo == null) {
            return;
        }
        com.byazt.vej.st.ix(TAG, " onFirstSuccess -- " + downloadInfo.getName());
    }

    public void onIntercept(DownloadInfo downloadInfo) {
        if (!com.byazt.vej.st.st() || downloadInfo == null) {
            return;
        }
        com.byazt.vej.st.ix(TAG, " onIntercept -- " + downloadInfo.getName());
    }

    @Override // com.byazt.bgw.IDownloadListener
    public void onPause(DownloadInfo downloadInfo) {
        if (!com.byazt.vej.st.st() || downloadInfo == null) {
            return;
        }
        com.byazt.vej.st.ix(TAG, " onPause -- " + downloadInfo.getName());
    }

    @Override // com.byazt.bgw.IDownloadListener
    public void onPrepare(DownloadInfo downloadInfo) {
        if (!com.byazt.vej.st.st() || downloadInfo == null) {
            return;
        }
        com.byazt.vej.st.ix(TAG, " onPrepare -- " + downloadInfo.getName());
    }

    @Override // com.byazt.bgw.IDownloadListener
    public void onProgress(DownloadInfo downloadInfo) {
        if (!com.byazt.vej.st.st() || downloadInfo == null || downloadInfo.getTotalBytes() == 0) {
            return;
        }
        com.byazt.vej.st.ix(TAG, String.format("onProgress %s %.2f%%", downloadInfo.getName(), Float.valueOf((downloadInfo.getCurBytes() / downloadInfo.getTotalBytes()) * 100.0f)));
    }

    @Override // com.byazt.bgw.IDownloadListener
    public void onRetry(DownloadInfo downloadInfo, BaseException baseException) {
        if (!com.byazt.vej.st.st() || downloadInfo == null) {
            return;
        }
        com.byazt.vej.st.ix(TAG, String.format("onRetry on %s because of : %s", downloadInfo.getName(), baseException != null ? baseException.getErrorMessage() : "unkown"));
    }

    @Override // com.byazt.bgw.IDownloadListener
    public void onRetryDelay(DownloadInfo downloadInfo, BaseException baseException) {
        if (!com.byazt.vej.st.st() || downloadInfo == null) {
            return;
        }
        com.byazt.vej.st.ix(TAG, String.format("onRetryDelay on %s because of : %s", downloadInfo.getName(), baseException != null ? baseException.getErrorMessage() : "unkown"));
    }

    @Override // com.byazt.bgw.IDownloadListener
    public void onStart(DownloadInfo downloadInfo) {
        if (!com.byazt.vej.st.st() || downloadInfo == null) {
            return;
        }
        com.byazt.vej.st.ix(TAG, " onStart -- " + downloadInfo.getName());
    }

    @Override // com.byazt.bgw.IDownloadListener
    public void onSuccessed(DownloadInfo downloadInfo) {
        if (!com.byazt.vej.st.st() || downloadInfo == null) {
            return;
        }
        com.byazt.vej.st.ix(TAG, " onSuccessed -- " + downloadInfo.getName() + PPSLabelView.Code + downloadInfo.isSuccessByCache());
    }
}
