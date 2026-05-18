package com.kwad.components.ad.feed.widget;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.kwad.components.ad.feed.FeedDownloadActivityProxy;
import com.kwad.components.core.e.d.a;
import com.kwad.components.core.page.AdWebViewActivityProxy;
import com.kwad.components.core.widget.KsLogoView;
import com.kwad.sdk.R;
import com.kwad.sdk.core.imageloader.KSImageLoader;
import com.kwad.sdk.core.response.model.AdResultData;
import com.kwad.sdk.widget.RatioFrameLayout;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class n extends a implements View.OnClickListener, com.kwad.sdk.widget.d {
    private TextView hI;
    private ImageView hJ;
    private ImageView hK;
    private KsLogoView mLogoView;

    public n(@NonNull Context context) {
        super(context);
    }

    @Override // com.kwad.sdk.widget.d
    public final void a(View view) {
        onClick(view);
    }

    @Override // com.kwad.sdk.widget.d
    public final void b(View view) {
        if (com.kwad.sdk.core.response.b.d.eB(this.mAdTemplate)) {
            d(view, 153);
        }
    }

    @Override // com.kwad.components.core.widget.b
    public final void bw() {
        ((RatioFrameLayout) findViewById(R.id.ksad_container)).setRatio(0.5600000023841858d);
        this.hI = (TextView) findViewById(R.id.ksad_ad_desc);
        this.hJ = (ImageView) findViewById(R.id.ksad_ad_image);
        this.hK = (ImageView) findViewById(R.id.ksad_ad_dislike);
        this.mLogoView = (KsLogoView) findViewById(R.id.ksad_feed_logo);
    }

    @Override // com.kwad.components.core.widget.b
    public final void d(@NonNull AdResultData adResultData) {
        super.d((n) adResultData);
        this.hI.setText(com.kwad.components.ad.feed.f.l(this.mAdTemplate));
        List<String> be = com.kwad.sdk.core.response.b.a.be(this.mAdInfo);
        this.mLogoView.bh(this.mAdTemplate);
        if (be.size() > 0) {
            KSImageLoader.loadFeeImage(this.hJ, be.get(0), this.mAdTemplate);
        } else {
            com.kwad.sdk.core.d.c.e("FeedTextImmerseImageView", "getImageUrlList size less than one");
        }
        com.kwad.sdk.c.a.a.a(this, this.hI, this.hJ, this.hK);
        new com.kwad.sdk.widget.h(getContext(), this.hI, this);
        new com.kwad.sdk.widget.h(getContext(), this.hJ, this);
        new com.kwad.sdk.widget.h(getContext(), this.hK, this);
        setOnClickListener(this);
        if (com.kwad.sdk.core.response.b.a.aJ(this.mAdInfo)) {
            ck();
        }
    }

    @Override // com.kwad.components.core.widget.b
    public final int getLayoutId() {
        return R.layout.ksad_feed_text_immerse_image;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        d(view, view == this.hI ? 25 : view == this.hJ ? 100 : 35);
    }

    private void d(View view, int i) {
        if (view == this.hK) {
            zN();
            return;
        }
        if (com.kwad.components.core.e.d.e.a(new a.C0705a(getContext()).aF(this.mAdTemplate), 1) == 1) {
            bO(i);
        } else if (com.kwad.sdk.core.response.b.a.aJ(this.mAdInfo)) {
            bO(i);
            FeedDownloadActivityProxy.launch(this.mContext, this.mAdTemplate, this.auN);
        } else {
            bO(i);
            AdWebViewActivityProxy.launch(getContext(), this.mAdTemplate);
        }
    }
}
