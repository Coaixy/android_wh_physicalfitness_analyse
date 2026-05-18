package com.byazt.dn;

import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_PREFER_NEAREST_SAMPLE, 44})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class k {
    public static Map<String, ix> st = new HashMap();

    public static void st(List<ix> list) {
        if (list == null || list.size() <= 0) {
            return;
        }
        for (ix ixVar : list) {
            if (ixVar != null) {
                st.put(ixVar.st(), ixVar);
            }
        }
    }

    public static ix st(String str) {
        return st.get(str);
    }
}
