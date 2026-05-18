package com.kwad.components.core.webview.jshandler;

import android.content.Context;
import androidx.annotation.NonNull;
import com.kwad.sdk.commercial.smallApp.JumpFrom;
import com.kwad.sdk.core.response.model.AdTemplate;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class ar implements com.kwad.sdk.core.webview.c.a {
    private AdTemplate mAdTemplate;
    private Context mContext;

    public ar(Context context, AdTemplate adTemplate) {
        this.mContext = context;
        this.mAdTemplate = adTemplate;
    }

    @Override // com.kwad.sdk.core.webview.c.a
    public final void a(String str, @NonNull com.kwad.sdk.core.webview.c.c cVar) {
        com.kwad.components.core.webview.a.c cVar2 = new com.kwad.components.core.webview.a.c();
        if (this.mContext == null) {
            com.kwad.sdk.core.adlog.c.m(this.mAdTemplate, 2);
            cVar.onError(-1, "context为空");
            return;
        }
        AdTemplate adTemplate = null;
        try {
            cVar2.parseJson(new JSONObject(str));
            AdTemplate adTemplate2 = this.mAdTemplate;
            try {
                int i = cVar2.aoJ;
                if (i > 0) {
                    adTemplate2 = com.kwad.sdk.core.response.b.c.a(com.kwad.components.core.offline.a.f.a.a.bf(i), cVar2.ON);
                }
                if (adTemplate2 == null) {
                    com.kwad.sdk.core.adlog.c.m(this.mAdTemplate, 2);
                    cVar.onError(-1, "adTemplate为空：" + cVar2.aoJ);
                    return;
                }
                if (com.kwad.components.core.e.d.f.a(this.mContext, cVar2.bz(com.kwad.sdk.core.response.b.a.ds(com.kwad.sdk.core.response.b.e.eM(adTemplate2))), JumpFrom.H5, adTemplate2) == 1) {
                    cVar.b(null);
                } else {
                    cVar.onError(-1, "跳转失败");
                }
            } catch (Exception e) {
                e = e;
                adTemplate = adTemplate2;
                com.kwad.sdk.core.adlog.c.m(adTemplate, 2);
                cVar.onError(-1, "解析失败");
                com.kwad.sdk.core.d.c.printStackTrace(e);
            }
        } catch (Exception e2) {
            e = e2;
        }
    }

    @Override // com.kwad.sdk.core.webview.c.a
    @NonNull
    public final String getKey() {
        return "openWechatMiniProgram";
    }

    @Override // com.kwad.sdk.core.webview.c.a
    public final void onDestroy() {
    }
}
