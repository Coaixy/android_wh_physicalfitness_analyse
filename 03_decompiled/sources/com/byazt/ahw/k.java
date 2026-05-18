package com.byazt.ahw;

import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@com.byazt.od.st(st = {0, 1, 959, 44})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class k {

    @com.byazt.od.st(st = {0, 1, 959, MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_SAVED_HOST_TIME})
    public static class st extends IOException {
        public st() {
            super("APNG Format error");
        }
    }

    private static eb ix(com.byazt.hrl.st stVar) throws IOException {
        int l = stVar.l();
        int ix = stVar.ix();
        int b_ = stVar.b_();
        eb stVar2 = b_ == com.byazt.ahw.st.st ? new com.byazt.ahw.st() : b_ == re.st ? new re() : b_ == mi.st ? new mi() : b_ == m.st ? new m() : b_ == v.st ? new v() : b_ == sl.st ? new sl() : new eb();
        stVar2.mi = l;
        stVar2.eb = b_;
        stVar2.k = ix;
        stVar2.ix(stVar);
        stVar2.re = stVar.ix();
        return stVar2;
    }

    public static List<eb> st(com.byazt.hrl.st stVar) throws IOException {
        if (!stVar.st("\u0089PNG") || !stVar.st("\r\n\u001a\n")) {
            throw new st();
        }
        ArrayList arrayList = new ArrayList();
        while (stVar.k() > 0) {
            arrayList.add(ix(stVar));
        }
        return arrayList;
    }
}
