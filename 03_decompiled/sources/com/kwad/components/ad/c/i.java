package com.kwad.components.ad.c;

import android.content.Context;
import android.os.SystemClock;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import com.kwad.components.ad.c.b;
import com.kwad.components.offline.api.tk.model.StyleTemplate;
import com.kwad.sdk.R;
import com.kwad.sdk.api.KsAdVideoPlayConfig;
import com.kwad.sdk.api.KsBannerAd;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdMatrixInfo;
import com.kwad.sdk.core.response.model.AdResultData;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.internal.api.SceneImpl;
import com.kwad.sdk.mvp.Presenter;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class i extends com.kwad.components.core.n.d<b> {
    private KsAdVideoPlayConfig bN;
    private List<AdTemplate> bO;
    private KsBannerAd.BannerAdInteractionListener bQ;
    private d bR;
    private f cl;
    private Context context;
    private AdInfo mAdInfo;
    private AdResultData mAdResultData;
    private SceneImpl mAdScene;
    private AdTemplate mAdTemplate;
    private long mStartRenderTime;

    public i(Context context, AdResultData adResultData, KsAdVideoPlayConfig ksAdVideoPlayConfig) {
        super(context);
        this.mStartRenderTime = -1L;
        this.context = context;
        this.mAdResultData = adResultData;
        AdTemplate r = com.kwad.sdk.core.response.b.c.r(adResultData);
        this.mAdTemplate = r;
        this.mAdScene = r.mAdScene;
        this.bO = this.mAdResultData.getAdTemplateList();
        this.bN = ksAdVideoPlayConfig;
        to();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.kwad.components.core.n.d
    /* renamed from: ak, reason: merged with bridge method [inline-methods] */
    public b al() {
        f fVar = new f(this.oe, (int) (com.kwad.sdk.core.config.e.JY() * 100.0f));
        this.cl = fVar;
        fVar.zZ();
        b bVar = new b();
        bVar.a(this.mAdResultData);
        bVar.a(this.bQ);
        bVar.setBannerUpdateAdResultDataListener(this.bR);
        bVar.mAdScene = this.mAdScene;
        bVar.bL = (FrameLayout) findViewById(R.id.ksad_banner_base_content);
        bVar.bS = c(this.mAdTemplate);
        bVar.bO = this.bO;
        bVar.mContext = this.context;
        bVar.bN = this.bN;
        bVar.bP = this.mStartRenderTime;
        bVar.a(new b.a() { // from class: com.kwad.components.ad.c.i.1
            @Override // com.kwad.components.ad.c.b.a
            public final void ab() {
                i.this.mPresenter.a(new com.kwad.components.ad.c.c.c(), true);
            }
        });
        return bVar;
    }

    private static StyleTemplate c(AdTemplate adTemplate) {
        AdMatrixInfo.MatrixTemplate s = com.kwad.sdk.core.response.b.b.s(adTemplate, com.kwad.sdk.core.response.b.b.ej(adTemplate));
        StyleTemplate styleTemplate = new StyleTemplate();
        if (s != null) {
            styleTemplate.templateId = s.templateId;
            styleTemplate.templateMd5 = s.templateMd5;
            styleTemplate.templateUrl = s.templateUrl;
            styleTemplate.templateVersionCode = (int) s.templateVersionCode;
        }
        return styleTemplate;
    }

    @Override // com.kwad.components.core.n.d
    public final void a(@NonNull ViewGroup viewGroup) {
    }

    @Override // com.kwad.components.core.n.d, com.kwad.sdk.widget.KSFrameLayout
    public final void ac() {
        this.mStartRenderTime = SystemClock.elapsedRealtime();
        super.ac();
    }

    @Override // com.kwad.components.core.n.d
    public final boolean aj() {
        return true;
    }

    @Override // com.kwad.components.core.n.d
    public final int getLayoutId() {
        return R.layout.ksad_banner_base;
    }

    @Override // com.kwad.components.core.n.d
    public final void initData() {
        this.mAdInfo = com.kwad.sdk.core.response.b.e.eM(this.mAdTemplate);
    }

    @Override // com.kwad.components.core.n.d
    @NonNull
    public final Presenter onCreatePresenter() {
        return a(getContext(), this.mAdTemplate);
    }

    public final void setBannerAdListener(KsBannerAd.BannerAdInteractionListener bannerAdInteractionListener) {
        this.bQ = bannerAdInteractionListener;
    }

    public final void setBannerUpdateAdResultDataListener(d dVar) {
        this.bR = dVar;
    }

    private static Presenter a(Context context, AdTemplate adTemplate) {
        com.kwad.sdk.core.response.b.e.eM(adTemplate);
        Presenter presenter = new Presenter();
        if (b.a(adTemplate)) {
            presenter.a(new com.kwad.components.ad.c.d.a(context));
        } else {
            presenter.a(new com.kwad.components.ad.c.c.c());
        }
        return presenter;
    }
}
