package com.kwad.components.ad.reward.presenter.d;

import androidx.annotation.Nullable;
import com.kwad.components.ad.reward.e.g;
import com.kwad.components.ad.reward.e.j;
import com.kwad.components.ad.reward.e.n;
import com.kwad.components.ad.reward.presenter.d.b.c;
import com.kwad.components.ad.reward.presenter.d.b.d;
import com.kwad.components.core.playable.PlayableSource;
import com.kwad.sdk.mvp.Presenter;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class a extends com.kwad.components.ad.reward.presenter.b implements g, j {
    public a() {
        dv();
    }

    /* renamed from: do, reason: not valid java name */
    private void m93do() {
        this.tM.b(this);
        com.kwad.components.ad.reward.a.gn().a(this);
    }

    private void fc() {
        List<Presenter> Sq = Sq();
        if (Sq == null) {
            return;
        }
        for (Object obj : Sq) {
            if (obj instanceof c) {
                ((c) obj).jV();
            }
        }
    }

    @Override // com.kwad.components.ad.reward.e.j
    public final void a(PlayableSource playableSource, @Nullable n nVar) {
    }

    @Override // com.kwad.components.ad.reward.presenter.b, com.kwad.sdk.mvp.Presenter
    public final void at() {
        super.at();
        m93do();
    }

    @Override // com.kwad.components.ad.reward.e.g
    public final void cX() {
        fc();
    }

    @Override // com.kwad.components.ad.reward.e.j
    public final void dm() {
    }

    @Override // com.kwad.components.ad.reward.e.j
    public final void dn() {
        fc();
    }

    public void dv() {
        a(new d());
        a(new com.kwad.components.ad.reward.presenter.d.b.a());
        a(new com.kwad.components.ad.reward.presenter.d.b.b());
    }

    @Override // com.kwad.components.ad.reward.e.g
    public final int getPriority() {
        return 0;
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onUnbind() {
        super.onUnbind();
        this.tM.c(this);
        com.kwad.components.ad.reward.a.gn().b(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(g gVar) {
        return getPriority() - gVar.getPriority();
    }
}
