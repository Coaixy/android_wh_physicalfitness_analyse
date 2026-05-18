package com.byazt.sl;

import android.content.Context;
import com.byazt.hd.ax;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_SET_TRACK_VOLUME, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public abstract class st implements eb {
    public final com.byazt.ytr.st ix;
    public final String l;
    public final Context st;

    public st(Context context, com.byazt.ytr.st stVar, String str) {
        this.st = context;
        this.ix = stVar;
        this.l = str;
    }

    public boolean st() {
        if (this.st == null) {
            return false;
        }
        try {
        } catch (Throwable th) {
            if (com.byazt.vej.st.st()) {
                ax.l("AbsDevicePlan", "check is valid failed!", th);
            }
        }
        return ix().resolveActivity(this.st.getPackageManager()) != null;
    }
}
