package com.byazt.bgw;

import com.byazt.leu.BaseException;
import com.byazt.yon.DownloadInfo;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_SET_FORCE_RENDER_MS_GAPS, 44})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public abstract class k extends AbsDownloadListener implements q {
    private void ix(DownloadInfo downloadInfo) {
        if (downloadInfo == null || !downloadInfo.canShowNotification()) {
            return;
        }
        com.byazt.nmb.st eb = com.byazt.nmb.ix.st().eb(downloadInfo.getId());
        if (eb != null) {
            eb.st(downloadInfo);
        } else {
            com.byazt.nmb.ix.st().st(st());
        }
    }

    private void l(DownloadInfo downloadInfo) {
        if (downloadInfo != null && downloadInfo.canShowNotification() && downloadInfo.getStatus() == 4) {
            com.byazt.nmb.st eb = com.byazt.nmb.ix.st().eb(downloadInfo.getId());
            if (eb == null) {
                eb = st();
            }
            eb.st(downloadInfo.getCurBytes(), downloadInfo.getTotalBytes());
        }
    }

    private void st(int i, DownloadInfo downloadInfo, BaseException baseException, boolean z) {
        if (downloadInfo == null || !downloadInfo.canShowNotification() || i == 4) {
            return;
        }
        com.byazt.nmb.st eb = com.byazt.nmb.ix.st().eb(downloadInfo.getId());
        if (eb == null) {
            eb = st();
        }
        eb.ix(downloadInfo.getTotalBytes());
        if (i == -3) {
            eb.st(downloadInfo.getTotalBytes());
        } else {
            eb.st(downloadInfo.getCurBytes());
        }
        eb.st(i, baseException, z);
    }

    @Override // com.byazt.bgw.AbsDownloadListener, com.byazt.bgw.IDownloadListener
    public void onFailed(DownloadInfo downloadInfo, BaseException baseException) {
        super.onFailed(downloadInfo, baseException);
        st(-1, downloadInfo, baseException, false);
    }

    @Override // com.byazt.bgw.AbsDownloadListener, com.byazt.bgw.IDownloadListener
    public void onPause(DownloadInfo downloadInfo) {
        super.onPause(downloadInfo);
        st(-2, downloadInfo, null, false);
    }

    @Override // com.byazt.bgw.AbsDownloadListener, com.byazt.bgw.IDownloadListener
    public void onPrepare(DownloadInfo downloadInfo) {
        super.onPrepare(downloadInfo);
        ix(downloadInfo);
        st(1, downloadInfo, null, true);
    }

    @Override // com.byazt.bgw.AbsDownloadListener, com.byazt.bgw.IDownloadListener
    public void onProgress(DownloadInfo downloadInfo) {
        super.onProgress(downloadInfo);
        l(downloadInfo);
    }

    @Override // com.byazt.bgw.AbsDownloadListener, com.byazt.bgw.IDownloadListener
    public void onStart(DownloadInfo downloadInfo) {
        super.onStart(downloadInfo);
        st(2, downloadInfo, null, false);
    }

    @Override // com.byazt.bgw.AbsDownloadListener, com.byazt.bgw.IDownloadListener
    public void onSuccessed(DownloadInfo downloadInfo) {
        super.onSuccessed(downloadInfo);
        st(-3, downloadInfo, null, false);
    }

    public abstract com.byazt.nmb.st st();

    @Override // com.byazt.bgw.q
    public void st(DownloadInfo downloadInfo) {
        if (downloadInfo == null || downloadInfo.isAutoInstallWithoutNotification()) {
            return;
        }
        st(11, downloadInfo, null, true);
    }
}
