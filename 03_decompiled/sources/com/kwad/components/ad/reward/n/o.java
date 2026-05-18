package com.kwad.components.ad.reward.n;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.kwad.components.ad.reward.widget.KsAuthorIconView;
import com.kwad.components.core.widget.KsLogoView;
import com.kwad.sdk.R;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.utils.as;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class o extends s implements View.OnClickListener {
    private KsAuthorIconView Ea;
    private RelativeLayout Eb;
    private TextView fB;
    private TextView fC;
    private TextView fD;
    private KsLogoView fE;
    private String fH;
    private KsLogoView fI;
    private com.kwad.components.ad.reward.g tM;
    private boolean fz = false;
    private Runnable fP = new Runnable() { // from class: com.kwad.components.ad.reward.n.o.2
        @Override // java.lang.Runnable
        public final void run() {
            try {
                com.kwad.sdk.c.a.a.a(o.this.fC, o.this.fH, KsLogoView.a(o.this.fI));
            } catch (Exception e) {
                com.kwad.sdk.core.d.c.printStackTraceOnly(e);
                o.this.fC.setText(o.this.fH);
                o.this.fC.setVisibility(0);
            }
        }
    };

    public o(com.kwad.components.ad.reward.g gVar) {
        this.tM = gVar;
    }

    private static void i(View view, int i) {
        if (view == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams instanceof FrameLayout.LayoutParams) {
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
            layoutParams2.gravity = 85;
            layoutParams2.bottomMargin = com.kwad.sdk.c.a.a.a(view.getContext(), 20.0f);
            view.requestLayout();
        }
    }

    private void initView() {
        ViewGroup viewGroup = this.wu;
        if (viewGroup == null) {
            return;
        }
        this.Ea = (KsAuthorIconView) viewGroup.findViewById(R.id.ksad_live_author_icon);
        this.fB = (TextView) this.wu.findViewById(R.id.kwad_actionbar_title);
        this.fC = (TextView) this.wu.findViewById(R.id.kwad_actionbar_des_text);
        this.fD = (TextView) this.wu.findViewById(R.id.ksad_live_actionbar_btn);
        this.fE = (KsLogoView) this.wu.findViewById(R.id.ksad_reward_live_kwai_logo);
        if (!this.fz) {
            this.Eb = (RelativeLayout) this.wu.findViewById(R.id.ksad_reward_origin_live_relative);
        }
        this.wu.setOnClickListener(this);
        this.fD.setOnClickListener(this);
        this.Ea.setOnClickListener(this);
        this.fC.setOnClickListener(this);
        this.fB.setOnClickListener(this);
    }

    private void j(AdTemplate adTemplate) {
        AdInfo eM = com.kwad.sdk.core.response.b.e.eM(adTemplate);
        this.fB.setText(com.kwad.sdk.core.response.b.a.cq(eM));
        com.kwad.components.core.widget.e eVar = new com.kwad.components.core.widget.e();
        this.Ea.setVisibility(0);
        this.Ea.j(adTemplate);
        this.Ea.a(eVar);
        this.fD.setText(com.kwad.sdk.core.response.b.a.aI(eM));
        if (com.kwad.sdk.core.response.b.a.bj(eM) == 8) {
            this.fE.setVisibility(0);
            this.fE.bh(adTemplate);
            this.fC.setText(com.kwad.sdk.core.response.b.a.ay(eM));
        } else {
            this.fH = com.kwad.sdk.core.response.b.a.ay(eM);
            KsLogoView ksLogoView = new KsLogoView(this.wu.getContext(), false);
            this.fI = ksLogoView;
            ksLogoView.setLogoLoadFinishListener(new KsLogoView.a() { // from class: com.kwad.components.ad.reward.n.o.1
                @Override // com.kwad.components.core.widget.KsLogoView.a
                public final void bE() {
                    o.this.fC.post(o.this.fP);
                }
            });
            this.fI.bh(adTemplate);
            this.fE.setVisibility(8);
        }
    }

    @Override // com.kwad.components.ad.reward.n.d
    public final void ad(boolean z) {
        super.ad(z);
        Context context = this.wu.getContext();
        if (as.VD()) {
            return;
        }
        if (this.fz) {
            ViewGroup.LayoutParams layoutParams = this.wu.getLayoutParams();
            layoutParams.width = context.getResources().getDimensionPixelSize(R.dimen.ksad_live_subscribe_card_width_horizontal);
            this.wu.setLayoutParams(layoutParams);
            i(this.wu, 85);
            return;
        }
        this.wu.findViewById(R.id.ksad_reward_origin_live_base1).setVisibility(0);
        ViewGroup.LayoutParams layoutParams2 = this.Eb.getLayoutParams();
        layoutParams2.width = context.getResources().getDimensionPixelSize(R.dimen.ksad_live_subscribe_card_width_horizontal);
        this.Eb.setLayoutParams(layoutParams2);
        ViewGroup.LayoutParams layoutParams3 = this.fD.getLayoutParams();
        layoutParams3.width = context.getResources().getDimensionPixelSize(R.dimen.ksad_live_subscribe_card_width_horizontal);
        this.fD.setLayoutParams(layoutParams3);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (view.equals(this.fD)) {
            this.tM.a(1, view.getContext(), 29, 1);
            return;
        }
        if (view.equals(this.Ea)) {
            this.tM.a(1, view.getContext(), 30, 1);
            return;
        }
        if (view.equals(this.fC)) {
            this.tM.a(1, view.getContext(), 32, 1);
        } else if (view.equals(this.fB)) {
            this.tM.a(1, view.getContext(), 31, 1);
        } else if (view.equals(this.wu)) {
            this.tM.a(1, view.getContext(), 53, 2);
        }
    }

    @Override // com.kwad.components.ad.reward.n.d
    public final void a(r rVar) {
        super.a(rVar);
        j(rVar.getAdTemplate());
    }

    public final void b(ViewGroup viewGroup, int i) {
        if (i == 8) {
            super.a(viewGroup, R.id.ksad_reward_origin_live_shop_stub, R.id.ksad_reward_origin_live_root);
            this.fz = true;
        } else {
            super.a(viewGroup, R.id.ksad_reward_origin_live_base_stub, R.id.ksad_reward_origin_live_root);
            this.fz = false;
        }
        initView();
    }
}
