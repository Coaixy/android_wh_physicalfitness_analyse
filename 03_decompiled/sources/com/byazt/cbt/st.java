package com.byazt.cbt;

import android.content.Context;
import android.view.View;
import com.byazt.hv.dm;
import com.byazt.iv.tp;
import com.byazt.iv.uh;
import com.byazt.lw.k;
import com.byazt.tmb.lg;
import com.byazt.tmb.m;
import com.byazt.tmb.z;
import com.byazt.tmb.zw;
import java.util.HashMap;
import java.util.Map;

@com.byazt.od.st(st = {0, 1, 1170, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class st extends ix {
    public boolean dm;
    public lg eb;
    public String mi;
    public Map<String, Object> re;
    public com.byazt.jx.ix sl;
    public String v;
    public int lg = -1;
    public int m = -1;
    public boolean t = false;

    public st() {
    }

    private void re() {
        com.byazt.yk.l st = com.byazt.hv.ix.st();
        long j = st.get("click_to_live_duration", 0L);
        if (j == 0) {
            Map<String, Object> map = this.re;
            if (map != null) {
                map.remove("click_livead_duration");
                return;
            }
            return;
        }
        long currentTimeMillis = System.currentTimeMillis() - j;
        HashMap hashMap = new HashMap();
        hashMap.put("click_livead_duration", Long.valueOf(currentTimeMillis));
        st(hashMap);
        st.get("click_to_live_duration", 0L);
    }

    public Map<String, Object> eb() {
        return this.re;
    }

    public void ix(boolean z) {
        this.dm = z;
    }

    public lg k() {
        int i = this.lg;
        if (i != -1) {
            this.lg = -1;
        } else {
            i = -1;
        }
        float re = tp.re(this.ix);
        int dm = tp.dm(this.ix);
        float mi = tp.mi(this.ix);
        View m = this.l.m();
        View lg = this.l.lg();
        return new lg.st().re(this.l.iy()).eb(this.l.f()).k(this.l.q()).l(this.l.g()).ix(this.l.ek()).st(this.l.e()).ix(tp.st(m)).st(tp.st(lg)).l(tp.l(m)).k(tp.l(lg)).l(this.l.eb()).k(this.l.re()).eb(this.l.mi()).st(this.l.t()).ix(dm.iy().l() ? 1 : 2).st(this.v).st(re).st(dm).ix(mi).re(i).mi(this.m).dm(this.l.i()).eb(this.l.jf()).st(this.l.k()).ix(this.l.ix()).st(this.l.l()).st();
    }

    public String l() {
        return this.v;
    }

    public void st(boolean z) {
        this.t = z;
    }

    public void ix() {
        this.m = 1;
    }

    public void st(String str) {
        this.mi = str;
    }

    public void ix(String str) {
        this.v = str;
    }

    public void st() {
        this.lg = 1;
    }

    public void st(lg lgVar) {
        this.eb = lgVar;
    }

    public st(zw zwVar, Context context) {
        this.st = zwVar;
        this.ix = context;
        this.re = new HashMap();
    }

    @Override // com.byazt.cbt.ix, com.byazt.hmp.st
    public int st(Map<String, Object> map, com.byazt.hmp.l lVar) {
        if (this.t) {
            return 0;
        }
        com.byazt.jx.ix ixVar = this.sl;
        if (ixVar != null && ixVar.v() == 1) {
            return 0;
        }
        if (this.l == null) {
            this.l = new m();
        }
        if ("splash_ad".equals(this.mi) || "cache_splash_ad".equals(this.mi) || "splash_ad_landingpage".equals(this.mi)) {
            this.lg = this.lg == 1 ? 1 : 0;
        }
        Object obj = map.get("convert_res");
        boolean booleanValue = obj instanceof Boolean ? ((Boolean) obj).booleanValue() : false;
        if (this.eb == null) {
            this.eb = k();
        }
        Object obj2 = map.get("is_reward_live");
        if (obj2 instanceof Boolean ? ((Boolean) obj2).booleanValue() : false) {
            re();
        }
        if (map.containsKey("reward_browse_banner_from")) {
            this.re.put("refer", "banner");
        }
        if (z.st(this.st) && !k.st(String.valueOf(uh.sl(this.st))) && this.st.ef() != null) {
            this.re.put("refresh_num", Integer.valueOf(this.st.ef().l()));
        }
        Object obj3 = map.get("click_saas_action");
        if (obj3 != null && (obj3 instanceof Integer)) {
            this.re.put("click_saas_action", obj3);
        }
        Object obj4 = map.get("click_saas_area");
        if (obj3 != null && (obj3 instanceof Integer)) {
            this.re.put("click_saas_area", obj4);
        }
        st(true);
        com.byazt.zc.k.st("click", this.st, this.eb, this.mi, booleanValue, this.re, this.l.dm() ? 1 : 2, this.dm, this.l.st());
        return 0;
    }

    public void st(Map<String, Object> map) {
        Map<String, Object> map2 = this.re;
        if (map2 == null) {
            this.re = map;
        } else {
            map2.putAll(map);
        }
    }

    public void st(com.byazt.jx.ix ixVar) {
        this.sl = ixVar;
    }
}
