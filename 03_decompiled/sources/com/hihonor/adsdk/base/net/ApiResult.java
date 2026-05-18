package com.hihonor.adsdk.base.net;

import androidx.annotation.Keep;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class ApiResult<T> {

    @Keep
    public T data;

    @SerializedName("code")
    @Keep
    @Expose
    public String errorCode;

    @SerializedName("message")
    @Keep
    @Expose
    public String errorMessage;

    public boolean hnadsa() {
        return "0".equals(this.errorCode);
    }
}
