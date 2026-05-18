package com.byazt.tmb;

import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import java.util.Map;

@com.byazt.od.st(st = {0, 1, 167, MediaPlayer.MEDIA_PLAYER_OPTION_SET_TRACK_VOLUME})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class sl extends com.byazt.uj.l {
    public re st;

    public sl(zw zwVar) {
        if (zwVar == null) {
            return;
        }
        this.st = zwVar.yx();
    }

    @Override // com.byazt.uj.l
    public String dm() {
        re reVar = this.st;
        if (reVar == null) {
            return null;
        }
        return reVar.v();
    }

    @Override // com.byazt.uj.l
    public Map<String, String> eb() {
        re reVar = this.st;
        if (reVar == null) {
            return null;
        }
        return reVar.st();
    }

    @Override // com.byazt.uj.l
    public String ix() {
        re reVar = this.st;
        return reVar == null ? "" : reVar.eb();
    }

    @Override // com.byazt.uj.l
    public String k() {
        re reVar = this.st;
        return reVar == null ? "" : reVar.dm();
    }

    @Override // com.byazt.uj.l
    public String l() {
        re reVar = this.st;
        return reVar == null ? "" : reVar.mi();
    }

    @Override // com.byazt.uj.l
    public String lg() {
        re reVar = this.st;
        if (reVar == null) {
            return null;
        }
        return reVar.m();
    }

    @Override // com.byazt.uj.l
    public String mi() {
        re reVar = this.st;
        if (reVar == null) {
            return null;
        }
        return reVar.lg();
    }

    @Override // com.byazt.uj.l
    public String re() {
        re reVar = this.st;
        if (reVar == null) {
            return null;
        }
        return reVar.ix();
    }

    @Override // com.byazt.uj.l
    public String st() {
        re reVar = this.st;
        return reVar == null ? "" : reVar.ax();
    }
}
