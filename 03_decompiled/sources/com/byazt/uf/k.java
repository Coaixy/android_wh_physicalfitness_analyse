package com.byazt.uf;

import com.byazt.uf.l;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_STALL_COUNTER, 44})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class k<T extends l> {
    public BlockingQueue<T> ix = new LinkedBlockingQueue();
    public int st;

    private k(int i) {
        this.st = i;
    }

    public static k st(int i) {
        return new k(i);
    }

    public T st() {
        return this.ix.poll();
    }

    public boolean st(T t) {
        if (t == null) {
            return false;
        }
        t.st();
        if (this.ix.size() >= this.st) {
            return false;
        }
        return this.ix.offer(t);
    }
}
