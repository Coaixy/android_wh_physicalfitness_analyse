package com.byazt.ve;

import android.text.TextUtils;
import com.byazt.hv.c;
import com.byazt.hv.jf;
import com.byazt.tmb.zw;
import com.byazt.vl.ax;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.tencent.smtt.sdk.TbsListener;
import java.util.List;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_RTC_ENABLE_RTC_UNINIT_LOCK_FREE, TbsListener.ErrorCode.DOWNLOAD_REDIRECT_EMPTY})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class eb {
    public static boolean st(com.byazt.cy.ix ixVar, zw zwVar, boolean z) {
        if (!jf.ix().ix(ixVar.k())) {
            return true;
        }
        if (zwVar == null) {
            ax.st().ix(3);
            return false;
        }
        String jf = ixVar.jf();
        long gi = zwVar.gi();
        String by = zwVar.by();
        try {
            if (TextUtils.isEmpty(jf)) {
                ax.st().ix(1);
                return false;
            }
            JSONObject st = com.byazt.eb.re.st(new JSONObject(jf), false, true);
            if (st == null) {
                ax.st().ix(1);
                return false;
            }
            c.st st2 = c.st.st(st, ixVar, null);
            com.byazt.tmb.st stVar = st2.dm;
            if (stVar == null) {
                ax.st().ix(1);
                return false;
            }
            stVar.st(st);
            List<zw> ix = st2.dm.ix();
            if (ix == null) {
                ax.st().ix(1);
                return false;
            }
            for (zw zwVar2 : ix) {
                if (TextUtils.isEmpty(zwVar2.by())) {
                    ax.st().ix(2);
                    return false;
                }
                if (!zwVar2.vr()) {
                    ax.st().ix(5);
                    return false;
                }
                if (TextUtils.equals(zwVar2.by(), by)) {
                    zwVar.ab(zwVar2.cr());
                    if (zwVar.uh() + gi >= System.currentTimeMillis()) {
                        return true;
                    }
                    com.byazt.be.eb.st(z ? 7 : 8).st(ixVar.k());
                    ax.st().ix(4);
                    return false;
                }
            }
            ax.st().ix(3);
            return false;
        } catch (Exception e) {
            ax.st().ix(1000);
            com.byazt.hd.ax.st(e);
            return false;
        }
    }
}
