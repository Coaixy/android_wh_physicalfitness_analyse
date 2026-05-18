package com.byazt.bgw;

import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import java.util.List;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_SET_FORCE_RENDER_MS_GAPS, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public abstract class ix implements i {
    public boolean st = false;

    @Override // com.byazt.bgw.i
    public void st(List<String> list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        this.st = true;
    }

    @Override // com.byazt.bgw.i
    public boolean st() {
        return this.st;
    }
}
