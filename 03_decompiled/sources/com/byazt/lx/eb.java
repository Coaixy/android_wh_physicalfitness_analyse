package com.byazt.lx;

import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.tencent.smtt.sdk.TbsListener;
import java.util.ArrayList;
import java.util.List;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEIDA_PLAYER_OPTION_NATIVE_RENDER_ROTATION_ADAPT, TbsListener.ErrorCode.DOWNLOAD_REDIRECT_EMPTY})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public final class eb extends ek {
    public List<String> ix;
    public List<String> st;

    public eb(List<String> list, List<String> list2) {
        this.st = list;
        this.ix = list2;
    }

    @com.byazt.od.st(st = {0, 1, MediaPlayer.MEIDA_PLAYER_OPTION_NATIVE_RENDER_ROTATION_ADAPT, 163})
    public static final class st {
        public final List<String> st = new ArrayList();
        public final List<String> ix = new ArrayList();

        public st st(String str, String str2) {
            this.st.add(str);
            this.ix.add(str2);
            return this;
        }

        public eb st() {
            return new eb(this.st, this.ix);
        }
    }
}
