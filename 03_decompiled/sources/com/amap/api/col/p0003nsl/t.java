package com.amap.api.col.p0003nsl;

import android.content.Context;
import com.zjwh.android_wh_physicalfitness.statistics.TrackingModelId;
import java.util.Hashtable;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class t extends lx<String, a> {
    private boolean f;
    private int[] g;

    public static class a {
        public String b;
        public String c;

        /* renamed from: a, reason: collision with root package name */
        public int f3142a = -1;
        public boolean d = false;
    }

    public t(Context context, String str) {
        super(context, str);
        this.g = new int[]{10000, 0, TrackingModelId.ME, 10019, 10020, 10021, TrackingModelId.HOME, 10023};
        ((lx) this).d = "/feedback";
        this.isPostFlag = false;
        this.f = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x003b, code lost:
    
        r2.d = true;
     */
    @Override // com.amap.api.col.p0003nsl.lx
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.amap.api.col.3nsl.t.a a(java.lang.String r6) throws com.amap.api.col.p0003nsl.lw {
        /*
            r5 = this;
            java.lang.String r0 = "errcode"
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L1e
            r1.<init>(r6)     // Catch: java.lang.Throwable -> L1e
            boolean r6 = r1.has(r0)     // Catch: java.lang.Throwable -> L1e
            if (r6 == 0) goto L20
            int r6 = r1.optInt(r0)     // Catch: java.lang.Throwable -> L1e
            java.lang.String r0 = "errmsg"
            java.lang.String r0 = r1.optString(r0)     // Catch: java.lang.Throwable -> L1e
            java.lang.String r2 = "errdetail"
            java.lang.String r1 = r1.optString(r2)     // Catch: java.lang.Throwable -> L1e
            goto L24
        L1e:
            r6 = move-exception
            goto L43
        L20:
            java.lang.String r0 = ""
            r6 = -1
            r1 = r0
        L24:
            com.amap.api.col.3nsl.t$a r2 = new com.amap.api.col.3nsl.t$a     // Catch: java.lang.Throwable -> L1e
            r2.<init>()     // Catch: java.lang.Throwable -> L1e
            r2.f3142a = r6     // Catch: java.lang.Throwable -> L1e
            r2.b = r0     // Catch: java.lang.Throwable -> L1e
            r2.c = r1     // Catch: java.lang.Throwable -> L1e
            r0 = 0
            r2.d = r0     // Catch: java.lang.Throwable -> L1e
            int[] r1 = r5.g     // Catch: java.lang.Throwable -> L1e
            int r3 = r1.length     // Catch: java.lang.Throwable -> L1e
        L35:
            if (r0 >= r3) goto L42
            r4 = r1[r0]     // Catch: java.lang.Throwable -> L1e
            if (r4 != r6) goto L3f
            r6 = 1
            r2.d = r6     // Catch: java.lang.Throwable -> L1e
            goto L42
        L3f:
            int r0 = r0 + 1
            goto L35
        L42:
            return r2
        L43:
            r6.printStackTrace()
            r6 = 0
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.amap.api.col.p0003nsl.t.a(java.lang.String):com.amap.api.col.3nsl.t$a");
    }

    @Override // com.amap.api.col.p0003nsl.lx
    public final String c() {
        return null;
    }

    @Override // com.amap.api.col.p0003nsl.pa
    public final String getIPV6URL() {
        return dy.a(getURL());
    }

    @Override // com.amap.api.col.p0003nsl.dc, com.amap.api.col.p0003nsl.pa
    public final Map<String, String> getParams() {
        Hashtable hashtable = new Hashtable(16);
        hashtable.put("key", mf.f(((lx) this).c));
        if (this.f) {
            hashtable.put("pname", "3dmap");
        }
        String a2 = mi.a();
        String a3 = mi.a(((lx) this).c, a2, ms.b(hashtable));
        hashtable.put("ts", a2);
        hashtable.put("scode", a3);
        return hashtable;
    }

    @Override // com.amap.api.col.p0003nsl.pa
    public final String getURL() {
        return "http://restsdk.amap.com/v4" + ((lx) this).d;
    }

    @Override // com.amap.api.col.p0003nsl.pa
    public final boolean isSupportIPV6() {
        return true;
    }
}
