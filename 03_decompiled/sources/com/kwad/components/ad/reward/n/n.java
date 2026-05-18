package com.kwad.components.ad.reward.n;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.kwad.components.ad.reward.widget.KSCouponLabelTextView;
import com.kwad.components.ad.widget.KsPriceView;
import com.kwad.components.core.widget.KSCornerImageView;
import com.kwad.sdk.R;
import com.kwad.sdk.core.imageloader.KSImageLoader;
import com.kwad.sdk.core.response.model.AdProductInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.response.model.CouponInfo;
import com.kwad.sdk.utils.as;
import com.kwad.sdk.utils.bi;
import com.kwad.sdk.utils.br;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class n extends d implements View.OnClickListener {
    private TextView CS;
    private ViewGroup DK;
    private LinearLayout DQ;
    private KsPriceView DR;
    private TextView DS;
    private View DT;
    private KSCornerImageView DU;
    private b DV;
    private a DW;
    private KSCornerImageView es;
    private ViewGroup mRootContainer;

    public interface a {
        void iL();
    }

    public n(ViewGroup viewGroup, b bVar) {
        this.mRootContainer = viewGroup;
        this.DV = bVar;
        initView();
    }

    public static /* synthetic */ View a(n nVar, Context context, CouponInfo couponInfo, ViewGroup viewGroup) {
        return a(context, couponInfo, viewGroup);
    }

    private void initView() {
        this.DK = (ViewGroup) this.mRootContainer.findViewById(R.id.ksad_reward_order_root);
        this.es = (KSCornerImageView) this.mRootContainer.findViewById(R.id.ksad_reward_order_icon);
        this.CS = (TextView) this.mRootContainer.findViewById(R.id.ksad_reward_order_title);
        this.DQ = (LinearLayout) this.mRootContainer.findViewById(R.id.ksad_reward_order_coupon_list);
        this.DR = (KsPriceView) this.mRootContainer.findViewById(R.id.ksad_reward_order_price);
        this.DS = (TextView) this.mRootContainer.findViewById(R.id.ksad_reward_order_btn_buy);
        this.DT = this.mRootContainer.findViewById(R.id.ksad_reward_order_text_area);
        this.DU = (KSCornerImageView) this.mRootContainer.findViewById(R.id.ksad_reward_order_kwai_logo);
        this.DS.setText(com.kwad.components.ad.e.b.aD());
        this.DS.setOnClickListener(this);
        this.es.setOnClickListener(this);
        this.DT.setOnClickListener(this);
        Context context = this.mRootContainer.getContext();
        if (as.VD()) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = this.mRootContainer.getLayoutParams();
        if (layoutParams instanceof FrameLayout.LayoutParams) {
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
            layoutParams2.width = context.getResources().getDimensionPixelSize(R.dimen.ksad_reward_follow_card_width_horizontal);
            this.mRootContainer.setLayoutParams(layoutParams2);
        }
    }

    @Override // com.kwad.components.ad.reward.n.d
    public final ViewGroup hW() {
        return this.DK;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (this.DV == null) {
            return;
        }
        if (view.equals(this.DS)) {
            this.DV.ia();
        } else if (view.equals(this.es)) {
            this.DV.jz();
        } else if (view.equals(this.DT)) {
            this.DV.jA();
        }
    }

    public final void a(a aVar) {
        this.DW = aVar;
    }

    @Override // com.kwad.components.ad.reward.n.d
    public final void a(r rVar) {
        super.a(rVar);
        a(com.kwad.sdk.core.response.b.a.da(com.kwad.sdk.core.response.b.e.eM(rVar.getAdTemplate())), rVar.getAdTemplate());
    }

    private void a(final AdProductInfo adProductInfo, AdTemplate adTemplate) {
        KSImageLoader.loadImage(this.es, adProductInfo.getIcon(), adTemplate);
        this.CS.setText(adProductInfo.getName());
        if (adProductInfo.isCouponListEmpty()) {
            this.DQ.setVisibility(8);
            this.DW.iL();
        } else {
            this.DQ.setVisibility(0);
            this.DQ.post(new bi() { // from class: com.kwad.components.ad.reward.n.n.1
                @Override // com.kwad.sdk.utils.bi
                public final void doTask() {
                    for (CouponInfo couponInfo : adProductInfo.getCouponList()) {
                        n nVar = n.this;
                        View a2 = n.a(nVar, nVar.DQ.getContext(), couponInfo, n.this.DQ);
                        ViewGroup.LayoutParams layoutParams = a2.getLayoutParams();
                        if (layoutParams == null) {
                            layoutParams = new ViewGroup.LayoutParams(-2, -1);
                        } else {
                            layoutParams.width = -2;
                            layoutParams.height = -1;
                        }
                        n.this.DQ.addView(a2, layoutParams);
                        com.kwad.components.core.t.m.a(new com.kwad.components.core.widget.e(), n.this.DQ);
                    }
                    if (n.this.DW != null) {
                        if (n.this.DQ.getChildCount() > 0) {
                            n.this.DQ.getChildAt(0).post(new bi() { // from class: com.kwad.components.ad.reward.n.n.1.1
                                @Override // com.kwad.sdk.utils.bi
                                public final void doTask() {
                                    n.this.DW.iL();
                                }
                            });
                        } else {
                            n.this.DW.iL();
                        }
                    }
                }
            });
        }
        this.DR.h(adProductInfo.getPrice(), adProductInfo.getOriginPrice());
        String aE = com.kwad.components.ad.e.b.aE();
        if (br.isNullString(aE)) {
            return;
        }
        KSImageLoader.loadImage(this.DU, aE, adTemplate);
    }

    private static View a(Context context, CouponInfo couponInfo, ViewGroup viewGroup) {
        KSCouponLabelTextView kSCouponLabelTextView = (KSCouponLabelTextView) com.kwad.sdk.wrapper.m.a(context, R.layout.ksad_reward_order_card_coupon, viewGroup, false);
        kSCouponLabelTextView.setText(couponInfo.getDisplayName());
        return kSCouponLabelTextView;
    }
}
