package com.kwad.components.offline.api.core.adInnerEc.fullAdLive;

import androidx.annotation.Keep;

@Keep
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public interface IHostLiveService {
    ILiveBindOwner createLiveBindOwner(String str, String str2);

    IHostLivePlayer createLivePlayer();

    IHostLivePlayer createLivePlayer(String str);

    void initService();
}
