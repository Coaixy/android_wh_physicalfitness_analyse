package com.byazt.oa;

import com.byazt.gq.g;
import com.byazt.lx.ax;
import com.byazt.lx.e;
import com.byazt.lx.lg;
import com.tencent.smtt.sdk.TbsListener;
import java.io.IOException;

@com.byazt.od.st(st = {0, 1, 1271, TbsListener.ErrorCode.DOWNLOAD_REDIRECT_EMPTY})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class eb implements lg.st {
    public g.st st;

    public eb(g.st stVar) {
        this.st = stVar;
    }

    @Override // com.byazt.lx.lg.st
    public ax st() {
        return new dm(this.st.st());
    }

    @Override // com.byazt.lx.lg.st
    public e st(ax axVar) throws IOException {
        return new lg(this.st.st(this.st.st().re().st(axVar.ix().st()).st()));
    }
}
