package com.byazt.mjh;

import android.content.Context;

@com.byazt.od.st(st = {0, 1, 1139, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class l extends ix implements com.byazt.bp.k {
    public com.byazt.bp.l v;

    public l(Context context) {
        super(context);
    }

    @Override // com.byazt.mjh.ix
    public boolean st(Object... objArr) {
        com.byazt.bp.st yq = this.ix.yq();
        if (yq == null) {
            return false;
        }
        com.byazt.bp.l st = yq.st(this.re);
        this.v = st;
        if (st != null) {
            st.st(this);
            return false;
        }
        yq.st(this.re, new com.byazt.bp.ix());
        return false;
    }

    @Override // com.byazt.bp.k
    public void st(String str) {
        this.st.st(this.ix, this.re, this.l.ix());
    }
}
