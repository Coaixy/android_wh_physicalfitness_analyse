package com.obs.services.model;

import java.io.File;
import java.io.InputStream;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class PutObjectRequest extends PutObjectBasicRequest {
    protected File file;
    protected InputStream input;
    protected ObjectMetadata metadata;
    protected long offset;
    private ProgressListener progressListener;
    protected int expires = -1;
    private boolean autoClose = true;
    private long progressInterval = 102400;

    public PutObjectRequest() {
    }

    public int getExpires() {
        return this.expires;
    }

    public File getFile() {
        return this.file;
    }

    public InputStream getInput() {
        return this.input;
    }

    public ObjectMetadata getMetadata() {
        return this.metadata;
    }

    public long getOffset() {
        return this.offset;
    }

    public long getProgressInterval() {
        return this.progressInterval;
    }

    public ProgressListener getProgressListener() {
        return this.progressListener;
    }

    public boolean isAutoClose() {
        return this.autoClose;
    }

    public void setAutoClose(boolean z) {
        this.autoClose = z;
    }

    public void setExpires(int i) {
        this.expires = i;
    }

    public void setFile(File file) {
        this.file = file;
        this.input = null;
    }

    public void setInput(InputStream inputStream) {
        this.input = inputStream;
        this.file = null;
    }

    public void setMetadata(ObjectMetadata objectMetadata) {
        this.metadata = objectMetadata;
    }

    public void setOffset(long j) {
        this.offset = j;
    }

    public void setProgressInterval(long j) {
        this.progressInterval = j;
    }

    public void setProgressListener(ProgressListener progressListener) {
        this.progressListener = progressListener;
    }

    @Override // com.obs.services.model.BaseObjectRequest, com.obs.services.model.GenericRequest
    public String toString() {
        return "PutObjectRequest [file=" + this.file + ", input=" + this.input + ", metadata=" + this.metadata + ", isEncodeHeaders=" + this.encodeHeaders + ", expires=" + this.expires + ", offset=" + this.offset + ", autoClose=" + this.autoClose + ", progressListener=" + this.progressListener + ", progressInterval=" + this.progressInterval + ", getBucketName()=" + getBucketName() + ", getObjectKey()=" + getObjectKey() + ", getSseKmsHeader()=" + getSseKmsHeader() + ", getSseCHeader()=" + getSseCHeader() + ", getAcl()=" + getAcl() + ", getSuccessRedirectLocation()=" + getSuccessRedirectLocation() + ", getAllGrantPermissions()=" + getAllGrantPermissions() + ", getExtensionPermissionMap()=" + getExtensionPermissionMap() + ", isRequesterPays()=" + isRequesterPays() + "]";
    }

    public PutObjectRequest(String str) {
        this.bucketName = str;
    }

    public PutObjectRequest(PutObjectBasicRequest putObjectBasicRequest) {
        if (putObjectBasicRequest != null) {
            this.bucketName = putObjectBasicRequest.getBucketName();
            this.objectKey = putObjectBasicRequest.getObjectKey();
            this.acl = putObjectBasicRequest.getAcl();
            this.extensionPermissionMap = putObjectBasicRequest.getExtensionPermissionMap();
            this.sseCHeader = putObjectBasicRequest.getSseCHeader();
            this.sseKmsHeader = putObjectBasicRequest.getSseKmsHeader();
            this.successRedirectLocation = putObjectBasicRequest.getSuccessRedirectLocation();
            setRequesterPays(putObjectBasicRequest.isRequesterPays());
        }
    }

    public PutObjectRequest(String str, String str2) {
        this.bucketName = str;
        this.objectKey = str2;
    }

    public PutObjectRequest(String str, String str2, File file) {
        this.bucketName = str;
        this.objectKey = str2;
        this.file = file;
    }

    public PutObjectRequest(String str, String str2, InputStream inputStream) {
        this.bucketName = str;
        this.objectKey = str2;
        this.input = inputStream;
    }
}
