package com.kwad.sdk.utils;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import com.huawei.hms.support.api.entity.common.CommonConstant;
import com.igexin.assist.util.AssistUtils;
import com.kwad.sdk.core.download.a.b;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.internal.api.SceneImpl;
import com.meizu.cloud.pushsdk.constants.PushConstants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class f {
    private static final Map<String, List<String>> bne;

    static {
        HashMap hashMap = new HashMap();
        bne = hashMap;
        hashMap.put(AssistUtils.BRAND_HW, Arrays.asList(com.huawei.openalliance.ad.constant.x.af));
        hashMap.put(AssistUtils.BRAND_OPPO, Arrays.asList("com.oppo.market", com.cdo.oaps.ad.af.e));
        hashMap.put(AssistUtils.BRAND_VIVO, Arrays.asList("com.bbk.appstore"));
        hashMap.put("xiaomi", Arrays.asList("com.xiaomi.market"));
        hashMap.put("oneplus", Arrays.asList("com.oppo.market"));
        hashMap.put(AssistUtils.BRAND_MZ, Arrays.asList(PushConstants.STORE_PACKAGE_NAME));
        hashMap.put("samsung", Arrays.asList("com.sec.android.app.samsungapps"));
        hashMap.put("smartisan", Arrays.asList("com.smartisanos.appstore"));
        hashMap.put("realme", Arrays.asList("com.oppo.market"));
        hashMap.put(AssistUtils.BRAND_HON, Arrays.asList("com.hihonor.appmarket", com.huawei.openalliance.ad.constant.x.af));
    }

    public static boolean a(Context context, final String str, final AdTemplate adTemplate) {
        SceneImpl sceneImpl;
        if (bd.VS() && (sceneImpl = adTemplate.mAdScene) != null && sceneImpl.adStyle != 4) {
            if (TextUtils.isEmpty(str)) {
                com.kwad.sdk.commercial.b.a.c(adTemplate, "com.xiaomi.market", 0, 1);
                return false;
            }
            if (com.kwad.sdk.core.download.a.b.a(context, str, new b.C0786b() { // from class: com.kwad.sdk.utils.f.1
                @Override // com.kwad.sdk.core.download.a.b.C0786b, com.kwad.sdk.core.download.a.b.a
                public final void onError(Throwable th) {
                    super.onError(th);
                    com.kwad.sdk.commercial.b.a.a(AdTemplate.this, str, "com.xiaomi.market", 0, 1, by.y(th));
                }

                @Override // com.kwad.sdk.core.download.a.b.C0786b, com.kwad.sdk.core.download.a.b.a
                public final void onStart() {
                    super.onStart();
                    com.kwad.sdk.commercial.b.a.a(AdTemplate.this, str, "com.xiaomi.market", 0, 1);
                }

                @Override // com.kwad.sdk.core.download.a.b.C0786b, com.kwad.sdk.core.download.a.b.a
                public final void onSuccess() {
                    super.onSuccess();
                    AdTemplate adTemplate2 = AdTemplate.this;
                    adTemplate2.mXiaomiAppStoreDetailViewOpen = true;
                    adTemplate2.mClickOpenAppStore = true;
                    com.kwad.sdk.commercial.b.a.b(adTemplate2, str, "com.xiaomi.market", 0, 1);
                }
            }) == 1) {
                return true;
            }
        }
        return false;
    }

    public static boolean c(AdTemplate adTemplate, Context context, String str, String str2) {
        String str3;
        int i;
        String str4;
        String str5;
        Map<String, List<String>> map = bne;
        String str6 = Build.BRAND;
        List<String> list = map.get(str6.toLowerCase());
        if (list == null || list.isEmpty()) {
            list = new ArrayList<>();
            str3 = "";
        } else {
            str3 = list.get(0);
        }
        String str7 = str3;
        if (context == null) {
            return false;
        }
        if (TextUtils.isEmpty(str) && adTemplate != null) {
            com.kwad.sdk.commercial.b.a.c(adTemplate, str7, 1, 0);
            return false;
        }
        try {
            if ("samsung".equals(str6)) {
                str = "http://apps.samsung.com/appquery/appDetail.as?appId=" + str2;
            }
            if (adTemplate != null) {
                com.kwad.sdk.commercial.b.a.a(adTemplate, str, str7, 1, 0);
            }
            Intent intent = new Intent(CommonConstant.ACTION.HWID_SCHEME_URL, Uri.parse(str));
            intent.addFlags(268435456);
            for (String str8 : list) {
                PackageInfo packageInfo = aa.getPackageInfo(context, str8, 1);
                if (packageInfo != null && (str5 = packageInfo.packageName) != null && str5.equals(str8)) {
                    intent.setPackage(str5);
                    intent.setFlags(268435456);
                    context.startActivity(intent);
                    if (adTemplate != null) {
                        adTemplate.mClickOpenAppStore = true;
                        com.kwad.sdk.commercial.b.a.b(adTemplate, str, str8, 1, 0);
                    }
                    return true;
                }
            }
            try {
                context.startActivity(intent);
                if (adTemplate != null) {
                    adTemplate.mClickOpenAppStore = true;
                    com.kwad.sdk.commercial.b.a.b(adTemplate, str, str7, 0, 0);
                }
                return true;
            } catch (Throwable th) {
                th = th;
                str4 = str;
                i = 0;
                if (adTemplate != null) {
                    com.kwad.sdk.commercial.b.a.a(adTemplate, str4, str7, i, 0, by.y(th));
                }
                return false;
            }
        } catch (Throwable th2) {
            th = th2;
            i = 1;
            str4 = str;
        }
    }

    public static boolean l(Context context, AdTemplate adTemplate) {
        AdInfo eM = com.kwad.sdk.core.response.b.e.eM(adTemplate);
        return c(adTemplate, context, com.kwad.sdk.core.response.b.a.db(eM), com.kwad.sdk.core.response.b.a.aC(eM));
    }
}
