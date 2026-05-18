package com.byazt.nu;

import com.bykv.vk.component.ttvideo.player.MediaPlayer;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_MAX_RETRANSMISSION_TIME_MS, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st {
    public int eb;
    public String ix;
    public int k;
    public long l;
    public String st;

    public st(String str, String str2, long j) {
        this.k = -1;
        this.eb = -1;
        this.st = str;
        this.ix = str2;
        this.l = j;
    }

    public int eb() {
        return this.eb;
    }

    public String ix() {
        return this.st;
    }

    public int k() {
        return this.k;
    }

    public long l() {
        return this.l;
    }

    public String st() {
        return this.ix;
    }

    public void st(int i) {
        this.eb = i;
    }

    public st(String str, String str2, long j, int i) {
        this.eb = -1;
        this.st = str;
        this.ix = str2;
        this.l = j;
        this.k = i;
    }
}
