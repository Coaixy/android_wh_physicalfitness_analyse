package com.obs.services.model;

import com.obs.services.internal.utils.ServiceUtils;
import java.util.Date;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class CopyObjectResult extends HeaderResponse {
    private String copySourceVersionId;
    private String etag;
    private Date lastModified;
    private StorageClassEnum storageClass;
    private String versionId;

    public CopyObjectResult(String str, Date date, String str2, String str3, StorageClassEnum storageClassEnum) {
        this.etag = str;
        this.lastModified = ServiceUtils.cloneDateIgnoreNull(date);
        this.versionId = str2;
        this.copySourceVersionId = str3;
        this.storageClass = storageClassEnum;
    }

    public String getCopySourceVersionId() {
        return this.copySourceVersionId;
    }

    public String getEtag() {
        return this.etag;
    }

    public Date getLastModified() {
        return ServiceUtils.cloneDateIgnoreNull(this.lastModified);
    }

    public StorageClassEnum getObjectStorageClass() {
        return this.storageClass;
    }

    public String getVersionId() {
        return this.versionId;
    }

    @Override // com.obs.services.model.HeaderResponse
    public String toString() {
        return "CopyObjectResult [etag=" + this.etag + ", lastModified=" + this.lastModified + ", versionId=" + this.versionId + ", copySourceVersionId=" + this.copySourceVersionId + ", storageClass=" + this.storageClass + "]";
    }
}
