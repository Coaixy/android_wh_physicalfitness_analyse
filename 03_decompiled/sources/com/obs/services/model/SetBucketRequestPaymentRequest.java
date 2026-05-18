package com.obs.services.model;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class SetBucketRequestPaymentRequest extends BaseBucketRequest {
    private RequestPaymentEnum payer;

    public SetBucketRequestPaymentRequest() {
        this.httpMethod = HttpMethodEnum.PUT;
    }

    public RequestPaymentEnum getPayer() {
        return this.payer;
    }

    public void setPayer(RequestPaymentEnum requestPaymentEnum) {
        this.payer = requestPaymentEnum;
    }

    @Override // com.obs.services.model.BaseBucketRequest, com.obs.services.model.GenericRequest
    public String toString() {
        return "SetBucketRequestPaymentRequest [payer=" + this.payer + ", getBucketName()=" + getBucketName() + ", isRequesterPays()=" + isRequesterPays() + "]";
    }

    public SetBucketRequestPaymentRequest(String str) {
        this.httpMethod = HttpMethodEnum.PUT;
        this.bucketName = str;
    }

    public SetBucketRequestPaymentRequest(String str, RequestPaymentEnum requestPaymentEnum) {
        this.httpMethod = HttpMethodEnum.PUT;
        this.bucketName = str;
        this.payer = requestPaymentEnum;
    }
}
