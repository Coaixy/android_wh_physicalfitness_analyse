package com.kwad.sdk.commercial.a;

import com.ksad.json.annotation.KsJson;
import com.kwad.sdk.core.response.b.e;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import java.net.URL;

@KsJson
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class b extends com.kwad.sdk.commercial.c.a {
    public String aJn;
    public String aJo;
    public String aJp;
    public long aJq;
    public long aJr;
    public int aJs;
    public int aJt;
    public String downloadId;
    public long downloadTime;
    public int status;
    public String url;

    public static b Ik() {
        return new b();
    }

    public final b au(long j) {
        this.downloadTime = j;
        return this;
    }

    @Override // com.kwad.sdk.commercial.c.a
    /* renamed from: bF, reason: merged with bridge method [inline-methods] */
    public final b setAdTemplate(AdTemplate adTemplate) {
        super.setAdTemplate(adTemplate);
        AdInfo eM = e.eM(adTemplate);
        this.url = e.eP(adTemplate);
        try {
            this.aJn = new URL(this.url).getHost();
        } catch (Throwable unused) {
        }
        this.downloadId = eM.downloadId;
        AdInfo.AdBaseInfo adBaseInfo = eM.adBaseInfo;
        this.aJo = adBaseInfo.appPackageName;
        this.aJp = adBaseInfo.appName;
        this.aJq = eM.totalBytes;
        this.aJr = eM.soFarBytes;
        return this;
    }

    public final b dk(int i) {
        this.status = i;
        return this;
    }

    public final b dl(int i) {
        this.aJs = i;
        return this;
    }

    public final b dm(int i) {
        this.aJt = i;
        return this;
    }
}
