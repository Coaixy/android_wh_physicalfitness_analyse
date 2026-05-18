package com.obs.services.model;

import java.io.File;
import java.io.InputStream;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class ModifyObjectRequest extends AppendObjectRequest {
    public ModifyObjectRequest() {
        this.httpMethod = HttpMethodEnum.PUT;
    }

    public ModifyObjectRequest(String str, String str2) {
        this.httpMethod = HttpMethodEnum.PUT;
        this.bucketName = str;
        this.objectKey = str2;
    }

    public ModifyObjectRequest(String str, String str2, File file) {
        this.httpMethod = HttpMethodEnum.PUT;
        this.bucketName = str;
        this.objectKey = str2;
        this.file = file;
    }

    public ModifyObjectRequest(String str, String str2, File file, long j) {
        this.httpMethod = HttpMethodEnum.PUT;
        this.bucketName = str;
        this.objectKey = str2;
        this.file = file;
        this.position = j;
    }

    public ModifyObjectRequest(String str, String str2, InputStream inputStream) {
        this.httpMethod = HttpMethodEnum.PUT;
        this.bucketName = str;
        this.objectKey = str2;
        this.input = inputStream;
    }

    public ModifyObjectRequest(String str, String str2, InputStream inputStream, long j) {
        this.httpMethod = HttpMethodEnum.PUT;
        this.bucketName = str;
        this.objectKey = str2;
        this.input = inputStream;
        this.position = j;
    }
}
