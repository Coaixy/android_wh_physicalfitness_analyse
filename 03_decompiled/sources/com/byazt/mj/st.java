package com.byazt.mj;

import com.byazt.aji.NativeExpressView;
import com.byazt.aji.dw;
import com.byazt.ipt.TTBaseVideoActivity;
import com.byazt.iv.j;
import com.byazt.nf.v;
import com.byazt.o.re;
import com.byazt.ti.ix;
import com.byazt.tmb.ez;
import com.byazt.tmb.z;
import com.byazt.tmb.zw;
import com.byazt.zc.k;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import java.util.Map;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_RENDER_STALL_200, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st extends ix {
    public boolean re;

    public st(TTBaseVideoActivity tTBaseVideoActivity, zw zwVar, String str, boolean z, boolean z2) {
        super(tTBaseVideoActivity, zwVar, str, z, z2);
    }

    public void l(boolean z) {
        this.re = z;
    }

    @Override // com.byazt.ti.ix
    public re m() {
        re st = ez.st(1, this.ix);
        st.setCid(this.ix.yj());
        st.setWidth(100);
        st.setHeight(100);
        st.setLogExtra(this.ix.oe());
        st.setQuiet(this.k);
        if (v.st(this.ix)) {
            st.setAudio(true);
        }
        return st;
    }

    @Override // com.byazt.ti.ix
    public void st(NativeExpressView nativeExpressView) {
        Map<String, Object> st = this.st.st(this.ix);
        if (nativeExpressView.getDynamicShowType() == 0) {
            dw.st(st, this.ix, nativeExpressView);
        } else {
            st.put("dynamic_show_type", Integer.valueOf(nativeExpressView.getDynamicShowType()));
            byte showDLFactorsEventParams = nativeExpressView.getShowDLFactorsEventParams();
            if (showDLFactorsEventParams != -1) {
                st.put("biz_type", Byte.valueOf(showDLFactorsEventParams));
            }
        }
        z ef = this.ix.ef();
        Double d = null;
        if (ef != null) {
            st.put("refresh_num", Integer.valueOf(ef.l()));
            if (this.re) {
                d = this.st.gu();
            }
        }
        k.st(this.ix, this.l, st, d);
        nativeExpressView.getAdShowTime().st(1.0f, 11);
        com.byazt.bq.st.st().k();
        j.st(this.ix.dm());
    }
}
