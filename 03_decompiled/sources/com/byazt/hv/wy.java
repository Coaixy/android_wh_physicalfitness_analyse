package com.byazt.hv;

import android.content.Context;
import android.util.SparseArray;
import com.bykv.vk.openvk.api.proto.PluginValueSet;
import java.util.function.Function;

@com.byazt.od.st(st = {0, 1, 26, 168})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class wy implements Function<SparseArray<Object>, Object> {
    public volatile Context st;

    public wy(Context context) {
        this.st = (context == null ? jf.getContext() : context).getApplicationContext();
    }

    private Context getContext() {
        if (this.st == null) {
            this.st = jf.getContext();
        }
        return this.st;
    }

    public void ix(com.byazt.cy.ix ixVar, com.byazt.ym.l lVar) {
        com.byazt.jd.st.k().st(6, ixVar, (com.byazt.cy.ix) lVar);
    }

    public void l(com.byazt.cy.ix ixVar, com.byazt.ym.re reVar) {
        com.byazt.ll.st.k().st(1, ixVar, reVar);
    }

    public void st(com.byazt.cy.ix ixVar, com.byazt.ym.l lVar) {
        com.byazt.ce.st.k().st(5, ixVar, (com.byazt.cy.ix) lVar);
    }

    public void ix(com.byazt.cy.ix ixVar, com.byazt.ym.re reVar) {
        com.byazt.sf.st.k().st(9, ixVar, reVar);
    }

    public void st(com.byazt.cy.ix ixVar, com.byazt.ym.ix ixVar2) {
        com.byazt.sf.st.k().st(9, ixVar, (com.byazt.cy.ix) ixVar2);
    }

    public void st(int i, com.byazt.cy.ix ixVar, com.byazt.ym.eb ebVar) {
        com.byazt.ll.st.k().st(i, ixVar, (com.byazt.cy.ix) ebVar);
    }

    public void st(com.byazt.cy.ix ixVar, com.byazt.ym.st stVar, int i) {
        com.byazt.fq.re.st(getContext()).st(ixVar, stVar, i);
    }

    public void st(com.byazt.cy.ix ixVar, com.byazt.ym.mi miVar) {
        com.byazt.qo.mi.st().st(ixVar, new com.byazt.qo.k(miVar));
    }

    public void st(com.byazt.cy.ix ixVar, com.byazt.ym.k kVar) {
        com.byazt.qo.ix.st().st(ixVar, new com.byazt.qo.k(kVar));
    }

    public void st(com.byazt.cy.ix ixVar, com.byazt.ym.re reVar) {
        com.byazt.ce.st.k().st(5, ixVar, reVar);
    }

    public static boolean st(com.byazt.cy.ix ixVar, boolean z) {
        if (ixVar == null) {
            return false;
        }
        return (z && !jf.ix().lg(ixVar.k())) || ixVar.dm() > 0.0f;
    }

    public static boolean st() {
        return AdSdkInitializerHolder.ix();
    }

    public static void st(com.byazt.id.lg lgVar, int i) {
        if (st()) {
            com.byazt.id.mi.eb(lgVar);
        } else {
            com.byazt.id.v.ix.sl().execute(lgVar);
        }
    }

    @Override // java.util.function.Function
    /* renamed from: st, reason: merged with bridge method [inline-methods] */
    public Object apply(SparseArray<Object> sparseArray) {
        if (sparseArray == null) {
            com.byazt.hd.ax.l("apply->load with null ->SparseArray");
            return null;
        }
        PluginValueSet ix = com.byazt.n.st.st(sparseArray).ix();
        int intValue = ix.intValue(-99999982);
        Function<SparseArray<Object>, Object> function = (Function) ix.objectValue(1, Function.class);
        if (function == null) {
            com.byazt.hd.ax.l("apply->load with null callback");
            return null;
        }
        st(intValue, ix, function);
        return null;
    }

    public void st(int i, PluginValueSet pluginValueSet, Function<SparseArray<Object>, Object> function) {
        com.byazt.n.st st = com.byazt.n.st.st(pluginValueSet);
        st.st(1, 0);
        PluginValueSet ix = st.ix();
        if (i == 1) {
            boolean booleanValue = ix.booleanValue(2);
            com.byazt.cy.ix st2 = com.byazt.iv.wy.st(i, ix);
            if (booleanValue) {
                l(st2, new com.byazt.gn.dm(function));
                return;
            } else {
                st(i, st2, new com.byazt.gn.mi(function));
                return;
            }
        }
        if (i != 3) {
            switch (i) {
                case 5:
                    boolean booleanValue2 = ix.booleanValue(2);
                    com.byazt.cy.ix st3 = com.byazt.iv.wy.st(i, ix);
                    if (booleanValue2) {
                        st(st3, new com.byazt.gn.dm(function));
                        break;
                    } else {
                        st(st3, new com.byazt.gn.eb(function));
                        break;
                    }
                case 6:
                    ix(com.byazt.iv.wy.st(6, ix), new com.byazt.gn.eb(function));
                    break;
                case 7:
                    st(com.byazt.iv.wy.st(7, ix), new com.byazt.gn.lg(function));
                    break;
                case 8:
                    st(com.byazt.iv.wy.st(8, ix), new com.byazt.gn.re(function));
                    break;
                case 9:
                    boolean booleanValue3 = ix.booleanValue(2);
                    com.byazt.cy.ix st4 = com.byazt.iv.wy.st(9, ix);
                    if (booleanValue3) {
                        ix(st4, new com.byazt.gn.dm(function));
                        break;
                    } else {
                        st(st4, new com.byazt.gn.k(function));
                        break;
                    }
            }
            return;
        }
        st(com.byazt.iv.wy.st(3, ix), new com.byazt.gn.l(function), ix.intValue(3));
    }
}
