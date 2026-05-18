package com.hihonor.hianalytics.hnha;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class d3 extends o1 {
    private final String b;

    public d3(String str) {
        this.b = str;
    }

    @Override // com.hihonor.hianalytics.hnha.o1
    public boolean a() {
        boolean z;
        boolean a2 = super.a();
        if (a2) {
            boolean i = u.i();
            boolean z2 = false;
            if (i) {
                z = false;
            } else {
                com.hihonor.hianalytics.util.a b = com.hihonor.hianalytics.util.g.b();
                boolean a3 = b.a("isEnableReportData", true);
                u.b(a3);
                if (b.a("isEnableOwnDataReport")) {
                    z2 = b.b("isEnableOwnDataReport");
                    u.a(z2);
                }
                u.c(true);
                z = z2;
                z2 = a3;
            }
            int j = k.a().j();
            boolean k = k.a().k();
            j2.a("NewInitInfoV2support", "checkInitGlobalParam updateMarkNum=" + j + ",isGlobalMigrateEnd=" + i + ",isAutoEventReport=" + p2.d().i() + ",isEnableReport=" + z2 + ",isOwnReport=" + z + ",isStatSuccess=" + k);
        }
        p2.d().f();
        return a2;
    }

    @Override // com.hihonor.hianalytics.hnha.o1
    public void f() {
        com.hihonor.hianalytics.module.a.b(this.b);
        p2.e().d();
    }
}
