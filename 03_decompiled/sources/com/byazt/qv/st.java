package com.byazt.qv;

import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_SEEK_INTERRUPT, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st {
    public int ix = 0;
    public Map<Integer, Long> st = new ConcurrentHashMap();

    public Long ix(int i) {
        try {
            if (st(i)) {
                return this.st.get(Integer.valueOf(i));
            }
        } catch (Exception unused) {
        }
        return -1L;
    }

    public boolean k(int i) {
        return i == this.ix;
    }

    public void l(int i) {
        if (st(i)) {
            return;
        }
        this.ix |= i;
        try {
            this.st.put(Integer.valueOf(i), Long.valueOf(System.currentTimeMillis()));
        } catch (Exception unused) {
        }
    }

    public void st() {
        this.ix = 0;
        try {
            this.st.clear();
        } catch (Exception unused) {
        }
    }

    public boolean st(int i) {
        return (this.ix & i) == i;
    }
}
