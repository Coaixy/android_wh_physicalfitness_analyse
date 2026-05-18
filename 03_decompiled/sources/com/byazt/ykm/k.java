package com.byazt.ykm;

import android.app.Activity;
import android.app.Dialog;
import android.view.View;
import android.view.ViewGroup;
import com.byazt.tuv.m;
import com.byazt.uj.mi;
import java.util.List;
import java.util.Map;

@com.byazt.od.st(st = {0, 1, 73, 44})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class k extends com.byazt.uh.st {
    public com.byazt.sx.l st;

    public k(com.byazt.sx.l lVar) {
        this.st = lVar;
    }

    @Override // com.byazt.uh.st
    public String dm() {
        com.byazt.sx.l lVar = this.st;
        if (lVar != null) {
            return lVar.mi();
        }
        return null;
    }

    @Override // com.byazt.uh.st
    public String eb() {
        com.byazt.sx.l lVar = this.st;
        if (lVar != null) {
            return lVar.k();
        }
        return null;
    }

    @Override // com.byazt.uh.st
    public String ix() {
        com.byazt.sx.l lVar = this.st;
        if (lVar != null) {
            return lVar.st();
        }
        return null;
    }

    @Override // com.byazt.uh.st
    public String k() {
        com.byazt.sx.l lVar = this.st;
        if (lVar != null) {
            return lVar.l();
        }
        return null;
    }

    @Override // com.byazt.uh.st
    public String l() {
        com.byazt.sx.l lVar = this.st;
        if (lVar != null) {
            return lVar.ix();
        }
        return null;
    }

    @Override // com.byazt.uh.st
    public int lg() {
        com.byazt.sx.l lVar = this.st;
        if (lVar != null) {
            return lVar.dm();
        }
        return 0;
    }

    @Override // com.byazt.uh.st
    public int m() {
        com.byazt.sx.l lVar = this.st;
        if (lVar != null) {
            return lVar.lg();
        }
        return 0;
    }

    @Override // com.byazt.uh.st
    public List<String> mi() {
        com.byazt.sx.l lVar = this.st;
        if (lVar != null) {
            return lVar.re();
        }
        return null;
    }

    @Override // com.byazt.uh.st
    public double re() {
        com.byazt.sx.l lVar = this.st;
        if (lVar != null) {
            return lVar.eb();
        }
        return 0.0d;
    }

    @Override // com.byazt.uh.st
    public boolean sl() {
        com.byazt.sx.l lVar = this.st;
        if (lVar != null) {
            return lVar.v();
        }
        return false;
    }

    @Override // com.byazt.uh.st
    public String st() {
        com.byazt.sx.l lVar = this.st;
        if (lVar != null) {
            return lVar.st();
        }
        return null;
    }

    @Override // com.byazt.uh.st
    public com.byazt.uj.k t() {
        com.byazt.sx.l lVar = this.st;
        if (lVar != null) {
            return lVar.sl();
        }
        return null;
    }

    @Override // com.byazt.uh.st
    public com.byazt.uh.k v() {
        com.byazt.sx.l lVar = this.st;
        if (lVar == null || lVar.m() == null) {
            return null;
        }
        return new l(this.st.m());
    }

    @Override // com.byazt.uh.st
    public mi ix(Activity activity) {
        com.byazt.sx.l lVar = this.st;
        if (lVar != null) {
            return lVar.ix(activity);
        }
        return null;
    }

    @Override // com.byazt.uh.st
    public void st(Activity activity, ViewGroup viewGroup, List<View> list, List<View> list2, List<View> list3, com.byazt.ml.k kVar) {
        com.byazt.sx.l lVar = this.st;
        if (lVar != null) {
            lVar.st(activity, viewGroup, list, list2, list3, m.st(kVar));
        }
    }

    @Override // com.byazt.uh.st
    public mi ix(Dialog dialog, Integer[] numArr) {
        com.byazt.sx.l lVar = this.st;
        if (lVar != null) {
            return lVar.ix(dialog, numArr);
        }
        return null;
    }

    @Override // com.byazt.uh.st
    public com.byazt.uh.l st(Activity activity) {
        com.byazt.sx.l lVar;
        if (activity == null || (lVar = this.st) == null) {
            return null;
        }
        return new ix(activity, null, lVar);
    }

    @Override // com.byazt.uh.st
    public com.byazt.uh.l st(Activity activity, Map<String, Object> map) {
        com.byazt.sx.l lVar;
        if (activity == null || map == null || (lVar = this.st) == null) {
            return null;
        }
        return new ix(activity, map, lVar);
    }

    @Override // com.byazt.uh.st
    public void st(Activity activity, com.byazt.pz.st stVar) {
        com.byazt.sx.l lVar = this.st;
        if (lVar != null) {
            lVar.st(activity, stVar);
        }
    }

    @Override // com.byazt.uh.st
    public void st(Dialog dialog, Integer[] numArr) {
        com.byazt.sx.l lVar = this.st;
        if (lVar != null) {
            lVar.st(dialog, numArr);
        }
    }
}
