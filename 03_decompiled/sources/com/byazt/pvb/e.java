package com.byazt.pvb;

import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_DEMUXER_BEGIN_TIME, 106})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class e {
    public e eb;
    public int ix;
    public e k;
    public JSONObject l;
    public com.byazt.lr.l st;

    public int ix() {
        return this.ix;
    }

    public e k() {
        return this.k;
    }

    public JSONObject l() {
        return this.l;
    }

    public com.byazt.lr.l st() {
        return this.st;
    }

    public String toString() {
        return "UGenEvent{mWidget=" + this.st + ", mEventType=" + this.ix + ", mEvent=" + this.l + '}';
    }

    public void ix(e eVar) {
        this.eb = eVar;
    }

    public void st(com.byazt.lr.l lVar) {
        this.st = lVar;
    }

    public void st(int i) {
        this.ix = i;
    }

    public void st(JSONObject jSONObject) {
        this.l = jSONObject;
    }

    public void st(e eVar) {
        this.k = eVar;
    }
}
