package com.byazt.da;

import android.content.Context;
import com.byazt.tmb.id;
import com.byazt.tmb.zw;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

@com.byazt.bu.ix
@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_FILEPLAY_NO_BUFFRING, MediaPlayer.MEDIA_PLAYER_OPTION_SET_TRACK_VOLUME})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class sl implements com.byazt.bi.l {

    @com.byazt.bu.st(st = "wc_miniapp_info")
    public JSONObject eb;

    @com.byazt.bu.st(st = "context")
    public Context ix;

    @com.byazt.bu.st(st = "event_tag")
    public String k;

    @com.byazt.bu.st(st = "convert_from_landing_page")
    public boolean l;

    @com.byazt.bu.st(st = "source")
    public int re;

    @com.byazt.bu.st(st = "material_meta")
    public zw st;

    @Override // com.byazt.bi.l
    public boolean st(Map<String, Object> map, Map<String, Object> map2, com.byazt.rd.st stVar) {
        if (!st()) {
            stVar.ix(map2);
            return true;
        }
        com.byazt.ha.dm dmVar = new com.byazt.ha.dm(id.st(this.eb), this.ix, this.l, this.k, map2, stVar, this.re);
        dmVar.st(this.st);
        if (dmVar.st(new HashMap())) {
            stVar.st(map2);
        } else {
            stVar.ix(map2);
        }
        return true;
    }

    private boolean st() {
        return (this.st == null || this.ix == null || this.eb == null) ? false : true;
    }
}
