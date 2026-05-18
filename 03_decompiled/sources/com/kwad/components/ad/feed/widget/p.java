package com.kwad.components.ad.feed.widget;

import android.content.Context;
import android.os.SystemClock;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.kwad.components.ad.widget.DownloadProgressView;
import com.kwad.components.core.e.d.a;
import com.kwad.components.core.widget.KsLogoView;
import com.kwad.sdk.R;
import com.kwad.sdk.core.imageloader.KSImageLoader;
import com.kwad.sdk.core.page.widget.RoundAngleImageView;
import com.kwad.sdk.core.response.model.AdResultData;
import com.kwad.sdk.widget.RatioFrameLayout;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class p extends a implements View.OnClickListener, com.kwad.sdk.widget.d {
    private TextView hI;
    private ImageView hK;
    private DownloadProgressView hP;
    private RoundAngleImageView iy;
    private com.kwad.components.core.e.d.d mApkDownloadHelper;
    private KsLogoView mLogoView;

    public p(@NonNull Context context) {
        super(context);
    }

    private void cn() {
        this.mLogoView.bh(this.mAdTemplate);
        this.hP.aw(this.mAdTemplate);
        this.hP.setOnClickListener(this);
        new com.kwad.sdk.widget.h(getContext(), this.hP, this);
        if (com.kwad.sdk.core.response.b.a.aJ(this.mAdInfo)) {
            com.kwad.components.core.e.d.d dVar = new com.kwad.components.core.e.d.d(this.mAdTemplate, null, this.hP.getAppDownloadListener());
            this.mApkDownloadHelper = dVar;
            dVar.d(this.hP.getAppDownloadListener());
            this.mApkDownloadHelper.setOnShowListener(this);
            this.mApkDownloadHelper.setOnDismissListener(this);
            ck();
        }
    }

    @Override // com.kwad.components.core.widget.b, com.kwad.sdk.widget.KSFrameLayout
    public final void ac() {
        DownloadProgressView downloadProgressView;
        super.ac();
        com.kwad.components.core.e.d.d dVar = this.mApkDownloadHelper;
        if (dVar == null || (downloadProgressView = this.hP) == null) {
            return;
        }
        dVar.b(downloadProgressView.getAppDownloadListener());
    }

    @Override // com.kwad.sdk.widget.d
    public final void b(View view) {
        if (com.kwad.sdk.core.response.b.d.eB(this.mAdTemplate)) {
            d(view, 153);
        }
    }

    @Override // com.kwad.components.core.widget.b
    public final void bw() {
        this.hI = (TextView) findViewById(R.id.ksad_ad_desc);
        ((RatioFrameLayout) findViewById(R.id.ksad_image_container)).setRatio(0.6600000262260437d);
        RoundAngleImageView roundAngleImageView = (RoundAngleImageView) findViewById(R.id.ksad_ad_image);
        this.iy = roundAngleImageView;
        roundAngleImageView.setRadius(com.kwad.sdk.c.a.a.a(getContext(), 3.0f));
        this.hK = (ImageView) findViewById(R.id.ksad_ad_dislike);
        this.hP = (DownloadProgressView) findViewById(R.id.ksad_app_download_btn);
        this.mLogoView = (KsLogoView) findViewById(R.id.ksad_feed_logo);
    }

    @Override // com.kwad.components.core.widget.b
    public final void cq() {
        super.cq();
        com.kwad.components.core.e.d.d dVar = this.mApkDownloadHelper;
        if (dVar != null) {
            dVar.c(this.hP.getAppDownloadListener());
        }
    }

    @Override // com.kwad.components.core.widget.b
    public final void d(@NonNull AdResultData adResultData) {
        super.d((p) adResultData);
        this.hI.setText(com.kwad.components.ad.feed.f.l(this.mAdTemplate));
        List<String> be = com.kwad.sdk.core.response.b.a.be(this.mAdInfo);
        if (be.size() > 0) {
            this.hB = SystemClock.elapsedRealtime();
            KSImageLoader.loadFeeImage(this.iy, be.get(0), this.mAdTemplate, this.hG);
        } else {
            com.kwad.sdk.core.d.c.e("FeedTextRightImageView", "getImageUrlList size less than one");
        }
        cn();
        com.kwad.sdk.c.a.a.a(this, this.hI, this.iy, this.hP, this.hK);
        new com.kwad.sdk.widget.h(getContext(), this.hI, this);
        new com.kwad.sdk.widget.h(getContext(), this.iy, this);
        new com.kwad.sdk.widget.h(getContext(), this.hP, this);
        new com.kwad.sdk.widget.h(getContext(), this.hK, this);
        setOnClickListener(this);
    }

    @Override // com.kwad.components.core.widget.b
    public final int getLayoutId() {
        return R.layout.ksad_feed_text_right_image;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        d(view, view == this.hI ? 25 : view == this.iy ? 100 : view == this.hP ? 1 : 35);
    }

    @Override // com.kwad.sdk.widget.d
    public final void a(View view) {
        onClick(view);
    }

    private void d(View view, final int i) {
        if (view == this.hK) {
            zN();
        } else {
            com.kwad.components.core.e.d.a.a(new a.C0705a(getContext()).aF(this.mAdTemplate).aB(5).aC(i).b(this.mApkDownloadHelper).aD(view == this.hP ? 1 : 2).as(view == this.hP).a(new a.b() { // from class: com.kwad.components.ad.feed.widget.p.1
                @Override // com.kwad.components.core.e.d.a.b
                public final void onAdClicked() {
                    p.this.bO(i);
                }
            }));
        }
    }
}
