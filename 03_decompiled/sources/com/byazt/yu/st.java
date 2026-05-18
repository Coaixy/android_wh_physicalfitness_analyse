package com.byazt.yu;

import android.content.Context;
import android.graphics.Color;
import com.byazt.lr.l;

@com.byazt.od.st(st = {0, 1, 693, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st extends l<UGRatingBar> {
    public static final int od = Color.parseColor("#FFC642");
    public static final int qk = Color.parseColor("#e3e3e4");
    public float dv;
    public float hu;
    public float nb;
    public int st;
    public int wd;

    public st(Context context) {
        super(context);
        this.st = od;
        this.wd = qk;
        this.hu = 4.0f;
        this.nb = 20.0f;
    }

    @Override // com.byazt.lr.l
    public void ix() {
        super.ix();
        if (z()) {
            ((UGRatingBar) this.eb).st(this.hu, this.st, this.wd, this.nb, (int) this.dv);
        } else {
            ((UGRatingBar) this.eb).st(this.hu, this.st, this.wd, this.nb, 5);
        }
    }

    @Override // com.byazt.lr.l
    /* renamed from: mi, reason: merged with bridge method [inline-methods] */
    public UGRatingBar st() {
        UGRatingBar uGRatingBar = new UGRatingBar(this.ix);
        uGRatingBar.st(this);
        return uGRatingBar;
    }

    @Override // com.byazt.lr.l
    public void st(String str, String str2) {
        super.st(str, str2);
        str.hashCode();
        switch (str) {
            case "highLightColor":
            case "highlightColor":
                this.st = com.byazt.brl.st.st(str2);
                break;
            case "lowLightColor":
            case "lowlightColor":
                this.wd = com.byazt.brl.st.st(str2, qk);
                break;
            case "gap":
                this.dv = com.byazt.brl.l.st(str2, 0.0f);
                break;
            case "size":
                this.nb = com.byazt.brl.l.st(str2, 20.0f);
                break;
            case "score":
                this.hu = com.byazt.brl.l.st(str2, 4.0f);
                break;
        }
    }
}
