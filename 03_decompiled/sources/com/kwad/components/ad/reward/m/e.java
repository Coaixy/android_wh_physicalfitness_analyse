package com.kwad.components.ad.reward.m;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwad.components.ad.reward.g;
import com.kwad.components.core.video.m;
import com.kwad.sdk.utils.j;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class e {

    @Nullable
    private com.kwad.components.ad.reward.f.a Cl;

    @Nullable
    private d Cm;

    @Nullable
    private b Cn;

    @NonNull
    private com.kwad.components.ad.k.a Co;
    private g tM;
    private int Ck = 0;
    private int Cp = 0;
    private List<m> Cq = new CopyOnWriteArrayList();

    public e(g gVar) {
        this.tM = gVar;
        this.Co = new a(gVar.mAdTemplate);
    }

    private com.kwad.components.ad.k.a lm() {
        return this.Co;
    }

    public final void a(int i, com.kwad.components.ad.k.a aVar) {
        this.Ck = i;
        if (i == 1) {
            this.Cm = (d) aVar;
        } else if (i == 2) {
            this.Cl = (com.kwad.components.ad.reward.f.a) aVar;
        } else if (i == 3) {
            this.Cn = (b) aVar;
        }
        this.Co = aVar;
        Iterator<m> it = this.Cq.iterator();
        while (it.hasNext()) {
            this.Co.b(it.next());
        }
        this.Cq.clear();
    }

    public final void b(@Nullable m mVar) {
        lm().a(mVar);
        if (mVar != null) {
            this.Cq.remove(mVar);
        }
    }

    public final long getPlayDuration() {
        return lm().getPlayDuration();
    }

    public final void lj() {
        d dVar = this.Cm;
        if (dVar != null) {
            dVar.lj();
        } else {
            b bVar = this.Cn;
            if (bVar != null) {
                bVar.lj();
            }
        }
        this.tM.gO();
    }

    public final void lk() {
        d dVar = this.Cm;
        if (dVar != null) {
            dVar.lk();
        }
    }

    public final boolean ln() {
        return this.Cl != null;
    }

    @Nullable
    public final com.kwad.components.ad.reward.f.a lo() {
        return this.Cl;
    }

    @Nullable
    public final b lp() {
        return this.Cn;
    }

    public final void pause() {
        lm().pause();
    }

    public final void release() {
        lm().release();
    }

    public final void resume() {
        int i;
        lm().resume();
        com.kwad.components.ad.reward.f.a aVar = this.Cl;
        if (aVar == null || (i = this.Cp) <= 0) {
            return;
        }
        aVar.setAudioEnabled(i == 2, false);
    }

    public final void setAudioEnabled(boolean z, boolean z2) {
        this.Cp = z ? 2 : 1;
        lm().setAudioEnabled(z, z2);
    }

    public final void skipToEnd() {
        lm().skipToEnd();
    }

    public final void b(j.a aVar) {
        d dVar = this.Cm;
        if (dVar != null) {
            dVar.b(aVar);
        }
    }

    public final void a(@Nullable m mVar) {
        if (lm().li()) {
            this.Cq.add(mVar);
        } else {
            lm().b(mVar);
        }
    }

    public final void a(j.a aVar) {
        d dVar = this.Cm;
        if (dVar != null) {
            dVar.a(aVar);
        }
    }
}
