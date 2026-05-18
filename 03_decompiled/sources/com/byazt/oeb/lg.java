package com.byazt.oeb;

import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_RTC_START_TIME, 57})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class lg {
    public static final dm st = new dm();
    public static final Map<String, String> ix = new ConcurrentHashMap();

    public static String st(String str) throws IllegalArgumentException {
        Map<String, String> map = ix;
        String str2 = map.get(str);
        if (str2 != null) {
            return str2;
        }
        String st2 = st.st(str);
        if (st2 != null) {
            map.put(str, st2);
        }
        return st2;
    }
}
