package com.byazt.mjm;

import androidx.annotation.Nullable;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.tencent.smtt.sdk.TbsListener;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_CURRENT_DOWNLOAD_INDEX, TbsListener.ErrorCode.INCR_UPDATE_EXCEPTION})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class dm {
    public String ix;
    public boolean k;
    public boolean l;
    public boolean st;

    @com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_CURRENT_DOWNLOAD_INDEX, 109})
    public static class st {
        public boolean st = false;
        public String ix = null;
        public boolean l = false;
        public boolean k = false;

        public st ix(boolean z) {
            this.l = z;
            return this;
        }

        public st l(boolean z) {
            this.k = z;
            return this;
        }

        public st st(boolean z) {
            this.st = z;
            return this;
        }

        public st st(String str) {
            this.ix = str;
            return this;
        }

        public dm st() {
            return new dm(this);
        }
    }

    public boolean ix() {
        return this.st;
    }

    public boolean k() {
        return this.k;
    }

    public boolean l() {
        return this.l;
    }

    @Nullable
    public String st() {
        return this.ix;
    }

    private dm(st stVar) {
        this.st = stVar.st;
        this.ix = stVar.ix;
        this.l = stVar.l;
        this.k = stVar.k;
    }
}
