package com.hihonor.adsdk.banner.api;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.hihonor.adsdk.banner.R;
import com.hihonor.adsdk.base.ErrorCode;
import com.hihonor.adsdk.base.HnAds;
import com.hihonor.adsdk.base.api.BaseAd;
import com.hihonor.adsdk.base.g.j.d.x;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class d {

    /* renamed from: a, reason: collision with root package name */
    private static final String f4939a = "BannerViewFactory";
    public static final String b = "501060001";
    public static final String c = "501010002";
    public static final String d = "501020003";

    public static e a(BaseAd baseAd) {
        boolean hnadsb;
        hnadsb = com.hihonor.adsdk.base.j.c.hnadsb(baseAd);
        String b2 = b(baseAd);
        b2.hashCode();
        switch (b2) {
            case "501010002":
            case "501020003":
                View inflate = LayoutInflater.from(HnAds.get().getContext()).inflate(hnadsb ? R.layout.honor_ads_banner_picture_download : R.layout.honor_ads_banner_picture, (ViewGroup) null);
                return hnadsb ? new h(inflate) : new g(inflate);
            case "501060001":
                View inflate2 = LayoutInflater.from(HnAds.get().getContext()).inflate(hnadsb ? R.layout.honor_ads_banner_picturetext_download : R.layout.honor_ads_banner_picturetext, (ViewGroup) null);
                return hnadsb ? new j(inflate2) : new i(inflate2);
            default:
                com.hihonor.adsdk.common.b.b.hnadsc(f4939a, "banner templateId error", new Object[0]);
                com.hihonor.adsdk.base.g.j.d.h1.a hnadsa = com.hihonor.adsdk.base.g.j.g.b.hnadsa(baseAd);
                new x(baseAd.getAdUnitId(), hnadsa, ErrorCode.AD_TEMPLATE_BEYOND_ERR_CODE, "ad template beyond or null,template: " + baseAd.getTemplateId()).hnadse();
                return c(baseAd);
        }
    }

    private static String b(BaseAd baseAd) {
        String templateId = baseAd.getTemplateId();
        com.hihonor.adsdk.common.b.b.hnadsc(f4939a, "templateId is " + templateId, new Object[0]);
        return templateId == null ? "" : templateId;
    }

    private static e c(BaseAd baseAd) {
        int adSpecTemplateType = baseAd.getAdSpecTemplateType();
        boolean hnadsb = com.hihonor.adsdk.base.j.c.hnadsb(baseAd);
        if (adSpecTemplateType == 5) {
            View inflate = LayoutInflater.from(HnAds.get().getContext()).inflate(hnadsb ? R.layout.honor_ads_banner_picturetext_download : R.layout.honor_ads_banner_picturetext, (ViewGroup) null);
            return hnadsb ? new j(inflate) : new i(inflate);
        }
        View inflate2 = LayoutInflater.from(HnAds.get().getContext()).inflate(hnadsb ? R.layout.honor_ads_banner_picture_download : R.layout.honor_ads_banner_picture, (ViewGroup) null);
        return hnadsb ? new h(inflate2) : new g(inflate2);
    }
}
