package com.byazt.jk;

import com.byazt.dt.dm;
import com.byazt.gq.ab;
import com.byazt.gq.dw;
import com.byazt.gq.f;
import com.byazt.gq.g;
import com.byazt.gq.x;
import com.byazt.gq.z;
import com.byazt.iq.f;
import com.byazt.iq.q;
import com.byazt.iq.sl;
import com.byazt.jk.l;
import com.google.common.net.HttpHeaders;
import com.tencent.smtt.sdk.TbsListener;
import java.io.IOException;
import java.util.concurrent.TimeUnit;

@com.byazt.od.st(st = {0, 1, 241, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public final class st implements g {
    public final re st;

    public st(re reVar) {
        this.st = reVar;
    }

    @Override // com.byazt.gq.g
    public z st(g.st stVar) throws IOException {
        re reVar = this.st;
        z st = reVar != null ? reVar.st(stVar.st()) : null;
        l st2 = new l.st(System.currentTimeMillis(), stVar.st(), st).st();
        dw dwVar = st2.st;
        z zVar = st2.ix;
        if (st != null && zVar == null) {
            com.byazt.jj.l.st(st.dm());
        }
        if (dwVar == null && zVar == null) {
            return new z.st().st(stVar.st()).st(x.HTTP_1_1).st(TbsListener.ErrorCode.INFO_CODE_MINIQB_STARTMINIQBTOLOADURL_FAILED).st("Unsatisfiable Request (only-if-cached)").st(com.byazt.jj.l.l).st(-1L).ix(System.currentTimeMillis()).st();
        }
        if (dwVar == null) {
            return zVar.lg().ix(st(zVar)).st();
        }
        try {
            z st3 = stVar.st(dwVar);
            if (st3 == null && st != null) {
            }
            if (zVar != null) {
                if (st3.l() == 304) {
                    z st4 = zVar.lg().st(st(zVar.mi(), st3.mi())).st(st3.t()).ix(st3.ax()).ix(st(zVar)).st(st(st3)).st();
                    st3.dm().close();
                    this.st.update(zVar, st4);
                    return st4;
                }
                com.byazt.jj.l.st(zVar.dm());
            }
            z st5 = st3.lg().ix(st(zVar)).st(st(st3)).st();
            if (this.st != null) {
                if (com.byazt.dt.eb.l(st5) && l.st(st5, dwVar)) {
                    return st(this.st.st(st5), st5);
                }
                com.byazt.dt.re.st(dwVar.ix());
            }
            return st5;
        } finally {
            if (st != null) {
                com.byazt.jj.l.st(st.dm());
            }
        }
    }

    private static z st(z zVar) {
        return (zVar == null || zVar.dm() == null) ? zVar : zVar.lg().st((ab) null).st();
    }

    private z st(final ix ixVar, z zVar) throws IOException {
        f st;
        if (ixVar == null || (st = ixVar.st()) == null) {
            return zVar;
        }
        final com.byazt.iq.eb l = zVar.dm().l();
        final com.byazt.iq.k st2 = sl.st(st);
        return zVar.lg().st(new dm(zVar.st("Content-Type"), zVar.dm().ix(), sl.st(new q() { // from class: com.byazt.jk.st.1
            public boolean st;

            @Override // com.byazt.iq.q, java.io.Closeable, java.lang.AutoCloseable
            public void close() throws IOException {
                if (!this.st && !com.byazt.jj.l.st(this, 100, TimeUnit.MILLISECONDS)) {
                    this.st = true;
                }
                l.close();
            }

            @Override // com.byazt.iq.q
            public long st(com.byazt.iq.l lVar, long j) throws IOException {
                try {
                    long st3 = l.st(lVar, j);
                    if (st3 != -1) {
                        lVar.st(st2.l(), lVar.ix() - st3, st3);
                        st2.jf();
                        return st3;
                    }
                    if (!this.st) {
                        this.st = true;
                        st2.close();
                    }
                    return -1L;
                } catch (IOException e) {
                    if (!this.st) {
                        this.st = true;
                    }
                    throw e;
                }
            }

            @Override // com.byazt.iq.q
            public com.byazt.iq.g st() {
                return l.st();
            }
        }))).st();
    }

    private static com.byazt.gq.f st(com.byazt.gq.f fVar, com.byazt.gq.f fVar2) {
        f.st stVar = new f.st();
        int st = fVar.st();
        for (int i = 0; i < st; i++) {
            String st2 = fVar.st(i);
            String ix = fVar.ix(i);
            if ((!HttpHeaders.WARNING.equalsIgnoreCase(st2) || !ix.startsWith("1")) && (!st(st2) || fVar2.st(st2) == null)) {
                com.byazt.jj.st.st.st(stVar, st2, ix);
            }
        }
        int st3 = fVar2.st();
        for (int i2 = 0; i2 < st3; i2++) {
            String st4 = fVar2.st(i2);
            if (!"Content-Length".equalsIgnoreCase(st4) && st(st4)) {
                com.byazt.jj.st.st.st(stVar, st4, fVar2.ix(i2));
            }
        }
        return stVar.st();
    }

    public static boolean st(String str) {
        return ("Connection".equalsIgnoreCase(str) || HttpHeaders.KEEP_ALIVE.equalsIgnoreCase(str) || "Proxy-Authenticate".equalsIgnoreCase(str) || "Proxy-Authorization".equalsIgnoreCase(str) || HttpHeaders.TE.equalsIgnoreCase(str) || "Trailers".equalsIgnoreCase(str) || HttpHeaders.TRANSFER_ENCODING.equalsIgnoreCase(str) || HttpHeaders.UPGRADE.equalsIgnoreCase(str)) ? false : true;
    }
}
