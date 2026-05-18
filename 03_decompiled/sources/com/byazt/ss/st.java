package com.byazt.ss;

import android.content.Context;
import com.byazt.lr.l;
import com.cdo.oaps.ad.OapsKey;

@com.byazt.od.st(st = {0, 1, 1210, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st extends l<PageWebView> {
    public String st;

    public st(Context context) {
        super(context);
    }

    @Override // com.byazt.lr.l
    public void ix() {
        super.ix();
        ((PageWebView) this.eb).setMeta(com.byazt.hv.st.st(m()));
        ((PageWebView) this.eb).ix(m());
        ((PageWebView) this.eb).setUGenContext(this.lg);
        ((PageWebView) this.eb).st();
        ((PageWebView) this.eb).st(this.st);
    }

    @Override // com.byazt.lr.l
    /* renamed from: mi, reason: merged with bridge method [inline-methods] */
    public PageWebView st() {
        return new PageWebView(this.ix);
    }

    @Override // com.byazt.lr.l
    public void st(String str, String str2) {
        super.st(str, str2);
        str.hashCode();
        if (str.equals(OapsKey.KEY_SRC)) {
            this.st = str2;
        }
    }
}
