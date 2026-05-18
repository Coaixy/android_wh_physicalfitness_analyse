package com.kwad.components.ad.interstitial.h;

import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.kwad.components.core.proxy.j;
import com.kwad.components.core.widget.KSCornerImageView;
import com.kwad.sdk.R;
import com.kwad.sdk.core.imageloader.KSImageLoader;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class b extends j implements View.OnClickListener {
    private static boolean ob;
    private TextView fC;
    private TextView ku;
    private AdTemplate mAdTemplate;
    private com.kwad.components.ad.interstitial.f.c mp;
    private KSCornerImageView nX;
    private TextView nY;
    private TextView nZ;
    private TextView oa;

    public static void f(com.kwad.components.ad.interstitial.f.c cVar) {
        if (ob) {
            return;
        }
        ob = true;
        b bVar = new b();
        Bundle bundle = new Bundle();
        bundle.putString("KEY_TEMPLATE", cVar.mAdTemplate.toJson().toString());
        bVar.setArguments(bundle);
        bVar.g(cVar);
        bVar.show(cVar.lc.getOwnerActivity().getFragmentManager(), "interstitialCloseDialog");
    }

    private void g(com.kwad.components.ad.interstitial.f.c cVar) {
        this.mp = cVar;
    }

    private void initData() {
        AdInfo eM = com.kwad.sdk.core.response.b.e.eM(this.mAdTemplate);
        KSImageLoader.loadAppIcon(this.nX, com.kwad.sdk.core.response.b.a.ct(eM), this.mAdTemplate, 12);
        this.ku.setText(com.kwad.sdk.core.response.b.a.cq(eM));
        this.fC.setText(com.kwad.sdk.core.response.b.a.ay(eM));
        if (com.kwad.sdk.core.response.b.a.cI(this.mAdTemplate)) {
            this.nY.setText(com.kwad.sdk.core.response.b.a.aI(eM));
        }
    }

    private void j(View view) {
        this.nX = (KSCornerImageView) view.findViewById(R.id.ksad_interstitial_intercept_app_icon);
        this.ku = (TextView) view.findViewById(R.id.ksad_interstitial_intercept_app_title);
        this.fC = (TextView) view.findViewById(R.id.ksad_interstitial_intercept_dialog_desc);
        this.nY = (TextView) view.findViewById(R.id.ksad_interstitial_intercept_dialog_detail);
        this.nZ = (TextView) view.findViewById(R.id.ksad_interstitial_intercept_dialog_btn_continue);
        TextView textView = (TextView) view.findViewById(R.id.ksad_interstitial_intercept_dialog_btn_deny);
        this.oa = textView;
        com.kwad.sdk.c.a.a.a(this, this.nX, this.ku, this.fC, this.nY, this.nZ, textView);
    }

    @Override // com.kwad.components.core.proxy.j
    public final View a(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup) {
        String string = getArguments().getString("KEY_TEMPLATE");
        try {
            AdTemplate adTemplate = new AdTemplate();
            this.mAdTemplate = adTemplate;
            adTemplate.parseJson(new JSONObject(string));
        } catch (JSONException e) {
            e.printStackTrace();
        }
        View inflate = layoutInflater.inflate(R.layout.ksad_interstitial_exit_intercept_dialog, viewGroup);
        j(inflate);
        initData();
        return inflate;
    }

    @Override // android.app.DialogFragment, android.app.Fragment
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        Window window = getDialog().getWindow();
        if (window == null) {
            return;
        }
        getDialog().setCanceledOnTouchOutside(false);
        window.setLayout(-1, -1);
        getDialog().getWindow().setBackgroundDrawable(new ColorDrawable(0));
        setCancelable(false);
        com.kwad.components.ad.interstitial.f.c cVar = this.mp;
        if (cVar != null) {
            com.kwad.sdk.core.adlog.c.d(cVar.mAdTemplate, new JSONObject(), new com.kwad.sdk.core.adlog.c.b().dU(149).dZ(9));
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (this.mp != null) {
            if (view.equals(this.nX)) {
                com.kwad.components.ad.interstitial.f.c cVar = this.mp;
                cVar.a(cVar.lc.getContext(), 127, 2, 9);
            } else if (view.equals(this.ku)) {
                com.kwad.components.ad.interstitial.f.c cVar2 = this.mp;
                cVar2.a(cVar2.lc.getContext(), 128, 2, 9);
            } else if (view.equals(this.fC)) {
                com.kwad.components.ad.interstitial.f.c cVar3 = this.mp;
                cVar3.a(cVar3.lc.getContext(), 129, 2, 9);
            } else if (view.equals(this.nY)) {
                com.kwad.components.ad.interstitial.f.c cVar4 = this.mp;
                cVar4.a(cVar4.lc.getContext(), 131, 2, 9);
            } else if (view.equals(this.nZ)) {
                com.kwad.sdk.core.adlog.c.c(this.mp.mAdTemplate, (JSONObject) null, new com.kwad.sdk.core.adlog.c.b().dZ(9));
            } else if (view.equals(this.oa)) {
                com.kwad.components.ad.interstitial.f.c cVar5 = this.mp;
                cVar5.a(false, -1, cVar5.cx);
                this.mp.lc.dismiss();
                com.kwad.sdk.core.adlog.c.e(this.mp.mAdTemplate, null, new com.kwad.sdk.core.adlog.c.b().dU(151).dZ(9));
            }
        }
        dismiss();
        ob = false;
    }
}
