package com.byazt.oz;

import com.byazt.hv.jf;
import com.byazt.hv.z;
import com.byazt.id.mi;
import com.byazt.id.v;
import com.byazt.pm.ix;
import com.hihonor.adsdk.base.mediation.adn.AdnConfig;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 705, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st {
    public static boolean ix = false;
    public static volatile boolean st = true;

    public static void ix() {
        JSONObject vz = jf.ix().vz();
        if (vz == null) {
            return;
        }
        v vVar = v.ix;
        int optInt = vz.optInt("big_max_mum", 50);
        if (optInt > 0) {
            vVar.k(optInt);
        }
        int optInt2 = vz.optInt("core_count", 0);
        if (optInt2 > 0) {
            vVar.l(optInt2);
        }
        int optInt3 = vz.optInt("big_keep_alive", 0);
        if (optInt3 > 0) {
            vVar.st(optInt3);
        }
        vVar.eb(vz.optBoolean("big_priority", false));
        vVar.l(vz.optBoolean("catch_oom", true));
        vVar.ix(vz.optBoolean("forbid_autosize_oom", true));
        vVar.re(vz.optBoolean("enable_proxy", true));
        st = vz.optBoolean("can_set_crash", true);
        mi.st(vz.optBoolean("autosize", true));
        vVar.lg(vz.optBoolean("report_task", false));
        vVar.ix(vz.optInt("wait_in_big", 50));
        vVar.l(vz.optInt("wait_in_little", 2000));
        vVar.k(vz.optInt("run_cost", 6000));
    }

    public static void st() {
        if (ix) {
            return;
        }
        ix = true;
        v vVar = v.ix;
        vVar.st(11);
        vVar.k(z.st());
        vVar.l(true);
        vVar.st(true);
        vVar.ix(true);
        vVar.st(new ix() { // from class: com.byazt.oz.st.1
            @Override // com.byazt.pm.ix
            public String st(String str) {
                return str != null ? str.startsWith(AdnConfig.a.hnadsb) ? str : "csj_".concat(str) : "csj_uk";
            }
        });
    }
}
