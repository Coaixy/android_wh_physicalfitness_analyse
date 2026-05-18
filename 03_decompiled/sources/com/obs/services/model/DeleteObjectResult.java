package com.obs.services.model;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class DeleteObjectResult extends HeaderResponse {
    private boolean deleteMarker;
    private String objectKey;
    private String versionId;

    public DeleteObjectResult(boolean z, String str) {
        this.deleteMarker = z;
        this.versionId = str;
    }

    public String getObjectKey() {
        return this.objectKey;
    }

    public String getVersionId() {
        return this.versionId;
    }

    public boolean isDeleteMarker() {
        return this.deleteMarker;
    }

    @Override // com.obs.services.model.HeaderResponse
    public String toString() {
        return "DeleteObjectResult [deleteMarker=" + this.deleteMarker + ", objectKey=" + this.objectKey + ", versionId=" + this.versionId + "]";
    }

    public DeleteObjectResult(boolean z, String str, String str2) {
        this.deleteMarker = z;
        this.objectKey = str;
        this.versionId = str2;
    }
}
