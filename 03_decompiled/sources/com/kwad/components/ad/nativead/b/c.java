package com.kwad.components.ad.nativead.b;

import android.view.View;
import com.kwad.components.core.video.l;
import com.kwad.components.core.video.m;
import java.util.List;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class c extends com.kwad.components.ad.nativead.a.a {
    private List<Integer> cr;
    private volatile boolean eL = false;

    @Override // com.kwad.components.ad.nativead.a.a, com.kwad.sdk.mvp.Presenter
    public final void at() {
        super.at();
        this.cr = com.kwad.sdk.core.response.b.a.bt(com.kwad.sdk.core.response.b.e.eM(this.py.mAdTemplate));
        m mVar = new m() { // from class: com.kwad.components.ad.nativead.b.c.1
            @Override // com.kwad.components.core.video.m, com.kwad.components.core.video.i
            public final void onMediaPlayCompleted() {
                com.kwad.sdk.core.adlog.c.cq(c.this.py.mAdTemplate);
            }

            @Override // com.kwad.components.core.video.m, com.kwad.components.core.video.i
            public final void onMediaPlayProgress(long j, long j2) {
                c.this.c(j2);
            }

            @Override // com.kwad.components.core.video.m, com.kwad.components.core.video.i
            public final void onMediaPlayStart() {
                c.this.eL = false;
                if (!c.this.py.mAdTemplate.mPvReported) {
                    c.this.py.pf.ft();
                }
                com.kwad.sdk.core.adlog.c.b bVar = new com.kwad.sdk.core.adlog.c.b();
                View view = (View) c.this.py.pt.getParent();
                if (view != null) {
                    bVar.z(view.getHeight(), view.getWidth());
                }
                com.kwad.components.core.t.b.wE().a(c.this.py.mAdTemplate, null, bVar);
                com.kwad.sdk.core.adlog.c.cp(c.this.py.mAdTemplate);
            }

            @Override // com.kwad.components.core.video.m, com.kwad.components.core.video.i
            public final void onMediaPlaying() {
                if (c.this.eL) {
                    return;
                }
                c.this.eL = true;
                com.kwad.components.core.p.a.vK().a(c.this.py.mAdTemplate, System.currentTimeMillis(), 1);
            }
        };
        this.mVideoPlayStateListener = mVar;
        this.py.pz.b((l) mVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(long j) {
        int ceil = (int) Math.ceil(j / 1000.0f);
        List<Integer> list = this.cr;
        if (list == null || list.isEmpty()) {
            return;
        }
        for (Integer num : this.cr) {
            if (ceil >= num.intValue()) {
                com.kwad.sdk.core.adlog.c.a(this.py.mAdTemplate, ceil, (JSONObject) null);
                this.cr.remove(num);
                return;
            }
        }
    }
}
