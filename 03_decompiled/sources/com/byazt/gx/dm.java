package com.byazt.gx;

import android.content.Context;
import android.os.Looper;
import android.view.View;
import com.byazt.ax.l;
import com.byazt.dn.re;
import com.byazt.hv.q;
import com.byazt.pvb.ax;
import com.byazt.pvb.ek;
import com.byazt.pvb.f;
import com.tencent.smtt.sdk.TbsListener;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 685, TbsListener.ErrorCode.INCR_UPDATE_EXCEPTION})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class dm implements f {
    public com.byazt.lr.l<View> ix;
    public l.st l;
    public Context st;

    public dm(Context context) {
        this.st = context;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ix(JSONObject jSONObject, JSONObject jSONObject2, com.byazt.sfz.mi miVar) {
        ek ekVar = new ek(this.st);
        ax axVar = new ax();
        axVar.st(this.st);
        ekVar.st("ugen_download_dialog", axVar);
        com.byazt.lr.l<View> st = ekVar.st(jSONObject);
        this.ix = st;
        if (st != null) {
            ekVar.st(this);
            ekVar.ix(jSONObject2);
        }
        if (miVar == null) {
            return;
        }
        com.byazt.lr.l<View> lVar = this.ix;
        if (lVar == null) {
            miVar.st(-1, "UGenWidget is null");
        } else {
            miVar.st(lVar);
        }
    }

    @Override // com.byazt.pvb.f
    public void st(com.byazt.lr.l lVar, String str, re.st stVar) {
    }

    public void st(l.st stVar) {
        this.l = stVar;
    }

    public void st(final JSONObject jSONObject, final JSONObject jSONObject2, final com.byazt.sfz.mi miVar) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            ix(jSONObject, jSONObject2, miVar);
        } else {
            q.re().post(new Runnable() { // from class: com.byazt.gx.dm.1
                @Override // java.lang.Runnable
                public void run() {
                    dm.this.ix(jSONObject, jSONObject2, miVar);
                }
            });
        }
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
            com.byazt.ax.l$st r5 = r2.l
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
            com.byazt.ax.l$st r3 = r2.l
            r3.k(r5)
            return
        L68:
            com.byazt.ax.l$st r3 = r2.l
            r3.st(r5)
            return
        L6e:
            com.byazt.ax.l$st r3 = r2.l
            r3.l(r5)
            goto L7f
        L74:
            com.byazt.ax.l$st r3 = r2.l
            r3.eb(r5)
            return
        L7a:
            com.byazt.ax.l$st r3 = r2.l
            r3.ix(r5)
        L7f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.gx.dm.st(com.byazt.pvb.e, com.byazt.pvb.f$ix, com.byazt.pvb.f$st):void");
    }
}
