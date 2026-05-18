package com.byazt.gq;

import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@com.byazt.od.st(st = {0, 1, 277, 171})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class i extends gi {
    public final com.byazt.iq.re lg;
    public final jf m;
    public final List<ix> sl;
    public long t = -1;
    public final jf v;
    public static final jf st = jf.st("multipart/mixed");
    public static final jf ix = jf.st("multipart/alternative");
    public static final jf l = jf.st("multipart/digest");
    public static final jf k = jf.st("multipart/parallel");
    public static final jf eb = jf.st("multipart/form-data");
    public static final byte[] re = {58, 32};
    public static final byte[] mi = {13, 10};
    public static final byte[] dm = {45, 45};

    @com.byazt.od.st(st = {0, 1, 277, MediaPlayer.MEDIA_PLAYER_OPTION_AV_NO_SYNC_THRESHOLD})
    public static final class st {
        public jf ix;
        public final List<ix> l;
        public final com.byazt.iq.re st;

        public st() {
            this(UUID.randomUUID().toString());
        }

        public st st(jf jfVar) {
            if (jfVar == null) {
                throw new NullPointerException("type == null");
            }
            if (!jfVar.st().equals("multipart")) {
                throw new IllegalArgumentException("multipart != ".concat(String.valueOf(jfVar)));
            }
            this.ix = jfVar;
            return this;
        }

        public st(String str) {
            this.ix = i.st;
            this.l = new ArrayList();
            this.st = com.byazt.iq.re.st(str);
        }

        public st st(String str, String str2, gi giVar) {
            return st(ix.st(str, str2, giVar));
        }

        public st st(ix ixVar) {
            if (ixVar != null) {
                this.l.add(ixVar);
                return this;
            }
            throw new NullPointerException("part == null");
        }

        public i st() {
            if (!this.l.isEmpty()) {
                return new i(this.st, this.ix, this.l);
            }
            throw new IllegalStateException("Multipart body must have at least one part.");
        }
    }

    public i(com.byazt.iq.re reVar, jf jfVar, List<ix> list) {
        this.lg = reVar;
        this.m = jfVar;
        this.v = jf.st(jfVar + "; boundary=" + reVar.st());
        this.sl = com.byazt.jj.l.st(list);
    }

    @Override // com.byazt.gq.gi
    public long ix() throws IOException {
        long j = this.t;
        if (j != -1) {
            return j;
        }
        long st2 = st((com.byazt.iq.k) null, true);
        this.t = st2;
        return st2;
    }

    @Override // com.byazt.gq.gi
    public jf st() {
        return this.v;
    }

    @Override // com.byazt.gq.gi
    public void st(com.byazt.iq.k kVar) throws IOException {
        st(kVar, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private long st(com.byazt.iq.k kVar, boolean z) throws IOException {
        com.byazt.iq.l lVar;
        if (z) {
            kVar = new com.byazt.iq.l();
            lVar = kVar;
        } else {
            lVar = 0;
        }
        int size = this.sl.size();
        long j = 0;
        for (int i = 0; i < size; i++) {
            ix ixVar = this.sl.get(i);
            f fVar = ixVar.st;
            gi giVar = ixVar.ix;
            kVar.l(dm);
            kVar.ix(this.lg);
            kVar.l(mi);
            if (fVar != null) {
                int st2 = fVar.st();
                for (int i2 = 0; i2 < st2; i2++) {
                    kVar.ix(fVar.st(i2)).l(re).ix(fVar.ix(i2)).l(mi);
                }
            }
            jf st3 = giVar.st();
            if (st3 != null) {
                kVar.ix("Content-Type: ").ix(st3.toString()).l(mi);
            }
            long ix2 = giVar.ix();
            if (ix2 != -1) {
                kVar.ix("Content-Length: ").sl(ix2).l(mi);
            } else if (z) {
                lVar.f();
                return -1L;
            }
            byte[] bArr = mi;
            kVar.l(bArr);
            if (z) {
                j += ix2;
            } else {
                giVar.st(kVar);
            }
            kVar.l(bArr);
        }
        byte[] bArr2 = dm;
        kVar.l(bArr2);
        kVar.ix(this.lg);
        kVar.l(bArr2);
        kVar.l(mi);
        if (!z) {
            return j;
        }
        long ix3 = j + lVar.ix();
        lVar.f();
        return ix3;
    }

    @com.byazt.od.st(st = {0, 1, 277, 278})
    public static final class ix {
        public final gi ix;
        public final f st;

        private ix(f fVar, gi giVar) {
            this.st = fVar;
            this.ix = giVar;
        }

        public static ix st(f fVar, gi giVar) {
            if (giVar == null) {
                throw new NullPointerException("body == null");
            }
            if (fVar != null && fVar.st("Content-Type") != null) {
                throw new IllegalArgumentException("Unexpected header: Content-Type");
            }
            if (fVar == null || fVar.st("Content-Length") == null) {
                return new ix(fVar, giVar);
            }
            throw new IllegalArgumentException("Unexpected header: Content-Length");
        }

        public static ix st(String str, String str2, gi giVar) {
            if (str != null) {
                StringBuilder sb = new StringBuilder("form-data; name=");
                i.st(sb, str);
                if (str2 != null) {
                    sb.append("; filename=");
                    i.st(sb, str2);
                }
                return st(f.st("Content-Disposition", sb.toString()), giVar);
            }
            throw new NullPointerException("name == null");
        }
    }

    public static StringBuilder st(StringBuilder sb, String str) {
        sb.append('\"');
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char charAt = str.charAt(i);
            if (charAt == '\n') {
                sb.append("%0A");
            } else if (charAt == '\r') {
                sb.append("%0D");
            } else if (charAt != '\"') {
                sb.append(charAt);
            } else {
                sb.append("%22");
            }
        }
        sb.append('\"');
        return sb;
    }
}
