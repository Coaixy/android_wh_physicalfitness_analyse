package com.obs.services.model.fs;

import com.obs.services.model.AvailableZoneEnum;
import com.obs.services.model.BucketMetadataInfoResult;
import com.obs.services.model.BucketTypeEnum;
import com.obs.services.model.StorageClassEnum;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class GetBucketFSStatusResult extends BucketMetadataInfoResult {
    private FSStatusEnum status;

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
        private FSStatusEnum status;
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

        public GetBucketFSStatusResult build() {
            return new GetBucketFSStatusResult(this);
        }

        public BucketMetadataInfoResult.Builder builderBucketMetadataInfo() {
            return new BucketMetadataInfoResult.Builder().allowOrigin(this.allowOrigin).allowHeaders(this.allowHeaders).maxAge(this.maxAge).allowMethods(this.allowMethods).exposeHeaders(this.exposeHeaders).storageClass(this.storageClass).location(this.location).obsVersion(this.obsVersion).availableZone(this.availableZone).epid(this.epid).bucketType(this.bucketType);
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

        public Builder status(FSStatusEnum fSStatusEnum) {
            this.status = fSStatusEnum;
            return this;
        }

        public Builder storageClass(StorageClassEnum storageClassEnum) {
            this.storageClass = storageClassEnum;
            return this;
        }
    }

    public FSStatusEnum getStatus() {
        return this.status;
    }

    public GetBucketFSStatusResult(String str, List<String> list, int i, List<String> list2, List<String> list3, StorageClassEnum storageClassEnum, String str2, String str3) {
        super(str, list, i, list2, list3, storageClassEnum, str2, str3);
    }

    @Deprecated
    public GetBucketFSStatusResult(String str, List<String> list, int i, List<String> list2, List<String> list3, StorageClassEnum storageClassEnum, String str2, String str3, FSStatusEnum fSStatusEnum) {
        this(str, list, i, list2, list3, storageClassEnum, str2, str3);
        this.status = fSStatusEnum;
    }

    @Deprecated
    public GetBucketFSStatusResult(String str, List<String> list, int i, List<String> list2, List<String> list3, StorageClassEnum storageClassEnum, String str2, String str3, FSStatusEnum fSStatusEnum, AvailableZoneEnum availableZoneEnum) {
        this(str, list, i, list2, list3, storageClassEnum, str2, str3);
        this.availableZone = availableZoneEnum;
        this.status = fSStatusEnum;
    }

    @Deprecated
    public GetBucketFSStatusResult(String str, List<String> list, int i, List<String> list2, List<String> list3, StorageClassEnum storageClassEnum, String str2, String str3, FSStatusEnum fSStatusEnum, AvailableZoneEnum availableZoneEnum, String str4, BucketTypeEnum bucketTypeEnum) {
        this(str, list, i, list2, list3, storageClassEnum, str2, str3);
        this.availableZone = availableZoneEnum;
        this.epid = str4;
        this.bucketType = bucketTypeEnum;
        this.status = fSStatusEnum;
    }

    private GetBucketFSStatusResult(Builder builder) {
        this.allowOrigin = builder.allowOrigin;
        this.allowHeaders = builder.allowHeaders;
        this.maxAge = builder.maxAge;
        this.allowMethods = builder.allowMethods;
        this.exposeHeaders = builder.exposeHeaders;
        this.storageClass = builder.storageClass;
        this.location = builder.location;
        this.obsVersion = builder.obsVersion;
        this.availableZone = builder.availableZone;
        this.epid = builder.epid;
        this.bucketType = builder.bucketType;
        this.status = builder.status;
    }
}
