package com.kwad.sdk.components;

import android.content.Context;
import com.baidu.oauth.sdkbqt.result.OauthResult;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class f implements DevelopMangerComponents {
    @Override // com.kwad.sdk.components.DevelopMangerComponents
    public final String Iz() {
        return "";
    }

    @Override // com.kwad.sdk.components.b
    public final Class getComponentsType() {
        return null;
    }

    @Override // com.kwad.sdk.components.b
    public final void init(Context context) {
    }

    @Override // com.kwad.sdk.components.b
    public final int priority() {
        return OauthResult.ERROR_CODE_UNKNOW_ERROR;
    }
}
