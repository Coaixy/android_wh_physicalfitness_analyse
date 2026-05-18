package com.oef.services.model;

import com.obs.services.model.HeaderResponse;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class GetDisPolicyResult extends HeaderResponse {
    private DisPolicy policy;

    public GetDisPolicyResult() {
    }

    public DisPolicy getPolicy() {
        return this.policy;
    }

    public void setPolicy(DisPolicy disPolicy) {
        this.policy = disPolicy;
    }

    public GetDisPolicyResult(DisPolicy disPolicy) {
        setPolicy(disPolicy);
    }
}
