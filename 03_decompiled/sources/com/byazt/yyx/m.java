package com.byazt.yyx;

import com.byazt.lkz.DownloadShortInfo;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_CMAF_MPD_SOCKET_CONNECT_TIME, 104})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class m {
    public static int st(int i, int i2) {
        return (i2 <= 0 || i2 >= 100 || !st(i)) ? i2 : (int) (Math.sqrt(i2) * 10.0d);
    }

    public static long st(int i, long j, long j2) {
        if (!st(i)) {
            return j;
        }
        if (j <= 0) {
            return 0L;
        }
        return j2 <= 0 ? j : (j2 * st(i, (int) ((j * 100) / j2))) / 100;
    }

    public static DownloadShortInfo st(DownloadShortInfo downloadShortInfo) {
        if (downloadShortInfo != null && st((int) downloadShortInfo.id)) {
            downloadShortInfo.currentBytes = st((int) downloadShortInfo.id, downloadShortInfo.currentBytes, downloadShortInfo.totalBytes);
        }
        return downloadShortInfo;
    }

    private static boolean st(int i) {
        return com.byazt.ytr.st.st(i).st("pause_optimise_pretend_download_percent_switch", 0) == 1 && com.byazt.ytr.st.st(i).st("pause_optimise_switch", 0) == 1;
    }
}
