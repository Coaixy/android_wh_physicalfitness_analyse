package com.byazt.fe;

import com.byazt.hd.ax;
import com.byazt.hv.dm;
import com.byazt.hv.jf;
import com.byazt.iv.st;
import com.byazt.pw.BaseConstants;
import com.byazt.wg.re;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.hihonor.adsdk.base.g.j.e.a;
import com.huawei.openalliance.ad.constant.br;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 1914, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class ix implements com.byazt.io.ix {
    public com.byazt.lq.ix eb;
    public int st = 0;
    public int ix = 0;
    public boolean l = false;
    public st.ix k = new st.ix() { // from class: com.byazt.fe.ix.1
        @Override // com.byazt.iv.st.ix
        public void ix() {
            if (dm.iy().wy()) {
                return;
            }
            ix ixVar = ix.this;
            if (ixVar.l || ixVar.eb == null || ix.this.eb.re == null) {
                return;
            }
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.putOpt("ad_load_id", ix.this.eb.st);
                jSONObject.putOpt("ad_show_id", ix.this.eb.st());
                jSONObject.putOpt("node_line_version", "1.0.0");
                jSONObject.putOpt("unexpected_type", Integer.valueOf(ix.this.eb.m));
                jSONObject.putOpt("bidding_type", Integer.valueOf(com.byazt.nu.ix.st(ix.this.eb)));
                jSONObject.putOpt("node_line", com.byazt.nu.ix.st(ix.this.eb.lg));
                jSONObject.putOpt("node_line_detail", com.byazt.nu.ix.ix(ix.this.eb.lg));
                jSONObject.putOpt("creative_id", ix.this.eb.re.yj());
                jSONObject.putOpt("req_id", ix.this.eb.re.kr());
                jSONObject.putOpt(BaseConstants.EVENT_LABEL_EXTRA, ix.this.eb.re.oe());
                jSONObject.putOpt(a.hnadsc, Integer.valueOf(ix.this.eb.ix));
                jSONObject.putOpt("rit", ix.this.eb.l);
                jSONObject.putOpt("ad_info", ix.this.eb.re.hx());
                jSONObject.putOpt("ts", Long.valueOf(System.currentTimeMillis() / 1000));
                jSONObject.putOpt("need_node_line_detail", Boolean.valueOf(ix.this.ix()));
                com.byazt.nu.ix.st("key_tt_csj_node_line_" + ix.this.eb.st(), jSONObject.toString());
            } catch (Throwable unused) {
            }
        }

        @Override // com.byazt.iv.st.ix
        public void st() {
        }
    };

    @Override // com.byazt.io.ix
    public void eb(com.byazt.lq.ix ixVar, re reVar) {
        ax.st("Tme_node_line", "TTAdShowNodeLineObserver onInvisible : " + ixVar.st());
        ixVar.lg.add(new com.byazt.nu.st("ad_show", "invisible", reVar != null ? reVar.st() : System.currentTimeMillis(), ixVar.eb));
    }

    @Override // com.byazt.io.ix
    public void k(com.byazt.lq.ix ixVar, re reVar) {
        ax.st("Tme_node_line", "TTAdShowNodeLineObserver onVisible : " + ixVar.st());
        ixVar.lg.add(new com.byazt.nu.st("ad_show", "visible", reVar != null ? reVar.st() : System.currentTimeMillis(), ixVar.eb));
    }

    @Override // com.byazt.io.ix
    public void l(com.byazt.lq.ix ixVar, re reVar) {
        ax.st("Tme_node_line", "TTAdShowNodeLineObserver onShow : " + ixVar.st());
        if (st()) {
            this.eb = ixVar;
            dm.iy().k().st(this.k);
        }
        boolean af = jf.ix().af();
        if (!ixVar.mi || af) {
            com.byazt.nu.st stVar = new com.byazt.nu.st("ad_show", br.b.V, reVar != null ? reVar.st() : System.currentTimeMillis());
            stVar.st(ixVar.dm);
            this.st++;
            ixVar.lg.add(stVar);
            if (this.st > 1) {
                ixVar.m = 1;
            }
        }
    }

    @Override // com.byazt.io.ix
    public void mi(com.byazt.lq.ix ixVar, re reVar) {
        ax.st("Tme_node_line", "TTAdShowNodeLineObserver onEnd : " + ixVar.st());
        if (this.l) {
            return;
        }
        this.l = true;
        dm.iy().k().ix(this.k);
        ixVar.lg.add(new com.byazt.nu.st("ad_show", TtmlNode.END, reVar != null ? reVar.st() : System.currentTimeMillis(), ixVar.k));
        st(ixVar);
    }

    @Override // com.byazt.io.ix
    public void re(com.byazt.lq.ix ixVar, re reVar) {
        ax.st("Tme_node_line", "TTAdShowNodeLineObserver onClick : " + ixVar.st());
        if (st()) {
            this.eb = ixVar;
            dm.iy().k().st(this.k);
        }
        ixVar.lg.add(new com.byazt.nu.st("ad_show", "click", reVar != null ? reVar.st() : System.currentTimeMillis()));
        this.ix++;
        if (this.st == 0) {
            ixVar.m = 2;
        }
    }

    @Override // com.byazt.io.ix
    public void ix(com.byazt.lq.ix ixVar, re reVar) {
        ax.st("Tme_node_line", "TTAdShowNodeLineObserver onStart : " + ixVar.st());
        ixVar.lg.add(new com.byazt.nu.st("ad_show", "start", reVar != null ? reVar.st() : System.currentTimeMillis()));
    }

    @Override // com.byazt.io.ix
    public void st(com.byazt.lq.ix ixVar, re reVar) {
        ax.st("Tme_node_line", "TTAdShowNodeLineObserver onCreate : " + ixVar.st());
        ixVar.lg.add(new com.byazt.nu.st("ad_show", "create", reVar != null ? reVar.st() : System.currentTimeMillis()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean ix() {
        return jf.ix().qe();
    }

    private void st(com.byazt.lq.ix ixVar) {
        for (com.byazt.nu.st stVar : ixVar.lg) {
            ax.st("Tme_node_line", "lifecycleType:" + stVar.ix() + "  eventType:" + stVar.st() + "  ts:" + stVar.l() + "  source:" + stVar.k());
        }
        if (ixVar.re == null) {
            return;
        }
        ax.st("Tme_node_line", "n_l_send  n_l:" + com.byazt.nu.ix.st(ixVar.lg) + "  l_l_id:" + ixVar.st);
        if (!(this.st == 0 && this.ix == 0) && st()) {
            com.byazt.nu.ix.st(ixVar.lg, ixVar, ix(), ixVar.m);
            com.byazt.nu.ix.st("key_tt_csj_node_line_" + ixVar.st());
        }
    }

    private boolean st() {
        return jf.ix().dk();
    }
}
