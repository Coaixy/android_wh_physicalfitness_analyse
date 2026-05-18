package com.obs.services.model;

import com.obs.services.internal.utils.ServiceUtils;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class ObsBucket extends S3Bucket {
    public ObsBucket() {
    }

    @Override // com.obs.services.model.S3Bucket
    public AccessControlList getAcl() {
        return this.acl;
    }

    @Override // com.obs.services.model.S3Bucket
    public String getBucketName() {
        return this.bucketName;
    }

    @Override // com.obs.services.model.S3Bucket
    public StorageClassEnum getBucketStorageClass() {
        return this.storageClass;
    }

    public BucketTypeEnum getBucketType() {
        return this.bucketTypeEnum;
    }

    @Override // com.obs.services.model.S3Bucket
    public Date getCreationDate() {
        return ServiceUtils.cloneDateIgnoreNull(this.creationDate);
    }

    @Override // com.obs.services.model.S3Bucket
    public String getLocation() {
        return this.location;
    }

    @Override // com.obs.services.model.S3Bucket
    @Deprecated
    public Map<String, Object> getMetadata() {
        if (this.metadata == null) {
            this.metadata = new HashMap();
        }
        return this.metadata;
    }

    @Override // com.obs.services.model.S3Bucket
    public Owner getOwner() {
        return this.owner;
    }

    @Override // com.obs.services.model.S3Bucket
    @Deprecated
    public String getStorageClass() {
        StorageClassEnum storageClassEnum = this.storageClass;
        if (storageClassEnum != null) {
            return storageClassEnum.getCode();
        }
        return null;
    }

    @Override // com.obs.services.model.S3Bucket
    public void setAcl(AccessControlList accessControlList) {
        this.acl = accessControlList;
    }

    @Override // com.obs.services.model.S3Bucket
    public void setBucketName(String str) {
        this.bucketName = str;
    }

    @Override // com.obs.services.model.S3Bucket
    public void setBucketStorageClass(StorageClassEnum storageClassEnum) {
        this.storageClass = storageClassEnum;
    }

    public void setBucketType(BucketTypeEnum bucketTypeEnum) {
        this.bucketTypeEnum = bucketTypeEnum;
    }

    @Override // com.obs.services.model.S3Bucket
    public void setCreationDate(Date date) {
        this.creationDate = ServiceUtils.cloneDateIgnoreNull(date);
    }

    @Override // com.obs.services.model.S3Bucket
    public void setLocation(String str) {
        this.location = str;
    }

    @Override // com.obs.services.model.S3Bucket
    @Deprecated
    public void setMetadata(Map<String, Object> map) {
        this.metadata = map;
    }

    @Override // com.obs.services.model.S3Bucket
    public void setOwner(Owner owner) {
        this.owner = owner;
    }

    @Override // com.obs.services.model.S3Bucket
    @Deprecated
    public void setStorageClass(String str) {
        this.storageClass = StorageClassEnum.getValueFromCode(str);
    }

    @Override // com.obs.services.model.S3Bucket, com.obs.services.model.HeaderResponse
    public String toString() {
        return "ObsBucket [bucketName=" + this.bucketName + ", owner=" + this.owner + ", creationDate=" + this.creationDate + ", location=" + this.location + ", storageClass=" + this.storageClass + ", metadata=" + this.metadata + ", acl=" + this.acl + "]";
    }

    public ObsBucket(String str, String str2) {
        this.bucketName = str;
        this.location = str2;
    }
}
