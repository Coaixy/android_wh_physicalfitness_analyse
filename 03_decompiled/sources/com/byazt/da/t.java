package com.byazt.da;

import android.content.Context;
import com.byazt.tmb.zw;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.huawei.openalliance.ad.constant.bf;
import java.util.Map;
import org.json.JSONObject;

@com.byazt.bu.ix
@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_FILEPLAY_NO_BUFFRING, 71})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class t implements com.byazt.bi.l {

    @com.byazt.bu.st(st = "is_market_covert")
    public boolean dm;

    @com.byazt.bu.st(st = bf.D)
    public JSONObject eb;

    @com.byazt.bu.st(st = "context")
    public Context ix;

    @com.byazt.bu.st(st = "deep_link")
    public JSONObject k;

    @com.byazt.bu.st(st = "event_tag")
    public String l;

    @com.byazt.bu.st(st = "download_adapter")
    public com.byazt.sv.l lg;

    @com.byazt.bu.st(st = "convert_tag")
    public String m;

    @com.byazt.bu.st(st = "convert_from_downloader")
    public boolean mi;

    @com.byazt.bu.st(st = "convert_from_landing_page")
    public boolean re;

    @com.byazt.bu.st(st = "material_meta")
    public zw st;

    @com.byazt.bu.st(st = "pip_controller")
    public com.byazt.jx.ix v;

    @Override // com.byazt.bi.l
    public boolean st(Map<String, Object> map, Map<String, Object> map2, com.byazt.rd.st stVar) {
        com.byazt.ha.mi miVar = new com.byazt.ha.mi(com.byazt.hv.st.ix(this.eb), this.ix);
        miVar.st(this.st);
        miVar.st(this.l);
        com.byazt.ha.l lVar = new com.byazt.ha.l(miVar, this.st, this.l, new com.byazt.tmb.iy(this.k), this.ix);
        lVar.ix(this.mi);
        lVar.st(this.re);
        lVar.l(this.dm);
        lVar.st(this.lg);
        lVar.st(this.m);
        lVar.st(this.v);
        if (lVar.st(map2)) {
            stVar.st(map2);
            return true;
        }
        stVar.ix(map2);
        return true;
    }
}
