package com.byazt.yyx;

import android.content.SharedPreferences;
import android.text.TextUtils;
import com.byazt.juy.Downloader;
import com.byazt.qjk.DownloadModel;
import com.byazt.yon.DownloadInfo;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import java.util.Calendar;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_CMAF_MPD_SOCKET_CONNECT_TIME, 98})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class v {
    public volatile boolean eb;
    public volatile DownloadInfo ix;
    public volatile DownloadInfo k;
    public volatile DownloadInfo l;
    public volatile boolean mi;
    public volatile boolean re;
    public volatile DownloadInfo st;

    @com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_CMAF_MPD_SOCKET_CONNECT_TIME, 810})
    public static class st {
        public static v st = new v();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l() {
        if (this.eb) {
            return;
        }
        String valueOf = String.valueOf(ix());
        if (TextUtils.isEmpty(valueOf)) {
            return;
        }
        SharedPreferences st2 = com.byazt.zx.k.st(sl.getContext(), "sp_download_retain", 0);
        if (valueOf.equals(st2.getString("unfinished_pushed_update_time", "0"))) {
            String string = st2.getString("unfinished_pushed_id", "0");
            if (string == null) {
                string = "0";
            }
            this.st = Downloader.getInstance(sl.getContext()).getDownloadInfo(Integer.parseInt(string));
        }
        if (valueOf.equals(st2.getString("uninstalled_pushed_update_time", "0"))) {
            String string2 = st2.getString("uninstalled_pushed_id", "0");
            if (string2 == null) {
                string2 = "0";
            }
            this.ix = Downloader.getInstance(sl.getContext()).getDownloadInfo(Integer.parseInt(string2));
        }
        if (valueOf.equals(st2.getString("unfinished_pop_up_update_time", "0"))) {
            String string3 = st2.getString("unfinished_pop_up_id", "0");
            if (string3 == null) {
                string3 = "0";
            }
            this.l = Downloader.getInstance(sl.getContext()).getDownloadInfo(Integer.parseInt(string3));
        }
        if (valueOf.equals(st2.getString("uninstalled_pop_up_update_time", "0"))) {
            String string4 = st2.getString("uninstalled_pop_up_id", "0");
            this.k = Downloader.getInstance(sl.getContext()).getDownloadInfo(Integer.parseInt(string4 != null ? string4 : "0"));
        }
        this.eb = true;
    }

    public void ix(DownloadModel downloadModel, DownloadInfo downloadInfo) {
        if (st(downloadInfo, downloadModel) && sl.i() != null && sl.i().ix(downloadModel, downloadInfo)) {
            com.byazt.lt.st.st().st("download_uninstalled_push_retain", downloadModel.getId());
        }
    }

    private v() {
        this.st = null;
        this.ix = null;
        this.l = null;
        this.k = null;
        this.eb = false;
        this.re = false;
        this.mi = false;
        com.byazt.mk.eb.st().ix(new Runnable() { // from class: com.byazt.yyx.v.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    v.this.l();
                } catch (Exception e) {
                    com.byazt.uzz.l.st().st(false, e, "读取sp出错");
                }
            }
        });
    }

    public static v st() {
        return st.st;
    }

    public long ix() {
        Calendar calendar = Calendar.getInstance();
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        return calendar.getTimeInMillis();
    }

    public void st(DownloadModel downloadModel, DownloadInfo downloadInfo) {
        if (st(downloadInfo) && sl.i() != null && sl.i().st(downloadModel, downloadInfo)) {
            com.byazt.lt.st.st().st("download_unfinished_push_retain", downloadModel.getId());
        }
    }

    private boolean st(DownloadInfo downloadInfo) {
        return downloadInfo != null && downloadInfo.getStatus() == -2;
    }

    private boolean st(DownloadInfo downloadInfo, DownloadModel downloadModel) {
        return (downloadInfo == null || downloadModel == null || com.byazt.cvx.t.st(downloadModel)) ? false : true;
    }
}
