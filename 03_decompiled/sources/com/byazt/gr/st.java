package com.byazt.gr;

import android.content.Context;
import com.byazt.brl.dm;
import com.byazt.lr.l;

@com.byazt.od.st(st = {0, 1, 1350, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class st extends l<UGProgressBar> {
    public float dv;
    public String hu;
    public int nb;
    public float od;
    public int st;
    public int wd;

    public st(Context context) {
        super(context);
    }

    @Override // com.byazt.lr.l
    public void ix() {
        super.ix();
        ((UGProgressBar) this.eb).setBackgroundColor(this.wd);
        ((UGProgressBar) this.eb).setText(this.hu);
        ((UGProgressBar) this.eb).setProgressBgColor(this.wd);
        ((UGProgressBar) this.eb).setProgressColor(this.st);
        ((UGProgressBar) this.eb).setTextColor(this.nb);
    }

    @Override // com.byazt.lr.l
    /* renamed from: mi, reason: merged with bridge method [inline-methods] */
    public UGProgressBar st() {
        UGProgressBar uGProgressBar = new UGProgressBar(this.ix);
        uGProgressBar.st(this);
        return uGProgressBar;
    }

    @Override // com.byazt.lr.l
    public void st(String str, String str2) {
        super.st(str, str2);
        str.hashCode();
        switch (str) {
            case "progressBgColor":
                this.wd = com.byazt.brl.st.st(str2);
                break;
            case "textColor":
                this.nb = com.byazt.brl.st.st(str2);
                break;
            case "textSize":
                this.dv = dm.st(this.ix, str2);
                break;
            case "progress":
                this.od = com.byazt.brl.l.st(str2, 0.0f);
                break;
            case "text":
                this.hu = str2;
                break;
            case "progressColor":
                this.st = com.byazt.brl.st.st(str2);
                break;
        }
    }
}
