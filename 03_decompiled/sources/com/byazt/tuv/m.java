package com.byazt.tuv;

import androidx.annotation.NonNull;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

@com.byazt.od.st(st = {0, 1, 1273, 104})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class m {

    @NonNull
    public final Map<String, Integer> ax;
    public final int dm;
    public final int eb;
    public final int ix;
    public final int k;
    public final int l;
    public final int lg;
    public final int m;
    public final int mi;
    public final int re;
    public final int sl;
    public final int st;
    public final int t;
    public final int v;

    @com.byazt.od.st(st = {0, 1, 1273, MediaPlayer.MEDIA_PLAYER_OPTION_COLOR_SPACE})
    public static class st {

        @NonNull
        public Map<String, Integer> ax;
        public int dm;
        public int eb;
        public int ix;
        public int k;
        public int l;
        public int lg;
        public int m;
        public int mi;
        public int re;
        public int sl;
        public int st;
        public int t;
        public int v;

        public st(int i) {
            this.ax = Collections.emptyMap();
            this.st = i;
            this.ax = new HashMap();
        }

        @NonNull
        public st dm(int i) {
            this.mi = i;
            return this;
        }

        @NonNull
        public st eb(int i) {
            this.sl = i;
            return this;
        }

        @NonNull
        public st ix(int i) {
            this.lg = i;
            return this;
        }

        @NonNull
        public st k(int i) {
            this.v = i;
            return this;
        }

        @NonNull
        public st l(int i) {
            this.m = i;
            return this;
        }

        @NonNull
        public st lg(int i) {
            this.l = i;
            return this;
        }

        @NonNull
        public st m(int i) {
            this.k = i;
            return this;
        }

        @NonNull
        public st mi(int i) {
            this.dm = i;
            return this;
        }

        @NonNull
        public st re(int i) {
            this.re = i;
            return this;
        }

        @NonNull
        public st st(int i) {
            this.ix = i;
            return this;
        }

        @NonNull
        public st v(int i) {
            this.eb = i;
            return this;
        }

        @NonNull
        public st st(Map<String, Integer> map) {
            if (map != null) {
                this.ax = new HashMap(map);
            }
            return this;
        }

        @NonNull
        public m st() {
            return new m(this);
        }
    }

    public m(@NonNull st stVar) {
        this.st = stVar.st;
        this.ix = stVar.ix;
        this.l = stVar.l;
        this.k = stVar.k;
        this.eb = stVar.eb;
        this.re = stVar.re;
        this.mi = stVar.mi;
        this.dm = stVar.dm;
        this.ax = stVar.ax;
        this.lg = stVar.m;
        this.m = stVar.v;
        this.v = stVar.sl;
        this.sl = stVar.lg;
        this.t = stVar.t;
    }

    public static m st(com.byazt.ml.k kVar) {
        if (kVar == null) {
            return null;
        }
        st stVar = new st(kVar.st());
        stVar.st(kVar.ix()).m(kVar.k()).lg(kVar.l()).l(kVar.lg()).k(kVar.m()).eb(kVar.v()).re(kVar.re()).dm(kVar.mi()).v(kVar.eb()).ix(kVar.sl()).mi(kVar.dm()).st(kVar.t());
        return stVar.st();
    }

    public static com.byazt.ejk.st st(m mVar) {
        if (mVar != null) {
            return new com.byazt.ejk.st(mVar);
        }
        return null;
    }
}
