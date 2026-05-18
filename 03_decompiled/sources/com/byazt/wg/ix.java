package com.byazt.wg;

import com.byazt.wg.st;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_DECODER_START_TIME, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public abstract class ix<T, F extends st> {
    public T ix;
    public F l;
    public final List<eb<?>> st = new CopyOnWriteArrayList();

    public final F getContext() {
        return this.l;
    }

    public final void ix(eb<?> ebVar) {
        if (ebVar != null) {
            this.st.remove(ebVar);
        }
    }

    public final void st(eb<?> ebVar) {
        if (ebVar != null) {
            this.st.add(ebVar);
        }
    }
}
