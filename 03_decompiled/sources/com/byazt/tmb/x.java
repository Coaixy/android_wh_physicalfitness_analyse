package com.byazt.tmb;

import android.util.SparseArray;
import com.byazt.rv.k;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 167, MediaPlayer.MEDIA_PLAYER_OPTION_SET_ORIGINAL_RETRY})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class x implements com.byazt.xf.l {
    public final String ax;
    public final int dm;
    public final byte e;
    public final long eb;
    public final boolean ek;
    public String f;
    public JSONObject g;
    public final float ix;
    public SparseArray<k.st> iy;
    public final float k;
    public final float l;
    public final int lg;
    public final int m;
    public final int mi;
    public int q;
    public final long re;
    public final String sl;
    public final float st;
    public final String t;
    public final String v;

    @com.byazt.od.st(st = {0, 1, 167, 1466})
    public static class st {
        public String ax;
        public int dm;
        public boolean e;
        public float eb;
        public String ek;
        public String f;
        public long ix;
        public JSONObject iy;
        public float k;
        public long l;
        public int lg;
        public int m;
        public float mi;
        public float re;
        public String sl;
        public String t;
        public int v;
        public SparseArray<k.st> st = new SparseArray<>();
        public int q = -1;
        public byte g = 0;

        public st eb(String str) {
            this.f = str;
            return this;
        }

        public st ix(long j) {
            this.l = j;
            return this;
        }

        public st k(float f) {
            this.mi = f;
            return this;
        }

        public st l(float f) {
            this.re = f;
            return this;
        }

        public st st(byte b) {
            this.g = b;
            return this;
        }

        public st eb(int i) {
            this.q = i;
            return this;
        }

        public st ix(float f) {
            this.eb = f;
            return this;
        }

        public st k(int i) {
            this.v = i;
            return this;
        }

        public st l(int i) {
            this.m = i;
            return this;
        }

        public st st(boolean z) {
            this.e = z;
            return this;
        }

        public st ix(int i) {
            this.lg = i;
            return this;
        }

        public st k(String str) {
            this.ek = str;
            return this;
        }

        public st l(String str) {
            this.ax = str;
            return this;
        }

        public st st(long j) {
            this.ix = j;
            return this;
        }

        public st ix(String str) {
            this.t = str;
            return this;
        }

        public st st(float f) {
            this.k = f;
            return this;
        }

        public st st(int i) {
            this.dm = i;
            return this;
        }

        public st st(String str) {
            this.sl = str;
            return this;
        }

        public st st(SparseArray<k.st> sparseArray) {
            this.st = sparseArray;
            return this;
        }

        public st st(JSONObject jSONObject) {
            this.iy = jSONObject;
            return this;
        }

        public x st() {
            return new x(this);
        }
    }

    public JSONObject st() {
        if (this.g == null) {
            this.g = new JSONObject();
        }
        return this.g;
    }

    private x(st stVar) {
        this.q = -1;
        this.st = stVar.mi;
        this.ix = stVar.re;
        this.l = stVar.eb;
        this.k = stVar.k;
        this.eb = stVar.l;
        this.re = stVar.ix;
        this.mi = stVar.dm;
        this.dm = stVar.lg;
        this.lg = stVar.m;
        this.m = stVar.v;
        this.v = stVar.sl;
        this.iy = stVar.st;
        this.ek = stVar.e;
        this.g = stVar.iy;
        this.sl = stVar.t;
        this.t = stVar.ax;
        this.ax = stVar.ek;
        this.f = stVar.f;
        this.q = stVar.q;
        this.e = stVar.g;
    }
}
