package com.kwad.sdk.commercial.d;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.huawei.openalliance.ad.constant.ba;
import com.kwad.components.offline.api.core.api.ILoggerReporter;
import com.kwad.sdk.commercial.d;
import com.kwad.sdk.commercial.e;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.internal.api.SceneImpl;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.utils.by;
import com.yfanads.ads.chanel.ks.utils.KSUtil;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class a {
    public static void a(@Nullable SceneImpl sceneImpl, long j, String str) {
        if (sceneImpl == null) {
            return;
        }
        try {
            com.kwad.sdk.commercial.c.d(d.Ij().dm(ILoggerReporter.Category.ERROR_LOG).g(0.01d).b(e.di(sceneImpl.getAdStyle())).P("ad_sdk_ad_parse_performance", "default").A(c.Io().dw(str).setPosId(sceneImpl.posId).setLlsid(j)));
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    public static void c(AdTemplate adTemplate, String str, String str2) {
        com.kwad.sdk.commercial.c.d(d.Ij().dm(ILoggerReporter.Category.ERROR_LOG).g(0.01d).b(e.bw(adTemplate)).P("ad_sdk_ad_data_performance", "error_name").A(b.In().du(str).dv(str2).setAdTemplate(adTemplate)));
    }

    public static void ce(@NonNull AdTemplate adTemplate) {
        try {
            if (adTemplate.llsid == 0) {
                c(adTemplate, KSUtil.REQUEST_ID, "");
            }
            if (com.kwad.sdk.core.response.b.e.eW(adTemplate) == 0) {
                c(adTemplate, "create_id", "");
            }
            AdInfo eM = com.kwad.sdk.core.response.b.e.eM(adTemplate);
            int i = eM.adBaseInfo.adOperationType;
            if (i == 1) {
                String cZ = com.kwad.sdk.core.response.b.a.cZ(eM);
                if (by.iq(cZ)) {
                    c(adTemplate, "download_url", cZ);
                }
            } else if (i == 2) {
                String aW = com.kwad.sdk.core.response.b.a.aW(eM);
                if (by.iq(aW)) {
                    c(adTemplate, ba.Z, aW);
                }
            }
            AdInfo.AdMaterialInfo.MaterialFeature P = com.kwad.sdk.core.response.b.a.P(eM);
            int i2 = P.featureType;
            String str = P.materialUrl;
            if (i2 == 1) {
                if (by.iq(str)) {
                    c(adTemplate, "video_url", str);
                    return;
                }
                return;
            }
            if (i2 == 2) {
                if (by.iq(str)) {
                    c(adTemplate, "image_url", str);
                }
            } else if (i2 == 3) {
                long cu = com.kwad.sdk.core.response.b.a.cu(eM);
                String bl = com.kwad.sdk.core.response.b.a.bl(eM);
                if (cu == 0) {
                    c(adTemplate, "live_author_id", "");
                } else if (TextUtils.isEmpty(bl)) {
                    c(adTemplate, "live_stream_id", bl);
                }
            }
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    public static void m(AdTemplate adTemplate, String str) {
        c(adTemplate, "tk_template_id", str);
    }

    public static void a(@Nullable SceneImpl sceneImpl, long j, String str, String str2) {
        if (sceneImpl == null) {
            return;
        }
        try {
            com.kwad.sdk.commercial.c.d(d.Ij().dm(ILoggerReporter.Category.ERROR_LOG).g(0.01d).b(e.di(sceneImpl.getAdStyle())).P("ad_sdk_ad_parse_performance", "default").A(c.Io().dw(str).dx(str2).setErrorCode(100013).setPosId(sceneImpl.posId).setLlsid(j)));
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }
}
