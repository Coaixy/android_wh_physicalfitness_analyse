package com.byazt.qd;

import android.content.Context;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.View;
import androidx.core.view.MotionEventCompat;
import com.byazt.hv.jf;
import com.byazt.hv.z;
import com.byazt.kl.lg;
import com.byazt.tmb.uh;
import com.byazt.tmb.zw;
import com.byazt.zr.eb;
import com.byazt.zr.k;
import com.byazt.zr.mi;
import com.umeng.socialize.net.utils.SocializeProtocolConstants;
import java.util.Map;
import java.util.function.Function;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 897, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ix {
    public final k st;

    @com.byazt.od.st(st = {0, 1, 897, 29})
    public static final class st {
        public static final ix st = new ix();
    }

    public static final ix st() {
        return st.st;
    }

    public JSONObject dm() {
        return this.st.dm();
    }

    public int eb() {
        return this.st.eb();
    }

    public int ix(Context context, zw zwVar, Map<String, Object> map) {
        return this.st.ix(context, zwVar, map);
    }

    public void k() {
        this.st.k();
    }

    public int l() {
        return this.st.ix();
    }

    public long lg() {
        return this.st.l();
    }

    public String mi() {
        return this.st.mi();
    }

    public int re() {
        return com.byazt.eb.k.st().l();
    }

    private ix() {
        if (!lg.st()) {
            this.st = new com.byazt.zr.ix();
            return;
        }
        if (z.mi) {
            this.st = new mi();
        } else if (z.dm()) {
            this.st = new eb();
        } else {
            this.st = new com.byazt.zr.ix();
        }
    }

    public void eb(zw zwVar) {
        this.st.k(zwVar);
    }

    public boolean ix(zw zwVar) {
        if (zwVar == null || TextUtils.isEmpty(zwVar.ld())) {
            return false;
        }
        return st(zwVar.ld(), zwVar.tj());
    }

    public void k(final zw zwVar) {
        if (zwVar == null) {
            return;
        }
        eb(zwVar);
        if (TextUtils.isEmpty(zwVar.ld())) {
            return;
        }
        int l = com.byazt.eb.k.st().l() + 1;
        if (l > 100) {
            l = 100;
        }
        com.byazt.eb.k.st().st(l);
        final int l2 = l();
        final int eb = eb();
        final long elapsedRealtime = SystemClock.elapsedRealtime() - Process.getStartElapsedRealtime();
        if (zwVar.tj() == 1 && zwVar.fj() == 1) {
            com.byazt.vl.ix.l().st(new com.byazt.lvb.st() { // from class: com.byazt.qd.ix.1
                @Override // com.byazt.lvb.st
                public com.byazt.ir.st st() throws Exception {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put(SocializeProtocolConstants.PROTOCOL_KEY_EXTEND, zwVar.oe());
                        jSONObject.put("live_sdk_status", l2);
                        jSONObject.put("live_auth_status", eb);
                        jSONObject.put("app_start_time", elapsedRealtime);
                        jSONObject.put("is_web", zwVar.ix());
                    } catch (Throwable unused) {
                    }
                    return com.byazt.ir.ix.ix().st("saas_miss").ix(jSONObject.toString());
                }
            }, "saas_miss", true);
        }
    }

    public int l(zw zwVar) {
        if (jf.ix().pc()) {
            return this.st.b_(zwVar);
        }
        return 0;
    }

    public boolean re(zw zwVar) {
        return zwVar != null && zwVar.tp() == 2;
    }

    public void st(Function<SparseArray<Object>, Object> function) {
        this.st.st(function);
    }

    public int st(Context context, zw zwVar, Map<String, Object> map) {
        if (context == null || zwVar == null) {
            return 5;
        }
        return this.st.st(context, zwVar, map);
    }

    public void ix() {
        this.st.st();
    }

    public void st(String str, boolean z) {
        this.st.st(str, z);
    }

    public int st(zw zwVar, com.byazt.zr.l lVar, String str) {
        return this.st.st(zwVar, lVar, str);
    }

    public boolean st(zw zwVar) {
        return this.st.st(zwVar);
    }

    public void st(String str, zw zwVar, long j) {
        this.st.st(str, zwVar, j);
    }

    public boolean st(String str, int i) {
        return this.st.st(str, i);
    }

    public void st(View view, uh uhVar, Map<String, Object> map, Map<String, Object> map2) {
        Object tag;
        if (view == null || uhVar == null || (tag = view.getTag(67108864)) == null || !(tag instanceof Integer)) {
            return;
        }
        int intValue = ((Integer) tag).intValue();
        int i = intValue & 255;
        int i2 = (intValue & MotionEventCompat.ACTION_POINTER_INDEX_MASK) >>> 8;
        if (i <= 0 || i2 <= 0) {
            return;
        }
        if (i == 101 && !uhVar.l()) {
            i = 102;
        }
        map.put("live_saas_param_interaction_type", Integer.valueOf(i));
        map2.put("click_saas_area", Integer.valueOf(i2));
    }

    public int st(String str) {
        return this.st.st(str);
    }

    public int st(com.byazt.qyb.ix ixVar, boolean z) {
        return this.st.st(ixVar, z);
    }

    public void st(com.byazt.hmk.k kVar) {
        this.st.st(kVar);
    }
}
