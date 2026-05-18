package com.kwad.components.ad.fullscreen.c;

import android.view.View;
import androidx.annotation.Nullable;
import com.kwad.components.ad.fullscreen.c.a.e;
import com.kwad.components.ad.reward.e.g;
import com.kwad.components.ad.reward.e.j;
import com.kwad.components.ad.reward.e.n;
import com.kwad.components.core.playable.PlayableSource;
import com.kwad.sdk.R;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class c extends com.kwad.components.ad.reward.presenter.b implements j {
    private View jY;
    private View jZ;
    private g mPlayEndPageListener = new com.kwad.components.ad.reward.e.a() { // from class: com.kwad.components.ad.fullscreen.c.c.1
        @Override // com.kwad.components.ad.reward.e.g
        public final void cX() {
            c.this.j(false);
        }
    };

    public c() {
        a(new e());
        a(new com.kwad.components.ad.fullscreen.c.b.a());
    }

    private void dl() {
        com.kwad.components.ad.reward.g gVar = this.tM;
        if (gVar.st || gVar.ss) {
            return;
        }
        this.jY.setVisibility(0);
        this.jZ.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(boolean z) {
        com.kwad.components.ad.reward.g gVar = this.tM;
        if ((gVar.st || gVar.ss) && !z) {
            this.jY.setVisibility(8);
            this.jZ.setVisibility(8);
        } else {
            this.jY.setVisibility(8);
            this.jZ.setVisibility(0);
        }
    }

    @Override // com.kwad.components.ad.reward.e.j
    public final void a(PlayableSource playableSource, @Nullable n nVar) {
    }

    @Override // com.kwad.components.ad.reward.presenter.b, com.kwad.sdk.mvp.Presenter
    public final void at() {
        super.at();
        this.tM.b(this.mPlayEndPageListener);
        com.kwad.components.ad.reward.a.gn().a(this);
        this.jY.setVisibility(0);
        this.jZ.setVisibility(8);
    }

    @Override // com.kwad.components.ad.reward.e.j
    public final void dm() {
        dl();
        if (this.tM.ss && this.jZ.getVisibility() == 0) {
            this.jZ.setVisibility(8);
        }
    }

    @Override // com.kwad.components.ad.reward.e.j
    public final void dn() {
        j(true);
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onCreate() {
        super.onCreate();
        this.jY = findViewById(R.id.ksad_play_detail_top_toolbar);
        this.jZ = findViewById(R.id.ksad_play_end_top_toolbar);
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onUnbind() {
        super.onUnbind();
        this.tM.c(this.mPlayEndPageListener);
        com.kwad.components.ad.reward.a.gn().b(this);
    }
}
