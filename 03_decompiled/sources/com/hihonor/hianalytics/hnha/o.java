package com.hihonor.hianalytics.hnha;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
class o extends p {
    @Override // com.hihonor.hianalytics.hnha.p
    public void c(String str) {
        u.a("sp_name_direct_boot_safe", true, "NewPrivacyDataDirect", str);
        u.a("sp_name_direct_boot_safe", true, "NewPrivacyTimeDirect", String.valueOf(System.currentTimeMillis()));
    }

    @Override // com.hihonor.hianalytics.hnha.p
    public String e() {
        return u.a("sp_name_direct_boot_safe", true, "NewPrivacyDataDirect", "");
    }
}
