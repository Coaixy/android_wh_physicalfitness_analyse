package com.byazt.bh;

import android.graphics.Bitmap;
import com.byazt.mr.gi;

@com.byazt.od.st(st = {0, 1, 1553, 44})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class k implements gi {
    public final com.byazt.ki.ix ix;
    public final gi st;

    public k(gi giVar) {
        this(giVar, null);
    }

    public k(gi giVar, com.byazt.ki.ix ixVar) {
        this.st = giVar;
        this.ix = ixVar;
    }

    @Override // com.byazt.mr.st
    public boolean ix(String str) {
        return this.st.ix(str);
    }

    @Override // com.byazt.mr.st
    public boolean st(String str, Bitmap bitmap) {
        return this.st.st(str, bitmap);
    }

    @Override // com.byazt.mr.st
    public Bitmap st(String str) {
        return this.st.st((gi) str);
    }

    @Override // com.byazt.mr.st
    public void st(double d) {
        this.st.st(d);
    }
}
