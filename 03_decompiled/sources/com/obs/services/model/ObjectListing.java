package com.obs.services.model;

import java.util.ArrayList;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class ObjectListing extends HeaderResponse {
    private String bucketName;
    private List<String> commonPrefixes;
    private String delimiter;
    private List<ObsObject> extendCommonPrefixes;
    private String location;
    private String marker;
    private int maxKeys;
    private String nextMarker;
    private List<ObsObject> objectSummaries;
    private String prefix;
    private boolean truncated;

    public static final class Builder {
        private String bucketName;
        private List<String> commonPrefixes;
        private String delimiter;
        private List<ObsObject> extendCommonPrefixes;
        private String location;
        private String marker;
        private int maxKeys;
        private String nextMarker;
        private List<ObsObject> objectSummaries;
        private String prefix;
        private boolean truncated;

        public Builder bucketName(String str) {
            this.bucketName = str;
            return this;
        }

        public ObjectListing builder() {
            return new ObjectListing(this);
        }

        public Builder commonPrefixes(List<String> list) {
            this.commonPrefixes = list;
            return this;
        }

        public Builder delimiter(String str) {
            this.delimiter = str;
            return this;
        }

        public Builder extendCommonPrefixes(List<ObsObject> list) {
            this.extendCommonPrefixes = list;
            return this;
        }

        @Deprecated
        public Builder extenedCommonPrefixes(List<ObsObject> list) {
            this.extendCommonPrefixes = list;
            return this;
        }

        public Builder location(String str) {
            this.location = str;
            return this;
        }

        public Builder marker(String str) {
            this.marker = str;
            return this;
        }

        public Builder maxKeys(int i) {
            this.maxKeys = i;
            return this;
        }

        public Builder nextMarker(String str) {
            this.nextMarker = str;
            return this;
        }

        public Builder objectSummaries(List<ObsObject> list) {
            this.objectSummaries = list;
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
    }

    public String getBucketName() {
        return this.bucketName;
    }

    public List<String> getCommonPrefixes() {
        if (this.commonPrefixes == null) {
            this.commonPrefixes = new ArrayList();
        }
        return this.commonPrefixes;
    }

    public String getDelimiter() {
        return this.delimiter;
    }

    public List<ObsObject> getExtendCommonPrefixes() {
        if (this.extendCommonPrefixes == null) {
            this.extendCommonPrefixes = new ArrayList();
        }
        return this.extendCommonPrefixes;
    }

    @Deprecated
    public List<ObsObject> getExtenedCommonPrefixes() {
        return getExtendCommonPrefixes();
    }

    public String getLocation() {
        return this.location;
    }

    public String getMarker() {
        return this.marker;
    }

    public int getMaxKeys() {
        return this.maxKeys;
    }

    public String getNextMarker() {
        return this.nextMarker;
    }

    @Deprecated
    public List<S3Object> getObjectSummaries() {
        ArrayList arrayList = new ArrayList(this.objectSummaries.size());
        arrayList.addAll(this.objectSummaries);
        return arrayList;
    }

    public List<ObsObject> getObjects() {
        if (this.objectSummaries == null) {
            this.objectSummaries = new ArrayList();
        }
        return this.objectSummaries;
    }

    public String getPrefix() {
        return this.prefix;
    }

    public boolean isTruncated() {
        return this.truncated;
    }

    @Override // com.obs.services.model.HeaderResponse
    public String toString() {
        return "ObjectListing [objectSummaries=" + this.objectSummaries + ", commonPrefixes=" + this.commonPrefixes + ", bucketName=" + this.bucketName + ", truncated=" + this.truncated + ", prefix=" + this.prefix + ", marker=" + this.marker + ", maxKeys=" + this.maxKeys + ", delimiter=" + this.delimiter + ", nextMarker=" + this.nextMarker + ", location=" + this.location + "]";
    }

    @Deprecated
    public ObjectListing(List<ObsObject> list, List<String> list2, String str, boolean z, String str2, String str3, int i, String str4, String str5, String str6) {
        this.objectSummaries = list;
        this.commonPrefixes = list2;
        this.bucketName = str;
        this.truncated = z;
        this.prefix = str2;
        this.marker = str3;
        this.maxKeys = i;
        this.delimiter = str4;
        this.nextMarker = str5;
        this.location = str6;
    }

    @Deprecated
    public ObjectListing(List<ObsObject> list, List<String> list2, String str, boolean z, String str2, String str3, int i, String str4, String str5, String str6, List<ObsObject> list3) {
        this(list, list2, str, z, str2, str3, i, str4, str5, str6);
        this.extendCommonPrefixes = list3;
    }

    private ObjectListing(Builder builder) {
        this.objectSummaries = builder.objectSummaries;
        this.commonPrefixes = builder.commonPrefixes;
        this.bucketName = builder.bucketName;
        this.truncated = builder.truncated;
        this.prefix = builder.prefix;
        this.marker = builder.marker;
        this.maxKeys = builder.maxKeys;
        this.delimiter = builder.delimiter;
        this.nextMarker = builder.nextMarker;
        this.location = builder.location;
        this.extendCommonPrefixes = builder.extendCommonPrefixes;
    }
}
