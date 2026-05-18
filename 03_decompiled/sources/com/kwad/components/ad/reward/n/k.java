package com.kwad.components.ad.reward.n;

import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.TextView;
import com.kwad.components.ad.widget.KsPriceView;
import com.kwad.components.core.widget.KSCornerImageView;
import com.kwad.components.core.widget.KsStyledTextButton;
import com.kwad.sdk.R;
import com.kwad.sdk.core.imageloader.KSImageLoader;
import com.kwad.sdk.core.response.model.AdTemplate;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class k extends d implements com.kwad.sdk.widget.d {
    private KsStyledTextButton DA;
    private KsStyledTextButton DB;
    private KsPriceView Da;
    private TextView Dd;
    private TextView De;
    private View Df;
    private ViewStub Dy;
    private ViewGroup Dz;
    private TextView fC;
    private TextView ku;
    private KSCornerImageView nX;
    private com.kwad.components.ad.reward.g tM;

    public k(com.kwad.components.ad.reward.g gVar, ViewStub viewStub) {
        this.Dy = viewStub;
        this.tM = gVar;
    }

    private void f(View view, boolean z) {
        if (view.equals(this.DB)) {
            this.tM.a(2, view.getContext(), z ? 38 : 153, 1);
        } else if (view.equals(this.DA)) {
            this.tM.a(2, view.getContext(), z ? 37 : 153, 1);
        } else if (view.equals(this.Dz)) {
            this.tM.a(2, view.getContext(), z ? 2 : 153, 2);
        }
    }

    @Override // com.kwad.components.ad.reward.n.d
    public final void a(r rVar) {
        super.a(rVar);
        a(rVar.getAdTemplate(), com.kwad.components.ad.reward.model.a.R(rVar.getAdTemplate()));
    }

    @Override // com.kwad.sdk.widget.d
    public final void b(View view) {
        if (com.kwad.sdk.core.response.b.d.eB(this.tM.mAdTemplate)) {
            f(view, false);
        }
    }

    @Override // com.kwad.components.ad.reward.n.d
    public final ViewGroup hW() {
        return this.Dz;
    }

    public final void hide() {
        ViewGroup viewGroup = this.Dz;
        if (viewGroup != null) {
            viewGroup.setVisibility(8);
        }
    }

    public k(com.kwad.components.ad.reward.g gVar, ViewGroup viewGroup) {
        this.Dz = viewGroup;
        this.tM = gVar;
    }

    private void a(AdTemplate adTemplate, com.kwad.components.ad.reward.model.a aVar) {
        KSImageLoader.loadAppIcon(this.nX, aVar.hv(), adTemplate, 8);
        this.ku.setText(aVar.getTitle());
        this.fC.setText(aVar.hw());
        int dimensionPixelSize = this.Dz.getResources().getDimensionPixelSize(R.dimen.ksad_reward_jinniu_end_origin_text_size);
        this.Da.getConfig().au(dimensionPixelSize).aw(dimensionPixelSize).av(this.Dz.getResources().getColor(R.color.ksad_jinniu_end_origin_color));
        this.Da.d(aVar.getPrice(), aVar.getOriginPrice(), true);
        String in = aVar.in();
        this.Df.setVisibility(TextUtils.isEmpty(in) ? 8 : 0);
        if (in != null) {
            this.Dd.setText(in);
        }
        this.De.setText(aVar.io());
    }

    @Override // com.kwad.sdk.widget.d
    public final void a(View view) {
        f(view, true);
    }
}
