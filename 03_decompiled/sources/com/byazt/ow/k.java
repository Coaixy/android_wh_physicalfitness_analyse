package com.byazt.ow;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.byazt.hv.q;
import com.byazt.li.RecyclerView;
import com.byazt.mb.eb;
import com.byazt.mb.re;
import com.byazt.tmb.zw;
import com.byazt.zc.mi;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 1012, 44})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class k extends com.byazt.sfz.st {
    public List<com.byazt.mb.l> i;
    public int p;
    public boolean x;

    public k(Context context, ViewGroup viewGroup, mi miVar, zw zwVar, String str, int i) {
        super(context, viewGroup, miVar, zwVar, str, i);
    }

    @Override // com.byazt.aji.v
    public void dm() {
    }

    @Override // com.byazt.aji.v
    public void eb() {
    }

    @Override // com.byazt.aji.v
    public int ix() {
        return 0;
    }

    @Override // com.byazt.aji.v
    public void k() {
    }

    @Override // com.byazt.aji.v
    public int l() {
        return 0;
    }

    @Override // com.byazt.aji.v
    public void lg() {
    }

    @Override // com.byazt.aji.v
    public void m() {
    }

    @Override // com.byazt.aji.v
    public void mi() {
    }

    @Override // com.byazt.aji.v
    public void re() {
    }

    @Override // com.byazt.aji.v
    public void setPauseFromExpressView(boolean z) {
    }

    @Override // com.byazt.aji.v
    public long st() {
        return 0L;
    }

    @Override // com.byazt.sfz.st
    public List<com.byazt.mb.l> v() {
        this.i = new ArrayList();
        JSONObject cb = this.eb.cb();
        this.i.add(0, new com.byazt.mb.l(cb, -1221270899));
        this.i.add(new com.byazt.mb.l(cb, -2134548432));
        return this.i;
    }

    @Override // com.byazt.aji.v
    public void eb(int i) {
    }

    @Override // com.byazt.aji.v
    public void ix(int i) {
    }

    @Override // com.byazt.aji.v
    public void k(int i) {
    }

    @Override // com.byazt.aji.v
    public void l(int i) {
    }

    public void re(int i) {
        this.p = i;
        if (i < 0) {
            return;
        }
        final String format = String.format("浏览%d秒可领金币", Integer.valueOf(i));
        if (this.mi instanceof re) {
            q.re().post(new Runnable() { // from class: com.byazt.ow.k.1
                @Override // java.lang.Runnable
                public void run() {
                    if (k.this.mi != null) {
                        try {
                            RecyclerView recyclerView = (RecyclerView) ((re) k.this.mi).st();
                            if (recyclerView.getScrollState() != 0 || recyclerView.ax()) {
                                return;
                            }
                            ((re) k.this.mi).st(0, "header");
                        } catch (Exception unused) {
                        }
                    }
                }
            });
            ((re) this.mi).st(new eb.k() { // from class: com.byazt.ow.k.2
                @Override // com.byazt.mb.eb.k
                public void st(RecyclerView.p pVar, int i2) {
                    com.byazt.lr.l k = ((eb.C0215eb) pVar).gi().k("count_down");
                    if (k instanceof com.byazt.nlq.ix) {
                        ((com.byazt.nlq.ix) k).v(format);
                    }
                }
            });
        }
    }

    @Override // com.byazt.aji.v
    public void st(float f) {
    }

    @Override // com.byazt.sfz.k
    public void eb(com.byazt.lr.l<View> lVar) {
        if (lVar == null) {
            return;
        }
        if (this.p <= 0 && !this.x && TextUtils.equals(lVar.wy(), "header")) {
            re(0);
            this.x = true;
        }
        JSONObject m = lVar.m();
        if (m == null) {
            return;
        }
        com.byazt.lr.l<View> k = lVar.k("video_".concat(String.valueOf(m.optInt("image_mode"))));
        if (k instanceof com.byazt.ac.ix) {
            com.byazt.ac.ix ixVar = (com.byazt.ac.ix) k;
            ixVar.st(this.t);
            ixVar.s();
        }
    }

    @Override // com.byazt.sfz.k
    public void k(com.byazt.lr.l<View> lVar) {
        st(lVar);
    }

    @Override // com.byazt.aji.v
    public void st(float f, float f2, float f3, float f4, int i) {
    }

    @Override // com.byazt.sfz.l
    public void l(com.byazt.lr.l lVar) {
        zw st;
        if (lVar == null || (st = com.byazt.hv.st.st(lVar.m())) == null) {
            return;
        }
        st(st, lVar);
    }

    @Override // com.byazt.aji.v
    public void st(int i) {
    }

    @Override // com.byazt.aji.v
    public void st(int i, String str) {
    }

    @Override // com.byazt.sfz.k
    public void st(RecyclerView recyclerView, int i) {
    }

    @Override // com.byazt.sfz.k
    public void re(com.byazt.lr.l<View> lVar) {
        JSONObject m;
        if (lVar == null || (m = lVar.m()) == null) {
            return;
        }
        com.byazt.lr.l<View> k = lVar.k("video_".concat(String.valueOf(m.optInt("image_mode"))));
        if (k instanceof com.byazt.ac.ix) {
            ((com.byazt.ac.ix) k).au();
        }
    }

    @Override // com.byazt.aji.v
    public void st(zw zwVar) {
    }

    @Override // com.byazt.aji.v
    public void st(boolean z) {
    }

    @Override // com.byazt.sfz.k
    public void st(int i, int i2) {
        if (i2 > 0) {
            this.m.set(1);
        }
    }

    @Override // com.byazt.sfz.k
    public void st(com.byazt.lr.l lVar, int i, View view, com.byazt.mb.l lVar2) {
        if (lVar2 == null || lVar2.st() == null) {
            return;
        }
        int hashCode = lVar2.st().hashCode();
        if (this.v.get(Integer.valueOf(hashCode)) != null && this.v.containsKey(Integer.valueOf(hashCode)) && this.v.get(Integer.valueOf(hashCode)).booleanValue()) {
            return;
        }
        st(lVar2.st());
        this.v.put(Integer.valueOf(hashCode), Boolean.TRUE);
    }
}
