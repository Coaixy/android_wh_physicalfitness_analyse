package com.kwad.components.offline.api.core.adInnerEc.fullAdLive;

import com.kwad.components.offline.api.core.adInnerEc.longconnection.ILiveLongConnection;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public interface ILiveBindOwner {
    IHostLivePlayer getLivePlayer();

    ILiveLongConnection getLongConnection();

    void release();
}
