package com.kwad.components.ad.reward.n;

import android.app.DialogFragment;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.kwad.components.ad.reward.h;
import com.kwad.sdk.R;
import com.kwad.sdk.core.imageloader.KSImageLoader;
import com.kwad.sdk.core.response.model.AdTemplate;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class m extends d implements View.OnClickListener {
    private ViewGroup DK;
    private View DL;
    private TextView DM;
    private TextView DN;
    private TextView DO;
    private View DP;
    private DialogFragment Du;
    private View Dx;
    private ImageView ir;
    private TextView ku;
    private h.a tl;

    public m(DialogFragment dialogFragment, AdTemplate adTemplate, LayoutInflater layoutInflater, ViewGroup viewGroup, h.a aVar) {
        this.Du = dialogFragment;
        this.tl = aVar;
        if (com.kwad.sdk.core.response.b.a.cW(com.kwad.sdk.core.response.b.e.eM(adTemplate))) {
            this.DK = (ViewGroup) layoutInflater.inflate(R.layout.ksad_live_origin_dialog, viewGroup, false);
            t(true);
        } else {
            this.DK = (ViewGroup) layoutInflater.inflate(R.layout.ksad_live_subscribe_dialog, viewGroup, false);
            t(false);
        }
    }

    private void t(boolean z) {
        this.DL = this.DK.findViewById(R.id.ksad_live_subscribe_dialog_btn_close);
        this.ku = (TextView) this.DK.findViewById(R.id.ksad_live_subscribe_dialog_title);
        this.ir = (ImageView) this.DK.findViewById(R.id.ksad_live_subscribe_dialog_icon);
        this.DN = (TextView) this.DK.findViewById(R.id.ksad_live_subscribe_dialog_content_txt);
        this.DM = (TextView) this.DK.findViewById(R.id.ksad_live_subscribe_dialog_content);
        this.Dx = this.DK.findViewById(R.id.ksad_live_subscribe_dialog_btn_continue);
        this.DP = this.DK.findViewById(R.id.ksad_live_subscribe_dialog_btn_deny);
        this.DO = (TextView) this.DK.findViewById(R.id.ksad_live_subscribe_dialog_vide_detail);
        if (z) {
            this.DL.setVisibility(8);
        }
        this.DL.setOnClickListener(this);
        this.Dx.setOnClickListener(this);
        this.DP.setOnClickListener(this);
        this.DO.setOnClickListener(this);
    }

    public final void a(h.c cVar) {
        KSImageLoader.loadCircleIcon(this.ir, cVar.hv(), this.DK.getContext().getResources().getDrawable(R.drawable.ksad_ic_default_user_avatar));
        String title = cVar.getTitle();
        if (this.ku != null && title != null) {
            SpannableString spannableString = new SpannableString(title);
            int color = hW().getResources().getColor(R.color.ksad_reward_main_color);
            spannableString.setSpan(new ForegroundColorSpan(color), 2, 4, 18);
            ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(color);
            int length = title.length();
            spannableString.setSpan(foregroundColorSpan, length - 2, length, 18);
            this.ku.setText(spannableString);
        }
        this.DM.setText(cVar.hw());
        this.DN.setText(cVar.hx());
        this.DO.setText(String.format("%s", cVar.tu));
    }

    @Override // com.kwad.components.ad.reward.n.d
    public final ViewGroup hW() {
        return this.DK;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        h.a aVar;
        if (view.equals(this.DL)) {
            this.Du.dismiss();
            h.a aVar2 = this.tl;
            if (aVar2 != null) {
                aVar2.hq();
                return;
            }
            return;
        }
        if (view.equals(this.Dx)) {
            this.Du.dismiss();
            h.a aVar3 = this.tl;
            if (aVar3 != null) {
                aVar3.hq();
                return;
            }
            return;
        }
        if (!view.equals(this.DP)) {
            if (!view.equals(this.DO) || (aVar = this.tl) == null) {
                return;
            }
            aVar.h(131, 2);
            return;
        }
        this.Du.dismiss();
        h.a aVar4 = this.tl;
        if (aVar4 != null) {
            aVar4.H(false);
        }
    }
}
