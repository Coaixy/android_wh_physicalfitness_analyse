package com.kwad.components.offline.api.core.adInnerEc.fullAdLive.info;

import androidx.annotation.Keep;

@Keep
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class HostLiveInfo {
    public String authorId;
    public String liveStreamId;
    public String multiResolutionPlayUrls;
    public String playUrl;

    private HostLiveInfo() {
    }

    public static HostLiveInfo obtain() {
        return new HostLiveInfo();
    }

    public HostLiveInfo setAuthorId(String str) {
        this.authorId = str;
        return this;
    }

    public HostLiveInfo setLiveStreamId(String str) {
        this.liveStreamId = str;
        return this;
    }

    public HostLiveInfo setMultiResolutionPlayUrls(String str) {
        this.multiResolutionPlayUrls = str;
        return this;
    }

    public HostLiveInfo setPlayUrl(String str) {
        this.playUrl = str;
        return this;
    }
}
