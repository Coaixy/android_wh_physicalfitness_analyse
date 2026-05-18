package com.kwad.sdk.crash.report.upload;

import androidx.annotation.NonNull;
import com.tianmu.http.constant.HttpConstant;
import java.util.HashMap;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class c extends com.kwad.sdk.core.network.b {

    @NonNull
    public final Map<String, String> beR;

    public c(String str, String str2, String str3) {
        HashMap hashMap = new HashMap();
        this.beR = hashMap;
        hashMap.put("did", str);
        hashMap.put("sid", str2);
        hashMap.put("fileExtend", str3);
        hashMap.put("bizType", "5");
    }

    @Override // com.kwad.sdk.core.network.b
    public final void buildBaseBody() {
    }

    @Override // com.kwad.sdk.core.network.b
    public final void buildBaseHeader() {
    }

    @Override // com.kwad.sdk.core.network.b, com.kwad.sdk.core.network.f
    public final Map<String, String> getBodyMap() {
        return this.beR;
    }

    @Override // com.kwad.sdk.core.network.b, com.kwad.sdk.core.network.f
    public final String getUrl() {
        return HttpConstant.HTTPS + com.kwad.sdk.core.network.idc.a.Mh().Y("ulog", "ulog-sdk.gifshow.com") + "/rest/log/sdk/file/token";
    }
}
