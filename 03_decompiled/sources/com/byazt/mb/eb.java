package com.byazt.mb;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.byazt.li.RecyclerView;
import com.byazt.lr.st;
import com.byazt.pvb.ek;
import com.byazt.pvb.f;
import com.byazt.pvb.g;
import com.byazt.pvb.lg;
import com.byazt.pvb.m;
import com.tencent.smtt.sdk.TbsListener;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 1252, TbsListener.ErrorCode.DOWNLOAD_REDIRECT_EMPTY})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class eb extends RecyclerView.st<RecyclerView.p> {
    public boolean dm = true;
    public l eb;
    public Map<Integer, lg.st> ix;
    public com.byazt.mb.k k;
    public Context l;
    public m lg;
    public f m;
    public k mi;
    public Object re;
    public List<com.byazt.mb.l> st;
    public g v;

    @com.byazt.od.st(st = {0, 1, 1252, 1317})
    /* renamed from: com.byazt.mb.eb$eb, reason: collision with other inner class name */
    public class C0215eb extends RecyclerView.p implements st {
        public ek f;
        public com.byazt.lr.l iy;

        public C0215eb(View view) {
            super(view);
        }

        @Override // com.byazt.mb.eb.st
        public void J_() {
            if (eb.this.k != null) {
                eb.this.k.ix(this.iy);
            }
        }

        @Override // com.byazt.mb.eb.st
        public void K_() {
            if (eb.this.k != null) {
                eb.this.k.st(this.iy);
            }
        }

        public com.byazt.lr.l gi() {
            return this.iy;
        }

        @Override // com.byazt.mb.eb.st
        public View l() {
            return this.iy.lg();
        }

        public void st(com.byazt.lr.l lVar) {
            this.iy = lVar;
        }

        public void st(ek ekVar) {
            this.f = ekVar;
        }
    }

    @com.byazt.od.st(st = {0, 1, 1252, 789})
    public class ix extends RecyclerView.p {
        public ix(View view) {
            super(view);
        }
    }

    public interface k {
        void st(RecyclerView.p pVar, int i);
    }

    public interface l {
    }

    public interface st {
        void J_();

        void K_();

        View l();
    }

    public eb(Context context) {
        this.l = context;
    }

    public void st(Map<Integer, lg.st> map) {
        this.ix = map;
    }

    public void st(List<com.byazt.mb.l> list) {
        if (this.st == null) {
            this.st = new ArrayList();
        }
        this.st.addAll(list);
    }

    public void st(com.byazt.mb.k kVar) {
        this.k = kVar;
    }

    public void st(m mVar) {
        this.lg = mVar;
    }

    public void st(f fVar) {
        this.m = fVar;
    }

    public void st(g gVar) {
        this.v = gVar;
    }

    public void st(l lVar) {
        this.eb = lVar;
    }

    @Override // com.byazt.li.RecyclerView.st
    public RecyclerView.p st(ViewGroup viewGroup, int i) {
        lg.st stVar = this.ix.get(Integer.valueOf(i));
        ek ekVar = new ek(this.l);
        com.byazt.lr.l<View> st2 = ekVar.st(stVar);
        ekVar.st(st2);
        if (st2 != null) {
            st2.st(new ViewGroup.LayoutParams(st2.y(), st2.vr()));
            C0215eb c0215eb = new C0215eb(st2.lg());
            c0215eb.st((com.byazt.lr.l) st2);
            c0215eb.st(ekVar);
            return c0215eb;
        }
        return new ix(new View(this.l));
    }

    public void st(k kVar) {
        this.mi = kVar;
    }

    @Override // com.byazt.li.RecyclerView.st
    public int st(int i) {
        return this.st.get(i).ix();
    }

    @Override // com.byazt.li.RecyclerView.st
    public void st(RecyclerView.p pVar, int i, List<Object> list) {
        k kVar;
        if (list != null && !list.isEmpty()) {
            for (Object obj : list) {
                if (obj != null && this.re != null && TextUtils.equals(obj.toString(), this.re.toString()) && (kVar = this.mi) != null) {
                    kVar.st(pVar, i);
                }
            }
            return;
        }
        st(pVar, i);
    }

    @Override // com.byazt.li.RecyclerView.st
    public void st(RecyclerView.p pVar, int i) {
        com.byazt.mb.l lVar;
        com.byazt.mb.k kVar;
        if (pVar == null || (lVar = this.st.get(i)) == null || !(pVar instanceof C0215eb)) {
            return;
        }
        JSONObject st2 = lVar.st();
        C0215eb c0215eb = (C0215eb) pVar;
        c0215eb.iy.st(new ViewGroup.LayoutParams(c0215eb.iy.y(), c0215eb.iy.vr()));
        st(st2, c0215eb.gi());
        st(this.l, st2, c0215eb.gi());
        if (i == 0 && (kVar = this.k) != null && this.dm) {
            this.dm = false;
            kVar.st(c0215eb.iy);
        }
    }

    @Override // com.byazt.li.RecyclerView.st
    public int st() {
        return this.st.size();
    }

    public void st(Object obj) {
        this.re = obj;
    }

    public void st(JSONObject jSONObject, com.byazt.lr.l lVar) {
        if (lVar == null) {
            return;
        }
        if (lVar instanceof com.byazt.lr.st) {
            lVar.st(jSONObject);
            List<com.byazt.lr.l<View>> mi = ((com.byazt.lr.st) lVar).mi();
            if (mi == null || mi.size() <= 0) {
                return;
            }
            Iterator<com.byazt.lr.l<View>> it = mi.iterator();
            while (it.hasNext()) {
                st(jSONObject, it.next());
            }
            return;
        }
        lVar.st(jSONObject);
    }

    public void st(Context context, JSONObject jSONObject, com.byazt.lr.l lVar) {
        if (lVar == null) {
            return;
        }
        if (lVar instanceof com.byazt.lr.st) {
            lVar.st(this.lg);
            lVar.st(this.m);
            lVar.ix(true);
            lVar.ix();
            List<com.byazt.lr.l<View>> mi = ((com.byazt.lr.st) lVar).mi();
            if (mi == null || mi.size() <= 0) {
                return;
            }
            Iterator<com.byazt.lr.l<View>> it = mi.iterator();
            while (it.hasNext()) {
                st(context, jSONObject, it.next());
            }
            return;
        }
        JSONObject x = lVar.x();
        Iterator<String> keys = x.keys();
        com.byazt.lr.st ab = lVar.ab();
        st.C0208st dm = ab != null ? ab.dm() : null;
        while (keys.hasNext()) {
            String next = keys.next();
            String st2 = com.byazt.zt.ix.st(x.optString(next), jSONObject);
            lVar.st(next, st2);
            lVar.st(this.lg);
            lVar.st(this.m);
            if (dm != null) {
                dm.st(context, next, st2);
            }
        }
        lVar.ix(true);
        lVar.ix();
    }
}
