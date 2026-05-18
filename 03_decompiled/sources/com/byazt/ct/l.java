package com.byazt.ct;

import android.util.SparseArray;
import com.byazt.hv.dm;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import java.util.function.Function;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_AVPH_DNS_PARSE_TIMEOUT, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class l {
    public static Function<SparseArray<Object>, Object> st;

    private static void ix(com.byazt.vmi.st stVar, boolean z) {
        if (st != null) {
            com.byazt.kz.k st2 = com.byazt.kz.k.st();
            if (z) {
                st2.st(10002).st(Void.class);
                st2.st(20003, stVar.l());
                st.apply(st2.ix());
            } else {
                st2.st(10002).st(Void.class);
                st2.st(20002, stVar.l());
                st.apply(st2.ix());
            }
        }
    }

    public static void st(Function<SparseArray<Object>, Object> function) {
        st = function;
    }

    public static void st(com.byazt.vmi.st stVar, boolean z) {
        if (stVar != null && dm.iy().jz()) {
            ix(stVar, z);
        }
    }
}
