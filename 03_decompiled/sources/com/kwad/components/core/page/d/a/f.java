package com.kwad.components.core.page.d.a;

import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.kwad.components.core.b.a;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class f extends com.kwad.components.core.page.d.a.a {
    private boolean adW;
    private com.kwad.components.core.b.a mTitleBarHelper;

    public interface a {
        void bn(int i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void C(View view) {
        b bVar = this.adv;
        if (bVar != null) {
            bVar.a(this.adW, view);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void D(View view) {
        com.kwad.components.core.page.a.b bVar = this.adv.adx;
        if (bVar != null) {
            bVar.tQ();
        }
    }

    private String getTitle() {
        if (!TextUtils.isEmpty(this.adv.mPageTitle)) {
            return this.adv.mPageTitle;
        }
        List<AdInfo> list = this.adv.mAdTemplate.adInfoList;
        return (list == null || list.size() <= 0 || this.adv.mAdTemplate.adInfoList.get(0) == null) ? "详情页面" : com.kwad.sdk.core.response.b.a.cq(com.kwad.sdk.core.response.b.e.eM(this.adv.mAdTemplate));
    }

    private void ue() {
        com.kwad.components.core.b.a aVar = new com.kwad.components.core.b.a(this.adv.mRootContainer);
        this.mTitleBarHelper = aVar;
        aVar.a(new com.kwad.components.core.b.b(getTitle()));
        this.mTitleBarHelper.ak(true);
        this.mTitleBarHelper.a(new a.InterfaceC0694a() { // from class: com.kwad.components.core.page.d.a.f.1
            @Override // com.kwad.components.core.b.a.InterfaceC0694a
            public final void x(View view) {
                f.this.C(view);
            }

            @Override // com.kwad.components.core.b.a.InterfaceC0694a
            public final void y(View view) {
                f.this.D(view);
            }
        });
        ViewGroup hW = this.mTitleBarHelper.hW();
        AdTemplate adTemplate = this.adv.mAdTemplate;
        int i = 0;
        if (!adTemplate.mIsForceJumpLandingPage && !com.kwad.sdk.core.response.b.a.cG(adTemplate) && !com.kwad.sdk.core.response.b.b.dK(com.kwad.sdk.core.response.b.e.eM(this.adv.mAdTemplate))) {
            i = 8;
        }
        hW.setVisibility(i);
        this.adv.a(new a() { // from class: com.kwad.components.core.page.d.a.f.2
            @Override // com.kwad.components.core.page.d.a.f.a
            public final void bn(int i2) {
                f.this.mTitleBarHelper.hW().setVisibility(i2 == 1 ? 0 : 8);
            }
        });
    }

    @Override // com.kwad.components.core.page.d.a.a, com.kwad.sdk.mvp.Presenter
    public final void at() {
        super.at();
        b bVar = this.adv;
        this.adW = TextUtils.equals(bVar.mPageUrl, com.kwad.sdk.core.response.b.a.aW(com.kwad.sdk.core.response.b.e.eM(bVar.mAdTemplate)));
        ue();
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onCreate() {
        super.onCreate();
    }
}
