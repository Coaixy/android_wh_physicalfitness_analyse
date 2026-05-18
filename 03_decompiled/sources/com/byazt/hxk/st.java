package com.byazt.hxk;

import com.byazt.hd.ax;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_DELAY_BUFFERING_UPDATE, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st {
    public int eb;
    public int ix;
    public String k;
    public String l;
    public int mi;
    public int re;
    public int st;

    public void eb(int i) {
        this.re = i;
    }

    public void ix(int i) {
        this.st = i;
    }

    public void k(int i) {
        this.eb = i;
    }

    public void l(int i) {
        this.ix = i;
    }

    public String st() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("reason", this.st);
            jSONObject.put("fill_error_code", this.ix);
            jSONObject.put("fill_error_msg", this.l);
            jSONObject.put("mediation_rit", this.k);
            jSONObject.put("load_sort", this.eb);
            jSONObject.put("show_sort", this.re);
            jSONObject.put("has_shown", this.mi);
            return jSONObject.toString();
        } catch (JSONException e) {
            ax.st(e);
            return "{\"name\": \"json err\"}";
        }
    }

    public void ix(String str) {
        this.k = str;
    }

    public void st(int i) {
        this.mi = i;
    }

    public void st(String str) {
        this.l = str;
    }
}
