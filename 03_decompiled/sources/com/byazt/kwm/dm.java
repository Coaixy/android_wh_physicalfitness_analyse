package com.byazt.kwm;

import androidx.annotation.NonNull;
import com.tencent.smtt.sdk.TbsListener;
import java.io.IOException;

@com.byazt.od.st(st = {0, 1, 1858, TbsListener.ErrorCode.INCR_UPDATE_EXCEPTION})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class dm implements eb {
    public final eb ix;
    public final eb st;

    public dm(eb ebVar, eb ebVar2) {
        this.st = ebVar;
        this.ix = ebVar2;
    }

    @Override // com.byazt.kwm.eb
    public void ix(@NonNull st stVar) throws IOException {
        stVar.ix = this.ix;
        this.st.ix(stVar);
    }
}
