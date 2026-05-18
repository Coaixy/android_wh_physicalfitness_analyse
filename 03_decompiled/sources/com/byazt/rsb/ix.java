package com.byazt.rsb;

import android.content.Context;
import android.text.TextUtils;
import com.byazt.nlq.UGTextView;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_GET_MASTER_CLOCK_BY_PTS, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ix extends com.byazt.nlq.ix {
    public ix(Context context) {
        super(context);
    }

    @Override // com.byazt.nlq.ix, com.byazt.lr.l
    public void ix() {
        super.ix();
        if (TextUtils.isEmpty(((com.byazt.nlq.ix) this).st)) {
            ((UGTextView) this.eb).setText("跳过");
        }
    }

    public void k(boolean z) {
        if (z) {
            ix(0);
            st(true, true);
        } else {
            k(0);
            eb(0);
        }
    }
}
