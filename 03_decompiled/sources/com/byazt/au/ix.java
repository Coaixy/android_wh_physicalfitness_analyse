package com.byazt.au;

import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import java.util.concurrent.ConcurrentHashMap;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_HW_ERR_REASON, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class ix {
    public ConcurrentHashMap<String, Object> st = new ConcurrentHashMap<>();

    private String ix(String str, String str2) {
        return (str == null || !this.st.containsKey(str)) ? str2 : (String) this.st.get(str);
    }

    public void st(String str, String str2) {
        if (str == null || str2 == null) {
            return;
        }
        this.st.put(str, str2);
    }

    public String st(String str) {
        return ix(str, "");
    }

    public int ix(String str) {
        return ix(str, 0);
    }

    public void st(String str, int i) {
        if (str != null) {
            this.st.put(str, Integer.valueOf(i));
        }
    }

    private int ix(String str, int i) {
        return (str == null || !this.st.containsKey(str)) ? i : ((Integer) this.st.get(str)).intValue();
    }
}
