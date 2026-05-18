package com.kwad.components.ad.reward.m;

import android.content.Context;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import com.kwad.components.ad.reward.g;
import com.kwad.components.core.video.i;
import com.kwad.sdk.core.response.model.AdTemplate;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class b extends com.kwad.components.ad.k.a<i> implements g.a {
    private com.kwad.components.core.h.c Cc;

    public b(@NonNull AdTemplate adTemplate) {
        super(adTemplate);
        long O = com.kwad.sdk.core.response.b.a.O(com.kwad.sdk.core.response.b.e.eM(adTemplate));
        com.kwad.components.core.h.c cVar = new com.kwad.components.core.h.c();
        this.Cc = cVar;
        cVar.E(O);
    }

    public final FrameLayout T(Context context) {
        FrameLayout imagePlayerView = this.Cc.getImagePlayerView(context);
        this.Cc.setImageScaleType(ImageView.ScaleType.FIT_CENTER);
        return imagePlayerView;
    }

    @Override // com.kwad.components.ad.k.a
    public final void a(i iVar) {
        this.Cc.d(iVar);
    }

    @Override // com.kwad.components.ad.k.a
    public final void b(i iVar) {
        this.Cc.c(iVar);
    }

    @Override // com.kwad.components.ad.k.a
    public final long getPlayDuration() {
        return this.Cc.getPlayDuration();
    }

    @Override // com.kwad.components.ad.reward.g.a
    public final void hk() {
    }

    @Override // com.kwad.components.ad.reward.g.a
    public final void hl() {
        resume();
    }

    @Override // com.kwad.components.ad.reward.g.a
    public final void hm() {
        pause();
    }

    @Override // com.kwad.components.ad.reward.g.a
    public final void hn() {
        this.Cc.destroy();
    }

    public final void lj() {
        this.Cc.setURLs(com.kwad.sdk.core.response.b.a.be(com.kwad.sdk.core.response.b.e.eM(this.mAdTemplate)));
        this.Cc.play();
    }

    @Override // com.kwad.components.ad.k.a
    public final void pause() {
        this.Cc.pause();
    }

    @Override // com.kwad.components.ad.k.a
    public final void release() {
        super.release();
        this.Cc.destroy();
    }

    @Override // com.kwad.components.ad.k.a
    public final void resume() {
        this.Cc.resume();
    }

    @Override // com.kwad.components.ad.k.a
    public final void skipToEnd() {
        this.Cc.skipToEnd();
    }
}
