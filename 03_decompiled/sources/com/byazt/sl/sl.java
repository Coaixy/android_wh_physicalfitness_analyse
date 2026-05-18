package com.byazt.sl;

import android.content.Context;
import android.content.Intent;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_SET_TRACK_VOLUME, MediaPlayer.MEDIA_PLAYER_OPTION_SET_TRACK_VOLUME})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class sl extends st {
    public sl(Context context, com.byazt.ytr.st stVar, String str) {
        super(context, stVar, str);
    }

    @Override // com.byazt.sl.eb
    public Intent ix() {
        String l = this.ix.l("s");
        String st = com.byazt.ho.l.st(this.ix.l("ag"), l);
        String st2 = com.byazt.ho.l.st(this.ix.l("ah"), l);
        String st3 = com.byazt.ho.l.st(this.ix.l("ai"), l);
        String st4 = com.byazt.ho.l.st(this.ix.l("aj"), l);
        Intent intent = new Intent();
        intent.putExtra(st, this.l);
        intent.putExtra(st2, "*/*");
        intent.putExtra(st3, true);
        intent.setAction(st4);
        intent.addFlags(268435456);
        intent.addFlags(32768);
        return intent;
    }
}
