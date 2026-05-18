package com.kwad.sdk.i;

import java.util.Map;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class g {
    private String MM;
    private Map<String, String> aAn;
    private JSONObject aKZ;
    private String aQl;
    private String aQm;
    private String aVo;
    private String aWk;
    private String appId;
    private JSONObject bhy;
    private boolean bhz;
    private String sdkVersion;

    private g() {
    }

    public static g RB() {
        return new g();
    }

    public final JSONObject RC() {
        return this.bhy;
    }

    public final boolean RD() {
        return this.bhz;
    }

    public final String RE() {
        return this.aVo;
    }

    public final JSONObject RF() {
        return this.aKZ;
    }

    public final g cc(boolean z) {
        this.bhz = z;
        return this;
    }

    public final g gN(String str) {
        this.appId = str;
        return this;
    }

    public final g gO(String str) {
        this.sdkVersion = str;
        return this;
    }

    public final g gP(String str) {
        this.aQm = str;
        return this;
    }

    public final g gQ(String str) {
        this.MM = str;
        return this;
    }

    public final g gR(String str) {
        this.aWk = str;
        return this;
    }

    public final g gS(String str) {
        this.aQl = str;
        return this;
    }

    public final g gT(String str) {
        this.aVo = str;
        return this;
    }

    public final String getAndroidId() {
        return this.aWk;
    }

    public final String getAppId() {
        return this.appId;
    }

    public final String getDeviceId() {
        return this.MM;
    }

    public final String getImei() {
        return this.aQl;
    }

    public final String getOaid() {
        return this.aQm;
    }

    public final Map<String, String> getRequestHeader() {
        return this.aAn;
    }

    public final String getSdkVersion() {
        return this.sdkVersion;
    }

    public final g i(Map<String, String> map) {
        this.aAn = map;
        return this;
    }

    public final g n(JSONObject jSONObject) {
        this.bhy = jSONObject;
        return this;
    }

    public final g o(JSONObject jSONObject) {
        this.aKZ = jSONObject;
        return this;
    }
}
