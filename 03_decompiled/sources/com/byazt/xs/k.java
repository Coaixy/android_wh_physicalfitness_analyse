package com.byazt.xs;

import android.content.Context;
import com.byazt.ze.v;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;

@com.byazt.od.st(st = {0, 1, 1923, 44})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class k {

    @com.byazt.od.st(st = {0, 1, 1923, MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_SAVED_HOST_TIME})
    public static class st {
        public volatile boolean eb;
        public volatile String ix;
        public volatile boolean k;
        public volatile int l;
        public volatile int re;
        public volatile Context st;

        private com.byazt.yk.l l() {
            com.byazt.yk.l st = com.byazt.tw.st.st(this.st, this.ix, this.k, this.re);
            this.eb = true;
            if (st != null) {
                return st;
            }
            this.eb = false;
            return ix();
        }

        public st ix(int i) {
            this.re = i;
            return this;
        }

        public st st(Context context) {
            if (context == null) {
                return this;
            }
            this.st = context.getApplicationContext();
            l.st(this.st);
            return this;
        }

        private com.byazt.yk.l ix() {
            return this.k ? com.byazt.xz.st.st(this.ix) : ((v) com.byazt.zx.l.st("kv_store_factory")).get(this.ix);
        }

        public st st(String str) {
            this.ix = str;
            return this;
        }

        public st st(int i) {
            this.l = i;
            return this;
        }

        public st st(boolean z) {
            this.k = z;
            return this;
        }

        public com.byazt.yk.l st() {
            if (this.l != 2) {
                return ix();
            }
            return l();
        }
    }
}
