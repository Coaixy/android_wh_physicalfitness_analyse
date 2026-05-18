package com.byazt.sn;

import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import com.byazt.hd.e;
import com.byazt.hv.i;
import com.byazt.hv.jf;
import com.byazt.iv.uh;
import com.byazt.sn.st;
import com.byazt.sq.NativeVideoTsView;
import com.byazt.sq.mi;
import com.byazt.tmb.zw;
import com.hihonor.adsdk.base.c;
import java.util.HashMap;
import java.util.Map;

@com.byazt.od.st(st = {0, 1, 660, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class l extends st {
    public boolean dm;
    public mi mi;
    public int re;

    private boolean dm() {
        return lg() && ix(this.k) && !this.eb.ix();
    }

    private boolean ix(View view) {
        if (view == null) {
            return false;
        }
        if ((view instanceof NativeVideoTsView) || view.getId() == 2114387961 || view.getId() == 2114387664 || view.getId() == 2114387957 || view.getId() == 2114387764 || view.getId() == 2114387686 || view.getId() == 2114387626) {
            return true;
        }
        if (!(view instanceof ViewGroup)) {
            return false;
        }
        int i = 0;
        while (true) {
            ViewGroup viewGroup = (ViewGroup) view;
            if (i >= viewGroup.getChildCount()) {
                return false;
            }
            if (ix(viewGroup.getChildAt(i))) {
                return true;
            }
            i++;
        }
    }

    private boolean lg() {
        if (this.st == null || m() || !zw.ix(this.st)) {
            return false;
        }
        if (this.re == 0) {
            this.re = uh.v(this.st);
        }
        eb();
        mi();
        re();
        if (this.re == 5 && v() && mi() && !eb() && !re()) {
            return false;
        }
        int i = this.re;
        return i == 1 || i == 2 || i == 5;
    }

    private boolean m() {
        return this.dm;
    }

    private boolean v() {
        zw zwVar = this.st;
        return zwVar != null && zwVar.ds() == 1 && zw.ix(this.st);
    }

    public boolean eb() {
        mi miVar = this.mi;
        if (miVar == null) {
            return false;
        }
        return miVar.st();
    }

    public boolean mi() {
        zw zwVar = this.st;
        if (zwVar == null) {
            return true;
        }
        int re = jf.ix().re(uh.sl(zwVar));
        if (re == 1) {
            return e.k(this.ix);
        }
        if (re == 2) {
            return e.eb(this.ix) || e.k(this.ix) || e.re(this.ix);
        }
        if (re != 3) {
            return re != 5 || e.k(this.ix) || e.re(this.ix);
        }
        return false;
    }

    public boolean re() {
        mi miVar = this.mi;
        if (miVar == null) {
            return false;
        }
        return miVar.ix();
    }

    @Override // com.byazt.sn.st, com.byazt.hmp.st
    public int st(Map<String, Object> map, com.byazt.hmp.l lVar) {
        boolean z;
        ix(this.st.hb());
        l();
        final st.InterfaceC0272st st = this.eb.st();
        com.byazt.nf.mi.st(new Runnable() { // from class: com.byazt.sn.l.1
            @Override // java.lang.Runnable
            public void run() {
                st.InterfaceC0272st interfaceC0272st = st;
                if (interfaceC0272st != null) {
                    interfaceC0272st.st(l.this.k, l.this.eb.l());
                }
            }
        });
        Map<String, Object> dm = this.eb.dm();
        String x = this.l.x();
        if (TextUtils.isEmpty(x)) {
            x = "clickEvent";
        }
        String str = x;
        if (TextUtils.isEmpty(str)) {
            return 0;
        }
        dm.put("click_from_uchain", 1);
        dm.put("event_type", str);
        uh.z();
        HashMap hashMap = new HashMap();
        hashMap.put("material_meta", this.st);
        hashMap.put("click_chain", lVar);
        hashMap.put("dpa_tag", this.l.p());
        hashMap.put("context", this.ix);
        hashMap.put("event_tag", this.eb.lg());
        hashMap.put("source", Integer.valueOf(this.eb.mi()));
        hashMap.put("view", this.k);
        View view = this.k;
        if (view instanceof TextView) {
            CharSequence text = ((TextView) view).getText();
            z = text != null && (text.toString().contains(c.g1.hnadsa) || text.toString().contains("安装"));
            if (this.k instanceof Button) {
                z = true;
            }
        } else {
            z = false;
        }
        hashMap.put("is_click_button", Boolean.valueOf(z || this.l.k()));
        hashMap.put("handle_chain_data", map);
        com.byazt.sv.l re = this.eb.re();
        if (re != null) {
            hashMap.put("download_adapter", re);
            hashMap.put("is_market_covert", Boolean.valueOf(re.k()));
            hashMap.put("has_show_dl_factors", Boolean.valueOf(re.mi()));
            hashMap.putAll(re.re());
        } else {
            hashMap.put("has_show_dl_factors", Boolean.FALSE);
        }
        Map<String, Object> st2 = com.byazt.prg.st.st().st(this.st.hashCode() + this.st.kr());
        this.mi = (mi) i.st(this.st.um(), mi.class);
        Object remove = st2.remove("is_express_ad");
        if (remove instanceof Boolean) {
            this.dm = ((Boolean) remove).booleanValue();
        }
        hashMap.put("is_video_lp", Boolean.valueOf(dm()));
        hashMap.putAll(st2);
        Boolean bool = Boolean.FALSE;
        hashMap.put("convert_from_downloader", bool);
        hashMap.put("convert_from_landing_page", Boolean.valueOf(this.eb.ix()));
        hashMap.put("pip_controller", this.eb.sl());
        com.byazt.yfb.st stVar = new com.byazt.yfb.st(this.st, this.ix, this.eb.lg(), this.eb.mi());
        stVar.st(!dm() && this.eb.k());
        stVar.ix(this.eb.m());
        hashMap.put("is_open_web_page", bool);
        stVar.ix(hashMap);
        hashMap.put("activity_type", Integer.valueOf(uh.st(stVar.st())));
        hashMap.put("is_feed_register_direct_download", Boolean.valueOf(this.l.k()));
        com.byazt.cg.st.st(this.st, dm, str, hashMap, this.eb.lg(), new HashMap());
        k();
        return 0;
    }
}
