package com.byazt.il;

import android.os.Looper;
import android.os.Message;
import com.byazt.aji.g;
import com.byazt.gx.l;
import com.byazt.gx.m;
import com.byazt.hd.ab;
import com.byazt.hv.jf;
import com.byazt.md.ix;
import com.byazt.pvb.i;
import com.byazt.qw.ix;
import com.byazt.qw.mi;
import com.byazt.tmb.zw;
import com.byazt.ty.dm;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 30, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st implements ab.st {
    public dm eb;
    public mi ix;
    public com.byazt.ty.mi k;
    public final zw l;
    public ix re;
    public ab st = new ab(Looper.getMainLooper(), this);

    public st(zw zwVar) {
        this.l = zwVar;
    }

    public void st(dm dmVar) {
        this.eb = dmVar;
    }

    public void st(com.byazt.ty.mi miVar) {
        this.k = miVar;
    }

    public void st(ix ixVar) {
        this.re = ixVar;
    }

    public void st(String str, String str2, final int i, final int i2, int i3) {
        if (i3 > 0) {
            this.st.sendEmptyMessageDelayed(1, i3);
        }
        m.st(str, str2, new l() { // from class: com.byazt.il.st.1
            @Override // com.byazt.gx.l
            public void st(String str3) {
                try {
                    st stVar = st.this;
                    stVar.st(stVar.l, new JSONObject(str3), i, i2);
                } catch (Throwable unused) {
                    if (st.this.k != null) {
                        st.this.k.st(-1, "render fail");
                    }
                }
            }

            @Override // com.byazt.gx.l
            public void st() {
                if (st.this.k != null) {
                    st.this.k.st(-1, "request fail");
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void st(zw zwVar, JSONObject jSONObject, int i, int i2) {
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("width", i);
            jSONObject2.put("height", i2);
        } catch (Throwable unused) {
        }
        ix.st stVar = new ix.st();
        stVar.st(com.byazt.yj.ix.st(zwVar, jSONObject2, jSONObject, false, null, false));
        stVar.st((i) new g());
        stVar.st(i);
        stVar.ix(0.0f);
        mi miVar = new mi(jf.getContext(), null, stVar.st(), null);
        this.ix = miVar;
        com.byazt.ty.mi miVar2 = this.k;
        if (miVar2 != null) {
            miVar.st(miVar2);
        }
        dm dmVar = this.eb;
        if (dmVar != null) {
            this.ix.st(dmVar);
        }
        com.byazt.md.ix ixVar = this.re;
        if (ixVar != null) {
            this.ix.st(ixVar);
        }
    }

    @Override // com.byazt.hd.ab.st
    public void st(Message message) {
        com.byazt.ty.mi miVar;
        if (message.what == 1 && (miVar = this.k) != null) {
            miVar.st(-2, "render timeout");
        }
    }
}
