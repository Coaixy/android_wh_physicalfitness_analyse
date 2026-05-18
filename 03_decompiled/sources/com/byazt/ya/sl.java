package com.byazt.ya;

import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import java.util.Arrays;

@com.byazt.od.st(st = {0, 1, 50, MediaPlayer.MEDIA_PLAYER_OPTION_SET_TRACK_VOLUME})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public final class sl<V> {
    public final Throwable ix;
    public final V st;

    public sl(V v) {
        this.st = v;
        this.ix = null;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sl)) {
            return false;
        }
        sl slVar = (sl) obj;
        if (st() != null && st().equals(slVar.st())) {
            return true;
        }
        if (ix() == null || slVar.ix() == null) {
            return false;
        }
        return ix().toString().equals(ix().toString());
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{st(), ix()});
    }

    public Throwable ix() {
        return this.ix;
    }

    public V st() {
        return this.st;
    }

    public sl(Throwable th) {
        this.ix = th;
        this.st = null;
    }
}
