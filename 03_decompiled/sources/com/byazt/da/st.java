package com.byazt.da;

import android.content.Context;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.bytedance.sdk.openadsdk.core.activity.base.TTDelegateActivity;
import java.util.Map;

@com.byazt.bu.ix
@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_FILEPLAY_NO_BUFFRING, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class st implements com.byazt.bi.l {

    @com.byazt.bu.st(st = "title")
    public String ix;

    @com.byazt.bu.st(st = "context")
    public Context l;

    @com.byazt.bu.st(st = "url")
    public String st;

    @Override // com.byazt.bi.l
    public boolean st(Map<String, Object> map, Map<String, Object> map2, com.byazt.rd.st stVar) {
        TTDelegateActivity.k(this.l, this.st, this.ix);
        stVar.st(map2);
        return true;
    }
}
