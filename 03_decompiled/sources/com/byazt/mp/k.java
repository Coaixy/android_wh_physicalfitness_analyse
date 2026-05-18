package com.byazt.mp;

import android.content.Context;
import android.text.TextUtils;

@com.byazt.od.st(st = {0, 1, 77, 44})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class k extends st {
    public String dv;
    public String nb;
    public int od;

    public k(Context context) {
        super(context);
    }

    @Override // com.byazt.mp.st
    public void st(int i, int i2, int i3) {
        if (i3 <= 0 && !TextUtils.isEmpty(((st) this).hu)) {
            String str = ((st) this).hu;
            ((com.byazt.nlq.ix) this).st = str;
            sl(str);
            return;
        }
        int i4 = this.od;
        int i5 = i4 - i2;
        if (i4 <= 0) {
            ((com.byazt.nlq.ix) this).st = this.dv;
        } else if (i5 > 0) {
            ((com.byazt.nlq.ix) this).st = this.nb;
        } else {
            ((com.byazt.nlq.ix) this).st = this.dv;
        }
        String replace = ((com.byazt.nlq.ix) this).st.replace("${_countdownTime_}", String.valueOf(i5)).replace("${_remainTime_}", String.valueOf(i3));
        ((com.byazt.nlq.ix) this).st = replace;
        sl(replace);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // com.byazt.mp.st, com.byazt.nlq.ix, com.byazt.lr.l
    public void st(String str, String str2) {
        char c;
        super.st(str, str2);
        str.hashCode();
        switch (str.hashCode()) {
            case 110256292:
                if (str.equals("text1")) {
                    c = 0;
                    break;
                }
                c = 65535;
                break;
            case 110256293:
                if (str.equals("text2")) {
                    c = 1;
                    break;
                }
                c = 65535;
                break;
            case 996930575:
                if (str.equals("startCountDown")) {
                    c = 2;
                    break;
                }
                c = 65535;
                break;
            default:
                c = 65535;
                break;
        }
        switch (c) {
            case 0:
                this.nb = str2;
                break;
            case 1:
                this.dv = str2;
                break;
            case 2:
                this.od = com.byazt.brl.l.st(str2, -1);
                break;
        }
    }
}
