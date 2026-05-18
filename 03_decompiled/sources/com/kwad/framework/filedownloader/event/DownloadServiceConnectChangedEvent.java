package com.kwad.framework.filedownloader.event;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class DownloadServiceConnectChangedEvent extends b {
    private final ConnectStatus aBI;
    private final Class<?> aBJ;

    public enum ConnectStatus {
        connected,
        disconnected,
        lost
    }

    public DownloadServiceConnectChangedEvent(ConnectStatus connectStatus, Class<?> cls) {
        super(com.yfanads.android.adx.thirdpart.filedownload.event.DownloadServiceConnectChangedEvent.ID);
        this.aBI = connectStatus;
        this.aBJ = cls;
    }

    public final ConnectStatus CE() {
        return this.aBI;
    }
}
