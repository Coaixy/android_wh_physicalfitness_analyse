package com.obs.services.model;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class BucketVersioningConfiguration extends HeaderResponse {

    @Deprecated
    public static final String ENABLED = "Enabled";

    @Deprecated
    public static final String SUSPENDED = "Suspended";
    private VersioningStatusEnum status;

    @Deprecated
    public BucketVersioningConfiguration(String str) {
        this.status = VersioningStatusEnum.getValueFromCode(str);
    }

    @Deprecated
    public String getStatus() {
        VersioningStatusEnum versioningStatusEnum = this.status;
        if (versioningStatusEnum != null) {
            return versioningStatusEnum.getCode();
        }
        return null;
    }

    public VersioningStatusEnum getVersioningStatus() {
        return this.status;
    }

    @Deprecated
    public void setStatus(String str) {
        this.status = VersioningStatusEnum.getValueFromCode(str);
    }

    public void setVersioningStatus(VersioningStatusEnum versioningStatusEnum) {
        this.status = versioningStatusEnum;
    }

    @Override // com.obs.services.model.HeaderResponse
    public String toString() {
        return "BucketVersioningConfiguration [status=" + this.status + "]";
    }

    public BucketVersioningConfiguration(VersioningStatusEnum versioningStatusEnum) {
        this.status = versioningStatusEnum;
    }

    public BucketVersioningConfiguration() {
    }
}
