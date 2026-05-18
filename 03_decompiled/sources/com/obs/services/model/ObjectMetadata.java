package com.obs.services.model;

import com.obs.services.internal.utils.ServiceUtils;
import java.util.Date;
import java.util.Map;
import java.util.TreeMap;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class ObjectMetadata extends HeaderResponse {
    private boolean appendable;
    private String cacheControl;
    private String contentDisposition;
    private String contentEncoding;
    private String contentLanguage;
    private Long contentLength;
    private String contentMd5;
    private String contentType;
    private String etag;
    private String expires;
    private Date lastModified;
    private long nextPosition = -1;
    private StorageClassEnum storageClass;
    private Map<String, Object> userMetadata;
    private String webSiteRedirectLocation;

    private boolean isEqualsIgnoreCase(String str, String str2) {
        if (str == null && str2 == null) {
            return true;
        }
        if (str == null || str2 == null) {
            return false;
        }
        return str.equalsIgnoreCase(str2);
    }

    public void addUserMetadata(String str, String str2) {
        getAllMetadata().put(str, str2);
    }

    public Map<String, Object> getAllMetadata() {
        if (this.userMetadata == null) {
            this.userMetadata = new TreeMap(String.CASE_INSENSITIVE_ORDER);
        }
        return this.userMetadata;
    }

    public String getCacheControl() {
        return this.cacheControl;
    }

    public String getContentDisposition() {
        return this.contentDisposition;
    }

    public String getContentEncoding() {
        return this.contentEncoding;
    }

    public String getContentLanguage() {
        return this.contentLanguage;
    }

    public Long getContentLength() {
        return this.contentLength;
    }

    public String getContentMd5() {
        return this.contentMd5;
    }

    public String getContentType() {
        return this.contentType;
    }

    public String getEtag() {
        return this.etag;
    }

    public String getExpires() {
        return this.expires;
    }

    public Date getLastModified() {
        return ServiceUtils.cloneDateIgnoreNull(this.lastModified);
    }

    @Deprecated
    public Map<String, Object> getMetadata() {
        return getResponseHeaders();
    }

    public long getNextPosition() {
        return this.nextPosition;
    }

    public StorageClassEnum getObjectStorageClass() {
        return this.storageClass;
    }

    @Deprecated
    public String getStorageClass() {
        StorageClassEnum storageClassEnum = this.storageClass;
        if (storageClassEnum != null) {
            return storageClassEnum.getCode();
        }
        return null;
    }

    public Object getUserMetadata(String str) {
        return getAllMetadata().get(str);
    }

    public Object getValue(String str) {
        for (Map.Entry<String, Object> entry : getAllMetadata().entrySet()) {
            if (isEqualsIgnoreCase(entry.getKey(), str)) {
                return entry.getValue();
            }
        }
        return null;
    }

    public String getWebSiteRedirectLocation() {
        return this.webSiteRedirectLocation;
    }

    public boolean isAppendable() {
        return this.appendable;
    }

    public void setAppendable(boolean z) {
        this.appendable = z;
    }

    public void setCacheControl(String str) {
        this.cacheControl = str;
    }

    public void setContentDisposition(String str) {
        this.contentDisposition = str;
    }

    public void setContentEncoding(String str) {
        this.contentEncoding = str;
    }

    public void setContentLanguage(String str) {
        this.contentLanguage = str;
    }

    public void setContentLength(Long l) {
        this.contentLength = l;
    }

    public void setContentMd5(String str) {
        this.contentMd5 = str;
    }

    public void setContentType(String str) {
        this.contentType = str;
    }

    public void setEtag(String str) {
        this.etag = str;
    }

    public void setExpires(String str) {
        this.expires = str;
    }

    public void setLastModified(Date date) {
        this.lastModified = ServiceUtils.cloneDateIgnoreNull(date);
    }

    public void setMetadata(Map<String, Object> map) {
        this.responseHeaders = map;
    }

    public void setNextPosition(long j) {
        this.nextPosition = j;
    }

    public void setObjectStorageClass(StorageClassEnum storageClassEnum) {
        this.storageClass = storageClassEnum;
    }

    @Deprecated
    public void setStorageClass(String str) {
        this.storageClass = StorageClassEnum.getValueFromCode(str);
    }

    public void setUserMetadata(Map<String, Object> map) {
        this.userMetadata = map;
    }

    public void setWebSiteRedirectLocation(String str) {
        this.webSiteRedirectLocation = str;
    }

    @Override // com.obs.services.model.HeaderResponse
    public String toString() {
        return "ObjectMetadata [metadata=" + getAllMetadata() + ", lastModified=" + this.lastModified + ", contentDisposition=" + this.contentDisposition + ", cacheControl=" + this.cacheControl + ", expires=" + this.expires + ", contentLength=" + this.contentLength + ", contentType=" + this.contentType + ", contentEncoding=" + this.contentEncoding + ", etag=" + this.etag + ", contentMd5=" + this.contentMd5 + ", storageClass=" + this.storageClass + ", webSiteRedirectLocation=" + this.webSiteRedirectLocation + ", nextPosition=" + this.nextPosition + ", appendable=" + this.appendable + "]";
    }
}
