package com.byazt.bgw;

import com.byazt.yon.DownloadInfo;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_SET_FORCE_RENDER_MS_GAPS, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public abstract class st extends AbsDownloadListener implements q {
    public static final String st = "st";

    @Override // com.byazt.bgw.q
    public void st(DownloadInfo downloadInfo) {
        if (!com.byazt.vej.st.st() || downloadInfo == null) {
            return;
        }
        com.byazt.vej.st.ix(st, " onWaitingDownloadCompleteHandler -- " + downloadInfo.getName());
    }
}
