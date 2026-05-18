package com.byazt.ct;

import android.util.SparseArray;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import java.util.function.Function;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_AVPH_DNS_PARSE_TIMEOUT, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class st {
    public static Function<SparseArray<Object>, Object> st;

    public static void st(Function<SparseArray<Object>, Object> function) {
        st = function;
    }

    public static void st(boolean z) {
        if (st != null) {
            com.byazt.kz.k st2 = com.byazt.kz.k.st();
            st2.st(10000).st(Boolean.class);
            st2.st(20000, Boolean.valueOf(z));
            st.apply(st2.ix());
        }
    }
}
