package com.kwad.sdk.collector.a;

import com.huawei.hms.support.api.entity.common.CommonConstant;
import com.kwad.components.offline.api.BuildConfig;
import com.kwad.sdk.core.network.d;
import com.kwad.sdk.h;
import com.kwad.sdk.utils.ac;
import java.util.List;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class a extends d {
    private C0774a aIw;

    /* renamed from: com.kwad.sdk.collector.a.a$a, reason: collision with other inner class name */
    public static class C0774a {
        private List<String> aIx;

        public C0774a(List<String> list) {
            this.aIx = list;
        }

        public final JSONObject toJson() {
            JSONObject jSONObject = new JSONObject();
            ac.putValue(jSONObject, CommonConstant.ReqAccessTokenParam.PACKAGE_NAME, this.aIx);
            return jSONObject;
        }
    }

    public a(List<String> list) {
        C0774a c0774a = new C0774a(list);
        this.aIw = c0774a;
        putBody("targetAppInfo", c0774a.toJson());
        putBody("sdkVersion", BuildConfig.VERSION_NAME);
        putBody("sdkVersionCode", BuildConfig.VERSION_CODE);
    }

    @Override // com.kwad.sdk.core.network.b, com.kwad.sdk.core.network.f
    public final String getUrl() {
        return h.ET();
    }
}
