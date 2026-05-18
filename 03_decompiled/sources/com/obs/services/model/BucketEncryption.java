package com.obs.services.model;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class BucketEncryption extends HeaderResponse {
    private String kmsKeyId;
    private SSEAlgorithmEnum sseAlgorithm;

    public BucketEncryption() {
    }

    public String getKmsKeyId() {
        return this.kmsKeyId;
    }

    public SSEAlgorithmEnum getSseAlgorithm() {
        return this.sseAlgorithm;
    }

    public void setKmsKeyId(String str) {
        this.kmsKeyId = str;
    }

    public void setSseAlgorithm(SSEAlgorithmEnum sSEAlgorithmEnum) {
        this.sseAlgorithm = sSEAlgorithmEnum;
    }

    @Override // com.obs.services.model.HeaderResponse
    public String toString() {
        return "BucketEncryption [sseAlgorithm=" + this.sseAlgorithm + ", kmsKeyId=" + this.kmsKeyId + "]";
    }

    public BucketEncryption(SSEAlgorithmEnum sSEAlgorithmEnum) {
        this.sseAlgorithm = sSEAlgorithmEnum;
    }
}
