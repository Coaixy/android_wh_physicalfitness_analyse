package com.obs.services.model;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class RequestPaymentConfiguration extends HeaderResponse {
    private RequestPaymentEnum payer;

    public RequestPaymentConfiguration(RequestPaymentEnum requestPaymentEnum) {
        this.payer = requestPaymentEnum;
    }

    public RequestPaymentEnum getPayer() {
        return this.payer;
    }

    public void setPayer(RequestPaymentEnum requestPaymentEnum) {
        this.payer = requestPaymentEnum;
    }

    @Override // com.obs.services.model.HeaderResponse
    public String toString() {
        return "RequestPaymentConfiguration [payer=" + this.payer.getCode() + "]";
    }

    public RequestPaymentConfiguration() {
    }
}
