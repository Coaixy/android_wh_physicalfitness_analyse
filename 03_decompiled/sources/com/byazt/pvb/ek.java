package com.byazt.pvb;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import com.byazt.lr.st;
import com.byazt.pvb.lg;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.umeng.socialize.common.SocializeConstants;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_DEMUXER_BEGIN_TIME, 185})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ek {
    public JSONObject ax;
    public v c;
    public q dm;
    public f eb;
    public boolean f;
    public List<String> g;
    public re i;
    public JSONObject ix;
    public com.byazt.bp.st iy;
    public dm jf;
    public m k;
    public com.byazt.lr.l<View> l;
    public com.byazt.dn.ax lg;
    public com.byazt.dn.t m;
    public g mi;
    public float p;
    public boolean q;
    public i re;
    public String sl;
    public Context st;
    public ax t;
    public lg v;
    public float x;
    public boolean ek = true;
    public boolean e = false;

    public ek(Context context) {
        this.st = context;
    }

    private void l(com.byazt.lr.l lVar) {
        try {
            if (!lVar.z() || lVar.qj() == null || lVar.qj().re() == null) {
                return;
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("i18n", lVar.qj().re());
            this.ix.put("xNode", jSONObject);
        } catch (Exception unused) {
        }
    }

    public com.byazt.lr.l<View> ix(lg.st stVar, com.byazt.lr.l<View> lVar) {
        List<lg.st> l;
        st.C0208st c0208st = null;
        if (!lg.k(stVar)) {
            return null;
        }
        dm dmVar = this.jf;
        if (dmVar != null) {
            dmVar.ix(stVar);
        }
        String l2 = stVar.l();
        ix st = k.st(l2);
        if (st == null) {
            this.f = true;
            if (this.g == null) {
                this.g = new ArrayList();
            }
            this.g.add(l2);
            return null;
        }
        com.byazt.lr.l st2 = st.st(this.st);
        if (st2 == null) {
            return null;
        }
        st2.mi(com.byazt.zt.ix.st(stVar.st(), this.ix));
        st2.dm(l2);
        st2.l(stVar.k());
        st2.st(stVar);
        st2.st(this.t);
        if (lVar instanceof com.byazt.lr.st) {
            com.byazt.lr.st stVar2 = (com.byazt.lr.st) lVar;
            st2.st(stVar2);
            c0208st = stVar2.dm();
        }
        Iterator<String> keys = stVar.k().keys();
        while (keys.hasNext()) {
            String next = keys.next();
            String st3 = com.byazt.zt.ix.st(stVar.k().optString(next), this.ix);
            st2.st(next, st3);
            if (c0208st != null) {
                c0208st.st(this.st, next, st3);
            }
        }
        if (st2 instanceof com.byazt.lr.st) {
            List<lg.st> eb = stVar.eb();
            if (eb == null || eb.size() <= 0) {
                if (TextUtils.equals(st2.mp(), "RecyclerLayout") && (l = this.v.l()) != null && l.size() > 0) {
                    Iterator<lg.st> it = l.iterator();
                    while (it.hasNext()) {
                        com.byazt.lr.l<View> ix = ix(it.next(), st2);
                        if (ix != null && ix.by()) {
                            ((com.byazt.lr.st) st2).st(ix);
                        }
                    }
                }
                return st2;
            }
            if (TextUtils.equals(st2.mp(), "Swiper") && eb.size() != 1) {
                com.byazt.hd.ax.k("UGTemplateEngine", "Swiper must be only one widget");
            }
            Iterator<lg.st> it2 = eb.iterator();
            while (it2.hasNext()) {
                com.byazt.lr.l<View> ix2 = ix(it2.next(), st2);
                if (ix2 != null && ix2.by()) {
                    ((com.byazt.lr.st) st2).st(ix2);
                }
            }
        }
        if (c0208st != null) {
            st2.st(c0208st.st());
        }
        this.l = st2;
        return st2;
    }

    public void st(String str, ax axVar) {
        this.t = axVar;
        this.sl = str;
        if (axVar != null) {
            this.ix = axVar.st();
        }
    }

    public com.byazt.lr.l<View> st(JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) {
        this.ix = jSONObject2;
        i iVar = this.re;
        if (iVar != null) {
            iVar.st();
        }
        lg lgVar = new lg(jSONObject, jSONObject2, jSONObject3);
        this.v = lgVar;
        lgVar.st(this.p, this.x);
        this.iy = new com.byazt.bp.st();
        f fVar = this.eb;
        if (fVar instanceof com.byazt.xsv.ix) {
            ((com.byazt.xsv.ix) fVar).st(this.v.ix());
        }
        this.l = st(this.v.st(), (com.byazt.lr.l<View>) null);
        v vVar = this.c;
        if (vVar != null) {
            vVar.ix();
            if (this.c.l()) {
                this.c.st(this.dm);
            }
            this.c.st(this.re);
        }
        i iVar2 = this.re;
        if (iVar2 != null) {
            iVar2.ix();
            this.l.st(this.re);
            this.re.l();
        }
        ix(this.l);
        if (this.re != null) {
            jf jfVar = new jf();
            jfVar.st(0);
            jfVar.st(this.l);
            this.re.st(jfVar);
        }
        return this.l;
    }

    public boolean l() {
        return this.q;
    }

    public com.byazt.lr.l<View> st(lg.st stVar, JSONObject jSONObject, JSONObject jSONObject2) {
        this.ix = jSONObject;
        i iVar = this.re;
        if (iVar != null) {
            iVar.st();
        }
        this.iy = new com.byazt.bp.st();
        f fVar = this.eb;
        if (fVar instanceof com.byazt.xsv.ix) {
            ((com.byazt.xsv.ix) fVar).st(SocializeConstants.PROTOCOL_VERSON);
        }
        this.l = st(stVar, (com.byazt.lr.l<View>) null);
        i iVar2 = this.re;
        if (iVar2 != null) {
            iVar2.ix();
            this.l.st(this.re);
        }
        ix(this.l);
        return this.l;
    }

    public com.byazt.lr.l<View> st(lg.st stVar, com.byazt.lr.l<View> lVar) {
        List<lg.st> l;
        st.C0208st c0208st = null;
        if (!lg.k(stVar)) {
            return null;
        }
        dm dmVar = this.jf;
        if (dmVar != null) {
            dmVar.st(stVar);
        }
        String l2 = stVar.l();
        ix st = k.st(l2);
        ix ixVar = st;
        if (st == null) {
            this.f = true;
            if (this.g == null) {
                this.g = new ArrayList();
            }
            this.g.add(l2);
            l2 = "View";
            stVar.st("View");
            ix st2 = k.st("View");
            ixVar = st2;
            if (st2 == null) {
                return null;
            }
        }
        com.byazt.lr.l st3 = ixVar.st(this.st);
        if (st3 == null) {
            return null;
        }
        JSONObject k = stVar.k();
        st3.mi(com.byazt.zt.ix.st(stVar.st(), this.ix));
        st3.dm(l2);
        st3.l(k);
        st3.st(stVar);
        st3.ix(this.ix);
        lg lgVar = this.v;
        if (lgVar == null) {
            st3.l(true);
        } else {
            st3.l(lgVar.k());
        }
        st3.st(this.t);
        st3.st(this.iy);
        Iterator<String> keys = k.keys();
        if (lVar instanceof com.byazt.lr.st) {
            com.byazt.lr.st stVar2 = (com.byazt.lr.st) lVar;
            st.C0208st dm = stVar2.dm();
            st3.st(stVar2);
            c0208st = dm;
        }
        while (keys.hasNext()) {
            String next = keys.next();
            String st4 = com.byazt.zt.ix.st(k.optString(next), this.ix);
            st3.st(next, st4);
            v vVar = this.c;
            if (vVar != null) {
                vVar.st(next, st4);
            }
            if (c0208st != null) {
                c0208st.st(this.st, next, st4);
            }
        }
        if (c0208st != null) {
            st3.st(c0208st.st());
        }
        if (lVar != null && TextUtils.equals("virtualNode", lVar.wy()) && st3.a()) {
            this.q = true;
        }
        if (st3 instanceof com.byazt.lr.st) {
            List<lg.st> eb = stVar.eb();
            if (eb != null && eb.size() > 0) {
                if (TextUtils.equals(st3.mp(), "Swiper") && eb.size() != 1) {
                    com.byazt.hd.ax.k("UGTemplateEngine", "Swiper must be only one widget");
                }
                try {
                    Collections.sort(eb, new Comparator<lg.st>() { // from class: com.byazt.pvb.ek.1
                        @Override // java.util.Comparator
                        /* renamed from: st, reason: merged with bridge method [inline-methods] */
                        public int compare(lg.st stVar3, lg.st stVar4) {
                            return stVar3.k().optInt("order", 0) - stVar4.k().optInt("order", 0);
                        }
                    });
                } catch (Throwable unused) {
                }
                Iterator<lg.st> it = eb.iterator();
                while (it.hasNext()) {
                    com.byazt.lr.l<View> st5 = st(it.next(), (com.byazt.lr.l<View>) st3);
                    if (st5 != null && !st5.a()) {
                        ((com.byazt.lr.st) st3).st(st5, st5.gi());
                    }
                }
            } else {
                if (TextUtils.equals(st3.mp(), "RecyclerLayout") && (l = this.v.l()) != null && l.size() > 0) {
                    Iterator<lg.st> it2 = l.iterator();
                    while (it2.hasNext()) {
                        com.byazt.lr.l<View> st6 = st(it2.next(), (com.byazt.lr.l<View>) st3);
                        if (st6 != null && st6.by()) {
                            ((com.byazt.lr.st) st3).st(st6);
                        }
                    }
                }
                return st3;
            }
        }
        this.l = st3;
        return st3;
    }

    public void ix(JSONObject jSONObject) {
        i iVar = this.re;
        if (iVar != null) {
            iVar.l();
        }
        this.ix = jSONObject;
        st(this.l, jSONObject);
        ix(this.l);
        if (this.re != null) {
            jf jfVar = new jf();
            jfVar.st(0);
            jfVar.st(this.l);
            this.re.st(jfVar);
        }
    }

    private void ix(com.byazt.lr.l<View> lVar) {
        List<com.byazt.lr.l<View>> mi;
        if (lVar == null) {
            return;
        }
        JSONObject x = lVar.x();
        Iterator<String> keys = x.keys();
        com.byazt.lr.st ab = lVar.ab();
        st.C0208st dm = ab != null ? ab.dm() : null;
        l(lVar);
        while (keys.hasNext()) {
            String next = keys.next();
            String st = com.byazt.zt.ix.st(x.optString(next), this.ix);
            lVar.st(next, st);
            if (dm != null) {
                dm.st(this.st, next, st);
            }
        }
        lVar.st(this.k);
        lVar.st(this.eb);
        lVar.st(this.mi);
        v vVar = this.c;
        if (vVar != null) {
            lVar.st(vVar);
        }
        re reVar = this.i;
        if (reVar != null) {
            lVar.st(reVar);
        }
        com.byazt.dn.ax axVar = this.lg;
        if (axVar != null) {
            lVar.st(axVar);
        }
        com.byazt.dn.t tVar = this.m;
        if (tVar != null) {
            lVar.st(tVar);
        }
        if ((lVar instanceof com.byazt.lr.st) && (mi = ((com.byazt.lr.st) lVar).mi()) != null && mi.size() > 0) {
            Iterator<com.byazt.lr.l<View>> it = mi.iterator();
            while (it.hasNext()) {
                ix(it.next());
            }
        }
        if (dm != null) {
            lVar.st(dm.st());
        }
        lVar.ix();
    }

    public List<String> ix() {
        return this.g;
    }

    public com.byazt.lr.l<View> st(JSONObject jSONObject) {
        i iVar = this.re;
        if (iVar != null) {
            iVar.st();
        }
        lg lgVar = new lg(jSONObject, this.ix);
        this.v = lgVar;
        f fVar = this.eb;
        if (fVar instanceof com.byazt.xsv.ix) {
            ((com.byazt.xsv.ix) fVar).st(lgVar.ix());
        }
        this.l = ix(this.v.st(), null);
        i iVar2 = this.re;
        if (iVar2 != null) {
            iVar2.ix();
            this.l.st(this.re);
        }
        return this.l;
    }

    public com.byazt.lr.l<View> st(lg.st stVar) {
        com.byazt.lr.l<View> ix = ix(stVar, null);
        this.l = ix;
        return ix;
    }

    public void st(com.byazt.lr.l lVar) {
        List<com.byazt.lr.l<View>> mi;
        if (lVar == null) {
            return;
        }
        com.byazt.lr.st ab = lVar.ab();
        if (ab != null) {
            st.C0208st dm = ab.dm();
            Iterator<String> keys = lVar.x().keys();
            while (keys.hasNext()) {
                String next = keys.next();
                String st = com.byazt.zt.ix.st(lVar.x().optString(next), this.ix);
                lVar.st(next, st);
                dm.st(this.st, next, st);
            }
            lVar.st(dm.st());
        }
        if (!(lVar instanceof com.byazt.lr.st) || (mi = ((com.byazt.lr.st) lVar).mi()) == null || mi.size() <= 0) {
            return;
        }
        Iterator<com.byazt.lr.l<View>> it = mi.iterator();
        while (it.hasNext()) {
            st(it.next());
        }
    }

    public void st(com.byazt.lr.l lVar, JSONObject jSONObject) {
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
                st(it.next(), jSONObject);
            }
            return;
        }
        lVar.st(jSONObject);
    }

    public void st(m mVar) {
        this.k = mVar;
    }

    public void st(f fVar) {
        com.byazt.xsv.st eb = com.byazt.gnl.eb.st().eb();
        if (eb == null) {
            this.eb = fVar;
            return;
        }
        com.byazt.xsv.ix st = eb.st(fVar);
        if (st == null) {
            this.eb = fVar;
            return;
        }
        st.st(this.ax);
        st.st(this.ek);
        st.ix(this.e);
        lg lgVar = this.v;
        if (lgVar != null) {
            st.st(lgVar.ix());
        }
        this.eb = st;
    }

    public void st(g gVar) {
        this.mi = gVar;
    }

    public void st(com.byazt.lr.l lVar, String str, Object... objArr) {
        List<com.byazt.lr.l<View>> mi;
        if (lVar == null) {
            return;
        }
        lVar.st(str, objArr);
        if (!(lVar instanceof com.byazt.lr.st) || (mi = ((com.byazt.lr.st) lVar).mi()) == null || mi.isEmpty()) {
            return;
        }
        Iterator<com.byazt.lr.l<View>> it = mi.iterator();
        while (it.hasNext()) {
            st(it.next(), str, objArr);
        }
    }

    public boolean st() {
        return this.f;
    }

    public void st(dm dmVar) {
        this.jf = dmVar;
    }

    public void st(re reVar) {
        this.i = reVar;
    }

    public void st(com.byazt.dn.ax axVar) {
        this.lg = axVar;
    }

    public void st(com.byazt.dn.t tVar) {
        this.m = tVar;
    }
}
