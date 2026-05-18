package com.byazt.lja;

import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 1131, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public abstract class st {
    public boolean ix(int i) {
        return i == 0 || i == 1;
    }

    public boolean l(int i) {
        return i == 2 || i == 3;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public int st(int r4) {
        /*
            r3 = this;
            com.byazt.kl.v r0 = com.byazt.hv.jf.ix()
            org.json.JSONObject r0 = r0.co()
            if (r0 == 0) goto L25
            boolean r1 = r3.ix(r4)
            r2 = 0
            if (r1 == 0) goto L18
            java.lang.String r4 = "explicit_interval"
            int r4 = r0.optInt(r4, r2)
            goto L26
        L18:
            boolean r4 = r3.l(r4)
            if (r4 == 0) goto L25
            java.lang.String r4 = "ambiguous_interval"
            int r4 = r0.optInt(r4, r2)
            goto L26
        L25:
            r4 = -1
        L26:
            r0 = 86400000(0x5265c00, float:7.82218E-36)
            if (r4 <= r0) goto L2c
            r4 = r0
        L2c:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.lja.st.st(int):int");
    }

    public void st(int i, long j, long j2) {
        com.byazt.bq.st st = com.byazt.bq.st.st();
        st.st(i);
        st.st(j, j2);
    }

    public int st(JSONObject jSONObject) {
        if (jSONObject != null) {
            return jSONObject.optInt("delay", 200);
        }
        return 200;
    }
}
