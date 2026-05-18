package com.kwad.components.ad.feed.widget;

import android.content.Context;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.kwad.components.ad.widget.DownloadProgressView;
import com.kwad.components.core.e.d.a;
import com.kwad.components.core.widget.KsLogoView;
import com.kwad.components.model.FeedType;
import com.kwad.sdk.R;
import com.kwad.sdk.core.imageloader.KSImageLoader;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdResultData;
import com.kwad.sdk.utils.bi;
import com.kwad.sdk.widget.RatioFrameLayout;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public abstract class b extends a implements View.OnClickListener, com.kwad.sdk.widget.d {
    protected TextView el;
    protected ImageView gD;
    protected TextView gK;
    protected TextView hI;
    protected ImageView hJ;
    protected ImageView hK;
    protected RatioFrameLayout hL;
    protected TextView hM;
    protected TextView hN;
    protected View hO;
    protected DownloadProgressView hP;
    protected boolean hQ;
    protected int hR;
    protected com.kwad.components.core.e.d.d mApkDownloadHelper;
    protected KsLogoView mLogoView;

    public b(@NonNull Context context) {
        super(context);
        this.hQ = true;
        this.hR = 8;
    }

    private void cm() {
        this.hN = (TextView) findViewById(R.id.ksad_h5_desc);
        this.gK = (TextView) findViewById(R.id.ksad_h5_open_btn);
        this.hO = findViewById(R.id.ksad_h5_open_cover);
        this.hN.setText(com.kwad.components.ad.feed.f.l(this.mAdTemplate));
        this.gK.setText(com.kwad.sdk.core.response.b.a.aI(this.mAdInfo));
        this.hO.setOnClickListener(this);
        this.hN.setOnClickListener(this);
        this.gK.setOnClickListener(this);
        new com.kwad.sdk.widget.h(getContext(), this.hO, this);
        new com.kwad.sdk.widget.h(getContext(), this.hN, this);
        new com.kwad.sdk.widget.h(getContext(), this.gK, this);
    }

    private void cn() {
        this.gD = (ImageView) findViewById(R.id.ksad_app_icon);
        this.el = (TextView) findViewById(R.id.ksad_app_title);
        TextView textView = (TextView) findViewById(R.id.ksad_app_desc);
        this.hM = textView;
        com.kwad.sdk.c.a.a.a(this, this.gD, this.el, textView);
        new com.kwad.sdk.widget.h(getContext(), this.gD, this);
        new com.kwad.sdk.widget.h(getContext(), this.el, this);
        new com.kwad.sdk.widget.h(getContext(), this.hM, this);
        if (co()) {
            this.el.setText(com.kwad.sdk.core.response.b.a.cq(this.mAdInfo));
        } else {
            this.el.setText(com.kwad.sdk.core.response.b.a.az(this.mAdInfo));
        }
        this.gD.setImageResource(R.drawable.ksad_default_app_icon);
        KSImageLoader.loadAppIcon(this.gD, com.kwad.sdk.core.response.b.a.ct(this.mAdInfo), this.mAdTemplate, this.hR);
        this.hM.setText(com.kwad.components.ad.feed.f.l(this.mAdTemplate));
        if (this.hQ) {
            ck();
        }
    }

    private boolean co() {
        if (FeedType.isNewVerticalType(com.kwad.sdk.core.response.b.e.fh(this.mAdTemplate))) {
            return com.kwad.sdk.core.response.b.e.fi(this.mAdTemplate) == FeedType.FeedDefaultType.FEED_VERTICAL_NOVEL_DEFAULT.getDefaultType() || com.kwad.sdk.core.response.b.e.fi(this.mAdTemplate) == FeedType.FeedDefaultType.FEED_VERTICAL_BISERIAL_DEFAULT.getDefaultType();
        }
        return false;
    }

    private void cp() {
        this.hP.aw(this.mAdTemplate);
        this.hP.setOnClickListener(this);
        com.kwad.components.core.e.d.d dVar = new com.kwad.components.core.e.d.d(this.mAdTemplate, null, this.hP.getAppDownloadListener());
        this.mApkDownloadHelper = dVar;
        dVar.d(this.hP.getAppDownloadListener());
        this.mApkDownloadHelper.setOnShowListener(this);
        this.mApkDownloadHelper.setOnDismissListener(this);
        new com.kwad.sdk.widget.h(getContext(), this.hP, this);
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

    @Override // com.kwad.components.core.widget.b
    public void bw() {
        this.hI = (TextView) findViewById(R.id.ksad_ad_desc);
        RatioFrameLayout ratioFrameLayout = (RatioFrameLayout) findViewById(R.id.ksad_image_container);
        this.hL = ratioFrameLayout;
        ratioFrameLayout.setRatio(0.5600000023841858d);
        this.hJ = (ImageView) findViewById(R.id.ksad_ad_image);
        this.hK = (ImageView) findViewById(R.id.ksad_ad_dislike);
        this.mLogoView = (KsLogoView) findViewById(R.id.ksad_ad_dislike_logo);
        this.hP = (DownloadProgressView) findViewById(R.id.ksad_app_download_btn);
    }

    public void cl() {
        this.hJ.post(new bi() { // from class: com.kwad.components.ad.feed.widget.b.1
            @Override // com.kwad.sdk.utils.bi
            public final void doTask() {
                AdInfo eM = com.kwad.sdk.core.response.b.e.eM(b.this.mAdTemplate);
                if (com.kwad.sdk.core.response.b.a.aY(eM).height > com.kwad.sdk.core.response.b.a.aY(eM).width) {
                    ViewGroup.LayoutParams layoutParams = b.this.hL.getLayoutParams();
                    layoutParams.width = b.this.getWidth() / 2;
                    b.this.hL.setRatio(1.7857142686843872d);
                    b.this.hL.setLayoutParams(layoutParams);
                }
                List<String> be = com.kwad.sdk.core.response.b.a.be(b.this.mAdInfo);
                if (be.size() <= 0) {
                    com.kwad.sdk.core.d.c.e("BaseFeedTextImageView", "getImageUrlList size less than one");
                    return;
                }
                b.this.hB = SystemClock.elapsedRealtime();
                KSImageLoader.loadFeeImage(b.this.hJ, be.get(0), b.this.mAdTemplate, b.this.hG);
            }
        });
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
        super.d((b) adResultData);
        this.hI.setText(com.kwad.components.ad.feed.f.l(this.mAdTemplate));
        this.mLogoView.bh(this.mAdTemplate);
        cl();
        if (com.kwad.sdk.core.response.b.a.aJ(this.mAdInfo)) {
            findViewById(R.id.ksad_ad_download_container).setVisibility(0);
            findViewById(R.id.ksad_ad_h5_container).setVisibility(8);
            cn();
            cp();
        } else {
            findViewById(R.id.ksad_ad_h5_container).setVisibility(0);
            findViewById(R.id.ksad_ad_download_container).setVisibility(8);
            if (co()) {
                cn();
            }
            cm();
        }
        com.kwad.sdk.c.a.a.a(this, this.hI, this.hJ, this.hK);
        new com.kwad.sdk.widget.h(getContext(), this.hI, this);
        new com.kwad.sdk.widget.h(getContext(), this.hJ, this);
        new com.kwad.sdk.widget.h(getContext(), this.hK, this);
        setOnClickListener(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        b(view, view == this.hI ? 25 : view == this.hJ ? 100 : (view == this.hP || view == this.gK || view == this.hO) ? 1 : view == this.gD ? 13 : view == this.el ? 14 : (view == this.hM || view == this.hN) ? 101 : 35);
    }

    public void setRadiusDp(int i) {
        this.hR = i;
    }

    public void setmIsShowComplianceView(boolean z) {
        this.hQ = z;
    }

    @Override // com.kwad.sdk.widget.d
    public final void b(View view) {
        if (com.kwad.sdk.core.response.b.d.eB(this.mAdTemplate)) {
            b(view, 153);
        }
    }

    @Override // com.kwad.sdk.widget.d
    public final void a(View view) {
        onClick(view);
    }

    private void b(View view, final int i) {
        if (view == this.hK) {
            zN();
        } else {
            cj();
            com.kwad.components.core.e.d.a.a(new a.C0705a(getContext()).aF(this.mAdTemplate).aB(5).aC(i).b(this.mApkDownloadHelper).aD((view == this.hP || view == this.gK || view == this.hO) ? 1 : 2).as(view == this.hP).a(new a.b() { // from class: com.kwad.components.ad.feed.widget.b.2
                @Override // com.kwad.components.core.e.d.a.b
                public final void onAdClicked() {
                    b.this.bO(i);
                }
            }));
        }
    }
}
