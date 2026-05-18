package com.byazt.qh;

import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.tencent.smtt.sdk.TbsListener;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_CMAF_VIDEO_FIRSTSEG_CONNECT_TIME, TbsListener.ErrorCode.DOWNLOAD_REDIRECT_EMPTY})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class eb {
    public static void ix(com.byazt.id.lg lgVar, int i) {
        if (lgVar == null) {
            return;
        }
        com.byazt.cb.l l = com.byazt.cb.st.st().l();
        ExecutorService t = l != null ? l.t() : null;
        if (t == null) {
            com.byazt.id.mi.st(lgVar);
        } else {
            lgVar.setPriority(i);
            t.execute(lgVar);
        }
    }

    public static void st(com.byazt.id.lg lgVar, int i) {
        if (lgVar == null) {
            return;
        }
        com.byazt.cb.l l = com.byazt.cb.st.st().l();
        ExecutorService ax = l != null ? l.ax() : null;
        if (ax == null) {
            com.byazt.id.mi.st(lgVar, i);
        } else {
            lgVar.setPriority(i);
            ax.execute(lgVar);
        }
    }

    public static ScheduledFuture st(Runnable runnable, long j, TimeUnit timeUnit) {
        return com.byazt.id.mi.k().schedule(runnable, j, timeUnit);
    }
}
