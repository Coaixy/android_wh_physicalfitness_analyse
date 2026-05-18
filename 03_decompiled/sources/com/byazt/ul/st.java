package com.byazt.ul;

import android.content.Context;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import java.util.concurrent.atomic.AtomicBoolean;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_SIDX_AUDIO_WINDOW_SIZE, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st implements eb {
    public int ax;
    public com.byazt.cu.st dm;
    public com.byazt.cu.st eb;
    public int ek;
    public v ix;
    public Context k;
    public String l;
    public com.byazt.cu.st lg;
    public boolean m;
    public com.byazt.cu.st mi;
    public com.byazt.cu.st re;
    public AtomicBoolean sl;
    public re st;
    public int t;
    public k v;

    @com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_SIDX_AUDIO_WINDOW_SIZE, 230})
    /* renamed from: com.byazt.ul.st$st, reason: collision with other inner class name */
    public static class C0288st {
        public re dm;
        public com.byazt.cu.st eb;
        public com.byazt.cu.st ix;
        public com.byazt.cu.st k;
        public com.byazt.cu.st l;
        public k mi;
        public boolean re;
        public String sl;
        public v st;
        public Context t;
        public final AtomicBoolean lg = new AtomicBoolean(false);
        public int m = 5000;
        public int v = 10;
        public int ax = -1;

        public C0288st ix(boolean z) {
            this.re = z;
            return this;
        }

        public C0288st l(com.byazt.cu.st stVar) {
            this.k = stVar;
            return this;
        }

        public C0288st st(Context context) {
            this.t = context;
            return this;
        }

        public C0288st ix(com.byazt.cu.st stVar) {
            this.l = stVar;
            return this;
        }

        public C0288st st(String str) {
            this.sl = str;
            return this;
        }

        public C0288st st(int i) {
            this.ax = i;
            return this;
        }

        public C0288st st(boolean z) {
            this.lg.set(z);
            return this;
        }

        public C0288st st(re reVar) {
            this.dm = reVar;
            return this;
        }

        public C0288st st(k kVar) {
            this.mi = kVar;
            return this;
        }

        public C0288st st(com.byazt.cu.st stVar) {
            this.ix = stVar;
            return this;
        }

        public C0288st st(v vVar) {
            this.st = vVar;
            return this;
        }

        public st st() {
            st stVar = new st();
            stVar.ix = this.st;
            stVar.eb = this.ix;
            stVar.re = this.l;
            stVar.mi = this.k;
            stVar.dm = this.eb;
            stVar.m = this.re;
            stVar.v = this.mi;
            stVar.st = this.dm;
            stVar.sl = this.lg;
            stVar.l = this.sl;
            stVar.k = this.t;
            stVar.ax = this.v;
            stVar.t = this.m;
            stVar.ek = this.ax;
            return stVar;
        }
    }

    @Override // com.byazt.ul.eb
    public com.byazt.cu.st dm() {
        return this.re;
    }

    @Override // com.byazt.ul.eb
    public String eb() {
        return this.l;
    }

    @Override // com.byazt.ul.eb
    public Context getContext() {
        return this.k;
    }

    @Override // com.byazt.ul.eb
    public com.byazt.cu.st lg() {
        return this.mi;
    }

    @Override // com.byazt.ul.eb
    public v m() {
        return this.ix;
    }

    @Override // com.byazt.ul.eb
    public com.byazt.cu.st mi() {
        return this.eb;
    }

    @Override // com.byazt.ul.eb
    public com.byazt.cu.st re() {
        return this.lg;
    }

    @Override // com.byazt.ul.eb
    public int sl() {
        return this.ek;
    }

    @Override // com.byazt.ul.eb
    public boolean v() {
        return this.m;
    }

    private st() {
        this.sl = new AtomicBoolean(false);
        this.t = 200;
        this.ax = 10;
        this.ek = -1;
    }

    @Override // com.byazt.ul.eb
    public k k() {
        return this.v;
    }

    @Override // com.byazt.ul.eb
    public re ix() {
        return this.st;
    }

    @Override // com.byazt.ul.eb
    public boolean l() {
        return this.sl.get();
    }

    @Override // com.byazt.ul.eb
    public com.byazt.cu.st st() {
        return this.dm;
    }

    @Override // com.byazt.ul.eb
    public void st(re reVar) {
        this.st = reVar;
    }

    @Override // com.byazt.ul.eb
    public void st(boolean z) {
        this.sl.set(z);
    }
}
