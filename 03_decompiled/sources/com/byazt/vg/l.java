package com.byazt.vg;

import android.text.TextUtils;
import com.byazt.lx.ax;
import com.byazt.lx.sl;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_RTC_ANSWER_RECV_TIME, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class l extends sl {
    public k sl;

    public l(sl.st stVar) {
        super(stVar);
        this.sl = new k();
    }

    @Override // com.byazt.lx.sl
    public com.byazt.lx.k st() {
        return this.sl;
    }

    @Override // com.byazt.lx.sl
    public com.byazt.lx.ix st(ax axVar) {
        axVar.st(this);
        if (axVar.ix() == null || axVar.ix().st() == null || TextUtils.isEmpty(axVar.ix().st().toString())) {
            return null;
        }
        return new st(axVar, this.sl);
    }
}
