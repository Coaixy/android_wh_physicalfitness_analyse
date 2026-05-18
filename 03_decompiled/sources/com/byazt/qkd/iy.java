package com.byazt.qkd;

import com.byazt.tmb.zw;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.tencent.smtt.sdk.TbsListener;
import java.util.Map;
import org.json.JSONArray;

@com.byazt.od.st(st = {0, 1, 270, TbsListener.ErrorCode.RENAME_EXCEPTION})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class iy {
    public zw eb;
    public String ix;
    public com.byazt.o.re k;
    public int l;
    public long st;

    @com.byazt.od.st(st = {0, 1, 270, MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_SWITCH_CACHE_TIME})
    public static class st {
        public JSONArray ax;
        public int dm;
        public Map<String, Object> ek;
        public int lg;
        public int m;
        public int sl;
        public int v;
        public long st = 0;
        public long ix = 0;
        public long l = 0;
        public boolean k = false;
        public boolean eb = false;
        public int re = 0;
        public int mi = 0;
        public boolean t = false;

        public boolean ax() {
            return this.k;
        }

        public int dm() {
            return this.lg;
        }

        public Map<String, Object> e() {
            return this.ek;
        }

        public int eb() {
            return this.re;
        }

        public boolean ek() {
            return this.eb;
        }

        public long ix() {
            return this.st;
        }

        public long k() {
            return this.l;
        }

        public long l() {
            return this.ix;
        }

        public int lg() {
            long j = this.l;
            if (j <= 0) {
                return 0;
            }
            return Math.min((int) ((this.st * 100) / j), 100);
        }

        public int m() {
            return this.m;
        }

        public int mi() {
            return this.dm;
        }

        public int re() {
            return this.mi;
        }

        public int sl() {
            return this.sl;
        }

        public void st(JSONArray jSONArray) {
            this.ax = jSONArray;
        }

        public boolean t() {
            return this.t;
        }

        public int v() {
            return this.v;
        }

        public void eb(int i) {
            this.m = i;
        }

        public void ix(long j) {
            this.ix = j;
        }

        public void k(int i) {
            this.lg = i;
        }

        public void l(long j) {
            this.l = j;
        }

        public void re(int i) {
            this.sl = i;
        }

        public JSONArray st() {
            return this.ax;
        }

        public void ix(int i) {
            this.mi = i;
        }

        public void l(int i) {
            this.dm = i;
        }

        public void st(long j) {
            this.st = j;
        }

        public void ix(boolean z) {
            this.k = z;
        }

        public void l(boolean z) {
            this.eb = z;
        }

        public void st(int i) {
            this.re = i;
        }

        public void st(boolean z) {
            this.t = z;
        }

        public void st(Map<String, Object> map) {
            this.ek = map;
        }
    }

    public iy(long j, String str, int i, com.byazt.o.re reVar, zw zwVar) {
        this.st = j;
        this.ix = str;
        this.l = i;
        this.k = reVar;
        this.eb = zwVar;
    }

    public zw eb() {
        return this.eb;
    }

    public String ix() {
        return this.ix;
    }

    public com.byazt.o.re k() {
        return this.k;
    }

    public int l() {
        return this.l;
    }

    public long st() {
        return this.st;
    }
}
