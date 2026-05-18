package com.kwad.components.ad.interstitial.h;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwad.components.core.page.widget.TextProgressBar;
import com.kwad.components.core.widget.KsLogoView;
import com.kwad.sdk.R;
import com.kwad.sdk.core.imageloader.KSImageLoader;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdProductInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.utils.as;
import com.kwad.sdk.utils.br;
import com.kwad.sdk.widget.KSFrameLayout;
import com.kwad.sdk.widget.h;
import com.kwad.sdk.wrapper.m;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class d extends KSFrameLayout implements com.kwad.sdk.widget.d {
    private KSFrameLayout fJ;
    private ImageView gD;
    private TextView hM;
    private ImageView hU;
    private AdTemplate mAdTemplate;
    private KsLogoView mLogoView;
    private KSFrameLayout mU;
    private String og;

    @Nullable
    private View oh;
    private ImageView oi;
    private TextProgressBar oj;
    private ViewGroup ok;
    private ViewGroup ol;
    private ImageView om;
    private View on;
    private View oo;
    private TextView op;
    private ImageView oq;
    private TextView or;
    private TextView os;
    private TextView ot;
    private TextProgressBar ou;
    private TextView ov;
    private e ow;
    private final a ox;
    private boolean oy;

    public static class a {
        private boolean oA = false;
        private boolean oB = false;
        private int oC = 0;
        private boolean oD = true;

        public final void R(int i) {
            this.oC = i;
        }

        public final int fm() {
            return this.oC;
        }

        public final boolean fn() {
            return this.oD;
        }

        public final void w(boolean z) {
            this.oA = z;
        }

        public final void x(boolean z) {
            this.oB = z;
        }

        public final void y(boolean z) {
            this.oD = z;
        }
    }

    public d(@NonNull Context context, a aVar) {
        super(context);
        this.og = "%s秒后进入试玩页";
        this.oy = false;
        this.ox = aVar;
        m.inflate(context, aVar.fn() ? R.layout.ksad_interstitial_native_above : R.layout.ksad_interstitial_native, this);
        t(aVar.oA);
    }

    private void e(View view, int i) {
        com.kwad.sdk.c.a.a.c(view, 0, com.kwad.sdk.c.a.a.a(getContext(), i), 0, 0);
    }

    private void fg() {
        a(this.oq, 40, 40);
        a(this.ou, 130, 30);
        this.os.setTextSize(14.0f);
        e(this.ou, 11);
        e(this.os, 7);
        e(this.ot, 7);
    }

    private void t(boolean z) {
        setClickable(true);
        this.mU = (KSFrameLayout) findViewById(R.id.ksad_interstitial_native_container);
        this.fJ = (KSFrameLayout) findViewById(R.id.ksad_interstitial_native_video_container);
        this.oh = findViewById(R.id.ksad_interstitial_full_bg);
        this.oi = (ImageView) findViewById(R.id.ksad_interstitial_tail_frame);
        this.hU = (ImageView) findViewById(R.id.ksad_video_first_frame_container);
        this.mLogoView = (KsLogoView) findViewById(R.id.ksad_ad_interstitial_logo);
        this.ok = (ViewGroup) findViewById(R.id.ksad_interstitial_playing);
        this.ol = (ViewGroup) findViewById(R.id.ksad_interstitial_play_end);
        this.oj = (TextProgressBar) findViewById(R.id.ksad_interstitial_download_btn);
        this.on = findViewById(R.id.ksad_interstitial_close_outer);
        TextProgressBar textProgressBar = this.oj;
        if (textProgressBar != null) {
            textProgressBar.setTextDimen(com.kwad.sdk.c.a.a.a(getContext(), 10.0f));
            this.oj.setTextColor(-1);
        }
        this.om = (ImageView) findViewById(R.id.ksad_interstitial_mute);
        this.op = (TextView) findViewById(R.id.ksad_interstitial_count_down);
        this.oq = (ImageView) findViewById(R.id.ksad_interstitial_logo);
        this.os = (TextView) findViewById(R.id.ksad_interstitial_name);
        this.ot = (TextView) findViewById(R.id.ksad_interstitial_desc);
        this.ou = (TextProgressBar) findViewById(R.id.ksad_app_download_btn);
        this.oo = findViewById(R.id.ksad_ad_download_container);
        this.gD = (ImageView) findViewById(R.id.ksad_app_icon);
        this.or = (TextView) findViewById(R.id.ksad_app_title);
        this.hM = (TextView) findViewById(R.id.ksad_app_desc);
        new h(this, this);
        new h(this.hU, this);
        new h(this.oj, this);
        new h(this.ou, this);
        new h(this.on, this);
        new h(this.ol, this);
        new h(this.op, this);
        new h(this.oo, this);
        new h(this.gD, this);
        new h(this.or, this);
        new h(this.hM, this);
        new h(this.oq, this);
        new h(this.os, this);
        new h(this.ot, this);
        this.om.setOnClickListener(new View.OnClickListener() { // from class: com.kwad.components.ad.interstitial.h.d.1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                d.this.om.setSelected(!d.this.om.isSelected());
                if (d.this.ow != null) {
                    d.this.ow.p(d.this.om.isSelected());
                }
            }
        });
        this.ov = (TextView) findViewById(R.id.ksad_interstitial_playable_timer);
        a(this.fJ, z);
        if (as.isOrientationPortrait()) {
            return;
        }
        fg();
    }

    public final void A(String str) {
        TextView textView = this.op;
        if (textView == null) {
            return;
        }
        if (str != null) {
            textView.setText(str);
        }
        if (!this.ox.oB || this.oy || this.op.getVisibility() == 0) {
            return;
        }
        this.op.setVisibility(0);
    }

    public final void H(AdTemplate adTemplate) {
        this.mLogoView.bh(adTemplate);
    }

    public final void c(String str, AdTemplate adTemplate) {
        if (br.isNullString(str)) {
            return;
        }
        this.hU.setImageDrawable(null);
        KSImageLoader.loadImage(this.hU, str, adTemplate);
    }

    public final void d(boolean z, boolean z2) {
        ImageView imageView = this.hU;
        if (imageView != null) {
            imageView.setVisibility(z ? 0 : 8);
            this.hU.setClickable(z2);
        }
    }

    public final void f(String str, int i) {
        TextProgressBar textProgressBar = this.oj;
        if (textProgressBar != null) {
            textProgressBar.e(str, 0);
        }
        TextProgressBar textProgressBar2 = this.ou;
        if (textProgressBar2 != null) {
            textProgressBar2.e(str, 0);
        }
    }

    public final void fh() {
        TextView textView = this.op;
        if (textView != null) {
            textView.setVisibility(8);
            this.oy = true;
        }
    }

    public final void fi() {
        View view = this.on;
        if (view != null) {
            view.setVisibility(8);
        }
    }

    public final void fj() {
        u(false);
        this.ol.setVisibility(0);
        this.oi.setVisibility(0);
    }

    public final void fk() {
        this.ol.setVisibility(8);
        this.oi.setVisibility(8);
        u(true);
    }

    public final boolean fl() {
        ViewGroup viewGroup = this.ol;
        return viewGroup != null && viewGroup.getVisibility() == 0;
    }

    @Nullable
    public final View getBlurBgView() {
        return this.oh;
    }

    public final ImageView getTailFrameView() {
        return this.oi;
    }

    public final void setAdTemplate(AdTemplate adTemplate) {
        this.mAdTemplate = adTemplate;
    }

    public final void setViewListener(e eVar) {
        this.ow = eVar;
    }

    public final void u(boolean z) {
        ViewGroup viewGroup = this.ok;
        if (viewGroup != null) {
            viewGroup.setVisibility(z ? 0 : 8);
        }
    }

    public final void v(boolean z) {
        ImageView imageView = this.om;
        if (imageView != null) {
            imageView.setSelected(z);
        }
    }

    private void a(KSFrameLayout kSFrameLayout, boolean z) {
        kSFrameLayout.setClickable(true);
        new h(kSFrameLayout, this);
        this.fJ.setWidthBasedRatio(!z);
    }

    public final void b(boolean z, int i) {
        TextView textView = this.ov;
        if (textView == null) {
            return;
        }
        textView.setVisibility(0);
        if (i >= 0) {
            this.ov.setText(String.format(this.og, String.valueOf(i)));
        }
    }

    private void d(View view, boolean z) {
        e eVar;
        e eVar2;
        e eVar3 = this.ow;
        if (eVar3 != null) {
            eVar3.q(z);
            this.ow.a(this.mU);
        }
        if (view.equals(this)) {
            e eVar4 = this.ow;
            if (eVar4 != null) {
                eVar4.ek();
                return;
            }
            return;
        }
        if (view.equals(this.on)) {
            if (1 != this.ox.fm() || (eVar2 = this.ow) == null) {
                return;
            }
            eVar2.ej();
            return;
        }
        if (view.equals(this.ou)) {
            e eVar5 = this.ow;
            if (eVar5 != null) {
                eVar5.el();
                return;
            }
            return;
        }
        if (view.equals(this.ol)) {
            e eVar6 = this.ow;
            if (eVar6 != null) {
                eVar6.ew();
                return;
            }
            return;
        }
        if (view.equals(this.oj)) {
            e eVar7 = this.ow;
            if (eVar7 != null) {
                eVar7.em();
                return;
            }
            return;
        }
        if (view.equals(this.oo)) {
            e eVar8 = this.ow;
            if (eVar8 != null) {
                eVar8.ep();
                return;
            }
            return;
        }
        if (view.equals(this.fJ)) {
            e eVar9 = this.ow;
            if (eVar9 != null) {
                eVar9.en();
                return;
            }
            return;
        }
        if (view.equals(this.hU)) {
            e eVar10 = this.ow;
            if (eVar10 != null) {
                eVar10.eo();
                return;
            }
            return;
        }
        if (view.equals(this.gD)) {
            e eVar11 = this.ow;
            if (eVar11 != null) {
                eVar11.eq();
                return;
            }
            return;
        }
        if (view.equals(this.or)) {
            e eVar12 = this.ow;
            if (eVar12 != null) {
                eVar12.er();
                return;
            }
            return;
        }
        if (view.equals(this.hM)) {
            e eVar13 = this.ow;
            if (eVar13 != null) {
                eVar13.es();
                return;
            }
            return;
        }
        if (view.equals(this.oq)) {
            e eVar14 = this.ow;
            if (eVar14 != null) {
                eVar14.et();
                return;
            }
            return;
        }
        if (view.equals(this.os)) {
            e eVar15 = this.ow;
            if (eVar15 != null) {
                eVar15.eu();
                return;
            }
            return;
        }
        if (!view.equals(this.ot) || (eVar = this.ow) == null) {
            return;
        }
        eVar.ev();
    }

    private void a(View view, int i, int i2) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        layoutParams.width = com.kwad.sdk.c.a.a.a(getContext(), i);
        layoutParams.height = com.kwad.sdk.c.a.a.a(getContext(), i2);
        view.setLayoutParams(layoutParams);
    }

    @Override // com.kwad.sdk.widget.d
    public final void b(View view) {
        if (com.kwad.sdk.core.response.b.d.eB(this.mAdTemplate)) {
            d(view, false);
        }
    }

    public final void f(int i, int i2) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) getLayoutParams();
        marginLayoutParams.width = i;
        marginLayoutParams.height = i2;
        setLayoutParams(marginLayoutParams);
    }

    public final void a(AdTemplate adTemplate, AdInfo adInfo) {
        this.oq.setImageResource(R.drawable.ksad_default_app_icon);
        if (com.kwad.sdk.core.response.b.a.cn(adInfo) == 2) {
            KSImageLoader.loadCircleIcon(this.oq, com.kwad.sdk.core.response.b.a.cT(adInfo), getContext().getResources().getDrawable(R.drawable.ksad_default_app_icon));
            this.os.setText(com.kwad.sdk.core.response.b.a.cs(adInfo));
            this.ot.setText(com.kwad.sdk.core.response.b.a.ay(adInfo));
            if (com.kwad.sdk.core.response.b.a.cP(adInfo)) {
                this.ou.e(com.kwad.components.ad.e.b.aC(), 0);
                return;
            } else {
                this.ou.e(com.kwad.components.ad.e.b.aF(), 0);
                return;
            }
        }
        if (com.kwad.components.ad.interstitial.b.b.dP() && com.kwad.sdk.core.response.b.a.cn(adInfo) == 3) {
            AdProductInfo da = com.kwad.sdk.core.response.b.a.da(adInfo);
            KSImageLoader.loadWithRadius(this.oq, da.icon, adTemplate, 4);
            this.os.setText(da.name);
            this.ot.setVisibility(8);
            this.ou.e(com.kwad.components.ad.e.b.aD(), 0);
            return;
        }
        if (com.kwad.sdk.core.response.b.a.aJ(adInfo)) {
            KSImageLoader.loadWithRadius(this.oq, com.kwad.sdk.core.response.b.a.ct(adInfo), adTemplate, 4);
            this.os.setText(com.kwad.sdk.core.response.b.a.az(adInfo));
            this.ot.setText(com.kwad.sdk.core.response.b.a.ay(adInfo));
            this.ou.e(com.kwad.sdk.core.response.b.a.aI(adInfo), 0);
            return;
        }
        KSImageLoader.loadWithRadius(this.oq, com.kwad.sdk.core.response.b.e.eR(adTemplate), adTemplate, 4);
        this.os.setText(com.kwad.sdk.core.response.b.a.cq(adInfo));
        this.ot.setText(com.kwad.sdk.core.response.b.a.ay(adInfo));
        this.ou.e(com.kwad.sdk.core.response.b.a.aI(adInfo), 0);
    }

    public final void a(float f, com.kwad.sdk.core.video.videoview.a aVar) {
        this.fJ.setRatio(f);
        this.fJ.addView(aVar);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) aVar.getLayoutParams();
        layoutParams.topMargin = 0;
        layoutParams.width = -1;
        layoutParams.height = -1;
        layoutParams.gravity = 17;
        aVar.setLayoutParams(layoutParams);
    }

    @Override // com.kwad.sdk.widget.d
    public final void a(View view) {
        d(view, true);
    }
}
