package com.byazt.pg;

import android.content.Context;
import android.widget.ScrollView;
import com.byazt.lr.st;
import com.byazt.svo.st;

@com.byazt.od.st(st = {0, 1, 1909, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st extends com.byazt.lr.st<ScrollView> {
    public st(Context context) {
        super(context);
    }

    @Override // com.byazt.lr.st
    public st.C0208st dm() {
        return new st.C0277st(this);
    }

    @Override // com.byazt.lr.l
    /* renamed from: s, reason: merged with bridge method [inline-methods] */
    public ScrollView st() {
        UGScrollView uGScrollView = new UGScrollView(this.ix);
        uGScrollView.st(this);
        return uGScrollView;
    }
}
