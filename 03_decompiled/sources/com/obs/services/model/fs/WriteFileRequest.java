package com.obs.services.model.fs;

import com.obs.services.model.AppendObjectRequest;
import com.obs.services.model.HttpMethodEnum;
import java.io.File;
import java.io.InputStream;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class WriteFileRequest extends AppendObjectRequest {
    public WriteFileRequest() {
        this.httpMethod = HttpMethodEnum.PUT;
    }

    public WriteFileRequest(String str, String str2) {
        this.httpMethod = HttpMethodEnum.PUT;
        this.bucketName = str;
        this.objectKey = str2;
    }

    public WriteFileRequest(String str, String str2, File file) {
        this(str, str2);
        this.file = file;
    }

    public WriteFileRequest(String str, String str2, File file, long j) {
        this(str, str2, file);
        this.position = j;
    }

    public WriteFileRequest(String str, String str2, InputStream inputStream) {
        this(str, str2);
        this.input = inputStream;
    }

    public WriteFileRequest(String str, String str2, InputStream inputStream, long j) {
        this(str, str2, inputStream);
        this.position = j;
    }
}
