package com.byazt.xh;

import android.content.Context;
import android.os.Looper;
import android.view.MotionEvent;
import android.view.View;
import com.byazt.dn.re;
import com.byazt.hv.q;
import com.byazt.pvb.e;
import com.byazt.pvb.ek;
import com.byazt.pvb.f;
import com.byazt.pvb.g;
import com.byazt.zc.mi;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 1276, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ix implements f, g {
    public g eb;
    public mi ix;
    public st k;
    public com.byazt.lr.l<View> l;
    public int mi;
    public String re;
    public Context st;

    public interface st {
        void st(e eVar);
    }

    public ix(Context context, mi miVar, String str, int i) {
        this.st = context;
        this.ix = miVar;
        this.re = str;
        this.mi = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ix(JSONObject jSONObject, JSONObject jSONObject2, com.byazt.sfz.mi miVar) {
        ek ekVar = new ek(this.st);
        com.byazt.lr.l<View> st2 = ekVar.st(jSONObject);
        this.l = st2;
        if (st2 == null) {
            mi miVar2 = this.ix;
            if (miVar2 != null) {
                miVar2.st(-1, "ugeno render fail");
            }
            if (miVar != null) {
                miVar.st(-1, "");
                return;
            }
            return;
        }
        ekVar.st((g) this);
        ekVar.st((f) this);
        ekVar.ix(jSONObject2);
        this.ix.st(0L);
        if (miVar != null) {
            miVar.st(this.l);
        }
    }

    @Override // com.byazt.pvb.f
    public void st(com.byazt.lr.l lVar, String str, re.st stVar) {
    }

    public void st(st stVar) {
        this.k = stVar;
    }

    public void st(g gVar) {
        this.eb = gVar;
    }

    public void st(final JSONObject jSONObject, final JSONObject jSONObject2, final com.byazt.sfz.mi miVar) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            ix(jSONObject, jSONObject2, miVar);
        } else {
            q.re().post(new Runnable() { // from class: com.byazt.xh.ix.1
                @Override // java.lang.Runnable
                public void run() {
                    ix.this.ix(jSONObject, jSONObject2, miVar);
                }
            });
        }
    }

    @Override // com.byazt.pvb.f
    public void st(e eVar, f.ix ixVar, f.st stVar) {
        st stVar2;
        if (eVar == null || eVar.ix() != 1 || (stVar2 = this.k) == null) {
            return;
        }
        stVar2.st(eVar);
    }

    @Override // com.byazt.pvb.g
    public void st(com.byazt.lr.l lVar, MotionEvent motionEvent) {
        g gVar = this.eb;
        if (gVar != null) {
            gVar.st(lVar, motionEvent);
        }
    }
}
