package com.huawei.hms.health;

import com.huawei.hms.health.aaba;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
class aabb implements Runnable {
    final /* synthetic */ Boolean aab;
    final /* synthetic */ aaba.aabc aaba;

    public aabb(aaba.aabc aabcVar, Boolean bool) {
        this.aaba = aabcVar;
        this.aab = bool;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            this.aaba.aab.dismiss();
            aabz.aabb("HealthKitAuthHubFragment", "checkOrAuthorizeHealth get result success");
            if (Boolean.TRUE.equals(this.aab)) {
                aabz.aabb("HealthKitAuthHubFragment", "Health authorize result is success");
                aaba.this.aab();
            } else {
                aabz.aabb("HealthKitAuthHubFragment", "Health authorize result is fail and openAuth is " + this.aaba.aaba);
                aaba.aabc aabcVar = this.aaba;
                aaba.this.aaba(aabcVar.aaba);
            }
        } catch (Throwable unused) {
            aabz.aab("HealthKitAuthHubFragment", "checkAuthorizeHealth success run has exception");
        }
    }
}
