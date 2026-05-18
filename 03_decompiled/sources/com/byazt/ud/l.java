package com.byazt.ud;

import android.content.Context;
import android.os.Process;
import com.byazt.ku.dm;
import com.byazt.xe.ek;
import com.igexin.sdk.PushConsts;
import com.qq.e.ads.nativ.NativeUnifiedADAppInfoImpl;
import com.umeng.analytics.pro.bm;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 240, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public abstract class l {
    public k eb;
    public Context ix;
    public ix k;
    public com.byazt.ku.eb l = dm.st().l();
    public com.byazt.ku.l st;

    public l(com.byazt.ku.l lVar, Context context, ix ixVar, k kVar) {
        this.st = lVar;
        this.ix = context;
        this.k = ixVar;
        this.eb = kVar;
    }

    private void eb(com.byazt.ja.st stVar) {
        List<com.byazt.ku.st> st = dm.ix().st(this.st);
        if (st != null) {
            JSONObject jSONObject = new JSONObject();
            Iterator<com.byazt.ku.st> it = st.iterator();
            while (it.hasNext()) {
                Map<? extends String, ? extends String> st2 = it.next().st(this.st);
                if (st2 != null) {
                    try {
                        for (String str : st2.keySet()) {
                            jSONObject.put(str, st2.get(str));
                        }
                    } catch (Throwable unused) {
                    }
                }
            }
            stVar.st("custom", jSONObject);
        }
    }

    public boolean ix() {
        return true;
    }

    public void k(com.byazt.ja.st stVar) {
        stVar.ix(com.byazt.j.k.st(dm.eb().k(), dm.eb().eb()));
    }

    public void l(com.byazt.ja.st stVar) {
        Map<String, Object> st = dm.st().st();
        if (st == null) {
            return;
        }
        if (st.containsKey("app_version")) {
            stVar.st("crash_version", st.get("app_version"));
        }
        if (st.containsKey(NativeUnifiedADAppInfoImpl.Keys.VERSION_NAME)) {
            stVar.st("app_version", st.get(NativeUnifiedADAppInfoImpl.Keys.VERSION_NAME));
        }
        if (st.containsKey("version_code")) {
            try {
                stVar.st("crash_version_code", Integer.valueOf(Integer.parseInt(st.get("version_code").toString())));
            } catch (Exception unused) {
                stVar.st("crash_version_code", st.get("version_code"));
            }
        }
        if (st.containsKey("update_version_code")) {
            try {
                stVar.st("crash_update_version_code", Integer.valueOf(Integer.parseInt(st.get("update_version_code").toString())));
            } catch (Exception unused2) {
                stVar.st("crash_update_version_code", st.get("update_version_code"));
            }
        }
    }

    public boolean st() {
        return true;
    }

    public void ix(com.byazt.ja.st stVar) {
        ix ixVar;
        if (ix() && (ixVar = this.k) != null) {
            stVar.st(ixVar);
        }
        stVar.st(dm.re());
        ix ixVar2 = this.k;
        stVar.st("is_background", Boolean.valueOf((ixVar2 == null || !ixVar2.l()) && !com.byazt.xe.st.st(this.ix)));
        stVar.st(PushConsts.KEY_SERVICE_PIT, Integer.valueOf(Process.myPid()));
        stVar.st(bm.Z, Integer.valueOf(this.eb.st()));
        stVar.st(this.l.eb());
        stVar.ix(dm.lg());
        stVar.st(dm.m(), dm.v());
        stVar.st(this.l.re());
        stVar.st(ek.st(this.ix));
        if (st()) {
            k(stVar);
        }
        stVar.st(this.l.k());
        String mi = dm.mi();
        if (mi != null) {
            stVar.st("business", mi);
        }
        if (dm.dm()) {
            stVar.st("is_mp", (Object) 1);
        }
        stVar.l(dm.ix().st());
        stVar.st("crash_uuid", UUID.randomUUID().toString());
    }

    public com.byazt.ja.st st(com.byazt.ja.st stVar) {
        if (stVar == null) {
            stVar = new com.byazt.ja.st();
        }
        ix(stVar);
        eb(stVar);
        return stVar;
    }
}
