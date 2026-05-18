package com.byazt.aji;

import android.text.TextUtils;
import com.byazt.iv.uh;
import com.byazt.tmb.zw;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_DECODER_DROP_FRAME, 57})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class lg {
    public static void st(final String str, final String str2, final zw zwVar) {
        final long currentTimeMillis = System.currentTimeMillis() / 1000;
        com.byazt.vl.ax.st().st(new com.byazt.lvb.st() { // from class: com.byazt.aji.lg.1
            @Override // com.byazt.lvb.st
            public com.byazt.ir.st st() throws Exception {
                com.byazt.ir.ix st = com.byazt.ir.ix.ix().st(lg.st(str)).l(str2).re(uh.e(zwVar)).st("dynamic_backup_render_new");
                st.st(currentTimeMillis);
                return st;
            }
        }, "dynamic_backup_render_new");
    }

    public static void st(final int i, final String str, final String str2, final zw zwVar) {
        com.byazt.vl.ax.st().eb(new com.byazt.lvb.st() { // from class: com.byazt.aji.lg.2
            @Override // com.byazt.lvb.st
            public com.byazt.ir.st st() throws Exception {
                return com.byazt.ir.ix.ix().st(lg.st(str)).l(str2).re(uh.e(zwVar)).ix(i).mi(com.byazt.hv.mi.st(i));
            }
        });
    }

    public static int st(String str) {
        if (TextUtils.isEmpty(str)) {
            return 5;
        }
        str.hashCode();
        switch (str) {
        }
        return 5;
    }
}
