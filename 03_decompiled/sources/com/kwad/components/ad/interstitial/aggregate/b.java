package com.kwad.components.ad.interstitial.aggregate;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewpager.widget.ViewPager;
import com.kwad.components.ad.interstitial.aggregate.ViewPagerIndicator;
import com.kwad.components.ad.interstitial.aggregate.a;
import com.kwad.components.core.widget.a.c;
import com.kwad.sdk.R;
import com.kwad.sdk.api.KsAdVideoPlayConfig;
import com.kwad.sdk.api.KsInterstitialAd;
import com.kwad.sdk.core.j.d;
import com.kwad.sdk.core.response.model.AdGlobalConfigInfo;
import com.kwad.sdk.core.response.model.AdResultData;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.utils.as;
import com.kwad.sdk.wrapper.m;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class b extends com.kwad.components.ad.interstitial.h.a {
    private c fn;
    private final com.kwad.sdk.core.j.c fv;
    protected KsInterstitialAd.AdInteractionListener kW;
    private TransViewPager li;
    private a lj;
    private ViewPagerIndicator lk;
    private ValueAnimator ll;
    private boolean lm;
    private int ln;
    private int lo;
    private boolean lp;
    private final ViewPager.OnPageChangeListener lq;

    @NonNull
    protected AdResultData mAdResultData;
    private final List<AdTemplate> mAdTemplateList;
    private final View mRootView;

    public b(@NonNull Context context) {
        this(context, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void H(final int i) {
        final int width = getWidth();
        ValueAnimator ofInt = ValueAnimator.ofInt(0, width);
        this.ll = ofInt;
        ofInt.setDuration(800L);
        this.ll.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.kwad.components.ad.interstitial.aggregate.b.4
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                if (i < b.this.lo - 1) {
                    int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                    b.this.li.scrollTo((i * width) + intValue, 0);
                    b.this.li.onPageScrolled(i + 1, intValue / width, 0);
                }
            }
        });
        this.ll.addListener(new AnimatorListenerAdapter() { // from class: com.kwad.components.ad.interstitial.aggregate.b.5
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                if (i < b.this.lo - 1) {
                    b.this.li.setCurrentItem(i + 1);
                }
            }
        });
        this.ll.start();
    }

    private void dE() {
        this.lk.setPlayProgressListener(new ViewPagerIndicator.a() { // from class: com.kwad.components.ad.interstitial.aggregate.b.3
            @Override // com.kwad.components.ad.interstitial.aggregate.ViewPagerIndicator.a
            public final void I(int i) {
                b.this.H(i);
            }
        });
    }

    private static int g(AdResultData adResultData) {
        AdGlobalConfigInfo.CycleAggregationInfo t;
        if (adResultData == null || (t = com.kwad.sdk.core.response.b.c.t(adResultData)) == null) {
            return 10;
        }
        return t.cycleAggregationInterval;
    }

    private void initView() {
        this.li = (TransViewPager) this.mRootView.findViewById(R.id.ksad_multi_ad_container);
        this.lk = (ViewPagerIndicator) this.mRootView.findViewById(R.id.ksad_multi_ad_indicator);
        this.fn = new c(this.mRootView, 100);
    }

    @Override // com.kwad.components.ad.interstitial.h.a
    public final void dC() {
    }

    @Override // com.kwad.components.ad.interstitial.h.a
    public final void dD() {
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.fn.b(this.fv);
        this.fn.Aa();
        this.mAdTemplateList.clear();
        this.li.clearOnPageChangeListeners();
    }

    @Override // com.kwad.components.ad.interstitial.h.a
    public final void setAdInteractionListener(KsInterstitialAd.AdInteractionListener adInteractionListener) {
        this.kW = adInteractionListener;
    }

    private b(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, null);
        this.mAdTemplateList = new ArrayList();
        this.ln = 10;
        this.lo = 0;
        this.fv = new d() { // from class: com.kwad.components.ad.interstitial.aggregate.b.6
            @Override // com.kwad.sdk.core.j.d, com.kwad.sdk.core.j.c
            public final void bt() {
                super.bt();
                if (b.this.lm) {
                    if (b.this.lk != null) {
                        b.this.lk.dI();
                    }
                    if (b.this.ll != null) {
                        b.this.ll.resume();
                    }
                    b.this.lm = false;
                }
            }

            @Override // com.kwad.sdk.core.j.d, com.kwad.sdk.core.j.c
            public final void bu() {
                super.bu();
                if (b.this.lm) {
                    return;
                }
                if (b.this.lk != null) {
                    b.this.lk.dH();
                }
                if (b.this.ll != null) {
                    b.this.ll.pause();
                }
                b.this.lm = true;
            }
        };
        this.lq = new ViewPager.SimpleOnPageChangeListener() { // from class: com.kwad.components.ad.interstitial.aggregate.b.7
            private int lt = 0;

            @Override // androidx.viewpager.widget.ViewPager.SimpleOnPageChangeListener, androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageScrolled(int i, float f, int i2) {
            }

            @Override // androidx.viewpager.widget.ViewPager.SimpleOnPageChangeListener, androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageSelected(int i) {
                com.kwad.components.ad.interstitial.h.c J = b.this.li.J(i);
                if (J != null) {
                    J.fc();
                }
                if (this.lt != i) {
                    com.kwad.sdk.core.adlog.c.a((AdTemplate) b.this.mAdTemplateList.get(this.lt), -1L, (JSONObject) null);
                    com.kwad.components.ad.interstitial.h.c J2 = b.this.li.J(this.lt);
                    if (J2 != null) {
                        J2.fd();
                    }
                }
                this.lt = i;
            }
        };
        this.mContext = context;
        this.mRootView = m.inflate(context, R.layout.ksad_interstitial_multi_ad, this);
        initView();
    }

    @Override // com.kwad.components.ad.interstitial.h.a
    public final void a(@NonNull AdResultData adResultData, com.kwad.components.ad.interstitial.d dVar, @NonNull KsAdVideoPlayConfig ksAdVideoPlayConfig, KsInterstitialAd.AdInteractionListener adInteractionListener, int i) {
        this.mAdResultData = adResultData;
        this.ln = g(adResultData);
        this.mAdTemplateList.clear();
        this.mAdTemplateList.addAll(this.mAdResultData.getAdTemplateList());
        this.lo = this.mAdTemplateList.size();
        this.kW = adInteractionListener;
        a aVar = new a(this.mAdResultData, dVar, ksAdVideoPlayConfig, adInteractionListener);
        this.lj = aVar;
        aVar.a(new a.b() { // from class: com.kwad.components.ad.interstitial.aggregate.b.1
            @Override // com.kwad.components.ad.interstitial.aggregate.a.b
            public final void a(com.kwad.components.ad.interstitial.h.c cVar, int i2) {
                b.this.li.a(i2, cVar);
            }
        });
        this.lj.a(new a.InterfaceC0650a() { // from class: com.kwad.components.ad.interstitial.aggregate.b.2
            @Override // com.kwad.components.ad.interstitial.aggregate.a.InterfaceC0650a
            public final void dB() {
                if (b.this.ll != null) {
                    b.this.ll.cancel();
                }
                b.this.lk.setPlayProgressListener(null);
                b.this.lk.setVisibility(8);
            }
        });
        this.li.setAdapter(this.lj);
        this.li.setScrollable(false);
        this.li.setOffscreenPageLimit(this.mAdTemplateList.size() - 1);
        this.li.addOnPageChangeListener(this.lq);
        this.lj.d(this.mAdTemplateList);
        this.lj.notifyDataSetChanged();
        this.fn.a(this.fv);
        this.fn.zZ();
        if (this.lk == null) {
            return;
        }
        dE();
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.lk.getLayoutParams();
        if (marginLayoutParams != null) {
            boolean VD = as.VD();
            this.lp = VD;
            marginLayoutParams.bottomMargin = com.kwad.sdk.c.a.a.a(this.mContext, VD ? 12.0f : 6.0f);
            this.lk.setLayoutParams(marginLayoutParams);
        }
        this.lk.setAdShowTime(this.ln);
        this.lk.setVisibility(0);
        this.lk.setViewPager(this.li);
    }
}
