package com.byazt.gi;

import android.content.Context;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.tencent.smtt.sdk.TbsListener;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_PROCESSOR_ADDR, TbsListener.ErrorCode.DOWNLOAD_REDIRECT_EMPTY})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class eb extends re {
    public eb(Context context, com.byazt.cu.st stVar, com.byazt.ul.eb ebVar) {
        super(context, stVar, ebVar);
    }

    @Override // com.byazt.gi.re
    public byte ix() {
        return (byte) 2;
    }

    @Override // com.byazt.gi.re
    public byte l() {
        return (byte) 3;
    }

    @Override // com.byazt.gi.re, com.byazt.gi.ix
    public String st() {
        com.byazt.ul.re ix = ((re) this).ix.ix();
        if (ix != null) {
            return ix.l();
        }
        return null;
    }

    @Override // com.byazt.gi.re, com.byazt.vv.st
    public boolean st(com.byazt.ul.ix ixVar) {
        return com.byazt.bw.st.ix(ixVar);
    }
}
