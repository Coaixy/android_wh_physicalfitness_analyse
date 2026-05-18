package com.oef.services.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.obs.services.model.HeaderResponse;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class CreateAsynchFetchJobsResult extends HeaderResponse {

    @JsonProperty("id")
    private String id;

    @JsonProperty("Wait")
    private int wait;

    public CreateAsynchFetchJobsResult() {
    }

    public String getId() {
        return this.id;
    }

    public int getWait() {
        return this.wait;
    }

    public void setId(String str) {
        this.id = str;
    }

    public void setWait(int i) {
        this.wait = i;
    }

    @Override // com.obs.services.model.HeaderResponse
    public String toString() {
        return "CreateAsynchFetchJobsResult [id=" + this.id + ", Wait=" + this.wait + "]";
    }

    public CreateAsynchFetchJobsResult(String str, int i) {
        setId(str);
        setWait(i);
    }
}
