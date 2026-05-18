package com.kwad.components.ad.interstitial.f;

import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.kwad.components.ad.widget.KsPriceView;
import com.kwad.sdk.R;
import com.kwad.sdk.core.imageloader.KSImageLoader;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdProductInfo;
import com.kwad.sdk.core.response.model.AdTemplate;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class g extends com.kwad.components.ad.interstitial.f.b {
    private static int nv = 4;
    private AdInfo mAdInfo;
    private AdTemplate mAdTemplate;
    private c mp;
    private a nt = new a();
    private b nu = new b();

    public static class a {
        private ImageView nw;
        private TextView nx;
        private TextView ny;
        private KsPriceView nz;
    }

    public static class b {
        private String appIconUrl;
        private String nA;
        private CharSequence nB;
        private String nC;
        private String nD;
        private String price;

        public final void a(CharSequence charSequence) {
            this.nB = charSequence;
        }

        public final String eB() {
            return this.nA;
        }

        public final CharSequence eC() {
            return this.nB;
        }

        public final String eD() {
            return this.nC;
        }

        public final String eE() {
            return this.nD;
        }

        public final String getAppIconUrl() {
            return this.appIconUrl;
        }

        public final String getPrice() {
            return this.price;
        }

        public final void setPrice(String str) {
            this.price = str;
        }

        public final void w(String str) {
            this.appIconUrl = str;
        }

        public final void x(String str) {
            this.nA = str;
        }

        public final void y(String str) {
            this.nC = str;
        }

        public final void z(String str) {
            this.nD = str;
        }
    }

    private void a(a aVar, b bVar, AdInfo adInfo, AdTemplate adTemplate) {
        ImageView imageView = aVar.nw;
        if (TextUtils.isEmpty(bVar.getAppIconUrl())) {
            imageView.setVisibility(8);
        } else {
            imageView.setVisibility(0);
            if (com.kwad.sdk.core.response.b.a.cm(adInfo) == 2) {
                KSImageLoader.loadCircleIcon(imageView, bVar.getAppIconUrl(), getContext().getResources().getDrawable(R.drawable.ksad_default_app_icon));
            } else {
                imageView.setImageResource(R.drawable.ksad_default_app_icon);
                KSImageLoader.loadWithRadius(imageView, bVar.getAppIconUrl(), adTemplate, nv);
            }
        }
        aVar.nx.setText(bVar.eB());
        if (com.kwad.components.ad.interstitial.b.b.dP() && com.kwad.sdk.core.response.b.a.cm(adInfo) == 3) {
            aVar.nz.d(bVar.getPrice(), bVar.eD(), true);
            aVar.nz.setVisibility(0);
            aVar.ny.setVisibility(8);
            eA();
        } else {
            aVar.ny.setText(bVar.eC());
        }
        this.mp.mq.f(bVar.eE(), 0);
    }

    private void d(AdInfo adInfo) {
        if (com.kwad.sdk.core.response.b.a.cm(adInfo) == 2) {
            this.nu.w(com.kwad.sdk.core.response.b.a.cT(adInfo));
            this.nu.x(com.kwad.sdk.core.response.b.a.cs(adInfo));
            CharSequence b2 = com.kwad.sdk.core.response.b.a.b(adInfo, com.kwad.components.core.widget.e.avR);
            if (TextUtils.isEmpty(b2)) {
                b2 = com.kwad.sdk.core.response.b.a.cS(adInfo);
            }
            this.nu.a(b2);
            if (com.kwad.sdk.core.response.b.a.cP(adInfo)) {
                this.nu.z(com.kwad.components.ad.e.b.aC());
                return;
            } else {
                this.nu.z(com.kwad.components.ad.e.b.aF());
                return;
            }
        }
        if (com.kwad.components.ad.interstitial.b.b.dP() && com.kwad.sdk.core.response.b.a.cm(adInfo) == 3) {
            AdProductInfo da = com.kwad.sdk.core.response.b.a.da(adInfo);
            this.nu.w(da.icon);
            this.nu.x(da.name);
            this.nu.y(da.originPrice);
            this.nu.setPrice(da.price);
            this.nu.z(com.kwad.components.ad.e.b.aD());
            return;
        }
        if (com.kwad.sdk.core.response.b.a.aJ(adInfo)) {
            this.nu.w(com.kwad.sdk.core.response.b.a.ct(adInfo));
            if (!TextUtils.isEmpty(com.kwad.sdk.core.response.b.a.az(adInfo))) {
                this.nu.x(com.kwad.sdk.core.response.b.a.az(adInfo));
            } else if (TextUtils.isEmpty(adInfo.advertiserInfo.adAuthorText)) {
                this.nu.x(getContext().getString(R.string.ksad_ad_default_username_normal));
            } else {
                this.nu.x(adInfo.advertiserInfo.adAuthorText);
            }
            this.nu.a(com.kwad.sdk.core.response.b.a.ay(adInfo));
            this.nu.z(com.kwad.sdk.core.response.b.a.aI(adInfo));
            return;
        }
        this.nu.w(com.kwad.sdk.core.response.b.a.ct(adInfo));
        if (!TextUtils.isEmpty(com.kwad.sdk.core.response.b.a.aB(adInfo))) {
            this.nu.x(com.kwad.sdk.core.response.b.a.aB(adInfo));
        } else if (TextUtils.isEmpty(adInfo.advertiserInfo.adAuthorText)) {
            this.nu.x(getContext().getString(R.string.ksad_ad_default_username_normal));
        } else {
            this.nu.x(adInfo.advertiserInfo.adAuthorText);
        }
        this.nu.a(com.kwad.sdk.core.response.b.a.ay(adInfo));
        this.nu.z(com.kwad.sdk.core.response.b.a.aI(adInfo));
    }

    private void eA() {
        View findViewById = this.mp.mq.findViewById(R.id.ksad_ad_desc_layout);
        View findViewById2 = this.mp.mq.findViewById(R.id.ksad_space);
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) findViewById.getLayoutParams();
        layoutParams.weight = 2.68f;
        findViewById.setLayoutParams(layoutParams);
        findViewById2.setVisibility(8);
    }

    @Override // com.kwad.components.ad.interstitial.f.b, com.kwad.sdk.mvp.Presenter
    public final void at() {
        super.at();
        c cVar = (c) Sr();
        this.mp = cVar;
        AdTemplate adTemplate = cVar.mAdTemplate;
        this.mAdTemplate = adTemplate;
        this.mAdInfo = com.kwad.sdk.core.response.b.e.eM(adTemplate);
        this.nt.nw = (ImageView) this.mp.mq.findViewById(R.id.ksad_app_icon);
        this.nt.nx = (TextView) this.mp.mq.findViewById(R.id.ksad_app_title);
        this.nt.ny = (TextView) this.mp.mq.findViewById(R.id.ksad_app_desc);
        this.nt.nz = (KsPriceView) this.mp.mq.findViewById(R.id.ksad_product_price);
        d(this.mAdInfo);
        a(this.nt, this.nu, this.mAdInfo, this.mAdTemplate);
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onCreate() {
        super.onCreate();
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onUnbind() {
        super.onUnbind();
    }
}
