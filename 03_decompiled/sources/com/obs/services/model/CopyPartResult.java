package com.obs.services.model;

import com.obs.services.internal.utils.ServiceUtils;
import java.util.Date;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class CopyPartResult extends HeaderResponse {
    private String etag;
    private Date lastModified;
    private int partNumber;

    public CopyPartResult(int i, String str, Date date) {
        this.partNumber = i;
        this.etag = str;
        this.lastModified = ServiceUtils.cloneDateIgnoreNull(date);
    }

    public String getEtag() {
        return this.etag;
    }

    public Date getLastModified() {
        return ServiceUtils.cloneDateIgnoreNull(this.lastModified);
    }

    public int getPartNumber() {
        return this.partNumber;
    }

    @Override // com.obs.services.model.HeaderResponse
    public String toString() {
        return "CopyPartResult [partNumber=" + this.partNumber + ", etag=" + this.etag + ", lastModified=" + this.lastModified + "]";
    }
}
