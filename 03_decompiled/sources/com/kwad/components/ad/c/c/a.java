package com.kwad.components.ad.c.c;

import com.kwad.sdk.mvp.Presenter;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class a extends Presenter {
    public com.kwad.components.ad.c.b cK;

    @Override // com.kwad.sdk.mvp.Presenter
    public void at() {
        super.at();
        Object Sr = Sr();
        if (Sr instanceof com.kwad.components.ad.c.b) {
            this.cK = (com.kwad.components.ad.c.b) Sr;
        }
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public void onCreate() {
        super.onCreate();
    }
}
