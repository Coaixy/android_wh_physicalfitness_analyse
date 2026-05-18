package com.byazt.mp;

import android.content.Context;
import android.text.TextUtils;
import com.byazt.nlq.UGTextView;
import com.igexin.push.core.b;

@com.byazt.od.st(st = {0, 1, 77, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st extends com.byazt.nlq.ix {
    public String dv;
    public String hu;
    public String nb;

    public st(Context context) {
        super(context);
    }

    @Override // com.byazt.nlq.ix, com.byazt.lr.l
    public void ix() {
        super.ix();
        if (TextUtils.isEmpty(this.dv) || TextUtils.equals(this.dv, b.m)) {
            this.dv = "";
        }
        if (TextUtils.isEmpty(this.nb) || TextUtils.equals(this.nb, b.m)) {
            this.nb = "";
        }
        String str = this.nb + this.dv;
        ((com.byazt.nlq.ix) this).st = str;
        sl(str);
        ((UGTextView) this.eb).setGravity(17);
    }

    public void sl(String str) {
        ((UGTextView) this.eb).setText(str);
        try {
            float measureText = ((UGTextView) this.eb).getPaint().measureText(str);
            if (measureText >= 0.0f) {
                k((int) measureText);
            }
        } catch (Throwable unused) {
        }
    }

    public void st(int i, int i2, int i3) {
        if (i <= 0 && !TextUtils.isEmpty(this.hu)) {
            String str = this.hu;
            ((com.byazt.nlq.ix) this).st = str;
            sl(str);
            return;
        }
        if (TextUtils.isEmpty(this.dv) || TextUtils.equals(this.dv, b.m)) {
            this.dv = "";
        }
        if (TextUtils.isEmpty(this.nb) || TextUtils.equals(this.nb, b.m)) {
            this.nb = "";
        }
        String str2 = this.nb + i + this.dv;
        ((com.byazt.nlq.ix) this).st = str2;
        sl(str2);
    }

    @Override // com.byazt.nlq.ix, com.byazt.lr.l
    public void st(String str, String str2) {
        super.st(str, str2);
        str.hashCode();
        switch (str) {
            case "before":
                this.nb = str2;
                break;
            case "finish":
                this.hu = str2;
                break;
            case "after":
                this.dv = str2;
                break;
        }
    }
}
