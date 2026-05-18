package com.kwad.components.core.webview.tachikoma.c;

import com.ksad.json.annotation.KsJson;
import com.kwad.sdk.core.response.model.AdMatrixInfo;

@KsJson
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class i extends com.kwad.sdk.core.response.a.a {
    public int atI;
    public String atJ;
    public int convertType;
    public AdMatrixInfo.AdInteractionInfo interactionInfo;

    public i() {
    }

    public i(int i, String str) {
        this.convertType = i;
        this.atJ = str;
    }
}
