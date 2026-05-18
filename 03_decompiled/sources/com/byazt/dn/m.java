package com.byazt.dn;

import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_PREFER_NEAREST_SAMPLE, 104})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class m {
    public static Map<String, mi> st = new HashMap();

    public static void st(List<mi> list) {
        if (list == null || list.size() <= 0) {
            return;
        }
        for (mi miVar : list) {
            if (miVar != null) {
                st.put(miVar.st(), miVar);
            }
        }
    }

    public static mi st(String str) {
        return st.get(str);
    }
}
