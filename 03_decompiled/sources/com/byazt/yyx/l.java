package com.byazt.yyx;

import com.byazt.gf.AdDownloadModel;
import com.byazt.qjk.DownloadModel;
import com.byazt.yon.DownloadInfo;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import java.util.concurrent.ConcurrentHashMap;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_CMAF_MPD_SOCKET_CONNECT_TIME, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class l {
    public static volatile l ix = null;
    public static String st = "l";
    public ConcurrentHashMap<Long, Runnable> l;

    public l() {
        this.l = null;
        this.l = new ConcurrentHashMap<>();
    }

    public static l st() {
        if (ix == null) {
            synchronized (l.class) {
                try {
                    if (ix == null) {
                        ix = new l();
                    }
                } finally {
                }
            }
        }
        return ix;
    }

    public long ix() {
        return sl.lg().optLong("quick_app_check_internal", 1200L);
    }

    public void st(eb ebVar, boolean z, int i, DownloadModel downloadModel) {
        if (downloadModel instanceof AdDownloadModel) {
            ((AdDownloadModel) downloadModel).setFunnelType(3);
        }
        long id = downloadModel.getId();
        if (i == 4) {
            if (!z) {
                st(id, false, 2);
                ebVar.ix(false);
                return;
            } else {
                st(id, true, 2);
                return;
            }
        }
        if (i == 5) {
            if (!z) {
                st(id, false, 1);
                ebVar.l(false);
                return;
            } else {
                st(id, true, 1);
                return;
            }
        }
        if (i != 7) {
            return;
        }
        Runnable remove = this.l.remove(Long.valueOf(id));
        if (z) {
            com.byazt.lt.st.st().st(id, 1);
            st(id, true, 1);
        } else {
            if (remove != null) {
                com.byazt.mk.dm.st().ix().post(remove);
            }
            st(id, false, 1);
        }
    }

    private void st(long j, boolean z, int i) {
        com.byazt.lt.st.st().st(j, z, i);
        if (z) {
            sl.jf();
        }
    }

    public void st(final eb ebVar, final int i, final DownloadModel downloadModel) {
        com.byazt.ht.eb.st().st(new com.byazt.ht.k() { // from class: com.byazt.yyx.l.1
            @Override // com.byazt.ht.k
            public void st(boolean z) {
                l.this.st(ebVar, z, i, downloadModel);
            }
        }, ix());
    }

    public static boolean st(DownloadInfo downloadInfo) {
        return downloadInfo == null || downloadInfo.getStatus() == 0 || downloadInfo.getStatus() == -4;
    }
}
