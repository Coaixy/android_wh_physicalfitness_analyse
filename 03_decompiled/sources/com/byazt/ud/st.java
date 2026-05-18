package com.byazt.ud;

import android.content.Context;
import com.byazt.ku.dm;
import com.byazt.xe.v;
import com.bytedance.pangle.provider.ContentProviderManager;

@com.byazt.od.st(st = {0, 1, 240, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st extends l {
    public st(Context context, ix ixVar, k kVar) {
        super(com.byazt.ku.l.ANR, context, ixVar, kVar);
    }

    @Override // com.byazt.ud.l
    public com.byazt.ja.st st(com.byazt.ja.st stVar) {
        com.byazt.ja.st st = super.st(stVar);
        com.byazt.ja.ix st2 = com.byazt.ja.ix.st(this.ix);
        st2.st(dm.st().st());
        st2.st(dm.l().st());
        st2.ix(this.l.l());
        st.st(st2);
        st.st(ContentProviderManager.PLUGIN_PROCESS_NAME, com.byazt.xe.st.k(this.ix));
        v.st(st, st2, this.st);
        return st;
    }
}
