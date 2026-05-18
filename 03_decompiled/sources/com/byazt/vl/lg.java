package com.byazt.vl;

import android.content.Context;
import android.os.Looper;
import com.byazt.hd.e;
import com.byazt.hv.jf;
import java.util.UUID;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 445, 57})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class lg implements com.byazt.ul.k {
    @Override // com.byazt.ul.k
    public boolean ax() {
        return jf.ix().z();
    }

    @Override // com.byazt.ul.k
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public ExecutorService dm() {
        return com.byazt.id.mi.ix();
    }

    @Override // com.byazt.ul.k
    public String eb() {
        return com.byazt.iv.v.t();
    }

    @Override // com.byazt.ul.k
    public Looper ek() {
        return com.byazt.uf.st.st().ix().getLooper();
    }

    @Override // com.byazt.ul.k
    public String ix() {
        return "csj_";
    }

    @Override // com.byazt.ul.k
    public boolean k() {
        return com.byazt.kl.lg.st();
    }

    @Override // com.byazt.ul.k
    public boolean l() {
        return jf.ix().ab();
    }

    @Override // com.byazt.ul.k
    public Executor lg() {
        return com.byazt.id.mi.st();
    }

    @Override // com.byazt.ul.k
    public int m() {
        return 0;
    }

    @Override // com.byazt.ul.k
    public com.byazt.pc.ix mi() {
        return new m(com.byazt.xn.eb.st().ix().l());
    }

    @Override // com.byazt.ul.k
    public boolean re() {
        return true;
    }

    @Override // com.byazt.ul.k
    public com.byazt.ul.dm sl() {
        return st.st;
    }

    @Override // com.byazt.ul.k
    public boolean st() {
        return false;
    }

    @Override // com.byazt.ul.k
    public boolean t() {
        return false;
    }

    @Override // com.byazt.ul.k
    public com.byazt.go.l v() {
        return null;
    }

    @Override // com.byazt.ul.k
    public String ix(String str) {
        return com.byazt.hd.st.ix(str);
    }

    @Override // com.byazt.ul.k
    public com.byazt.ul.ix st(JSONObject jSONObject) {
        try {
            jSONObject.put("is_new", true);
            jSONObject.put("sdk_session_id", ix.st);
        } catch (JSONException e) {
            com.byazt.hd.ax.st(e);
        }
        com.byazt.st.st stVar = new com.byazt.st.st(UUID.randomUUID().toString(), com.byazt.ir.ix.ix().st("new_adlog_monitor").ix(jSONObject.toString()).st());
        stVar.l((byte) 0);
        stVar.ix((byte) 2);
        stVar.st((byte) 1);
        return stVar;
    }

    @Override // com.byazt.ul.k
    public boolean st(Context context) {
        return e.st(context);
    }

    @Override // com.byazt.ul.k
    public String st(String str) {
        return com.byazt.hd.st.l(str);
    }

    @Override // com.byazt.ul.k
    public void st(JSONObject jSONObject, JSONObject jSONObject2) {
        boolean nb = jf.ix().nb();
        if (jSONObject2 != null && jSONObject2.optInt("success") == 1 && nb) {
            return;
        }
        com.byazt.zc.k.st(jSONObject, jSONObject2);
    }
}
