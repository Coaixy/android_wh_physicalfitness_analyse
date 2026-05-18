package com.byazt.oeb;

import com.bykv.vk.component.ttvideo.player.MediaPlayer;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_RTC_START_TIME, 98})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class v {
    public final String eb;
    public final String[] ix;
    public final String k;
    public final String[] l;
    public final String mi;
    public final String re;
    public final String st;

    @com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_RTC_START_TIME, 810})
    public static class st {
        public String eb;
        public String[] ix;
        public String k;
        public String[] l;
        public String mi;
        public String re;
        public String st;

        public st ix(String[] strArr) {
            this.l = strArr;
            return this;
        }

        public st k(String str) {
            this.mi = str;
            return this;
        }

        public st l(String str) {
            this.eb = str;
            return this;
        }

        public st st(String str) {
            this.st = str;
            return this;
        }

        public st ix(String str) {
            this.k = str;
            return this;
        }

        public st st(String[] strArr) {
            this.ix = strArr;
            return this;
        }

        public v st() {
            return new v(this);
        }
    }

    public String[] ix() {
        return this.ix;
    }

    public String k() {
        return this.eb;
    }

    public String l() {
        return this.k;
    }

    public String st() {
        return this.st;
    }

    private v(st stVar) {
        this.st = stVar.st;
        this.ix = stVar.ix;
        this.l = stVar.l;
        this.k = stVar.k;
        this.eb = stVar.eb;
        this.re = stVar.re;
        this.mi = stVar.mi;
    }

    public static v st(int i) {
        return sl.st(i);
    }
}
