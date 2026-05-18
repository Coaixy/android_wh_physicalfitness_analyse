package com.byazt.da;

import android.content.Context;
import com.byazt.tmb.zw;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.tencent.smtt.sdk.TbsListener;
import java.util.Map;

@com.byazt.bu.ix
@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_FILEPLAY_NO_BUFFRING, TbsListener.ErrorCode.INCR_UPDATE_EXCEPTION})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class dm implements com.byazt.bi.l {

    @com.byazt.bu.st(st = "start_download_listener")
    public com.byazt.qn.ix dm;

    @com.byazt.bu.st(st = "app_manage_model")
    public com.byazt.tmb.k eb;

    @com.byazt.bu.st(st = "context")
    public Context ix;

    @com.byazt.bu.st(st = "is_app_market_convert")
    public boolean k;

    @com.byazt.bu.st(st = "material_meta")
    public zw l;

    @com.byazt.bu.st(st = "is_show_download_dialog")
    public boolean lg = true;

    @com.byazt.bu.st(st = "is_from_new_click_event")
    public boolean m;

    @com.byazt.bu.st(st = "download_url")
    public String mi;

    @com.byazt.bu.st(st = "event_tag")
    public String re;

    @com.byazt.bu.st(st = "is_direct_download")
    public boolean sl;

    @com.byazt.bu.st(st = "convert_from_landing_page")
    public boolean st;

    @com.byazt.bu.st(st = "download_dialog_listener")
    public com.byazt.qn.st t;

    @com.byazt.bu.st(st = "dynamic_download_dialog_type")
    public int v;

    @Override // com.byazt.bi.l
    public boolean st(Map<String, Object> map, Map<String, Object> map2, com.byazt.rd.st stVar) {
        com.byazt.ewo.l lVar = new com.byazt.ewo.l(this.ix, this.l);
        lVar.l(this.sl);
        lVar.st(this.lg);
        lVar.st(this.v);
        lVar.ix(this.m);
        lVar.st(this.t);
        lVar.st(st());
        if (!lVar.k(false)) {
            stVar.ix(map2);
            return true;
        }
        lVar.st(this.eb, this.re, this.mi, this.dm);
        stVar.st(map2);
        return true;
    }

    private com.byazt.ewo.st st() {
        if (this.k) {
            return new com.byazt.ewo.eb();
        }
        if (this.st) {
            return new com.byazt.ewo.k();
        }
        return new com.byazt.ewo.ix();
    }
}
