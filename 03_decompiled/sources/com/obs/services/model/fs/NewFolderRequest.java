package com.obs.services.model.fs;

import com.obs.services.model.PutObjectBasicRequest;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class NewFolderRequest extends PutObjectBasicRequest {
    public NewFolderRequest() {
    }

    public NewFolderRequest(String str, String str2) {
        this.bucketName = str;
        this.objectKey = str2;
    }
}
