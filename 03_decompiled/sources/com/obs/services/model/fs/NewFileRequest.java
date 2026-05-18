package com.obs.services.model.fs;

import com.obs.services.model.PutObjectRequest;
import java.io.File;
import java.io.InputStream;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class NewFileRequest extends PutObjectRequest {
    public NewFileRequest() {
    }

    public NewFileRequest(String str) {
        this.bucketName = str;
    }

    public NewFileRequest(String str, String str2, File file) {
        this.bucketName = str;
        this.objectKey = str2;
        this.file = file;
    }

    public NewFileRequest(String str, String str2, InputStream inputStream) {
        this.bucketName = str;
        this.objectKey = str2;
        this.input = inputStream;
    }

    public NewFileRequest(String str, String str2) {
        this.bucketName = str;
        this.objectKey = str2;
    }
}
