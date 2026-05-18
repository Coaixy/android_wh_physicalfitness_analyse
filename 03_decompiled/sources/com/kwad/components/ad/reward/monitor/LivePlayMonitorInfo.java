package com.kwad.components.ad.reward.monitor;

import java.io.Serializable;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class LivePlayMonitorInfo extends com.kwad.sdk.commercial.c.a implements Serializable {
    private static final long serialVersionUID = 220093320997409985L;
    public String appId;
    public String authorId;
    public int scene;
    public Long userId;

    public LivePlayMonitorInfo setAppId(String str) {
        this.appId = str;
        return this;
    }

    public LivePlayMonitorInfo setAuthorId(String str) {
        this.authorId = str;
        return this;
    }

    public LivePlayMonitorInfo setScene(int i) {
        this.scene = i;
        return this;
    }

    public LivePlayMonitorInfo setUserId(Long l) {
        this.userId = l;
        return this;
    }
}
