package com.byazt.vg;

import com.byazt.lx.ax;
import com.byazt.lx.e;
import com.byazt.lx.lg;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import java.io.IOException;
import java.util.List;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_RTC_ANSWER_RECV_TIME, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ix implements lg.st {
    public ax ix;
    public int l = 0;
    public List<lg> st;

    public ix(List<lg> list, ax axVar) {
        this.st = list;
        this.ix = axVar;
    }

    @Override // com.byazt.lx.lg.st
    public ax st() {
        return this.ix;
    }

    @Override // com.byazt.lx.lg.st
    public e st(ax axVar) throws IOException {
        this.ix = axVar;
        int i = this.l + 1;
        this.l = i;
        return this.st.get(i).st(this);
    }
}
