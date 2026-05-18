package com.byazt.rsb;

import android.content.Context;
import androidx.annotation.NonNull;
import com.byazt.lr.l;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_GET_MASTER_CLOCK_BY_PTS, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st extends l<CycleSkipView> {
    public st(@NonNull Context context) {
        super(context);
    }

    @Override // com.byazt.lr.l
    public void ix() {
        super.ix();
    }

    @Override // com.byazt.lr.l
    /* renamed from: mi, reason: merged with bridge method [inline-methods] */
    public CycleSkipView st() {
        return new CycleSkipView(this.ix);
    }

    public void ix(int i, int i2) {
        T t = this.eb;
        if (t != 0) {
            ((CycleSkipView) t).st(i, i2);
        }
    }
}
