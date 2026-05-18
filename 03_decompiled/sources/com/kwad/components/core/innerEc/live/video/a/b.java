package com.kwad.components.core.innerEc.live.video.a;

import com.kwad.components.offline.api.core.adInnerEc.fullAdLive.IHostLivePlayer;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class b {
    private final IHostLivePlayer Xr;

    public b(IHostLivePlayer iHostLivePlayer) {
        this.Xr = iHostLivePlayer;
        com.kwad.sdk.core.d.c.d("LivePlayerController", "LivePlayerController create instance:" + iHostLivePlayer);
    }

    public final void a(a aVar) {
        this.Xr.addOnCompletionListener(aVar);
    }

    public final void b(a aVar) {
        this.Xr.removeOnCompletionListener(aVar);
    }

    public final void destroy() {
        try {
            this.Xr.stopPlay();
            this.Xr.destroy();
        } catch (Throwable th) {
            com.kwad.sdk.core.d.c.printStackTraceOnly(th);
        }
    }

    public final boolean isBuffering() {
        com.kwad.sdk.core.d.c.d("LivePlayerController", "isBuffering:" + this.Xr);
        IHostLivePlayer iHostLivePlayer = this.Xr;
        if (iHostLivePlayer == null) {
            return false;
        }
        try {
            return iHostLivePlayer.isBuffering();
        } catch (Throwable th) {
            com.kwad.sdk.core.d.c.printStackTraceOnly(th);
            return false;
        }
    }

    public final boolean isPlaying() {
        com.kwad.sdk.core.d.c.d("LivePlayerController", "isPlaying:" + this.Xr);
        IHostLivePlayer iHostLivePlayer = this.Xr;
        if (iHostLivePlayer == null) {
            return false;
        }
        try {
            return iHostLivePlayer.isPlaying();
        } catch (Throwable th) {
            com.kwad.sdk.core.d.c.printStackTraceOnly(th);
            return false;
        }
    }

    public final void setPlayerReleaseReason(int i) {
        try {
            this.Xr.setPlayerReleaseReason(i);
        } catch (Throwable th) {
            com.kwad.sdk.core.d.c.printStackTraceOnly(th);
        }
    }

    public final void a(c cVar) {
        this.Xr.addStateChangeListener(cVar);
    }

    public final void b(c cVar) {
        try {
            this.Xr.removeStateChangeListener(cVar);
        } catch (Throwable th) {
            com.kwad.sdk.core.d.c.printStackTraceOnly(th);
        }
    }
}
