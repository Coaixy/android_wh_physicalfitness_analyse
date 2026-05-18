package com.byazt.hd;

import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import java.util.List;

@com.byazt.od.st(st = {0, 1, 874, MediaPlayer.MEDIA_PLAYER_OPTION_SET_TRACK_VOLUME})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public class sl {
    public static boolean ix(List<?> list) {
        return !st(list);
    }

    public static boolean st(List<?> list) {
        return list == null || list.size() == 0;
    }
}
