package com.hihonor.adsdk.base.net.request;

import androidx.annotation.Keep;

@Keep
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class TrackAdReqBase<T> {
    private T data;

    @Keep
    private String mediaId;

    @Keep
    private String requestId;

    @Keep
    private String scene;

    @Keep
    private String sdkVersion;

    public T getData() {
        return this.data;
    }

    public String getMediaId() {
        return this.mediaId;
    }

    public String getRequestId() {
        return this.requestId;
    }

    public String getScene() {
        return this.scene;
    }

    public String getSdkVersion() {
        return this.sdkVersion;
    }

    public void setData(T t) {
        this.data = t;
    }

    public void setMediaId(String str) {
        this.mediaId = str;
    }

    public void setRequestId(String str) {
        this.requestId = str;
    }

    public void setScene(String str) {
        this.scene = str;
    }

    public void setSdkVersion(String str) {
        this.sdkVersion = str;
    }
}
