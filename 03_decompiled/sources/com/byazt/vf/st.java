package com.byazt.vf;

import android.content.Context;
import android.text.TextUtils;
import android.widget.ImageView;
import com.byazt.me.RoundImageView;
import com.byazt.me.ix;

@com.byazt.od.st(st = {0, 1, 1935, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public abstract class st extends ix {
    public int dv;

    public st(Context context) {
        super(context);
        this.dv = -16777216;
    }

    private String t(String str) {
        String v = v(str);
        return TextUtils.isEmpty(v) ? "" : "local://".concat(String.valueOf(v));
    }

    @Override // com.byazt.me.ix, com.byazt.lr.l
    public void ix() {
        ((ix) this).st = t(((ix) this).st);
        super.ix();
        ((RoundImageView) this.eb).setColorFilter(this.dv);
        ((RoundImageView) this.eb).setScaleType(ImageView.ScaleType.FIT_CENTER);
    }

    @Override // com.byazt.me.ix
    public String mi() {
        return "drawable";
    }

    @Override // com.byazt.me.ix, com.byazt.lr.l
    public void st(String str, String str2) {
        super.st(str, str2);
        str.hashCode();
        if (str.equals("textColor")) {
            this.dv = com.byazt.brl.st.st(str2);
        }
    }

    public abstract String v(String str);
}
