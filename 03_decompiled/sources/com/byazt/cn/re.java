package com.byazt.cn;

import com.byazt.gq.ab;
import com.byazt.gq.dw;
import com.byazt.gq.f;
import com.byazt.gq.g;
import com.byazt.gq.p;
import com.byazt.gq.x;
import com.byazt.gq.z;
import com.byazt.iq.f;
import com.byazt.iq.q;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.tencent.smtt.sdk.TbsListener;
import java.io.IOException;
import java.net.ProtocolException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;

@com.byazt.od.st(st = {0, 1, TbsListener.ErrorCode.INSTALL_SUCCESS_AND_RELEASE_LOCK, 14})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class re implements com.byazt.dt.l {
    public static final com.byazt.iq.re dm;
    public static final com.byazt.iq.re eb;
    public static final com.byazt.iq.re ix;
    public static final com.byazt.iq.re k;
    public static final com.byazt.iq.re l;
    public static final com.byazt.iq.re lg;
    public static final List<com.byazt.iq.re> m;
    public static final com.byazt.iq.re mi;
    public static final com.byazt.iq.re re;
    public static final List<com.byazt.iq.re> v;
    public final mi ax;
    public lg ek;
    public final p sl;
    public final com.byazt.jg.mi st;
    public final g.st t;

    static {
        com.byazt.iq.re st2 = com.byazt.iq.re.st("connection");
        ix = st2;
        com.byazt.iq.re st3 = com.byazt.iq.re.st("host");
        l = st3;
        com.byazt.iq.re st4 = com.byazt.iq.re.st("keep-alive");
        k = st4;
        com.byazt.iq.re st5 = com.byazt.iq.re.st("proxy-connection");
        eb = st5;
        com.byazt.iq.re st6 = com.byazt.iq.re.st("transfer-encoding");
        re = st6;
        com.byazt.iq.re st7 = com.byazt.iq.re.st("te");
        mi = st7;
        com.byazt.iq.re st8 = com.byazt.iq.re.st("encoding");
        dm = st8;
        com.byazt.iq.re st9 = com.byazt.iq.re.st("upgrade");
        lg = st9;
        m = com.byazt.jj.l.st(st2, st3, st4, st5, st7, st6, st8, st9, l.l, l.k, l.eb, l.re);
        v = com.byazt.jj.l.st(st2, st3, st4, st5, st7, st6, st8, st9);
    }

    public re(p pVar, g.st stVar, com.byazt.jg.mi miVar, mi miVar2) {
        this.sl = pVar;
        this.t = stVar;
        this.st = miVar;
        this.ax = miVar2;
    }

    @Override // com.byazt.dt.l
    public void ix() throws IOException {
        this.ek.dm().close();
    }

    @Override // com.byazt.dt.l
    public void l() {
        lg lgVar = this.ek;
        if (lgVar != null) {
            lgVar.ix(ix.CANCEL);
        }
    }

    @Override // com.byazt.dt.l
    public f st(dw dwVar, long j) {
        return this.ek.dm();
    }

    public static List<l> ix(dw dwVar) {
        com.byazt.gq.f l2 = dwVar.l();
        ArrayList arrayList = new ArrayList(l2.st() + 4);
        arrayList.add(new l(l.l, dwVar.ix()));
        arrayList.add(new l(l.k, com.byazt.dt.lg.st(dwVar.st())));
        String st2 = dwVar.st("Host");
        if (st2 != null) {
            arrayList.add(new l(l.re, st2));
        }
        arrayList.add(new l(l.eb, dwVar.st().l()));
        int st3 = l2.st();
        for (int i = 0; i < st3; i++) {
            com.byazt.iq.re st4 = com.byazt.iq.re.st(l2.st(i).toLowerCase(Locale.US));
            if (!m.contains(st4)) {
                arrayList.add(new l(st4, l2.ix(i)));
            }
        }
        return arrayList;
    }

    @Override // com.byazt.dt.l
    public void st(dw dwVar) throws IOException {
        if (this.ek != null) {
            return;
        }
        lg st2 = this.ax.st(ix(dwVar), dwVar.k() != null);
        this.ek = st2;
        com.byazt.iq.g eb2 = st2.eb();
        long l2 = this.t.l();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        eb2.st(l2, timeUnit);
        this.ek.re().st(this.t.k(), timeUnit);
    }

    @com.byazt.od.st(st = {0, 1, TbsListener.ErrorCode.INSTALL_SUCCESS_AND_RELEASE_LOCK, MediaPlayer.MEDIA_PLAYER_OPTION_RTC_STATS_REPORT_INTERVAL})
    public class st extends com.byazt.iq.dm {
        public long ix;
        public boolean st;

        public st(q qVar) {
            super(qVar);
            this.st = false;
            this.ix = 0L;
        }

        @Override // com.byazt.iq.dm, com.byazt.iq.q, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            super.close();
            st(null);
        }

        @Override // com.byazt.iq.dm, com.byazt.iq.q
        public long st(com.byazt.iq.l lVar, long j) throws IOException {
            try {
                long st = ix().st(lVar, j);
                if (st > 0) {
                    this.ix += st;
                }
                return st;
            } catch (IOException e) {
                st(e);
                throw e;
            }
        }

        private void st(IOException iOException) {
            if (this.st) {
                return;
            }
            this.st = true;
            re reVar = re.this;
            reVar.st.st(false, (com.byazt.dt.l) reVar, this.ix, iOException);
        }
    }

    @Override // com.byazt.dt.l
    public void st() throws IOException {
        this.ax.ix();
    }

    @Override // com.byazt.dt.l
    public z.st st(boolean z) throws IOException {
        z.st st2 = st(this.ek.k());
        if (z && com.byazt.jj.st.st.st(st2) == 100) {
            return null;
        }
        return st2;
    }

    public static z.st st(List<l> list) throws IOException {
        f.st stVar = new f.st();
        int size = list.size();
        com.byazt.dt.v vVar = null;
        for (int i = 0; i < size; i++) {
            l lVar = list.get(i);
            if (lVar == null) {
                if (vVar != null && vVar.ix == 100) {
                    stVar = new f.st();
                    vVar = null;
                }
            } else {
                com.byazt.iq.re reVar = lVar.mi;
                String st2 = lVar.dm.st();
                if (reVar.equals(l.ix)) {
                    vVar = com.byazt.dt.v.st("HTTP/1.1 ".concat(String.valueOf(st2)));
                } else if (!v.contains(reVar)) {
                    com.byazt.jj.st.st.st(stVar, reVar.st(), st2);
                }
            }
        }
        if (vVar != null) {
            return new z.st().st(x.HTTP_2).st(vVar.ix).st(vVar.l).st(stVar.st());
        }
        throw new ProtocolException("Expected ':status' header not present");
    }

    @Override // com.byazt.dt.l
    public ab st(z zVar) throws IOException {
        return new com.byazt.dt.dm(zVar.st("Content-Type"), com.byazt.dt.eb.st(zVar), com.byazt.iq.sl.st(new st(this.ek.mi())));
    }
}
