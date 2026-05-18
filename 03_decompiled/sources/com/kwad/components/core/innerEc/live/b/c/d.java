package com.kwad.components.core.innerEc.live.b.c;

import androidx.annotation.NonNull;
import com.kwad.components.offline.api.core.adInnerEc.fullAdLive.info.IHostLivePlayerState;
import com.kwad.sdk.utils.ae;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class d extends com.kwad.components.core.innerEc.live.b.a.a {
    private com.kwad.components.core.innerEc.live.d.b Us;
    private boolean Vc;
    private boolean Vd;
    private final com.kwad.components.core.innerEc.live.video.a.c Ve = new com.kwad.components.core.innerEc.live.video.a.c() { // from class: com.kwad.components.core.innerEc.live.b.c.d.1
        @Override // com.kwad.components.offline.api.core.adInnerEc.fullAdLive.listener.IHostLivePlayerStateChangeListener
        public final void onStateChange(@NonNull IHostLivePlayerState iHostLivePlayerState) {
            if (iHostLivePlayerState == IHostLivePlayerState.PLAYING) {
                d.a(d.this, true);
            }
        }
    };
    private final com.kwad.components.core.innerEc.live.d.a Vf = new com.kwad.components.core.innerEc.live.d.a() { // from class: com.kwad.components.core.innerEc.live.b.c.d.2
        @Override // com.kwad.components.core.innerEc.live.d.a
        public final void az() {
            d.b(d.this, true);
        }

        @Override // com.kwad.components.core.innerEc.live.d.a
        public final void sc() {
            ae.W(d.this.getContext(), "直播间加载失败，请稍后重试");
            d.this.getActivity().finish();
        }
    };

    public static /* synthetic */ boolean b(d dVar, boolean z) {
        dVar.Vd = true;
        return true;
    }

    @Override // com.kwad.components.core.innerEc.live.b.a.a, com.kwad.sdk.mvp.Presenter
    public final void at() {
        super.at();
        com.kwad.components.core.innerEc.live.b.a.b bVar = this.TC;
        this.Us = bVar.Us;
        bVar.Uk.a(this.Ve);
        this.Us.a(this.Vf);
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onCreate() {
        super.onCreate();
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onUnbind() {
        super.onUnbind();
        this.Us.b(this.Vf);
        this.TC.Uk.b(this.Ve);
    }

    public static /* synthetic */ boolean a(d dVar, boolean z) {
        dVar.Vc = true;
        return true;
    }
}
