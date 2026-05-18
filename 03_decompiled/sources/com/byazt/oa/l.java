package com.byazt.oa;

import com.byazt.gq.e;
import com.byazt.gq.x;
import com.byazt.lx.ax;
import com.byazt.lx.t;
import com.tencent.smtt.sdk.TbsListener;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.Proxy;

@com.byazt.od.st(st = {0, 1, 1271, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class l extends e {
    public com.byazt.oa.st ix;

    @com.byazt.od.st(st = {0, 1, 1271, TbsListener.ErrorCode.INCR_UPDATE_FAIL})
    public static class st implements com.byazt.lx.ix {
        public com.byazt.gq.eb st;

        public st(com.byazt.gq.eb ebVar) {
            this.st = ebVar;
        }

        /* renamed from: eb, reason: merged with bridge method [inline-methods] */
        public com.byazt.lx.ix clone() {
            return null;
        }

        @Override // com.byazt.lx.ix
        public com.byazt.lx.e ix() throws IOException {
            return null;
        }

        @Override // com.byazt.lx.ix
        public boolean k() {
            return this.st.k();
        }

        @Override // com.byazt.lx.ix
        public void l() {
            this.st.l();
        }

        @Override // com.byazt.lx.ix
        public void st(com.byazt.lx.l lVar) {
        }

        @Override // com.byazt.lx.ix
        public ax st() {
            return new dm(this.st.st());
        }
    }

    public l(com.byazt.oa.st stVar) {
        this.ix = stVar;
    }

    @Override // com.byazt.gq.e
    public void st(com.byazt.gq.eb ebVar, InetSocketAddress inetSocketAddress, Proxy proxy, x xVar, IOException iOException) {
        super.st(ebVar, inetSocketAddress, proxy, xVar, iOException);
        com.byazt.oa.st stVar = this.ix;
        if (stVar != null) {
            stVar.st(new st(ebVar), inetSocketAddress, proxy, st(xVar), iOException);
        }
    }

    @Override // com.byazt.gq.e
    public void st(com.byazt.gq.eb ebVar, IOException iOException) {
        super.st(ebVar, iOException);
        com.byazt.oa.st stVar = this.ix;
        if (stVar != null) {
            stVar.st(new st(ebVar), iOException);
        }
    }

    private t st(x xVar) {
        if (xVar != null) {
            try {
                return t.st(xVar.toString());
            } catch (IOException unused) {
            }
        }
        return null;
    }
}
