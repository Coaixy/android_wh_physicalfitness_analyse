package com.byazt.ck;

import android.content.Context;
import android.text.TextUtils;
import com.byazt.brl.dm;
import com.byazt.lr.l;

@com.byazt.od.st(st = {0, 1, 1379, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class st extends l<DislikeView> {
    public int hu;
    public int st;
    public int wd;

    public st(Context context) {
        super(context);
        this.st = 0;
        this.hu = 0;
    }

    @Override // com.byazt.lr.l
    public void ix() {
        super.ix();
        ((DislikeView) this.eb).setRadius(this.gu);
        ((DislikeView) this.eb).setStrokeWidth((int) this.s);
        ((DislikeView) this.eb).setDislikeColor(this.st);
        ((DislikeView) this.eb).setStrokeColor(this.sp);
        ((DislikeView) this.eb).setDislikeWidth(this.wd);
        ((DislikeView) this.eb).setBgColor(this.hu);
    }

    @Override // com.byazt.lr.l
    /* renamed from: mi, reason: merged with bridge method [inline-methods] */
    public DislikeView st() {
        DislikeView dislikeView = new DislikeView(this.ix);
        dislikeView.st(this);
        return dislikeView;
    }

    @Override // com.byazt.lr.l
    public void st(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
        }
        super.st(str, str2);
        str.hashCode();
        switch (str) {
            case "dislikeColor":
                this.st = com.byazt.brl.st.st(str2);
                break;
            case "dislikeWidth":
                this.wd = (int) dm.st(this.ix, Integer.parseInt(str2));
                break;
            case "dislikeFillColor":
                this.hu = com.byazt.brl.st.st(str2);
                break;
        }
    }
}
