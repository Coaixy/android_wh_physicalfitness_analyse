package com.byazt.da;

import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.tencent.smtt.sdk.TbsListener;
import java.util.Map;

@com.byazt.bu.ix
@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_FILEPLAY_NO_BUFFRING, TbsListener.ErrorCode.RENAME_EXCEPTION})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class iy implements com.byazt.bi.l {

    @com.byazt.bu.st(st = "reward_dialog_callback")
    public com.byazt.ps.m st;

    @Override // com.byazt.bi.l
    public boolean st(Map<String, Object> map, Map<String, Object> map2, com.byazt.rd.st stVar) {
        com.byazt.ps.m mVar = this.st;
        if (mVar == null) {
            stVar.ix(map2);
            return true;
        }
        mVar.ix();
        stVar.st(map2);
        return true;
    }
}
