package com.byazt.da;

import android.content.Context;
import android.view.View;
import com.byazt.tmb.zw;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import java.util.HashMap;
import java.util.Map;

@com.byazt.bu.ix
@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_FILEPLAY_NO_BUFFRING, 98})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class v implements com.byazt.bi.l {

    @com.byazt.bu.st(st = "live_saas_interaction_type")
    public int eb = -1;

    @com.byazt.bu.st(st = "context")
    public Context ix;

    @com.byazt.bu.st(st = "dpa_tag")
    public String k;

    @com.byazt.bu.st(st = "event_tag")
    public String l;

    @com.byazt.bu.st(st = "handle_chain_data")
    public Map<String, Object> mi;

    @com.byazt.bu.st(st = "view")
    public View re;

    @com.byazt.bu.st(st = "material_meta")
    public zw st;

    @Override // com.byazt.bi.l
    public boolean st(Map<String, Object> map, Map<String, Object> map2, com.byazt.rd.st stVar) {
        if (!st()) {
            stVar.ix(map2);
            return true;
        }
        com.byazt.ha.re reVar = new com.byazt.ha.re(this.st, this.ix, this.l, this.k);
        int i = this.eb;
        if (i != -1) {
            reVar.ix(i);
        }
        reVar.st(this.re);
        reVar.ix(this.mi);
        if (new com.byazt.ha.ix(new com.byazt.ha.eb(reVar, this.st, stVar, map2, this.l), this.ix, this.st, this.l, map2, stVar).st(new HashMap())) {
            stVar.st(map2);
            return false;
        }
        stVar.ix(map2);
        return false;
    }

    private boolean st() {
        return (this.st == null || this.ix == null) ? false : true;
    }
}
