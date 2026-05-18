package com.kwad.components.core.innerEc.live.i;

import com.huawei.hms.framework.common.BundleUtil;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.response.model.LiveInfo;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class e {
    public static String aI(AdTemplate adTemplate) {
        return adTemplate.liveInfo.liveStreamId;
    }

    public static String aJ(AdTemplate adTemplate) {
        return String.valueOf(adTemplate.liveInfo.authorId);
    }

    public static String e(AdTemplate adTemplate, int i) {
        LiveInfo liveInfo = adTemplate.liveInfo;
        String str = liveInfo.liveStreamId + BundleUtil.UNDERLINE_TAG + i;
        liveInfo.pageDataKey = str;
        liveInfo.livePageType = 0;
        return str;
    }

    public static String getKwaiUserId() {
        StringBuilder sb = new StringBuilder();
        sb.append(com.kwad.components.core.innerEc.e.qR().getUserId());
        return sb.toString();
    }

    public static void e(AdTemplate adTemplate, String str) {
        adTemplate.liveInfo.liveStreamId = str;
    }
}
