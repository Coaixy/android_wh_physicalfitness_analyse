package com.byazt.dt;

import com.byazt.gq.dw;
import com.byazt.gq.g;
import com.byazt.gq.gi;
import com.byazt.gq.jf;
import com.byazt.gq.t;
import com.byazt.gq.z;
import com.efs.sdk.base.Constants;
import com.google.common.net.HttpHeaders;
import java.io.IOException;
import java.util.List;

@com.byazt.od.st(st = {0, 1, 1320, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class st implements g {
    public final t st;

    public st(t tVar) {
        this.st = tVar;
    }

    @Override // com.byazt.gq.g
    public z st(g.st stVar) throws IOException {
        dw st = stVar.st();
        dw.st re = st.re();
        gi k = st.k();
        if (k != null) {
            jf st2 = k.st();
            if (st2 != null) {
                re.st("Content-Type", st2.toString());
            }
            long ix = k.ix();
            if (ix != -1) {
                re.st("Content-Length", Long.toString(ix));
                re.ix(HttpHeaders.TRANSFER_ENCODING);
            } else {
                re.st(HttpHeaders.TRANSFER_ENCODING, "chunked");
                re.ix("Content-Length");
            }
        }
        boolean z = false;
        if (st.st("Host") == null) {
            re.st("Host", com.byazt.jj.l.st(st.st(), false));
        }
        if (st.st("Connection") == null) {
            re.st("Connection", HttpHeaders.KEEP_ALIVE);
        }
        if (st.st("Accept-Encoding") == null && st.st("Range") == null) {
            re.st("Accept-Encoding", Constants.CP_GZIP);
            z = true;
        }
        List<com.byazt.gq.sl> st3 = this.st.st(st.st());
        if (!st3.isEmpty()) {
            re.st(HttpHeaders.COOKIE, st(st3));
        }
        if (st.st("User-Agent") == null) {
            re.st("User-Agent", com.byazt.jj.k.st());
        }
        z st4 = stVar.st(re.st());
        eb.st(this.st, st.st(), st4.mi());
        z.st st5 = st4.lg().st(st);
        if (z && Constants.CP_GZIP.equalsIgnoreCase(st4.st("Content-Encoding")) && eb.l(st4)) {
            com.byazt.iq.m mVar = new com.byazt.iq.m(st4.dm().l());
            st5.st(st4.mi().ix().ix("Content-Encoding").ix("Content-Length").st());
            st5.st(new dm(st4.st("Content-Type"), -1L, com.byazt.iq.sl.st(mVar)));
        }
        return st5.st();
    }

    private String st(List<com.byazt.gq.sl> list) {
        StringBuilder sb = new StringBuilder();
        int size = list.size();
        for (int i = 0; i < size; i++) {
            if (i > 0) {
                sb.append("; ");
            }
            com.byazt.gq.sl slVar = list.get(i);
            sb.append(slVar.st());
            sb.append('=');
            sb.append(slVar.ix());
        }
        return sb.toString();
    }
}
