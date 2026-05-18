package com.byazt.ys;

import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import java.util.List;

@com.byazt.od.st(st = {0, 1, 999, MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_PERFER_VIDEO})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class z {
    public static <T> boolean ix(List<T> list) {
        return list == null || list.size() == 0 || list.get(0) == null;
    }

    public static <T> boolean st(List<T> list) {
        return list == null || list.size() == 0;
    }
}
