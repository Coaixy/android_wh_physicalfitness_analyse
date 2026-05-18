package com.hihonor.adsdk.base.net.resp;

import androidx.annotation.Keep;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class GameReserveResult {

    @SerializedName("data")
    @Keep
    @Expose
    public int data;

    @SerializedName("code")
    @Keep
    @Expose
    public int errorCode;

    @SerializedName("msg")
    @Keep
    @Expose
    public String errorMessage;

    @SerializedName("success")
    @Keep
    @Expose
    public boolean success;

    public boolean hnadsa() {
        return this.errorCode == 0;
    }
}
