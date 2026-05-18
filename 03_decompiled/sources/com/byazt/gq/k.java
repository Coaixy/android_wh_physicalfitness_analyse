package com.byazt.gq;

import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import java.util.concurrent.TimeUnit;

@com.byazt.od.st(st = {0, 1, 277, 44})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class k {
    public final boolean ax;
    public final boolean dm;
    public final boolean eb;
    public final boolean ek;
    public final boolean k;
    public String l;
    public final boolean lg;
    public final boolean m;
    public final int mi;
    public final int re;
    public final int sl;
    public final boolean t;
    public final int v;
    public static final k st = new st().st().l();
    public static final k ix = new st().ix().st(Integer.MAX_VALUE, TimeUnit.SECONDS).l();

    @com.byazt.od.st(st = {0, 1, 277, MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_SAVED_HOST_TIME})
    public static final class st {
        public boolean dm;
        public boolean ix;
        public boolean mi;
        public boolean re;
        public boolean st;
        public int l = -1;
        public int k = -1;
        public int eb = -1;

        public st ix() {
            this.re = true;
            return this;
        }

        public k l() {
            return new k(this);
        }

        public st st() {
            this.st = true;
            return this;
        }

        public st st(int i, TimeUnit timeUnit) {
            if (i < 0) {
                throw new IllegalArgumentException("maxStale < 0: ".concat(String.valueOf(i)));
            }
            long seconds = timeUnit.toSeconds(i);
            this.k = seconds > 2147483647L ? Integer.MAX_VALUE : (int) seconds;
            return this;
        }
    }

    private k(boolean z, boolean z2, int i, int i2, boolean z3, boolean z4, boolean z5, int i3, int i4, boolean z6, boolean z7, boolean z8, String str) {
        this.k = z;
        this.eb = z2;
        this.re = i;
        this.mi = i2;
        this.dm = z3;
        this.lg = z4;
        this.m = z5;
        this.v = i3;
        this.sl = i4;
        this.t = z6;
        this.ax = z7;
        this.ek = z8;
        this.l = str;
    }

    private String v() {
        StringBuilder sb = new StringBuilder();
        if (this.k) {
            sb.append("no-cache, ");
        }
        if (this.eb) {
            sb.append("no-store, ");
        }
        if (this.re != -1) {
            sb.append("max-age=");
            sb.append(this.re);
            sb.append(", ");
        }
        if (this.mi != -1) {
            sb.append("s-maxage=");
            sb.append(this.mi);
            sb.append(", ");
        }
        if (this.dm) {
            sb.append("private, ");
        }
        if (this.lg) {
            sb.append("public, ");
        }
        if (this.m) {
            sb.append("must-revalidate, ");
        }
        if (this.v != -1) {
            sb.append("max-stale=");
            sb.append(this.v);
            sb.append(", ");
        }
        if (this.sl != -1) {
            sb.append("min-fresh=");
            sb.append(this.sl);
            sb.append(", ");
        }
        if (this.t) {
            sb.append("only-if-cached, ");
        }
        if (this.ax) {
            sb.append("no-transform, ");
        }
        if (this.ek) {
            sb.append("immutable, ");
        }
        if (sb.length() == 0) {
            return "";
        }
        sb.delete(sb.length() - 2, sb.length());
        return sb.toString();
    }

    public int dm() {
        return this.sl;
    }

    public boolean eb() {
        return this.lg;
    }

    public boolean ix() {
        return this.eb;
    }

    public boolean k() {
        return this.dm;
    }

    public int l() {
        return this.re;
    }

    public boolean lg() {
        return this.t;
    }

    public boolean m() {
        return this.ek;
    }

    public int mi() {
        return this.v;
    }

    public boolean re() {
        return this.m;
    }

    public boolean st() {
        return this.k;
    }

    public String toString() {
        String str = this.l;
        if (str != null) {
            return str;
        }
        String v = v();
        this.l = v;
        return v;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0042  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.byazt.gq.k st(com.byazt.gq.f r22) {
        /*
            Method dump skipped, instructions count: 325
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.gq.k.st(com.byazt.gq.f):com.byazt.gq.k");
    }

    public k(st stVar) {
        this.k = stVar.st;
        this.eb = stVar.ix;
        this.re = stVar.l;
        this.mi = -1;
        this.dm = false;
        this.lg = false;
        this.m = false;
        this.v = stVar.k;
        this.sl = stVar.eb;
        this.t = stVar.re;
        this.ax = stVar.mi;
        this.ek = stVar.dm;
    }
}
