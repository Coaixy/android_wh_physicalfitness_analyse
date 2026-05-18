package com.byazt.ct;

import android.util.SparseArray;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import java.util.Map;
import java.util.function.Function;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_AVPH_DNS_PARSE_TIMEOUT, 14})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class re {
    public static void st(com.byazt.dx.st stVar) {
        if (stVar == null) {
            return;
        }
        Function<SparseArray<Object>, Object> c = stVar.c();
        if (c != null) {
            Object apply = c.apply(com.byazt.kz.k.st().st(10001).st(Boolean.class).ix());
            if (apply instanceof Boolean) {
                ix.st(((Boolean) apply).booleanValue());
            }
        }
        if (stVar.gi() != null) {
            Object apply2 = c.apply(com.byazt.kz.k.st().st(10003).st(Map.class).ix());
            if (apply2 instanceof Map) {
                System.out.println("onetap " + apply2.toString());
                k.st((Map) apply2);
            }
        }
        l.st(stVar.dw());
        eb.st(stVar.qj());
        st.st(stVar.z());
    }
}
