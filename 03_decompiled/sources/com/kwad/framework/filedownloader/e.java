package com.kwad.framework.filedownloader;

import com.kwad.framework.filedownloader.event.DownloadServiceConnectChangedEvent;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public abstract class e extends com.kwad.framework.filedownloader.event.c {
    private DownloadServiceConnectChangedEvent.ConnectStatus azb;

    public abstract void Bh();

    public abstract void Bi();

    public final DownloadServiceConnectChangedEvent.ConnectStatus Bj() {
        return this.azb;
    }

    @Override // com.kwad.framework.filedownloader.event.c
    public final boolean a(com.kwad.framework.filedownloader.event.b bVar) {
        if (!(bVar instanceof DownloadServiceConnectChangedEvent)) {
            return false;
        }
        DownloadServiceConnectChangedEvent.ConnectStatus CE = ((DownloadServiceConnectChangedEvent) bVar).CE();
        this.azb = CE;
        if (CE == DownloadServiceConnectChangedEvent.ConnectStatus.connected) {
            Bh();
            return false;
        }
        Bi();
        return false;
    }
}
