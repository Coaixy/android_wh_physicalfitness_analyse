package com.obs.services.model;

import com.obs.services.internal.utils.ServiceUtils;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class PostSignatureRequest {
    private String bucketName;
    private List<String> conditions;
    private long expires;
    private Date expiryDate;
    private Map<String, Object> formParams;
    private String objectKey;
    private Date requestDate;

    public PostSignatureRequest() {
        this.expires = 300L;
    }

    public String getBucketName() {
        return this.bucketName;
    }

    public List<String> getConditions() {
        if (this.conditions == null) {
            this.conditions = new ArrayList();
        }
        return this.conditions;
    }

    public long getExpires() {
        return this.expires;
    }

    public Date getExpiryDate() {
        return ServiceUtils.cloneDateIgnoreNull(this.expiryDate);
    }

    public Map<String, Object> getFormParams() {
        if (this.formParams == null) {
            this.formParams = new HashMap();
        }
        return this.formParams;
    }

    public String getObjectKey() {
        return this.objectKey;
    }

    public Date getRequestDate() {
        return ServiceUtils.cloneDateIgnoreNull(this.requestDate);
    }

    public void setBucketName(String str) {
        this.bucketName = str;
    }

    public void setConditions(List<String> list) {
        this.conditions = list;
    }

    public void setExpires(long j) {
        this.expires = j;
    }

    public void setExpiryDate(Date date) {
        this.expiryDate = ServiceUtils.cloneDateIgnoreNull(date);
    }

    public void setFormParams(Map<String, Object> map) {
        this.formParams = map;
    }

    public void setObjectKey(String str) {
        this.objectKey = str;
    }

    public void setRequestDate(Date date) {
        this.requestDate = ServiceUtils.cloneDateIgnoreNull(date);
    }

    public String toString() {
        return "PostSignatureRequest [requestDate=" + this.requestDate + ", expiryDate=" + this.expiryDate + ", bucketName=" + this.bucketName + ", objectKey=" + this.objectKey + ", expires=" + this.expires + ", formParams=" + this.formParams + ", conditions=" + this.conditions + "]";
    }

    public PostSignatureRequest(long j, String str, String str2) {
        this.expires = j;
        this.bucketName = str;
        this.objectKey = str2;
    }

    public PostSignatureRequest(Date date, String str, String str2) {
        this.expires = 300L;
        this.expiryDate = ServiceUtils.cloneDateIgnoreNull(date);
        this.bucketName = str;
        this.objectKey = str2;
    }

    public PostSignatureRequest(long j, Date date, String str, String str2) {
        this.expires = j;
        this.requestDate = ServiceUtils.cloneDateIgnoreNull(date);
        this.bucketName = str;
        this.objectKey = str2;
    }

    public PostSignatureRequest(Date date, Date date2, String str, String str2) {
        this.expires = 300L;
        this.expiryDate = ServiceUtils.cloneDateIgnoreNull(date);
        this.requestDate = ServiceUtils.cloneDateIgnoreNull(date2);
        this.bucketName = str;
        this.objectKey = str2;
    }
}
