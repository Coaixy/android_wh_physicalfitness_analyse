package com.byazt.t;

import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import java.util.List;

@com.byazt.od.st(st = {0, 1, 71, 14})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class re {
    public final List<ix> ix;
    public final st l;
    public final l st;

    @com.byazt.od.st(st = {0, 1, 71, 1758})
    public static final class ix {
        public final String ix;
        public final String st;

        public ix(String str, String str2) {
            this.st = str;
            this.ix = str2;
        }

        public String toString() {
            return "Header{name='" + this.st + "', value='" + this.ix + "'}";
        }
    }

    @com.byazt.od.st(st = {0, 1, 71, 72})
    public static final class l {
        public final String ix;
        public final String l;
        public final String st;

        public String toString() {
            return "RequestLine{method='" + this.st + "', path='" + this.ix + "', version='" + this.l + "'}";
        }
    }

    @com.byazt.od.st(st = {0, 1, 71, MediaPlayer.MEDIA_PLAYER_OPTION_RTC_STATS_REPORT_INTERVAL})
    public static final class st {
        public final int eb;
        public final String ix;
        public final int k;
        public final String l;
        public final List<String> re;
        public final int st;

        public String toString() {
            return "Extra{flag=" + this.st + ", rawKey='" + this.ix + "', key='" + this.l + "', from=" + this.k + ", to=" + this.eb + ", urls=" + this.re + '}';
        }
    }

    public String toString() {
        return "Request{requestLine=" + this.st + ", headers=" + this.ix + ", extra=" + this.l + '}';
    }
}
