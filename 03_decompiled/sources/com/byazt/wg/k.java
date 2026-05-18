package com.byazt.wg;

import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_DECODER_START_TIME, 44})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class k {
    public static final Map<Integer, l<?, ?>> st = new ConcurrentHashMap();

    public static l<?, ?> st(int i) {
        Map<Integer, l<?, ?>> map = st;
        l<?, ?> lVar = map.get(Integer.valueOf(i));
        if (lVar != null) {
            return lVar;
        }
        if (i == 0) {
            lVar = new com.byazt.yl.st();
        } else if (i == 1) {
            lVar = new com.byazt.yl.ix();
        }
        if (lVar != null) {
            map.put(Integer.valueOf(i), lVar);
        }
        return lVar;
    }
}
