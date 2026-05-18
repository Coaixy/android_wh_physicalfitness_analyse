package com.hihonor.adsdk.interstitial;

import android.content.Context;
import android.util.AttributeSet;
import androidx.annotation.NonNull;
import com.hihonor.adsdk.base.ErrorCode;
import com.hihonor.adsdk.base.api.BaseAd;
import com.hihonor.adsdk.base.g.j.d.s0;
import com.hihonor.adsdk.base.widget.base.BaseAdView;
import java.util.Objects;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public final class InterstitialAdView extends BaseAdView<BaseAd> {

    /* renamed from: a, reason: collision with root package name */
    private static final String f4962a = "InterstitialAdView";

    public InterstitialAdView(Context context) {
        this(context, null);
    }

    public void a(int i) {
        setTag(R.id.ad_common_click_type_tag, Integer.valueOf(i));
        triggerClick(this, 0);
    }

    @Override // com.hihonor.adsdk.base.widget.base.BaseAdView
    public void initView() {
    }

    public void setAd(@NonNull BaseAd baseAd) throws IllegalArgumentException {
        if (Objects.isNull(baseAd)) {
            com.hihonor.adsdk.common.b.b.hnadsc(f4962a, "setAd ad is null", new Object[0]);
            return;
        }
        int subType = baseAd.getSubType();
        if (e.a(subType)) {
            bindAd(baseAd);
            return;
        }
        com.hihonor.adsdk.common.b.b.hnadsc(f4962a, "setAd but subType goto default : " + subType, new Object[0]);
        new s0(ErrorCode.AD_SUB_TYPE_DEFAULT, ErrorCode.REPORT_AD_SUB_TYPE_DEFAULT, baseAd.getAdUnitId(), com.hihonor.adsdk.base.g.j.g.b.hnadsa(baseAd)).hnadse();
    }

    public InterstitialAdView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public InterstitialAdView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        initView();
    }
}
