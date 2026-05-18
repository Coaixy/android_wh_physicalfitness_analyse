package com.byazt.cr;

import android.content.Context;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 174, 171})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class i extends com.byazt.se.eb<JSONObject, JSONObject> {
    public com.byazt.hv.mp ix;
    public com.byazt.tmb.zw k;
    public Context l;
    public String st;

    public i(String str, com.byazt.hv.mp mpVar, Context context, com.byazt.tmb.zw zwVar) {
        this.st = str;
        this.ix = mpVar;
        this.l = context;
        this.k = zwVar;
    }

    public static void st(com.byazt.se.iy iyVar, com.byazt.hv.mp mpVar, Context context, com.byazt.tmb.zw zwVar) {
        iyVar.st("supportHaptic", (com.byazt.se.eb<?, ?>) new i("supportHaptic", mpVar, context, zwVar));
        iyVar.st("playHaptic", (com.byazt.se.eb<?, ?>) new i("playHaptic", mpVar, context, zwVar));
        iyVar.st("stopHaptic", (com.byazt.se.eb<?, ?>) new i("stopHaptic", mpVar, context, zwVar));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0053, code lost:
    
        return r1;
     */
    @Override // com.byazt.se.eb
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public org.json.JSONObject st(org.json.JSONObject r6, com.byazt.se.re r7) throws java.lang.Exception {
        /*
            r5 = this;
            java.lang.String r7 = "supportHaptic"
            r0 = 0
            org.json.JSONObject r1 = new org.json.JSONObject
            r1.<init>()
            java.lang.String r2 = r5.st
            r2.hashCode()
            r3 = -1
            int r4 = r2.hashCode()
            switch(r4) {
                case -1681588935: goto L2a;
                case -1310087354: goto L21;
                case 1250743019: goto L16;
                default: goto L15;
            }
        L15:
            goto L34
        L16:
            java.lang.String r4 = "playHaptic"
            boolean r2 = r2.equals(r4)
            if (r2 != 0) goto L1f
            goto L34
        L1f:
            r3 = 2
            goto L34
        L21:
            boolean r2 = r2.equals(r7)
            if (r2 != 0) goto L28
            goto L34
        L28:
            r3 = 1
            goto L34
        L2a:
            java.lang.String r4 = "stopHaptic"
            boolean r2 = r2.equals(r4)
            if (r2 != 0) goto L33
            goto L34
        L33:
            r3 = r0
        L34:
            switch(r3) {
                case 0: goto L4c;
                case 1: goto L40;
                case 2: goto L38;
                default: goto L37;
            }
        L37:
            goto L53
        L38:
            android.content.Context r7 = r5.l
            com.byazt.tmb.zw r0 = r5.k
            com.byazt.ij.l.st(r6, r7, r0)
            goto L53
        L40:
            android.content.Context r6 = r5.l
            if (r6 == 0) goto L48
            boolean r0 = com.byazt.ij.l.st(r6)
        L48:
            r1.put(r7, r0)
            goto L53
        L4c:
            android.content.Context r6 = r5.l
            if (r6 == 0) goto L53
            com.byazt.ij.l.ix(r6)
        L53:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.cr.i.st(org.json.JSONObject, com.byazt.se.re):org.json.JSONObject");
    }
}
