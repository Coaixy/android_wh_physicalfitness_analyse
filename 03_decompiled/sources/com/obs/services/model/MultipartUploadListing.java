package com.obs.services.model;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class MultipartUploadListing extends HeaderResponse {
    private String bucketName;
    private String[] commonPrefixes;
    private String delimiter;
    private String keyMarker;
    private int maxUploads;
    private List<MultipartUpload> multipartTaskList;
    private String nextKeyMarker;
    private String nextUploadIdMarker;
    private String prefix;
    private boolean truncated;
    private String uploadIdMarker;

    public static final class Builder {
        private String bucketName;
        private String[] commonPrefixes;
        private String delimiter;
        private String keyMarker;
        private int maxUploads;
        private List<MultipartUpload> multipartTaskList;
        private String nextKeyMarker;
        private String nextUploadIdMarker;
        private String prefix;
        private boolean truncated;
        private String uploadIdMarker;

        public Builder bucketName(String str) {
            this.bucketName = str;
            return this;
        }

        public MultipartUploadListing builder() {
            return new MultipartUploadListing(this);
        }

        public Builder commonPrefixes(String[] strArr) {
            if (strArr != null) {
                this.commonPrefixes = (String[]) strArr.clone();
            } else {
                this.commonPrefixes = null;
            }
            return this;
        }

        public Builder delimiter(String str) {
            this.delimiter = str;
            return this;
        }

        public Builder keyMarker(String str) {
            this.keyMarker = str;
            return this;
        }

        public Builder maxUploads(int i) {
            this.maxUploads = i;
            return this;
        }

        public Builder multipartTaskList(List<MultipartUpload> list) {
            this.multipartTaskList = list;
            return this;
        }

        public Builder nextKeyMarker(String str) {
            this.nextKeyMarker = str;
            return this;
        }

        public Builder nextUploadIdMarker(String str) {
            this.nextUploadIdMarker = str;
            return this;
        }

        public Builder prefix(String str) {
            this.prefix = str;
            return this;
        }

        public Builder truncated(boolean z) {
            this.truncated = z;
            return this;
        }

        public Builder uploadIdMarker(String str) {
            this.uploadIdMarker = str;
            return this;
        }
    }

    public String getBucketName() {
        return this.bucketName;
    }

    public String[] getCommonPrefixes() {
        String[] strArr = this.commonPrefixes;
        return strArr != null ? (String[]) strArr.clone() : new String[0];
    }

    public String getDelimiter() {
        return this.delimiter;
    }

    public String getKeyMarker() {
        return this.keyMarker;
    }

    public int getMaxUploads() {
        return this.maxUploads;
    }

    public List<MultipartUpload> getMultipartTaskList() {
        if (this.multipartTaskList == null) {
            this.multipartTaskList = new ArrayList();
        }
        return this.multipartTaskList;
    }

    public String getNextKeyMarker() {
        return this.nextKeyMarker;
    }

    public String getNextUploadIdMarker() {
        return this.nextUploadIdMarker;
    }

    public String getPrefix() {
        return this.prefix;
    }

    public String getUploadIdMarker() {
        return this.uploadIdMarker;
    }

    public boolean isTruncated() {
        return this.truncated;
    }

    @Override // com.obs.services.model.HeaderResponse
    public String toString() {
        return "MultipartUploadListing [bucketName=" + this.bucketName + ", keyMarker=" + this.keyMarker + ", uploadIdMarker=" + this.uploadIdMarker + ", nextKeyMarker=" + this.nextKeyMarker + ", nextUploadIdMarker=" + this.nextUploadIdMarker + ", prefix=" + this.prefix + ", maxUploads=" + this.maxUploads + ", truncated=" + this.truncated + ", multipartTaskList=" + this.multipartTaskList + ", delimiter=" + this.delimiter + ", commonPrefixes=" + Arrays.toString(this.commonPrefixes) + "]";
    }

    @Deprecated
    public MultipartUploadListing(String str, String str2, String str3, String str4, String str5, String str6, int i, boolean z, List<MultipartUpload> list, String str7, String[] strArr) {
        this.bucketName = str;
        this.keyMarker = str2;
        this.uploadIdMarker = str3;
        this.nextKeyMarker = str4;
        this.nextUploadIdMarker = str5;
        this.prefix = str6;
        this.maxUploads = i;
        this.truncated = z;
        this.multipartTaskList = list;
        this.delimiter = str7;
        if (strArr != null) {
            this.commonPrefixes = (String[]) strArr.clone();
        } else {
            this.commonPrefixes = null;
        }
    }

    private MultipartUploadListing(Builder builder) {
        this.bucketName = builder.bucketName;
        this.keyMarker = builder.keyMarker;
        this.uploadIdMarker = builder.uploadIdMarker;
        this.nextKeyMarker = builder.nextKeyMarker;
        this.nextUploadIdMarker = builder.nextUploadIdMarker;
        this.prefix = builder.prefix;
        this.maxUploads = builder.maxUploads;
        this.truncated = builder.truncated;
        this.multipartTaskList = builder.multipartTaskList;
        this.delimiter = builder.delimiter;
        if (builder.commonPrefixes != null) {
            this.commonPrefixes = (String[]) builder.commonPrefixes.clone();
        } else {
            this.commonPrefixes = null;
        }
    }
}
