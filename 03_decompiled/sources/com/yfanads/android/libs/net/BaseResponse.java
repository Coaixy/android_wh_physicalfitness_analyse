package com.yfanads.android.libs.net;

import java.io.InputStream;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class BaseResponse {
    public int code;
    public String contentEncoding;
    public long contentLength;
    public InputStream errorStream;
    public Exception exception;
    public InputStream inputStream;

    public BaseResponse() {
    }

    public BaseResponse(int i, Exception exc) {
        this.code = i;
        this.exception = exc;
    }
}
