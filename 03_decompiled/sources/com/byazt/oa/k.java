package com.byazt.oa;

import com.byazt.gq.z;
import com.byazt.lx.ax;
import com.byazt.lx.e;
import java.io.IOException;

@com.byazt.od.st(st = {0, 1, 1271, 44})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class k implements com.byazt.lx.ix {
    public com.byazt.gq.eb st;

    public k(com.byazt.gq.eb ebVar) {
        this.st = ebVar;
    }

    /* renamed from: eb, reason: merged with bridge method [inline-methods] */
    public com.byazt.lx.ix clone() {
        return new k(this.st.eb());
    }

    @Override // com.byazt.lx.ix
    public e ix() throws IOException {
        return new lg(this.st.ix());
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
    public ax st() {
        return new dm(this.st.st());
    }

    @Override // com.byazt.lx.ix
    public void st(final com.byazt.lx.l lVar) {
        this.st.st(new com.byazt.gq.re() { // from class: com.byazt.oa.k.1
            @Override // com.byazt.gq.re
            public void st(com.byazt.gq.eb ebVar, IOException iOException) {
                lVar.onFailure(new k(ebVar), iOException);
            }

            @Override // com.byazt.gq.re
            public void st(com.byazt.gq.eb ebVar, z zVar) throws IOException {
                lVar.onResponse(new k(ebVar), new lg(zVar));
            }
        });
    }
}
