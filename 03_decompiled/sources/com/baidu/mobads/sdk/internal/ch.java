package com.baidu.mobads.sdk.internal;

import com.baidu.mobads.sdk.internal.an;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
class ch implements an.b {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ double f3567a;
    final /* synthetic */ cb b;

    public ch(cb cbVar, double d) {
        this.b = cbVar;
        this.f3567a = d;
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x0055, code lost:
    
        if (r8 == java.lang.Math.floor(r5.b())) goto L12;
     */
    @Override // com.baidu.mobads.sdk.internal.an.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void a(java.lang.String r8, java.lang.String r9) {
        /*
            r7 = this;
            com.baidu.mobads.sdk.internal.cb r9 = r7.b
            com.baidu.mobads.sdk.internal.bz r0 = new com.baidu.mobads.sdk.internal.bz
            r0.<init>(r8)
            com.baidu.mobads.sdk.internal.cb.a(r9, r0)
            double r8 = com.baidu.mobads.sdk.internal.co.b()
            com.baidu.mobads.sdk.internal.cb r0 = r7.b
            android.content.SharedPreferences r0 = com.baidu.mobads.sdk.internal.cb.f(r0)
            java.lang.String r1 = "__badApkVersion__9.432"
            r2 = 0
            float r0 = r0.getFloat(r1, r2)
            com.baidu.mobads.sdk.internal.cb r1 = r7.b
            com.baidu.mobads.sdk.internal.bz r1 = com.baidu.mobads.sdk.internal.cb.g(r1)
            double r1 = r1.b()
            float r1 = (float) r1
            int r1 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            r2 = 1
            r3 = 0
            if (r1 != 0) goto L2e
            r1 = r2
            goto L2f
        L2e:
            r1 = r3
        L2f:
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r1)
            com.baidu.mobads.sdk.internal.cb r5 = r7.b
            com.baidu.mobads.sdk.internal.bz r5 = com.baidu.mobads.sdk.internal.cb.g(r5)
            double r5 = r5.b()
            int r5 = (r8 > r5 ? 1 : (r8 == r5 ? 0 : -1))
            if (r5 > 0) goto L58
            double r8 = java.lang.Math.floor(r8)
            com.baidu.mobads.sdk.internal.cb r5 = r7.b
            com.baidu.mobads.sdk.internal.bz r5 = com.baidu.mobads.sdk.internal.cb.g(r5)
            double r5 = r5.b()
            double r5 = java.lang.Math.floor(r5)
            int r8 = (r8 > r5 ? 1 : (r8 == r5 ? 0 : -1))
            if (r8 != 0) goto L58
            goto L59
        L58:
            r2 = r3
        L59:
            java.lang.Boolean r8 = java.lang.Boolean.valueOf(r2)
            com.baidu.mobads.sdk.internal.cb r9 = r7.b
            com.baidu.mobads.sdk.internal.bv r9 = com.baidu.mobads.sdk.internal.cb.e(r9)
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r6 = "try to download apk badVer="
            r5.append(r6)
            r5.append(r0)
            java.lang.String r0 = ", isBad="
            r5.append(r0)
            r5.append(r4)
            java.lang.String r0 = ", compatible="
            r5.append(r0)
            r5.append(r8)
            java.lang.String r8 = r5.toString()
            java.lang.String r0 = "ApkLoader"
            r9.a(r0, r8)
            double r8 = r7.f3567a
            com.baidu.mobads.sdk.internal.cb r0 = r7.b
            com.baidu.mobads.sdk.internal.bz r0 = com.baidu.mobads.sdk.internal.cb.g(r0)
            double r4 = r0.b()
            int r8 = (r8 > r4 ? 1 : (r8 == r4 ? 0 : -1))
            if (r8 >= 0) goto Lbf
            com.baidu.mobads.sdk.internal.cb r8 = r7.b
            com.baidu.mobads.sdk.internal.bz r8 = com.baidu.mobads.sdk.internal.cb.g(r8)
            if (r8 == 0) goto Lbf
            com.baidu.mobads.sdk.internal.cb r8 = r7.b
            com.baidu.mobads.sdk.internal.bz r8 = com.baidu.mobads.sdk.internal.cb.g(r8)
            java.lang.Boolean r8 = r8.a()
            boolean r8 = r8.booleanValue()
            if (r8 == 0) goto Lbf
            if (r2 == 0) goto Lbf
            if (r1 != 0) goto Lbf
            com.baidu.mobads.sdk.internal.cb r8 = r7.b
            com.baidu.mobads.sdk.internal.bz r9 = com.baidu.mobads.sdk.internal.cb.g(r8)
            com.baidu.mobads.sdk.internal.cb.b(r8, r9)
            goto Ld3
        Lbf:
            com.baidu.mobads.sdk.internal.cb r8 = r7.b
            boolean r8 = com.baidu.mobads.sdk.internal.cb.c(r8)
            if (r8 == 0) goto Ld3
            com.baidu.mobads.sdk.internal.cb r8 = r7.b
            com.baidu.mobads.sdk.internal.cb.a(r8, r3)
            com.baidu.mobads.sdk.internal.cb r8 = r7.b
            java.lang.String r9 = "Refused to download remote for version..."
            com.baidu.mobads.sdk.internal.cb.a(r8, r3, r9)
        Ld3:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.baidu.mobads.sdk.internal.ch.a(java.lang.String, java.lang.String):void");
    }

    @Override // com.baidu.mobads.sdk.internal.an.b
    public void a(String str, int i) {
        boolean z;
        z = this.b.A;
        if (z) {
            this.b.A = false;
            this.b.a(false, "remote update Network access failed");
        }
    }
}
