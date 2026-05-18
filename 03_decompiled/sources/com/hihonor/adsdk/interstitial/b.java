package com.hihonor.adsdk.interstitial;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.hihonor.adsdk.base.ErrorCode;
import com.hihonor.adsdk.base.api.BaseAd;
import com.hihonor.adsdk.base.g.j.d.x;
import java.util.Objects;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    private static final String f4970a = "InterstitialAdViewFactory";
    private static final String b = "401030001";
    private static final String c = "401010002";
    private static final String d = "401030003";
    private static final String e = "401010004";
    private static final String f = "411030001";
    private static final String g = "411010002";
    private static final String h = "411030003";
    private static final String i = "411010004";

    @SuppressLint({"UseCompatLoadingForDrawables"})
    public static View a(Context context, @NonNull BaseAd baseAd, boolean z, com.hihonor.adsdk.interstitial.g.a aVar) {
        if (Objects.isNull(baseAd)) {
            com.hihonor.adsdk.common.b.b.hnadsc(f4970a, "createBottomFloatView baseAd is null", new Object[0]);
            return null;
        }
        if (Objects.isNull(context)) {
            com.hihonor.adsdk.common.b.b.hnadsc(f4970a, "createBottomFloatView context is null", new Object[0]);
            return null;
        }
        if (!Objects.nonNull(aVar)) {
            return null;
        }
        View inflate = LayoutInflater.from(context).inflate(aVar.a(baseAd), (ViewGroup) null);
        aVar.a(context, baseAd, z, inflate);
        return inflate;
    }

    public static int b(@NonNull BaseAd baseAd) {
        String b2 = e.b(baseAd);
        b2.hashCode();
        switch (b2) {
            case "401010002":
            case "401030003":
            case "411010002":
            case "411030003":
                return R.layout.activity_honor_ads_interstitial_template_two_or_three;
            case "401010004":
            case "411010004":
                return R.layout.activity_honor_ads_interstitial_template_four;
            case "401030001":
            case "411030001":
                return R.layout.activity_honor_ads_interstitial_template_one;
            default:
                com.hihonor.adsdk.common.b.b.hnadsb(f4970a, "createContentView default", new Object[0]);
                return d(baseAd);
        }
    }

    public static com.hihonor.adsdk.interstitial.g.a c(@NonNull BaseAd baseAd) {
        String b2 = e.b(baseAd);
        b2.hashCode();
        switch (b2) {
            case "401010002":
            case "411010002":
                return new com.hihonor.adsdk.interstitial.g.e();
            case "401010004":
            case "411010004":
                return new com.hihonor.adsdk.interstitial.g.b();
            case "401030001":
            case "411030001":
                return new com.hihonor.adsdk.interstitial.g.c();
            case "401030003":
            case "411030003":
                return new com.hihonor.adsdk.interstitial.g.d();
            default:
                com.hihonor.adsdk.common.b.b.hnadsb(f4970a, "createTextArea default", new Object[0]);
                return g(baseAd);
        }
    }

    private static int d(BaseAd baseAd) {
        return !e.h(baseAd) ? i(baseAd) ? R.layout.activity_honor_ads_interstitial_template_one : R.layout.activity_honor_ads_interstitial_template_four : R.layout.activity_honor_ads_interstitial_template_two_or_three;
    }

    private static com.hihonor.adsdk.interstitial.adapter.a e(BaseAd baseAd) {
        return e.g(baseAd) ? f(baseAd) : h(baseAd);
    }

    private static com.hihonor.adsdk.interstitial.adapter.a f(BaseAd baseAd) {
        return !e.h(baseAd) ? e.c(baseAd) < 1.0f ? new com.hihonor.adsdk.interstitial.adapter.b.c() : new com.hihonor.adsdk.interstitial.adapter.b.b() : e.c(baseAd) < 1.0f ? new com.hihonor.adsdk.interstitial.adapter.b.d() : new com.hihonor.adsdk.interstitial.adapter.b.e();
    }

    private static com.hihonor.adsdk.interstitial.g.a g(BaseAd baseAd) {
        boolean i2 = i(baseAd);
        return !e.h(baseAd) ? i2 ? new com.hihonor.adsdk.interstitial.g.c() : new com.hihonor.adsdk.interstitial.g.b() : i2 ? new com.hihonor.adsdk.interstitial.g.d() : new com.hihonor.adsdk.interstitial.g.e();
    }

    private static com.hihonor.adsdk.interstitial.adapter.a h(BaseAd baseAd) {
        return !e.h(baseAd) ? e.e(baseAd) < 1.0f ? new com.hihonor.adsdk.interstitial.adapter.c.c() : new com.hihonor.adsdk.interstitial.adapter.c.b() : e.e(baseAd) < 1.0f ? new com.hihonor.adsdk.interstitial.adapter.c.d() : new com.hihonor.adsdk.interstitial.adapter.c.e();
    }

    private static boolean i(BaseAd baseAd) {
        return e.g(baseAd) ? e.c(baseAd) < 1.0f : e.e(baseAd) < 1.0f;
    }

    public static com.hihonor.adsdk.interstitial.adapter.a a(@NonNull BaseAd baseAd) {
        String b2 = e.b(baseAd);
        b2.hashCode();
        switch (b2) {
            case "401010002":
                return new com.hihonor.adsdk.interstitial.adapter.b.e();
            case "401010004":
                return new com.hihonor.adsdk.interstitial.adapter.b.b();
            case "401030001":
                return new com.hihonor.adsdk.interstitial.adapter.b.c();
            case "401030003":
                return new com.hihonor.adsdk.interstitial.adapter.b.d();
            case "411010002":
                return new com.hihonor.adsdk.interstitial.adapter.c.e();
            case "411010004":
                return new com.hihonor.adsdk.interstitial.adapter.c.b();
            case "411030001":
                return new com.hihonor.adsdk.interstitial.adapter.c.c();
            case "411030003":
                return new com.hihonor.adsdk.interstitial.adapter.c.d();
            default:
                com.hihonor.adsdk.common.b.b.hnadsb(f4970a, "createAdapter default", new Object[0]);
                com.hihonor.adsdk.base.g.j.d.h1.a hnadsa = com.hihonor.adsdk.base.g.j.g.b.hnadsa(baseAd);
                new x(baseAd.getAdUnitId(), hnadsa, ErrorCode.AD_TEMPLATE_BEYOND_ERR_CODE, "ad template beyond or null,template: " + baseAd.getTemplateId()).hnadse();
                return e(baseAd);
        }
    }
}
