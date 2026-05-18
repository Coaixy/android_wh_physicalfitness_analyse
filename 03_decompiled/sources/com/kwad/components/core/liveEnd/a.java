package com.kwad.components.core.liveEnd;

import android.text.TextUtils;
import com.kwad.components.offline.api.core.adlive.IAdLiveEndRequest;
import com.kwad.sdk.core.network.b;
import com.kwad.sdk.utils.bb;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class a extends b {
    private IAdLiveEndRequest ja;

    public a(IAdLiveEndRequest iAdLiveEndRequest) {
        this.ja = iAdLiveEndRequest;
    }

    @Override // com.kwad.sdk.core.network.b
    public final void buildBaseBody() {
    }

    @Override // com.kwad.sdk.core.network.b
    public final void buildBaseHeader() {
    }

    @Override // com.kwad.sdk.core.network.b, com.kwad.sdk.core.network.f
    public final Map<String, String> getBodyMap() {
        return this.ja.getBodyMap();
    }

    @Override // com.kwad.sdk.core.network.b, com.kwad.sdk.core.network.f
    public final Map<String, String> getHeader() {
        IAdLiveEndRequest iAdLiveEndRequest = this.ja;
        if (iAdLiveEndRequest == null || iAdLiveEndRequest.getHeader() == null || this.ja.getHeader().size() <= 0) {
            return super.getHeader();
        }
        for (String str : this.ja.getHeader().keySet()) {
            if (!TextUtils.isEmpty(this.ja.getHeader().get(str))) {
                addHeader(str, this.ja.getHeader().get(str));
            }
        }
        return super.getHeader();
    }

    @Override // com.kwad.sdk.core.network.b, com.kwad.sdk.core.network.f
    public final String getUrl() {
        return bb.appendUrl(this.ja.getUrl(), this.ja.getUrlParam());
    }
}
