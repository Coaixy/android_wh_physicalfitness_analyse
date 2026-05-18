package com.byazt.cft;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.byazt.esl.l;
import com.byazt.hd.ax;
import com.byazt.vs.st;
import com.byazt.ys.z;
import com.huawei.openalliance.ad.constant.br;
import com.igexin.sdk.PushConsts;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

@com.byazt.od.st(st = {0, 1, 37, 75})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class mi extends ix {
    public st.InterfaceC0299st e;
    public com.byazt.bru.l ix;
    public com.byazt.lfw.ix st;

    public mi(Context context) {
        super(context);
    }

    private void l(List<com.byazt.esl.l> list) {
        if (list == null || list.size() <= 0) {
            return;
        }
        ArrayList<com.byazt.esl.l> arrayList = new ArrayList(list.size());
        arrayList.addAll(list);
        list.clear();
        for (com.byazt.esl.l lVar : arrayList) {
            if (lVar != null && !lVar.ja() && lVar.vr(this.eb)) {
                list.add(lVar);
            }
        }
    }

    @Override // com.byazt.cft.ix, com.byazt.xvd.st
    public void ix(@NonNull com.byazt.rc.st stVar) {
        com.byazt.bru.l lVar;
        com.byazt.lfw.ix ixVar = this.st;
        if (ixVar != null) {
            ixVar.st(stVar);
            if (this.v != 0 || (lVar = this.ix) == null) {
                return;
            }
            this.v = 2;
            lVar.st(stVar);
        }
    }

    @Override // com.byazt.cft.ix, com.byazt.xvd.st
    public void mi() {
        List<com.byazt.esl.l> st;
        if (this.st == null || (st = st(this.l.g(), this.re.p())) == null || st.size() <= 0) {
            return;
        }
        if (com.byazt.orw.ix.ix()) {
            com.byazt.orw.ix.k("TTMediationSDK", "返回给外部开发者的广告数量：sumList.size=" + st.size());
        }
        CopyOnWriteArrayList<com.byazt.esl.l> copyOnWriteArrayList = new CopyOnWriteArrayList<>(this.l.g());
        for (com.byazt.esl.l lVar : st) {
            if (lVar != null) {
                lVar.eb(true);
                if (lVar.eu() && com.byazt.jkx.st.st().k(this.eb, lVar.oy(), this.re.eb())) {
                    com.byazt.fcy.re.st(lVar, this.eb, lVar.oy());
                    st(copyOnWriteArrayList, lVar);
                }
                st(this.l.mi(), lVar);
                st(this.l.dm(), lVar);
                st(this.l.lg(), lVar);
                st(this.l.m(), lVar);
            }
        }
        com.byazt.jkx.st st2 = com.byazt.jkx.st.st();
        String str = this.eb;
        com.byazt.wf.ix ixVar = this.re;
        st2.st(copyOnWriteArrayList, str, ixVar, ixVar.eb(), null);
        this.st.st(st);
    }

    public void st(com.byazt.wf.ix ixVar, @NonNull com.byazt.lfw.ix ixVar2) {
        st(ixVar);
        this.st = ixVar2;
        lg();
    }

    @Override // com.byazt.cft.ix, com.byazt.xvd.st
    public void st(@Nullable List<com.byazt.esl.l> list, @Nullable com.byazt.rc.st stVar) {
        super.st(list, stVar);
        if (!(this.st instanceof com.byazt.lfw.eb) || z.st(list)) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (com.byazt.esl.l lVar : list) {
            lVar.st(new l.st() { // from class: com.byazt.cft.mi.1
                @Override // com.byazt.esl.l.st
                public void st() {
                    mi.this.sl = true;
                }

                @Override // com.byazt.esl.l.st
                public void st(com.byazt.esl.l lVar2) {
                    mi.this.st(lVar2, -1);
                }
            });
            arrayList.add(lVar);
        }
    }

    private boolean ix(String str, List<com.byazt.esl.l> list) {
        if (list == null || list.size() <= 0) {
            return false;
        }
        for (com.byazt.esl.l lVar : list) {
            if (lVar != null && TextUtils.equals(str, lVar.oy())) {
                return true;
            }
        }
        return false;
    }

    private void l() {
        try {
            List<com.byazt.np.m> ix = ix();
            if (ix == null || ix.size() <= 0) {
                return;
            }
            for (com.byazt.np.m mVar : ix) {
                if (mVar != null) {
                    String f = mVar.f();
                    if (com.byazt.jkx.st.st().k(this.eb, f, this.re.eb())) {
                        if (mVar.q() == 100) {
                            st(f, this.l.mi());
                        } else if (mVar.q() == 0) {
                            st(f, this.l.dm());
                        }
                    }
                }
            }
        } catch (Throwable th) {
            ax.st(th);
        }
    }

    @Override // com.byazt.cft.ix, com.byazt.xvd.st
    public void st(@Nullable String str) {
        com.byazt.bru.l lVar;
        if (this.v != 0 || (lVar = this.ix) == null) {
            return;
        }
        this.v = 1;
        lVar.st(str);
    }

    public void st(String str, com.byazt.lfw.ix ixVar) {
        if (this.v != 1) {
            if (ixVar != null) {
                ixVar.st(new com.byazt.rc.st(PushConsts.ACTION_POPUP_SHOW, com.byazt.rc.st.st(PushConsts.ACTION_POPUP_SHOW)));
            }
        } else if (this.m) {
            if (ixVar != null) {
                ixVar.st(new com.byazt.rc.st(40047, com.byazt.rc.st.st(40047)));
            }
        } else {
            this.m = true;
            this.st = ixVar;
            st.InterfaceC0299st interfaceC0299st = this.e;
            if (interfaceC0299st != null) {
                interfaceC0299st.st(str);
            }
        }
    }

    public void st(com.byazt.wf.ix ixVar, com.byazt.bru.l lVar) {
        st(ixVar);
        this.ix = lVar;
        if (this.l.sl() != null && this.l.sl().ax()) {
            this.e = lg();
        } else if (lVar != null) {
            lVar.st(new com.byazt.rc.st(10014, com.byazt.rc.st.st(10014)));
        }
    }

    @Override // com.byazt.cft.ix
    public void st() {
        super.st();
        this.st = null;
    }

    private List<com.byazt.esl.l> st(List<com.byazt.esl.l> list, int i) {
        if (list == null || list.size() <= 0) {
            return null;
        }
        l(list);
        l();
        final ArrayList arrayList = new ArrayList();
        Iterator<com.byazt.esl.l> it = list.iterator();
        while (it.hasNext() && arrayList.size() < i) {
            com.byazt.esl.l next = it.next();
            next.st(new l.st() { // from class: com.byazt.cft.mi.2
                @Override // com.byazt.esl.l.st
                public void st() {
                    mi.this.sl = true;
                }

                @Override // com.byazt.esl.l.st
                public void st(com.byazt.esl.l lVar) {
                    int i2 = 0;
                    while (i2 < arrayList.size() && lVar != arrayList.get(i2)) {
                        i2++;
                    }
                    mi.this.st(lVar, i2);
                }
            });
            arrayList.add(next);
            if (com.byazt.orw.ix.ix()) {
                com.byazt.orw.ix.k("TTMediationSDK", "");
                com.byazt.orw.ix.k("TTMediationSDK", com.byazt.orw.k.st(this.eb, br.b.V) + "返回给开发者最终广告：slotId=" + next.oy() + ",slotType:" + next.od() + ",cpm=" + next.w() + ",广告类型：" + com.byazt.esl.st.st(next.tf()) + ",ImageMode=" + next.n() + ",showSort=" + next.qk() + ",isExpressAd=" + next.o());
            }
            it.remove();
        }
        st(arrayList);
        return arrayList;
    }

    public void st(com.byazt.esl.l lVar, int i) {
        if (lVar != null && lVar.eu() && com.byazt.jkx.st.st().k(this.eb, lVar.oy(), this.re.eb())) {
            com.byazt.jkx.st.st().st(lVar.oy(), this.re, this.l.z(), i == 0, this.l.ab(), this.l.vr(), this.dm.get());
        }
    }

    private void st(CopyOnWriteArrayList<com.byazt.esl.l> copyOnWriteArrayList, com.byazt.esl.l lVar) {
        Iterator<com.byazt.esl.l> it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            com.byazt.esl.l next = it.next();
            if (next == lVar && next != null) {
                copyOnWriteArrayList.remove(next);
            }
        }
    }

    private void st(String str, List<com.byazt.esl.l> list) {
        com.byazt.esl.l lVar;
        if (ix(str, list) || com.byazt.jkx.st.st().st(str, this.re, false) != 3) {
            return;
        }
        com.byazt.jkx.st st = com.byazt.jkx.st.st();
        com.byazt.wf.ix ixVar = this.re;
        List<com.byazt.hxk.mi> st2 = st.st(str, ixVar, ixVar.eb());
        if (st2 == null || st2.size() <= 0) {
            return;
        }
        for (com.byazt.hxk.mi miVar : st2) {
            if (miVar != null && (lVar = miVar.st) != null && !lVar.ja() && miVar.st.vr(this.eb)) {
                list.add(miVar.st);
                ix(miVar.st);
            }
        }
    }
}
