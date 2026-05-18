package com.obs.services.model;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class BucketPolicyResponse extends HeaderResponse {
    private String policy;

    public BucketPolicyResponse(String str) {
        this.policy = str;
    }

    public String getPolicy() {
        return this.policy;
    }

    @Override // com.obs.services.model.HeaderResponse
    public String toString() {
        return "BucketPolicyResponse [policy=" + this.policy + "]";
    }
}
