package com.obs.services.model;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class BucketDirectColdAccess extends HeaderResponse {
    private RuleStatusEnum status;

    public BucketDirectColdAccess(RuleStatusEnum ruleStatusEnum) {
        this.status = ruleStatusEnum;
    }

    public RuleStatusEnum getStatus() {
        return this.status;
    }

    public void setStatus(RuleStatusEnum ruleStatusEnum) {
        this.status = ruleStatusEnum;
    }

    @Override // com.obs.services.model.HeaderResponse
    public String toString() {
        return "BucketDirectColdAccess [Status=" + this.status.getCode() + "]";
    }

    public BucketDirectColdAccess() {
    }
}
