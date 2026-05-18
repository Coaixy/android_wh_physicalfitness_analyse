package com.byazt.np;

import android.text.TextUtils;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 1457, 75})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class mi {
    public JSONObject dm;
    public st eb;
    public String ix;
    public dm k;
    public String l;
    public double lg;
    public int m;
    public List<dm> mi;
    public List<re> re;
    public String st;
    public double v;

    @com.byazt.od.st(st = {0, 1, 1457, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_ENABLE_UNRELIABLE})
    public static class st {
        public List<m> ix = new ArrayList();
        public String st;

        public void st(String str) {
            this.st = str;
        }

        public void st(List<m> list) {
            this.ix = list;
        }
    }

    public boolean dm() {
        st stVar = this.eb;
        return (stVar == null || TextUtils.isEmpty(stVar.st)) ? false : true;
    }

    public List<re> eb() {
        return this.re;
    }

    public int ix() {
        return this.m;
    }

    public List<dm> k() {
        return this.mi;
    }

    public double l() {
        return this.v;
    }

    public List<m> lg() {
        st stVar = this.eb;
        if (stVar == null) {
            return null;
        }
        return stVar.ix;
    }

    public JSONObject mi() {
        return this.dm;
    }

    public String re() {
        return this.l;
    }

    public double st() {
        return this.lg;
    }

    public void eb(String str) {
        this.l = str;
    }

    public void ix(String str) {
        try {
            this.v = Double.valueOf(str).doubleValue();
        } catch (Throwable unused) {
        }
    }

    public void k(String str) {
        this.ix = str;
    }

    public void l(String str) {
        this.st = str;
    }

    public void st(String str) {
        try {
            this.lg = Double.valueOf(str).doubleValue();
        } catch (Throwable unused) {
        }
    }

    public void ix(List<re> list) {
        this.re = list;
    }

    public void st(int i) {
        this.m = i;
    }

    public void st(List<dm> list) {
        this.mi = list;
    }

    public void st(dm dmVar) {
        this.k = dmVar;
    }

    public void st(st stVar) {
        this.eb = stVar;
    }

    public void st(JSONObject jSONObject) {
        this.dm = jSONObject;
    }
}
