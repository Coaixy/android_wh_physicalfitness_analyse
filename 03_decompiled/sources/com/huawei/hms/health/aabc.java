package com.huawei.hms.health;

import com.huawei.hmf.tasks.OnFailureListener;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
class aabc implements OnFailureListener {
    final /* synthetic */ aaba aab;

    public aabc(aaba aabaVar) {
        this.aab = aabaVar;
    }

    @Override // com.huawei.hmf.tasks.OnFailureListener
    public void onFailure(Exception exc) {
        aabz.aabc("HealthKitAuthHubFragment", "can not get auth url");
        this.aab.aaba("");
    }
}
