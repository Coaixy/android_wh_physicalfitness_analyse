package com.byazt.wf;

import android.util.SparseArray;
import com.bykv.vk.openvk.api.proto.PluginValueSet;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 2151, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ix implements k, l {
    public com.byazt.np.ix ix;
    public boolean k;
    public l l;
    public k st;

    public ix() {
    }

    private void st(int i, PluginValueSet pluginValueSet, l lVar) {
        this.st = new eb(i, pluginValueSet);
        this.l = new st();
    }

    public String a() {
        com.byazt.np.ix ixVar = this.ix;
        return ixVar != null ? ixVar.jf() : "";
    }

    @Override // com.byazt.wf.k
    public boolean ab() {
        k kVar = this.st;
        if (kVar != null) {
            return kVar.ab();
        }
        return false;
    }

    public boolean an() {
        return this.k;
    }

    @Override // com.byazt.wf.k
    public boolean ax() {
        k kVar = this.st;
        if (kVar != null) {
            return kVar.ax();
        }
        return false;
    }

    public String b() {
        com.byazt.np.ix ixVar = this.ix;
        return ixVar != null ? ixVar.ab() : "";
    }

    public com.byazt.np.ix by() {
        return this.ix;
    }

    @Override // com.byazt.wf.k
    public String c() {
        k kVar = this.st;
        return kVar != null ? kVar.c() : "";
    }

    @Override // com.byazt.wf.l
    public int dm() {
        l lVar = this.l;
        if (lVar != null) {
            return lVar.dm();
        }
        return 0;
    }

    @Override // com.byazt.wf.k
    public int dw() {
        k kVar = this.st;
        if (kVar != null) {
            return kVar.dw();
        }
        return 0;
    }

    @Override // com.byazt.wf.k
    public boolean e() {
        k kVar = this.st;
        if (kVar != null) {
            return kVar.e();
        }
        return false;
    }

    @Override // com.byazt.wf.l
    public void eb(int i) {
        l lVar = this.l;
        if (lVar != null) {
            lVar.eb(i);
        }
    }

    @Override // com.byazt.wf.k
    public int ek() {
        k kVar = this.st;
        if (kVar != null) {
            return kVar.ek();
        }
        return -1;
    }

    @Override // com.byazt.wf.k
    public int f() {
        k kVar = this.st;
        if (kVar != null) {
            return kVar.f();
        }
        return 0;
    }

    @Override // com.byazt.wf.k
    public String g() {
        k kVar = this.st;
        return kVar != null ? kVar.g() : "";
    }

    @Override // com.byazt.wf.k
    public String gi() {
        k kVar = this.st;
        return kVar != null ? kVar.gi() : "";
    }

    public int gu() {
        com.byazt.np.ix ixVar = this.ix;
        if (ixVar != null) {
            return ixVar.b();
        }
        return 0;
    }

    @Override // com.byazt.wf.k
    public int i() {
        k kVar = this.st;
        if (kVar != null) {
            return kVar.i();
        }
        return 0;
    }

    @Override // com.byazt.wf.l
    public int ix() {
        l lVar = this.l;
        if (lVar != null) {
            return lVar.ix();
        }
        return 0;
    }

    @Override // com.byazt.wf.k
    public com.byazt.nk.st iy() {
        k kVar = this.st;
        if (kVar != null) {
            return kVar.iy();
        }
        return null;
    }

    @Override // com.byazt.wf.k
    public String j() {
        k kVar = this.st;
        if (kVar != null) {
            return kVar.j();
        }
        return null;
    }

    public boolean ja() {
        int f = f();
        Map<String, Object> y = y();
        if (y == null) {
            return false;
        }
        Object obj = y.get("use_share_cache");
        return (obj instanceof Boolean) && (f == 1 || f == 5 || f == 10 || f == 7) && ((Boolean) obj).booleanValue();
    }

    @Override // com.byazt.wf.k
    public int jf() {
        k kVar = this.st;
        if (kVar != null) {
            return kVar.jf();
        }
        return 0;
    }

    public int jz() {
        com.byazt.np.ix ixVar = this.ix;
        if (ixVar != null) {
            return ixVar.z();
        }
        return 0;
    }

    @Override // com.byazt.wf.k
    public void k(String str) {
        k kVar = this.st;
        if (kVar != null) {
            kVar.k(str);
        }
    }

    @Override // com.byazt.wf.l
    public void l(String str) {
        l lVar = this.l;
        if (lVar != null) {
            lVar.l(str);
        }
    }

    @Override // com.byazt.wf.l
    public JSONObject lg() {
        l lVar = this.l;
        if (lVar != null) {
            return lVar.lg();
        }
        return null;
    }

    @Override // com.byazt.wf.l
    public String m() {
        l lVar = this.l;
        if (lVar != null) {
            return lVar.m();
        }
        return null;
    }

    @Override // com.byazt.wf.k
    public void mi(int i) {
        k kVar = this.st;
        if (kVar != null) {
            kVar.mi(i);
        }
    }

    @Override // com.byazt.wf.k
    public boolean mp() {
        k kVar = this.st;
        if (kVar != null) {
            return kVar.mp();
        }
        return false;
    }

    public String oj() {
        com.byazt.np.ix ixVar = this.ix;
        return ixVar != null ? ixVar.jz() : "";
    }

    @Override // com.byazt.wf.k
    public int p() {
        k kVar;
        if (5 != f() && 9 != f()) {
            return 1;
        }
        com.byazt.np.ix ixVar = this.ix;
        int q = ixVar != null ? ixVar.q() : 0;
        if (q == 0 && (kVar = this.st) != null) {
            q = kVar.p();
        }
        if (q <= 0) {
            return 1;
        }
        if (q >= 3) {
            return 3;
        }
        return q;
    }

    @Override // com.byazt.wf.k
    public String q() {
        k kVar = this.st;
        return kVar != null ? kVar.q() : "";
    }

    @Override // com.byazt.wf.k
    public String qj() {
        k kVar = this.st;
        return kVar != null ? kVar.qj() : "";
    }

    @Override // com.byazt.wf.k
    public void re(int i) {
        k kVar = this.st;
        if (kVar != null) {
            kVar.re(i);
        }
    }

    public int rt() {
        com.byazt.np.ix ixVar = this.ix;
        if (ixVar != null) {
            return ixVar.a();
        }
        return 0;
    }

    @Override // com.byazt.wf.k
    public float sl() {
        k kVar = this.st;
        if (kVar != null) {
            return kVar.sl();
        }
        return 0.0f;
    }

    @Override // com.byazt.wf.k
    public float t() {
        k kVar = this.st;
        if (kVar != null) {
            return kVar.t();
        }
        return 0.0f;
    }

    public String tp() {
        com.byazt.np.ix ixVar = this.ix;
        return ixVar != null ? ixVar.y() : "";
    }

    public long uh() {
        com.byazt.np.ix ixVar = this.ix;
        if (ixVar != null) {
            return ixVar.qj();
        }
        return 0L;
    }

    @Override // com.byazt.wf.k
    public Map<String, Object> ut() {
        k kVar = this.st;
        if (kVar != null) {
            return kVar.ut();
        }
        return null;
    }

    public l v() {
        return this.l;
    }

    @Override // com.byazt.wf.k
    public SparseArray<Object> vr() {
        k kVar = this.st;
        return kVar != null ? kVar.vr() : com.byazt.n.st.st.sparseArray();
    }

    @Override // com.byazt.wf.k
    public String wy() {
        k kVar = this.st;
        return kVar != null ? kVar.wy() : "";
    }

    @Override // com.byazt.wf.k
    public boolean x() {
        k kVar = this.st;
        if (kVar != null) {
            return kVar.x();
        }
        return false;
    }

    @Override // com.byazt.wf.k
    public Map<String, Object> y() {
        k kVar = this.st;
        return kVar != null ? kVar.y() : new ConcurrentHashMap();
    }

    @Override // com.byazt.wf.k
    public boolean yq() {
        k kVar = this.st;
        if (kVar != null) {
            return kVar.yq();
        }
        return false;
    }

    @Override // com.byazt.wf.k
    public int z() {
        k kVar = this.st;
        if (kVar != null) {
            return kVar.z();
        }
        return 0;
    }

    public double zw() {
        com.byazt.np.ix ixVar = this.ix;
        if (ixVar != null) {
            return ixVar.g();
        }
        return 0.0d;
    }

    public ix(int i, PluginValueSet pluginValueSet) {
        st(i, pluginValueSet, null);
    }

    @Override // com.byazt.wf.l
    public int eb() {
        l lVar = this.l;
        if (lVar != null) {
            return lVar.eb();
        }
        return 0;
    }

    @Override // com.byazt.wf.l
    public void ix(int i) {
        l lVar = this.l;
        if (lVar != null) {
            lVar.ix(i);
        }
    }

    @Override // com.byazt.wf.l
    public int k() {
        l lVar = this.l;
        if (lVar != null) {
            return lVar.k();
        }
        return 0;
    }

    @Override // com.byazt.wf.l
    public int l() {
        l lVar = this.l;
        if (lVar != null) {
            return lVar.l();
        }
        return 0;
    }

    @Override // com.byazt.wf.l
    public boolean mi() {
        l lVar = this.l;
        if (lVar != null) {
            return lVar.mi();
        }
        return false;
    }

    @Override // com.byazt.wf.l
    public String re() {
        l lVar = this.l;
        if (lVar != null) {
            return lVar.re();
        }
        return "";
    }

    @Override // com.byazt.wf.l
    public void st(JSONObject jSONObject) {
        l lVar = this.l;
        if (lVar != null) {
            lVar.st(jSONObject);
        }
    }

    public ix(ix ixVar) {
        if (ixVar != null) {
            st(ixVar.f(), com.byazt.n.st.st(ixVar.vr()).ix(), ixVar.v());
        }
    }

    @Override // com.byazt.wf.l
    public void ix(String str) {
        l lVar = this.l;
        if (lVar != null) {
            lVar.ix(str);
        }
    }

    @Override // com.byazt.wf.l
    public void k(int i) {
        l lVar = this.l;
        if (lVar != null) {
            lVar.k(i);
        }
    }

    @Override // com.byazt.wf.l
    public void l(int i) {
        l lVar = this.l;
        if (lVar != null) {
            lVar.l(i);
        }
    }

    public void st(com.byazt.np.ix ixVar) {
        this.ix = ixVar;
    }

    @Override // com.byazt.wf.l
    public String st() {
        l lVar = this.l;
        if (lVar != null) {
            return lVar.st();
        }
        return "";
    }

    @Override // com.byazt.wf.l
    public void st(String str) {
        l lVar = this.l;
        if (lVar != null) {
            lVar.st(str);
        }
    }

    @Override // com.byazt.wf.l
    public void st(int i) {
        l lVar = this.l;
        if (lVar != null) {
            lVar.st(i);
        }
    }

    public void st(PluginValueSet pluginValueSet) {
        if (this.st == null || pluginValueSet == null) {
            return;
        }
        this.st = new eb(f(), pluginValueSet);
    }

    public void st(boolean z) {
        this.k = z;
    }
}
