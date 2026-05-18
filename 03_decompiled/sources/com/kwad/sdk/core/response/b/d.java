package com.kwad.sdk.core.response.b;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwad.sdk.core.response.model.AdStyleInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class d {
    public static String eA(@Nullable AdTemplate adTemplate) {
        return adTemplate == null ? "" : eC(adTemplate).playEndInfo.endTopToolBarInfo.callButtonDescription;
    }

    public static boolean eB(@Nullable AdTemplate adTemplate) {
        if (adTemplate != null && e.eE(adTemplate)) {
            return eC(adTemplate).slideClick;
        }
        return false;
    }

    @NonNull
    private static AdStyleInfo eC(@NonNull AdTemplate adTemplate) {
        return e.eM(adTemplate).adStyleInfo;
    }

    public static List<String> eD(@NonNull AdTemplate adTemplate) {
        AdStyleInfo eC = eC(adTemplate);
        ArrayList arrayList = new ArrayList();
        try {
            Iterator<AdStyleInfo.ExposeTagInfo> it = eC.extraDisplayInfo.exposeTagInfoList.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().text);
            }
        } catch (Exception unused) {
        }
        return arrayList;
    }

    public static long ey(@Nullable AdTemplate adTemplate) {
        if (adTemplate == null) {
            return 0L;
        }
        return eC(adTemplate).playDetailInfo.detailTopToolBarInfo.callButtonShowTime;
    }

    public static String ez(@Nullable AdTemplate adTemplate) {
        return adTemplate == null ? "" : eC(adTemplate).playDetailInfo.detailTopToolBarInfo.callButtonDescription;
    }
}
