package com.hihonor.adsdk.splash;

import android.content.Context;
import androidx.annotation.NonNull;
import com.hihonor.adsdk.base.ErrorCode;
import com.hihonor.adsdk.base.api.BaseAd;
import com.hihonor.adsdk.base.g.j.d.x;
import com.hihonor.adsdk.splash.view.BaseSplashAdView;
import com.hihonor.adsdk.splash.view.LandSpVideoAdView;
import com.hihonor.adsdk.splash.view.VerticalSpImageAdView;
import com.hihonor.adsdk.splash.view.VerticalSpSmallImageAdView;
import com.hihonor.adsdk.splash.view.VerticalSpVideoAdView;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    private static final String f5025a = "SplashViewFactory";
    public static final int b = 0;
    private static final String c = "101040002";
    private static final String d = "101050001";
    private static final String e = "111030001";
    private static final String f = "111010002";

    public static BaseSplashAdView a(Context context, @NonNull BaseAd baseAd, BaseSplashAdView.a aVar) {
        BaseSplashAdView landSpVideoAdView;
        BaseSplashAdView baseSplashAdView;
        String templateId = baseAd.getTemplateId();
        com.hihonor.adsdk.common.b.b.hnadsc(f5025a, "createSplashView#templateId is " + templateId, new Object[0]);
        if (templateId == null) {
            templateId = "";
        }
        switch (templateId) {
            case "111010002":
                landSpVideoAdView = new LandSpVideoAdView(context);
                baseSplashAdView = landSpVideoAdView;
                break;
            case "111030001":
                landSpVideoAdView = new VerticalSpVideoAdView(context);
                baseSplashAdView = landSpVideoAdView;
                break;
            case "101040002":
                landSpVideoAdView = new VerticalSpImageAdView(context);
                baseSplashAdView = landSpVideoAdView;
                break;
            case "101050001":
                landSpVideoAdView = new VerticalSpSmallImageAdView(context);
                baseSplashAdView = landSpVideoAdView;
                break;
            default:
                com.hihonor.adsdk.common.b.b.hnadsb(f5025a, "createSplashView#Use a fallback plan", new Object[0]);
                baseSplashAdView = a(context, baseAd);
                a(baseAd);
                break;
        }
        baseSplashAdView.setBaseAd(baseAd);
        baseSplashAdView.setActionEventListener(aVar);
        return baseSplashAdView;
    }

    private static BaseSplashAdView a(Context context, @NonNull BaseAd baseAd) {
        if (baseAd.getSubType() == 9 && baseAd.getAdSpecTemplateType() == 4) {
            return new VerticalSpSmallImageAdView(context);
        }
        if (baseAd.getSubType() == 9) {
            return new VerticalSpImageAdView(context);
        }
        if (baseAd.getOrientation() == 0) {
            return new VerticalSpVideoAdView(context);
        }
        return new LandSpVideoAdView(context);
    }

    private static void a(@NonNull BaseAd baseAd) {
        com.hihonor.adsdk.base.g.j.d.h1.a hnadsa = com.hihonor.adsdk.base.g.j.g.b.hnadsa(baseAd);
        new x(baseAd.getAdUnitId(), hnadsa, ErrorCode.AD_TEMPLATE_BEYOND_ERR_CODE, "ad template beyond or null,template: " + baseAd.getTemplateId()).hnadse();
    }
}
