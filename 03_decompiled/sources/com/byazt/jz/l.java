package com.byazt.jz;

import com.byazt.eox.re;
import java.io.IOException;
import java.io.InputStream;

@com.byazt.od.st(st = {0, 1, 433, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class l implements ix {
    public final com.byazt.kwm.st ix;
    public final InputStream st;

    public l(InputStream inputStream, int i) {
        this.st = inputStream;
        this.ix = new com.byazt.kwm.st(i);
    }

    @Override // com.byazt.jz.ix
    public void ix() {
        re.st(this.st);
    }

    @Override // com.byazt.jz.ix
    public void st(com.byazt.kwm.st stVar) {
    }

    @Override // com.byazt.jz.ix
    public com.byazt.kwm.st st() throws IOException {
        com.byazt.kwm.st stVar = this.ix;
        stVar.l = this.st.read(stVar.st);
        return this.ix;
    }
}
