package com.kwad.components.ad.reward.n;

import android.app.DialogFragment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.kwad.components.ad.reward.h;
import com.kwad.components.core.widget.KSCornerImageView;
import com.kwad.sdk.R;
import com.kwad.sdk.core.imageloader.KSImageLoader;
import com.kwad.sdk.core.response.model.AdTemplate;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class j extends d implements View.OnClickListener {
    private DialogFragment Du;
    private TextView Dv;
    private View Dw;
    private View Dx;
    private AdTemplate adTemplate;
    private TextView fC;
    private TextView ku;
    private KSCornerImageView nX;
    private TextView nY;
    private h.a tl;
    private ViewGroup wu;
    private View zl;

    public j(DialogFragment dialogFragment, AdTemplate adTemplate, LayoutInflater layoutInflater, ViewGroup viewGroup, h.a aVar) {
        this.Du = dialogFragment;
        this.adTemplate = adTemplate;
        this.tl = aVar;
        this.wu = (ViewGroup) layoutInflater.inflate(R.layout.ksad_reward_jinniu_dialog, viewGroup, false);
        initView();
    }

    private void initView() {
        this.nX = (KSCornerImageView) this.wu.findViewById(R.id.ksad_reward_jinniu_dialog_icon);
        this.ku = (TextView) this.wu.findViewById(R.id.ksad_reward_jinniu_dialog_title);
        this.fC = (TextView) this.wu.findViewById(R.id.ksad_reward_jinniu_dialog_desc);
        this.Dv = (TextView) this.wu.findViewById(R.id.ksad_reward_jinniu_dialog_play_time_tips);
        this.nY = (TextView) this.wu.findViewById(R.id.ksad_reward_jinniu_dialog_detail);
        this.zl = this.wu.findViewById(R.id.ksad_reward_jinniu_dialog_btn_close);
        this.Dw = this.wu.findViewById(R.id.ksad_reward_jinniu_dialog_btn_deny);
        this.Dx = this.wu.findViewById(R.id.ksad_reward_jinniu_dialog_btn_continue);
        this.zl.setOnClickListener(this);
        this.Dw.setOnClickListener(this);
        this.Dx.setOnClickListener(this);
        this.nX.setOnClickListener(this);
        this.ku.setOnClickListener(this);
        this.fC.setOnClickListener(this);
        this.nY.setOnClickListener(this);
    }

    public final void a(h.c cVar) {
        KSImageLoader.loadAppIcon(this.nX, cVar.hv(), this.adTemplate, 4);
        this.ku.setText(cVar.getTitle());
        this.fC.setText(cVar.hw());
        this.Dv.setText(cVar.hy());
        if (com.kwad.sdk.core.response.b.a.cI(this.adTemplate)) {
            this.nY.setText(String.format("%s >", com.kwad.sdk.core.response.b.a.aI(com.kwad.sdk.core.response.b.e.eM(this.adTemplate))));
        }
    }

    @Override // com.kwad.components.ad.reward.n.d
    public final ViewGroup hW() {
        return this.wu;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        h.a aVar;
        if (view.equals(this.zl)) {
            this.Du.dismiss();
            h.a aVar2 = this.tl;
            if (aVar2 != null) {
                aVar2.hq();
                return;
            }
            return;
        }
        if (view.equals(this.Dw)) {
            this.Du.dismiss();
            h.a aVar3 = this.tl;
            if (aVar3 != null) {
                aVar3.H(false);
                return;
            }
            return;
        }
        if (view.equals(this.Dx)) {
            this.Du.dismiss();
            h.a aVar4 = this.tl;
            if (aVar4 != null) {
                aVar4.hq();
                return;
            }
            return;
        }
        if (view.equals(this.nX)) {
            h.a aVar5 = this.tl;
            if (aVar5 != null) {
                aVar5.h(127, 2);
                return;
            }
            return;
        }
        if (view.equals(this.ku)) {
            h.a aVar6 = this.tl;
            if (aVar6 != null) {
                aVar6.h(128, 2);
                return;
            }
            return;
        }
        if (view.equals(this.fC)) {
            h.a aVar7 = this.tl;
            if (aVar7 != null) {
                aVar7.h(129, 2);
                return;
            }
            return;
        }
        if (!view.equals(this.nY) || (aVar = this.tl) == null) {
            return;
        }
        aVar.h(131, 2);
    }
}
