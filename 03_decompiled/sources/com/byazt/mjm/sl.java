package com.byazt.mjm;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import java.util.HashMap;
import java.util.Map;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_CURRENT_DOWNLOAD_INDEX, MediaPlayer.MEDIA_PLAYER_OPTION_SET_TRACK_VOLUME})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class sl {
    public Map<String, String> dm;
    public int[] eb;
    public int ix;
    public boolean k;
    public boolean l;
    public String lg;
    public String mi;
    public String[] re;
    public boolean st;

    @com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_CURRENT_DOWNLOAD_INDEX, 1132})
    public static class st {
        public boolean st = false;
        public int ix = 0;
        public boolean l = true;
        public boolean k = false;
        public int[] eb = {4, 3, 5};
        public String[] re = new String[0];
        public String mi = "";
        public final Map<String, String> dm = new HashMap();
        public String lg = "";

        public st ix(boolean z) {
            this.l = z;
            return this;
        }

        public st st(boolean z) {
            this.st = z;
            return this;
        }

        public st ix(@NonNull String str) {
            this.lg = str;
            return this;
        }

        public st st(int i) {
            this.ix = i;
            return this;
        }

        public st st(@NonNull int... iArr) {
            this.eb = iArr;
            return this;
        }

        public st st(@NonNull String str) {
            this.mi = str;
            return this;
        }

        public st st(@NonNull Map<String, String> map) {
            this.dm.putAll(map);
            return this;
        }

        public sl st() {
            return new sl(this);
        }
    }

    @NonNull
    public Map<String, String> dm() {
        return this.dm;
    }

    public int[] eb() {
        return this.eb;
    }

    public int ix() {
        return this.ix;
    }

    public boolean k() {
        return this.k;
    }

    public boolean l() {
        return this.l;
    }

    @Nullable
    public String lg() {
        return this.lg;
    }

    @Nullable
    public String mi() {
        return this.mi;
    }

    @Nullable
    public String[] re() {
        return this.re;
    }

    public boolean st() {
        return this.st;
    }

    private sl(st stVar) {
        this.st = stVar.st;
        this.ix = stVar.ix;
        this.l = stVar.l;
        this.k = stVar.k;
        this.eb = stVar.eb;
        this.re = stVar.re;
        this.mi = stVar.mi;
        this.dm = stVar.dm;
        this.lg = stVar.lg;
    }
}
