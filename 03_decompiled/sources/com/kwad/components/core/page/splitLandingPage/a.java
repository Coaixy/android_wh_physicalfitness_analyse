package com.kwad.components.core.page.splitLandingPage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwad.components.core.e.d.d;
import com.kwad.components.core.page.d.b;
import com.kwad.components.core.page.d.c;
import com.kwad.components.core.page.splitLandingPage.view.SplitScrollWebView;
import com.kwad.components.core.page.splitLandingPage.view.a;
import com.kwad.components.core.proxy.h;
import com.kwad.components.core.t.x;
import com.kwad.components.core.widget.FeedVideoView;
import com.kwad.sdk.R;
import com.kwad.sdk.core.response.b.e;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.mvp.Presenter;
import com.kwad.sdk.utils.bi;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class a extends h {
    private FeedVideoView acA;
    private LinearLayout acB;
    private SplitScrollWebView aeR;
    private Presenter aeS;
    private com.kwad.components.core.page.splitLandingPage.view.a aeT;
    private b aeU;
    private boolean aeV;
    private AdTemplate mAdTemplate;
    private d mApkDownloadHelper;

    private void B(View view) {
        this.acB = (LinearLayout) view.findViewById(R.id.ksad_web_tip_bar);
        TextView textView = (TextView) view.findViewById(R.id.ksad_web_tip_bar_textview);
        ((ImageView) view.findViewById(R.id.ksad_web_tip_close_btn)).setOnClickListener(new View.OnClickListener() { // from class: com.kwad.components.core.page.splitLandingPage.a.1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                a.this.acB.setVisibility(8);
            }
        });
        AdInfo eM = e.eM(this.mAdTemplate);
        boolean bD = com.kwad.sdk.core.response.b.a.bD(eM);
        String bz = com.kwad.sdk.core.response.b.a.bz(eM);
        if (!bD) {
            this.acB.setVisibility(8);
            return;
        }
        this.acB.setVisibility(0);
        textView.setText(bz);
        textView.setSelected(true);
    }

    public static a aV(AdTemplate adTemplate) {
        a aVar = new a();
        Bundle bundle = new Bundle();
        bundle.putString("key_photo", adTemplate.toJson().toString());
        bundle.putBoolean("key_report", adTemplate.mPvReported);
        aVar.setArguments(bundle);
        return aVar;
    }

    private void initView() {
        com.kwad.components.core.page.recycle.e eVar = new com.kwad.components.core.page.recycle.e(this.mAdTemplate, this.mApkDownloadHelper, null);
        this.aeS.q(eVar);
        com.kwad.components.core.page.splitLandingPage.view.a aVar = new com.kwad.components.core.page.splitLandingPage.view.a(this.mContext, new com.kwad.components.core.page.splitLandingPage.a.a(eVar.adTemplate, eVar.Qd));
        this.aeT = aVar;
        aVar.a(new a.InterfaceC0729a() { // from class: com.kwad.components.core.page.splitLandingPage.a.3
            @Override // com.kwad.components.core.page.splitLandingPage.view.a.InterfaceC0729a
            public final boolean uP() {
                return a.this.uM();
            }
        });
        this.acA.post(new bi() { // from class: com.kwad.components.core.page.splitLandingPage.a.4
            @Override // com.kwad.sdk.utils.bi
            public final void doTask() {
                a.this.aeR.setTranslationY(a.this.aeR.getTranslationY() + a.this.acA.getHeight());
            }
        });
        this.aeR.setSplitScrollWebViewListener(new SplitScrollWebView.a() { // from class: com.kwad.components.core.page.splitLandingPage.a.5
            @Override // com.kwad.components.core.page.splitLandingPage.view.SplitScrollWebView.a
            public final void g(float f) {
                a.this.aeR.setTranslationY(a.this.aeR.getTranslationY() - f);
            }

            @Override // com.kwad.components.core.page.splitLandingPage.view.SplitScrollWebView.a
            public final boolean uQ() {
                if (!a.this.aeT.uR() && com.kwad.sdk.core.config.e.Jg() == 2) {
                    return false;
                }
                AnimatorSet animatorSet = new AnimatorSet();
                Animator a2 = x.a(a.this.aeR, (Interpolator) null, a.this.aeR.getTranslationY(), 0.0f);
                if (com.kwad.sdk.core.config.e.Jg() == 2) {
                    if (a.this.acA.isComplete()) {
                        animatorSet.playTogether(a2);
                    } else {
                        animatorSet.playSequentially(a2, a.this.aeT.aV(true));
                    }
                } else if (com.kwad.sdk.core.config.e.Jg() == 1) {
                    animatorSet.playTogether(a2);
                }
                animatorSet.addListener(new AnimatorListenerAdapter() { // from class: com.kwad.components.core.page.splitLandingPage.a.5.1
                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animator) {
                        super.onAnimationEnd(animator);
                        a.this.acA.uO();
                        if (com.kwad.sdk.core.config.e.Jg() != 2 || a.this.acA.isComplete()) {
                            return;
                        }
                        a.this.aeT.uS();
                    }
                });
                animatorSet.start();
                return true;
            }
        });
    }

    private void l(ViewGroup viewGroup) {
        Presenter presenter = new Presenter();
        this.aeS = presenter;
        presenter.O(viewGroup);
        c cVar = new c();
        cVar.O(this.aeR);
        b bVar = new b();
        this.aeU = bVar;
        bVar.O(this.acA);
        this.aeS.a(cVar);
        this.aeS.a(this.aeU);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean uM() {
        SplitScrollWebView splitScrollWebView = this.aeR;
        if (splitScrollWebView == null || splitScrollWebView.getTranslationY() != 0.0f || this.aeV) {
            return false;
        }
        this.aeR.setDisableAnimation(false);
        this.aeV = true;
        SplitScrollWebView splitScrollWebView2 = this.aeR;
        Animator a2 = x.a((View) splitScrollWebView2, (Interpolator) null, 0.0f, splitScrollWebView2.getTranslationY() + this.acA.getHeight());
        AnimatorSet animatorSet = new AnimatorSet();
        if (com.kwad.sdk.core.config.e.Jg() == 2 && this.aeT.isVisible()) {
            this.aeT.uO();
            animatorSet.playSequentially(this.aeT.aV(false), a2);
        } else {
            animatorSet.play(a2);
        }
        animatorSet.addListener(new AnimatorListenerAdapter() { // from class: com.kwad.components.core.page.splitLandingPage.a.2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                a.this.uN();
                a.this.acA.uS();
                a.a(a.this, false);
            }
        });
        animatorSet.start();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void uN() {
        this.aeU.nP();
        this.aeU.O(this.acA);
        this.aeU.q(new com.kwad.components.core.page.recycle.e(this.mAdTemplate, this.mApkDownloadHelper, null));
    }

    @Override // com.kwad.components.core.proxy.h, com.kwad.sdk.l.a.b
    public final boolean onBackPressed() {
        SplitScrollWebView splitScrollWebView = this.aeR;
        if (splitScrollWebView != null && splitScrollWebView.canGoBack()) {
            this.aeR.goBack();
            return true;
        }
        if (uM()) {
            return true;
        }
        FeedVideoView feedVideoView = this.acA;
        if (feedVideoView != null) {
            return feedVideoView.zT();
        }
        return false;
    }

    @Override // com.kwad.components.core.proxy.h, com.kwad.sdk.api.core.fragment.KsFragment, com.kwad.sdk.api.core.fragment.AbstractIFragmentLifecycle, com.kwad.sdk.api.core.fragment.IFragmentLifecycle
    public final void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        String string = getArguments().getString("key_photo");
        AdTemplate adTemplate = new AdTemplate();
        if (string != null) {
            try {
                adTemplate.parseJson(new JSONObject(string));
            } catch (JSONException e) {
                com.kwad.sdk.core.d.c.printStackTrace(e);
            }
        }
        this.mAdTemplate = adTemplate;
        adTemplate.mPvReported = getArguments().getBoolean("key_report", false);
        this.mAdTemplate.mAdWebVideoPageShowing = true;
    }

    @Override // com.kwad.components.core.proxy.h, com.kwad.sdk.api.core.fragment.KsFragment, com.kwad.sdk.api.core.fragment.AbstractIFragmentLifecycle, com.kwad.sdk.api.core.fragment.IFragmentLifecycle
    public final void onDestroy() {
        super.onDestroy();
        AdTemplate adTemplate = this.mAdTemplate;
        if (adTemplate != null) {
            adTemplate.mAdWebVideoPageShowing = false;
        }
    }

    @Override // com.kwad.sdk.api.core.fragment.KsFragment, com.kwad.sdk.api.core.fragment.AbstractIFragmentLifecycle, com.kwad.sdk.api.core.fragment.IFragmentLifecycle
    public final void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.acA = (FeedVideoView) findViewById(R.id.ksad_split_land_ad_feed_video);
        this.aeR = (SplitScrollWebView) findViewById(R.id.ksad_video_webView);
        B(view);
        l(this.oe);
        initView();
    }

    @Override // com.kwad.components.core.proxy.h
    public final int rH() {
        return R.layout.ksad_split_land_page;
    }

    public final void setApkDownloadHelper(d dVar) {
        this.mApkDownloadHelper = dVar;
    }

    public final void uO() {
        this.acA.uO();
    }

    public static /* synthetic */ boolean a(a aVar, boolean z) {
        aVar.aeV = false;
        return false;
    }
}
