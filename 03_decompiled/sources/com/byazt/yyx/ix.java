package com.byazt.yyx;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.byazt.juy.Downloader;
import com.byazt.yon.DownloadInfo;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import java.io.File;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_CMAF_MPD_SOCKET_CONNECT_TIME, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ix {
    public static volatile ix st;
    public Handler ix = null;

    public static ix st() {
        if (st == null) {
            synchronized (ix.class) {
                try {
                    if (st == null) {
                        st = new ix();
                    }
                } finally {
                }
            }
        }
        return st;
    }

    public boolean ix() {
        return sl.lg().optInt("forbid_invalidte_download_file_install", 0) == 1;
    }

    public void st(Context context, DownloadInfo downloadInfo) {
        if (ix() && downloadInfo != null) {
            try {
                File file = new File(downloadInfo.getSavePath(), downloadInfo.getName());
                if (file.isFile() && file.exists()) {
                    file.delete();
                }
            } catch (Exception e) {
                com.byazt.hd.ax.st(e);
            }
            if (this.ix == null) {
                this.ix = new Handler(Looper.getMainLooper());
            }
            final String url = downloadInfo.getUrl();
            Downloader.getInstance(context).clearDownloadData(downloadInfo.getId());
            this.ix.post(new Runnable() { // from class: com.byazt.yyx.ix.1
                @Override // java.lang.Runnable
                public void run() {
                    sl.l().st(3, sl.getContext(), null, "下载失败，请重试！", null, 0);
                    eb st2 = com.byazt.mk.dm.st().st(url);
                    if (st2 != null) {
                        st2.mi();
                    }
                }
            });
        }
    }
}
