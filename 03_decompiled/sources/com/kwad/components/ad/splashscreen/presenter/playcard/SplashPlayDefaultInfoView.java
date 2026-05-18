package com.kwad.components.ad.splashscreen.presenter.playcard;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.kwad.components.core.widget.KSCornerImageView;
import com.kwad.sdk.R;
import com.kwad.sdk.core.imageloader.KSImageLoader;
import com.kwad.sdk.core.response.b.e;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.utils.am;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class SplashPlayDefaultInfoView extends FrameLayout {
    private KSCornerImageView JT;
    private ImageView JU;
    private TextView JV;
    private TextView fC;
    private TextView ku;

    public SplashPlayDefaultInfoView(@NonNull Context context) {
        super(context);
        nv();
    }

    private void nv() {
        View.inflate(getContext(), R.layout.ksad_play_card_default_info, this);
        this.JT = (KSCornerImageView) findViewById(R.id.ksad_splash_default_icon);
        this.ku = (TextView) findViewById(R.id.ksad_splash_default_title);
        this.JU = (ImageView) findViewById(R.id.ksad_splash_default_img);
        this.fC = (TextView) findViewById(R.id.ksad_splash_default_desc);
        this.JV = (TextView) findViewById(R.id.ksad_splash_default_tips);
    }

    public final void a(AdTemplate adTemplate, float f) {
        AdInfo eM = e.eM(adTemplate);
        a(com.kwad.sdk.core.response.b.a.dt(eM) ? c.c(f) : c.nt());
        this.JT.setRadius(com.kwad.sdk.c.a.a.a(getContext(), r5.nu()));
        KSImageLoader.loadImage(this.JT, com.kwad.sdk.core.response.b.a.ct(eM), adTemplate);
        this.ku.setText(com.kwad.sdk.core.response.b.a.cq(eM));
        if (TextUtils.isEmpty(com.kwad.sdk.core.response.b.a.ay(eM))) {
            this.fC.setVisibility(8);
        } else {
            this.fC.setText(com.kwad.sdk.core.response.b.a.ay(eM));
        }
    }

    public SplashPlayDefaultInfoView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        nv();
    }

    public SplashPlayDefaultInfoView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        nv();
    }

    @RequiresApi(api = 21)
    public SplashPlayDefaultInfoView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        nv();
    }

    private void a(c cVar) {
        am.a(this, cVar.W(getContext()));
        am.a(this.JT, cVar.X(getContext()));
        am.a(this.ku, cVar.Y(getContext()));
        am.a(this.JU, cVar.Z(getContext()));
        am.a(this.fC, cVar.aa(getContext()));
        am.a(this.JV, cVar.ab(getContext()));
        this.ku.setTextSize(0, cVar.ac(getContext()));
        this.fC.setTextSize(0, cVar.ad(getContext()));
        this.JV.setTextSize(0, cVar.ae(getContext()));
    }
}
