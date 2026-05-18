package com.byazt.da;

import android.app.Dialog;
import android.content.Context;
import com.byazt.tmb.zw;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.bytedance.sdk.openadsdk.core.activity.base.TTDelegateActivity;
import java.util.Map;

@com.byazt.bu.ix
@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_FILEPLAY_NO_BUFFRING, 14})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class re implements com.byazt.bi.l {

    @com.byazt.bu.st(st = "ad_dislike")
    public com.byazt.ld.ix ix;

    @com.byazt.bu.st(st = "material_meta")
    public zw k;

    @com.byazt.bu.st(st = "context")
    public Context l;

    @com.byazt.bu.st(st = "outer_dislike")
    public Dialog st;

    @Override // com.byazt.bi.l
    public boolean st(Map<String, Object> map, Map<String, Object> map2, com.byazt.rd.st stVar) {
        Dialog dialog = this.st;
        if (dialog != null) {
            dialog.show();
            stVar.st(map2);
            return true;
        }
        com.byazt.ld.ix ixVar = this.ix;
        if (ixVar != null) {
            ixVar.st();
            stVar.st(map2);
            return true;
        }
        TTDelegateActivity.st(this.l, this.k);
        stVar.st(map2);
        return true;
    }
}
