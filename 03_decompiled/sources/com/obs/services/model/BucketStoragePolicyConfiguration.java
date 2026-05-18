package com.obs.services.model;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class BucketStoragePolicyConfiguration extends HeaderResponse {
    private StorageClassEnum storageClass;

    @Deprecated
    public BucketStoragePolicyConfiguration(String str) {
        this.storageClass = StorageClassEnum.getValueFromCode(str);
    }

    public StorageClassEnum getBucketStorageClass() {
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

    public void setBucketStorageClass(StorageClassEnum storageClassEnum) {
        this.storageClass = storageClassEnum;
    }

    @Deprecated
    public void setStorageClass(String str) {
        this.storageClass = StorageClassEnum.getValueFromCode(str);
    }

    @Override // com.obs.services.model.HeaderResponse
    public String toString() {
        return "BucketStoragePolicyConfiguration [storageClass=" + this.storageClass + "]";
    }

    public BucketStoragePolicyConfiguration(StorageClassEnum storageClassEnum) {
        this.storageClass = storageClassEnum;
    }

    public BucketStoragePolicyConfiguration() {
    }
}
