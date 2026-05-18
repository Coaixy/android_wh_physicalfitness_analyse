package com.obs.services.model;

import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class BucketMetadataInfoResult extends OptionsInfoResult {
    protected AvailableZoneEnum availableZone;
    protected BucketTypeEnum bucketType;
    protected String epid;
    protected String location;
    protected String obsVersion;
    protected StorageClassEnum storageClass;

    public static final class Builder {
        private List<String> allowHeaders;
        private List<String> allowMethods;
        private String allowOrigin;
        private AvailableZoneEnum availableZone;
        private BucketTypeEnum bucketType = BucketTypeEnum.OBJECT;
        private String epid;
        private List<String> exposeHeaders;
        private String location;
        private int maxAge;
        private String obsVersion;
        private StorageClassEnum storageClass;

        public Builder allowHeaders(List<String> list) {
            this.allowHeaders = list;
            return this;
        }

        public Builder allowMethods(List<String> list) {
            this.allowMethods = list;
            return this;
        }

        public Builder allowOrigin(String str) {
            this.allowOrigin = str;
            return this;
        }

        public Builder availableZone(AvailableZoneEnum availableZoneEnum) {
            this.availableZone = availableZoneEnum;
            return this;
        }

        public Builder bucketType(BucketTypeEnum bucketTypeEnum) {
            this.bucketType = bucketTypeEnum;
            return this;
        }

        public BucketMetadataInfoResult build() {
            return new BucketMetadataInfoResult(this);
        }

        public Builder epid(String str) {
            this.epid = str;
            return this;
        }

        public Builder exposeHeaders(List<String> list) {
            this.exposeHeaders = list;
            return this;
        }

        public Builder location(String str) {
            this.location = str;
            return this;
        }

        public Builder maxAge(int i) {
            this.maxAge = i;
            return this;
        }

        public Builder obsVersion(String str) {
            this.obsVersion = str;
            return this;
        }

        public Builder storageClass(StorageClassEnum storageClassEnum) {
            this.storageClass = storageClassEnum;
            return this;
        }
    }

    public AvailableZoneEnum getAvailableZone() {
        return this.availableZone;
    }

    public StorageClassEnum getBucketStorageClass() {
        return this.storageClass;
    }

    public BucketTypeEnum getBucketType() {
        return this.bucketType;
    }

    @Deprecated
    public String getDefaultStorageClass() {
        StorageClassEnum storageClassEnum = this.storageClass;
        if (storageClassEnum == null) {
            return null;
        }
        return storageClassEnum.getCode();
    }

    public String getEpid() {
        return this.epid;
    }

    public String getLocation() {
        return this.location;
    }

    public String getObsVersion() {
        return this.obsVersion;
    }

    @Override // com.obs.services.model.OptionsInfoResult, com.obs.services.model.HeaderResponse
    public String toString() {
        return "BucketMetadataInfoResult [storageClass=" + this.storageClass + ", location=" + this.location + ", obsVersion=" + this.obsVersion + ", bucketType=" + this.bucketType.name() + "]";
    }

    public BucketMetadataInfoResult(String str, List<String> list, int i, List<String> list2, List<String> list3, StorageClassEnum storageClassEnum, String str2, String str3) {
        super(str, list, i, list2, list3);
        this.bucketType = BucketTypeEnum.OBJECT;
        this.storageClass = storageClassEnum;
        this.location = str2;
        this.obsVersion = str3;
    }

    @Deprecated
    public BucketMetadataInfoResult(String str, List<String> list, int i, List<String> list2, List<String> list3, StorageClassEnum storageClassEnum, String str2, String str3, AvailableZoneEnum availableZoneEnum) {
        this(str, list, i, list2, list3, storageClassEnum, str2, str3);
        this.availableZone = availableZoneEnum;
    }

    @Deprecated
    public BucketMetadataInfoResult(String str, List<String> list, int i, List<String> list2, List<String> list3, StorageClassEnum storageClassEnum, String str2, String str3, AvailableZoneEnum availableZoneEnum, String str4, BucketTypeEnum bucketTypeEnum) {
        this(str, list, i, list2, list3, storageClassEnum, str2, str3);
        this.availableZone = availableZoneEnum;
        this.epid = str4;
        this.bucketType = bucketTypeEnum;
    }

    public BucketMetadataInfoResult() {
        this.bucketType = BucketTypeEnum.OBJECT;
    }

    private BucketMetadataInfoResult(Builder builder) {
        super(builder.allowOrigin, builder.allowHeaders, builder.maxAge, builder.allowMethods, builder.exposeHeaders);
        this.bucketType = BucketTypeEnum.OBJECT;
        this.storageClass = builder.storageClass;
        this.location = builder.location;
        this.obsVersion = builder.obsVersion;
        this.availableZone = builder.availableZone;
        this.epid = builder.epid;
        this.bucketType = builder.bucketType;
    }
}
