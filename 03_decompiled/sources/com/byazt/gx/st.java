package com.byazt.gx;

import android.content.Context;
import android.os.Looper;
import android.os.Message;
import android.view.View;
import com.byazt.ax.mi;
import com.byazt.dn.re;
import com.byazt.hd.ab;
import com.byazt.hv.mp;
import com.byazt.hv.q;
import com.byazt.iv.uh;
import com.byazt.pvb.ax;
import com.byazt.pvb.ek;
import com.byazt.pvb.f;
import com.byazt.tmb.zw;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 685, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class st implements f, ab.st, ix {
    public zw eb;
    public Context ix;
    public mp k;
    public mi.st l;
    public com.byazt.sfz.mi mi;
    public com.byazt.lr.l<View> st;
    public AtomicBoolean dm = new AtomicBoolean(false);
    public final ab re = new ab(Looper.getMainLooper(), this);

    public st(Context context, zw zwVar) {
        this.ix = context;
        this.eb = zwVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ix(JSONObject jSONObject, JSONObject jSONObject2, com.byazt.sfz.mi miVar) {
        this.mi = miVar;
        ek ekVar = new ek(this.ix);
        ax axVar = new ax();
        axVar.st(this.ix);
        HashMap hashMap = new HashMap();
        mp mpVar = new mp(this.ix);
        this.k = mpVar;
        mpVar.st(this.l);
        this.k.st(this);
        this.k.ix(st(jSONObject2));
        String ix = uh.ix(this.eb);
        this.k.l(uh.l(ix));
        this.k.st(ix);
        hashMap.put("key_js_object", this.k);
        hashMap.put("key_material", this.eb);
        axVar.ix(jSONObject2);
        axVar.st(hashMap);
        ekVar.st("easy_dl_dialog", axVar);
        com.byazt.lr.l<View> st = ekVar.st(jSONObject);
        this.st = st;
        if (st == null) {
            com.byazt.sfz.mi miVar2 = this.mi;
            if (miVar2 != null) {
                miVar2.st(-1, "UGenWidget is null");
                return;
            }
            return;
        }
        ekVar.st(this);
        ekVar.ix(jSONObject2);
        ab abVar = this.re;
        if (abVar != null) {
            abVar.sendEmptyMessageDelayed(1, 1000L);
        }
    }

    @Override // com.byazt.pvb.f
    public void st(com.byazt.lr.l lVar, String str, re.st stVar) {
    }

    public void st(mi.st stVar) {
        this.l = stVar;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0051, code lost:
    
        if (r3.equals("openAppFunctionDesc") == false) goto L14;
     */
    @Override // com.byazt.pvb.f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void st(com.byazt.pvb.e r3, com.byazt.pvb.f.ix r4, com.byazt.pvb.f.st r5) {
        /*
            r2 = this;
            r4 = 1
            if (r3 == 0) goto L7f
            com.byazt.ax.mi$st r5 = r2.l
            if (r5 != 0) goto L9
            goto L7f
        L9:
            int r5 = r3.ix()
            if (r5 != r4) goto L7f
            org.json.JSONObject r3 = r3.l()
            if (r3 != 0) goto L16
            return
        L16:
            java.lang.String r5 = "type"
            java.lang.String r3 = r3.optString(r5)
            r3.hashCode()
            r5 = 0
            r0 = -1
            int r1 = r3.hashCode()
            switch(r1) {
                case -1822902106: goto L54;
                case -459025504: goto L4b;
                case -267096736: goto L40;
                case 7917298: goto L35;
                case 1237425033: goto L2a;
                default: goto L28;
            }
        L28:
            r4 = r0
            goto L5e
        L2a:
            java.lang.String r4 = "openAppPolicy"
            boolean r3 = r3.equals(r4)
            if (r3 != 0) goto L33
            goto L28
        L33:
            r4 = 4
            goto L5e
        L35:
            java.lang.String r4 = "downloadEvent"
            boolean r3 = r3.equals(r4)
            if (r3 != 0) goto L3e
            goto L28
        L3e:
            r4 = 3
            goto L5e
        L40:
            java.lang.String r4 = "closeDialog"
            boolean r3 = r3.equals(r4)
            if (r3 != 0) goto L49
            goto L28
        L49:
            r4 = 2
            goto L5e
        L4b:
            java.lang.String r1 = "openAppFunctionDesc"
            boolean r3 = r3.equals(r1)
            if (r3 != 0) goto L5e
            goto L28
        L54:
            java.lang.String r4 = "openAppPermission"
            boolean r3 = r3.equals(r4)
            if (r3 != 0) goto L5d
            goto L28
        L5d:
            r4 = 0
        L5e:
            switch(r4) {
                case 0: goto L7a;
                case 1: goto L74;
                case 2: goto L6e;
                case 3: goto L68;
                case 4: goto L62;
                default: goto L61;
            }
        L61:
            goto L7f
        L62:
            com.byazt.ax.mi$st r3 = r2.l
            r3.k(r5)
            return
        L68:
            com.byazt.ax.mi$st r3 = r2.l
            r3.st(r5)
            return
        L6e:
            com.byazt.ax.mi$st r3 = r2.l
            r3.l(r5)
            goto L7f
        L74:
            com.byazt.ax.mi$st r3 = r2.l
            r3.st()
            return
        L7a:
            com.byazt.ax.mi$st r3 = r2.l
            r3.ix(r5)
        L7f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.gx.st.st(com.byazt.pvb.e, com.byazt.pvb.f$ix, com.byazt.pvb.f$st):void");
    }

    public void st(final JSONObject jSONObject, final JSONObject jSONObject2, final com.byazt.sfz.mi miVar) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            ix(jSONObject, jSONObject2, miVar);
        } else {
            q.re().post(new Runnable() { // from class: com.byazt.gx.st.1
                @Override // java.lang.Runnable
                public void run() {
                    st.this.ix(jSONObject, jSONObject2, miVar);
                }
            });
        }
    }

    private JSONObject st(JSONObject jSONObject) {
        JSONObject optJSONObject;
        if (jSONObject == null || (optJSONObject = jSONObject.optJSONObject("easy_dl_dialog")) == null) {
            return null;
        }
        JSONObject jSONObject2 = new JSONObject();
        JSONObject jSONObject3 = new JSONObject();
        try {
            jSONObject2.put("app_name", optJSONObject.opt("app_name"));
            jSONObject2.put("app_version", optJSONObject.opt("app_version"));
            jSONObject2.put("developer_name", optJSONObject.opt("developer_name"));
            jSONObject2.put("package_name", optJSONObject.opt("package_name"));
            jSONObject2.put("score", optJSONObject.opt("score"));
            jSONObject2.put("icon_url", optJSONObject.opt("icon_url"));
            jSONObject2.put("description", optJSONObject.opt("description"));
            jSONObject2.put("creative_tags", optJSONObject.opt("creative_tags"));
            jSONObject2.put("easy_pl_material", optJSONObject.opt("easy_pl_material"));
            jSONObject3.put("ugen_download_dialog", jSONObject2);
            return jSONObject3;
        } catch (JSONException e) {
            throw new RuntimeException(e);
        }
    }

    private void ix() {
        ab abVar = this.re;
        if (abVar == null) {
            return;
        }
        abVar.removeMessages(1);
    }

    @Override // com.byazt.hd.ab.st
    public void st(Message message) {
        if (message == null || message.what != 1 || this.dm.get()) {
            return;
        }
        if (this.mi != null) {
            this.dm.set(true);
            this.mi.st(10, "load time out");
        }
        ix();
    }

    @Override // com.byazt.gx.ix
    public void st() {
        ix();
        if (this.dm.get() || this.mi == null) {
            return;
        }
        this.dm.set(true);
        this.mi.st(this.st);
    }

    @Override // com.byazt.gx.ix
    public void st(int i, String str) {
        ix();
        if (this.dm.get() || this.mi == null) {
            return;
        }
        this.dm.set(true);
        this.mi.st(i, str);
    }
}
