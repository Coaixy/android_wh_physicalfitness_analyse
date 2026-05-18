package com.byazt.sl;

import android.content.Context;
import android.content.Intent;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.tencent.smtt.sdk.TbsListener;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_SET_TRACK_VOLUME, TbsListener.ErrorCode.INCR_UPDATE_EXCEPTION})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class dm extends st {
    public dm(Context context, com.byazt.ytr.st stVar, String str) {
        super(context, stVar, str);
    }

    @Override // com.byazt.sl.eb
    public Intent ix() {
        Intent intent = new Intent(com.byazt.oqj.eb.l + ".intent.action.OPEN_FILEMANAGER");
        intent.putExtra("CurrentDir", this.l);
        intent.putExtra("first_position", 1);
        intent.putExtra("CurrentMode", 1);
        intent.putExtra("com.iqoo.secure", true);
        intent.addFlags(268435456);
        intent.addFlags(32768);
        intent.addFlags(1073741824);
        return intent;
    }
}
