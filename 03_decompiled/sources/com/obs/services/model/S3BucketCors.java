package com.obs.services.model;

import java.util.ArrayList;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class S3BucketCors extends HeaderResponse {
    private List<BucketCorsRule> rules;

    public S3BucketCors() {
    }

    public List<BucketCorsRule> getRules() {
        if (this.rules == null) {
            this.rules = new ArrayList();
        }
        return this.rules;
    }

    public void setRules(List<BucketCorsRule> list) {
        this.rules = list;
    }

    @Override // com.obs.services.model.HeaderResponse
    public String toString() {
        return "ObsBucketCors [rules=" + this.rules + "]";
    }

    public S3BucketCors(List<BucketCorsRule> list) {
        this.rules = list;
    }
}
