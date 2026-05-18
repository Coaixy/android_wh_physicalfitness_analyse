package com.byazt.hj;

import android.app.Activity;
import android.app.Dialog;
import android.view.View;
import com.byazt.cft.v;
import com.byazt.uc.m;
import com.byazt.uj.ax;
import com.byazt.uj.k;
import com.byazt.uj.mi;
import com.byazt.yq.eb;
import java.util.Map;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 980, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public class st extends ax {
    public com.byazt.pll.ix dm;
    public View eb = null;
    public com.byazt.pz.st ix;
    public com.byazt.ob.ix k;
    public com.byazt.ob.st l;
    public com.byazt.ob.l mi;
    public com.byazt.pll.l re;
    public final v st;

    public st(v vVar) {
        this.st = vVar;
        v();
    }

    private void ax() {
        com.byazt.pll.ix ixVar;
        v vVar = this.st;
        if (vVar == null || (ixVar = this.dm) == null) {
            return;
        }
        vVar.st(ixVar);
    }

    private void ek() {
        com.byazt.ob.l lVar;
        v vVar = this.st;
        if (vVar == null || (lVar = this.mi) == null) {
            return;
        }
        vVar.st(lVar);
    }

    private void sl() {
        com.byazt.pll.l lVar;
        v vVar = this.st;
        if (vVar == null || (lVar = this.re) == null) {
            return;
        }
        vVar.st(lVar);
    }

    private void v() {
        v vVar = this.st;
        if (vVar != null) {
            vVar.st(new com.byazt.sx.st() { // from class: com.byazt.hj.st.1
                @Override // com.byazt.sx.st
                public void f_() {
                    if (st.this.ix != null) {
                        st.this.ix.st(0, "ad closed", true);
                    }
                    if (st.this.l != null) {
                        st.this.l.st();
                    }
                }

                @Override // com.byazt.sx.st
                public void ix(View view) {
                    if (st.this.k != null) {
                        st.this.k.ix(view, 0);
                    }
                    if (st.this.l != null) {
                        st.this.l.ix(view, 0);
                    }
                }

                @Override // com.byazt.sx.st
                public void st(com.byazt.rc.st stVar) {
                }

                @Override // com.byazt.sx.st
                public void st(View view) {
                    if (st.this.k != null) {
                        st.this.k.st(view, 0);
                    }
                    if (st.this.l != null) {
                        st.this.l.st(view, 0);
                    }
                }
            });
        }
    }

    @Override // com.byazt.uj.ax
    public Map<String, Object> dm() {
        v vVar = this.st;
        if (vVar != null) {
            return vVar.mi();
        }
        return null;
    }

    @Override // com.byazt.uj.ax
    public void eb() {
        if (this.eb != null) {
            this.eb = null;
        }
        v vVar = this.st;
        if (vVar != null) {
            vVar.l();
        }
        if (this.re != null) {
            this.re = null;
        }
        if (this.mi != null) {
            this.mi = null;
        }
    }

    @Override // com.byazt.uj.dm
    public void ix(Double d) {
    }

    @Override // com.byazt.uj.ax
    public void k() {
        com.byazt.ob.ix ixVar = this.k;
        if (ixVar != null) {
            ixVar.st(this.eb, 0.0f, 0.0f);
        }
        com.byazt.ob.st stVar = this.l;
        if (stVar != null) {
            stVar.st(this.eb, 0.0f, 0.0f);
        }
    }

    @Override // com.byazt.uj.ax
    public eb lg() {
        return new m(new ix(this.st));
    }

    @Override // com.byazt.uj.ax
    public String m() {
        return null;
    }

    @Override // com.byazt.uj.ax
    public void mi() {
    }

    @Override // com.byazt.uj.ax
    public k re() {
        v vVar = this.st;
        if (vVar != null) {
            return vVar.ax();
        }
        return null;
    }

    @Override // com.byazt.uj.ax
    public void st(int i) {
    }

    @Override // com.byazt.uj.ax
    public int l() {
        v vVar = this.st;
        if (vVar != null) {
            return vVar.t();
        }
        return -1;
    }

    @Override // com.byazt.uj.dm
    public void st(Double d) {
    }

    @Override // com.byazt.uj.ax
    public int ix() {
        v vVar = this.st;
        if (vVar != null) {
            return vVar.re();
        }
        return 0;
    }

    @Override // com.byazt.uj.dm
    public void st(Double d, String str, String str2) {
    }

    @Override // com.byazt.uj.ax
    public void st(JSONObject jSONObject) {
    }

    @Override // com.byazt.uj.ax
    public void st(boolean z) {
    }

    @Override // com.byazt.uj.ax
    public View st() {
        v vVar;
        if (this.eb == null && (vVar = this.st) != null) {
            this.eb = vVar.eb();
        }
        sl();
        ek();
        ax();
        return this.eb;
    }

    @Override // com.byazt.uj.ax
    public void st(com.byazt.ob.ix ixVar) {
        this.k = ixVar;
    }

    @Override // com.byazt.uj.ax
    public void st(com.byazt.ob.st stVar) {
        this.l = stVar;
    }

    @Override // com.byazt.uj.ax
    public void st(com.byazt.pll.l lVar) {
        this.re = lVar;
        sl();
    }

    @Override // com.byazt.uj.ax
    public void st(Activity activity, com.byazt.pz.st stVar) {
        this.ix = stVar;
        v vVar = this.st;
        if (vVar != null) {
            vVar.st(activity, stVar);
        }
    }

    @Override // com.byazt.uj.ax
    public void st(Dialog dialog, Integer[] numArr) {
        v vVar = this.st;
        if (vVar != null) {
            vVar.st(dialog, numArr);
        }
    }

    @Override // com.byazt.uj.ax
    public void st(String str) {
        v vVar = this.st;
        if (vVar != null) {
            vVar.st(str);
        }
    }

    @Override // com.byazt.uj.ax
    public mi st(Activity activity) {
        v vVar = this.st;
        if (vVar != null) {
            return vVar.st(activity);
        }
        return null;
    }

    @Override // com.byazt.uj.ax
    public void st(com.byazt.ob.l lVar) {
        this.mi = lVar;
        ek();
    }

    @Override // com.byazt.uj.dm
    public void st(com.byazt.pll.ix ixVar) {
        this.dm = ixVar;
        v vVar = this.st;
        if (vVar != null) {
            vVar.st(ixVar);
        }
    }
}
