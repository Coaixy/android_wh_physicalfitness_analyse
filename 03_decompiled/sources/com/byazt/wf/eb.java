package com.byazt.wf;

import android.text.TextUtils;
import android.util.SparseArray;
import com.bykv.vk.openvk.api.proto.PluginValueSet;
import com.tencent.smtt.sdk.TbsListener;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@com.byazt.od.st(st = {0, 1, 2151, TbsListener.ErrorCode.DOWNLOAD_REDIRECT_EMPTY})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class eb implements k {
    public PluginValueSet eb;
    public com.byazt.nk.ix ix;
    public int k;
    public Map<String, Object> l;
    public com.byazt.nk.st st;
    public int re = -1;
    public String mi = "";

    public eb(int i, PluginValueSet pluginValueSet) {
        if (pluginValueSet == null) {
            com.byazt.orw.ix.ix("AdLinkInfo", "valueset is null");
            return;
        }
        this.eb = pluginValueSet;
        this.k = i;
        com.byazt.nk.st stVar = new com.byazt.nk.st(pluginValueSet.sparseArray());
        this.st = stVar;
        this.ix = stVar.qj();
    }

    @Override // com.byazt.wf.k
    public boolean ab() {
        com.byazt.nk.ix ixVar = this.ix;
        if (ixVar != null) {
            return ixVar.l();
        }
        return false;
    }

    @Override // com.byazt.wf.k
    public boolean ax() {
        com.byazt.nk.st stVar = this.st;
        if (stVar != null) {
            return stVar.v();
        }
        return false;
    }

    @Override // com.byazt.wf.k
    public String c() {
        com.byazt.nk.ix ixVar;
        com.byazt.nk.st stVar = this.st;
        String x = stVar != null ? stVar.x() : "";
        return (!TextUtils.isEmpty(x) || (ixVar = this.ix) == null) ? x : ixVar.ax();
    }

    @Override // com.byazt.wf.k
    public int dw() {
        com.byazt.nk.ix ixVar;
        com.byazt.nk.st stVar = this.st;
        int c = stVar != null ? stVar.c() : 0;
        return (c != 0 || (ixVar = this.ix) == null) ? c : ixVar.ek();
    }

    @Override // com.byazt.wf.k
    public boolean e() {
        com.byazt.nk.ix ixVar = this.ix;
        if (ixVar != null) {
            return ixVar.lg();
        }
        return false;
    }

    @Override // com.byazt.wf.k
    public int ek() {
        return this.re;
    }

    @Override // com.byazt.wf.k
    public int f() {
        return this.k;
    }

    @Override // com.byazt.wf.k
    public String g() {
        com.byazt.nk.ix ixVar = this.ix;
        return ixVar != null ? ixVar.dm() : "";
    }

    @Override // com.byazt.wf.k
    public String gi() {
        com.byazt.nk.st stVar = this.st;
        return stVar != null ? stVar.t() : "";
    }

    @Override // com.byazt.wf.k
    public int i() {
        com.byazt.nk.st stVar = this.st;
        if (stVar != null) {
            return stVar.mi();
        }
        return 0;
    }

    @Override // com.byazt.wf.k
    public com.byazt.nk.st iy() {
        return this.st;
    }

    @Override // com.byazt.wf.k
    public String j() {
        com.byazt.nk.st stVar = this.st;
        if (stVar != null) {
            return stVar.z();
        }
        return null;
    }

    @Override // com.byazt.wf.k
    public int jf() {
        com.byazt.nk.st stVar = this.st;
        if (stVar != null) {
            return stVar.re();
        }
        return 0;
    }

    @Override // com.byazt.wf.k
    public void k(String str) {
        this.mi = str;
    }

    @Override // com.byazt.wf.k
    public void mi(int i) {
        this.k = i;
    }

    @Override // com.byazt.wf.k
    public boolean mp() {
        com.byazt.nk.ix ixVar = this.ix;
        if (ixVar != null) {
            return ixVar.mi();
        }
        return false;
    }

    @Override // com.byazt.wf.k
    public int p() {
        com.byazt.nk.st stVar = this.st;
        if (stVar != null) {
            return stVar.sl();
        }
        return 1;
    }

    @Override // com.byazt.wf.k
    public String q() {
        if (!TextUtils.isEmpty(this.mi)) {
            return this.mi;
        }
        com.byazt.nk.st stVar = this.st;
        return stVar != null ? stVar.k() : "";
    }

    @Override // com.byazt.wf.k
    public String qj() {
        com.byazt.nk.st stVar = this.st;
        return stVar != null ? stVar.ax() : "";
    }

    @Override // com.byazt.wf.k
    public void re(int i) {
        this.re = i;
    }

    @Override // com.byazt.wf.k
    public float sl() {
        com.byazt.nk.st stVar = this.st;
        if (stVar != null) {
            return stVar.dm();
        }
        return 0.0f;
    }

    @Override // com.byazt.wf.k
    public float t() {
        com.byazt.nk.st stVar = this.st;
        if (stVar != null) {
            return stVar.lg();
        }
        return 0.0f;
    }

    @Override // com.byazt.wf.k
    public Map<String, Object> ut() {
        com.byazt.nk.st stVar = this.st;
        if (stVar != null) {
            return stVar.ab();
        }
        return null;
    }

    @Override // com.byazt.wf.k
    public SparseArray<Object> vr() {
        PluginValueSet pluginValueSet = this.eb;
        if (pluginValueSet != null) {
            return pluginValueSet.sparseArray();
        }
        return null;
    }

    @Override // com.byazt.wf.k
    public String wy() {
        Map<String, Object> re;
        com.byazt.nk.ix ixVar = this.ix;
        if (ixVar == null || (re = ixVar.re()) == null) {
            return "";
        }
        Object obj = re.get("testToolSlotId");
        return obj instanceof String ? (String) obj : "";
    }

    @Override // com.byazt.wf.k
    public boolean x() {
        com.byazt.nk.st stVar = this.st;
        if (stVar != null) {
            return stVar.m();
        }
        return false;
    }

    @Override // com.byazt.wf.k
    public Map<String, Object> y() {
        Map<String, Object> map = this.l;
        if (map != null) {
            return map;
        }
        if (this.ix != null) {
            this.l = new ConcurrentHashMap();
            Map<String, Object> re = this.ix.re();
            if (re != null && re.size() > 0) {
                for (Map.Entry<String, Object> entry : re.entrySet()) {
                    if (entry.getKey() != null && entry.getValue() != null) {
                        this.l.put(entry.getKey(), entry.getValue());
                    }
                }
            }
        }
        if (this.l == null) {
            this.l = new ConcurrentHashMap();
        }
        return this.l;
    }

    @Override // com.byazt.wf.k
    public boolean yq() {
        com.byazt.nk.st stVar = this.st;
        if (stVar != null) {
            return stVar.gi();
        }
        return false;
    }

    @Override // com.byazt.wf.k
    public int z() {
        com.byazt.nk.st stVar = this.st;
        if (stVar != null) {
            return stVar.ek();
        }
        return 0;
    }
}
