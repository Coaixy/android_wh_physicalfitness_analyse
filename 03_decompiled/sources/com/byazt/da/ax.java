package com.byazt.da;

import android.content.Context;
import com.byazt.tmb.zw;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.tencent.smtt.sdk.TbsListener;
import java.util.Map;

@com.byazt.bu.ix
@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_FILEPLAY_NO_BUFFRING, TbsListener.ErrorCode.DEXOAT_EXCEPTION})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class ax implements com.byazt.bi.l {

    @com.byazt.bu.st(st = "context")
    public Context ix;

    @com.byazt.bu.st(st = "material_meta")
    public zw st;

    @Override // com.byazt.bi.l
    public boolean st(Map<String, Object> map, Map<String, Object> map2, com.byazt.rd.st stVar) {
        Context context;
        zw zwVar = this.st;
        if (zwVar == null || (context = this.ix) == null) {
            stVar.ix(map2);
            return true;
        }
        com.byazt.iv.mi.st(context, zwVar);
        stVar.st(map2);
        return true;
    }
}
