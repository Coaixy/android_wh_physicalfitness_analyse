package com.byazt.gq;

import com.byazt.gq.f;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import java.io.Closeable;

@com.byazt.od.st(st = {0, 1, 277, MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_PERFER_VIDEO})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class z implements Closeable {
    public final z dm;
    public final iy eb;
    public final x ix;
    public final String k;
    public final int l;
    public final z lg;
    public final z m;
    public final ab mi;
    public final f re;
    public final long sl;
    public final dw st;
    public volatile k t;
    public final long v;

    @com.byazt.od.st(st = {0, 1, 277, 978})
    public static class st {
        public z dm;
        public iy eb;
        public x ix;
        public String k;
        public int l;
        public z lg;
        public z m;
        public ab mi;
        public f.st re;
        public long sl;
        public dw st;
        public long v;

        public st() {
            this.l = -1;
            this.re = new f.st();
        }

        private void k(z zVar) {
            if (zVar.mi != null) {
                throw new IllegalArgumentException("priorResponse.body != null");
            }
        }

        public st ix(z zVar) {
            if (zVar != null) {
                st("cacheResponse", zVar);
            }
            this.lg = zVar;
            return this;
        }

        public st l(z zVar) {
            if (zVar != null) {
                k(zVar);
            }
            this.m = zVar;
            return this;
        }

        public st st(dw dwVar) {
            this.st = dwVar;
            return this;
        }

        public st st(x xVar) {
            this.ix = xVar;
            return this;
        }

        public st ix(long j) {
            this.sl = j;
            return this;
        }

        public st st(int i) {
            this.l = i;
            return this;
        }

        public st(z zVar) {
            this.l = -1;
            this.st = zVar.st;
            this.ix = zVar.ix;
            this.l = zVar.l;
            this.k = zVar.k;
            this.eb = zVar.eb;
            this.re = zVar.re.ix();
            this.mi = zVar.mi;
            this.dm = zVar.dm;
            this.lg = zVar.lg;
            this.m = zVar.m;
            this.v = zVar.v;
            this.sl = zVar.sl;
        }

        public st st(String str) {
            this.k = str;
            return this;
        }

        public st st(iy iyVar) {
            this.eb = iyVar;
            return this;
        }

        public st st(String str, String str2) {
            this.re.st(str, str2);
            return this;
        }

        public st st(f fVar) {
            this.re = fVar.ix();
            return this;
        }

        public st st(ab abVar) {
            this.mi = abVar;
            return this;
        }

        public st st(z zVar) {
            if (zVar != null) {
                st("networkResponse", zVar);
            }
            this.dm = zVar;
            return this;
        }

        private void st(String str, z zVar) {
            if (zVar.mi == null) {
                if (zVar.dm == null) {
                    if (zVar.lg == null) {
                        if (zVar.m == null) {
                            return;
                        }
                        throw new IllegalArgumentException(str + ".priorResponse != null");
                    }
                    throw new IllegalArgumentException(str + ".cacheResponse != null");
                }
                throw new IllegalArgumentException(str + ".networkResponse != null");
            }
            throw new IllegalArgumentException(str + ".body != null");
        }

        public st st(long j) {
            this.v = j;
            return this;
        }

        public z st() {
            if (this.st != null) {
                if (this.ix != null) {
                    if (this.l >= 0) {
                        if (this.k != null) {
                            return new z(this);
                        }
                        throw new IllegalStateException("message == null");
                    }
                    throw new IllegalStateException("code < 0: " + this.l);
                }
                throw new IllegalStateException("protocol == null");
            }
            throw new IllegalStateException("request == null");
        }
    }

    public z(st stVar) {
        this.st = stVar.st;
        this.ix = stVar.ix;
        this.l = stVar.l;
        this.k = stVar.k;
        this.eb = stVar.eb;
        this.re = stVar.re.st();
        this.mi = stVar.mi;
        this.dm = stVar.dm;
        this.lg = stVar.lg;
        this.m = stVar.m;
        this.v = stVar.v;
        this.sl = stVar.sl;
    }

    public long ax() {
        return this.sl;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        ab abVar = this.mi;
        if (abVar == null) {
            throw new IllegalStateException("response is not eligible for a body and must not be closed");
        }
        abVar.close();
    }

    public ab dm() {
        return this.mi;
    }

    public String eb() {
        return this.k;
    }

    public qj ek() {
        dw dwVar = this.st;
        if (dwVar == null) {
            return null;
        }
        return dwVar.re;
    }

    public x ix() {
        return this.ix;
    }

    public boolean k() {
        int i = this.l;
        return i >= 200 && i < 300;
    }

    public int l() {
        return this.l;
    }

    public st lg() {
        return new st(this);
    }

    public z m() {
        return this.dm;
    }

    public f mi() {
        return this.re;
    }

    public iy re() {
        return this.eb;
    }

    public k sl() {
        k kVar = this.t;
        if (kVar != null) {
            return kVar;
        }
        k st2 = k.st(this.re);
        this.t = st2;
        return st2;
    }

    public dw st() {
        return this.st;
    }

    public long t() {
        return this.v;
    }

    public String toString() {
        return "Response{protocol=" + this.ix + ", code=" + this.l + ", message=" + this.k + ", url=" + this.st.st() + '}';
    }

    public z v() {
        return this.m;
    }

    public String st(String str) {
        return st(str, null);
    }

    public String st(String str, String str2) {
        String st2 = this.re.st(str);
        return st2 != null ? st2 : str2;
    }
}
