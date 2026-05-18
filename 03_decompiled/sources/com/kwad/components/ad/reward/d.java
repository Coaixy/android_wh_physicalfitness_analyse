package com.kwad.components.ad.reward;

import android.annotation.SuppressLint;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.Nullable;
import com.kwad.components.core.webview.jshandler.az;
import com.kwad.components.core.webview.jshandler.y;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.view.AdBaseFrameLayout;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class d extends com.kwad.components.ad.l.b {
    private List<AdTemplate> rT;
    private boolean rU;
    private List<com.kwad.components.core.e.d.d> rV;
    private y.b rW;

    public d(List<AdTemplate> list, @Nullable JSONObject jSONObject, y.b bVar) {
        super(jSONObject, null);
        this.rU = false;
        this.rV = new ArrayList();
        this.rT = list;
        this.rW = bVar;
        if (list == null || list.size() <= 0) {
            return;
        }
        Iterator<AdTemplate> it = this.rT.iterator();
        while (it.hasNext()) {
            this.rV.add(new com.kwad.components.core.e.d.d(it.next()));
        }
    }

    @Override // com.kwad.components.ad.l.b
    public final String K(AdTemplate adTemplate) {
        List<AdTemplate> list = this.rT;
        return (list == null || list.size() < 2) ? super.K(adTemplate) : com.kwad.sdk.core.response.b.b.cU(this.rT.get(1));
    }

    @Override // com.kwad.components.ad.l.b
    public final void a(FrameLayout frameLayout, AdBaseFrameLayout adBaseFrameLayout, AdTemplate adTemplate, com.kwad.components.core.e.d.d dVar, int i) {
        super.a(frameLayout, adBaseFrameLayout, this.rT, this.rV);
    }

    @Override // com.kwad.components.ad.l.b
    public final void b(com.kwad.sdk.core.webview.b bVar) {
        bVar.setAdTemplateList(this.rT);
    }

    @Override // com.kwad.components.ad.l.b
    public final boolean cH() {
        return this.rU ? this.Nj : super.cH();
    }

    @Override // com.kwad.components.ad.l.b
    public final boolean gA() {
        return false;
    }

    public final void gB() {
        az azVar = this.eZ;
        if (azVar != null) {
            azVar.yx();
        }
    }

    @Override // com.kwad.components.ad.l.b
    public final void gC() {
        com.kwad.components.ad.reward.monitor.d.a(true, "middle_play_end_card");
    }

    @Override // com.kwad.components.ad.l.b
    public final void gD() {
        AdTemplate adTemplate = this.mAdTemplate;
        com.kwad.components.ad.reward.monitor.d.a(adTemplate, true, "middle_play_end_card", K(adTemplate));
    }

    @Override // com.kwad.components.ad.l.b
    public final void gE() {
        com.kwad.components.ad.reward.monitor.d.a(true, "middle_play_end_card", K(this.mAdTemplate), System.currentTimeMillis() - getLoadTime());
    }

    @Override // com.kwad.components.ad.l.b
    public final String getName() {
        return "MiddlePlayEndCard";
    }

    @Override // com.kwad.components.ad.l.b
    @SuppressLint({"ClickableViewAccessibility"})
    public final void gz() {
        super.gz();
        this.eU.setOnTouchListener(new View.OnTouchListener() { // from class: com.kwad.components.ad.reward.d.1
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return motionEvent.getAction() == 2;
            }
        });
    }

    public final void setShowLandingPage(boolean z) {
        this.rU = z;
    }

    @Override // com.kwad.components.ad.l.b
    public final void a(com.kwad.components.core.webview.a aVar) {
        super.a(aVar);
        List<AdTemplate> list = this.rT;
        y yVar = new y(new ArrayList(list.subList(1, list.size() - 1)));
        yVar.a(this.rW);
        aVar.a(yVar);
    }
}
