package com.byazt.dt;

import com.byazt.gq.dw;
import com.byazt.gq.g;
import com.byazt.gq.qj;
import com.byazt.gq.z;
import com.byazt.iq.f;
import com.google.common.net.HttpHeaders;
import java.io.IOException;
import java.net.ProtocolException;

@com.byazt.od.st(st = {0, 1, 1320, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class ix implements g {
    public final boolean st;

    @com.byazt.od.st(st = {0, 1, 1320, 29})
    public static final class st extends com.byazt.iq.mi {
        public long st;

        public st(f fVar) {
            super(fVar);
        }

        @Override // com.byazt.iq.mi, com.byazt.iq.f
        public void a_(com.byazt.iq.l lVar, long j) throws IOException {
            super.a_(lVar, j);
            this.st += j;
        }
    }

    public ix(boolean z) {
        this.st = z;
    }

    @Override // com.byazt.gq.g
    public z st(g.st stVar) throws IOException {
        qj qjVar;
        mi miVar = (mi) stVar;
        l mi = miVar.mi();
        com.byazt.jg.mi re = miVar.re();
        com.byazt.jg.l lVar = (com.byazt.jg.l) miVar.eb();
        dw st2 = miVar.st();
        long currentTimeMillis = System.currentTimeMillis();
        if (st2 != null && (qjVar = st2.re) != null) {
            qjVar.st(currentTimeMillis);
        }
        miVar.call();
        mi.st(st2);
        miVar.call();
        z.st stVar2 = null;
        if (re.l(st2.ix()) && st2.k() != null) {
            if ("100-continue".equalsIgnoreCase(st2.st(HttpHeaders.EXPECT))) {
                mi.st();
                miVar.call();
                stVar2 = mi.st(true);
            }
            if (stVar2 == null) {
                miVar.call();
                com.byazt.iq.k st3 = com.byazt.iq.sl.st(new st(mi.st(st2, st2.k().ix())));
                st2.k().st(st3);
                st3.close();
                miVar.call();
            } else if (!lVar.eb()) {
                re.k();
            }
        }
        mi.ix();
        if (stVar2 == null) {
            miVar.call();
            stVar2 = mi.st(false);
        }
        long currentTimeMillis2 = System.currentTimeMillis();
        qj qjVar2 = st2.re;
        if (qjVar2 != null) {
            qjVar2.ix(currentTimeMillis2);
        }
        z st4 = stVar2.st(st2).st(re.ix().k()).st(currentTimeMillis).ix(currentTimeMillis2).st();
        miVar.call();
        int l = st4.l();
        z st5 = (this.st && l == 101) ? st4.lg().st(com.byazt.jj.l.l).st() : st4.lg().st(mi.st(st4)).st();
        if ("close".equalsIgnoreCase(st5.st().st("Connection")) || "close".equalsIgnoreCase(st5.st("Connection"))) {
            re.k();
        }
        if ((l != 204 && l != 205) || st5.dm().ix() <= 0) {
            return st5;
        }
        throw new ProtocolException("HTTP " + l + " had non-zero Content-Length: " + st5.dm().ix());
    }
}
