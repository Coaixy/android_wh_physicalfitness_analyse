package com.byazt.of;

import android.content.Context;
import com.byazt.os.ix;
import com.byazt.os.l;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Future;
import org.json.JSONObject;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

@com.byazt.od.st(st = {0, 1, IjkMediaMeta.FF_PROFILE_H264_HIGH_422_INTRA, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public abstract class st {
    public final Context ix;
    public final ix k;
    public final com.byazt.dbo.st l;
    public final List<Future<com.byazt.av.st>> st = new ArrayList();

    public st(Context context, ix ixVar, com.byazt.dbo.st stVar) {
        this.k = ixVar;
        this.l = stVar;
        this.ix = context;
    }

    public abstract List<String> st();

    public boolean st(JSONObject jSONObject) {
        return false;
    }

    public void st(com.byazt.os.st stVar, Long l) {
        this.st.add(com.byazt.tyi.st.st(new l(stVar, l)));
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0075 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0008 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0065 A[Catch: Exception -> 0x0043, TryCatch #0 {Exception -> 0x0043, blocks: (B:6:0x001a, B:11:0x0029, B:22:0x0075, B:26:0x0056, B:28:0x0065, B:29:0x0039, B:32:0x0045), top: B:5:0x001a }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void st(java.util.Map<java.lang.String, org.json.JSONObject> r6, long r7) {
        /*
            r5 = this;
            java.util.Set r6 = r6.entrySet()
            java.util.Iterator r6 = r6.iterator()
        L8:
            boolean r0 = r6.hasNext()
            if (r0 == 0) goto L96
            java.lang.Object r0 = r6.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            java.lang.Object r1 = r0.getKey()
            java.lang.String r1 = (java.lang.String) r1
            java.util.List r2 = r5.st()     // Catch: java.lang.Exception -> L43
            java.lang.Object r3 = r0.getKey()     // Catch: java.lang.Exception -> L43
            boolean r2 = r2.contains(r3)     // Catch: java.lang.Exception -> L43
            if (r2 != 0) goto L29
            goto L8
        L29:
            int r2 = r1.hashCode()     // Catch: java.lang.Exception -> L43
            r3 = 3073450(0x2ee5aa, float:4.306821E-39)
            r4 = 1
            if (r2 == r3) goto L45
            r3 = 3073698(0x2ee6a2, float:4.307168E-39)
            if (r2 == r3) goto L39
            goto L4f
        L39:
            java.lang.String r2 = "d_i0"
            boolean r1 = r1.equals(r2)     // Catch: java.lang.Exception -> L43
            if (r1 == 0) goto L4f
            r1 = r4
            goto L50
        L43:
            r0 = move-exception
            goto L7d
        L45:
            java.lang.String r2 = "d_a0"
            boolean r1 = r1.equals(r2)     // Catch: java.lang.Exception -> L43
            if (r1 == 0) goto L4f
            r1 = 0
            goto L50
        L4f:
            r1 = -1
        L50:
            if (r1 == 0) goto L65
            if (r1 == r4) goto L56
            r0 = 0
            goto L73
        L56:
            com.byazt.lh.ix r1 = new com.byazt.lh.ix     // Catch: java.lang.Exception -> L43
            android.content.Context r2 = r5.ix     // Catch: java.lang.Exception -> L43
            java.lang.Object r0 = r0.getValue()     // Catch: java.lang.Exception -> L43
            org.json.JSONObject r0 = (org.json.JSONObject) r0     // Catch: java.lang.Exception -> L43
            r1.<init>(r2, r0)     // Catch: java.lang.Exception -> L43
        L63:
            r0 = r1
            goto L73
        L65:
            com.byazt.lh.st r1 = new com.byazt.lh.st     // Catch: java.lang.Exception -> L43
            android.content.Context r2 = r5.ix     // Catch: java.lang.Exception -> L43
            java.lang.Object r0 = r0.getValue()     // Catch: java.lang.Exception -> L43
            org.json.JSONObject r0 = (org.json.JSONObject) r0     // Catch: java.lang.Exception -> L43
            r1.<init>(r2, r0)     // Catch: java.lang.Exception -> L43
            goto L63
        L73:
            if (r0 == 0) goto L8
            java.lang.Long r1 = java.lang.Long.valueOf(r7)     // Catch: java.lang.Exception -> L43
            r5.st(r0, r1)     // Catch: java.lang.Exception -> L43
            goto L8
        L7d:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "error "
            r1.<init>(r2)
            java.lang.String r0 = r0.getMessage()
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            java.lang.String r1 = "__kite"
            com.byazt.ae.st.k(r1, r0)
            goto L8
        L96:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.of.st.st(java.util.Map, long):void");
    }
}
