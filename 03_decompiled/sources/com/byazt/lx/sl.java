package com.byazt.lx;

import android.os.Bundle;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.concurrent.TimeUnit;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEIDA_PLAYER_OPTION_NATIVE_RENDER_ROTATION_ADAPT, MediaPlayer.MEDIA_PLAYER_OPTION_SET_TRACK_VOLUME})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class sl extends dm implements Cloneable {
    public static final List<t> dm = com.byazt.em.m.st(t.HTTP_2, t.HTTP_1_1);
    public TimeUnit eb;
    public long ix;
    public long k;
    public TimeUnit l;
    public List<t> lg;
    public Set<String> m;
    public TimeUnit mi;
    public long re;
    public List<lg> st;
    public com.byazt.oa.st v;

    public sl() {
        this(new st());
    }

    public st ix() {
        return new st(this);
    }

    public ix st(ax axVar) {
        return null;
    }

    @com.byazt.od.st(st = {0, 1, MediaPlayer.MEIDA_PLAYER_OPTION_NATIVE_RENDER_ROTATION_ADAPT, 1132})
    public static final class st {
        public TimeUnit dm;
        public long eb;
        public com.byazt.oa.st ix;
        public TimeUnit k;
        public long l;
        public List<t> lg;
        public Set<String> m;
        public long mi;
        public TimeUnit re;
        public final List<lg> st;
        public Bundle v;

        public st() {
            this.st = new ArrayList();
            this.l = 10000L;
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            this.k = timeUnit;
            this.eb = 10000L;
            this.re = timeUnit;
            this.mi = 10000L;
            this.dm = timeUnit;
        }

        public st ix(long j, TimeUnit timeUnit) {
            this.eb = j;
            this.re = timeUnit;
            return this;
        }

        public st l(long j, TimeUnit timeUnit) {
            this.mi = j;
            this.dm = timeUnit;
            return this;
        }

        public st st(long j, TimeUnit timeUnit) {
            this.l = j;
            this.k = timeUnit;
            return this;
        }

        public st st(com.byazt.oa.st stVar) {
            this.ix = stVar;
            return this;
        }

        public st st(lg lgVar) {
            this.st.add(lgVar);
            return this;
        }

        public st st(Set<String> set) {
            this.m = set;
            return this;
        }

        public st st(List<t> list) {
            ArrayList arrayList = new ArrayList(list);
            if (arrayList.contains(t.HTTP_1_1)) {
                if (!arrayList.contains(t.HTTP_1_0)) {
                    if (!arrayList.contains(null)) {
                        arrayList.remove(t.SPDY_3);
                        this.lg = Collections.unmodifiableList(arrayList);
                        return this;
                    }
                    throw new IllegalArgumentException("protocols must not contain null");
                }
                throw new IllegalArgumentException("protocols must not contain http/1.0: ".concat(String.valueOf(arrayList)));
            }
            throw new IllegalArgumentException("protocols doesn't contain http/1.1: ".concat(String.valueOf(arrayList)));
        }

        public st(String str) {
            this.st = new ArrayList();
            this.l = 10000L;
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            this.k = timeUnit;
            this.eb = 10000L;
            this.re = timeUnit;
            this.mi = 10000L;
            this.dm = timeUnit;
            this.lg = sl.dm;
        }

        public st st(Bundle bundle) {
            this.v = bundle;
            return this;
        }

        public sl st() {
            if (com.byazt.jb.st.st().ix()) {
                return com.byazt.jb.st.ix(this);
            }
            return com.byazt.jb.st.st(this);
        }

        public st(sl slVar) {
            this.st = new ArrayList();
            this.l = 10000L;
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            this.k = timeUnit;
            this.eb = 10000L;
            this.re = timeUnit;
            this.mi = 10000L;
            this.dm = timeUnit;
            this.l = slVar.ix;
            this.k = slVar.l;
            this.eb = slVar.k;
            this.re = slVar.eb;
            this.mi = slVar.re;
            this.dm = slVar.mi;
            this.lg = slVar.lg;
            this.m = slVar.m;
        }
    }

    public sl(st stVar) {
        this.ix = stVar.l;
        this.k = stVar.eb;
        this.re = stVar.mi;
        this.l = stVar.k;
        this.eb = stVar.re;
        this.mi = stVar.dm;
        this.st = stVar.st;
        this.lg = stVar.lg;
        this.m = stVar.m;
        this.v = stVar.ix;
    }

    public k st() {
        return null;
    }
}
