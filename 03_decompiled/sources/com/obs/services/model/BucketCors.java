package com.obs.services.model;

import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class BucketCors extends S3BucketCors {
    public BucketCors() {
    }

    @Override // com.obs.services.model.S3BucketCors, com.obs.services.model.HeaderResponse
    public String toString() {
        return "ObsBucketCors [rules=" + getRules() + "]";
    }

    public BucketCors(List<BucketCorsRule> list) {
        super(list);
    }
}
