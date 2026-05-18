package com.kwad.sdk.commercial;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwad.sdk.core.response.model.AdMatrixInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.service.a.h;
import com.kwad.sdk.utils.br;
import com.kwai.adclient.kscommerciallogger.model.BusinessType;
import java.util.Iterator;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class e {
    private static String a(@NonNull AdMatrixInfo.MatrixTemplate matrixTemplate) {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(matrixTemplate.templateId);
        stringBuffer.append("#");
        stringBuffer.append(matrixTemplate.templateVersionCode);
        return stringBuffer.toString();
    }

    public static BusinessType bw(AdTemplate adTemplate) {
        return adTemplate == null ? BusinessType.OTHER : di(com.kwad.sdk.core.response.b.e.eG(adTemplate));
    }

    @Nullable
    public static AdMatrixInfo.MatrixTemplate bx(AdTemplate adTemplate) {
        String str;
        AdMatrixInfo.MatrixTemplate matrixTemplate = null;
        if (adTemplate.mAdScene == null) {
            return null;
        }
        AdMatrixInfo.AdDataV2 adDataV2 = com.kwad.sdk.core.response.b.b.cJ(adTemplate).adDataV2;
        int eG = com.kwad.sdk.core.response.b.e.eG(adTemplate);
        if (eG == 2) {
            str = adDataV2.neoTKInfo.templateId;
        } else if (eG == 3) {
            str = adDataV2.fullScreenInfo.templateId;
        } else if (eG == 4) {
            str = adDataV2.splashPlayCardTKInfo.templateId;
        } else if (eG == 6) {
            str = adDataV2.drawTKCardInfo.templateId;
        } else if (eG != 13) {
            if (eG == 23) {
                int fe = com.kwad.sdk.core.response.b.e.fe(adTemplate);
                if (fe == 1) {
                    str = adDataV2.fullScreenInfo.templateId;
                } else if (fe == 2) {
                    str = adDataV2.interstitialCardInfo.templateId;
                }
            }
            str = "";
        } else {
            str = adDataV2.interstitialCardInfo.templateId;
        }
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        Iterator<AdMatrixInfo.MatrixTemplate> it = com.kwad.sdk.core.response.b.b.cK(adTemplate).iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            AdMatrixInfo.MatrixTemplate next = it.next();
            if (br.isEquals(str, next.templateId)) {
                matrixTemplate = next;
                break;
            }
        }
        if (matrixTemplate == null) {
            matrixTemplate = com.kwad.sdk.core.response.b.b.s(adTemplate, str);
        }
        if (matrixTemplate != null) {
            matrixTemplate.publishType = ((h) ServiceProvider.get(h.class)).cP(a(matrixTemplate));
        }
        return matrixTemplate;
    }

    public static BusinessType di(int i) {
        return i == 3 ? BusinessType.AD_FULLSCREEN : i == 2 ? BusinessType.AD_REWARD : i == 4 ? BusinessType.AD_SPLASH : (i == 13 || i == 23) ? BusinessType.AD_INTERSTITIAL : i == 1 ? BusinessType.AD_FEED : i == 10000 ? BusinessType.AD_NATIVE : BusinessType.OTHER;
    }

    public static int dj(int i) {
        if (i == -1) {
            return 100010;
        }
        if (i == -2) {
            return 100011;
        }
        return i;
    }
}
