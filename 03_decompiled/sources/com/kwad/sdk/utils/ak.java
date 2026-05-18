package com.kwad.sdk.utils;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.WorkerThread;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.utils.al;
import com.zjwh.android_wh_physicalfitness.utils.CacheDataUtils;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class ak {
    @WorkerThread
    public static String a(Context context, String str, al.a aVar, boolean z) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        String av = al.av(context, al.a(str, aVar));
        String dP = bf.dP(context);
        if (!TextUtils.isEmpty(dP)) {
            av = av.replace("__MAC__", dP).replace("__MAC2__", an.md5(dP)).replace("__MAC3__", an.md5(dP.replace(":", "")));
        }
        String dN = bf.dN(context);
        if (!TextUtils.isEmpty(dN)) {
            av = av.replace("__IMEI__", dN).replace("__IMEI2__", an.md5(dN)).replace("__IMEI3__", an.sha1(dN));
        }
        String oaid = bf.getOaid();
        if (!TextUtils.isEmpty(oaid)) {
            av = av.replace(com.hihonor.adsdk.base.g.j.e.c.hnadsk, oaid).replace("__OAID2__", an.md5(oaid));
        }
        String dO = bf.dO(context);
        if (!TextUtils.isEmpty(dO)) {
            av = av.replace("__ANDROIDID2__", an.md5(dO)).replace("__ANDROIDID3__", an.sha1(dO)).replace("__ANDROIDID__", dO);
        }
        return al.d(context, av, z);
    }

    public static void f(AdTemplate adTemplate, String str, String str2) {
        ArrayList arrayList = new ArrayList();
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        Context context = ServiceProvider.getContext();
        if (!TextUtils.isEmpty(bf.dP(context))) {
            if (str2.contains("__MAC__")) {
                arrayList.add("__MAC__");
            }
            if (str2.contains("__MAC2__")) {
                arrayList.add("__MAC2__");
            }
            if (str2.contains("__MAC3__")) {
                arrayList.add("__MAC3__");
            }
            if (!arrayList.isEmpty()) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    com.kwad.sdk.commercial.i.a.a(adTemplate, "MAC", str, str2, (String) it.next());
                }
                arrayList.clear();
            }
        }
        if (!TextUtils.isEmpty(bf.dN(context))) {
            if (str2.contains("__IMEI__")) {
                arrayList.add("__IMEI__");
            }
            if (str2.contains("__IMEI2__")) {
                arrayList.add("__IMEI2__");
            }
            if (str2.contains("__IMEI3__")) {
                arrayList.add("__IMEI3__");
            }
            if (!arrayList.isEmpty()) {
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    com.kwad.sdk.commercial.i.a.a(adTemplate, CacheDataUtils.DEVICE_KEY_IMEI, str, str2, (String) it2.next());
                }
                arrayList.clear();
            }
        }
        if (!TextUtils.isEmpty(bf.getOaid())) {
            if (str2.contains(com.hihonor.adsdk.base.g.j.e.c.hnadsk)) {
                arrayList.add(com.hihonor.adsdk.base.g.j.e.c.hnadsk);
            }
            if (str2.contains("__OAID2__")) {
                arrayList.add("__OAID2__");
            }
            if (!arrayList.isEmpty()) {
                Iterator it3 = arrayList.iterator();
                while (it3.hasNext()) {
                    com.kwad.sdk.commercial.i.a.a(adTemplate, "OAID", str, str2, (String) it3.next());
                }
                arrayList.clear();
            }
        }
        if (TextUtils.isEmpty(bf.dO(context))) {
            return;
        }
        if (str2.contains("__ANDROIDID__")) {
            arrayList.add("__ANDROIDID__");
        }
        if (str2.contains("__ANDROIDID2__")) {
            arrayList.add("__ANDROIDID2__");
        }
        if (str2.contains("__ANDROIDID3__")) {
            arrayList.add("__ANDROIDID3__");
        }
        if (arrayList.isEmpty()) {
            return;
        }
        Iterator it4 = arrayList.iterator();
        while (it4.hasNext()) {
            com.kwad.sdk.commercial.i.a.a(adTemplate, "ANDROID", str, str2, (String) it4.next());
        }
        arrayList.clear();
    }
}
