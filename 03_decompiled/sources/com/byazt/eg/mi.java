package com.byazt.eg;

import android.content.Context;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;

@com.byazt.od.st(st = {0, 1, 154, 75})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class mi {
    public dm eb;
    public String ix;
    public boolean k;
    public String l;
    public Context st;

    @com.byazt.od.st(st = {0, 1, 154, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_ENABLE_UNRELIABLE})
    public static class st {
        public final String ix;
        public final String l;
        public final Context st;
        public boolean k = false;
        public dm eb = null;

        public st(Context context, String str, String str2) {
            this.st = context;
            this.l = str2;
            this.ix = str;
        }

        public void st(dm dmVar) {
            this.eb = dmVar;
        }

        public st st(boolean z) {
            this.k = z;
            return this;
        }

        public mi st() {
            mi miVar = new mi();
            miVar.st = this.st;
            miVar.ix = this.ix;
            miVar.l = this.l;
            miVar.eb = this.eb;
            miVar.k = this.k;
            return miVar;
        }
    }

    public dm k() {
        return this.eb;
    }

    public boolean l() {
        return this.k;
    }

    public String ix() {
        return this.ix;
    }

    public Context st() {
        return this.st;
    }
}
