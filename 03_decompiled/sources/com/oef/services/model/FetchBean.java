package com.oef.services.model;

import com.fasterxml.jackson.annotation.JsonProperty;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class FetchBean {

    @JsonProperty("agency")
    private String agency;

    @JsonProperty("status")
    private String status;

    public FetchBean() {
    }

    public String getAgency() {
        return this.agency;
    }

    public String getStatus() {
        return this.status;
    }

    public void setAgency(String str) {
        this.agency = str;
    }

    public void setStatus(String str) {
        this.status = str;
    }

    public String toString() {
        return "FetchBean [status=" + this.status + ", agency=" + this.agency + "]";
    }

    public FetchBean(String str, String str2) {
        this.status = str;
        this.agency = str2;
    }
}
