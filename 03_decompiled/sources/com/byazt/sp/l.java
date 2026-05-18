package com.byazt.sp;

import android.content.Context;
import com.byazt.kg.dm;
import com.byazt.qc.SSWebView;
import java.util.Set;

@com.byazt.od.st(st = {0, 1, 1330, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class l {
    public com.byazt.kg.st ix;
    public dm st;

    public dm st(Context context, SSWebView sSWebView, com.byazt.kg.l lVar, com.byazt.kg.st stVar, Set<String> set, dm.st stVar2) {
        if (this.st == null) {
            dm st = dm.st(context, sSWebView, lVar, stVar, set, stVar2, true);
            this.st = st;
            st.k(false);
        }
        this.ix = stVar;
        return this.st;
    }
}
