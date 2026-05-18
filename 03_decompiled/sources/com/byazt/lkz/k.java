package com.byazt.lkz;

import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.huawei.openalliance.ad.constant.ai;

@com.byazt.od.st(st = {0, 1, ai.w, 44})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class k {
    public String ix;
    public String st;

    @com.byazt.od.st(st = {0, 1, ai.w, MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_SAVED_HOST_TIME})
    public static class st {
        public String ix;
        public String st;

        public st ix(String str) {
            this.ix = str;
            return this;
        }

        public st st(String str) {
            this.st = str;
            return this;
        }

        public k st() {
            return new k(this);
        }
    }

    public k(st stVar) {
        this.st = stVar.st;
        this.ix = stVar.ix;
    }

    public String st() {
        return this.st;
    }
}
