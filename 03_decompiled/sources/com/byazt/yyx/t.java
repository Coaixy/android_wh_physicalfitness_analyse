package com.byazt.yyx;

import android.os.SystemClock;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_CMAF_MPD_SOCKET_CONNECT_TIME, 71})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class t {
    public static final String st = "t";

    @com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_CMAF_MPD_SOCKET_CONNECT_TIME, 1896})
    public static class ix {
        public static t st = new t();
    }

    @com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_CMAF_MPD_SOCKET_CONNECT_TIME, 1038})
    public class st implements Runnable {
        public final com.byazt.js.ix ix;

        public st(com.byazt.js.ix ixVar) {
            this.ix = ixVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                try {
                    this.ix.m(true);
                    t.this.ix(this.ix);
                } catch (Exception e) {
                    com.byazt.hd.ax.st(e);
                }
            } finally {
                this.ix.m(false);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ix(com.byazt.js.ix ixVar) {
        JSONObject jSONObject = new JSONObject();
        int st2 = com.byazt.cvx.eb.st(ixVar);
        int ix2 = com.byazt.cvx.eb.ix(ixVar);
        if (com.byazt.cvx.eb.eb(ixVar) && com.byazt.cvx.eb.k(ixVar)) {
            com.byazt.cvx.sl.st().st(st, "tryListenInstallFinishEvent", "上层库开启二级线程轮询检测策略");
            st(ixVar, st2, ix2, jSONObject);
        } else {
            com.byazt.cvx.sl.st().st(st, "tryListenInstallFinishEvent", "采用原有默认轮询策略");
            ix(ixVar, 15, 20000, jSONObject);
        }
    }

    private t() {
    }

    public static t st() {
        return ix.st;
    }

    public void st(com.byazt.js.ix ixVar) {
        com.byazt.cvx.sl.st().st(st, "tryListenInstallFinish", "开始通过轮询线程监听安装完成事件");
        com.byazt.mk.eb.st().l(new st(ixVar));
    }

    private void st(com.byazt.js.ix ixVar, int i, int i2, JSONObject jSONObject) {
        int re;
        if (ixVar.j() == 4) {
            re = sl.lg().optInt("market_install_finish_check_time", 600);
        } else {
            re = com.byazt.cvx.eb.re(ixVar);
        }
        int i3 = ((re * 1000) / 20000) + 1;
        com.byazt.cvx.sl st2 = com.byazt.cvx.sl.st();
        String str = st;
        st2.st(str, "realListenInstallFinishEventOpt", "一级轮询次数，即广播生效期内的轮询次数为:".concat(String.valueOf(i3)));
        if (ix(ixVar, i3, 20000, jSONObject)) {
            return;
        }
        if (re * 1000 < com.byazt.cvx.eb.mi(ixVar)) {
            com.byazt.cvx.sl.st().st(str, "tryListenInstallFinishEventOpt", "广播生效时间外，一级轮询完成且没有检测到安装完成事件，开始二级检测");
            if (ix(ixVar, i, i2, jSONObject)) {
                return;
            }
            com.byazt.cvx.sl.st().st(str, "tryListenInstallFinishEventOpt", "监听时间结束,依然没有监听到安装完成事件");
            return;
        }
        com.byazt.cvx.sl.st().st(str, "tryListenInstallFinishEventOpt", "一级轮询时间小于广播监听时间,且未监听到安装完成事件");
    }

    private boolean ix(com.byazt.js.ix ixVar, int i, int i2, JSONObject jSONObject) {
        com.byazt.cvx.sl.st().st(st, "realListenInstallFinishEvent", "开始轮询检测,轮询时间间隔为" + i2 + ",轮询次数为" + i);
        long j = (long) i2;
        SystemClock.sleep(j);
        while (i > 0) {
            if (com.byazt.cvx.t.ix(ixVar)) {
                com.byazt.mk.st.st().st(ixVar.eb());
                com.byazt.cvx.sl.st().st(st, "realListenInstallFinishEvent", "检测到安装成功，当前剩余的轮询次数为".concat(String.valueOf(i)));
                return true;
            }
            i--;
            if (i == 0) {
                return false;
            }
            SystemClock.sleep(j);
        }
        return false;
    }
}
