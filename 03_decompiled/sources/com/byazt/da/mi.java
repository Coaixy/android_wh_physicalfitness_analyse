package com.byazt.da;

import android.content.Context;
import android.text.TextUtils;
import com.byazt.qjk.DownloadStatusChangeListener;
import com.byazt.tmb.g;
import com.byazt.tmb.zw;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.huawei.openalliance.ad.constant.bf;
import java.util.Map;
import org.json.JSONObject;

@com.byazt.bu.ix
@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_FILEPLAY_NO_BUFFRING, 75})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class mi implements com.byazt.bi.l {

    @com.byazt.bu.st(st = "pip_controller")
    public com.byazt.jx.ix ax;

    @com.byazt.bu.st(st = "is_open_market_intercept_for_dsp")
    public volatile boolean dm;

    @com.byazt.bu.st(st = "download_status_listener")
    public DownloadStatusChangeListener eb;

    @com.byazt.bu.st(st = "context")
    public Context ix;

    @com.byazt.bu.st(st = "event_tag")
    public String k;

    @com.byazt.bu.st(st = "is_click_button")
    public volatile boolean lg;

    @com.byazt.bu.st(st = "download_url")
    public String m;

    @com.byazt.bu.st(st = "download_popup_manager")
    public com.byazt.ewo.l re;

    @com.byazt.bu.st(st = bf.D)
    public JSONObject sl;

    @com.byazt.bu.st(st = "material_meta")
    public zw st;

    @com.byazt.bu.st(st = "dialog_to_landing_page_convert")
    public com.byazt.vma.st t;

    @com.byazt.bu.st(st = "download_conf")
    public JSONObject v;

    @com.byazt.bu.st(st = "convert_from_landing_page")
    public volatile boolean l = false;

    @com.byazt.bu.st(st = "need_check_compliance")
    public int mi = 0;

    @Override // com.byazt.bi.l
    public boolean st(Map<String, Object> map, Map<String, Object> map2, com.byazt.rd.st stVar) {
        if (!st()) {
            stVar.ix(map2);
            return true;
        }
        int k = com.byazt.ha.st.k(map2);
        com.byazt.ha.k kVar = new com.byazt.ha.k(this.st, this.ix, this.k, this.re, this.m);
        kVar.ix(this.lg);
        kVar.st(this.dm, k);
        kVar.st(this.eb);
        kVar.st(this.l);
        kVar.st(this.mi);
        kVar.st(this.t);
        kVar.st(new g(this.v));
        if (new com.byazt.yfb.ix(kVar, this.ax).st(map2)) {
            stVar.st(map2);
        } else {
            stVar.ix(map2);
        }
        return true;
    }

    private boolean st() {
        if (this.st == null || this.ix == null) {
            return false;
        }
        if (TextUtils.isEmpty(this.m)) {
            com.byazt.tmb.eb ix = com.byazt.hv.st.ix(this.sl);
            if (ix != null) {
                this.m = ix.ix();
            }
            if (TextUtils.isEmpty(this.m)) {
                return false;
            }
        }
        return (TextUtils.isEmpty(this.k) || this.re == null) ? false : true;
    }
}
